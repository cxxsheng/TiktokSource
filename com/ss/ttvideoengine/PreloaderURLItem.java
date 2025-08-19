package com.ss.ttvideoengine;

import X.C0IOL;
import X.C470280IPn;
import X.C470330IPs;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;

/* loaded from: classes42.dex */
public class PreloaderURLItem {
    public C470280IPn mAdapter;
    public IPreLoaderItemCallBackListener mCallBackListener;
    public int mCdnType;
    public String mFilePath;
    public HashMap<String, String> mHeaders;
    public String mKey;
    public long mPreloadFooterSize;
    public long mPreloadSize;
    public int mPriorityLevel;
    public C0IOL mProvider;
    public long mStartTimestamp;
    public String[] mUrls;
    public String mVideoId;
    public String mTag = "";
    public String mSubTag = "";
    public int mPlayIndexGap = -1;
    public String mGroupId = "";
    public int mUseOriginalUrlEncode = -1;

    public HashMap<String, String> customHeaders() {
        return this.mHeaders;
    }

    public IPreLoaderItemCallBackListener getCallBackListener() {
        return this.mCallBackListener;
    }

    public String getFilePath() {
        return this.mFilePath;
    }

    public String getGroupId() {
        return this.mGroupId;
    }

    public String getKey() {
        return this.mKey;
    }

    public int getPlayIndexGap() {
        return this.mPlayIndexGap;
    }

    public long getPreloadFooterSize() {
        return this.mPreloadFooterSize;
    }

    public long getPreloadSize() {
        return this.mPreloadSize;
    }

    public int getPriorityLevel() {
        return this.mPriorityLevel;
    }

    public C0IOL getProvider() {
        return this.mProvider;
    }

    public long getStartTimestamp() {
        return this.mStartTimestamp;
    }

    public String getSubTag() {
        return this.mSubTag;
    }

    public String getTag() {
        return this.mTag;
    }

    public String[] getUrls() {
        return this.mUrls;
    }

    public int getUseOriginalUrlEncode() {
        return this.mUseOriginalUrlEncode;
    }

    public String getVideoId() {
        return this.mVideoId;
    }

    public int getCdnType() {
        throw new UnsupportedOperationException("tob only");
    }

    public void setCallBackListener(IPreLoaderItemCallBackListener iPreLoaderItemCallBackListener) {
        this.mCallBackListener = iPreLoaderItemCallBackListener;
    }

    public void setGroupId(String str) {
        this.mGroupId = str;
    }

    public void setKey(String str) {
        this.mKey = str;
    }

    public void setPlayIndexGap(int i) {
        this.mPlayIndexGap = i;
    }

    public void setPreloadFooterSize(long j) {
        this.mPreloadFooterSize = j;
    }

    public void setPriorityLevel(int i) {
        this.mPriorityLevel = i;
    }

    public void setProvider(C0IOL c0iol) {
        this.mProvider = c0iol;
    }

    public void setStartTimestamp(long j) {
        this.mStartTimestamp = j;
    }

    public void setSubTag(String str) {
        this.mSubTag = str;
    }

    public void setTag(String str) {
        this.mTag = str;
    }

    public void setUseOriginalUrlEncode(int i) {
        this.mUseOriginalUrlEncode = i;
    }

    public void setCdnType(int i) {
        throw new UnsupportedOperationException("tob only");
    }

    public void setCustomHeader(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.mHeaders == null) {
            this.mHeaders = new HashMap<>();
        }
        HashMap<String, String> map = this.mHeaders;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str.substring(0, 1).toUpperCase());
        sb.append(str.substring(1));
        map.put(StringBuilderCache.release(sb), str2);
    }

    public PreloaderURLItem(C470330IPs c470330IPs, long j) {
        throw new UnsupportedOperationException("toB only");
    }

    public PreloaderURLItem(String str, String str2, long j, String[] strArr) {
        this.mKey = str;
        this.mVideoId = str2;
        this.mPreloadSize = j;
        this.mUrls = strArr;
    }

    public PreloaderURLItem(String str, long j, String[] strArr, String str2) {
        this.mFilePath = str2;
        this.mVideoId = str;
        this.mPreloadSize = j;
        this.mUrls = strArr;
    }

    public PreloaderURLItem(String str, String str2, long j, C0IOL c0iol, String str3) {
        this.mProvider = c0iol;
        this.mVideoId = str2;
        this.mPreloadSize = j;
        this.mKey = str;
        this.mFilePath = str3;
    }

    public PreloaderURLItem(String str, String str2, long j, String[] strArr, String str3) {
        this.mKey = str;
        this.mVideoId = str2;
        this.mPreloadSize = j;
        this.mUrls = strArr;
        this.mFilePath = str3;
    }
}
