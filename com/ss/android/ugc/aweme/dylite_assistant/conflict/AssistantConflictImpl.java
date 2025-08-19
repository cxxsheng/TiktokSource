package com.ss.android.ugc.aweme.dylite_assistant.conflict;

import X.AbstractC21633419ej;
import X.C0XYV;
import X.C1137810fbc;
import X.C1137840fbf;
import X.C1138250fcK;
import X.C775980UPh;
import X.C788130Up6;
import X.C853790XUo;
import X.C854630XXu;
import X.InterfaceC1138260fcL;
import X.InterfaceC1659530tB6;
import X.InterfaceC1676930tdA;
import X.InterfaceC2265571DfE;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct;
import com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService;
import com.ss.android.ugc.aweme.dylite_assistant.trigger.DyliteAssistantPopViewTrigger;
import com.ss.android.ugc.aweme.feed.event.RefreshType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.IPendantGrayService;
import com.ss.android.ugc.aweme.homepage_lite.HomePageDLiteTabServiceDummy;
import com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.pendant.ability.PendantAreaListenerManage;
import com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantTypeService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes19.dex */
public final class AssistantConflictImpl {
    public final Lazy LIZ;
    public final FragmentActivity LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final C1138250fcK LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public boolean LJIILJJIL;

    public final DialogShowingManager LIZIZ() {
        return (DialogShowingManager) this.LJIIJ.getValue();
    }

