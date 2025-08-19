package com.ss.android.ugc.playerkit.session;

import X.C13OM;
import X.C13OS;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.simapicommon.model.SimMvmaf;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes36.dex */
public class Session {
    public boolean bytevc1;
    public double calcBitrate;
    public int cdnUrlCandidatesNum;
    public int codecType;
    public C13OM dashVideoModel;
    public float duration;
    public boolean isCurrentPlayer;
    public boolean isOpenSuperResolution;
    public boolean isSharpen;
    public boolean isStub;
    public boolean isSupportManualResolution;
    public boolean isUserSetSuperResolution;
    public String key;
    public SimMvmaf mvmaf;
    public PlayerConfig.Type playerType;
    public int preSharpen;
    public int preSuperResolution;
    public String selectDiffStrForSDK;
    public String sourceId;
    public C13OS state;
    public String uri;
    public String url;
    public SimVideoUrlModel urlModel;
    public int viewHeight;
    public int viewWidth;
    public static final Queue<Session> pool = new LinkedBlockingQueue(10);
    public static final Session DEFAULT = new Session(true);
    public float speed = -1.0f;
    public int blockCnt = -1;
    public int blockTime = -1;
    public int bitrate = -1;
    public int audioBitrate = -1;
    public double vqsOrigin = -1.0d;
    public long timeCostForSelectSDK = -1;
    public float playBitrate = -1.0f;
    public int playTime = -1;
    public int cacheSize = -1;
    public ManualResolution manualResolutionWhenPrepare = ManualResolution.Manual_Auto;

    public int getCodecType() {
        return this.codecType;
    }

    public boolean isStub() {
        return this.isStub;
    }

    public static Session instance() {
        Session sessionPoll = pool.poll();
        if (sessionPoll == null) {
            return new Session();
        }
        return sessionPoll;
    }

    public void recycle() {
        clear();
        pool.offer(this);
    }

    public Session() {
    }

    private void clear() {
        this.sourceId = null;
        this.uri = null;
        this.url = null;
        setCodecType(0);
        this.duration = 0.0f;
        this.speed = -1.0f;
        this.blockCnt = -1;
        this.blockTime = -1;
        this.bitrate = -1;
        this.playBitrate = -1.0f;
        this.playTime = -1;
        this.cacheSize = -1;
        this.playerType = null;
        this.isCurrentPlayer = false;
        this.urlModel = null;
        this.state = null;
        this.calcBitrate = 0.0d;
        this.isOpenSuperResolution = false;
        this.preSuperResolution = 0;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Session{key='");
        sb.append(this.key);
        sb.append('\'');
        sb.append(", sourceId='");
        sb.append(this.sourceId);
        sb.append('\'');
        sb.append(", uri='");
        sb.append(this.uri);
        sb.append('\'');
        sb.append(", url='");
        sb.append(this.url);
        sb.append('\'');
        sb.append(", codecType=");
        sb.append(this.codecType);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", speed=");
        sb.append(this.speed);
        sb.append(", blockCnt=");
        sb.append(this.blockCnt);
        sb.append(", blockTime=");
        sb.append(this.blockTime);
        sb.append(", bitrate=");
        sb.append(this.bitrate);
        sb.append(", calcBitrate=");
        sb.append(this.calcBitrate);
        sb.append(", playBitrate=");
        sb.append(this.playBitrate);
        sb.append(", playTime=");
        sb.append(this.playTime);
        sb.append(", cacheSize=");
        sb.append(this.cacheSize);
        sb.append(", playerType=");
        sb.append(this.playerType);
        sb.append(", isCurrentPlayer=");
        sb.append(this.isCurrentPlayer);
        sb.append(", urlModel=");
        sb.append(this.urlModel);
        sb.append(", state=");
        sb.append(this.state);
        sb.append(", isOpenSuperResolution=");
        sb.append(this.isOpenSuperResolution);
        sb.append(", preSuperResolution=");
        sb.append(this.preSuperResolution);
        sb.append(", isStub=");
        sb.append(this.isStub);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setCodecType(int i) {
        this.codecType = i;
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        this.bytevc1 = z;
    }

    public Session(boolean z) {
        this.isStub = z;
    }
}
