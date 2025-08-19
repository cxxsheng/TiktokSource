package com.ss.android.ugc.aweme.search.common.ab;

import X.AbstractC1199580hDF;
import X.AbstractC621880OKp;
import X.C0BA5;
import X.C1164430gIY;
import X.C1175010gZc;
import X.C1175370gaC;
import X.C1175380gaD;
import X.C1179080ggB;
import X.C1179350ggc;
import X.C1182770gm8;
import X.C1194210h4a;
import X.C1194250h4e;
import X.C1194270h4g;
import X.C1194280h4h;
import X.C1194300h4j;
import X.C1194340h4n;
import X.C1194380h4r;
import X.C1194390h4s;
import X.C1194400h4t;
import X.C1194420h4v;
import X.C1194440h4x;
import X.C1194450h4y;
import X.C2201991Azy;
import X.InterfaceC1181790gkY;
import X.InterfaceC1182780gm9;
import X.InterfaceC1194460h4z;
import X.InterfaceC1194470h50;
import X.InterfaceC1194480h51;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS164S0100000_26;
import Y.AUListenerS205S0100000_20;
import Y.AUListenerS211S0100000_26;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.interpolator.EaseCubicInterpolator;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.commerce.mall.IECMallImmerseContainerAbility;
import com.ss.android.ugc.aweme.commerce.mall.IECMallImmerseDragAbility;
import com.ss.android.ugc.aweme.commerce.mall.IECMallImmerseRefreshAbility;
import com.ss.android.ugc.aweme.commerce.mall.IECMallImmerseSubPage;
import com.ss.android.ugc.aweme.commerce.mall.IECMallScrollAbility;
import com.ss.android.ugc.aweme.commerce.sdk.search.SearchMallServiceImpl;
import com.ss.android.ugc.aweme.commerce.service.search.ISearchMallService;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.common.ECSearchFragment;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.ab.ECSearchABBubbleGuideSettings;
import com.ss.android.ugc.aweme.search.common.ab.ECSearchABFragment;
import com.ss.android.ugc.aweme.search.common.ab.MallState;
import com.ss.android.ugc.aweme.search.common.ab.ReverseAnimationState;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.view.NestedFrameLayout;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.settings.newdesgin.SearchNewDesignEraAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class ECSearchABFragment extends ECSearchFragment implements IECMallImmerseSubPage, InterfaceC1182780gm9, InterfaceC1194470h50, InterfaceC1194460h4z, InterfaceC1181790gkY {
    public static final C1179080ggB Companion = new Object() { // from class: X.0ggB
    };
    public static Fragment mallFragment;
    public C1194300h4j abViewModel;
    public ValueAnimator alphaAnimation;
    public ValueAnimator collapseMallAnimation;
    public String enterFromSecond;
    public C1194340h4n mallGuideShowEvent;
    public ValueAnimator searchBarMaskAnimation;
    public GradientDrawable searchBarMaskGradient;
    public GradientDrawable searchMaskGradient;
    public Boolean shouldAnimationGuide;
    public C1194210h4a stayEvent;
    public CountDownTimer timer;
    public ValueAnimator valueAnimation;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy mBottomBehavior$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 790));
    public final C1194400h4t abPitaya = new C1194400h4t();
    public C1194270h4g contentHelper = new C1194270h4g(this);
    public Boolean canDealWithSlide = Boolean.TRUE;
    public Boolean firstTestDone = Boolean.FALSE;
    public final C1179350ggc ecSearchABResultProvider = new C0BA5() { // from class: X.0ggc
        @Override // X.C0BA5
        public final C1179360ggd getProvider() {
            Fragment fragmentUV;
            ECSearchResultFragment eCSearchResultFragment;
            C1175010gZc c1175010gZc;
            Fragment containerFragment = this.LIZ.getContainerFragment();
            if ((containerFragment instanceof C1175010gZc) && (c1175010gZc = (C1175010gZc) containerFragment) != null) {
                fragmentUV = c1175010gZc.uV();
            } else {
                fragmentUV = null;
            }
            if (!(fragmentUV instanceof ECSearchResultFragment) || (eCSearchResultFragment = (ECSearchResultFragment) fragmentUV) == null) {
                return null;
            }
            return eCSearchResultFragment.R;
        }
    };

    public static CountDownTimer android_os_CountDownTimer_fork_by_transmit_start(CountDownTimer countDownTimer) {
        if (countDownTimer != null) {
            CallbackContextCarrier.captureAndSet(countDownTimer);
        }
        return countDownTimer.start();
    }

    @Override // com.ss.android.ugc.aweme.search.common.ECSearchFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/common/ab/ECSearchABFragment";
    }

    @Override // com.ss.android.ugc.aweme.search.common.ECSearchFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ECSearchABFragment";
    }

    private final void cancelCountDown() {
        CountDownTimer countDownTimer = this.timer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    public final void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public final ECSearchABBottomSheetBehavior<FrameLayout> getMBottomBehavior() {
        return (ECSearchABBottomSheetBehavior) this.mBottomBehavior$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.commerce.mall.IECMallImmerseSubPage
    public void onNAStraightOutRenderEnd() {
        if (Intrinsics.areEqual(this.shouldAnimationGuide, Boolean.TRUE)) {
            handleAnimationReverse();
        }
    }

    @Override // X.InterfaceC1181790gkY
    public void onRefreshEnd() {
        SearchTool.LJIILJJIL(new Runnable() { // from class: X.0h4p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IECMallImmerseRefreshAbility iECMallImmerseRefreshAbility = IECMallImmerseRefreshAbility.Companion.get(this.a.getActivity());
                if (iECMallImmerseRefreshAbility != null) {
                    iECMallImmerseRefreshAbility.onFinishRefresh();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.commerce.mall.IECMallImmerseSubPage
    public boolean shouldAnimationGuide() {
        return Intrinsics.areEqual(this.shouldAnimationGuide, Boolean.TRUE);
    }

    private final void cancelAnimation() {
        ValueAnimator valueAnimator = this.valueAnimation;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.searchBarMaskAnimation;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = this.alphaAnimation;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        cancelCountDown();
    }

    private final void refresh() {
        C1175010gZc c1175010gZc;
        Fragment containerFragment = getContainerFragment();
        if ((containerFragment instanceof C1175010gZc) && (c1175010gZc = (C1175010gZc) containerFragment) != null) {
            c1175010gZc.xV(0, getMSearchParam());
        }
    }

    public void onDrawEnd() {
        IECMallImmerseDragAbility iECMallImmerseDragAbility = IECMallImmerseDragAbility.Companion.get(getActivity());
        if (iECMallImmerseDragAbility != null) {
            iECMallImmerseDragAbility.onDragFinish(true);
        }
    }

    public void onResultDrawEnd() {
        IECMallImmerseContainerAbility iECMallImmerseContainerAbility = IECMallImmerseContainerAbility.Companion.get(getActivity());
        if (iECMallImmerseContainerAbility != null) {
            iECMallImmerseContainerAbility.notifyMallRenderRealData("search_render_finish");
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.mall.IECMallImmerseSubPage
    public void onSearchPageHide() {
        IECMallImmerseSubPage.DefaultImpls.onSearchPageHide(this);
        C1194210h4a c1194210h4a = this.stayEvent;
        if (c1194210h4a != null) {
            c1194210h4a.LIZJ("exit_type", "switch_tab");
            c1194210h4a.LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.mall.IECMallImmerseSubPage
    public void showMallDefaultUI() {
        IECMallImmerseSubPage.DefaultImpls.showMallDefaultUI(this);
        C1194300h4j c1194300h4j = this.abViewModel;
        if (c1194300h4j != null && c1194300h4j.b.getValue() == MallState.FOLD) {
            return;
        }
        showMallFold(false);
    }

    public final void startCountDown() {
        final long jLIZIZ = ((C1194450h4y) ECSearchABConfigSetting.LIZIZ.getValue()).LIZIZ() * 1000;
        CountDownTimer countDownTimer = new CountDownTimer(jLIZIZ) { // from class: X.0h4i
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onTick(long j) {
            }

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    this.LIZ.startAlphaAnimation(false);
                    C1194340h4n c1194340h4n = this.LIZ.mallGuideShowEvent;
                    if (c1194340h4n != null) {
                        c1194340h4n.LJ("mall_guide_timeout");
                        c1194340h4n.LIZLLL();
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        this.timer = countDownTimer;
        android_os_CountDownTimer_fork_by_transmit_start(countDownTimer);
    }

    @Override // X.InterfaceC1194470h50
    public void switchMall() {
        SearchTool.LJIILJJIL(new Runnable() { // from class: X.0h4k
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IECMallImmerseContainerAbility iECMallImmerseContainerAbility = IECMallImmerseContainerAbility.Companion.get(this.a.getActivity());
                if (iECMallImmerseContainerAbility != null) {
                    iECMallImmerseContainerAbility.switchToMallStyle("pitaya");
                }
            }
        });
        C1194210h4a c1194210h4a = this.stayEvent;
        if (c1194210h4a != null) {
            c1194210h4a.LIZJ("exit_type", "pitaya");
            c1194210h4a.LJ();
        }
    }

    private final int getDefaultUIMarginTop() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.w0t);
        if (view_$_findCachedViewById != null) {
            return view_$_findCachedViewById.getMeasuredHeight() - this.contentHelper.LIZ();
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 21, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    private final void injectEnterFromSecond() {
        String strSubstring;
        int iIndexOf$default;
        String enterFromSecond = getMSearchParam().getEnterFromSecond();
        if (enterFromSecond != null) {
            String enterFromSecond2 = getMSearchParam().getEnterFromSecond();
            if (enterFromSecond2 != null) {
                iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) enterFromSecond2, "__mallpage_search", 0, false, 6, (Object) null);
            } else {
                iIndexOf$default = 0;
            }
            strSubstring = enterFromSecond.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = null;
        }
        this.enterFromSecond = strSubstring;
    }

    private final void setBottomBehavior() {
        getMBottomBehavior().setPeekHeight(this.contentHelper.LIZ());
        getMBottomBehavior().h = false;
        getMBottomBehavior().i = false;
        getMBottomBehavior().z = false;
        getMBottomBehavior().setState(5);
        getMBottomBehavior().LJFF(new AbstractC1199580hDF() { // from class: X.0h4f
            @Override // X.AbstractC1199580hDF
            public final void LIZIZ(View bottomSheet, int i) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (!Intrinsics.areEqual(this.LIZ.canDealWithSlide, Boolean.TRUE)) {
                    return;
                }
                this.LIZ.handleStateChanged(i);
            }

            @Override // X.AbstractC1199580hDF
            public final void LIZ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (!Intrinsics.areEqual(this.LIZ.canDealWithSlide, Boolean.TRUE)) {
                    return;
                }
                C1194300h4j c1194300h4j = this.LIZ.abViewModel;
                if (c1194300h4j != null && c1194300h4j.b.getValue() != MallState.FULL) {
                    this.LIZ.handleSlide(bottomSheet, f);
                    this.LIZ.setMallContainerMarginTop(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                Iterator<InterfaceC1194480h51> it = C1194440h4x.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().onSlide();
                }
                IECMallImmerseContainerAbility iECMallImmerseContainerAbility = IECMallImmerseContainerAbility.Companion.get(this.LIZ.getActivity());
                if (iECMallImmerseContainerAbility != null) {
                    iECMallImmerseContainerAbility.notifyMallRenderRealData("search_ab_slide_panel");
                }
            }
        });
    }

    private final void showMall() {
        int i;
        Fragment fragment = mallFragment;
        if (fragment != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.xb2, fragment, "TAG");
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            ECSearchABBottomSheetBehavior<FrameLayout> mBottomBehavior = getMBottomBehavior();
            if (Intrinsics.areEqual(this.shouldAnimationGuide, Boolean.TRUE)) {
                i = 3;
            } else {
                i = 4;
            }
            mBottomBehavior.setState(i);
            getMBottomBehavior().z = true;
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.xb1);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(0);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.common.ECSearchFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        cancelAnimation();
        super.onDestroyView();
        CopyOnWriteArrayList<InterfaceC1182780gm9> copyOnWriteArrayList = C1182770gm8.LIZ;
        C1182770gm8.LIZ.remove(this);
        this.abPitaya.getClass();
        PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).removeMessageHandler("ecom_mall_search_guide");
        C1194210h4a c1194210h4a = this.stayEvent;
        if (c1194210h4a != null) {
            c1194210h4a.LIZJ("exit_type", "destroy");
            c1194210h4a.LJ();
        }
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.commerce.mall.IECMallImmerseSubPage
    public void onRefresh() {
        if (!Intrinsics.areEqual(getMSearchParam().getEnterMethod(), "homepage_pulldown")) {
            getMSearchParam().setEnterMethod("homepage_pulldown");
            getMSearchParam().setSearchFrom("homepage_pulldown");
            new ECSearchParam.Builder().convertParams(getMSearchParam());
        }
        refresh();
    }

    @Override // com.ss.android.ugc.aweme.commerce.mall.IECMallImmerseSubPage
    public void showMallCommonStyle() {
        if (!Intrinsics.areEqual(this.canDealWithSlide, Boolean.TRUE)) {
            return;
        }
        IECMallImmerseSubPage.DefaultImpls.showMallCommonStyle(this);
        C1194300h4j c1194300h4j = this.abViewModel;
        if (c1194300h4j != null && c1194300h4j.Yk1()) {
            return;
        }
        showMallDefault(null);
        C1194340h4n c1194340h4n = this.mallGuideShowEvent;
        if (c1194340h4n == null) {
            return;
        }
        c1194340h4n.LJ("show_default");
        c1194340h4n.LIZLLL();
    }

    @Override // X.InterfaceC1194470h50
    public void userWillLeave() {
        C1194300h4j c1194300h4j = this.abViewModel;
        if (c1194300h4j != null && c1194300h4j.b.getValue() == MallState.FULL) {
            return;
        }
        C1194300h4j c1194300h4j2 = this.abViewModel;
        if (c1194300h4j2 != null && c1194300h4j2.b.getValue() == MallState.HOLD) {
            return;
        }
        C1194300h4j c1194300h4j3 = this.abViewModel;
        if (c1194300h4j3 != null && c1194300h4j3.Yk1()) {
            return;
        }
        SearchTool.LJIILJJIL(new Runnable() { // from class: X.0h4u
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.startAlphaAnimation(true);
            }
        });
        C1194340h4n c1194340h4n = this.mallGuideShowEvent;
        if (c1194340h4n != null) {
            c1194340h4n.LJ("user_will_leave");
            c1194340h4n.LIZLLL();
        }
    }

    private final void startBarMaskAnim() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.w4w);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setAlpha(0.7f);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.w4w);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setVisibility(0);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.w4w);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setBackgroundColor(-1);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.7f, 0.0f);
        this.searchBarMaskAnimation = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        }
        ValueAnimator valueAnimator = this.searchBarMaskAnimation;
        if (valueAnimator != null) {
            valueAnimator.setDuration(200L);
        }
        ValueAnimator valueAnimator2 = this.searchBarMaskAnimation;
        if (valueAnimator2 != null) {
            valueAnimator2.addUpdateListener(new AUListenerS211S0100000_26(this, 26));
        }
        ValueAnimator valueAnimator3 = this.searchBarMaskAnimation;
        if (valueAnimator3 != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator3, new Animator.AnimatorListener() { // from class: X.0h4c
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) throws JSONException {
                    String curUserId;
                    IAccountUserService iAccountUserServiceUserService;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view_$_findCachedViewById4 = this.a._$_findCachedViewById(R.id.w4w);
                    if (view_$_findCachedViewById4 != null) {
                        view_$_findCachedViewById4.setVisibility(8);
                    }
                    View view_$_findCachedViewById5 = this.a._$_findCachedViewById(R.id.w4w);
                    if (view_$_findCachedViewById5 != null) {
                        view_$_findCachedViewById5.setAlpha(0.8f);
                    }
                    View view_$_findCachedViewById6 = this.a._$_findCachedViewById(R.id.xcb);
                    if (view_$_findCachedViewById6 != null) {
                        view_$_findCachedViewById6.setVisibility(8);
                    }
                    View view_$_findCachedViewById7 = this.a._$_findCachedViewById(R.id.xcb);
                    if (view_$_findCachedViewById7 != null) {
                        view_$_findCachedViewById7.setAlpha(1.0f);
                    }
                    View view_$_findCachedViewById8 = this.a._$_findCachedViewById(R.id.w0s);
                    if (view_$_findCachedViewById8 != null) {
                        view_$_findCachedViewById8.setVisibility(8);
                    }
                    View view_$_findCachedViewById9 = this.a._$_findCachedViewById(R.id.w0s);
                    if (view_$_findCachedViewById9 != null) {
                        view_$_findCachedViewById9.setAlpha(1.0f);
                    }
                    ECSearchABFragment eCSearchABFragment = this.a;
                    C1194270h4g c1194270h4g = eCSearchABFragment.contentHelper;
                    String needSendCloseExtra = eCSearchABFragment.getMSearchParam().getNeedSendCloseExtra();
                    c1194270h4g.getClass();
                    IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
                    if (iAccountServiceLIZLLL != null && (iAccountUserServiceUserService = iAccountServiceLIZLLL.userService()) != null && iAccountUserServiceUserService.isLogin()) {
                        curUserId = iAccountUserServiceUserService.getCurUserId();
                    } else {
                        curUserId = null;
                    }
                    if (curUserId != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("first_enter_ab_search-");
                        sb.append(curUserId);
                        String strRelease = StringBuilderCache.release(sb);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("first_enter_ab_search_time-");
                        sb2.append(curUserId);
                        String strRelease2 = StringBuilderCache.release(sb2);
                        if (C2201991Azy.LJ().LIZ.getBoolean(strRelease, true)) {
                            ISearchMallService iSearchMallServiceLIZIZ = SearchMallServiceImpl.LIZIZ();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("search_scene", "abpage_search");
                            if (needSendCloseExtra != null) {
                                jSONObject.put(MiPushMessage.KEY_EXTRA, needSendCloseExtra);
                            }
                            iSearchMallServiceLIZIZ.LIZ("ab_page_search_mall_slide_full", jSONObject);
                            C2201991Azy.LJ().LJIIIZ(strRelease, false);
                            C2201991Azy.LJ().LJII(strRelease2, System.currentTimeMillis());
                        } else if ((System.currentTimeMillis() - C2201991Azy.LJ().LIZIZ(strRelease2, 0L)) / 86400000 >= ((Number) ECSearchABBubbleGuideSettings.LIZ.getValue()).intValue()) {
                            ISearchMallService iSearchMallServiceLIZIZ2 = SearchMallServiceImpl.LIZIZ();
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("search_scene", "abpage_search");
                            if (needSendCloseExtra != null) {
                                jSONObject2.put(MiPushMessage.KEY_EXTRA, needSendCloseExtra);
                            }
                            iSearchMallServiceLIZIZ2.LIZ("ab_page_search_mall_slide_full", jSONObject2);
                            C2201991Azy.LJ().LJII(strRelease2, System.currentTimeMillis());
                        }
                    }
                    IECMallImmerseDragAbility iECMallImmerseDragAbility = IECMallImmerseDragAbility.Companion.get(this.a.getActivity());
                    if (iECMallImmerseDragAbility != null) {
                        iECMallImmerseDragAbility.onDragFinish(true);
                    }
                }
            });
        }
        ValueAnimator valueAnimator4 = this.searchBarMaskAnimation;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
    }

    private final void handleAnimationReverse() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.w4w);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setAlpha(0.0f);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.w4w);
        int topOffsetDirectly = 0;
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setVisibility(0);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.w4w);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setBackgroundColor(-1);
        }
        IECMallImmerseDragAbility iECMallImmerseDragAbility = IECMallImmerseDragAbility.Companion.get(getActivity());
        if (iECMallImmerseDragAbility != null) {
            topOffsetDirectly = iECMallImmerseDragAbility.getTopOffsetDirectly();
        }
        setMaskMarginTop(topOffsetDirectly);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(1, 170);
        this.searchBarMaskAnimation = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        }
        ValueAnimator valueAnimator = this.searchBarMaskAnimation;
        if (valueAnimator != null) {
            this.contentHelper.getClass();
            valueAnimator.setDuration(300L);
        }
        ValueAnimator valueAnimator2 = this.searchBarMaskAnimation;
        if (valueAnimator2 != null) {
            valueAnimator2.addUpdateListener(new AUListenerS205S0100000_20(this, 79));
        }
        ValueAnimator valueAnimator3 = this.searchBarMaskAnimation;
        if (valueAnimator3 != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator3, new Animator.AnimatorListener() { // from class: X.0WRY
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view_$_findCachedViewById4 = this.a._$_findCachedViewById(R.id.w4w);
                    if (view_$_findCachedViewById4 != null) {
                        view_$_findCachedViewById4.setVisibility(8);
                    }
                    View view_$_findCachedViewById5 = this.a._$_findCachedViewById(R.id.w4w);
                    if (view_$_findCachedViewById5 != null) {
                        view_$_findCachedViewById5.setAlpha(1.0f);
                    }
                    View view_$_findCachedViewById6 = this.a._$_findCachedViewById(R.id.xcb);
                    if (view_$_findCachedViewById6 != null) {
                        view_$_findCachedViewById6.setVisibility(8);
                    }
                    View view_$_findCachedViewById7 = this.a._$_findCachedViewById(R.id.xcb);
                    if (view_$_findCachedViewById7 != null) {
                        view_$_findCachedViewById7.setAlpha(1.0f);
                    }
                    this.a.collapseMallAnimation();
                }
            });
        }
        ValueAnimator valueAnimator4 = this.searchBarMaskAnimation;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
    }

    private final void initAnimationReverseUI() {
        IECMallImmerseDragAbility iECMallImmerseDragAbility = IECMallImmerseDragAbility.Companion.get(getActivity());
        if (iECMallImmerseDragAbility != null) {
            iECMallImmerseDragAbility.notifyABAnimationReverseState(ReverseAnimationState.INIT.getValue());
            iECMallImmerseDragAbility.initAnimationReverseUIStart();
        }
        int height = 0;
        setMallContainerMarginTop(0);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.xb1);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setBackground(null);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.xb2);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setBackground(null);
        }
        CardView cardView = (CardView) _$_findCachedViewById(R.id.xb6);
        if (cardView != null) {
            cardView.setRadius(0.0f);
        }
        CardView cardView2 = (CardView) _$_findCachedViewById(R.id.xb6);
        if (cardView2 != null) {
            cardView2.setCardElevation(0.0f);
        }
        NestedFrameLayout nestedFrameLayout = (NestedFrameLayout) _$_findCachedViewById(R.id.xb1);
        if (nestedFrameLayout != null) {
            nestedFrameLayout.setNestedScrollingEnabled(true);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.xb7);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setVisibility(8);
        }
        this.contentHelper.getClass();
        setContentMargin(0, false);
        ECSearchABBottomSheetBehavior<FrameLayout> mBottomBehavior = getMBottomBehavior();
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.w0t);
        if (view_$_findCachedViewById4 != null) {
            height = view_$_findCachedViewById4.getHeight();
        }
        mBottomBehavior.setPeekHeight(height);
    }

    private final void initView() {
        ViewGroup viewGroup;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.y0c);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(8);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id._0u__res_0x7f0aaecf);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setVisibility(8);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.alb);
        if (view_$_findCachedViewById3 != null) {
            View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.w6e);
            if ((view_$_findCachedViewById4 instanceof ViewGroup) && (viewGroup = (ViewGroup) view_$_findCachedViewById4) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view_$_findCachedViewById3);
            }
        }
        if (SearchNewDesignEraAB.INSTANCE.enable() && getContext() != null) {
            View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.w69);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D161823"));
            view_$_findCachedViewById5.setBackground(gradientDrawable);
        }
        View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.w6e);
        if (view_$_findCachedViewById6 != null) {
            view_$_findCachedViewById6.setBackground(null);
        }
        NestedFrameLayout nestedFrameLayout = (NestedFrameLayout) _$_findCachedViewById(R.id.xb1);
        if (nestedFrameLayout != null) {
            nestedFrameLayout.setNestedScrollingEnabled(false);
        }
    }

    private final void showMallFull() {
        C1194300h4j c1194300h4j = this.abViewModel;
        if (c1194300h4j != null) {
            MallState state = MallState.FULL;
            Intrinsics.checkNotNullParameter(state, "state");
            c1194300h4j.a.setValue(state);
        }
        IECMallImmerseDragAbility iECMallImmerseDragAbility = IECMallImmerseDragAbility.Companion.get(getActivity());
        if (iECMallImmerseDragAbility != null) {
            iECMallImmerseDragAbility.adjustMallTheme();
        }
        int height = 0;
        setMallContainerMarginTop(0);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.xb1);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setBackground(null);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.xb2);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setBackground(null);
        }
        CardView cardView = (CardView) _$_findCachedViewById(R.id.xb6);
        if (cardView != null) {
            cardView.setRadius(0.0f);
        }
        CardView cardView2 = (CardView) _$_findCachedViewById(R.id.xb6);
        if (cardView2 != null) {
            cardView2.setCardElevation(0.0f);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.xb6);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setBackground(null);
        }
        NestedFrameLayout nestedFrameLayout = (NestedFrameLayout) _$_findCachedViewById(R.id.xb1);
        if (nestedFrameLayout != null) {
            nestedFrameLayout.setNestedScrollingEnabled(true);
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.xb7);
        if (view_$_findCachedViewById4 != null) {
            view_$_findCachedViewById4.setVisibility(8);
        }
        this.contentHelper.getClass();
        setContentMargin(0, false);
        ECSearchABBottomSheetBehavior<FrameLayout> mBottomBehavior = getMBottomBehavior();
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.w0t);
        if (view_$_findCachedViewById5 != null) {
            height = view_$_findCachedViewById5.getHeight();
        }
        mBottomBehavior.setPeekHeight(height);
        startBarMaskAnim();
    }

    public final void collapseMallAnimation() {
        int iRoundToInt;
        int[] iArr = new int[2];
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.w0t);
        if (view_$_findCachedViewById != null) {
            iRoundToInt = view_$_findCachedViewById.getHeight();
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        iArr[0] = iRoundToInt - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        iArr[1] = this.contentHelper.LIZ();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
        this.valueAnimation = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            this.contentHelper.getClass();
            valueAnimatorOfInt.setDuration(600L);
        }
        ValueAnimator valueAnimator = this.valueAnimation;
        if (valueAnimator != null) {
            valueAnimator.setInterpolator(new EaseCubicInterpolator() { // from class: X.0ffP
                {
                    PointF pointF = this.mControlPoint1;
                    pointF.x = 0.25f;
                    pointF.y = 0.1f;
                    PointF pointF2 = this.mControlPoint2;
                    pointF2.x = 0.25f;
                    pointF2.y = 1.0f;
                }
            });
        }
        ValueAnimator valueAnimator2 = this.valueAnimation;
        if (valueAnimator2 != null) {
            valueAnimator2.addUpdateListener(new AUListenerS211S0100000_26(this, 23));
        }
        ValueAnimator valueAnimator3 = this.valueAnimation;
        if (valueAnimator3 != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator3, new Animator.AnimatorListener() { // from class: X.0h4d
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ECSearchABFragment eCSearchABFragment = this.a;
                    eCSearchABFragment.canDealWithSlide = Boolean.TRUE;
                    View view_$_findCachedViewById2 = eCSearchABFragment._$_findCachedViewById(R.id.xb4);
                    if (view_$_findCachedViewById2 != null) {
                        view_$_findCachedViewById2.setVisibility(0);
                    }
                    View view_$_findCachedViewById3 = this.a._$_findCachedViewById(R.id.w0r);
                    if (view_$_findCachedViewById3 != null) {
                        view_$_findCachedViewById3.setVisibility(8);
                    }
                    ECSearchABFragment eCSearchABFragment2 = this.a;
                    C1194270h4g c1194270h4g = eCSearchABFragment2.contentHelper;
                    c1194270h4g.getClass();
                    eCSearchABFragment2.showMallDefault(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - c1194270h4g.LIZIZ));
                    IECMallImmerseDragAbility iECMallImmerseDragAbility = IECMallImmerseDragAbility.Companion.get(this.a.getActivity());
                    if (iECMallImmerseDragAbility != null) {
                        iECMallImmerseDragAbility.updateMainPanelLayout(0);
                        iECMallImmerseDragAbility.notifyABAnimationReverseState(ReverseAnimationState.END.getValue());
                    }
                    IECMallImmerseContainerAbility iECMallImmerseContainerAbility = IECMallImmerseContainerAbility.Companion.get(this.a.getActivity());
                    if (iECMallImmerseContainerAbility != null) {
                        iECMallImmerseContainerAbility.resumeNotifyMallRenderRealData();
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ECSearchABFragment eCSearchABFragment = this.a;
                    eCSearchABFragment.canDealWithSlide = Boolean.FALSE;
                    View view_$_findCachedViewById2 = eCSearchABFragment._$_findCachedViewById(R.id.xb4);
                    if (view_$_findCachedViewById2 != null) {
                        view_$_findCachedViewById2.setVisibility(8);
                    }
                    View view_$_findCachedViewById3 = this.a._$_findCachedViewById(R.id.w0r);
                    if (view_$_findCachedViewById3 != null) {
                        view_$_findCachedViewById3.setVisibility(0);
                    }
                    IECMallImmerseDragAbility.Companion companion = IECMallImmerseDragAbility.Companion;
                    IECMallImmerseDragAbility iECMallImmerseDragAbility = companion.get(this.a.getActivity());
                    if (iECMallImmerseDragAbility != null) {
                        iECMallImmerseDragAbility.initAnimationReverseUIRevert();
                        iECMallImmerseDragAbility.notifyABAnimationReverseState(ReverseAnimationState.START.getValue());
                    }
                    View view_$_findCachedViewById4 = this.a._$_findCachedViewById(R.id.xb9);
                    if (view_$_findCachedViewById4 != null) {
                        view_$_findCachedViewById4.setVisibility(0);
                    }
                    ECSearchABFragment eCSearchABFragment2 = this.a;
                    eCSearchABFragment2.contentHelper.getClass();
                    eCSearchABFragment2.setViewHeight(C1194270h4g.LIZIZ(), this.a._$_findCachedViewById(R.id.xb9));
                    View view_$_findCachedViewById5 = this.a._$_findCachedViewById(R.id.xb8);
                    if (view_$_findCachedViewById5 != null) {
                        view_$_findCachedViewById5.setVisibility(8);
                    }
                    View view_$_findCachedViewById6 = this.a._$_findCachedViewById(R.id.xb__res_0x7f0a98c8);
                    if (view_$_findCachedViewById6 != null) {
                        view_$_findCachedViewById6.setVisibility(8);
                    }
                    View view_$_findCachedViewById7 = this.a._$_findCachedViewById(R.id.w0s);
                    if (view_$_findCachedViewById7 != null) {
                        view_$_findCachedViewById7.setVisibility(0);
                    }
                    View view_$_findCachedViewById8 = this.a._$_findCachedViewById(R.id.xb7);
                    if (view_$_findCachedViewById8 != null) {
                        view_$_findCachedViewById8.setVisibility(0);
                    }
                    View view_$_findCachedViewById9 = this.a._$_findCachedViewById(R.id.xb7);
                    if (view_$_findCachedViewById9 != null) {
                        view_$_findCachedViewById9.setBackgroundColor(-1);
                    }
                    View view_$_findCachedViewById10 = this.a._$_findCachedViewById(R.id.xb2);
                    if (view_$_findCachedViewById10 != null) {
                        view_$_findCachedViewById10.setBackgroundResource(R.drawable.__res_0x7f081a53);
                    }
                    CardView cardView = (CardView) this.a._$_findCachedViewById(R.id.xb6);
                    if (cardView != null) {
                        cardView.setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    NestedFrameLayout nestedFrameLayout = (NestedFrameLayout) this.a._$_findCachedViewById(R.id.xb1);
                    if (nestedFrameLayout != null) {
                        nestedFrameLayout.setNestedScrollingEnabled(false);
                    }
                    this.a.getMBottomBehavior().setState(4);
                    IECMallImmerseDragAbility iECMallImmerseDragAbility2 = companion.get(this.a.getActivity());
                    if (iECMallImmerseDragAbility2 != null) {
                        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        this.a.contentHelper.getClass();
                        iECMallImmerseDragAbility2.updateMainPanelLayout(-(iRoundToInt2 - C1194270h4g.LIZIZ()));
                    }
                }
            });
        }
        ValueAnimator valueAnimator4 = this.valueAnimation;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
    }

    public final void showMallHold() {
        int i;
        ViewGroup.LayoutParams layoutParams;
        C1194300h4j c1194300h4j = this.abViewModel;
        if (c1194300h4j != null) {
            MallState state = MallState.HOLD;
            Intrinsics.checkNotNullParameter(state, "state");
            c1194300h4j.a.setValue(state);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.xb9);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(8);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.xb9);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setAlpha(1.0f);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.xb8);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setVisibility(0);
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.xb8);
        if (view_$_findCachedViewById4 != null && (layoutParams = view_$_findCachedViewById4.getLayoutParams()) != null) {
            this.contentHelper.getClass();
            layoutParams.height = C1194270h4g.LIZLLL();
            View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.xb8);
            if (view_$_findCachedViewById5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById5, layoutParams);
            }
        }
        int[] iArr = new int[2];
        ECSearchABBottomSheetBehavior<FrameLayout> mBottomBehavior = getMBottomBehavior();
        if (mBottomBehavior.d) {
            i = -1;
        } else {
            i = mBottomBehavior.b;
        }
        iArr[0] = i;
        this.contentHelper.getClass();
        iArr[1] = C1194270h4g.LIZLLL();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
        this.valueAnimation = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            this.contentHelper.getClass();
            valueAnimatorOfInt.setDuration(800L);
        }
        ValueAnimator valueAnimator = this.valueAnimation;
        if (valueAnimator != null) {
            valueAnimator.setInterpolator(new LinearInterpolator());
        }
        ValueAnimator valueAnimator2 = this.valueAnimation;
        if (valueAnimator2 != null) {
            valueAnimator2.addUpdateListener(new AUListenerS211S0100000_26(this, 25));
        }
        ValueAnimator valueAnimator3 = this.valueAnimation;
        if (valueAnimator3 != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator3, new Animator.AnimatorListener() { // from class: X.0h4m
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ECSearchABFragment eCSearchABFragment = this.a;
                    eCSearchABFragment.contentHelper.getClass();
                    eCSearchABFragment.setContentMargin(C1194270h4g.LIZLLL() - this.a.contentHelper.LIZIZ, false);
                    this.a.startCountDown();
                }
            });
        }
        ValueAnimator valueAnimator4 = this.valueAnimation;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
    }

    private final void initData() {
        MutableLiveData mutableLiveData;
        int iIntValue;
        int iIntValue2;
        this.abViewModel = (C1194300h4j) ViewModelProviders.of(this).get(C1194300h4j.class);
        Map<String, Object> map = C1194250h4e.LIZ;
        boolean zAreEqual = Intrinsics.areEqual(getMSearchParam().isHitABPageAnimationCrowd(), Boolean.TRUE);
        boolean z = false;
        if (C1194250h4e.LIZJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enter_ab_search_with_edu_anim_time_list_did-");
            sb.append(DeviceRegisterManager.getDeviceId());
            String strRelease = StringBuilderCache.release(sb);
            Object obj = C1194250h4e.LIZLLL;
            if (obj == null) {
                C1194250h4e.LIZ(strRelease);
            } else {
                Set<String> stringSet = C2201991Azy.LJ().LIZ.getStringSet(strRelease, new HashSet());
                long jCurrentTimeMillis = System.currentTimeMillis();
                Integer num = NumberOperationKt.toInt(obj);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 1;
                }
                long j = jCurrentTimeMillis - ((((iIntValue * 1000) * 60) * 60) * 24);
                Intrinsics.checkNotNull(stringSet);
                Iterator<T> it = stringSet.iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        Intrinsics.checkNotNull(next);
                        Integer num2 = NumberOperationKt.toInt(next);
                        if (num2 != null) {
                            iIntValue2 = num2.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        if (iIntValue2 >= j && (i = i + 1) > C1194250h4e.LJ) {
                            if (C1194250h4e.LJFF && zAreEqual) {
                                C1194250h4e.LIZ(strRelease);
                            }
                        }
                    } else {
                        C1194250h4e.LIZ(strRelease);
                        break;
                    }
                }
            }
            z = true;
        }
        this.shouldAnimationGuide = Boolean.valueOf(z);
        injectEnterFromSecond();
        C1194210h4a c1194210h4a = new C1194210h4a();
        this.stayEvent = c1194210h4a;
        c1194210h4a.LIZJ = System.currentTimeMillis();
        c1194210h4a.LIZJ("enter_from", getMSearchParam().getEnterFrom());
        c1194210h4a.LIZJ("enter_from_second", getMSearchParam().getEnterFromSecond());
        c1194210h4a.LIZJ("gd_label", getMSearchParam().getGdLabel());
        c1194210h4a.LIZJ("page_name", "mallpage_search");
        c1194210h4a.LIZJ("page_type", String.valueOf(getMSearchParam().getPageType()));
        C1194340h4n c1194340h4n = new C1194340h4n();
        this.mallGuideShowEvent = c1194340h4n;
        c1194340h4n.LIZJ("enter_from", getMSearchParam().getEnterFrom());
        c1194340h4n.LIZJ("enter_from_second", getMSearchParam().getEnterFromSecond());
        c1194340h4n.LIZJ("page_name", "mallpage_search");
        c1194340h4n.LIZJ("search_keyword", getMSearchParam().getKeyword());
        c1194340h4n.LJ("show_default");
        c1194340h4n.LIZLLL();
        TextView textView = (TextView) _$_findCachedViewById(R.id.w67);
        if (textView != null) {
            textView.setText(getMSearchParam().getKeyword());
        }
        mobTrendingWord("trending_words_show");
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.w68);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS40S0100000_2(this, 3682));
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.w6__res_0x7f0a975b);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS40S0100000_2(this, 3683));
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.w67);
        if (view_$_findCachedViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, new ACListenerS40S0100000_2(this, 3684));
        }
        CopyOnWriteArrayList<InterfaceC1182780gm9> copyOnWriteArrayList = C1182770gm8.LIZ;
        C1182770gm8.LIZ.add(this);
        this.abPitaya.getClass();
        PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).registerMessageHandler("ecom_mall_search_guide", new PTYMessageHandler() { // from class: com.ss.android.ugc.aweme.search.common.ab.ECSearchABPitaya$registerGuidePitaya$1
            @Override // com.bytedance.pitaya.api.PTYMessageHandler
            public JSONObject onMessage(JSONObject message) {
                InterfaceC1194470h50 interfaceC1194470h50;
                Intrinsics.checkNotNullParameter(message, "message");
                try {
                    String strOptString = message.optString("trigger_source");
                    if (Intrinsics.areEqual(strOptString, "switch_page_mall")) {
                        InterfaceC1194470h50 interfaceC1194470h502 = this;
                        if (interfaceC1194470h502 != null) {
                            interfaceC1194470h502.switchMall();
                            return message;
                        }
                        return message;
                    }
                    if (Intrinsics.areEqual(strOptString, "user_will_leave") && (interfaceC1194470h50 = this) != null) {
                        interfaceC1194470h50.userWillLeave();
                        return message;
                    }
                    return message;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ab.ECSearchABPitaya$registerGuidePitaya$1", "ome", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
        });
        showMall();
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.xb7);
        if (view_$_findCachedViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById4, new View.OnClickListener() { // from class: X.04jl
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1223404jl.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1223404jl viewOnClickListenerC1223404jl, View view) {
                    String simpleName;
                    viewOnClickListenerC1223404jl.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(viewOnClickListenerC1223404jl.toString());
                            sb2.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ab.ECSearchABFragment$initData$4", "com_ss_android_ugc_aweme_search_common_ab_ECSearchABFragment$initData$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        ECSearchABLinearLayout eCSearchABLinearLayout = (ECSearchABLinearLayout) _$_findCachedViewById(R.id.w0s);
        if (eCSearchABLinearLayout != null) {
            eCSearchABLinearLayout.a = this.ecSearchABResultProvider;
        }
        C1194300h4j c1194300h4j = this.abViewModel;
        if (c1194300h4j != null && (mutableLiveData = c1194300h4j.b) != null) {
            mutableLiveData.observe(this, new AObjectS164S0100000_26(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        }
    }

    @Override // X.InterfaceC1194460h4z
    public void updateContentHeight(int i) {
        getMBottomBehavior().setPeekHeight(this.contentHelper.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.commerce.mall.IECMallImmerseSubPage
    public void notifyContainerHeightChange(int i) {
        int i2;
        IECMallImmerseSubPage.DefaultImpls.notifyContainerHeightChange(this, i);
        ECSearchABBottomSheetBehavior<FrameLayout> mBottomBehavior = getMBottomBehavior();
        ECSearchABBottomSheetBehavior<FrameLayout> mBottomBehavior2 = getMBottomBehavior();
        if (mBottomBehavior2.d) {
            i2 = -1;
        } else {
            i2 = mBottomBehavior2.b;
        }
        mBottomBehavior.setPeekHeight(i2 + i);
    }

    @Override // com.ss.android.ugc.aweme.commerce.mall.IECMallImmerseSubPage
    public void notifySearchCardHeight(int i) {
        C1194270h4g c1194270h4g = this.contentHelper;
        if (i != c1194270h4g.LIZIZ) {
            c1194270h4g.LIZIZ = i;
            C2201991Azy.LJ().LJI("mall_search_height_ab", c1194270h4g.LIZIZ);
            InterfaceC1194460h4z interfaceC1194460h4z = c1194270h4g.LIZ;
            if (interfaceC1194460h4z != null) {
                interfaceC1194460h4z.updateContentMargin(i);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.mall.IECMallImmerseSubPage
    public void notifySimpleToolAreaHeight(int i) {
        C1194270h4g c1194270h4g = this.contentHelper;
        if (i != c1194270h4g.LIZJ) {
            c1194270h4g.LIZJ = i;
            C2201991Azy.LJ().LJI("mall_simple_tool_area_height_ab", c1194270h4g.LIZJ);
            InterfaceC1194460h4z interfaceC1194460h4z = c1194270h4g.LIZ;
            if (interfaceC1194460h4z != null) {
                interfaceC1194460h4z.updateContentHeight(i);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.common.ECSearchFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1.b26589", getMSearchParam().getSourceBtmToken());
    }

    private final void handleShadow(float f) {
        if (f > 0.9f) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.xb4);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(8);
                return;
            }
            return;
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.xb4);
        if (view_$_findCachedViewById2 == null) {
            return;
        }
        view_$_findCachedViewById2.setVisibility(0);
    }

    private final void setMaskMarginTop(int i) {
        ViewGroup.LayoutParams layoutParams;
        int i2;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.w4w);
        FrameLayout.LayoutParams layoutParams2 = null;
        if (view_$_findCachedViewById != null) {
            layoutParams = view_$_findCachedViewById.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
            i2 = layoutParams2.topMargin;
        } else {
            i2 = -1;
        }
        if (i2 != i && layoutParams2 != null) {
            layoutParams2.topMargin = i;
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.w4w);
            if (view_$_findCachedViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById2, layoutParams2);
            }
        }
    }

    private final void updateGuideLineHeight(int i) {
        LinearLayout.LayoutParams layoutParams;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.xb__res_0x7f0a98c8);
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view_$_findCachedViewById != null) {
            layoutParams2 = view_$_findCachedViewById.getLayoutParams();
        }
        if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.height = i;
        } else {
            layoutParams = new LinearLayout.LayoutParams(-2, i);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.xb__res_0x7f0a98c8);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById2, layoutParams);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void mobSearchBoxClick(String str) {
        AbstractC621880OKp<C1194380h4r> abstractC621880OKp = new AbstractC621880OKp<C1194380h4r>() { // from class: X.0h4r
        };
        abstractC621880OKp.LIZJ("page_name", "mallpage_search");
        abstractC621880OKp.LIZJ("enter_from", getMSearchParam().getEnterFrom());
        abstractC621880OKp.LIZJ("enter_from_second", getMSearchParam().getEnterFromSecond());
        String keyword = getMSearchParam().getKeyword();
        if (keyword == null) {
            keyword = "";
        }
        abstractC621880OKp.LIZJ("search_keyword", keyword);
        abstractC621880OKp.LIZJ("click_area", str);
        abstractC621880OKp.LIZLLL();
    }

    public final void setMallContainerMarginTop(int i) {
        ViewGroup.LayoutParams layoutParams;
        int i2;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.xb1);
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (view_$_findCachedViewById != null) {
            layoutParams = view_$_findCachedViewById.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            i2 = marginLayoutParams.topMargin;
        } else {
            i2 = -1;
        }
        if (i2 != i && marginLayoutParams != null) {
            marginLayoutParams.topMargin = i;
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.xb1);
            if (view_$_findCachedViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById2, marginLayoutParams);
            }
        }
    }

    public final void setSearchBarBackground(int i) {
        if (this.searchBarMaskGradient == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            this.searchBarMaskGradient = gradientDrawable;
            gradientDrawable.setShape(0);
            GradientDrawable gradientDrawable2 = this.searchBarMaskGradient;
            if (gradientDrawable2 != null) {
                gradientDrawable2.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        GradientDrawable gradientDrawable3 = this.searchBarMaskGradient;
        if (gradientDrawable3 != null) {
            gradientDrawable3.setColor(i);
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.w4w);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setBackground(gradientDrawable3);
            }
        }
    }

    public final void setShadowRealViewMargin(int i) {
        FrameLayout.LayoutParams layoutParams;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.w0q);
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view_$_findCachedViewById != null) {
            layoutParams2 = view_$_findCachedViewById.getLayoutParams();
        }
        if (!(layoutParams2 instanceof FrameLayout.LayoutParams) || (layoutParams = (FrameLayout.LayoutParams) layoutParams2) == null) {
            layoutParams = new FrameLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        layoutParams.topMargin = i;
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.w0q);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById2, layoutParams);
        }
    }

    private final void sendSlideEvent(String param) {
        String enterFrom;
        String enterFromSecond;
        AbstractC621880OKp<C1194420h4v> abstractC621880OKp = new AbstractC621880OKp<C1194420h4v>() { // from class: X.0h4v
        };
        ECSearchParam mSearchParam = getMSearchParam();
        String keyword = null;
        if (mSearchParam != null) {
            enterFrom = mSearchParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        abstractC621880OKp.LIZJ("enter_from", enterFrom);
        ECSearchParam mSearchParam2 = getMSearchParam();
        if (mSearchParam2 != null) {
            enterFromSecond = mSearchParam2.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        abstractC621880OKp.LIZJ("enter_from_second", enterFromSecond);
        ECSearchParam mSearchParam3 = getMSearchParam();
        if (mSearchParam3 != null) {
            keyword = mSearchParam3.getKeyword();
        }
        abstractC621880OKp.LIZJ("search_keyword", keyword);
        abstractC621880OKp.LIZJ("page_name", "mallpage_search");
        Intrinsics.checkNotNullParameter(param, "param");
        abstractC621880OKp.LIZJ("action_type", param);
        abstractC621880OKp.LIZLLL();
    }

    public final void handleStateChanged(int i) {
        C1194300h4j c1194300h4j = this.abViewModel;
        if (c1194300h4j != null) {
            c1194300h4j.c = i;
        }
        if (i != 3) {
            if (i == 4) {
                setMallContainerMarginTop(0);
                IECMallImmerseDragAbility iECMallImmerseDragAbility = IECMallImmerseDragAbility.Companion.get(getActivity());
                if (iECMallImmerseDragAbility != null) {
                    iECMallImmerseDragAbility.onDragFinish(false);
                }
                C1194300h4j c1194300h4j2 = this.abViewModel;
                if (c1194300h4j2 != null && c1194300h4j2.c != 3) {
                    sendSlideEvent("cancel");
                    return;
                }
                return;
            }
            return;
        }
        if (c1194300h4j != null && c1194300h4j.b.getValue() != MallState.FULL) {
            cancelAnimation();
            showMallFull();
            C1194210h4a c1194210h4a = this.stayEvent;
            if (c1194210h4a != null) {
                c1194210h4a.LIZJ("exit_type", "slide_full");
                c1194210h4a.LJ();
            }
        }
        sendSlideEvent("fullpage");
    }

    public final void setSearchMaskBackground(int i) {
        if (this.searchBarMaskGradient == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            this.searchMaskGradient = gradientDrawable;
            gradientDrawable.setShape(0);
            float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GradientDrawable gradientDrawable2 = this.searchMaskGradient;
            if (gradientDrawable2 != null) {
                gradientDrawable2.setCornerRadii(new float[]{fRoundToInt, fRoundToInt, fRoundToInt, fRoundToInt, 0.0f, 0.0f, 0.0f, 0.0f});
            }
        }
        GradientDrawable gradientDrawable3 = this.searchMaskGradient;
        if (gradientDrawable3 != null) {
            gradientDrawable3.setColor(i);
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.xcb);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setBackground(gradientDrawable3);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1194460h4z
    public void updateContentMargin(int i) {
        MutableLiveData mutableLiveData;
        MallState mallState;
        View view_$_findCachedViewById;
        int iLIZJ = this.contentHelper.LIZJ();
        updateGuideLineHeight(Math.abs(iLIZJ));
        C1194300h4j c1194300h4j = this.abViewModel;
        if (c1194300h4j != null && (mutableLiveData = c1194300h4j.b) != null && (mallState = (MallState) mutableLiveData.getValue()) != null) {
            int i2 = C1194280h4h.LIZ[mallState.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3 && (view_$_findCachedViewById = _$_findCachedViewById(R.id.xb8)) != null) {
                        setContentMargin(view_$_findCachedViewById.getHeight() - i, false);
                        return;
                    }
                    return;
                }
                setContentMargin(iLIZJ, false);
                return;
            }
            this.contentHelper.getClass();
            setContentMargin(0, false);
        }
    }

    public final void mobTrendingWord(final String str) {
        String strLIZ;
        AbstractC621880OKp<C1194390h4s> abstractC621880OKp = new AbstractC621880OKp<C1194390h4s>(str) { // from class: X.0h4s
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(str);
                Intrinsics.checkNotNullParameter(str, "event");
            }
        };
        abstractC621880OKp.LIZJ("words_source", "search_bar_inner");
        String keyword = getMSearchParam().getKeyword();
        if (keyword == null) {
            keyword = "";
        }
        abstractC621880OKp.LIZJ("words_content", keyword);
        abstractC621880OKp.LIZJ("words_position", "0");
        String trendingWordsFrom = getMSearchParam().getTrendingWordsFrom();
        if (trendingWordsFrom != null && trendingWordsFrom.length() != 0) {
            strLIZ = getMSearchParam().getTrendingWordsFrom();
        } else {
            strLIZ = C1164430gIY.LIZ(getMSearchParam().getVideoPhWord());
        }
        abstractC621880OKp.LIZJ("trending_words_from", strLIZ);
        abstractC621880OKp.LIZJ("enter_from_second", getMSearchParam().getEnterFromSecond());
        abstractC621880OKp.LIZJ("enter_from_method", getMSearchParam().getEnterFromMethod());
        abstractC621880OKp.LIZJ("enter_from", getMSearchParam().getEnterFrom());
        abstractC621880OKp.LIZJ("page_name", "mallpage_search");
        abstractC621880OKp.LIZJ("previous_page", getMSearchParam().getPreviousPage());
        abstractC621880OKp.LIZLLL();
    }

    public final void showMallDefault(Integer num) {
        C1194300h4j c1194300h4j = this.abViewModel;
        if (c1194300h4j != null) {
            MallState state = MallState.DEFAULT;
            Intrinsics.checkNotNullParameter(state, "state");
            c1194300h4j.a.setValue(state);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.xb9);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        this.contentHelper.getClass();
        setViewHeight(C1194270h4g.LIZIZ(), _$_findCachedViewById(R.id.xb9));
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.xb8);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setVisibility(8);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.xb__res_0x7f0a98c8);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setVisibility(8);
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.xcb);
        if (view_$_findCachedViewById4 != null) {
            view_$_findCachedViewById4.setVisibility(0);
        }
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.xcb);
        if (view_$_findCachedViewById5 != null) {
            view_$_findCachedViewById5.setBackgroundResource(R.drawable.__res_0x7f081a55);
        }
        View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.xcb);
        if (view_$_findCachedViewById6 != null) {
            view_$_findCachedViewById6.setAlpha(0.0f);
        }
        View view_$_findCachedViewById7 = _$_findCachedViewById(R.id.w0s);
        if (view_$_findCachedViewById7 != null) {
            view_$_findCachedViewById7.setVisibility(0);
        }
        View view_$_findCachedViewById8 = _$_findCachedViewById(R.id.xb7);
        if (view_$_findCachedViewById8 != null) {
            view_$_findCachedViewById8.setVisibility(0);
        }
        View view_$_findCachedViewById9 = _$_findCachedViewById(R.id.xb7);
        if (view_$_findCachedViewById9 != null) {
            view_$_findCachedViewById9.setBackgroundColor(-1);
        }
        View view_$_findCachedViewById10 = _$_findCachedViewById(R.id.xb2);
        if (view_$_findCachedViewById10 != null) {
            view_$_findCachedViewById10.setBackgroundResource(R.drawable.__res_0x7f081a53);
        }
        CardView cardView = (CardView) _$_findCachedViewById(R.id.xb6);
        if (cardView != null) {
            cardView.setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        NestedFrameLayout nestedFrameLayout = (NestedFrameLayout) _$_findCachedViewById(R.id.xb1);
        if (nestedFrameLayout != null) {
            nestedFrameLayout.setNestedScrollingEnabled(false);
        }
        if (num != null) {
            setContentMargin(num.intValue(), false);
        } else {
            setContentMargin(this.contentHelper.LIZJ(), false);
        }
        getMBottomBehavior().setPeekHeight(this.contentHelper.LIZ());
        getMBottomBehavior().setState(4);
    }

    public final void showMallFold(boolean z) {
        int i;
        C1194300h4j c1194300h4j = this.abViewModel;
        if (c1194300h4j != null) {
            MallState state = MallState.FOLD;
            Intrinsics.checkNotNullParameter(state, "state");
            c1194300h4j.a.setValue(state);
        }
        if (z) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.xb9);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(0);
            }
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.xb8);
            if (view_$_findCachedViewById2 != null) {
                view_$_findCachedViewById2.setAlpha(1.0f);
            }
            View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.xb8);
            if (view_$_findCachedViewById3 != null) {
                view_$_findCachedViewById3.setVisibility(8);
            }
        }
        int[] iArr = new int[2];
        ECSearchABBottomSheetBehavior<FrameLayout> mBottomBehavior = getMBottomBehavior();
        if (mBottomBehavior.d) {
            i = -1;
        } else {
            i = mBottomBehavior.b;
        }
        iArr[0] = i;
        iArr[1] = this.contentHelper.LIZIZ;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
        this.valueAnimation = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            this.contentHelper.getClass();
            valueAnimatorOfInt.setDuration(800L);
        }
        ValueAnimator valueAnimator = this.valueAnimation;
        if (valueAnimator != null) {
            valueAnimator.setInterpolator(new LinearInterpolator());
        }
        ValueAnimator valueAnimator2 = this.valueAnimation;
        if (valueAnimator2 != null) {
            valueAnimator2.addUpdateListener(new AUListenerS211S0100000_26(this, 24));
        }
        ValueAnimator valueAnimator3 = this.valueAnimation;
        if (valueAnimator3 != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator3, new Animator.AnimatorListener() { // from class: X.0h4l
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view_$_findCachedViewById4 = this.a._$_findCachedViewById(R.id.xb__res_0x7f0a98c8);
                    if (view_$_findCachedViewById4 != null) {
                        view_$_findCachedViewById4.setVisibility(0);
                    }
                    ECSearchABFragment eCSearchABFragment = this.a;
                    eCSearchABFragment.setViewHeight(eCSearchABFragment.contentHelper.LIZIZ, eCSearchABFragment._$_findCachedViewById(R.id.xb9));
                    ECSearchABFragment eCSearchABFragment2 = this.a;
                    eCSearchABFragment2.contentHelper.getClass();
                    eCSearchABFragment2.setContentMargin(0, false);
                }
            });
        }
        ValueAnimator valueAnimator4 = this.valueAnimation;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
    }

    public final void startAlphaAnimation(final boolean z) {
        if (z) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.xb8);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setAlpha(0.0f);
            }
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.xb8);
            if (view_$_findCachedViewById2 != null) {
                view_$_findCachedViewById2.setVisibility(0);
            }
            setViewHeight(this.contentHelper.LIZIZ, _$_findCachedViewById(R.id.xb8));
        } else {
            View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.xb9);
            if (view_$_findCachedViewById3 != null) {
                view_$_findCachedViewById3.setAlpha(0.0f);
            }
            View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.xb9);
            if (view_$_findCachedViewById4 != null) {
                view_$_findCachedViewById4.setVisibility(0);
            }
            this.contentHelper.getClass();
            setViewHeight(C1194270h4g.LIZLLL(), _$_findCachedViewById(R.id.xb9));
            this.contentHelper.getClass();
            setContentMargin(C1194270h4g.LIZLLL() - this.contentHelper.LIZIZ, false);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.alphaAnimation = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            this.contentHelper.getClass();
            valueAnimatorOfFloat.setDuration(300L);
        }
        ValueAnimator valueAnimator = this.alphaAnimation;
        if (valueAnimator != null) {
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0WRX
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    Float f;
                    float fFloatValue;
                    float f2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object animatedValue = it.getAnimatedValue();
                    if (animatedValue instanceof Float) {
                        f = (Float) animatedValue;
                    } else {
                        f = null;
                    }
                    if (f != null) {
                        fFloatValue = f.floatValue();
                    } else {
                        fFloatValue = 1.0f;
                    }
                    View view_$_findCachedViewById5 = this.a._$_findCachedViewById(R.id.xb9);
                    if (view_$_findCachedViewById5 != null) {
                        if (z) {
                            f2 = 1.0f - fFloatValue;
                        } else {
                            f2 = fFloatValue;
                        }
                        view_$_findCachedViewById5.setAlpha(f2);
                    }
                    View view_$_findCachedViewById6 = this.a._$_findCachedViewById(R.id.xb8);
                    if (view_$_findCachedViewById6 != null) {
                        if (!z) {
                            fFloatValue = 1.0f - fFloatValue;
                        }
                        view_$_findCachedViewById6.setAlpha(fFloatValue);
                    }
                }
            });
        }
        ValueAnimator valueAnimator2 = this.alphaAnimation;
        if (valueAnimator2 != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new Animator.AnimatorListener(this) { // from class: X.0h4o
                public DelegateAnimatorListener _d_p;
                public final /* synthetic */ ECSearchABFragment b;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (z) {
                        this.b.showMallHold();
                    } else {
                        this.b.showMallFold(true);
                    }
                }

                {
                    this.b = this;
                }
            });
        }
        ValueAnimator valueAnimator3 = this.alphaAnimation;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
    }

    public final void setViewHeight(int i, View view) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = i;
            }
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        }
    }

    public final String createBtmId(String str, View view) {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(str, pageFinderVia, new BcmParams());
        if (strCreateJumpSourceBtmToken == null) {
            return "";
        }
        return strCreateJumpSourceBtmToken;
    }

    @Override // X.InterfaceC1182780gm9
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C1194400h4t c1194400h4t = this.abPitaya;
        if (i == 0) {
            c1194400h4t.LIZ = c1194400h4t.LIZJ;
            c1194400h4t.LIZJ = 0L;
            c1194400h4t.LIZLLL = true;
            return;
        }
        c1194400h4t.getClass();
    }

    @Override // com.ss.android.ugc.aweme.search.common.ECSearchFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        setBottomBehavior();
        initData();
        if (Intrinsics.areEqual(this.shouldAnimationGuide, Boolean.TRUE)) {
            initAnimationReverseUI();
        }
    }

    public final void setContentMargin(int i, boolean z) {
        FrameLayout.LayoutParams layoutParams;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.xb2);
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view_$_findCachedViewById != null) {
            layoutParams2 = view_$_findCachedViewById.getLayoutParams();
        }
        if (!(layoutParams2 instanceof FrameLayout.LayoutParams) || (layoutParams = (FrameLayout.LayoutParams) layoutParams2) == null) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        }
        if (z) {
            i = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        layoutParams.topMargin = i;
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.xb2);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById2, layoutParams);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void handleSlide(View view, float f) {
        C1194300h4j c1194300h4j;
        MutableLiveData mutableLiveData;
        MallState mallState;
        View view_$_findCachedViewById;
        handleShadow(f);
        if (f < 0.5f && (c1194300h4j = this.abViewModel) != null && (mutableLiveData = c1194300h4j.b) != null && (mallState = (MallState) mutableLiveData.getValue()) != null) {
            int i = C1194280h4h.LIZ[mallState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3 && (view_$_findCachedViewById = _$_findCachedViewById(R.id.xb8)) != null) {
                        setContentMargin(view_$_findCachedViewById.getHeight() - this.contentHelper.LIZIZ, false);
                        return;
                    }
                    return;
                }
                setContentMargin(this.contentHelper.LIZJ(), false);
                return;
            }
            this.contentHelper.getClass();
            setContentMargin(0, false);
        }
    }

    public final void handleJump(boolean z, View view) {
        String str;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ECSearchParam.Builder builder = new ECSearchParam.Builder();
            builder.setEnterFrom(getMSearchParam().getEnterFrom());
            builder.setEnterMethod("search_bar_inner");
            builder.setSearchFrom("search_bar_inner");
            builder.setNeedBack2Origin(z);
            builder.setShowSugPage(!z);
            builder.setEnterFromSecond(this.enterFromSecond);
            if (z) {
                str = "c62690.d655708";
            } else {
                str = "c62690.d65436";
            }
            builder.setSourceBtmToken(createBtmId(str, view));
            builder.setPreviousPage(getMSearchParam().getPreviousPage());
            builder.setSearchChannel(getMSearchParam().getSearchChannel());
            builder.setSearchEntranceStyle("input");
            builder.setSearchStyle("commodity_center");
            builder.setEcomSceneId(getMSearchParam().getEcomSceneId());
            builder.setSugExtra(getMSearchParam().getSugExtra());
            builder.setMiddlePageParams(getMSearchParam().getMiddlePageParams());
            builder.setMobParamsExtra(getMSearchParam().getMobParamsExtra());
            builder.setExtra(getMSearchParam().getExtra());
            builder.setGroupId(getMSearchParam().getGroupId());
            builder.setKeyword(getMSearchParam().getKeyword());
            C1175370gaC.LIZJ(activity, builder.build(), false, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.mall.IECMallImmerseSubPage
    public void onSearchChange(String deliveryExtraParams, boolean z) {
        Intrinsics.checkNotNullParameter(deliveryExtraParams, "deliveryExtraParams");
        IECMallImmerseSubPage.DefaultImpls.onSearchChange(this, deliveryExtraParams, z);
        Iterator<InterfaceC1194480h51> it = C1194440h4x.LIZ.iterator();
        while (it.hasNext()) {
            it.next().reset();
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.w4w);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(8);
        }
        C1194210h4a c1194210h4a = this.stayEvent;
        if (c1194210h4a != null) {
            c1194210h4a.LIZJ = System.currentTimeMillis();
        }
        cancelAnimation();
        if (this.abViewModel != null && (!r0.Yk1())) {
            showMallDefault(null);
            C1194340h4n c1194340h4n = this.mallGuideShowEvent;
            if (c1194340h4n != null) {
                c1194340h4n.LJ("show_default");
                c1194340h4n.LIZLLL();
            }
        }
        if (z) {
            try {
                setMSearchParam(C1175380gaD.LIZ(deliveryExtraParams));
                TextView textView = (TextView) _$_findCachedViewById(R.id.w67);
                if (textView != null) {
                    textView.setText(getMSearchParam().getKeyword());
                }
                C1194340h4n c1194340h4n2 = this.mallGuideShowEvent;
                if (c1194340h4n2 != null) {
                    c1194340h4n2.LIZJ("search_keyword", getMSearchParam().getKeyword());
                }
                injectEnterFromSecond();
                refresh();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ab.ecs95", "oseacha", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.common.ECSearchFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2fb0, viewGroup, false);
    }

    @Override // X.InterfaceC1182780gm9
    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        final String str;
        C1194300h4j c1194300h4j;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        int i3 = 1;
        if (i2 > 0 && (c1194300h4j = this.abViewModel) != null && c1194300h4j.Yk1() && getMBottomBehavior().k != 1) {
            showMallFold(false);
            C1194340h4n c1194340h4n = this.mallGuideShowEvent;
            if (c1194340h4n != null) {
                c1194340h4n.LJ("user_have_action");
                c1194340h4n.LIZLLL();
            }
        }
        C1194400h4t c1194400h4t = this.abPitaya;
        c1194400h4t.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1194400h4t.LIZ != -1) {
            i3 = 0;
        }
        long j = c1194400h4t.LIZJ + i2;
        c1194400h4t.LIZJ = j;
        if (Math.abs(j) > ((C1194450h4y) ECSearchABConfigSetting.LIZIZ.getValue()).LIZ() && c1194400h4t.LIZLLL) {
            c1194400h4t.LIZLLL = false;
            long j2 = c1194400h4t.LIZJ;
            if (j2 > 0) {
                str = "pitaya_search_glide_down";
            } else if (j2 < 0) {
                str = "pitaya_search_glide_up";
            }
            AbstractC621880OKp<C1194380h4r> abstractC621880OKp = new AbstractC621880OKp<C1194380h4r>(str) { // from class: X.0h4q
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(str);
                    Intrinsics.checkNotNullParameter(str, "eventName");
                }
            };
            abstractC621880OKp.LIZJ("glide_distance_gap", String.valueOf(c1194400h4t.LIZJ));
            abstractC621880OKp.LIZJ("local_time_ms", String.valueOf(jCurrentTimeMillis));
            abstractC621880OKp.LIZJ("glide_time_gap", String.valueOf(jCurrentTimeMillis - c1194400h4t.LIZIZ));
            abstractC621880OKp.LIZJ("is_first_glide", String.valueOf(i3));
            abstractC621880OKp.LIZLLL();
            c1194400h4t.LIZIZ = jCurrentTimeMillis;
        }
        IECMallScrollAbility iECMallScrollAbility = IECMallScrollAbility.Companion.get(getActivity());
        if (iECMallScrollAbility != null) {
            iECMallScrollAbility.onScroll(i2);
        }
    }
}