    public final boolean LIZ() {
        String strCurrentShowTab;
        if ((ActivityStack.getTopActivity() instanceof IMainActivity) && ((AbstractC21633419ej) this.LJIIIZ.getValue()).isCurrentPager("page_feed") && ((AbstractC21633419ej) this.LJIIIZ.getValue()).hl1() == 0) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v33, types: [T, java.lang.Boolean] */
    public final void LIZJ() {
        EventBusWrapper.register(this);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue()) {
            C0XYV c0xyv = (C0XYV) this.LIZJ.getValue();
            FragmentActivity owner = this.LIZIZ;
            Observer<? super Boolean> observer = new com.ss.android.ugc.aweme.compat.nullable.Observer() { // from class: X.0fcH
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    if (((Boolean) obj).booleanValue()) {
                        ALog.i("AssistantConflictImpl", "observeHomeTopTabsDisappeared is called.");
                        PopViewManager.LIZ(DyliteAssistantPopViewTrigger.LIZ);
                    }
                }
            };
            c0xyv.getClass();
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(observer, "observer");
            c0xyv.a.observe(owner, observer);
            FragmentActivity owner2 = this.LIZIZ;
            Observer<? super Boolean> observer2 = new com.ss.android.ugc.aweme.compat.nullable.Observer() { // from class: X.0fcI
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    if (((Boolean) obj).booleanValue()) {
                        ALog.i("AssistantConflictImpl", "observeHomeTabsDisappearedLiveData is called.");
                        PopViewManager.LIZ(DyliteAssistantPopViewTrigger.LIZ);
                    }
                }
            };
            Intrinsics.checkNotNullParameter(owner2, "owner");
            Intrinsics.checkNotNullParameter(observer2, "observer");
            c0xyv.c.observe(owner2, observer2);
            FragmentActivity owner3 = this.LIZIZ;
            Observer<? super Boolean> observer3 = new com.ss.android.ugc.aweme.compat.nullable.Observer() { // from class: X.0fcJ
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    if (((Boolean) obj).booleanValue()) {
                        ALog.i("AssistantConflictImpl", "observeShowingAwesomeSplashLiveData is called.");
                        PopViewManager.LIZ(DyliteAssistantPopViewTrigger.LIZ);
                    }
                }
            };
            Intrinsics.checkNotNullParameter(owner3, "owner");
            Intrinsics.checkNotNullParameter(observer3, "observer");
            c0xyv.e.observe(owner3, observer3);
            ((AbstractC21633419ej) this.LJIIIZ.getValue()).rl1(this.LIZIZ, new Observer() { // from class: X.0fcG
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    int iIntValue = ((Number) obj).intValue();
                    if (iIntValue != 1) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("observePageScrollStateChanged is called, state = ");
                        sb.append(iIntValue);
                        ALog.i("AssistantConflictImpl", StringBuilderCache.release(sb));
                        PopViewManager.LIZ(DyliteAssistantPopViewTrigger.LIZ);
                    }
                }
            });
            ((IInnerPushService) this.LIZLLL.getValue()).registerOnInnerPushStateChangeListener((C1137840fbf) this.LJFF.getValue());
            Lazy lazy = PendantAreaListenerManage.LIZ;
            Object listener = this.LJIIL.getValue();
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((CopyOnWriteArrayList) PendantAreaListenerManage.LIZ.getValue()).add(listener);
            LIZIZ().setOnPrivacyDialogStateChangeListener(this.LJIIJJI);
            LIZIZ().addOnSwipeUpGuideShowingListener(this.LJIIJJI);
            LIZIZ().addOnRecommondContactActivityShowingListener(this.LJIIJJI);
            LIZIZ().addOnCommentPanelShowingListener(this.LJIIJJI);
            LIZIZ().addOnSharePanelShowingListener(this.LJIIJJI);
            LIZIZ().addOnLoginPanelShowingListener(this.LJIIJJI);
            LIZIZ().addOnUploadProgressFragmentShowingListener(this.LJIIJJI);
            LIZIZ().addOnLongPressLayerShowingListener(this.LJIIJJI);
            ((IPendantGrayService) this.LJI.getValue()).addListener((C1137810fbc) this.LJIILIIL.getValue());
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPullRefreshEvent(C775980UPh event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == RefreshType.PULL) {
            DyliteAssistantPopViewTrigger dyliteAssistantPopViewTrigger = DyliteAssistantPopViewTrigger.LIZ;
            if (PopViewManager.LJIIIZ(dyliteAssistantPopViewTrigger)) {
                PopViewManager.LIZ(dyliteAssistantPopViewTrigger);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRefreshStartEvent(C854630XXu event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = event.LIZ;
        this.LJIILJJIL = z;
        if (z) {
            PopViewManager.LIZ(DyliteAssistantPopViewTrigger.LIZ);
        }
    }

    /* JADX WARN: Type inference failed for: r0v34, types: [X.0fcK] */
    public AssistantConflictImpl(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(206));
        this.LIZIZ = activity;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 168));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(208));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(213));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(209));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(212));
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(207));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy((AssistantConflictImpl$feedCardList$2) new Function0<ArrayList<Integer>>() { // from class: com.ss.android.ugc.aweme.dylite_assistant.conflict.AssistantConflictImpl$feedCardList$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ArrayList<Integer> invoke() {
                return CollectionsKt__CollectionsKt.arrayListOf(10777, 10779, 10780, 145);
            }
        });
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(activity, 169));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(activity, 167));
        this.LJIIJJI = new DialogShowingManager.OnGuideShowingListener() { // from class: X.0fcK
            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideHide() {
            }

            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideShow() {
                PopViewManager.LIZ(DyliteAssistantPopViewTrigger.LIZ);
            }
        };
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(210));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(211));
    }

    public final Pair<Boolean, String> LJ(InterfaceC1659530tB6 interfaceC1659530tB6) {
        Aweme currentItem;
        IFeedDataContext iFeedDataContextFeedDataContext;
        Integer numValueOf = null;
        if (interfaceC1659530tB6 != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) != null) {
            currentItem = iFeedDataContextFeedDataContext.getCurrentItem();
        } else {
            currentItem = null;
        }
        if (currentItem != null) {
            AwemeCommerceStruct commerceVideoAuthInfo = currentItem.getCommerceVideoAuthInfo();
            if (commerceVideoAuthInfo != null && commerceVideoAuthInfo.isAvoidGlobalPendant()) {
                ALog.i("AssistantConflictImpl", "aweme isLeader.");
                return new Pair<>(Boolean.FALSE, "aweme isLeader.");
            }
            User author = currentItem.getAuthor();
            if (author != null && author.isGovMediaVip()) {
                ALog.i("AssistantConflictImpl", "aweme isGovMedia.");
                return new Pair<>(Boolean.FALSE, "aweme isGovMedia.");
            }
            numValueOf = Integer.valueOf(currentItem.getAwemeType());
        }
        if (CollectionsKt___CollectionsKt.contains((ArrayList) this.LJIIIIZZ.getValue(), numValueOf)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("awemeType is ");
            sb.append(numValueOf);
            sb.append('.');
            ALog.i("AssistantConflictImpl", StringBuilderCache.release(sb));
            Boolean bool = Boolean.FALSE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("awemeType is ");
            sb2.append(numValueOf);
            sb2.append('.');
            return new Pair<>(bool, StringBuilderCache.release(sb2));
        }
        return new Pair<>(Boolean.TRUE, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v80, types: [T, java.lang.Boolean] */
    public final Pair<Boolean, String> LIZLLL(InterfaceC1659530tB6 interfaceC1659530tB6) {
        boolean zV90;
        boolean zIr;
        boolean zIsLuckyBagBubbleShowing;
        boolean zIsTopRightLuckyBagBubbleShowing;
        boolean zLIZIZ;
        InterfaceC1676930tdA mFBarContainerAbility;
        InterfaceC2265571DfE bubbleManager;
        if (this.LJIILJJIL) {
            ALog.i("AssistantConflictImpl", "isRefresh.");
            return new Pair<>(Boolean.FALSE, "isRefresh.");
        }
        if (((IDyliteAssistantService) this.LIZ.getValue()).isShowingAssistantTips()) {
            ALog.i("AssistantConflictImpl", "isShowingAssistantTips.");
            return new Pair<>(Boolean.FALSE, "isShowingAssistantTips.");
        }
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity fragmentActivity = this.LIZIZ;
        c788130Up6.getClass();
        InterfaceC1138260fcL interfaceC1138260fcL = (InterfaceC1138260fcL) C788130Up6.LJFF(InterfaceC1138260fcL.class, fragmentActivity);
        if (interfaceC1138260fcL != null) {
            zV90 = interfaceC1138260fcL.v90();
        } else {
            zV90 = false;
        }
        InterfaceC1138260fcL interfaceC1138260fcL2 = (InterfaceC1138260fcL) C788130Up6.LJFF(InterfaceC1138260fcL.class, this.LIZIZ);
        if (interfaceC1138260fcL2 != null) {
            zIr = interfaceC1138260fcL2.ir();
        } else {
            zIr = false;
        }
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null) {
            zIsLuckyBagBubbleShowing = iGoldBoosterServiceLIZ.isLuckyBagBubbleShowing();
        } else {
            zIsLuckyBagBubbleShowing = false;
        }
        IHomePageDLiteTabService iHomePageDLiteTabServiceLIZ = HomePageDLiteTabServiceDummy.LIZ();
        if (iHomePageDLiteTabServiceLIZ != null) {
            zIsTopRightLuckyBagBubbleShowing = iHomePageDLiteTabServiceLIZ.isTopRightLuckyBagBubbleShowing();
        } else {
            zIsTopRightLuckyBagBubbleShowing = false;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && (bubbleManager = topTabAbility.getBubbleManager()) != null) {
            zLIZIZ = bubbleManager.LIZIZ();
        } else {
            zLIZIZ = false;
        }
        if (!zV90 && !zIr && !zIsLuckyBagBubbleShowing && !zIsTopRightLuckyBagBubbleShowing && !zLIZIZ) {
            if (C853790XUo.LIZ()) {
                ALog.i("AssistantConflictImpl", "isAnyCoverOverTitleBarContainer.");
                return new Pair<>(Boolean.FALSE, "isAnyCoverOverTitleBarContainer.");
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            if (((Boolean) callScope.getCallResult().value).booleanValue()) {
                if (((IPendantGrayService) this.LJI.getValue()).isPendantSetGray()) {
                    ALog.i("AssistantConflictImpl", "It's PendantSetGray.");
                    return new Pair<>(Boolean.FALSE, "It's PendantSetGray.");
                }
                Object value = this.LJ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                if (!((IPendantTypeService) value).LIZJ()) {
                    ALog.i("AssistantConflictImpl", "It's not ShowGoldPendant.");
                    return new Pair<>(Boolean.FALSE, "It's not ShowGoldPendant.");
                }
                Lazy lazy = PendantAreaListenerManage.LIZ;
                Boolean value2 = ((IGoldBoosterService) this.LJII.getValue()).luckyCatVisibleChange().getValue();
                if (value2 != null && value2.booleanValue()) {
                    ALog.i("AssistantConflictImpl", "luckyCatVisible is showing.");
                    return new Pair<>(Boolean.FALSE, "luckyCatVisible is showing.");
                }
            }
            Pair<Boolean, String> pairLJ = LJ(interfaceC1659530tB6);
            if (!pairLJ.getFirst().booleanValue()) {
                return new Pair<>(Boolean.FALSE, pairLJ.getSecond());
            }
            if (!PopViewManager.LJFF().isEmpty()) {
                List<String> listLJFF = PopViewManager.LJFF();
                ALog.i("AssistantConflictImpl", "PopViewManager getShowingPopViewTags isNotEmpty, popViewTags = " + listLJFF + '.');
                return new Pair<>(Boolean.FALSE, "PopViewManager getShowingPopViewTags isNotEmpty, popViewTags = " + listLJFF + '.');
            }
            if (LIZIZ().isAnyDialogShowing(true)) {
                ALog.i("AssistantConflictImpl", "dialogShowingManager isAnyDialogShowing.");
                return new Pair<>(Boolean.FALSE, "dialogShowingManager isAnyDialogShowing.");
            }
            if (!LIZ()) {
                ALog.i("AssistantConflictImpl", "checkIsInMainFragment is called.");
                return new Pair<>(Boolean.FALSE, "checkIsInMainFragment is called.");
            }
            Fragment fragmentYk1 = ((AbstractC21633419ej) this.LJIIIZ.getValue()).Yk1();
            if (fragmentYk1 != null && fragmentYk1.isVisible() && (mFBarContainerAbility = EzHomePage.INSTANCE.getMFBarContainerAbility(this.LIZIZ)) != null && mFBarContainerAbility.LY0() && !((C0XYV) this.LIZJ.getValue()).Yk1() && !((C0XYV) this.LIZJ.getValue()).Zk1() && !((IInnerPushService) this.LIZLLL.getValue()).isInnerPushShowing()) {
                return new Pair<>(Boolean.TRUE, "");
            }
            ALog.i("AssistantConflictImpl", "checkTopTabVisible is called.");
            return new Pair<>(Boolean.FALSE, "checkTopTabVisible is called.");
        }
        ALog.i("AssistantConflictImpl", "checkOtherBubbleShowing is called.");
        return new Pair<>(Boolean.FALSE, "checkOtherBubbleShowing  is called.");
    }
}
