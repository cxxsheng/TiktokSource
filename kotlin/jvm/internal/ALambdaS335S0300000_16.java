package kotlin.jvm.internal;

import X.AbstractC2274651Dts;
import X.C0R56;
import X.C0R93;
import X.C0RA8;
import X.C1339120kqJ;
import X.C697930RJc;
import X.C698080RJr;
import X.C698410RKy;
import X.InterfaceC687500QrB;
import X.InterfaceC687510QrC;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionContext;
import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.asve.context.PreviewSize;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent;
import com.ss.android.ugc.aweme.livephoto.LivePhotoComponentFactory;
import com.ss.android.ugc.aweme.photo.jump.tasks.AICreationMainCameraTakePhotoByGLCacheTask;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordTakePhotoHd;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordTakePhotoHdPlan;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.machine.VideoRecordFlowMachine;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.AwemeRecordControlComponent;
import com.ss.android.ugc.aweme.shortvideo.shootmode.LiveBottomTabMob;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public class ALambdaS335S0300000_16 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final boolean LIZ$0(ShortVideoContext shortVideoContext, C0RA8<AwemeCaptureSessionKey> c0ra8) {
        if (C698410RKy.LIZJ(shortVideoContext)) {
            if (c0ra8 == AwemeCaptureSessionKey.TAKE_PHOTO || c0ra8 == AwemeCaptureSessionKey.QUICK_SHOOT || c0ra8 == AwemeCaptureSessionKey.RECORD_VIDEO) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS335S0300000_16 aLambdaS335S0300000_16, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((Throwable) obj, "<unused var>");
        AICreationMainCameraTakePhotoByGLCacheTask aICreationMainCameraTakePhotoByGLCacheTask = (AICreationMainCameraTakePhotoByGLCacheTask) aLambdaS335S0300000_16.l2;
        MapModeKtxKt.runOnUiThread(aICreationMainCameraTakePhotoByGLCacheTask, 500L, new ALambdaS290S0300000_16(aICreationMainCameraTakePhotoByGLCacheTask, (C697930RJc) aLambdaS335S0300000_16.l1, (C0R93) aLambdaS335S0300000_16.l0, 13));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS335S0300000_16 aLambdaS335S0300000_16, Object obj, Object obj2) {
        final int iIntValue = ((Number) obj).intValue();
        final boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        AppCompatActivity appCompatActivityLIZJ = ((VideoRecordFlowMachine) aLambdaS335S0300000_16.l2).LIZJ();
        final AwemeRecordControlComponent awemeRecordControlComponent = (AwemeRecordControlComponent) aLambdaS335S0300000_16.l1;
        final C0R56 c0r56 = (C0R56) aLambdaS335S0300000_16.l0;
        final VideoRecordFlowMachine videoRecordFlowMachine = (VideoRecordFlowMachine) aLambdaS335S0300000_16.l2;
        TimonTransmit.android_app_Activity_runOnUiThread(appCompatActivityLIZJ, new Runnable() { // from class: X.0R4h
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (zBooleanValue) {
                    awemeRecordControlComponent.B0(c0r56);
                    return;
                }
                awemeRecordControlComponent.u0(new C694070R4g(iIntValue));
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11768a, videoRecordFlowMachine.LIZJ());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start record failed, error code: ");
                sb.append(iIntValue);
                C0R50 c0r50 = new C0R50(StringBuilderCache.release(sb));
                c0r50.LIZ = 1;
                VideoRecordFlowMachine videoRecordFlowMachine2 = videoRecordFlowMachine;
                Intrinsics.checkNotNull(c0r50);
                videoRecordFlowMachine2.LJIJJ(c0r50);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS335S0300000_16 aLambdaS335S0300000_16, Object obj, Object obj2) {
        InterfaceC687510QrC shootModeManageApi = (InterfaceC687510QrC) obj;
        InterfaceC687500QrB shootModeApi = (InterfaceC687500QrB) obj2;
        Intrinsics.checkNotNullParameter(shootModeManageApi, "shootModeManageApi");
        Intrinsics.checkNotNullParameter(shootModeApi, "shootModeApi");
        new LiveBottomTabMob((ObjectContainer) aLambdaS335S0300000_16.l0, (ShortVideoContext) aLambdaS335S0300000_16.l2).LIZ();
        shootModeManageApi.Rv0((CameraShootMode) aLambdaS335S0300000_16.l1, shootModeApi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS335S0300000_16 aLambdaS335S0300000_16, Object obj, Object obj2) {
        PreviewRatio previewRatio;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        C0RA8 key = (C0RA8) obj;
        ICaptureSessionContext sessionContext = (ICaptureSessionContext) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(sessionContext, "sessionContext");
        int width = sessionContext.LIZLLL.getWidth();
        int iIntValue4 = 576;
        int iIntValue5 = OpenOptimizeTakePhotoMaxW.OPTION_W;
        if (width != 576 && width != 720) {
            if (width == 1080) {
                width = OpenOptimizeTakePhotoMaxW.OPTION_W;
            }
        } else {
            width = 576;
        }
        int width2 = sessionContext.LIZIZ.getWidth();
        if (width2 != 576 && width2 != 720) {
            iIntValue4 = width2 != 1080 ? width2 : OpenOptimizeTakePhotoMaxW.OPTION_W;
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DuetResolution: duet render video size from ");
        sb.append(sessionContext.LIZLLL.getWidth());
        sb.append(" to ");
        sb.append(width);
        ToolsLogUtil.i(c1339120kqJ, StringBuilderCache.release(sb));
        if (sessionContext.LIZJ.getWidth() <= 720) {
            iIntValue5 = sessionContext.LIZJ.getWidth();
        }
        Function0 function0 = (Function0) aLambdaS335S0300000_16.l1;
        if (function0 == null || (previewRatio = (PreviewRatio) function0.invoke()) == null) {
            previewRatio = sessionContext.LJ;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DuetResolution: duet preview video size from ");
        sb2.append(sessionContext.LIZJ.getWidth());
        sb2.append(" to ");
        sb2.append(iIntValue5);
        sb2.append("newRatio = ");
        sb2.append(previewRatio);
        ToolsLogUtil.i(c1339120kqJ, StringBuilderCache.release(sb2));
        Integer num = (Integer) aLambdaS335S0300000_16.l0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = width;
        }
        Integer num2 = (Integer) aLambdaS335S0300000_16.l0;
        if (num2 != null) {
            width = num2.intValue();
        }
        PreviewSize previewSize = new PreviewSize(iIntValue, (int) (width / previewRatio.getRatio()));
        Integer num3 = (Integer) aLambdaS335S0300000_16.l0;
        if (num3 != null) {
            iIntValue2 = num3.intValue();
        } else {
            iIntValue2 = iIntValue5;
        }
        Integer num4 = (Integer) aLambdaS335S0300000_16.l0;
        if (num4 != null) {
            iIntValue5 = num4.intValue();
        }
        PreviewSize previewSize2 = new PreviewSize(iIntValue2, (int) (iIntValue5 / previewRatio.getRatio()));
        Integer num5 = (Integer) aLambdaS335S0300000_16.l0;
        if (num5 != null) {
            iIntValue3 = num5.intValue();
        } else {
            iIntValue3 = iIntValue4;
        }
        Integer num6 = (Integer) aLambdaS335S0300000_16.l0;
        if (num6 != null) {
            iIntValue4 = num6.intValue();
        }
        PreviewSize previewSize3 = new PreviewSize(iIntValue3, (int) (iIntValue4 / previewRatio.getRatio()));
        Boolean boolValueOf3 = null;
        if (LIZ$0((ShortVideoContext) aLambdaS335S0300000_16.l2, key)) {
            boolean z = false;
            if (ToolsRecordTakePhotoHd.LIZ() && ((Number) ToolsRecordTakePhotoHdPlan.LIZ.getValue()).intValue() != 0) {
                z = true;
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        if (LIZ$0((ShortVideoContext) aLambdaS335S0300000_16.l2, key)) {
            boolValueOf2 = Boolean.valueOf(C698080RJr.LJ());
        } else {
            boolValueOf2 = null;
        }
        if (LIZ$0((ShortVideoContext) aLambdaS335S0300000_16.l2, key)) {
            boolValueOf3 = Boolean.valueOf(C698080RJr.LJFF());
        }
        return ICaptureSessionContext.LIZ(sessionContext, null, previewSize3, previewSize2, previewSize, previewRatio, null, null, null, null, null, null, null, boolValueOf, boolValueOf2, boolValueOf3, 8161);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0376  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS335S0300000_16 r23, java.lang.Object r24, java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 892
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS335S0300000_16.invoke$0(kotlin.jvm.internal.ALambdaS335S0300000_16, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS335S0300000_16(AICreationMainCameraTakePhotoByGLCacheTask aICreationMainCameraTakePhotoByGLCacheTask, C697930RJc c697930RJc, C0R93 c0r93, int i) {
        super(2);
        this.$t = i;
        this.l2 = aICreationMainCameraTakePhotoByGLCacheTask;
        this.l1 = c697930RJc;
        this.l0 = c0r93;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS335S0300000_16(ObjectContainer objectContainer, ShortVideoContext shortVideoContext, CameraShootMode cameraShootMode, int i) {
        super(2);
        this.$t = i;
        this.l0 = objectContainer;
        this.l2 = shortVideoContext;
        this.l1 = cameraShootMode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS335S0300000_16(VideoRecordFlowMachine videoRecordFlowMachine, AwemeRecordControlComponent awemeRecordControlComponent, C0R56 c0r56, int i) {
        super(2);
        this.$t = i;
        this.l2 = videoRecordFlowMachine;
        this.l1 = awemeRecordControlComponent;
        this.l0 = c0r56;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS335S0300000_16(LivePhotoComponentFactory livePhotoComponentFactory, AwemeLivePhotoComponent awemeLivePhotoComponent, AbstractC2274651Dts abstractC2274651Dts, int i) {
        super(2);
        this.$t = i;
        this.l2 = livePhotoComponentFactory;
        this.l0 = awemeLivePhotoComponent;
        this.l1 = abstractC2274651Dts;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS335S0300000_16(Function0 function0, Function0<? extends PreviewRatio> function02, Integer num, ShortVideoContext shortVideoContext) {
        super(2);
        this.$t = shortVideoContext;
        this.l1 = function0;
        this.l0 = function02;
        this.l2 = num;
    }
}
