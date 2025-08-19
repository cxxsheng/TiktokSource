package com.ss.android.ugc.aweme.c2recommend.newarchitecture.card.presenter;

import X.AbstractC2204171B8i;
import X.C112J;
import X.C112K;
import X.C1BCM;
import X.C20205113uw;
import X.C551110Lcg;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2_base.constant.CardClickGuideTrigger;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class GuidePresenter extends AbstractC2204171B8i {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 271));
    public boolean b;

    @Override // X.AbstractC2204171B8i
    public final void onCardClick() {
        Keva keva = C20205113uw.LIZ;
        C20205113uw.LIZ.storeBoolean("c2_card_click_guide_clicked", true);
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        ViewGroup viewGroup;
        Boolean bool;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        if (getCardContext().LJFF() == 0 && C20205113uw.LIZ() && (((bool = (Boolean) aweme.getOtherParam("IS_OUTER_C2_CACHE")) == null || !bool.booleanValue()) && !C1BCM.LJIILL(aweme) && Intrinsics.areEqual(getPageContext().getScene().getValue(), "homepage_square") && aweme.getAwemeType() != 101)) {
            this.a.getValue().getClass();
            if (!C20205113uw.LIZ.getBoolean("c2_card_click_guide_clicked", false)) {
                Context context = getPageContext().getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                if (!Intrinsics.areEqual(C551110Lcg.LIZ((FragmentActivity) context).g.getValue(), Boolean.TRUE)) {
                    C112K c112k = C112J.LIZJ;
                    Context context2 = getPageContext().getContext();
                    Intrinsics.checkNotNull(context2);
                    C2CardContext cardContext = getCardContext();
                    cardContext.getClass();
                    C112J c112jLIZ = C112K.LIZ(c112k, context2, cardContext);
                    C2CardContext cardContext2 = getCardContext();
                    cardContext2.getClass();
                    PopViewManager.LJIIIIZZ(cardContext2, new String[]{"c2_card_click_guide_holder"}, new ALambdaS877S0100000_46(this, 272));
                    this.a.getValue().getClass();
                    PopViewManager.LJIIJJI(c112jLIZ, CardClickGuideTrigger.LIZ);
                    this.b = true;
                    return;
                }
            }
        }
        if (!this.b) {
            return;
        }
        View viewFindViewById = findViewById(R.id.ifi);
        if (viewFindViewById != null) {
            View rootView = getRootView();
            if ((rootView instanceof ViewGroup) && (viewGroup = (ViewGroup) rootView) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewFindViewById);
            }
        }
        this.b = false;
    }
}
