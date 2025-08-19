package defpackage;

import X.AbstractC21111417cj;
import X.C1650200sw3;
import X.C21108017cB;
import X.C21111217ch;
import X.InterfaceC1479650oUy;
import X.InterfaceC21118517ds;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter.GiftViewPager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ChangeTopicViewPagerPositionEffect;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.PagerListData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS1027S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class GiftMVITopicPageListView extends AbstractC21111417cj<PagerListData, GiftAction> {
    public final ViewGroup LJIIJJI;
    public final int LJIIL;
    public final GiftViewPager LJIILIIL;
    public final Function0<Boolean> LJIILJJIL;
    public final ViewPager LJIILL;
    public final View LJIILLIIL;
    public final View LJIIZILJ;

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        this.LJIILLIIL.setVisibility(8);
        this.LJIIZILJ.setVisibility(8);
    }

    @Override // X.AbstractC21111417cj
    public final boolean LJIIZILJ() {
        C1650200sw3.LIZ.getClass();
        return C1650200sw3.LJ.LIZ();
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final boolean LIZLLL(InterfaceC1479650oUy e) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof ChangeTopicViewPagerPositionEffect) {
            this.LJIILL.setCurrentItem(((ChangeTopicViewPagerPositionEffect) e).getTopicPagerPosition());
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIJJI(C21108017cB<PagerListData, GiftAction> c21108017cB) {
        Intrinsics.checkNotNullParameter(c21108017cB, "<this>");
        C21108017cB.LIZ(c21108017cB, this, AFLambdaS458S0000000_43.get$arr$(0), new ALambdaS1027S0100000_43(this, 0), this.LJIILL);
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) throws Resources.NotFoundException {
        PagerListData state = (PagerListData) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<PagerListData, Integer> currentTopicPagerPosition = state.getCurrentTopicPagerPosition();
        Object objLIZ = c21111217ch.LIZJ.LIZ(currentTopicPagerPosition);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(currentTopicPagerPosition);
            this.LJIILL.setCurrentItem(((Number) objLIZ).intValue());
        }
        InterfaceC21118517ds<PagerListData, Boolean> canSlideTopic = state.getCanSlideTopic();
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(canSlideTopic);
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(canSlideTopic);
            this.LJIILIIL.c = ((Boolean) objLIZ2).booleanValue();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:8:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GiftMVITopicPageListView(android.view.ViewGroup r5, int r6, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter.GiftViewPager r7, kotlin.jvm.functions.Function0<java.lang.Boolean> r8) throws java.lang.Throwable {
        /*
            r4 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "parentViewPager"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "animationFun"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.0sw4 r0 = X.C1650210sw4.LIZ
            r0.getClass()
            boolean r0 = X.C1650210sw4.LIZ()
            r2 = 2131574710(0x7f0d3fb6, float:1.8775195E38)
            if (r0 == 0) goto L6d
            X.0svq r0 = com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPanelViewPreloadService.j
            android.view.View r0 = X.C1650220sw5.LIZ(r2)
            if (r0 == 0) goto L6d
        L25:
            r4.<init>(r0)
            r4.LJIIJJI = r5
            r4.LJIIL = r6
            r4.LJIILIIL = r7
            r4.LJIILJJIL = r8
            android.view.View r1 = r4.LJIIJ
            r0 = 2131404611(0x7f0aa743, float:1.8430194E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            r1 = r2
            androidx.viewpager.widget.ViewPager r1 = (androidx.viewpager.widget.ViewPager) r1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            X.17c9 r0 = new X.17c9
            r0.<init>()
            r1.addOnPageChangeListener(r0)
            java.lang.String r0 = "apply(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r4.LJIILL = r1
            android.view.View r1 = r4.LJIIJ
            r0 = 2131383594(0x7f0a552a, float:1.8387566E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            java.lang.String r2 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            r4.LJIILLIIL = r0
            android.view.View r1 = r4.LJIIJ
            r0 = 2131389940(0x7f0a6df4, float:1.8400437E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            r4.LJIIZILJ = r0
            return
        L6d:
            X.17ca r0 = X.C21201317rE.LIZJ()
            boolean r0 = r0.getXmlPreloadOpt()
            if (r0 == 0) goto L91
            com.bytedance.android.livesdk.gift.platform.core.utils.GiftPanelNitaViewInfo r0 = com.bytedance.android.livesdk.gift.platform.core.utils.GiftPanelNitaViewInfo.TTLIVE_MVI_VIEW_PAGER_PAGE
            int r3 = r0.getResId()
            java.lang.String r2 = r0.getTag()
            android.content.Context r1 = r5.getContext()
            java.lang.String r0 = "null cannot be cast to non-null type android.app.Activity"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            android.app.Activity r1 = (android.app.Activity) r1
            android.view.View r0 = com.bytedance.android.live.core.utils.NitaInflateUtil.LIZ(r2, r1, r3, r5)
            goto L25
        L91:
            android.content.Context r0 = r5.getContext()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            r0 = 0
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r1, r2, r5, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.GiftMVITopicPageListView.<init>(android.view.ViewGroup, int, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter.GiftViewPager, kotlin.jvm.functions.Function0):void");
    }
}
