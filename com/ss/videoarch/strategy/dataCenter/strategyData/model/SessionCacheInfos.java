package com.ss.videoarch.strategy.dataCenter.strategyData.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class SessionCacheInfos implements Serializable {
    public boolean isValid;
    public int m302;
    public long mAudioBuffer;
    public int mBitrate;
    public int mChannel;
    public int mConnectCost;
    public long mDownloadSpeed;
    public long mDuration;
    public long mEndTs;
    public long mEstimatedBandwidth;
    public float mFPS;
    public long mFirstFrame;
    public long mFirstFrameAudioBuffer;
    public long mFirstFrameDownloadSpeed;
    public long mFirstFrameVideoBuffer;
    public int mGop;
    public int mHeight;
    public int mIsPreview;
    public long mPlayTime;
    public int mRetryTotalCount;
    public int mSampleRate;
    public JSONObject mSession_time_series;
    public long mStallTime;
    public int mStallTotalCount;
    public long mStallTotalTime;
    public int mStallType;
    public long mStartTs;
    public long mStopTimestamp;
    public int mSuccess;
    public long mVideoBuffer;
    public int mWidth;
    public String TAG = "SessionCacheInfos";
    public String mSessionId = "";
    public String mDomain = "";
    public String mNetwork = "";
    public String mUpdate = "";
    public String mCreate = "";
    public String mEnterMethod = "none";
    public String mEnterAction = "none";
    public String mNeptuneName = "";
    public String mStreamSuffix = "";
    public String mProtocol = "";
    public ConcurrentLinkedQueue<Long> mVideoBufferList = new ConcurrentLinkedQueue<>();
    public ConcurrentLinkedQueue<Long> mAudioBufferList = new ConcurrentLinkedQueue<>();
    public ConcurrentLinkedQueue<Long> mRenderAudioSeries = new ConcurrentLinkedQueue<>();
    public ConcurrentLinkedQueue<Long> mRenderVideoSeries = new ConcurrentLinkedQueue<>();
    public ConcurrentLinkedQueue<Long> mStallSeries = new ConcurrentLinkedQueue<>();
    public int mBufferDataSeconds = 0;
    public int mDoubleBufferDataSeconds = 0;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SessionCacheInfos{mSessionId='");
        sb.append(this.mSessionId);
        sb.append('\'');
        sb.append(", mDomain='");
        sb.append(this.mDomain);
        sb.append('\'');
        sb.append(", mPlayTime=");
        sb.append(this.mPlayTime);
        sb.append(", mDownloadSpeed=");
        sb.append(this.mDownloadSpeed);
        sb.append(", mNetwork='");
        sb.append(this.mNetwork);
        sb.append('\'');
        sb.append(", mUpdate='");
        sb.append(this.mUpdate);
        sb.append('\'');
        sb.append(", mCreate='");
        sb.append(this.mCreate);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x01bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> T getValue(java.lang.String r6, T r7) {
        /*
            Method dump skipped, instructions count: 912
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.strategy.dataCenter.strategyData.model.SessionCacheInfos.getValue(java.lang.String, java.lang.Object):java.lang.Object");
    }
}
