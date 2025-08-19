package com.ss.android.ugc.aweme.sidebar.component.playlet;

import X.C0XEQ;
import X.C1BQX;
import X.C849520XEd;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarDataViewModel;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes14.dex */
public final class SideBarPlayletEntranceComponent extends BaseSideBarEntranceComponent {
    public HomeSideBarDataViewModel f;
    public HomeSideBarPlayletViewModel g;
    public final Lazy h;
    public final Lazy i;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIIZILJ(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIILL() {
        PlayletServiceProvider.INSTANCE.getPlayletHelper().LJIILLIIL((C0XEQ) this.i.getValue());
        ThreadUtils.LIZ((Runnable) this.h.getValue());
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final boolean LIZIZ() {
        Boolean bool;
        Object obj = this.a.LIZLLL.get("need_login");
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null && !bool.booleanValue()) {
            return true;
        }
        return AccountProxyService.userService().isLogin();
    }

    public final boolean LJIJJLI() {
        HomeSideBarPlayletViewModel homeSideBarPlayletViewModel = this.g;
        if (homeSideBarPlayletViewModel != null) {
            Keva keva = (Keva) homeSideBarPlayletViewModel.c.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(homeSideBarPlayletViewModel.d);
            sb.append("_videos_series_caption_shown_");
            sb.append(AccountProxyService.userService().getCurUserId());
            return keva.getBoolean(StringBuilderCache.release(sb), false);
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIILJJIL() {
        FragmentActivity activity = this.a.LIZ.getActivity();
        if (activity != null) {
            this.f = (HomeSideBarDataViewModel) ViewModelProviders.of(activity).get(HomeSideBarDataViewModel.class);
        }
        FragmentActivity activity2 = this.a.LIZ.getActivity();
        if (activity2 != null) {
            HomeSideBarPlayletViewModel homeSideBarPlayletViewModel = (HomeSideBarPlayletViewModel) ViewModelProviders.of(activity2).get(HomeSideBarPlayletViewModel.class);
            C849520XEd c849520XEd = this.a;
            homeSideBarPlayletViewModel.al1(c849520XEd.LIZIZ, c849520XEd.LIZLLL);
            this.g = homeSideBarPlayletViewModel;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new SideBarPlayletEntranceComponent$onCreate$3(this, null), 2, null);
    }

    public final boolean LJIJJ() {
        String strCurrentShowTab;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        String strCurrentShowTab2 = null;
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(strCurrentShowTab, "homepage_home");
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentShowTab2 = topTabAbility.currentShowTab(true);
        }
        boolean zAreEqual2 = Intrinsics.areEqual(strCurrentShowTab2, "homepage_hot");
        boolean zIsResumed = this.a.LIZ.isResumed();
        if (!zAreEqual || !zAreEqual2 || !zIsResumed) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkCaptionEnv, caption not visible, inHomeTab:");
            sb.append(zAreEqual);
            sb.append(" inRecommend:");
            sb.append(zAreEqual2);
            sb.append(" resumed:");
            sb.append(zIsResumed);
            c1bqx.LIZLLL("SideBarPlayletEntrance", StringBuilderCache.release(sb));
        }
        return !LJIJJLI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SideBarPlayletEntranceComponent(C849520XEd context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new ALambdaS851S0100000_20(this, 759));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 760));
    }
}
