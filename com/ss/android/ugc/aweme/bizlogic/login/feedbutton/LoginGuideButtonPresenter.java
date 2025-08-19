package com.ss.android.ugc.aweme.bizlogic.login.feedbutton;

import X.AbstractC816780VuD;
import X.C1025120cfr;
import X.C14F2;
import X.C20275414Ez;
import X.C807860Vfp;
import X.C811590Vlq;
import Y.ACListenerS32S0200000_19;
import Y.AObjectS157S0100000_19;
import Y.AObserverS249S0100000_19;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.FeedSelectLiveDataOptAB;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.view.FeedBottomBtnTemplateView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.BtnUnit;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LoginGuideButtonPresenter extends AbstractC816780VuD implements IFeedBottomBtnPresenter {
    public static final /* synthetic */ int s = 0;
    public final IFeedBottomBtnAbility n;
    public boolean o;
    public boolean p;
    public final C811590Vlq q;
    public final Lazy r;

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final Map<String, String> provideShowTrackParams() {
        return IFeedBottomBtnPresenter.DefaultImpls.provideShowTrackParams(this);
    }

    @Override // X.AbstractC816780VuD, X.C818380Vwn, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        super.mustUnbind();
        AccountProxyService.get().removeLoginOrLogoutListener(this.q);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final void N(String btnName) {
        Intrinsics.checkNotNullParameter(btnName, "btnName");
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Set<String> set = C807860Vfp.LIZ;
        return C807860Vfp.LIZJ(this.j, this.h, false, true);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Vlq] */
    public LoginGuideButtonPresenter(IFeedBottomBtnAbility ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.n = ability;
        this.q = new IAccountService.ILoginOrLogoutListener() { // from class: X.0Vlq
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "LoginGuideButtonPresenter";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (i == 1 && this.a.n.isShowing()) {
                    Set<String> set = C807860Vfp.LIZ;
                    C807860Vfp.LIZ("已登录: 重置 button");
                    this.a.n.LIZIZ();
                }
            }
        };
        this.r = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS317S0000000_19.get$arr$(381));
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        Aweme aweme;
        CommonBtnBasicInfoStruct commonBtnBasicInfoStructLIZ;
        FeedBottomBtnTemplateView feedBottomBtnTemplateView;
        List<BtnUnit> list;
        BtnUnit btnUnit;
        C14F2 c14f2LIZ;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (commonBtnBasicInfoStructLIZ = this.n.LIZ(aweme)) != null) {
            View view = getView();
            if ((view instanceof FeedBottomBtnTemplateView) && (feedBottomBtnTemplateView = (FeedBottomBtnTemplateView) view) != null && (list = commonBtnBasicInfoStructLIZ.buttons) != null && (btnUnit = (BtnUnit) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (c14f2LIZ = C20275414Ez.LIZ(btnUnit)) != null) {
                feedBottomBtnTemplateView.LIZLLL(c14f2LIZ, new ACListenerS32S0200000_19(this, videoItemParams, 20));
            }
        }
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        String aid;
        QLiveData<Boolean> qLiveData;
        QLiveData<String> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        Set<String> set = C807860Vfp.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observeVM ");
        Aweme aweme = this.j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C807860Vfp.LIZ(StringBuilderCache.release(sb));
        AObjectS157S0100000_19 aObjectS157S0100000_19 = new AObjectS157S0100000_19(this, 30);
        if (FeedSelectLiveDataOptAB.LIZ()) {
            FeedItemFragmentVM feedItemFragmentVM = this.e;
            if (feedItemFragmentVM != null && (qLiveData3 = feedItemFragmentVM.b) != null) {
                qLiveData3.delayObserve(fragment, aObjectS157S0100000_19);
            }
        } else {
            FeedItemFragmentVM feedItemFragmentVM2 = this.e;
            if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.b) != null) {
                qLiveData.observe(fragment, aObjectS157S0100000_19);
            }
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.e;
        if (feedItemFragmentVM3 != null && (qLiveData2 = feedItemFragmentVM3.O4) != null) {
            qLiveData2.observe(fragment, new AObserverS249S0100000_19(this, 8));
        }
    }

    @Override // X.AbstractC816780VuD, X.C818380Vwn, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        AccountProxyService.get().addLoginOrLogoutListener(this.q);
        if (!this.o) {
            Set<String> set = C807860Vfp.LIZ;
            if (AccountProxyService.userService().isLogin()) {
                C807860Vfp.LIZ("LoginGuideButtonManager.needSetVVObserve: 已登录");
                return;
            }
            if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                C807860Vfp.LIZ("LoginGuideButtonManager.needSetVVObserve: 未成年人模式");
                return;
            }
            if (ComplianceServiceProvider.businessService().isGuestMode()) {
                C807860Vfp.LIZ("LoginGuideButtonManager.needSetVVObserve: 基本模式");
                return;
            }
            this.o = true;
            C1025120cfr c1025120cfr = this.videoItemParams.feedItemFragment;
            FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr, c1025120cfr.getFactory()).get(FeedItemFragmentVM.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mustBind:setOb:");
            sb.append(feedItemFragmentVM);
            C807860Vfp.LIZ(StringBuilderCache.release(sb));
            AObjectS157S0100000_19 aObjectS157S0100000_19 = new AObjectS157S0100000_19(this, 29);
            if (FeedSelectLiveDataOptAB.LIZ()) {
                QLiveData<Boolean> qLiveData = feedItemFragmentVM.b;
                C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
                Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                qLiveData.delayObserve(feedItemFragment, aObjectS157S0100000_19);
                return;
            }
            QLiveData<Boolean> qLiveData2 = feedItemFragmentVM.b;
            C1025120cfr feedItemFragment2 = this.videoItemParams.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
            qLiveData2.observe(feedItemFragment2, aObjectS157S0100000_19);
        }
    }
}
