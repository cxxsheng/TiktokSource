package kotlin.jvm.internal;

import X.AbstractC380560EpH;
import X.C0F0I;
import X.C0F0K;
import X.C0F2J;
import X.C0F5S;
import X.C1695306dg;
import X.C384150Ev4;
import X.C384320EvL;
import X.C385010EwS;
import X.C385680ExX;
import X.C385870Exq;
import X.C385930Exw;
import X.C393570FOm;
import X.InterfaceC387190Ezy;
import X.InterfaceC388360F4l;
import android.view.View;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.Transition;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.kmp.live.bean.Room;
import com.bytedance.kmp.live.commonui.OperationKt;
import com.bytedance.kmp.live.components.LiveBreathAvatarKt;
import com.bytedance.kmp.live.room.media.MediaTopAreaElement;
import com.bytedance.kmp.live.ug.livetab.capsule.LiveTabCapsuleKt;
import com.bytedance.kmp.live.ug.livetab.capsule.vm.CapsuleViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveRoomAvatarItemComponentKt;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightOperationComponentKt;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightPasterComponentKt;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightTabComponentKt;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightTopAreaComponentKt;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightUserComponentKt;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.appointment.ui.SkyLightAppointmentComponentKt;
import com.bytedance.kmp.live.ug.livetab.skylight.appointment.vm.SkyLightAppointmentViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.ui.BannerItemKt;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.ui.GalleryBannerViewKt;
import com.ss.android.ugc.aweme.usercenter.internal.debug.UCDebugViewModel;
import com.ss.android.ugc.aweme.usercenter.internal.debug.UCDebugViewModel$delete$1;
import com.ss.android.ugc.aweme.usercenter.internal.debug.UserCenterTableDataFragment;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes54.dex */
public class ALambdaS140S0201000_8 extends Lambda implements Function2 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S0201000_8(C385870Exq c385870Exq, C385680ExX c385680ExX, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = c385870Exq;
        this.l1 = c385680ExX;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S0201000_8(InterfaceC387190Ezy interfaceC387190Ezy, Room room, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = interfaceC387190Ezy;
        this.l1 = room;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS140S0201000_8(InterfaceC387190Ezy interfaceC387190Ezy, InterfaceC387190Ezy interfaceC387190Ezy2, Function1<? super InterfaceC388360F4l, Unit> function1, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC387190Ezy;
        this.l1 = interfaceC387190Ezy2;
        this.i2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S0201000_8(C0F0K c0f0k, C385680ExX c385680ExX, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = c0f0k;
        this.l1 = c385680ExX;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S0201000_8(C0F2J c0f2j, int i, Object obj, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = c0f2j;
        this.i2 = i;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S0201000_8(Room room, InterfaceC387190Ezy interfaceC387190Ezy, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l1 = room;
        this.l0 = interfaceC387190Ezy;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS140S0201000_8(Room room, Room room2, Animatable<Float, ?> animatable, int i) {
        super(2);
        this.$t = i;
        this.l0 = room;
        this.l1 = room2;
        this.i2 = animatable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S0201000_8(MediaTopAreaElement mediaTopAreaElement, C1695306dg c1695306dg, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l1 = mediaTopAreaElement;
        this.l0 = c1695306dg;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S0201000_8(LiveTabSkylightViewModel liveTabSkylightViewModel, C384320EvL c384320EvL, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l1 = liveTabSkylightViewModel;
        this.l0 = c384320EvL;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS140S0201000_8(C393570FOm[] c393570FOmArr, C393570FOm<?>[] c393570FOmArr2, Function2<? super C0F5S, ? super Integer, Unit> function2, int i) {
        super(2);
        this.$t = i;
        this.l1 = c393570FOmArr;
        this.l0 = c393570FOmArr2;
        this.i2 = function2;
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
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        ((Transition) aLambdaS140S0201000_8.l1).LIZ(aLambdaS140S0201000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS140S0201000_8.i2 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        ((Transition) aLambdaS140S0201000_8.l1).LJIIIIZZ(aLambdaS140S0201000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS140S0201000_8.i2 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        InterfaceC387190Ezy interfaceC387190Ezy = (InterfaceC387190Ezy) aLambdaS140S0201000_8.l0;
        Room room = (Room) aLambdaS140S0201000_8.l1;
        LiveBreathAvatarKt.LJFF(C385010EwS.LIZ(aLambdaS140S0201000_8.i2 | 1), (C0F5S) obj, interfaceC387190Ezy, room);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        ((MediaTopAreaElement) aLambdaS140S0201000_8.l1).LIZIZ((C1695306dg) aLambdaS140S0201000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS140S0201000_8.i2 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LiveTabCapsuleKt.LIZIZ((CapsuleViewModel) aLambdaS140S0201000_8.l1, (C384150Ev4) aLambdaS140S0201000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS140S0201000_8.i2 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LiveRoomAvatarItemComponentKt.LIZIZ((Room) aLambdaS140S0201000_8.l0, (Animatable) aLambdaS140S0201000_8.l1, (C0F5S) obj, C385010EwS.LIZ(aLambdaS140S0201000_8.i2 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Room room = (Room) aLambdaS140S0201000_8.l1;
        InterfaceC387190Ezy interfaceC387190Ezy = (InterfaceC387190Ezy) aLambdaS140S0201000_8.l0;
        LiveRoomAvatarItemComponentKt.LJ(C385010EwS.LIZ(aLambdaS140S0201000_8.i2 | 1), (C0F5S) obj, interfaceC387190Ezy, room);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Room room = (Room) aLambdaS140S0201000_8.l1;
        InterfaceC387190Ezy interfaceC387190Ezy = (InterfaceC387190Ezy) aLambdaS140S0201000_8.l0;
        LiveRoomAvatarItemComponentKt.LJI(C385010EwS.LIZ(aLambdaS140S0201000_8.i2 | 1), (C0F5S) obj, interfaceC387190Ezy, room);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LiveTabSkylightOperationComponentKt.LIZ((LiveTabSkylightViewModel) aLambdaS140S0201000_8.l1, (C384320EvL) aLambdaS140S0201000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS140S0201000_8.i2 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LiveTabSkylightPasterComponentKt.LIZ((LiveTabSkylightViewModel) aLambdaS140S0201000_8.l1, (C384320EvL) aLambdaS140S0201000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS140S0201000_8.i2 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LiveTabSkylightTabComponentKt.LIZ((LiveTabSkylightViewModel) aLambdaS140S0201000_8.l1, (C384320EvL) aLambdaS140S0201000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS140S0201000_8.i2 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LiveTabSkylightTopAreaComponentKt.LIZ((LiveTabSkylightViewModel) aLambdaS140S0201000_8.l1, (C384320EvL) aLambdaS140S0201000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS140S0201000_8.i2 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        CanvasKt.LIZ((InterfaceC387190Ezy) aLambdaS140S0201000_8.l0, (Function1) aLambdaS140S0201000_8.l1, (C0F5S) obj, C385010EwS.LIZ(aLambdaS140S0201000_8.i2 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LiveTabSkylightUserComponentKt.LIZ((LiveTabSkylightViewModel) aLambdaS140S0201000_8.l1, (C384320EvL) aLambdaS140S0201000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS140S0201000_8.i2 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        SkyLightAppointmentComponentKt.LIZ((SkyLightAppointmentViewModel) aLambdaS140S0201000_8.l1, (Animatable) aLambdaS140S0201000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS140S0201000_8.i2 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        BannerItemKt.LIZIZ((C385930Exw) aLambdaS140S0201000_8.l1, (C385680ExX) aLambdaS140S0201000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS140S0201000_8.i2 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        BannerItemKt.LIZIZ((C385930Exw) aLambdaS140S0201000_8.l1, (C385680ExX) aLambdaS140S0201000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS140S0201000_8.i2 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        GalleryBannerViewKt.LIZIZ((C385870Exq) aLambdaS140S0201000_8.l0, (C385680ExX) aLambdaS140S0201000_8.l1, (C0F5S) obj, C385010EwS.LIZ(aLambdaS140S0201000_8.i2 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        GalleryBannerViewKt.LIZIZ((C385870Exq) aLambdaS140S0201000_8.l0, (C385680ExX) aLambdaS140S0201000_8.l1, (C0F5S) obj, C385010EwS.LIZ(aLambdaS140S0201000_8.i2 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        CompositionLocalKt.LIZ((C393570FOm) aLambdaS140S0201000_8.l1, (Function2) aLambdaS140S0201000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS140S0201000_8.i2 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        AndroidCompositionLocals_androidKt.LIZ((AndroidComposeView) aLambdaS140S0201000_8.l1, (Function2) aLambdaS140S0201000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS140S0201000_8.i2 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        OperationKt.LIZLLL((C0F0I) aLambdaS140S0201000_8.l1, (C385680ExX) aLambdaS140S0201000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS140S0201000_8.i2 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        OperationKt.LJFF((C0F0I) aLambdaS140S0201000_8.l1, (C385680ExX) aLambdaS140S0201000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS140S0201000_8.i2 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        OperationKt.LJI((C0F0K) aLambdaS140S0201000_8.l0, (C385680ExX) aLambdaS140S0201000_8.l1, (C0F5S) obj, C385010EwS.LIZ(aLambdaS140S0201000_8.i2 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        AbstractC380560EpH abstractC380560EpH;
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismissAllowingStateLoss();
        UCDebugViewModel uCDebugViewModelUV = ((UserCenterTableDataFragment) aLambdaS140S0201000_8.l1).uV();
        if (uCDebugViewModelUV != null) {
            Object item = aLambdaS140S0201000_8.l0;
            Intrinsics.checkNotNullParameter(item, "item");
            if ((item instanceof AbstractC380560EpH) && (abstractC380560EpH = (AbstractC380560EpH) item) != null) {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new UCDebugViewModel$delete$1(uCDebugViewModelUV, abstractC380560EpH, null), 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            ((C0F2J) aLambdaS140S0201000_8.l0).LJFF(aLambdaS140S0201000_8.i2, aLambdaS140S0201000_8.l1, c0f5s, 64);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS140S0201000_8 aLambdaS140S0201000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        C393570FOm[] c393570FOmArr = (C393570FOm[]) aLambdaS140S0201000_8.l1;
        CompositionLocalKt.LIZIZ((C393570FOm[]) Arrays.copyOf(c393570FOmArr, c393570FOmArr.length), (Function2) aLambdaS140S0201000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS140S0201000_8.i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS140S0201000_8(AndroidComposeView androidComposeView, AndroidComposeView androidComposeView2, Function2<? super C0F5S, ? super Integer, Unit> function2, int i) {
        super(2);
        this.$t = i;
        this.l1 = androidComposeView;
        this.l0 = androidComposeView2;
        this.i2 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS140S0201000_8(C393570FOm c393570FOm, C393570FOm<?> c393570FOm2, Function2<? super C0F5S, ? super Integer, Unit> function2, int i) {
        super(2);
        this.$t = i;
        this.l1 = c393570FOm;
        this.l0 = c393570FOm2;
        this.i2 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S0201000_8(CapsuleViewModel capsuleViewModel, C384150Ev4 c384150Ev4, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l1 = capsuleViewModel;
        this.l0 = c384150Ev4;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS140S0201000_8(Transition transition, Transition<S> transition2, S s, int i) {
        super(2);
        this.$t = i;
        this.l1 = transition;
        this.l0 = transition2;
        this.i2 = s;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS140S0201000_8(SkyLightAppointmentViewModel skyLightAppointmentViewModel, SkyLightAppointmentViewModel skyLightAppointmentViewModel2, Animatable<Float, ?> animatable, int i) {
        super(2);
        this.$t = i;
        this.l1 = skyLightAppointmentViewModel;
        this.l0 = skyLightAppointmentViewModel2;
        this.i2 = animatable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S0201000_8(UserCenterTableDataFragment userCenterTableDataFragment, Object obj, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l1 = userCenterTableDataFragment;
        this.l0 = obj;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S0201000_8(C0F0I c0f0i, C385680ExX c385680ExX, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l1 = c0f0i;
        this.l0 = c385680ExX;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S0201000_8(C385930Exw c385930Exw, C385680ExX c385680ExX, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l1 = c385930Exw;
        this.l0 = c385680ExX;
        this.i2 = i;
    }
}
