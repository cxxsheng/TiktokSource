package com.ss.android.ugc.aweme.sidebar.component;

import X.C0XF7;
import X.C0XTR;
import X.C19512111Fk;
import X.C561340LtB;
import X.C561350LtC;
import X.C561370LtE;
import X.C815870Vsk;
import X.C849860XFl;
import X.C852090XOa;
import X.InterfaceC535510Ksc;
import X.InterfaceC828980WXd;
import X.InterfaceC853900XUz;
import X.InterfaceC854850XYq;
import android.os.Bundle;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lvideo.theater.LVTServiceImpl;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotBusiness;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotManager;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes14.dex */
public final class ProfileCinemaComponent extends C852090XOa {
    public InterfaceC535510Ksc q;
    public C0XTR r;
    public CoroutineScope s;

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJIIJIL() {
        super.LJJIJIIJIL();
        ProfileDotManager profileDotManager = ProfileDotManager.a;
        C0XTR c0xtr = this.r;
        profileDotManager.getClass();
        ProfileDotManager.LLIIIZ("slide_setting_more_func_cinema", c0xtr);
        this.r = null;
        this.q = null;
        CoroutineScope coroutineScope = this.s;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJLIJ() {
        super.LJJIJLIJ();
        InterfaceC853900XUz interfaceC853900XUzLJIILIIL = LVTServiceImpl.LJJI().LJIILIIL();
        if (interfaceC853900XUzLJIILIIL != null) {
            interfaceC853900XUzLJIILIIL.LIZIZ(new C561370LtE());
        }
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIJZLJL() {
        super.LJJIIJZLJL();
        InterfaceC853900XUz interfaceC853900XUzLJIILIIL = LVTServiceImpl.LJJI().LJIILIIL();
        if (interfaceC853900XUzLJIILIIL != null && interfaceC853900XUzLJIILIIL.LIZ() != null) {
            C815870Vsk c815870VskLIZ = interfaceC853900XUzLJIILIIL.LIZ();
            Intrinsics.checkNotNull(c815870VskLIZ);
            interfaceC853900XUzLJIILIIL.LIZIZ(new C561350LtC(c815870VskLIZ.LIZJ(), "SlideSettingPageEntryCardScene"));
        }
    }

    @Override // X.C852090XOa
    public final Bundle LJJJJLI() {
        Bundle bundle = new Bundle();
        bundle.putString("from_page", "setting_page");
        bundle.putString("enter_method", "navigation_panel");
        InterfaceC853900XUz interfaceC853900XUzLJIILIIL = LVTServiceImpl.LJJI().LJIILIIL();
        if (interfaceC853900XUzLJIILIIL != null && interfaceC853900XUzLJIILIIL.LIZ() != null) {
            bundle.putBoolean("needShowGuide", true);
        }
        return bundle;
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZ() {
        C815870Vsk c815870VskLIZ;
        boolean z;
        super.LJJIIZ();
        InterfaceC853900XUz interfaceC853900XUzLJIILIIL = LVTServiceImpl.LJJI().LJIILIIL();
        if (interfaceC853900XUzLJIILIIL != null) {
            c815870VskLIZ = interfaceC853900XUzLJIILIIL.LIZ();
        } else {
            c815870VskLIZ = null;
        }
        if (c815870VskLIZ != null) {
            z = true;
        } else {
            z = false;
        }
        LJJLI(z);
        InterfaceC853900XUz interfaceC853900XUzLJIILIIL2 = LVTServiceImpl.LJJI().LJIILIIL();
        if (interfaceC853900XUzLJIILIIL2 != null && interfaceC853900XUzLJIILIIL2.LIZ() != null) {
            C815870Vsk c815870VskLIZ2 = interfaceC853900XUzLJIILIIL2.LIZ();
            Intrinsics.checkNotNull(c815870VskLIZ2);
            interfaceC853900XUzLJIILIIL2.LIZIZ(new C561340LtB(c815870VskLIZ2.LIZJ(), "SlideSettingPageEntryCardScene"));
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0XTR] */
    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZI() {
        C815870Vsk c815870VskLIZ;
        boolean z;
        super.LJJIIZI();
        this.r = new InterfaceC854850XYq() { // from class: X.0XTR
            @Override // X.InterfaceC854850XYq
            public final boolean LJ() {
                return this.LIZ.LJJJLIIL();
            }

            @Override // X.InterfaceC854850XYq
            public final void LIZJ(C0XTT result) {
                Intrinsics.checkNotNullParameter(result, "result");
                int i = C0XTS.LIZ[result.LIZ.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        this.LIZ.LJJJLZIJ(true);
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                this.LIZ.LJJJLZIJ(false);
            }
        };
        this.q = C19512111Fk.LIZIZ.getIProfileDotManager().LJJIJIIJIL("slide_setting_more_func_cinema", ProfileDotBusiness.CINEMA, this.r);
        this.s = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());
        InterfaceC853900XUz interfaceC853900XUzLJIILIIL = LVTServiceImpl.LJJI().LJIILIIL();
        if (interfaceC853900XUzLJIILIIL != null) {
            c815870VskLIZ = interfaceC853900XUzLJIILIIL.LIZ();
        } else {
            c815870VskLIZ = null;
        }
        if (c815870VskLIZ != null) {
            z = true;
        } else {
            z = false;
        }
        LJJLI(z);
        InterfaceC853900XUz interfaceC853900XUzLJIILIIL2 = LVTServiceImpl.LJJI().LJIILIIL();
        if (interfaceC853900XUzLJIILIIL2 != null && this.s != null) {
            Flow flowOnEach = FlowKt.onEach(interfaceC853900XUzLJIILIIL2.LIZJ(), new ProfileCinemaComponent$onCreate$1$1(interfaceC853900XUzLJIILIIL2, this, null));
            CoroutineScope coroutineScope = this.s;
            Intrinsics.checkNotNull(coroutineScope);
            FlowKt.launchIn(flowOnEach, coroutineScope);
            interfaceC853900XUzLJIILIIL2.LIZIZ(new C561370LtE());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileCinemaComponent(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    public static void LJJLI(boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "setting_page");
        eventMapBuilderNewBuilder.appendParam("is_red_dot", z ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lvideo_page_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileCinemaComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileCinemaComponent", "reportEntryShow", "(Z)V", "0");
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        super.LJJJLL(interfaceC828980WXd, c0xf7);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "setting_page");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lvideo_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileCinemaComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileCinemaComponent", "onClick", "(Lcom/ss/android/ugc/aweme/sidebar/ui/ISideBarCellView;Lcom/ss/android/ugc/aweme/sidebar/tips/data/TipsCellData;)V", "0");
    }
}
