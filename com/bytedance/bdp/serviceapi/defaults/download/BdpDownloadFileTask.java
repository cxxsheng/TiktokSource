package com.bytedance.bdp.serviceapi.defaults.download;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes30.dex */
public class BdpDownloadFileTask {
    public int Id;
    public String assignedDownloadFilePath;
    public List<String> backupUrls;
    public LinkedHashMap<String, String> extraHeaders;
    public boolean force;
    public String md5;
    public String url = "";
    public String saveDir = "";
    public String fileName = "";

    public List<String> getBackupUrls() {
        return this.backupUrls;
    }

    public LinkedHashMap<String, String> getExtraHeaders() {
        return this.extraHeaders;
    }

    public int getId() {
        return this.Id;
    }

    public String getMd5() {
        return this.md5;
    }

    public String getSaveDir() {
        return this.saveDir;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isForce() {
        return this.force;
    }

    public String getTargetFileName() {
        if (TextUtils.isEmpty(this.fileName)) {
            this.fileName = genFileName(getUrl());
        }
        return this.fileName;
    }

    public String getDownloadFilePath() {
        if (!TextUtils.isEmpty(this.assignedDownloadFilePath)) {
            return this.assignedDownloadFilePath;
        }
        String str = this.saveDir;
        String str2 = File.separator;
        if (!str.endsWith(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getSaveDir());
            sb.append(str2);
            sb.append(getTargetFileName());
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getSaveDir());
        sb2.append(getTargetFileName());
        return StringBuilderCache.release(sb2);
    }

    public BdpDownloadFileTask force(boolean z) {
        this.force = z;
        return this;
    }

    public BdpDownloadFileTask setBackupUrls(List<String> list) {
        this.backupUrls = list;
        return this;
    }

    public void setDownloadFilePath(String str) {
        this.assignedDownloadFilePath = str;
    }

    public BdpDownloadFileTask setExtraHeaders(LinkedHashMap<String, String> linkedHashMap) {
        this.extraHeaders = linkedHashMap;
        return this;
    }

    public void setId(int i) {
        this.Id = i;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }

    public BdpDownloadFileTask setSaveDir(String str) {
        this.saveDir = str;
        return this;
    }

    public BdpDownloadFileTask setTargetFileName(String str) {
        this.fileName = str;
        return this;
    }

    public BdpDownloadFileTask setUrl(String str) {
        this.url = str;
        return this;
    }

    public static String genFileName(String str) {
        String str2;
        int iLastIndexOf;
        if (!TextUtils.isEmpty(str) && (iLastIndexOf = (str2 = str.split("\\?")[0]).lastIndexOf("/")) > 0 && str2.length() > iLastIndexOf) {
            return str2.substring(iLastIndexOf + 1);
        }
        return "";
    }
}
