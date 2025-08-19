package kotlin.jvm.internal;

import X.C0G77;
import X.C0QU5;
import X.C0RPX;
import X.C683960QlT;
import X.InterfaceC383470Ety;
import X.InterfaceC685630QoA;
import X.InterfaceC691100Qwz;
import androidx.core.view.MotionEventCompat;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedMobEventHelper;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.editor.Audio;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPreview;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPublish;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordHDPhotoSwitchByTiming;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMobEventHelper;
import com.ss.android.ugc.aweme.shortvideo.live.LiveTabMobHelper;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.record.TakePhotoMode;
import com.ss.android.ugc.aweme.shortvideo.scan.base.ScanBEFViewState;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanBottomHintState;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanTitleState;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.PermissionUtils;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS67S1000000_16 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS67S1000000_16(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setAutoLoadMusicId(aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        ScanBEFViewState setState = (ScanBEFViewState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, aLambdaS67S1000000_16.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setAutoLoadMusicId(aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setAutoLoadMusicId(aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        C0QU5 setState = (C0QU5) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0QU5.LIZ(setState, null, aLambdaS67S1000000_16.s0, null, null, 13);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("plugin_type", "record_video");
        creativeMobEvent.appendParam("to_status", aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        ScanBottomHintState setState = (ScanBottomHintState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, aLambdaS67S1000000_16.s0, setState.hintVisibility, setState.hintToast);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        ScanTitleState setState = (ScanTitleState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.title, aLambdaS67S1000000_16.s0, setState.titleVisibility, setState.historyVisibility);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        ScanTitleState setState = (ScanTitleState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, aLambdaS67S1000000_16.s0, setState.subtitle, setState.titleVisibility, setState.historyVisibility);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InterfaceC685630QoA) it).Qc1(aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InterfaceC685630QoA) it).wW0(aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_method", aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        IFlowResultCallback it = (IFlowResultCallback) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.getCallbackTag(), aLambdaS67S1000000_16.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        IFlowControlService it = (IFlowControlService) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.getActionTag(), aLambdaS67S1000000_16.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        IFlowControlUIEditor it = (IFlowControlUIEditor) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.getUITag(), aLambdaS67S1000000_16.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        IFlowControlUIPreview it = (IFlowControlUIPreview) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.getUITag(), aLambdaS67S1000000_16.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        IFlowControlUIPublish it = (IFlowControlUIPublish) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.getUITag(), aLambdaS67S1000000_16.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        IPerfStepMonitor.IBuilder pathStart = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(pathStart, "$this$pathStart");
        pathStart.param("ratio", aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = VideoImageMixedMobEventHelper.LIZ(null);
        eventMapBuilderLIZ.appendParam("ai_upload_entrance", aLambdaS67S1000000_16.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("prop_id", aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("prop_id", aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("mv_id", aLambdaS67S1000000_16.s0);
        creativeMobEvent.appendParam("type", "toRequirePixelMaterial_1");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("mv_id", aLambdaS67S1000000_16.s0);
        creativeMobEvent.appendParam("type", "toRequirePixelMaterial_2");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("content_type", "native_text");
        creativeMobEvent.appendParam("enter_from", aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("content_type", "native_text");
        creativeMobEvent.appendParam("enter_from", aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("content_type", "native_text");
        creativeMobEvent.appendParam("enter_from", aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("content_type", "native_text");
        creativeMobEvent.appendParam("enter_from", aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("tag", aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_method", aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_method", aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("pop_name", aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((RecordRatioApiComponent) it).cQ(Ratio.valueOf(aLambdaS67S1000000_16.s0), null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC691100Qwz interfaceC691100Qwz = (InterfaceC691100Qwz) it;
        interfaceC691100Qwz.iG(TakePhotoMode.valueOf(aLambdaS67S1000000_16.s0));
        if (ToolsRecordHDPhotoSwitchByTiming.LIZ()) {
            interfaceC691100Qwz.wG();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("file_ext", aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = C683960QlT.LIZIZ;
        if (j <= 0) {
            j = LiveTabMobHelper.LIZLLL;
        }
        creativeMobEvent.appendParam("duration", jCurrentTimeMillis - j);
        creativeMobEvent.appendParam("shoot_way", aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Map<? extends String, ? extends String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", ScanMobHelper.LIZIZ()));
        String str = aLambdaS67S1000000_16.s0;
        if (str != null) {
            mapMutableMapOf.put("tab_name", str);
        }
        creativeMobEvent.appendParam(mapMutableMapOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Map<? extends String, ? extends String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", ScanMobHelper.LIZIZ()), TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - ScanMobHelper.LIZJ)));
        String str = aLambdaS67S1000000_16.s0;
        if (str != null) {
            mapMutableMapOf.put("tab_name", str);
        }
        creativeMobEvent.appendParam(mapMutableMapOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("permission_type", PermissionUtils.LIZJ(aLambdaS67S1000000_16.s0));
        creativeMobEvent.appendParam("permission_result", "confirm");
        creativeMobEvent.appendParam("isFromPermissionOpti", Boolean.TRUE);
        creativeMobEvent.appendParam("login_status", CreativeLoginDSLKt.LJI());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("permission_type", PermissionUtils.LIZJ(aLambdaS67S1000000_16.s0));
        creativeMobEvent.appendParam("permission_result", "deny");
        creativeMobEvent.appendParam("isFromPermissionOpti", Boolean.TRUE);
        creativeMobEvent.appendParam("login_status", CreativeLoginDSLKt.LJI());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_sync_page");
        creativeMobEvent.appendParam("shoot_way", StickPointMobEventHelper.LIZ);
        creativeMobEvent.appendParam("content_source", "upload");
        creativeMobEvent.appendParam("content_type", "sound_sync");
        creativeMobEvent.appendParam("creation_id", StickPointMobEventHelper.LIZIZ);
        creativeMobEvent.appendParam("tab_name", aLambdaS67S1000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS67S1000000_16 aLambdaS67S1000000_16, Object obj) {
        C0RPX recordStickerLogicComponent = (C0RPX) obj;
        Intrinsics.checkNotNullParameter(recordStickerLogicComponent, "$this$recordStickerLogicComponent");
        String str = aLambdaS67S1000000_16.s0;
        Intrinsics.checkNotNull(str);
        C0G77 c0g77 = new C0G77(str, true, false, false, 0, null, false, null, 0, null, null, null, false, null, false, false, false, 0, false, false, false, 0, 0, false, null, 0, null, null, null, null, false, -12, 3);
        recordStickerLogicComponent.getClass();
        recordStickerLogicComponent.LJFF = c0g77;
        return Unit.INSTANCE;
    }
}
