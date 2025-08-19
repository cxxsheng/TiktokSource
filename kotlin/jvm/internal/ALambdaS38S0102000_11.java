package kotlin.jvm.internal;

import X.C0JOQ;
import X.C475360Idn;
import android.hardware.display.VirtualDisplay;
import android.media.projection.MediaProjection;
import android.os.Handler;
import android.view.Surface;
import com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderService;
import com.bytedance.bdp.app.miniapp.business.security.SensitiveErrorCode;
import com.bytedance.bdp.app.miniapp.business.security.Status;
import com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnWindowResizeApiInvokeParamBuilder;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastService;
import com.minigame.merge.miniapp.livecast.core.reader.GameEngineFrameReader;
import com.tt.miniapp.livecast.core.MediaProjectorLiveCaster;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public class ALambdaS38S0102000_11 extends Lambda implements Function2 {
    public final int $t;
    public int i1;
    public int i2;
    public Object l0;

    public static VirtualDisplay com_tt_miniapp_livecast_core_MediaProjectorLiveCaster$startLiveCast$3_1980684955_android_media_projection_MediaProjection_createVirtualDisplay$0(MediaProjection mediaProjection, String str, int i, int i2, int i3, int i4, Surface surface, VirtualDisplay.Callback callback, Handler handler) {
        if (HeliosOptimize.shouldSkip(102107, mediaProjection)) {
            return mediaProjection.createVirtualDisplay(str, i, i2, i3, i4, surface, callback, handler);
        }
        Object[] objArr = {str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), surface, callback, handler};
        if (HeliosOptimize.shouldSkip(102107, mediaProjection, objArr)) {
            return mediaProjection.createVirtualDisplay(str, i, i2, i3, i4, surface, callback, handler);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;IIIILandroid/view/Surface;Landroid/hardware/display/VirtualDisplay$Callback;Landroid/os/Handler;)Landroid/hardware/display/VirtualDisplay;");
        extraInfo.setHashTokenValue(1980684955);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102107, "android/media/projection/MediaProjection", "createVirtualDisplay", mediaProjection, objArr, "android.hardware.display.VirtualDisplay", extraInfo);
        return resultPreInvoke.isIntercept() ? (VirtualDisplay) resultPreInvoke.getReturnValue() : mediaProjection.createVirtualDisplay(str, i, i2, i3, i4, surface, callback, handler);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS38S0102000_11 aLambdaS38S0102000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        String sonicViewId = (String) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(sonicViewId, "sonicViewId");
        return ((SonicRenderService) ((BdpAppContext) aLambdaS38S0102000_11.l0).getService(SonicRenderService.class)).getSonicViewSnapShot(sonicViewId, aLambdaS38S0102000_11.i2, aLambdaS38S0102000_11.i1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS38S0102000_11 aLambdaS38S0102000_11, Object obj, Object obj2) throws Throwable {
        Flow join = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (th == null) {
            OnWindowResizeApiInvokeParamBuilder onWindowResizeApiInvokeParamBuilderCreate = OnWindowResizeApiInvokeParamBuilder.create();
            onWindowResizeApiInvokeParamBuilderCreate.windowWidth(Integer.valueOf(aLambdaS38S0102000_11.i2));
            onWindowResizeApiInvokeParamBuilderCreate.windowHeight(Integer.valueOf(aLambdaS38S0102000_11.i1));
            return ((JscCoreService) aLambdaS38S0102000_11.l0).mJsc.sendJsonDataToJsCore("onWindowResize", onWindowResizeApiInvokeParamBuilderCreate.build().toJson().toJson());
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS38S0102000_11 aLambdaS38S0102000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((MiniGameLiveCastService) ((GameEngineFrameReader) aLambdaS38S0102000_11.l0).LIZ.getService(MiniGameLiveCastService.class)).bindLiveSurface(((GameEngineFrameReader) aLambdaS38S0102000_11.l0).LIZIZ, Integer.valueOf(aLambdaS38S0102000_11.i2), Integer.valueOf(aLambdaS38S0102000_11.i1));
        return ((GameEngineFrameReader) aLambdaS38S0102000_11.l0).LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS38S0102000_11 aLambdaS38S0102000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Surface surface = (Surface) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (surface != null) {
            MediaProjectorLiveCaster mediaProjectorLiveCaster = (MediaProjectorLiveCaster) aLambdaS38S0102000_11.l0;
            if (mediaProjectorLiveCaster.mVirtualDisplay == null) {
                MediaProjection mediaProjection = mediaProjectorLiveCaster.mMediaProjection;
                Intrinsics.checkNotNull(mediaProjection);
                mediaProjectorLiveCaster.mVirtualDisplay = com_tt_miniapp_livecast_core_MediaProjectorLiveCaster$startLiveCast$3_1980684955_android_media_projection_MediaProjection_createVirtualDisplay$0(mediaProjection, "MiniAppScreenCast", aLambdaS38S0102000_11.i2, aLambdaS38S0102000_11.i1, (int) DevicesUtil.getPixelRadio(((MediaProjectorLiveCaster) aLambdaS38S0102000_11.l0).getContext()), 16, surface, null, null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createVirtualDisplay surface:");
                sb.append(surface);
                BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
            }
            Object mLock = ((MediaProjectorLiveCaster) aLambdaS38S0102000_11.l0).getMLock();
            MediaProjectorLiveCaster mediaProjectorLiveCaster2 = (MediaProjectorLiveCaster) aLambdaS38S0102000_11.l0;
            synchronized (mLock) {
                mediaProjectorLiveCaster2.setLiveCasting(true);
            }
            return null;
        }
        throw new IllegalStateException("bind FrameReader surface error");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS38S0102000_11 aLambdaS38S0102000_11, Object obj, Object obj2) {
        int i;
        Integer numValueOf;
        Integer numValueOf2;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        int i2 = aLambdaS38S0102000_11.i1;
        if (i2 != 5) {
            if (i2 != 10) {
                if (i2 != 15) {
                    i = 0;
                } else {
                    ((SensitiveServiceImpl) aLambdaS38S0102000_11.l0).LJIILIIL(Status.DESTROYED);
                    ((SensitiveServiceImpl) aLambdaS38S0102000_11.l0).LJIIIIZZ().releaseACTrie();
                    i = 3;
                }
            } else {
                ((SensitiveServiceImpl) aLambdaS38S0102000_11.l0).LJIIIIZZ().degradeACTrie();
                i = 2;
            }
        } else {
            i = 1;
        }
        ((SensitiveServiceImpl) aLambdaS38S0102000_11.l0).o = new C0JOQ(i, aLambdaS38S0102000_11.i2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("warningLevel: ");
        C0JOQ c0joq = ((SensitiveServiceImpl) aLambdaS38S0102000_11.l0).o;
        if (c0joq != null) {
            numValueOf = Integer.valueOf(c0joq.LIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", totalPss: ");
        C0JOQ c0joq2 = ((SensitiveServiceImpl) aLambdaS38S0102000_11.l0).o;
        if (c0joq2 != null) {
            numValueOf2 = Integer.valueOf(c0joq2.LIZIZ);
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        sb.append(", status: ");
        sb.append(((SensitiveServiceImpl) aLambdaS38S0102000_11.l0).h);
        String strRelease = StringBuilderCache.release(sb);
        if (i > 1) {
            ((SensitiveServiceImpl) aLambdaS38S0102000_11.l0).p = new C475360Idn(SensitiveErrorCode.MEMORY_WARNING, strRelease, null);
        }
        BdpLogger.w("SensitiveManager", strRelease);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0102000_11(GameEngineFrameReader gameEngineFrameReader, int i, int i2, int i3) {
        super(2);
        this.$t = i3;
        this.l0 = gameEngineFrameReader;
        this.i2 = i;
        this.i1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0102000_11(BdpAppContext bdpAppContext, int i, int i2, int i3) {
        super(2);
        this.$t = i3;
        this.l0 = bdpAppContext;
        this.i2 = i;
        this.i1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0102000_11(MediaProjectorLiveCaster mediaProjectorLiveCaster, int i, int i2, int i3) {
        super(2);
        this.$t = i3;
        this.l0 = mediaProjectorLiveCaster;
        this.i2 = i;
        this.i1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0102000_11(int i, SensitiveServiceImpl sensitiveServiceImpl, int i2, int i3) {
        super(2);
        this.$t = i3;
        this.i1 = i;
        this.l0 = sensitiveServiceImpl;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0102000_11(int i, int i2, JscCoreService jscCoreService, int i3) {
        super(2);
        this.$t = i3;
        this.i2 = i;
        this.i1 = i2;
        this.l0 = jscCoreService;
    }
}
