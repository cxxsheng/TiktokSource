package com.ss.android.vesdk;

import java.util.HashMap;

/* loaded from: classes10.dex */
public class VEDownloaderConfig {
    public int businessTag;
    public String cacheDir;
    public long externalFirstSegOffset;
    public long externalMediaSize;
    public String externalPath;
    public HashMap<String, String> headerParams;
    public boolean needSaveFile;
    public String url;
    public String urlKey;
    public int maxDownloadCount = 3;
    public int maxCacheFileCount = 10;
    public int maxNetworkTimeout = 3000;

    public VEDownloaderConfig(String str, String str2) {
        this.url = str;
        this.cacheDir = str2;
    }

    public VEDownloaderConfig(String str, String str2, String str3) {
        this.url = str;
        this.cacheDir = str2;
        this.urlKey = str3;
    }

    public VEDownloaderConfig(String str, String str2, String str3, String str4, long j, long j2) {
        this.url = str;
        this.cacheDir = str2;
        this.externalPath = str4;
        this.externalFirstSegOffset = j;
        this.externalMediaSize = j2;
    }

    public VEDownloaderConfig(String str, String str2, String str3, String str4, long j, long j2, int i) {
        this.url = str;
        this.cacheDir = str2;
        this.externalPath = str4;
        this.externalFirstSegOffset = j;
        this.externalMediaSize = j2;
        this.businessTag = i;
    }
}
