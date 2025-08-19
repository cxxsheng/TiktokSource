package com.ss.ttvideoengine;

import X.C0ILX;
import X.C470280IPn;
import X.C470320IPr;
import X.InterfaceC20052613Rh;
import com.ss.ttvideoengine.net.TTVNetClient;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes42.dex */
public class PreloaderVidItem {
    public C470280IPn mAdapter;
    public int mApiVersion;
    public String mAuthorization;
    public boolean mBoeEnable;
    public IPreLoaderItemCallBackListener mCallBackListener;
    public int mCdnType;
    public String mCodecType;
    public boolean mDashEnable;
    public boolean mEncryptEnable;
    public PreloaderVidItemFetchListener mFetchEndListener;
    public InterfaceC20052613Rh mFilePathListener;
    public boolean mForbidP2p;
    public boolean mHlsEnable;
    public boolean mHttpsEnable;
    public PreloaderVidItemListener mListener;
    public TTVNetClient mNetClient;
    public boolean mOnlyFetchVideoModel;
    public Map<Integer, String> mParams;
    public int mPlayIndexGap;
    public long mPreloadSize;
    public int mPriorityLevel;
    public Resolution mResolution;
    public HashMap<String, Resolution> mResolutionMap;
    public String mSubTag;
    public String mTag;
    public String mVideoId;

    public void setAuthorization(String str) {
    }

    public String getAuthorization() {
        return this.mAuthorization;
    }

    public IPreLoaderItemCallBackListener getCallBackListener() {
        return this.mCallBackListener;
    }

    public PreloaderVidItemFetchListener getFetchEndListener() {
        return this.mFetchEndListener;
    }

    public InterfaceC20052613Rh getFilePathListener() {
        return this.mFilePathListener;
    }

    public PreloaderVidItemListener getListener() {
        return this.mListener;
    }

    public boolean getOnlyFetchVideoModel() {
        return this.mOnlyFetchVideoModel;
    }

    public int getPlayIndexGap() {
        return this.mPlayIndexGap;
    }

    public int getPriorityLevel() {
        return this.mPriorityLevel;
    }

    public String getSubTag() {
        return this.mSubTag;
    }

    public String getTag() {
        return this.mTag;
    }

    public PreloaderVidItem(C470320IPr c470320IPr, long j) {
        this.mResolution = Resolution.SuperHigh;
        this.mCodecType = "h264";
        this.mTag = "";
        this.mSubTag = "";
        this.mPlayIndexGap = -1;
        throw new UnsupportedOperationException("toB only");
    }

    public int getCdnType() {
        throw new UnsupportedOperationException("tob only");
    }

    public TTVNetClient getNetClient() {
        TTVNetClient tTVNetClient = this.mNetClient;
        if (tTVNetClient != null) {
            return tTVNetClient;
        }
        TTVNetClient tTVNetClient2 = C0ILX.LIZ;
        if (tTVNetClient2 != null) {
            return tTVNetClient2;
        }
        return null;
    }

    public void setCallBackListener(IPreLoaderItemCallBackListener iPreLoaderItemCallBackListener) {
        this.mCallBackListener = iPreLoaderItemCallBackListener;
    }

    public void setFetchEndListener(PreloaderVidItemFetchListener preloaderVidItemFetchListener) {
        this.mFetchEndListener = preloaderVidItemFetchListener;
    }

    public void setFilePathListener(InterfaceC20052613Rh interfaceC20052613Rh) {
        this.mFilePathListener = interfaceC20052613Rh;
    }

    public void setListener(PreloaderVidItemListener preloaderVidItemListener) {
        this.mListener = preloaderVidItemListener;
    }

    public void setNetworkClient(TTVNetClient tTVNetClient) {
        this.mNetClient = tTVNetClient;
    }

    public void setOnlyFetchVideoModel(boolean z) {
        this.mOnlyFetchVideoModel = z;
    }

    public void setPlayIndexGap(int i) {
        this.mPlayIndexGap = i;
    }

    public void setPriorityLevel(int i) {
        this.mPriorityLevel = i;
    }

    public void setSubTag(String str) {
        this.mSubTag = str;
    }

    public void setTag(String str) {
        this.mTag = str;
    }

    public void setCdnType(int i) {
        throw new UnsupportedOperationException("tob only");
    }

    public void setResolutionMap(HashMap<String, Resolution> map) {
        if (map != null && map.size() > 0) {
            this.mResolutionMap = map;
        }
    }

    public PreloaderVidItem(String str, String str2, boolean z) {
        this.mResolution = Resolution.SuperHigh;
        this.mCodecType = "h264";
        this.mTag = "";
        this.mSubTag = "";
        this.mPlayIndexGap = -1;
    }

    public PreloaderVidItem(String str, Resolution resolution, long j, boolean z) {
        this.mCodecType = "h264";
        this.mTag = "";
        this.mSubTag = "";
        this.mPlayIndexGap = -1;
        this.mVideoId = str;
        this.mResolution = resolution;
        this.mPreloadSize = j;
        if (z) {
            this.mCodecType = "bytevc1";
        }
    }

    public PreloaderVidItem(String str, Resolution resolution, long j, String str2) {
        this.mTag = "";
        this.mSubTag = "";
        this.mPlayIndexGap = -1;
        this.mVideoId = str;
        this.mResolution = resolution;
        this.mPreloadSize = j;
        this.mCodecType = str2;
    }

    public PreloaderVidItem(String str, Resolution resolution, long j, boolean z, boolean z2) {
        this.mCodecType = "h264";
        this.mTag = "";
        this.mSubTag = "";
        this.mPlayIndexGap = -1;
        this.mVideoId = str;
        this.mResolution = resolution;
        this.mPreloadSize = j;
        if (z) {
            this.mCodecType = "bytevc1";
        }
        this.mForbidP2p = z2;
    }

    public PreloaderVidItem(String str, Resolution resolution, long j, String str2, boolean z) {
        this.mTag = "";
        this.mSubTag = "";
        this.mPlayIndexGap = -1;
        this.mVideoId = str;
        this.mResolution = resolution;
        this.mPreloadSize = j;
        this.mCodecType = str2;
        this.mForbidP2p = z;
    }

    public PreloaderVidItem(String str, String str2, Resolution resolution, long j, boolean z) {
        this.mResolution = Resolution.SuperHigh;
        this.mCodecType = "h264";
        this.mTag = "";
        this.mSubTag = "";
        this.mPlayIndexGap = -1;
    }

    public PreloaderVidItem(String str, String str2, Resolution resolution, long j, String str3) {
        this.mResolution = Resolution.SuperHigh;
        this.mCodecType = "h264";
        this.mTag = "";
        this.mSubTag = "";
        this.mPlayIndexGap = -1;
    }
}
