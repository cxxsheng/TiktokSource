package com.minigame.merge.miniapp.report.gametimeline;

/* loaded from: classes4.dex */
public enum UnityPackagePointExtraParams {
    UnityPackageDownloadStart("unity_package_download_start"),
    UnityPackageDownloadEnd("unity_package_download_end"),
    UnityPackageUnzipStart("unity_package_unzip_start"),
    UnityPackageUnzipEnd("unity_package_unzip_end"),
    UnityPackageSize("unity_package_size"),
    UnityPackageDecompressBrStart("unity_package_decompress_br_start"),
    UnityPackageDecompressBrEnd("unity_package_decompress_br_end"),
    UnityPackageLinkStart("unity_package_link_start"),
    UnityPackageLinkEnd("unity_package_link_end");

    public final String configName;

    @Override // java.lang.Enum
    public String toString() {
        return this.configName;
    }

    UnityPackagePointExtraParams(String str) {
        this.configName = str;
    }
}
