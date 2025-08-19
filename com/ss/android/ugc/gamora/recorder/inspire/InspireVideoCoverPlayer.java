package com.ss.android.ugc.gamora.recorder.inspire;

import X.C1797010wkq;
import X.C2248641Ct1;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class InspireVideoCoverPlayer {
    public final Context LIZ;
    public final Function1<C1797010wkq, VideoEngineCallback> LIZIZ;
    public final HashMap<String, TTVideoEngine> LIZJ;

    public final void LIZIZ() {
        for (Map.Entry<String, TTVideoEngine> entry : this.LIZJ.entrySet()) {
            entry.getValue().stop();
            entry.getValue().release();
        }
        this.LIZJ.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InspireVideoCoverPlayer(Context context, Function1<? super C1797010wkq, ? extends VideoEngineCallback> getVideoEngineCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(getVideoEngineCallback, "getVideoEngineCallback");
        this.LIZ = context;
        this.LIZIZ = getVideoEngineCallback;
        this.LIZJ = new HashMap<>();
        TTVideoEngineLog.turnOn(1, 1);
    }

    public final void LIZJ(int i, Integer num, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        TTVideoEngine tTVideoEngine = this.LIZJ.get(id);
        if (num != null) {
            if (tTVideoEngine != null) {
                tTVideoEngine.seekTo(num.intValue(), new SeekCompletionListener() { // from class: X.0wkt
                    @Override // com.ss.ttvideoengine.SeekCompletionListener
                    public final void onCompletion(boolean z) {
                    }
                });
                tTVideoEngine.play();
            }
        } else if (tTVideoEngine != null) {
            tTVideoEngine.play();
        }
        ToolsLogBusiness.RecordInspire recordInspire = ToolsLogBusiness.RecordInspire.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[player replay].....id = ");
        sb.append(id);
        sb.append(", pos = ");
        sb.append(i);
        sb.append(", currentVideoEngine = ");
        sb.append(System.identityHashCode(tTVideoEngine));
        ToolsLogUtil.d(recordInspire, "InspireVideoCoverPlayer", StringBuilderCache.release(sb));
    }

    public final void LIZ(final String str, final C1797010wkq item, final TextureView textureView) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (textureView != null) {
            if (textureView.isAvailable() && textureView.getSurfaceTexture() != null) {
                Surface surface = new Surface(textureView.getSurfaceTexture());
                TTVideoEngine tTVideoEngine = this.LIZJ.get(item.LIZ);
                if (tTVideoEngine != null) {
                    C2248641Ct1.LIZIZ(new ALambdaS560S0200000_35(item, tTVideoEngine, 63));
                    LIZLLL(tTVideoEngine, item, surface, textureView);
                } else {
                    tTVideoEngine = new TTVideoEngine(this.LIZ, 0);
                    tTVideoEngine.setIntOption(BalanceExecutionNormalLow.ID, 1);
                    tTVideoEngine.setIntOption(320, 1);
                    LIZLLL(tTVideoEngine, item, surface, textureView);
                    this.LIZJ.put(item.LIZ, tTVideoEngine);
                    C2248641Ct1.LIZIZ(new ALambdaS560S0200000_35(item, tTVideoEngine, 64));
                }
                if (str != null) {
                    tTVideoEngine.setDirectURL(str);
                    tTVideoEngine.setIsMute(true);
                    tTVideoEngine.play();
                    ToolsLogBusiness.RecordInspire recordInspire = ToolsLogBusiness.RecordInspire.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[player play]....id = ");
                    sb.append(item.LIZ);
                    sb.append("...pos = ");
                    sb.append(item.LIZLLL);
                    sb.append(", videoEngine = ");
                    sb.append(System.identityHashCode(tTVideoEngine));
                    ToolsLogUtil.d(recordInspire, "InspireVideoCoverPlayer", StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0wkr
                @Override // android.view.TextureView.SurfaceTextureListener
                public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface2) {
                    Intrinsics.checkNotNullParameter(surface2, "surface");
                    return true;
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureSizeChanged(SurfaceTexture surface2, int i, int i2) {
                    Intrinsics.checkNotNullParameter(surface2, "surface");
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureUpdated(SurfaceTexture surface2) {
                    Intrinsics.checkNotNullParameter(surface2, "surface");
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureAvailable(SurfaceTexture surface2, int i, int i2) {
                    Intrinsics.checkNotNullParameter(surface2, "surface");
                    ToolsLogUtil.d(ToolsLogBusiness.RecordInspire.INSTANCE, "InspireVideoCoverPlayer", "[play] onSurfaceTextureAvailable");
                    this.a.LIZ(str, item, textureView);
                    TextureView textureView2 = textureView;
                    if (textureView2 != null) {
                        textureView2.setSurfaceTextureListener(null);
                    }
                }
            });
        }
        ToolsLogUtil.e(ToolsLogBusiness.RecordInspire.INSTANCE, "InspireVideoCoverPlayer", "[play] textureView.surfaceTexture is null");
    }

    public final void LIZLLL(TTVideoEngine tTVideoEngine, C1797010wkq c1797010wkq, Surface surface, TextureView textureView) {
        int i;
        Object tag = textureView.getTag(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(tTVideoEngine.getContext().getResources(), "record_inspire_video_cover_view_scale_type", "id", tTVideoEngine.getContext().getPackageName()));
        if (!Intrinsics.areEqual(tag, ScalingUtils.ScaleType.FIT_CENTER) && Intrinsics.areEqual(tag, ScalingUtils.ScaleType.CENTER_CROP)) {
            i = 2;
        } else {
            i = 0;
        }
        tTVideoEngine.setIntOption(509, 1);
        tTVideoEngine.setIntOption(203, 1);
        tTVideoEngine.setIntOption(954, 262144);
        tTVideoEngine.setLooping(true);
        tTVideoEngine.setIntOption(4, i);
        tTVideoEngine.setSurface(surface);
        VideoEngineCallback videoEngineCallbackInvoke = this.LIZIZ.invoke(c1797010wkq);
        C2248641Ct1.LIZIZ(new ALambdaS560S0200000_35(tTVideoEngine, c1797010wkq, 65));
        tTVideoEngine.setVideoEngineCallback(videoEngineCallbackInvoke);
    }
}
