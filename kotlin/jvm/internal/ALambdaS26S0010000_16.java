package kotlin.jvm.internal;

import X.C0QUF;
import X.C0R30;
import X.C681080Qgp;
import X.C682450Qj2;
import X.C684200Qlr;
import X.C684220Qlt;
import X.C684300Qm1;
import X.C691690Qxw;
import X.C693740R2z;
import X.InterfaceC383470Ety;
import X.InterfaceC685240QnX;
import X.InterfaceC685800QoR;
import X.InterfaceC685810QoS;
import X.InterfaceC686860Qq9;
import X.InterfaceC688380Qsb;
import X.InterfaceC689590QuY;
import X.InterfaceC690730QwO;
import X.InterfaceC705870Rfi;
import androidx.core.view.MotionEventCompat;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.ui_component.UI;
import com.ss.android.ugc.aweme.album.model.ChooseMediaState;
import com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedMobEventHelper;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.poi.content.viewmodel.PoiToolBarState;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordTakePhotoHdPlan;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoMultiModeState;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoSpeedState;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoTitleBarState;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMobEventHelper;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanBottomHintState;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanShootState;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanTitleState;
import com.ss.android.ugc.aweme.shortvideo.ui.component.RecordPermissionStates;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.toolbar.ToolbarState;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.component.preview.DraftPreviewState;
import com.ss.android.ugc.gamora.editor.corner.EditCornerState;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS26S0010000_16 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S0010000_16(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        VECameraSettings.Builder builder = (VECameraSettings.Builder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.setCameraAntiShake(aLambdaS26S0010000_16.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        VECameraSettings.Builder builder = (VECameraSettings.Builder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.setEnableCamera2Zsl(aLambdaS26S0010000_16.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        VECameraSettings.Builder builder = (VECameraSettings.Builder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.setEnableTakePicture4VideoMode(aLambdaS26S0010000_16.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        VECameraSettings.Builder builder = (VECameraSettings.Builder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.setEnableZslStrategy(aLambdaS26S0010000_16.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        VEVideoEncodeSettings.Builder it = (VEVideoEncodeSettings.Builder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.enableRecordingMp4(aLambdaS26S0010000_16.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        VEVideoEncodeSettings.Builder it = (VEVideoEncodeSettings.Builder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.enableRecordingMp4(aLambdaS26S0010000_16.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        C684300Qm1 setState = (C684300Qm1) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C684300Qm1.LIZ(setState, aLambdaS26S0010000_16.z0, false, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        C684300Qm1 setState = (C684300Qm1) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C684300Qm1.LIZ(setState, false, aLambdaS26S0010000_16.z0, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        C684300Qm1 setState = (C684300Qm1) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C684300Qm1.LIZ(setState, aLambdaS26S0010000_16.z0, false, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = VideoImageMixedMobEventHelper.LIZ(null);
        eventMapBuilderLIZ.appendParam("click_type", !aLambdaS26S0010000_16.z0 ? 1 : 0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.param("use_fragment", aLambdaS26S0010000_16.z0);
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "start_activity", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.param("use_fragment", aLambdaS26S0010000_16.z0);
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "start_activity", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.param("use_fragment", aLambdaS26S0010000_16.z0);
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "start_activity", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.param("use_fragment", aLambdaS26S0010000_16.z0);
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "start_activity", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        InterfaceC705870Rfi finish = (InterfaceC705870Rfi) obj;
        Intrinsics.checkNotNullParameter(finish, "$this$finish");
        finish.param("use_cache", aLambdaS26S0010000_16.z0 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        UI c693740R2z;
        PoiToolBarState setState = (PoiToolBarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (aLambdaS26S0010000_16.z0) {
            c693740R2z = new C0R30();
        } else {
            c693740R2z = new C693740R2z();
        }
        return setState.copy(c693740R2z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        C681080Qgp setState = (C681080Qgp) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C681080Qgp.LIZ(setState, null, aLambdaS26S0010000_16.z0, false, null, false, 61);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        CutVideoMultiModeState setState = (CutVideoMultiModeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.value, setState.showAnimateEvent, new JediBooleanEvent(aLambdaS26S0010000_16.z0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        CutVideoMultiModeState setState = (CutVideoMultiModeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.value, new JediBooleanEvent(aLambdaS26S0010000_16.z0), setState.dismissAnimateEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        CutVideoSpeedState setState = (CutVideoSpeedState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(Boolean.valueOf(aLambdaS26S0010000_16.z0), setState.visible);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        CutVideoSpeedState setState = (CutVideoSpeedState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.enable, Boolean.valueOf(aLambdaS26S0010000_16.z0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        CutVideoTitleBarState setState = (CutVideoTitleBarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.backVisible, setState.nextVisible, setState.backEnable, setState.nextEnable, new JediBooleanEvent(aLambdaS26S0010000_16.z0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        CutVideoTitleBarState setState = (CutVideoTitleBarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.backVisible, setState.nextVisible, Boolean.valueOf(aLambdaS26S0010000_16.z0), setState.nextEnable, setState.animateTitleBarEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        CutVideoTitleBarState setState = (CutVideoTitleBarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(Boolean.valueOf(aLambdaS26S0010000_16.z0), setState.nextVisible, setState.backEnable, setState.nextEnable, setState.animateTitleBarEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        CutVideoTitleBarState setState = (CutVideoTitleBarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.backVisible, setState.nextVisible, setState.backEnable, Boolean.valueOf(aLambdaS26S0010000_16.z0), setState.animateTitleBarEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        CutVideoTitleBarState setState = (CutVideoTitleBarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.backVisible, Boolean.valueOf(aLambdaS26S0010000_16.z0), setState.backEnable, setState.nextEnable, setState.animateTitleBarEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJIILLIIL = StickPointMobEventHelper.LJIILLIIL(aLambdaS26S0010000_16.z0);
        eventMapBuilderLJIILLIIL.appendParam("edit_way", "click");
        creativeMobEvent.appendParam(eventMapBuilderLJIILLIIL.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(StickPointMobEventHelper.LJIILLIIL(aLambdaS26S0010000_16.z0).builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(StickPointMobEventHelper.LJIILLIIL(aLambdaS26S0010000_16.z0).builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(StickPointMobEventHelper.LJIILLIIL(aLambdaS26S0010000_16.z0).builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        StickPointMobEventHelper.LJIILLIIL(aLambdaS26S0010000_16.z0).appendParam("edit_way", "press");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        ScanBottomHintState setState = (ScanBottomHintState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.hint, Boolean.valueOf(aLambdaS26S0010000_16.z0), setState.hintToast);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        C684220Qlt setState = (C684220Qlt) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = aLambdaS26S0010000_16.z0;
        setState.getClass();
        return new C684220Qlt(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        C684220Qlt setState = (C684220Qlt) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = aLambdaS26S0010000_16.z0;
        setState.getClass();
        return new C684220Qlt(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        ScanShootState setState = (ScanShootState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, Boolean.valueOf(aLambdaS26S0010000_16.z0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        ScanTitleState setState = (ScanTitleState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.title, setState.subtitle, setState.titleVisibility, Boolean.valueOf(aLambdaS26S0010000_16.z0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        ScanTitleState setState = (ScanTitleState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.title, setState.subtitle, Boolean.valueOf(aLambdaS26S0010000_16.z0), setState.historyVisibility);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        C684200Qlr setState = (C684200Qlr) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = aLambdaS26S0010000_16.z0;
        Pair<Integer, Integer> orientationState = setState.LIZ;
        setState.getClass();
        Intrinsics.checkNotNullParameter(orientationState, "orientationState");
        return new C684200Qlr(z, orientationState);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_post_page");
        if (aLambdaS26S0010000_16.z0) {
            str = "open";
        } else {
            str = "close";
        }
        creativeMobEvent.appendParam("to_status", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InterfaceC690730QwO) it).h9(aLambdaS26S0010000_16.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InterfaceC686860Qq9) it).L7(aLambdaS26S0010000_16.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InterfaceC685810QoS) it).IH0().Ki(aLambdaS26S0010000_16.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InterfaceC688380Qsb) it).Kf0(aLambdaS26S0010000_16.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InterfaceC689590QuY) it).LJJIIJ(aLambdaS26S0010000_16.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InterfaceC685800QoR) it).LJJIIJ(aLambdaS26S0010000_16.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        RecordPermissionStates setState = (RecordPermissionStates) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.cameraPermissionState, aLambdaS26S0010000_16.z0, setState.externalStoragePermissionState, setState.allPermissionGrantedState);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        RecordPermissionStates setState = (RecordPermissionStates) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(aLambdaS26S0010000_16.z0, setState.audioPermissionState, setState.externalStoragePermissionState, setState.allPermissionGrantedState);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        RecordPermissionStates setState = (RecordPermissionStates) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.cameraPermissionState, setState.audioPermissionState, aLambdaS26S0010000_16.z0, setState.allPermissionGrantedState);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("success", !aLambdaS26S0010000_16.z0 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("success", !aLambdaS26S0010000_16.z0 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("success", !aLambdaS26S0010000_16.z0 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        InterfaceC705870Rfi step = (InterfaceC705870Rfi) obj;
        Intrinsics.checkNotNullParameter(step, "$this$step");
        step.param("use_cache", aLambdaS26S0010000_16.z0 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        InterfaceC705870Rfi step = (InterfaceC705870Rfi) obj;
        Intrinsics.checkNotNullParameter(step, "$this$step");
        step.param("use_cache", aLambdaS26S0010000_16.z0 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        DraftPreviewState setState = (DraftPreviewState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.draftList, setState.currentDraft, setState.currentEditModel, aLambdaS26S0010000_16.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        EditCornerState setState = (EditCornerState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(Boolean.valueOf(aLambdaS26S0010000_16.z0), setState.topMargin, setState.bottomMargin, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        C682450Qj2 setState = (C682450Qj2) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C682450Qj2.LIZ(setState, null, null, null, aLambdaS26S0010000_16.z0, false, 23);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = VideoImageMixedMobEventHelper.LIZ(null);
        if (aLambdaS26S0010000_16.z0) {
            str = "multiple";
        } else {
            str = "single";
        }
        eventMapBuilderLIZ.appendParam("to_status", str);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = VideoImageMixedMobEventHelper.LIZ(Boolean.valueOf(aLambdaS26S0010000_16.z0));
        eventMapBuilderLIZ.appendParam("edit_way", "click");
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = StickPointMobEventHelper.LIZ();
        if (aLambdaS26S0010000_16.z0) {
            str = "sync_on";
        } else {
            str = "sync_off";
        }
        eventMapBuilderLIZ.appendParam("to_status", str);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        UI c693740R2z;
        ScanBottomHintState setState = (ScanBottomHintState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (aLambdaS26S0010000_16.z0) {
            c693740R2z = new C0R30();
        } else {
            c693740R2z = new C693740R2z();
        }
        return setState.copy(c693740R2z, setState.hint, setState.hintVisibility, setState.hintToast);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        C0QUF setState = (C0QUF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0QUF.LIZ(setState, null, null, null, null, null, null, null, null, null, aLambdaS26S0010000_16.z0, null, null, null, null, null, null, null, null, null, null, null, null, 4193791);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        VECameraSettings.Builder it = (VECameraSettings.Builder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS26S0010000_16.z0) {
            if (ToolsRecordTakePhotoHdPlan.LIZ()) {
                it.setEnableTakePicture4VideoMode(true, true);
                it.setEnableZslStrategy(true);
            } else {
                it.setEnableTakePicture4VideoMode(true, true);
                it.setEnableCamera2Zsl(true);
            }
        } else if (ToolsRecordTakePhotoHdPlan.LIZ()) {
            it.setEnableTakePicture4VideoMode(false, true);
            it.setEnableZslStrategy(false);
        } else {
            it.setEnableTakePicture4VideoMode(false, true);
            it.setEnableCamera2Zsl(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        C0QUF setState = (C0QUF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0QUF.LIZ(setState, null, null, null, null, null, null, null, null, null, false, Boolean.valueOf(aLambdaS26S0010000_16.z0), null, null, null, null, null, null, null, null, null, null, null, 4193279);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        C0QUF setState = (C0QUF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0QUF.LIZ(setState, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, Boolean.valueOf(aLambdaS26S0010000_16.z0), null, null, null, null, null, null, 4161535);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC685240QnX interfaceC685240QnX = (InterfaceC685240QnX) it;
        if (aLambdaS26S0010000_16.z0) {
            interfaceC685240QnX.tc1(-((int) UIUtils.dip2Px(56.0f)), false);
        } else {
            interfaceC685240QnX.tc1(-((int) UIUtils.dip2Px(16.0f)), false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC685240QnX interfaceC685240QnX = (InterfaceC685240QnX) it;
        if (aLambdaS26S0010000_16.z0) {
            interfaceC685240QnX.tc1(-((int) UIUtils.dip2Px(56.0f)), false);
        } else {
            interfaceC685240QnX.tc1(-((int) UIUtils.dip2Px(16.0f)), false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        UI c693740R2z;
        ToolbarState setState = (ToolbarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (aLambdaS26S0010000_16.z0) {
            c693740R2z = new C0R30();
        } else {
            c693740R2z = new C693740R2z();
        }
        return setState.copy(c693740R2z, setState.morePageState, setState.hasMoreState, setState.hasDecorationState, setState.visibleCount);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        C691690Qxw setState = (C691690Qxw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C691690Qxw.LIZ(setState, null, null, null, null, new JediBooleanEvent(aLambdaS26S0010000_16.z0), null, null, null, null, null, null, null, 8175);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        C691690Qxw setState = (C691690Qxw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C691690Qxw.LIZ(setState, null, null, null, null, new JediBooleanEvent(aLambdaS26S0010000_16.z0), null, null, null, null, null, null, null, 8175);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        C0QUF setState = (C0QUF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0QUF.LIZ(setState, null, null, null, null, null, null, null, null, null, false, null, Boolean.valueOf(aLambdaS26S0010000_16.z0), null, null, null, null, null, null, null, null, null, null, 4192255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = VideoImageMixedMobEventHelper.LIZ(Boolean.valueOf(aLambdaS26S0010000_16.z0));
        eventMapBuilderLIZ.appendParam("edit_way", "press");
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS26S0010000_16 aLambdaS26S0010000_16, Object obj) {
        ChooseMediaState setState = (ChooseMediaState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.selectMediaState, setState.unSelectMediaState, setState.previewMediaState, setState.changeLivePhotoState, setState.changeSlotLivePhotoState, setState.openedChooseMediaPage, setState.photoMediaList, setState.videoMediaList, setState.allMediaList, setState.previewNextBtnState, setState.previewNextBtnClickState, setState.previewNextBtnMediaState, setState.previewDockerState, setState.previewDockerInitMediaList, setState.previewDockerAddMediaState, setState.previewDockerDelMediaState, setState.previewDockerSwapState, setState.previewSwapState, setState.previewSmartBtnState, setState.previewSmartBtnClickState, new JediBooleanEvent(aLambdaS26S0010000_16.z0), setState.previewSmartBtnMediaState, setState.permissionState, setState.firstFrameState, setState.showDialogState, setState.previewNoteBtnMediaState, setState.previewNoteBtnClickState, setState.unSelectMultipleMediaState, setState.previewDockerDelMultipleMediaState, setState.editMediaModelState, setState.originPicState);
    }
}
