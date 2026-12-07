#!/usr/bin/pwsh

$EnvironmentFile	=	"../../../repository.env"

foreach ($environmentVariable in (Get-Content -Raw $EnvironmentFile | ConvertFrom-StringData).GetEnumerator())
{
	$Name	=	$environmentVariable.Name
	$Value	=	$environmentVariable.Value

	If ($Null -Eq [System.Environment]::GetEnvironmentVariable($Name))
	{
		[System.Environment]::SetEnvironmentVariable($Name, $Value, [System.EnvironmentVariableTarget]::Process)
	}
}

$WorkspaceDirectoryRoot		=	[System.IO.Directory]::GetParent($MyInvocation.MyCommand.Definition)
$WorkspaceFilePath			=	Join-Path	-ChildPath	$Env:WORKSPACEFILEPATH.Replace("Workspace", $WorkspaceDirectoryRoot.Name)	`
											-Path		$WorkspaceDirectoryRoot.FullName

# --no-sandbox present to workaround issue https://github.com/electron/electron/issues/36698.
Start-Process	-ArgumentList	@("`"$($WorkspaceFilePath)`"", "--no-sandbox")														`
				-FilePath		"$($Env:IDEPATH)"																					`
				-Wait