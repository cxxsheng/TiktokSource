package com.ss.android.videoshop.log;

import X.C0H0Z;
import X.C21600719Ys;
import X.C2330291G3k;
import X.C2330301G3l;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.ttvideoengine.model.VideoInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes47.dex */
public final class VideoTracer {
    public static final /* synthetic */ VideoTracer[] $VALUES;
    public static final VideoTracer INS;
    public boolean enable = true;
    public final int maxTraceNum = 3;
    public final int maxPrepareTraceNum = 5;
    public Map<PlayEntity, C2330301G3l> traceItemMap = new HashMap();
    public Map<PlayEntity, C2330301G3l> prepareTraceItemMap = new HashMap();
    public Queue<PlayEntity> playQueue = new LinkedList();
    public Queue<PlayEntity> prepareQueue = new LinkedList();

    public boolean isEnable() {
        return this.enable;
    }

    static {
        VideoTracer videoTracer = new VideoTracer();
        INS = videoTracer;
        $VALUES = new VideoTracer[]{videoTracer};
    }

    public static VideoTracer[] values() {
        return (VideoTracer[]) $VALUES.clone();
    }

    public synchronized List<C2330301G3l> getTraceInfoList() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        while (!this.playQueue.isEmpty()) {
            arrayList.add(this.traceItemMap.remove(this.playQueue.poll()));
        }
        return arrayList;
    }

    public void setEnable(boolean z) {
        this.enable = z;
    }

    public static VideoTracer valueOf(String str) {
        return (VideoTracer) Enum.valueOf(VideoTracer.class, str);
    }

    public final C2330301G3l LIZJ(PlayEntity playEntity) {
        if (this.traceItemMap.containsKey(playEntity)) {
            return this.traceItemMap.get(playEntity);
        }
        if (this.prepareTraceItemMap.containsKey(playEntity)) {
            return this.prepareTraceItemMap.get(playEntity);
        }
        return null;
    }

    public final boolean LIZLLL(PlayEntity playEntity, VideoTraceState videoTraceState) {
        PlayEntity playEntityPoll;
        if (playEntity == null) {
            return false;
        }
        if (!this.enable) {
            this.traceItemMap.clear();
            this.playQueue.clear();
            this.prepareQueue.clear();
            this.prepareTraceItemMap.clear();
            return false;
        }
        if (!this.playQueue.contains(playEntity)) {
            if (!this.prepareQueue.contains(playEntity)) {
                if (this.prepareQueue.size() >= 5) {
                    this.prepareTraceItemMap.remove(this.prepareQueue.poll());
                }
                this.prepareQueue.offer(playEntity);
                this.prepareTraceItemMap.put(playEntity, new C2330301G3l());
            }
            if (videoTraceState == VideoTraceState.LAYER_HOST_PLAY && (playEntityPoll = this.prepareQueue.poll()) != null) {
                if (this.playQueue.size() >= 3) {
                    this.traceItemMap.remove(this.playQueue.poll());
                }
                this.playQueue.offer(playEntityPoll);
                this.traceItemMap.put(playEntityPoll, this.prepareTraceItemMap.remove(playEntityPoll));
            }
        }
        if (!this.traceItemMap.containsKey(playEntity) && !this.prepareTraceItemMap.containsKey(playEntity)) {
            return false;
        }
        return true;
    }

    public synchronized void updateVolume(PlayEntity playEntity, float f, float f2) {
        if (!LIZLLL(playEntity, null)) {
            return;
        }
        LIZJ(playEntity);
    }

    public static void LIZIZ(C2330301G3l c2330301G3l, PlayEntity playEntity, VideoTraceState videoTraceState, VideoStateInquirer videoStateInquirer) {
        if (playEntity != null) {
            int i = C2330291G3k.LIZ[videoTraceState.ordinal()];
            if (i != 1) {
                if (i == 2 && videoStateInquirer != null) {
                    VideoInfo currentVideoInfo = videoStateInquirer.getCurrentVideoInfo();
                    if (currentVideoInfo != null) {
                        currentVideoInfo.getValueStr(7);
                        currentVideoInfo.getValueStr(8);
                        currentVideoInfo.getValueStr(6);
                    }
                    if (playEntity.isUseQualityToChooseVideoInfo()) {
                        videoStateInquirer.isCurrentAutoQuality();
                        return;
                    } else {
                        videoStateInquirer.getResolution();
                        return;
                    }
                }
                return;
            }
            if (playEntity.getVideoModel() != null) {
                new Pair("video_model", playEntity.getVideoId());
            } else if (!TextUtils.isEmpty(playEntity.getLocalUrl())) {
                new Pair("local_url", playEntity.getLocalUrl());
            } else if (!TextUtils.isEmpty(playEntity.getVideoUrl())) {
                new Pair("video_url", playEntity.getVideoUrl());
            } else {
                playEntity.getLocalVideoSource();
                new Pair("vid", playEntity.getVideoId());
            }
            playEntity.getTitle();
            playEntity.getTag();
        }
    }

    public synchronized void trace(PlayEntity playEntity, VideoTraceState videoTraceState, String str, Object obj, VideoStateInquirer videoStateInquirer) {
        if (!LIZLLL(playEntity, videoTraceState)) {
            return;
        }
        C2330301G3l c2330301G3lLIZJ = LIZJ(playEntity);
        if (c2330301G3lLIZJ != null) {
            List arrayList = c2330301G3lLIZJ.LIZ;
            LIZIZ(c2330301G3lLIZJ, playEntity, videoTraceState, videoStateInquirer);
            if (arrayList == null) {
                arrayList = new ArrayList();
                c2330301G3lLIZJ.LIZ = arrayList;
            }
            arrayList.add(new C0H0Z(videoTraceState, str, obj));
        }
    }

    public synchronized void updateTextureSize(PlayEntity playEntity, int i, int i2, int i3, int i4, float f, Context context) {
        VideoTraceState videoTraceState = VideoTraceState.TEXTURE_SIZE;
        if (!LIZLLL(playEntity, videoTraceState)) {
            return;
        }
        C2330301G3l c2330301G3lLIZJ = LIZJ(playEntity);
        if (c2330301G3lLIZJ != null) {
            List arrayList = c2330301G3lLIZJ.LIZ;
            if (arrayList == null) {
                arrayList = new ArrayList();
                c2330301G3lLIZJ.LIZ = arrayList;
            }
            int iLJ = C21600719Ys.LJ(context);
            int iLIZLLL = C21600719Ys.LIZLLL(context);
            int iLIZJ = C21600719Ys.LIZJ(context);
            if (i <= i3 && i2 <= i4 && iLIZJ != 1 && iLIZJ != 9 && iLIZJ != 0 && iLIZJ != 8) {
                Math.max(i3, i4);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("texture:[");
            sb.append(i);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(i2);
            sb.append("];parent:[");
            sb.append(i3);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(i4);
            sb.append("];screen:[");
            sb.append(iLJ);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(iLIZLLL);
            sb.append("];scale:");
            sb.append(f);
            arrayList.add(new C0H0Z(videoTraceState, StringBuilderCache.release(sb), null));
        }
    }
}
