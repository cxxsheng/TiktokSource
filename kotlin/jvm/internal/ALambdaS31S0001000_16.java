package kotlin.jvm.internal;

import X.C0QU5;
import X.C0QUF;
import X.C0QUG;
import X.C0QZV;
import X.C2268221DjV;
import X.C680130QfI;
import X.C696810REu;
import X.InterfaceC383470Ety;
import X.InterfaceC685800QoR;
import X.InterfaceC688650Qt2;
import X.InterfaceC705870Rfi;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.duet.DuetLayoutModeState;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.helper.MultiEditMobEventHelper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.corner.EditCornerState;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS31S0001000_16 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0001000_16(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        InterfaceC685800QoR newBottomTabRootApi = (InterfaceC685800QoR) obj;
        Intrinsics.checkNotNullParameter(newBottomTabRootApi, "newBottomTabRootApi");
        newBottomTabRootApi.LLLLILI(aLambdaS31S0001000_16.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        InterfaceC685800QoR newBottomTabRootApi = (InterfaceC685800QoR) obj;
        Intrinsics.checkNotNullParameter(newBottomTabRootApi, "newBottomTabRootApi");
        newBottomTabRootApi.LLLLILI(aLambdaS31S0001000_16.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS31S0001000_16.i0 && (it instanceof DuxAccountActionButton)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS31S0001000_16.i0 && (it instanceof DuxAccountActionButton)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", aLambdaS31S0001000_16.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        C680130QfI setState = (C680130QfI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int i = aLambdaS31S0001000_16.i0;
        Pair<Integer, Integer> pair = setState.LIZIZ;
        setState.getClass();
        return new C680130QfI(i, pair);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        C696810REu setState = (C696810REu) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Integer numValueOf = Integer.valueOf(aLambdaS31S0001000_16.i0);
        Effect effect = setState.LIZ;
        setState.getClass();
        return new C696810REu(effect, numValueOf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        DuetLayoutModeState setState = (DuetLayoutModeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.changeDirectionMode, aLambdaS31S0001000_16.i0, setState.touchGesture, setState.chosenPosition, setState.effect, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = MultiEditMobEventHelper.LIZ();
        eventMapBuilderLIZ.appendParam("videoSegment", aLambdaS31S0001000_16.i0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InterfaceC688650Qt2) it).Xc0(aLambdaS31S0001000_16.i0, C2268221DjV.LIZ().LJJJJ().LJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("error_code", aLambdaS31S0001000_16.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        InterfaceC705870Rfi monitor = (InterfaceC705870Rfi) obj;
        Intrinsics.checkNotNullParameter(monitor, "$this$monitor");
        monitor.param("hot_data_size_before_open_panel", aLambdaS31S0001000_16.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS31S0001000_16.i0 && (it instanceof DuxAccountActionButton)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("face_num", aLambdaS31S0001000_16.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("face_num", aLambdaS31S0001000_16.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        C0QZV setState = (C0QZV) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0QZV.LIZ(setState, null, null, null, null, null, null, false, 0, aLambdaS31S0001000_16.i0, null, 1535);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        C0QZV setState = (C0QZV) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0QZV.LIZ(setState, null, null, null, null, null, null, false, aLambdaS31S0001000_16.i0, 0, null, 1791);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        EditCornerState setState = (EditCornerState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.cornerVisible, setState.topMargin, Integer.valueOf(aLambdaS31S0001000_16.i0), setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        EditCornerState setState = (EditCornerState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.cornerVisible, Integer.valueOf(aLambdaS31S0001000_16.i0), setState.bottomMargin, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS31S0001000_16.i0 && (it instanceof DuxAccountActionButton)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        boolean z;
        C0QUG input = (C0QUG) obj;
        Intrinsics.checkNotNullParameter(input, "input");
        if (input.LIZIZ.size() >= aLambdaS31S0001000_16.i0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        C0QU5 setState = (C0QU5) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0QU5.LIZ(setState, Integer.valueOf(aLambdaS31S0001000_16.i0), null, null, null, 14);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        C0QU5 setState = (C0QU5) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0QU5.LIZ(setState, null, null, null, Integer.valueOf(aLambdaS31S0001000_16.i0), 7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("render_way", aLambdaS31S0001000_16.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS31S0001000_16.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS31S0001000_16 aLambdaS31S0001000_16, Object obj) {
        C0QUF setState = (C0QUF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0QUF.LIZ(setState, null, null, null, null, null, null, null, null, null, false, null, null, Integer.valueOf(aLambdaS31S0001000_16.i0), null, null, null, null, null, null, null, null, null, 4190207);
    }
}
