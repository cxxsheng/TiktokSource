package com.bytedance.crash.config;

import X.C1264580iu5;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes21.dex */
public class NetConfig {
    public static final NetConfig sInstance = new NetConfig();
    public String mAlogUploadUrl;
    public String mApmConfigUrl;
    public String mBizExceptionUploadUrl;
    public String mCoreDumpUrl;
    public String mDomain = C1264580iu5.LIZ;
    public String mEventUploadUrl;
    public String mExceptionUploadUrl;
    public String mExceptionZipUploadUrl;
    public String mJavaCrashUploadUrl;
    public String mLaunchCrashUploadUrl;
    public String mNativeCrashUploadUrl;
    public String mNativeMemUrl;
    public String mQuotaStatusURL;
    public String mUploadCheckCoreDumpUrl;
    public String mUploadFileURL;

    public static NetConfig get() {
        return sInstance;
    }

    public static String getAlogUploadUrl() {
        return sInstance.mAlogUploadUrl;
    }

    public static String getApmConfigUrl() {
        return sInstance.mApmConfigUrl;
    }

    public static String getAsanReportUploadUrl() {
        return getNativeCrashUploadUrl();
    }

    public static String getBizExceptionUploadUrl() {
        return sInstance.mBizExceptionUploadUrl;
    }

    public static String getCoreDumpUrl() {
        return sInstance.mCoreDumpUrl;
    }

    public static String getEventUploadUrl() {
        return sInstance.mEventUploadUrl;
    }

    public static String getExceptionUploadUrl() {
        return sInstance.mExceptionUploadUrl;
    }

    public static String getExceptionZipUploadUrl() {
        return sInstance.mExceptionZipUploadUrl;
    }

    public static String getJavaCrashUploadUrl() {
        return sInstance.mJavaCrashUploadUrl;
    }

    public static String getLaunchCrashUploadUrl() {
        return sInstance.mLaunchCrashUploadUrl;
    }

    public static String getNativeCrashUploadUrl() {
        return sInstance.mNativeCrashUploadUrl;
    }

    public static String getNativeMemUrl() {
        return sInstance.mNativeMemUrl;
    }

    public static String getQuotaStateUrl() {
        return sInstance.mQuotaStatusURL;
    }

    public static String getUploadCheckCoreDumpUrl() {
        return sInstance.mUploadCheckCoreDumpUrl;
    }

    public static String getUploadFileUrl() {
        return sInstance.mUploadFileURL;
    }

    public NetConfig() {
        updateURL();
    }

    private void updateURL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.mDomain);
        sb.append("/monitor/collect/c/rapheal_file_collect");
        this.mNativeMemUrl = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.mDomain);
        sb2.append("/monitor/collect/c/core_dump_collect");
        this.mCoreDumpUrl = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.mDomain);
        sb3.append("/monitor/collect/c/core_dump_upload_check");
        this.mUploadCheckCoreDumpUrl = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(this.mDomain);
        sb4.append("/monitor/collect/c/crash");
        this.mJavaCrashUploadUrl = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(this.mDomain);
        sb5.append("/monitor/collect/c/exception/dump_collection");
        this.mLaunchCrashUploadUrl = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(this.mDomain);
        sb6.append("/monitor/collect/c/exception");
        this.mExceptionUploadUrl = StringBuilderCache.release(sb6);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(this.mDomain);
        sb7.append("/monitor/collect/c/exception/dump_collection");
        this.mExceptionZipUploadUrl = StringBuilderCache.release(sb7);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(this.mDomain);
        sb8.append("/monitor/collect/batch/");
        this.mEventUploadUrl = StringBuilderCache.release(sb8);
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append(this.mDomain);
        sb9.append("/monitor/collect/c/native_bin_crash");
        this.mNativeCrashUploadUrl = StringBuilderCache.release(sb9);
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append(this.mDomain);
        sb10.append("/monitor/collect/c/logcollect");
        this.mAlogUploadUrl = StringBuilderCache.release(sb10);
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append(this.mDomain);
        sb11.append("/monitor/appmonitor/v3/settings");
        this.mApmConfigUrl = StringBuilderCache.release(sb11);
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append(this.mDomain);
        sb12.append("/monitor/collect/quota_status");
        this.mQuotaStatusURL = StringBuilderCache.release(sb12);
        StringBuilder sb13 = StringBuilderCache.get();
        sb13.append(this.mDomain);
        sb13.append("/monitor/collect/c/logcollect");
        this.mUploadFileURL = StringBuilderCache.release(sb13);
        StringBuilder sb14 = StringBuilderCache.get();
        sb14.append(this.mDomain);
        sb14.append("/monitor/collect/c/biz_exception");
        this.mBizExceptionUploadUrl = StringBuilderCache.release(sb14);
    }

    public void setCustomDomain(String str) {
        this.mDomain = str;
        updateURL();
    }

    public void setAlogUploadUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mAlogUploadUrl = str;
    }

    public void setConfigGetUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mApmConfigUrl = str;
    }

    public void setJavaCrashUploadUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mJavaCrashUploadUrl = str;
    }

    public void setNativeCrashUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mNativeCrashUploadUrl = str;
    }

    public void setLaunchCrashUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mExceptionUploadUrl = str;
        int iIndexOf = str.indexOf("//");
        if (iIndexOf == -1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str.substring(0, str.indexOf("/") + 1));
            sb.append("monitor/collect/c/exception/dump_collection");
            this.mLaunchCrashUploadUrl = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str.substring(0, str.indexOf("/") + 1));
            sb2.append("monitor/collect/c/custom_exception/zip");
            this.mExceptionZipUploadUrl = StringBuilderCache.release(sb2);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        int i = iIndexOf + 2;
        sb3.append(str.substring(0, str.indexOf("/", i) + 1));
        sb3.append("monitor/collect/c/exception/dump_collection");
        this.mLaunchCrashUploadUrl = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(str.substring(0, str.indexOf("/", i) + 1));
        sb4.append("monitor/collect/c/custom_exception/zip");
        this.mExceptionZipUploadUrl = StringBuilderCache.release(sb4);
    }
}
