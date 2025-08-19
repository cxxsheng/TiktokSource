package kotlin.jvm.internal;

import X.C0QZV;
import X.C0R9I;
import X.C2352701GwT;
import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS21S0000100_16 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0000100_16(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("type", "tool_performance_load_first_img_switching_tab");
        creativeMobEvent.appendParam("totaltime", aLambdaS21S0000100_16.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("clear_duration", aLambdaS21S0000100_16.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("verecord_effect_init_start", Long.valueOf(aLambdaS21S0000100_16.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("verecord_effect_init_finish", Long.valueOf(aLambdaS21S0000100_16.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("ve_set_surface", Long.valueOf(aLambdaS21S0000100_16.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("first_frame_v2", Long.valueOf(aLambdaS21S0000100_16.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("verecord_init_start", Long.valueOf(aLambdaS21S0000100_16.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("verecord_init_short_video_context", Long.valueOf(aLambdaS21S0000100_16.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("verecord_init_end", Long.valueOf(aLambdaS21S0000100_16.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("camera_start_preview", Long.valueOf(aLambdaS21S0000100_16.j0));
        path.param("param_pre_start_camera_preview", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS21S0000100_16.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        IPerfStepMonitor.IBuilder pathStart = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(pathStart, "$this$pathStart");
        pathStart.step("click_next", Long.valueOf(aLambdaS21S0000100_16.j0));
        pathStart.param("click_next", aLambdaS21S0000100_16.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        IPerfStepMonitor.IBuilder pathStart = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(pathStart, "$this$pathStart");
        pathStart.step("click_next", Long.valueOf(aLambdaS21S0000100_16.j0));
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(pathStart, "start_activity", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        IPerfStepMonitor.IBuilder pathStart = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(pathStart, "$this$pathStart");
        pathStart.step("click_next", Long.valueOf(aLambdaS21S0000100_16.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        IPerfStepMonitor.IBuilder pathStart = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(pathStart, "$this$pathStart");
        pathStart.step("click_next", Long.valueOf(aLambdaS21S0000100_16.j0));
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(pathStart, "start_activity", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("activity_on_create", Long.valueOf(aLambdaS21S0000100_16.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - aLambdaS21S0000100_16.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        C2352701GwT setState = (C2352701GwT) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2352701GwT.LIZ(setState, null, null, null, false, null, 0, aLambdaS21S0000100_16.j0, false, null, null, 1983);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        IPerfStepMonitor.IBuilder pathStart = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(pathStart, "$this$pathStart");
        pathStart.step("click_next", Long.valueOf(aLambdaS21S0000100_16.j0));
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(pathStart, "start_activity", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        IPerfStepMonitor.IBuilder pathStart = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(pathStart, "$this$pathStart");
        pathStart.step("click_next", Long.valueOf(aLambdaS21S0000100_16.j0));
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(pathStart, "start_activity", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        C0QZV setState = (C0QZV) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0QZV.LIZ(setState, null, null, null, null, null, null, false, 0, (int) aLambdaS21S0000100_16.j0, null, 1535);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        C0QZV setState = (C0QZV) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0QZV.LIZ(setState, null, null, null, null, null, null, false, 0, (int) aLambdaS21S0000100_16.j0, null, 1535);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("editor_first_frame_end", Long.valueOf(aLambdaS21S0000100_16.j0));
        path.pathEndWait("first_do_frame_end");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("current_storage", aLambdaS21S0000100_16.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("set_composer_nodes", Long.valueOf(aLambdaS21S0000100_16.j0));
        path.param("set_composer_nodes", aLambdaS21S0000100_16.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("open_camera", Long.valueOf(aLambdaS21S0000100_16.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("camera_open_success", Long.valueOf(aLambdaS21S0000100_16.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("camera_preview_success", Long.valueOf(aLambdaS21S0000100_16.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("camera_capture_first_frame_shown", Long.valueOf(aLambdaS21S0000100_16.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("verecord_gl_ready", Long.valueOf(aLambdaS21S0000100_16.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS21S0000100_16 aLambdaS21S0000100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS21S0000100_16.j0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[PreLoadEditResourceTask:run] duration: ");
        sb.append(jCurrentTimeMillis);
        C0R9I.LIZ(StringBuilderCache.release(sb));
        creativeMobEvent.appendParam("duration", jCurrentTimeMillis);
        return Unit.INSTANCE;
    }
}
