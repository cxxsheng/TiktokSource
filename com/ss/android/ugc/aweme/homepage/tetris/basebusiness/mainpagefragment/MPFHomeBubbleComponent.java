package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.AbstractC21633419ej;
import X.C039G;
import X.C03F4;
import X.C03HC;
import X.C0O4K;
import X.C0XYV;
import X.C1351460lAD;
import X.C1670960tTX;
import X.C1670970tTY;
import X.C1BN0;
import X.C1BTR;
import X.C1D5G;
import X.C21419718lM;
import X.C21419818lN;
import X.C2209551BTa;
import X.C2209671BTm;
import X.C2266521Dgl;
import X.C2266551Dgo;
import X.C2266561Dgp;
import X.C775980UPh;
import X.C782350Ufm;
import X.C788130Up6;
import X.C871930Y2i;
import X.C904530ZTs;
import X.InterfaceC1234520i7b;
import X.InterfaceC21419918lO;
import X.InterfaceC21628319du;
import X.InterfaceC2266531Dgm;
import X.InterfaceC853700XUf;
import Y.AConsumerS135S0100000_48;
import Y.AObjectS183S0100000_48;
import Y.AObserverS274S0100000_48;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.OrientationEventListener;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.event.RefreshType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.homepage.bubble.ability.HomeTabTabBubbleAbility;
import com.ss.android.ugc.aweme.homepage.caption.HomeCaptionAbility;
import com.ss.android.ugc.aweme.homepage.experiment.HomeBubbleCheckCleanModeBugfixExp;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.exp.FeedBubbleObserverOpt;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachDelayRequestBubbleConfig;
import com.ss.android.ugc.aweme.homepage.touch.delayrequestbubble.DelayRequestBubbleHandler;
import com.ss.android.ugc.aweme.homepage.touch.delayrequestbubble.DelayRequestBubbleManager;
import com.ss.android.ugc.aweme.innerpush.api.model.event.OldNotificationPushEvent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class MPFHomeBubbleComponent extends BaseComponent<ViewModel> {
    public static final String j;
    public static final /* synthetic */ Collection k;
    public Disposable f;
    public boolean g;
    public AObjectS183S0100000_48 i;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 168));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 167));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 291));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 169));
    public final C1BTR e = new InterfaceC1234520i7b() { // from class: X.1BTR
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            if (otherTabChangeInfo.LJ) {
                return;
            }
            if (Intrinsics.areEqual(otherTabChangeInfo.LIZLLL, "root")) {
                if (!Intrinsics.areEqual(tabId, "homepage_home")) {
                    C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
                    c2401111IsM.LJLIIIL(NearbyPageType.TAB_NEARBY, "change_bottom_tab");
                    c2401111IsM.LJLIIIL(NearbyPageType.TAB_GROUP_BUY, "change_bottom_tab");
                }
            } else if (Intrinsics.areEqual(otherTabChangeInfo.LIZLLL, "homepage_home")) {
                if (Intrinsics.areEqual(tabId, "homepage_nearby")) {
                    C2401111IsM.LIZIZ.LJLIIIL(NearbyPageType.TAB_NEARBY, "enter_nearby");
                } else if (Intrinsics.areEqual(tabId, "homepage_groupon")) {
                    C2401111IsM.LIZIZ.LJLIIIL(NearbyPageType.TAB_GROUP_BUY, "enter_groupon");
                } else {
                    C2401111IsM c2401111IsM2 = C2401111IsM.LIZIZ;
                    c2401111IsM2.LJLIIIL(NearbyPageType.TAB_GROUP_BUY, "change_top_tab");
                    c2401111IsM2.LJLIIIL(NearbyPageType.TAB_NEARBY, "change_top_tab");
                }
            }
            this.a.LLI("allTabChangeListener");
        }
    };
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 170));

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return k;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFHomeBubbleComponent";
    }

    public final C0XYV LLFZ() {
        return (C0XYV) this.d.getValue();
    }

    static {
        ArrayList arrayList = new ArrayList(4);
        k = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(103, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(104, 0, State.ON_DESTROY, false, "onDestroy"));
        j = "MPFHomeBubbleComponent";
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void testHomeTabBubble(C2266551Dgo even) {
        Intrinsics.checkNotNullParameter(even, "even");
        throw null;
    }

    public final void LLI(String str) {
        C2266561Dgp.LIZ.getClass();
        C2266561Dgp.LJFF();
        ((HomeCaptionAbility) this.b.getValue()).R00(str);
    }

    @Subscribe
    public final void onDismissTitleTabEvent(C2209551BTa event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LLFZ().al1("dismiss_title_tab", !event.LIZ);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onImShowInnerPushEvent(OldNotificationPushEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ((HomeCaptionAbility) this.b.getValue()).R00("OldNotificationPushEvent");
    }

    @Subscribe
    public final void onDislikeAwemeEvent(C1351460lAD c1351460lAD) {
        if (c1351460lAD != null && !c1351460lAD.LJII && SearchEntranceService.INSTANCE.getSearchEntranceAbility(getActivity()) != null && c1351460lAD.LIZIZ == 1) {
            LLFZ().bl1("dislike_aweme", c1351460lAD.LIZ);
        }
    }

    @Subscribe
    public final void onVideoPlayerStatus(C871930Y2i event) {
        Aweme selectedAwemeInCurTab;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZJ == 10) {
            InterfaceC21628319du mainPageAbility = EzHomePage.INSTANCE.getMainPageAbility();
            if (mainPageAbility != null) {
                selectedAwemeInCurTab = mainPageAbility.getSelectedAwemeInCurTab();
            } else {
                selectedAwemeInCurTab = null;
            }
            if (CommonAdDataBaseUtils.LJJJ(selectedAwemeInCurTab)) {
                LLI("VideoPlayerStatus.EVENT_NEXT_VIDEO");
            }
        }
    }

    @Subscribe
    public final void onPullRefreshEvent(C775980UPh event) {
        Boolean value;
        C2209671BTm viewModel;
        C904530ZTs<Boolean> c904530ZTs;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = true;
        if (((Boolean) HomeBubbleCheckCleanModeBugfixExp.LIZ.getValue()).booleanValue()) {
            if (event.LIZ == RefreshType.PULL) {
                LLFZ().bl1("pull_refresh", true);
                return;
            }
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null && (viewModel = topTabAbility.getViewModel()) != null && (c904530ZTs = viewModel.h) != null) {
                value = c904530ZTs.getValue();
            } else {
                value = null;
            }
            if (!Intrinsics.areEqual(value, Boolean.TRUE)) {
                return;
            }
            String str = j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPullRefreshEvent, setHomeTopTabsDisappeared = false, type = ");
            sb.append(event.LIZ);
            ALog.i(str, StringBuilderCache.release(sb));
            LLFZ().bl1("pull_refresh", false);
            return;
        }
        C0XYV c0xyvLLFZ = LLFZ();
        if (event.LIZ != RefreshType.PULL) {
            z = false;
        }
        c0xyvLLFZ.bl1("pull_refresh", z);
    }

    /* JADX WARN: Type inference failed for: r0v82, types: [X.18lN, android.view.OrientationEventListener, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        Disposable disposable;
        C21419818lN c21419818lN;
        QLiveData<Boolean> qLiveData;
        C2209671BTm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        C904530ZTs<Boolean> c904530ZTs;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            HomeTabTabBubbleAbility homeTabTabBubbleAbility = (HomeTabTabBubbleAbility) this.a.getValue();
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LJ(C1D5G.class, homeTabTabBubbleAbility, activity);
            HomeCaptionAbility homeCaptionAbility = (HomeCaptionAbility) this.b.getValue();
            FragmentActivity activity2 = getActivity();
            c788130Up6.getClass();
            C788130Up6.LJ(InterfaceC853700XUf.class, homeCaptionAbility, activity2);
            EventBusWrapper.register(this);
            if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
                final FragmentActivity context = getActivity();
                InterfaceC21419918lO interfaceC21419918lO = new InterfaceC21419918lO() { // from class: X.1Dgj
                    @Override // X.InterfaceC21419918lO
                    public final void onChange() {
                        this.LIZ.LLI("ScreenOrientationUtil#onChange");
                    }
                };
                Intrinsics.checkNotNullParameter(context, "context");
                C21419718lM.LIZIZ = interfaceC21419918lO;
                ?? r0 = new OrientationEventListener(context) { // from class: X.18lN
                    public final /* synthetic */ Context LIZ;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        this.LIZ = context;
                    }

                    @Override // android.view.OrientationEventListener
                    public final void onOrientationChanged(int i2) {
                        if (C21419718lM.LIZIZ == null) {
                            return;
                        }
                        if (i2 <= 340 && i2 >= 20) {
                            if (71 <= i2) {
                                if (i2 < 110) {
                                    if (C21419718lM.LIZJ != 90 && C21419718lM.LIZ(this.LIZ) == 3) {
                                        InterfaceC21419918lO interfaceC21419918lO2 = C21419718lM.LIZIZ;
                                        Intrinsics.checkNotNull(interfaceC21419918lO2);
                                        interfaceC21419918lO2.onChange();
                                        C21419718lM.LIZJ = 90;
                                        return;
                                    }
                                    return;
                                }
                                if (161 <= i2) {
                                    if (i2 < 200) {
                                        if (C21419718lM.LIZJ != 180 && C21419718lM.LIZ(this.LIZ) == 2) {
                                            InterfaceC21419918lO interfaceC21419918lO3 = C21419718lM.LIZIZ;
                                            Intrinsics.checkNotNull(interfaceC21419918lO3);
                                            interfaceC21419918lO3.onChange();
                                            C21419718lM.LIZJ = 180;
                                            return;
                                        }
                                        return;
                                    }
                                    if (251 <= i2 && i2 < 290 && C21419718lM.LIZJ != 270 && C21419718lM.LIZ(this.LIZ) == 1) {
                                        InterfaceC21419918lO interfaceC21419918lO4 = C21419718lM.LIZIZ;
                                        Intrinsics.checkNotNull(interfaceC21419918lO4);
                                        interfaceC21419918lO4.onChange();
                                        C21419718lM.LIZJ = 270;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (C21419718lM.LIZJ != 0 && C21419718lM.LIZ(this.LIZ) == 0) {
                            InterfaceC21419918lO interfaceC21419918lO5 = C21419718lM.LIZIZ;
                            Intrinsics.checkNotNull(interfaceC21419918lO5);
                            interfaceC21419918lO5.onChange();
                            C21419718lM.LIZJ = 0;
                        }
                    }
                };
                C21419718lM.LIZ = r0;
                Intrinsics.checkNotNull(r0);
                r0.enable();
            }
            if (this.i == null) {
                this.i = new AObjectS183S0100000_48(this, 43);
            }
            AObjectS183S0100000_48 aObjectS183S0100000_48 = this.i;
            if (aObjectS183S0100000_48 != null) {
                Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
                C03HC.LIZ().LIZIZ.observe(getActivity(), aObjectS183S0100000_48, false);
            }
            this.g = false;
            return;
        }
        C782350Ufm viewModel2 = null;
        if (i == 102) {
            ((AbstractC21633419ej) this.c.getValue()).rl1(getActivity(), new AObserverS274S0100000_48(this, 8));
            ((AbstractC21633419ej) this.c.getValue()).ul1(getActivity(), new AObserverS274S0100000_48(this, 9));
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.kf1(this.e);
            }
            if (((Boolean) HomeBubbleCheckCleanModeBugfixExp.LIZ.getValue()).booleanValue()) {
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    viewModel = topTabAbility.getViewModel();
                } else {
                    viewModel = null;
                }
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null) {
                    viewModel2 = bottomTabAbility.getViewModel();
                }
                if (viewModel != null && (c904530ZTs = viewModel.h) != null) {
                    c904530ZTs.observe(getActivity(), new C03F4(new ALambdaS520S0200000_48(this, viewModel2, 40)));
                }
                if (viewModel2 != null && (mutableLiveData = viewModel2.b) != null) {
                    mutableLiveData.observe(getActivity(), new C03F4(new ALambdaS520S0200000_48(viewModel, this, 41)));
                }
            } else {
                CleanModeServiceImpl.LJJIIJ().observeNonHolderClean(getActivity(), new AObjectS183S0100000_48(this, 42));
            }
            C1670970tTY c1670970tTY = C1670960tTX.b;
            FragmentActivity activity3 = getActivity();
            FragmentActivity owner = getActivity();
            AObjectS183S0100000_48 aObjectS183S0100000_482 = new AObjectS183S0100000_48(this, 44);
            c1670970tTY.getClass();
            Intrinsics.checkNotNullParameter(owner, "owner");
            C1670960tTX c1670960tTXLIZ = C1670970tTY.LIZ(activity3);
            if (c1670960tTXLIZ != null && (qLiveData = c1670960tTXLIZ.a) != null) {
                qLiveData.observe(owner, aObjectS183S0100000_482);
            }
            C0XYV c0xyvLLFZ = LLFZ();
            FragmentActivity owner2 = getActivity();
            AObjectS183S0100000_48 aObjectS183S0100000_483 = new AObjectS183S0100000_48(this, 45);
            c0xyvLLFZ.getClass();
            Intrinsics.checkNotNullParameter(owner2, "owner");
            c0xyvLLFZ.a.observe(owner2, aObjectS183S0100000_483);
            C0XYV c0xyvLLFZ2 = LLFZ();
            FragmentActivity owner3 = getActivity();
            AObjectS183S0100000_48 aObjectS183S0100000_484 = new AObjectS183S0100000_48(this, 46);
            c0xyvLLFZ2.getClass();
            Intrinsics.checkNotNullParameter(owner3, "owner");
            c0xyvLLFZ2.c.observe(owner3, aObjectS183S0100000_484);
            C0XYV c0xyvLLFZ3 = LLFZ();
            FragmentActivity owner4 = getActivity();
            AObjectS183S0100000_48 aObjectS183S0100000_485 = new AObjectS183S0100000_48(this, 47);
            c0xyvLLFZ3.getClass();
            Intrinsics.checkNotNullParameter(owner4, "owner");
            c0xyvLLFZ3.e.observe(owner4, aObjectS183S0100000_485);
            this.f = GoldBoosterDowngradeImpl.LIZ().luckyCatFragmentChange().subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 154), 25));
            if (MsgReachDelayRequestBubbleConfig.LIZIZ()) {
                ((HomeTabTabBubbleAbility) this.a.getValue()).PS0(getActivity(), new Observer() { // from class: X.0caL
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        Boolean boolValueOf;
                        C1021710caM c1021710caM = (C1021710caM) obj;
                        if (c1021710caM != null) {
                            boolValueOf = Boolean.valueOf(c1021710caM.LIZJ);
                        } else {
                            boolValueOf = null;
                        }
                        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                            DelayRequestBubbleManager delayRequestBubbleManager = DelayRequestBubbleManager.LIZ;
                            String str = c1021710caM.LIZIZ;
                            String str2 = c1021710caM.LIZ;
                            DelayRequestBubbleHandler delayRequestBubbleHandler = DelayRequestBubbleManager.LIZIZ;
                            if (delayRequestBubbleHandler != null) {
                                if (MsgReachDelayRequestBubbleConfig.LIZ(str) && str2 != null) {
                                    ((Set) delayRequestBubbleHandler.g.getValue()).add(str2);
                                }
                                delayRequestBubbleHandler.LJ("onNewBubbleShow");
                            }
                        }
                    }
                });
                return;
            }
            return;
        }
        if (i == 103) {
            if (((Boolean) FeedBubbleObserverOpt.LIZ.getValue()).booleanValue()) {
                if (!this.g) {
                    this.g = true;
                    DialogShowingManager.Companion.getInstance(getActivity()).addOnSharePanelShowingListener((C2266521Dgl) this.h.getValue());
                    return;
                }
                return;
            }
            DialogShowingManager.Companion.getInstance(getActivity()).addOnSharePanelShowingListener(new DialogShowingManager.OnGuideShowingListener() { // from class: X.1Dgk
                @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
                public final void onGuideHide() {
                }

                @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
                public final void onGuideShow() {
                    this.a.LLI("DialogShowingManager#onGuideShow");
                }
            });
            return;
        }
        if (i == 104) {
            HomeTabTabBubbleAbility homeTabTabBubbleAbility2 = (HomeTabTabBubbleAbility) this.a.getValue();
            InterfaceC2266531Dgm interfaceC2266531Dgm = (InterfaceC2266531Dgm) homeTabTabBubbleAbility2.l.getValue();
            if (interfaceC2266531Dgm != null) {
                interfaceC2266531Dgm.onDestroy();
            }
            QmiHandler.removeCallbacksAndMessages2((Handler) homeTabTabBubbleAbility2.f10362m.getValue(), null);
            C788130Up6 c788130Up62 = C788130Up6.LIZ;
            HomeTabTabBubbleAbility homeTabTabBubbleAbility3 = (HomeTabTabBubbleAbility) this.a.getValue();
            c788130Up62.getClass();
            C788130Up6.LJIIIIZZ(C1D5G.class, homeTabTabBubbleAbility3);
            HomeCaptionAbility homeCaptionAbility2 = (HomeCaptionAbility) this.b.getValue();
            c788130Up62.getClass();
            C788130Up6.LJIIIIZZ(InterfaceC853700XUf.class, homeCaptionAbility2);
            EventBusWrapper.unregister(this);
            if (IPadCommonServiceDelegate.INSTANCE.isPad() && (c21419818lN = C21419718lM.LIZ) != null) {
                Intrinsics.checkNotNull(c21419818lN);
                c21419818lN.disable();
            }
            C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility2 != null) {
                mPFTabChangeAbility2.bH0(this.e);
            }
            Disposable disposable2 = this.f;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.f) != null) {
                disposable.dispose();
            }
            AObjectS183S0100000_48 aObjectS183S0100000_486 = this.i;
            if (aObjectS183S0100000_486 != null) {
                Lazy<SplashPublicLifecycleVM> lazy2 = SplashPublicLifecycleVM.LJFF;
                C03HC.LIZ().LIZIZ.removeObserver(aObjectS183S0100000_486);
            }
            this.i = null;
        }
    }
}
