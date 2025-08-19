package com.ss.android.ugc.aweme.feed.uimodule;

import X.C19452010wl;
import X.C302900zg;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.experiment.FollowActionBtnPriorityExperiment;
import com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.BottomActionViewPriority;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FamiliarFollowActionModule extends FeedBottomActionClientModule {
    public final String c;
    public final FamiliarFollowActionPresenter d;

    public FamiliarFollowActionModule() {
        this(0);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule, X.InterfaceC816750VuA
    public final int LJIILL() {
        return 9;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        return R.layout.__res_0x7f0d109c;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FamiliarFollowActionModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return this.d;
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        if (((Boolean) FollowActionBtnPriorityExperiment.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(this.c, "homepage_hot")) {
            return ((Number) BottomActionViewPriority.BottomBtnActionPriority.LIZ.getValue()).intValue();
        }
        return BottomActionViewPriority.LIZIZ;
    }

    public /* synthetic */ FamiliarFollowActionModule(int i) {
        this("");
    }

    public FamiliarFollowActionModule(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.c = enterFrom;
        this.d = new FamiliarFollowActionPresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.che);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f081d12);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ch_);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            C19452010wl.LIZIZ.LIZ().LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 13);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.che);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            C19452010wl.LIZIZ.LIZ().LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 13);
        }
        String strLIZ = C302900zg.LIZ();
        if (!TextUtils.isEmpty(strLIZ) && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.che)) != null) {
            textView.setText(strLIZ);
        }
    }
}
