package kotlin.jvm.internal;

import X.C0R8G;
import X.C0R8K;
import X.C0R93;
import X.C0R9E;
import X.C0RA8;
import X.C0RQZ;
import X.C0RUC;
import X.C0RUK;
import X.C1339120kqJ;
import X.C1G59;
import X.C698080RJr;
import X.C700740RTx;
import X.InterfaceC1357850lKW;
import X.InterfaceC692890Qzs;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionContext;
import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import com.bytedance.ilasdk.internal.ModelManager$DownloadModels$3$1;
import com.bytedance.ilasdk.jni.ModelDownloadCallback;
import com.bytedance.ilasdk.jni.ModelType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.asve.context.PreviewSize;
import com.ss.android.ugc.aweme.album.MvChoosePhotoScene;
import com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedConfig;
import com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent;
import com.ss.android.ugc.aweme.services.external.ability.IAVCameraService;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordTakePhotoHd;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordTakePhotoHdPlan;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.dylite.theme.ThemeTabLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.service.TakePhotoService;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes9.dex */
public class ALambdaS592S0200000_16 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS592S0200000_16(C0R8K c0r8k, ThemeTabLogicComponent themeTabLogicComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0r8k;
        this.l1 = themeTabLogicComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS592S0200000_16(Integer num, Integer num2, Function0<? extends PreviewRatio> function0) {
        super(2);
        this.$t = function0;
        this.l0 = num;
        this.l1 = num2;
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
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS592S0200000_16(MvChoosePhotoScene mvChoosePhotoScene, VideoImageMixedConfig videoImageMixedConfig, int i) {
        super(2);
        this.$t = i;
        this.l1 = mvChoosePhotoScene;
        this.l0 = videoImageMixedConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS592S0200000_16(C0R9E c0r9e, C0R93 c0r93, int i) {
        super(2);
        this.$t = i;
        this.l1 = c0r9e;
        this.l0 = c0r93;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS592S0200000_16 aLambdaS592S0200000_16, Object obj, Object obj2) {
        ((Boolean) obj2).booleanValue();
        C0R9E c0r9e = (C0R9E) aLambdaS592S0200000_16.l1;
        c0r9e.LIZIZ = (C0R8G) obj;
        ((C0R93) aLambdaS592S0200000_16.l0).LIZIZ(c0r9e, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS592S0200000_16(C700740RTx c700740RTx, C700740RTx c700740RTx2, C0RUC<C0RQZ, Void> c0ruc) {
        super(2);
        this.$t = c0ruc;
        this.l1 = c700740RTx;
        this.l0 = c700740RTx2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS592S0200000_16 aLambdaS592S0200000_16, Object obj, Object obj2) {
        Map localModelInfos = (Map) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(localModelInfos, "localModelInfos");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ModelManager$DownloadModels$3$1((Map) aLambdaS592S0200000_16.l1, (ModelDownloadCallback) aLambdaS592S0200000_16.l0, zBooleanValue, localModelInfos, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS592S0200000_16 aLambdaS592S0200000_16, Object obj, Object obj2) {
        String message;
        Exception exc = (Exception) obj2;
        ((C700740RTx) aLambdaS592S0200000_16.l1).LIZIZ.set(4);
        C700740RTx c700740RTx = (C700740RTx) aLambdaS592S0200000_16.l1;
        if (exc != null) {
            message = exc.getMessage();
        } else {
            message = null;
        }
        c700740RTx.LIZLLL = new C0RUK(exc, -1, message);
        ((C0RUC) aLambdaS592S0200000_16.l0).LIZIZ((C700740RTx) aLambdaS592S0200000_16.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS592S0200000_16 aLambdaS592S0200000_16, Object obj, Object obj2) {
        InterfaceC1357850lKW musicModel = (InterfaceC1357850lKW) obj;
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS86S1300000_16((C0R8K) aLambdaS592S0200000_16.l0, (ThemeTabLogicComponent) aLambdaS592S0200000_16.l1, musicModel, (String) obj2, 0));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS592S0200000_16(RecordStickerLogicComponent recordStickerLogicComponent, InterfaceC692890Qzs interfaceC692890Qzs, int i) {
        super(2);
        this.$t = i;
        this.l1 = recordStickerLogicComponent;
        this.l0 = interfaceC692890Qzs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS592S0200000_16 aLambdaS592S0200000_16, Object obj, Object obj2) {
        Effect effect = (Effect) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(effect, "effect");
        Function2<? super Effect, ? super Boolean, Unit> function2 = ((RecordStickerLogicComponent) aLambdaS592S0200000_16.l1).g.LJ;
        if (function2 != null) {
            function2.invoke(effect, Boolean.valueOf(zBooleanValue));
        }
        if (!zBooleanValue && !((Boolean) ((InterfaceC692890Qzs) aLambdaS592S0200000_16.l0).nA().getValue()).booleanValue() && ((IAVCameraService) ((RecordStickerLogicComponent) aLambdaS592S0200000_16.l1).o3.getValue()).canAddCameraWidgetPop(((RecordStickerLogicComponent) aLambdaS592S0200000_16.l1).b, "video_shoot_page", "effect", "collect_effect")) {
            ((IAVCameraService) ((RecordStickerLogicComponent) aLambdaS592S0200000_16.l1).o3.getValue()).openAddCameraWidgetPop(((RecordStickerLogicComponent) aLambdaS592S0200000_16.l1).b, "video_shoot_page", "effect", "collect_effect");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS592S0200000_16 aLambdaS592S0200000_16, Object obj, Object obj2) {
        C0R8G photoResult = (C0R8G) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(photoResult, "photoResult");
        if (photoResult.LJFF < 0) {
            AwemeLivePhotoComponent awemeLivePhotoComponent = (AwemeLivePhotoComponent) aLambdaS592S0200000_16.l1;
            if (awemeLivePhotoComponent.s == 0) {
                awemeLivePhotoComponent.s = 1;
            }
            Continuation continuation = (Continuation) aLambdaS592S0200000_16.l0;
            Object objCreateFailure = ResultKt.createFailure(new RuntimeException("take photo wrong"));
            Result.m1866constructorimpl(objCreateFailure);
            continuation.resumeWith(objCreateFailure);
        } else {
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("livephoto take photo extract frame: ");
            sb.append(str);
            C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
            if (str == null) {
                AwemeLivePhotoComponent awemeLivePhotoComponent2 = (AwemeLivePhotoComponent) aLambdaS592S0200000_16.l1;
                if (awemeLivePhotoComponent2.s == 0) {
                    awemeLivePhotoComponent2.s = 4;
                }
            }
            Continuation continuation2 = (Continuation) aLambdaS592S0200000_16.l0;
            Pair pair = new Pair(photoResult, str);
            Result.m1866constructorimpl(pair);
            continuation2.resumeWith(pair);
            AwemeLivePhotoComponent awemeLivePhotoComponent3 = (AwemeLivePhotoComponent) aLambdaS592S0200000_16.l1;
            if (!awemeLivePhotoComponent3.z.LIZLLL && !awemeLivePhotoComponent3.p) {
                ((AwemeLivePhotoComponent) aLambdaS592S0200000_16.l1).W0(false);
            }
        }
        ((AwemeLivePhotoComponent) aLambdaS592S0200000_16.l1).p1 = null;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS592S0200000_16(TakePhotoService takePhotoService, TakePhotoService.TakePhotoConfig takePhotoConfig, int i) {
        super(2);
        this.$t = i;
        this.l1 = takePhotoService;
        this.l0 = takePhotoConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS592S0200000_16 aLambdaS592S0200000_16, Object obj, Object obj2) {
        PreviewRatio previewRatio;
        C0RA8 key = (C0RA8) obj;
        ICaptureSessionContext sessionContext = (ICaptureSessionContext) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(sessionContext, "sessionContext");
        Function0 function0 = (Function0) aLambdaS592S0200000_16.l1;
        if (function0 == null || (previewRatio = (PreviewRatio) function0.invoke()) == null) {
            previewRatio = sessionContext.LJ;
        }
        return ICaptureSessionContext.LIZ(sessionContext, null, new PreviewSize(((Integer) aLambdaS592S0200000_16.l0).intValue(), (int) (((Integer) aLambdaS592S0200000_16.l0).intValue() / previewRatio.getRatio())), new PreviewSize(((Integer) aLambdaS592S0200000_16.l0).intValue(), (int) (((Integer) aLambdaS592S0200000_16.l0).intValue() / previewRatio.getRatio())), new PreviewSize(((Integer) aLambdaS592S0200000_16.l0).intValue(), (int) (((Integer) aLambdaS592S0200000_16.l0).intValue() / previewRatio.getRatio())), previewRatio, null, null, null, null, null, null, null, null, null, null, 65505);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS592S0200000_16 aLambdaS592S0200000_16, Object obj, Object obj2) {
        Bitmap bitmap;
        int i;
        int i2;
        boolean z;
        VEFrame vEFrame = (VEFrame) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (vEFrame != null) {
            bitmap = vEFrame.toBitmap();
        } else {
            bitmap = null;
        }
        ShortVideoContext shortVideoContext = ((TakePhotoService) aLambdaS592S0200000_16.l1).LIZJ;
        if (shortVideoContext != null && shortVideoContext.LJJJI()) {
            i = ((TakePhotoService.TakePhotoConfig) aLambdaS592S0200000_16.l0).LIZLLL;
        } else {
            i = ((TakePhotoService.TakePhotoConfig) aLambdaS592S0200000_16.l0).LIZJ;
        }
        ShortVideoContext shortVideoContext2 = ((TakePhotoService) aLambdaS592S0200000_16.l1).LIZJ;
        if (shortVideoContext2 != null && shortVideoContext2.LJJJI()) {
            i2 = ((TakePhotoService.TakePhotoConfig) aLambdaS592S0200000_16.l0).LIZJ;
        } else {
            i2 = ((TakePhotoService.TakePhotoConfig) aLambdaS592S0200000_16.l0).LIZLLL;
        }
        TakePhotoService.TakePhotoConfig takePhotoConfig = (TakePhotoService.TakePhotoConfig) aLambdaS592S0200000_16.l0;
        C0R8G c0r8g = new C0R8G(i, i2, takePhotoConfig.LJIIJ, bitmap, takePhotoConfig.LIZIZ, iIntValue, takePhotoConfig.LJIILLIIL, "two_frame", null, "infini_two_frame_origin", 256);
        if (bitmap != null) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        Integer numValueOf = Integer.valueOf(iIntValue);
        String str = ((TakePhotoService.TakePhotoConfig) aLambdaS592S0200000_16.l0).LJIILJJIL;
        C698080RJr.LIZIZ("two_frame", boolValueOf, numValueOf, str, str, false, true, false, "infini_two_frame_origin");
        ((TakePhotoService) aLambdaS592S0200000_16.l1).LJ(c0r8g, true, ((TakePhotoService.TakePhotoConfig) aLambdaS592S0200000_16.l0).LJIJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS592S0200000_16 aLambdaS592S0200000_16, Object obj, Object obj2) {
        int i;
        int i2;
        Bitmap bitmap = (Bitmap) obj;
        int iIntValue = ((Number) obj2).intValue();
        ShortVideoContext shortVideoContext = ((TakePhotoService) aLambdaS592S0200000_16.l1).LIZJ;
        boolean z = false;
        if (shortVideoContext != null && shortVideoContext.LJJJI()) {
            i = ((TakePhotoService.TakePhotoConfig) aLambdaS592S0200000_16.l0).LIZLLL;
        } else {
            i = ((TakePhotoService.TakePhotoConfig) aLambdaS592S0200000_16.l0).LIZJ;
        }
        ShortVideoContext shortVideoContext2 = ((TakePhotoService) aLambdaS592S0200000_16.l1).LIZJ;
        if (shortVideoContext2 != null && shortVideoContext2.LJJJI()) {
            i2 = ((TakePhotoService.TakePhotoConfig) aLambdaS592S0200000_16.l0).LIZJ;
        } else {
            i2 = ((TakePhotoService.TakePhotoConfig) aLambdaS592S0200000_16.l0).LIZLLL;
        }
        TakePhotoService.TakePhotoConfig takePhotoConfig = (TakePhotoService.TakePhotoConfig) aLambdaS592S0200000_16.l0;
        C0R8G c0r8g = new C0R8G(i, i2, takePhotoConfig.LJIIIZ, bitmap, takePhotoConfig.LIZIZ, iIntValue, takePhotoConfig.LJIILLIIL, "two_frame", null, "infini_two_frame_effect", 256);
        if (bitmap != null) {
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        Integer numValueOf = Integer.valueOf(iIntValue);
        String str = ((TakePhotoService.TakePhotoConfig) aLambdaS592S0200000_16.l0).LJIILJJIL;
        C698080RJr.LIZIZ("two_frame", boolValueOf, numValueOf, str, str, false, true, false, "infini_two_frame_effect");
        ((TakePhotoService) aLambdaS592S0200000_16.l1).LJ(c0r8g, true, ((TakePhotoService.TakePhotoConfig) aLambdaS592S0200000_16.l0).LJIJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS592S0200000_16 aLambdaS592S0200000_16, Object obj, Object obj2) {
        PreviewRatio previewRatio;
        C0RA8 key = (C0RA8) obj;
        ICaptureSessionContext sessionContext = (ICaptureSessionContext) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(sessionContext, "sessionContext");
        Function0 function0 = (Function0) aLambdaS592S0200000_16.l1;
        if (function0 == null || (previewRatio = (PreviewRatio) function0.invoke()) == null) {
            previewRatio = sessionContext.LJ;
        }
        return ICaptureSessionContext.LIZ(sessionContext, null, new PreviewSize(((Integer) aLambdaS592S0200000_16.l0).intValue(), (int) (((Integer) aLambdaS592S0200000_16.l0).intValue() / previewRatio.getRatio())), new PreviewSize(((Integer) aLambdaS592S0200000_16.l0).intValue(), (int) (((Integer) aLambdaS592S0200000_16.l0).intValue() / previewRatio.getRatio())), new PreviewSize(((Integer) aLambdaS592S0200000_16.l0).intValue(), (int) (((Integer) aLambdaS592S0200000_16.l0).intValue() / previewRatio.getRatio())), previewRatio, null, null, null, null, null, null, null, null, null, null, 65505);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS592S0200000_16 aLambdaS592S0200000_16, Object obj, Object obj2) {
        PreviewRatio previewRatio;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        C0RA8 key = (C0RA8) obj;
        ICaptureSessionContext sessionContext = (ICaptureSessionContext) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(sessionContext, "sessionContext");
        int width = sessionContext.LIZLLL.getWidth();
        int width2 = sessionContext.LIZIZ.getWidth();
        int width3 = sessionContext.LIZJ.getWidth();
        Function0 function0 = (Function0) aLambdaS592S0200000_16.l1;
        if (function0 == null || (previewRatio = (PreviewRatio) function0.invoke()) == null) {
            previewRatio = sessionContext.LJ;
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("contextProviderFactory_DuetResolution: duet preview video size from ");
        sb.append(sessionContext.LIZJ.getWidth());
        sb.append(" to ");
        sb.append(width3);
        sb.append("newRatio = ");
        sb.append(previewRatio.getDescription());
        ToolsLogUtil.i(c1339120kqJ, StringBuilderCache.release(sb));
        Integer num = (Integer) aLambdaS592S0200000_16.l0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = width;
        }
        Integer num2 = (Integer) aLambdaS592S0200000_16.l0;
        if (num2 != null) {
            width = num2.intValue();
        }
        PreviewSize previewSize = new PreviewSize(iIntValue, (int) (width / previewRatio.getRatio()));
        Integer num3 = (Integer) aLambdaS592S0200000_16.l0;
        if (num3 != null) {
            iIntValue2 = num3.intValue();
        } else {
            iIntValue2 = width3;
        }
        Integer num4 = (Integer) aLambdaS592S0200000_16.l0;
        if (num4 != null) {
            width3 = num4.intValue();
        }
        PreviewSize previewSize2 = new PreviewSize(iIntValue2, (int) (width3 / previewRatio.getRatio()));
        Integer num5 = (Integer) aLambdaS592S0200000_16.l0;
        if (num5 != null) {
            iIntValue3 = num5.intValue();
        } else {
            iIntValue3 = width2;
        }
        Integer num6 = (Integer) aLambdaS592S0200000_16.l0;
        if (num6 != null) {
            width2 = num6.intValue();
        }
        return ICaptureSessionContext.LIZ(sessionContext, null, new PreviewSize(iIntValue3, (int) (width2 / previewRatio.getRatio())), previewSize2, previewSize, previewRatio, null, null, null, null, null, null, null, null, null, null, 65505);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS592S0200000_16(Map map, Map<String, Pair<String, ModelType>> map2, ModelDownloadCallback modelDownloadCallback) {
        super(2);
        this.$t = modelDownloadCallback;
        this.l1 = map;
        this.l0 = map2;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS592S0200000_16 r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS592S0200000_16.invoke$1(kotlin.jvm.internal.ALambdaS592S0200000_16, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS592S0200000_16 aLambdaS592S0200000_16, Object obj, Object obj2) {
        PreviewRatio previewRatio;
        boolean z;
        PreviewRatio previewRatio2;
        C0RA8 key = (C0RA8) obj;
        ICaptureSessionContext sessionContext = (ICaptureSessionContext) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(sessionContext, "sessionContext");
        if (key != AwemeCaptureSessionKey.TAKE_PHOTO && key != AwemeCaptureSessionKey.QUICK_SHOOT && key != AwemeCaptureSessionKey.RECORD_VIDEO) {
            if (((Integer) aLambdaS592S0200000_16.l0) != null) {
                Function0 function0 = (Function0) aLambdaS592S0200000_16.l1;
                if (function0 == null || (previewRatio2 = (PreviewRatio) function0.invoke()) == null) {
                    previewRatio2 = sessionContext.LJ;
                }
                return ICaptureSessionContext.LIZ(sessionContext, null, new PreviewSize(((Integer) aLambdaS592S0200000_16.l0).intValue(), (int) (((Integer) aLambdaS592S0200000_16.l0).intValue() / previewRatio2.getRatio())), new PreviewSize(((Integer) aLambdaS592S0200000_16.l0).intValue(), (int) (((Integer) aLambdaS592S0200000_16.l0).intValue() / previewRatio2.getRatio())), new PreviewSize(((Integer) aLambdaS592S0200000_16.l0).intValue(), (int) (((Integer) aLambdaS592S0200000_16.l0).intValue() / previewRatio2.getRatio())), null, null, null, null, null, null, null, null, null, null, null, 65521);
            }
            return sessionContext;
        }
        boolean z2 = true;
        if (((Integer) aLambdaS592S0200000_16.l0) != null) {
            Function0 function02 = (Function0) aLambdaS592S0200000_16.l1;
            if (function02 == null || (previewRatio = (PreviewRatio) function02.invoke()) == null) {
                previewRatio = sessionContext.LJ;
            }
            if (ToolsRecordTakePhotoHd.LIZ() && ((Number) ToolsRecordTakePhotoHdPlan.LIZ.getValue()).intValue() != 0) {
                z = true;
            } else {
                z = false;
            }
            return ICaptureSessionContext.LIZ(sessionContext, null, new PreviewSize(((Integer) aLambdaS592S0200000_16.l0).intValue(), (int) (((Integer) aLambdaS592S0200000_16.l0).intValue() / previewRatio.getRatio())), new PreviewSize(((Integer) aLambdaS592S0200000_16.l0).intValue(), (int) (((Integer) aLambdaS592S0200000_16.l0).intValue() / previewRatio.getRatio())), new PreviewSize(((Integer) aLambdaS592S0200000_16.l0).intValue(), (int) (((Integer) aLambdaS592S0200000_16.l0).intValue() / previewRatio.getRatio())), null, null, null, null, null, null, null, null, Boolean.valueOf(z), Boolean.valueOf(C698080RJr.LJ()), Boolean.valueOf(C698080RJr.LJFF()), 8177);
        }
        if (!ToolsRecordTakePhotoHd.LIZ() || ((Number) ToolsRecordTakePhotoHdPlan.LIZ.getValue()).intValue() == 0) {
            z2 = false;
        }
        return ICaptureSessionContext.LIZ(sessionContext, null, null, null, null, null, null, null, null, null, null, null, null, Boolean.valueOf(z2), Boolean.valueOf(C698080RJr.LJ()), Boolean.valueOf(C698080RJr.LJFF()), 8191);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS592S0200000_16(AwemeLivePhotoComponent awemeLivePhotoComponent, AwemeLivePhotoComponent awemeLivePhotoComponent2, Continuation<? super Pair<C0R8G, String>> continuation) {
        super(2);
        this.$t = continuation;
        this.l1 = awemeLivePhotoComponent;
        this.l0 = awemeLivePhotoComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS592S0200000_16(Function0 function0, Function0<? extends PreviewRatio> function02, Integer num) {
        super(2);
        this.$t = num;
        this.l1 = function0;
        this.l0 = function02;
    }
}
