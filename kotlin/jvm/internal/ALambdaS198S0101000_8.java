package kotlin.jvm.internal;

import X.C0F0I;
import X.C0F0M;
import X.C0F5S;
import X.C0F6S;
import X.C1695306dg;
import X.C384410EvU;
import X.C384450EvY;
import X.C384960EwN;
import X.C384970EwO;
import X.C385010EwS;
import X.C385390Ex4;
import X.C385460ExB;
import X.C387640F1r;
import X.C387650F1s;
import X.C387660F1t;
import X.C387690F1w;
import X.C387710F1y;
import X.C387720F1z;
import X.InterfaceC385770Exg;
import X.InterfaceC387190Ezy;
import X.InterfaceC388110F3m;
import X.InterfaceC388150F3q;
import android.content.DialogInterface;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.lazy.LazyListItemProviderImpl;
import androidx.compose.foundation.lazy.grid.LazyGridIntervalContent;
import androidx.compose.foundation.lazy.grid.LazyGridItemProviderImpl;
import androidx.compose.foundation.lazy.layout.LazySaveableStateHolderKt;
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderImpl;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.window.PopupLayout;
import androidx.core.view.MotionEventCompat;
import com.bytedance.kmp.krouter.KRoutePage;
import com.bytedance.kmp.krouter.PlatformFeature_androidKt;
import com.bytedance.kmp.live.bean.Room;
import com.bytedance.kmp.live.bean.User;
import com.bytedance.kmp.live.bean.base.ImageModel;
import com.bytedance.kmp.live.commonui.OperationKt;
import com.bytedance.kmp.live.commonui.feed.FlexDuxStatusInfo;
import com.bytedance.kmp.live.commonui.feed.FlexListFeedKt;
import com.bytedance.kmp.live.components.LiveBreathAvatarKt;
import com.bytedance.kmp.live.room.media.MediaTopAreaElementKt;
import com.bytedance.kmp.live.ug.livetab.capsule.LiveTabCapsuleKt;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveRoomAvatarItemComponentKt;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightEnvironment;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightKt;
import com.bytedance.kmp.live.ug.livetab.skylight.appointment.vm.SkyLightAppointmentViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.page.LiveTabOperationPage;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.ui.BannerItemKt;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.ui.OperationpageKt;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.ui.SkylightOperationComponentKt;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.ICommonOperationViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.paster.ui.SkyLightPasterComponentKt;
import com.bytedance.kmp.live.ug.livetab.skylight.paster.vm.SkyLightPasterViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.toparea.SkyLightTopArearComponentKt;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.GroupQrCodeExpireTimeDialogController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes54.dex */
public class ALambdaS198S0101000_8 extends Lambda implements Function2 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(C1695306dg c1695306dg, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = c1695306dg;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(C384410EvU c384410EvU, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = c384410EvU;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(C384450EvY c384450EvY, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = c384450EvY;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(C385390Ex4 c385390Ex4, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = c385390Ex4;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(InterfaceC387190Ezy interfaceC387190Ezy, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = interfaceC387190Ezy;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(C0F0M c0f0m, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = c0f0m;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(InfiniteTransition infiniteTransition, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = infiniteTransition;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(LazyListItemProviderImpl lazyListItemProviderImpl, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = lazyListItemProviderImpl;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(LazyStaggeredGridItemProviderImpl lazyStaggeredGridItemProviderImpl, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = lazyStaggeredGridItemProviderImpl;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(ComposeView composeView, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = composeView;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(KRoutePage kRoutePage, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = kRoutePage;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(Room room, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = room;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(User user, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = user;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(ImageModel imageModel, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = imageModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(FlexDuxStatusInfo flexDuxStatusInfo, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = flexDuxStatusInfo;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(LiveTabSkylightEnvironment liveTabSkylightEnvironment, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = liveTabSkylightEnvironment;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(SkyLightAppointmentViewModel skyLightAppointmentViewModel, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = skyLightAppointmentViewModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(LiveTabOperationPage liveTabOperationPage, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = liveTabOperationPage;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(ICommonOperationViewModel iCommonOperationViewModel, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = iCommonOperationViewModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(SkyLightPasterViewModel skyLightPasterViewModel, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = skyLightPasterViewModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(SkylightTabsViewModel skylightTabsViewModel, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = skylightTabsViewModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS198S0101000_8(Function0 function0, Function0<Boolean> function02, int i) {
        super(2);
        this.$t = i;
        this.l0 = function0;
        this.i1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS198S0101000_8(Function3 function3, Function3<? super InterfaceC388110F3m, ? super C0F5S, ? super Integer, Unit> function32, int i) {
        super(2);
        this.$t = i;
        this.l0 = function3;
        this.i1 = function32;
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
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(C384970EwO c384970EwO, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = c384970EwO;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(C0F6S c0f6s, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = c0f6s;
        this.i1 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        ((InfiniteTransition) aLambdaS198S0101000_8.l0).LIZ((C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        BoxKt.LIZ((InterfaceC387190Ezy) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        PlatformFeature_androidKt.LIZIZ((Function0) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        OperationKt.LIZ((C0F0M) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        OperationKt.LIZIZ((C384960EwN) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        OperationKt.LIZJ((C384970EwO) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        OperationKt.LJ((C0F0I) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        ((FlexDuxStatusInfo) aLambdaS198S0101000_8.l0).LIZ((C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        FlexListFeedKt.LIZ((C385460ExB) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LiveBreathAvatarKt.LIZ((ImageModel) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LiveBreathAvatarKt.LIZLLL((Room) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LiveBreathAvatarKt.LJ((Room) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        MediaTopAreaElementKt.LIZIZ((C1695306dg) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        MediaTopAreaElementKt.LIZJ((InterfaceC387190Ezy) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LiveTabCapsuleKt.LIZ((C384450EvY) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LiveRoomAvatarItemComponentKt.LIZ((SkyLightAppointmentViewModel) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LiveRoomAvatarItemComponentKt.LIZJ((ImageModel) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LiveTabSkylightKt.LIZ((LiveTabSkylightEnvironment) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        ((LiveTabOperationPage) aLambdaS198S0101000_8.l0).LIZ((C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        BannerItemKt.LIZ((User) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        OperationpageKt.LIZ((C0F6S) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        OperationpageKt.LIZIZ((C385390Ex4) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        OperationpageKt.LIZJ((C385390Ex4) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        OperationpageKt.LIZLLL((C385390Ex4) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        SkylightOperationComponentKt.LIZ((ICommonOperationViewModel) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        SkyLightPasterComponentKt.LIZIZ((SkyLightPasterViewModel) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        SkyLightPasterComponentKt.LIZIZ((SkyLightPasterViewModel) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        SkylightTabsComponentKt.LIZ((SkylightTabsViewModel) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        SkyLightTopArearComponentKt.LIZ((C384410EvU) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((GroupQrCodeExpireTimeDialogController) aLambdaS198S0101000_8.l0).LJ(aLambdaS198S0101000_8.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LazySaveableStateHolderKt.LIZ((Function3) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        ((ComposeView) aLambdaS198S0101000_8.l0).LIZ((C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        ((PopupLayout) aLambdaS198S0101000_8.l0).LIZ((C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        ((KRoutePage) aLambdaS198S0101000_8.l0).LJIIIIZZ((C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        PlatformFeature_androidKt.LIZ((Function0) aLambdaS198S0101000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS198S0101000_8.i1 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(C384960EwN c384960EwN, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = c384960EwN;
        this.i1 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            LazyListItemProviderImpl lazyListItemProviderImpl = (LazyListItemProviderImpl) aLambdaS198S0101000_8.l0;
            C387650F1s c387650F1s = lazyListItemProviderImpl.LIZIZ;
            int i = aLambdaS198S0101000_8.i1;
            C387690F1w<C387720F1z> c387690F1w = c387650F1s.LIZ.get(i);
            c387690F1w.LIZJ.LIZJ.invoke(lazyListItemProviderImpl.LIZJ, Integer.valueOf(i - c387690F1w.LIZ), c0f5s, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            LazyGridIntervalContent lazyGridIntervalContent = ((LazyGridItemProviderImpl) aLambdaS198S0101000_8.l0).LIZIZ;
            int i = aLambdaS198S0101000_8.i1;
            C387690F1w<C387660F1t> c387690F1w = lazyGridIntervalContent.LIZIZ.get(i);
            c387690F1w.LIZJ.LIZLLL.invoke(new InterfaceC388150F3q() { // from class: X.0F30
            }, Integer.valueOf(i - c387690F1w.LIZ), c0f5s, 6);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS198S0101000_8 aLambdaS198S0101000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            C387640F1r c387640F1r = ((LazyStaggeredGridItemProviderImpl) aLambdaS198S0101000_8.l0).LIZIZ;
            int i = aLambdaS198S0101000_8.i1;
            C387690F1w<C387710F1y> c387690F1w = c387640F1r.LIZ.get(i);
            c387690F1w.LIZJ.LIZLLL.invoke(new InterfaceC385770Exg() { // from class: X.0Exh
            }, Integer.valueOf(i - c387690F1w.LIZ), c0f5s, 6);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(C0F0I c0f0i, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = c0f0i;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(LazyGridItemProviderImpl lazyGridItemProviderImpl, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = lazyGridItemProviderImpl;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(GroupQrCodeExpireTimeDialogController groupQrCodeExpireTimeDialogController, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = groupQrCodeExpireTimeDialogController;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S0101000_8(PopupLayout popupLayout, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = popupLayout;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS198S0101000_8(C385460ExB c385460ExB, C385460ExB<P, R> c385460ExB2, int i) {
        super(2);
        this.$t = i;
        this.l0 = c385460ExB;
        this.i1 = c385460ExB2;
    }
}
