package com.ss.android.ugc.aweme.lvideo.theater.newui.presenter;

import X.C09HY;
import X.C955703hg;
import Y.ACListenerS42S0100000_4;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.lvideo.ab.TheaterRecommendLayoutStyleExperiment;
import com.ss.android.ugc.aweme.lvideo.theater.view.SkeletonShimmerView;
import com.ss.android.ugc.aweme.theater.TheaterPageConfig;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PageLoadUIPresenter extends QFragmentPresenter {
    public final Lazy a;
    public final Lazy b;
    public SkeletonShimmerView c;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        SkeletonShimmerView skeletonShimmerView = this.c;
        if (skeletonShimmerView != null) {
            skeletonShimmerView.LIZJ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageLoadUIPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 549));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 546));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) throws Throwable {
        Serializable serializable;
        TheaterPageConfig theaterPageConfig;
        boolean inBottomTab;
        boolean inTopTab;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int height;
        View containerView;
        int height2;
        int height3;
        View containerView2;
        View containerView3;
        DmtStatusView dmtStatusView = (DmtStatusView) getQuery().find(R.id.sy__res_0x7f0a7ced).viewNullable();
        if (dmtStatusView == null) {
            return;
        }
        Bundle arguments = getFragment().getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("theater_page_config");
        } else {
            serializable = null;
        }
        if (serializable instanceof TheaterPageConfig) {
            theaterPageConfig = (TheaterPageConfig) serializable;
        } else {
            theaterPageConfig = null;
        }
        if (theaterPageConfig != null) {
            inBottomTab = theaterPageConfig.getInBottomTab();
            inTopTab = theaterPageConfig.getInTopTab();
        } else {
            inBottomTab = false;
            inTopTab = false;
        }
        ViewGroup.LayoutParams layoutParams = dmtStatusView.getLayoutParams();
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (inTopTab) {
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null && (containerView3 = topTabAbility.getContainerView()) != null) {
                    height2 = containerView3.getHeight();
                } else {
                    height2 = 0;
                }
                marginLayoutParams.topMargin = height2;
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null && (containerView2 = bottomTabAbility.getContainerView()) != null) {
                    height3 = containerView2.getHeight();
                } else {
                    height3 = 0;
                }
                marginLayoutParams.bottomMargin = height3;
            }
            if (inBottomTab) {
                IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility2 != null && (containerView = bottomTabAbility2.getContainerView()) != null) {
                    height = containerView.getHeight();
                } else {
                    height = 0;
                }
                marginLayoutParams.bottomMargin = height;
            }
        } else {
            marginLayoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, marginLayoutParams);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getQContext().context());
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.LJFF("网络错误");
        builder.desc(R.string.__res_0x7f11b489);
        ButtonStyle buttonStyle = ButtonStyle.BORDER;
        builder.LIZ(buttonStyle, "重试", new ACListenerS42S0100000_4(this, 418));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getQContext().context());
        builder2.LIZLLL(R.drawable.__res_0x7f0840be);
        builder2.LJFF("暂时没有内容");
        builder2.LIZJ("请尝试刷新获取内容");
        builder2.LIZ(buttonStyle, "刷新", new ACListenerS42S0100000_4(this, 417));
        DmtDefaultStatus dmtDefaultStatusBuild2 = builder2.build();
        TheaterRecommendLayoutStyleExperiment.LIZ.getClass();
        if (TheaterRecommendLayoutStyleExperiment.LIZIZ()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getQContext().context()), R.layout.__res_0x7f0d237f, null, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            if (TheaterRecommendLayoutStyleExperiment.LIZ().LIZLLL() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3_o_res_0x7f0ac49c)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getQContext().context()), R.layout.__res_0x7f0d2380, null, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        }
        this.c = (SkeletonShimmerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.sy9);
        DmtStatusView.Builder builder3 = new DmtStatusView.Builder(getQContext().context());
        builder3.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        builder3.setErrorViewStatus(dmtDefaultStatusBuild);
        builder3.setEmptyViewStatus(dmtDefaultStatusBuild2);
        dmtStatusView.setBuilder(builder3);
        ((C09HY) this.b.getValue()).h.observe(getQContext().lifecycleOwner(), new C955703hg(new ALambdaS477S0200000_4(this, dmtStatusView, 89)));
    }
}
