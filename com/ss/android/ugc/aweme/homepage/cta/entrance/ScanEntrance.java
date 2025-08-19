package com.ss.android.ugc.aweme.homepage.cta.entrance;

import O.O;
import X.C0XW1;
import X.C18DZ;
import X.C19512111Fk;
import X.C20517915Ag;
import X.C20524115Cq;
import android.content.Context;
import android.view.View;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS425S0000000_12;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ScanEntrance extends C20517915Ag {
    public final Lazy c;

    @Override // X.C20517915Ag
    public final String LJ() {
        return "扫一扫";
    }

    @Override // X.C20517915Ag, X.InterfaceC2254871D7i
    public final C20524115Cq LIZ() {
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        return new C20524115Cq(c19512111Fk.getMainTopLeftScanShadowDarkImageResource(), c19512111Fk.getMainTopLeftScanShadowImageResource(), false, false, 28);
    }

    @Override // X.C20517915Ag
    public final void LJIIIIZZ() {
        if (AvOutsideServiceImpl.LIZ().abTestService().abHitCameraScan()) {
            Hive.INSTANCE.loadServiceByUser(IExternalService.class, "plus_entrance", AFLambdaS425S0000000_12.get$arr$(14));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanEntrance(C0XW1 entranceContext) {
        super(entranceContext);
        Intrinsics.checkNotNullParameter(entranceContext, "entranceContext");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 198));
    }

    @Override // X.C20517915Ag, X.InterfaceC2254871D7i
    public final void LIZLLL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            return;
        }
        if (AvOutsideServiceImpl.LIZ().abTestService().abHitCameraScan()) {
            Context context = this.a.LIZ;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            IMFPageAbility.Companion companion = IMFPageAbility.LLZ;
            SmartRouter.buildRoute(context, O.C("aweme://studio/create?enter_scan=1&enter_scan_from=plus_entrance&shoot_way=reality&enter_from=", IMFPageAbility.Companion.LIZIZ(((C18DZ) this.c.getValue()).a))).open();
            return;
        }
        Context context2 = this.a.LIZ;
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context2, "//aweme/scan");
        smartRouteBuildRoute.withParam("finishAfterScan", false);
        IMFPageAbility.Companion companion2 = IMFPageAbility.LLZ;
        smartRouteBuildRoute.withParam("enter_from", IMFPageAbility.Companion.LIZIZ(((C18DZ) this.c.getValue()).a));
        smartRouteBuildRoute.open();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", IMFPageAbility.Companion.LIZIZ(((C18DZ) this.c.getValue()).a));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("qr_code_scan_enter", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.cta.entrance.ScanEntrance", "com.ss.android.ugc.aweme.homepage.cta.entrance.ScanEntrance", "onEntranceClick", "(Landroid/view/View;)V", "0");
    }
}
