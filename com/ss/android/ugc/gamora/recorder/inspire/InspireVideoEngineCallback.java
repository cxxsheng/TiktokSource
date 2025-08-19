package com.ss.android.ugc.gamora.recorder.inspire;

import X.C1797010wkq;
import X.C424230GdW;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.utils.Error;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class InspireVideoEngineCallback implements VideoEngineCallback {
    public final C1797010wkq a;
    public final Function2<String, Integer, Unit> b;
    public final Function3<Integer, C424230GdW, EventMapBuilder, Unit> c;
    public final Function4<Integer, C424230GdW, Integer, String, Unit> d;
    public final Function3<Integer, String, EventMapBuilder, Unit> e;
    public final Function2<Integer, C424230GdW, Unit> f;
    public final Function1<EventMapBuilder, Unit> g;

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ String getEncryptedLocalTime() {
        return VideoEngineCallback.CC.$default$getEncryptedLocalTime(this);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onABRPredictBitrate(int i, int i2) {
        VideoEngineCallback.CC.$default$onABRPredictBitrate(this, i, i2);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onAVBadInterlaced(Map map) {
        VideoEngineCallback.CC.$default$onAVBadInterlaced(this, map);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onBufferEnd(int i) {
        VideoEngineCallback.CC.$default$onBufferEnd(this, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback.CC.$default$onBufferingUpdate(this, tTVideoEngine, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback.CC.$default$onCurrentPlaybackTimeUpdate(this, tTVideoEngine, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onFirstFrameAfterSurfaceChanged(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onFirstFrameAfterSurfaceChanged(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onFrameAboutToBeRendered(TTVideoEngine tTVideoEngine, int i, long j, long j2, Map map) {
        VideoEngineCallback.CC.$default$onFrameAboutToBeRendered(this, tTVideoEngine, i, j, j2, map);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onFrameDraw(int i, Map map) {
        VideoEngineCallback.CC.$default$onFrameDraw(this, i, map);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onInfoIdChanged(int i) {
        VideoEngineCallback.CC.$default$onInfoIdChanged(this, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback.CC.$default$onLoadStateChanged(this, tTVideoEngine, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onPrepare(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onPrepare(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onPrepared(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onPrepared(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onReadyForDisplay(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onReadyForDisplay(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onRefreshSurface(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onSARChanged(int i, int i2) {
        VideoEngineCallback.CC.$default$onSARChanged(this, i, i2);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
        return VideoEngineCallback.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback.CC.$default$onStreamChanged(this, tTVideoEngine, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onVideoEngineAutoReleased(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback.CC.$default$onVideoEngineAutoReleased(this, tTVideoEngine, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
        VideoEngineCallback.CC.$default$onVideoSizeChanged(this, tTVideoEngine, i, i2);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onVideoStatusException(int i) {
        VideoEngineCallback.CC.$default$onVideoStatusException(this, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onVideoStreamBitrateChanged(Resolution resolution, int i) {
        VideoEngineCallback.CC.$default$onVideoStreamBitrateChanged(this, resolution, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onVideoURLRouteFailed(Error error, String str) {
        VideoEngineCallback.CC.$default$onVideoURLRouteFailed(this, error, str);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onCompletion(TTVideoEngine tTVideoEngine) {
        ToolsLogBusiness.RecordInspire recordInspire = ToolsLogBusiness.RecordInspire.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoEngineCallback#onCompletion, videoItem = ");
        sb.append(this.a);
        sb.append(", engine:");
        sb.append(System.identityHashCode(tTVideoEngine));
        sb.append(", ");
        ToolsLogUtil.i(recordInspire, "InspireVideoCoverController", StringBuilderCache.release(sb));
        if (tTVideoEngine != null) {
            tTVideoEngine.pause();
        }
        this.f.invoke(Integer.valueOf(this.a.LIZLLL), this.a.LIZJ);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onError(Error error) {
        Integer numValueOf;
        String str;
        String str2;
        int i;
        String str3;
        String str4;
        ToolsLogBusiness.RecordInspire recordInspire = ToolsLogBusiness.RecordInspire.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoEngineCallback#onError, videoItem = ");
        sb.append(this.a);
        sb.append(", errCode = ");
        if (error != null) {
            numValueOf = Integer.valueOf(error.code);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",  msg = ");
        if (error != null) {
            str = error.domain;
        } else {
            str = null;
        }
        sb.append(str);
        if (error != null) {
            str2 = error.description;
        } else {
            str2 = null;
        }
        sb.append(str2);
        ToolsLogUtil.e(recordInspire, "InspireVideoCoverController", StringBuilderCache.release(sb));
        Function3<Integer, String, EventMapBuilder, Unit> function3 = this.e;
        if (error != null) {
            i = error.code;
        } else {
            i = -1111;
        }
        Integer numValueOf2 = Integer.valueOf(i);
        StringBuilder sb2 = StringBuilderCache.get();
        if (error != null) {
            str3 = error.domain;
        } else {
            str3 = null;
        }
        sb2.append(str3);
        if (error != null) {
            str4 = error.description;
        } else {
            str4 = null;
        }
        sb2.append(str4);
        function3.invoke(numValueOf2, StringBuilderCache.release(sb2), null);
        this.b.invoke("", -1);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onRenderStart(TTVideoEngine tTVideoEngine) {
        ToolsLogBusiness.RecordInspire recordInspire = ToolsLogBusiness.RecordInspire.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoEngineCallback#onRenderStart, engine:");
        sb.append(System.identityHashCode(tTVideoEngine));
        sb.append(", videoItem = ");
        sb.append(this.a);
        ToolsLogUtil.i(recordInspire, "InspireVideoCoverController", StringBuilderCache.release(sb));
        C424230GdW c424230GdW = this.a.LIZJ;
        if (c424230GdW != null) {
            TextureView textureView = c424230GdW.a;
            final WeakReference weakReference = new WeakReference(c424230GdW);
            final ALambdaS919S0100000_35 aLambdaS919S0100000_35 = new ALambdaS919S0100000_35(this, 223);
            textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener(weakReference, aLambdaS919S0100000_35) { // from class: X.0M1A
                public final WeakReference<C424230GdW> a;
                public final Function1<C424230GdW, Unit> b;
                public final Function2<C424230GdW, SurfaceTexture, Unit> c;

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    this.b.invoke(this.a.get());
                    return true;
                }

                {
                    Intrinsics.checkNotNullParameter(weakReference, "viewHolder");
                    Intrinsics.checkNotNullParameter(aLambdaS919S0100000_35, "onSurfaceDestroyCallback");
                    this.a = weakReference;
                    this.b = aLambdaS919S0100000_35;
                    this.c = null;
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    Function2<C424230GdW, SurfaceTexture, Unit> function2 = this.c;
                    if (function2 != null) {
                        function2.invoke(this.a.get(), surface);
                    }
                }
            });
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 3) {
                    ToolsLogBusiness.RecordInspire recordInspire = ToolsLogBusiness.RecordInspire.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("videoEngineCallback#onPlaybackStateChanged 播放错误,  videoItem = ");
                    sb.append(this.a);
                    sb.append(",  engine:");
                    sb.append(System.identityHashCode(tTVideoEngine));
                    ToolsLogUtil.e(recordInspire, "InspireVideoCoverController", StringBuilderCache.release(sb));
                    this.e.invoke(3, "onPlaybackStateChanged playbackState = 3, play error", null);
                    return;
                }
                return;
            }
            ToolsLogBusiness.RecordInspire recordInspire2 = ToolsLogBusiness.RecordInspire.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("videoEngineCallback#onPlaybackStateChanged 正在播放，   videoItem = ");
            sb2.append(this.a);
            sb2.append(", engine:");
            sb2.append(System.identityHashCode(tTVideoEngine));
            ToolsLogUtil.d(recordInspire2, "InspireVideoCoverController", StringBuilderCache.release(sb2));
            Function3<Integer, C424230GdW, EventMapBuilder, Unit> function3 = this.c;
            Integer numValueOf = Integer.valueOf(this.a.LIZLLL);
            C424230GdW c424230GdW = this.a.LIZJ;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("engine", String.valueOf(System.identityHashCode(tTVideoEngine)));
            eventMapBuilderNewBuilder.appendParam("video_engine_callback", String.valueOf(System.identityHashCode(this)));
            function3.invoke(numValueOf, c424230GdW, eventMapBuilderNewBuilder);
            return;
        }
        ToolsLogBusiness.RecordInspire recordInspire3 = ToolsLogBusiness.RecordInspire.INSTANCE;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("videoEngineCallback#onPlaybackStateChanged 播放停止 , videoItem = ");
        sb3.append(this.a);
        sb3.append(", engine:");
        sb3.append(System.identityHashCode(tTVideoEngine));
        ToolsLogUtil.i(recordInspire3, "InspireVideoCoverController", StringBuilderCache.release(sb3));
        this.d.invoke(Integer.valueOf(this.a.LIZLLL), this.a.LIZJ, null, null);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onBufferStart(int i, int i2, int i3) {
        String strRelease;
        String strRelease2;
        String strRelease3;
        if (i != 0) {
            if (i != 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("未知卡顿 = ");
                sb.append(i);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "解码卡顿";
            }
        } else {
            strRelease = "网络卡顿";
        }
        if (i2 != 0) {
            if (i2 != 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("未知卡顿 = ");
                sb2.append(i2);
                strRelease2 = StringBuilderCache.release(sb2);
            } else {
                strRelease2 = "首帧后卡顿";
            }
        } else {
            strRelease2 = "首帧前卡顿";
        }
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("未知action = ");
                    sb3.append(i3);
                    strRelease3 = StringBuilderCache.release(sb3);
                } else {
                    strRelease3 = "切换分辨率";
                }
            } else {
                strRelease3 = "seek";
            }
        } else {
            strRelease3 = "正常播放过程中卡顿";
        }
        ToolsLogBusiness.RecordInspire recordInspire = ToolsLogBusiness.RecordInspire.INSTANCE;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("cover video [onBufferStart], reason = ");
        sb4.append(strRelease);
        sb4.append(", afterFirstFrame = ");
        sb4.append(strRelease2);
        sb4.append(", action = ");
        sb4.append(strRelease3);
        ToolsLogUtil.e(recordInspire, "InspireVideoCoverController", StringBuilderCache.release(sb4));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, strRelease);
        eventMapBuilderNewBuilder.appendParam("after_first_fram", strRelease2);
        eventMapBuilderNewBuilder.appendParam("action", strRelease3);
        eventMapBuilderNewBuilder.appendParam("video_engine_callback", String.valueOf(System.identityHashCode(this)));
        this.g.invoke(eventMapBuilderNewBuilder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InspireVideoEngineCallback(C1797010wkq videoItem, Function2<? super String, ? super Integer, Unit> onUpdatePlayingId, Function3<? super Integer, ? super C424230GdW, ? super EventMapBuilder, Unit> onVideoPlayCallback, Function4<? super Integer, ? super C424230GdW, ? super Integer, ? super String, Unit> onVideoStopCallback, Function3<? super Integer, ? super String, ? super EventMapBuilder, Unit> onVideoErrorCallback, Function2<? super Integer, ? super C424230GdW, Unit> onVideoCompleteCallback, Function1<? super EventMapBuilder, Unit> mobPlayStalled) {
        Intrinsics.checkNotNullParameter(videoItem, "videoItem");
        Intrinsics.checkNotNullParameter(onUpdatePlayingId, "onUpdatePlayingId");
        Intrinsics.checkNotNullParameter(onVideoPlayCallback, "onVideoPlayCallback");
        Intrinsics.checkNotNullParameter(onVideoStopCallback, "onVideoStopCallback");
        Intrinsics.checkNotNullParameter(onVideoErrorCallback, "onVideoErrorCallback");
        Intrinsics.checkNotNullParameter(onVideoCompleteCallback, "onVideoCompleteCallback");
        Intrinsics.checkNotNullParameter(mobPlayStalled, "mobPlayStalled");
        this.a = videoItem;
        this.b = onUpdatePlayingId;
        this.c = onVideoPlayCallback;
        this.d = onVideoStopCallback;
        this.e = onVideoErrorCallback;
        this.f = onVideoCompleteCallback;
        this.g = mobPlayStalled;
    }
}
