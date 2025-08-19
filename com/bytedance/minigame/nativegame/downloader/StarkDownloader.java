package com.bytedance.minigame.nativegame.downloader;

import X.C0HG2;
import X.C481200InD;
import X.InterfaceC481230InG;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public class StarkDownloader implements InterfaceC481230InG {
    public StarkDownloadCallback mCallback;
    public String mMD5;
    public String mSaveDir;
    public String mSaveFile;
    public List<String> mURLs = new ArrayList(3);

    private void internalDownload() {
        C481200InD.LIZ(getDownloadUrl(), this.mSaveDir, this.mSaveFile, this);
    }

    private void deleteDownloadedFile() {
        File file = new File(this.mSaveDir, this.mSaveFile);
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    private String getDownloadUrl() {
        List<String> list = this.mURLs;
        if (list != null && list.size() > 0) {
            return this.mURLs.get(0);
        }
        return "";
    }

    private void onFailedCallback(String str, String str2) {
        StarkDownloadCallback starkDownloadCallback = this.mCallback;
        if (starkDownloadCallback != null) {
            starkDownloadCallback.onFailed(str, str2);
        }
    }

    private void onSuccessCallback(String str, String str2) {
        StarkDownloadCallback starkDownloadCallback = this.mCallback;
        if (starkDownloadCallback != null) {
            starkDownloadCallback.onSuccess(str, str2);
        }
    }

    @Override // X.InterfaceC481230InG
    public void onDownloadError(String str, String str2) {
        BdpLogger.e("StarkDownloader", String.format("onDownloadError %s (%s)", str, str2));
        deleteDownloadedFile();
        onFailedCallback(str, str2);
    }

    @Override // X.InterfaceC481230InG
    public void onDownloadStart(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDownloadStart ");
        sb.append(str2);
        BdpLogger.d("StarkDownloader", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC481230InG
    public void onDownloadSuccess(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDownloadSuccess");
        sb.append(str2);
        BdpLogger.d("StarkDownloader", StringBuilderCache.release(sb));
        String str3 = this.mMD5;
        if (C0HG2.LIZ(str2, str3)) {
            onSuccessCallback(str, str2);
            return;
        }
        deleteDownloadedFile();
        if (str3 != null && !str3.isEmpty()) {
            onFailedCallback(str, "md5 not matching");
        } else {
            onFailedCallback(str, "md5 is empty");
        }
    }

    @Override // X.InterfaceC481230InG
    public void onDownloadProgress(String str, int i, long j, long j2) {
        onProgressCallback(str, i, j, j2);
    }

    private void onProgressCallback(String str, int i, long j, long j2) {
        StarkDownloadCallback starkDownloadCallback = this.mCallback;
        if (starkDownloadCallback != null) {
            starkDownloadCallback.onProgress(str, i, j, j2);
        }
    }

    public void startDownload(String str, String str2, String str3, String str4, StarkDownloadCallback starkDownloadCallback) {
        if (str != null) {
            this.mURLs.clear();
            this.mURLs.add(str);
        }
        this.mSaveDir = str2;
        this.mSaveFile = str3;
        this.mMD5 = str4;
        this.mCallback = starkDownloadCallback;
        internalDownload();
    }

    public void startDownload(JSONArray jSONArray, String str, String str2, String str3, StarkDownloadCallback starkDownloadCallback) {
        if (jSONArray != null && jSONArray.length() > 0) {
            this.mURLs.clear();
            for (int i = 0; i < jSONArray.length(); i++) {
                this.mURLs.add(jSONArray.optString(i));
            }
        }
        this.mSaveDir = str;
        this.mSaveFile = str2;
        this.mMD5 = str3;
        this.mCallback = starkDownloadCallback;
        internalDownload();
    }
}
