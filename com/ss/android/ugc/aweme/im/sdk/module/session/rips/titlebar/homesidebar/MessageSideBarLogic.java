package com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.homesidebar;

import X.AbstractC21647719h2;
import X.C0M1D;
import X.C0XOL;
import X.C0XT3;
import X.C0XTA;
import X.C0XUX;
import X.C0XUZ;
import X.C1021060cZJ;
import X.C1BQX;
import X.C853210XSi;
import X.C853280XSp;
import X.C856190Xba;
import X.C856200Xbb;
import X.InterfaceC2209471BSs;
import X.InterfaceC565180LzN;
import X.InterfaceC829820Wa9;
import X.InterfaceC852270XOs;
import X.InterfaceC852400XPf;
import X.InterfaceC853680XUd;
import X.InterfaceC853710XUg;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceLogicManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS71S1000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MessageSideBarLogic extends BasicRipsLogic<C856190Xba> implements InterfaceC852400XPf {
    public static final C856200Xbb Companion = new Object() { // from class: X.0Xbb
    };
    public final FragmentActivity activity;
    public InterfaceC2209471BSs bottomTabChangeListener;
    public boolean destroyed;
    public final Fragment fragment;
    public InterfaceC853710XUg sidebarLogic;
    public InterfaceC565180LzN sidebarOpenListener;
    public InterfaceC853680XUd sidebarViewModel;
    public final Lazy stateManager$delegate;

    @Override // X.InterfaceC852400XPf
    public void consumeCaption(int i) {
    }

    @Override // X.InterfaceC852400XPf
    public void dismissShowingBubble() {
    }

    @Override // X.InterfaceC852400XPf
    public View getBubbleAnchorView() {
        return null;
    }

    @Override // X.InterfaceC852400XPf
    public View getShowingBadgeView() {
        return null;
    }

    @Override // X.InterfaceC852400XPf
    public boolean hasCaptionShowing() {
        return false;
    }

    @Override // X.InterfaceC852400XPf
    public boolean hasEntryAnimShowing() {
        return false;
    }

    @Override // X.InterfaceC852400XPf
    public void hideCaption(String componentId, String businessId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
    }

    @Override // X.InterfaceC852400XPf
    public boolean isPendantShow(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        return false;
    }

    @Override // X.InterfaceC852400XPf
    public boolean removePendantView(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        return false;
    }

    @Override // X.InterfaceC852400XPf
    public void showBubble(String businessId, String text, IHomePageBubbleListener iHomePageBubbleListener, C853280XSp c853280XSp) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // X.InterfaceC852400XPf
    public void showCaption(String componentId, C0XUZ sideBarCaptionConfig, C0XUX c0xux, C853280XSp c853280XSp) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(sideBarCaptionConfig, "sideBarCaptionConfig");
    }

    @Override // X.InterfaceC852400XPf
    public void showEntryAnim(C0XTA config, InterfaceC852270XOs interfaceC852270XOs) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    public boolean showPendantView(String businessId, View newPendantView) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(newPendantView, "newPendantView");
        return false;
    }

    @Override // X.InterfaceC852400XPf
    public boolean showPendantView(String businessId, View newPendantView, String pendantType, String realBusinessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(newPendantView, "newPendantView");
        Intrinsics.checkNotNullParameter(pendantType, "pendantType");
        Intrinsics.checkNotNullParameter(realBusinessId, "realBusinessId");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
    }

    public final AbstractC21647719h2 getStateManager() {
        return (AbstractC21647719h2) this.stateManager$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        C1BQX.LIZIZ.LIZLLL("MessageSideBarLogic", "onCreate");
        init();
    }

    private final InterfaceC853680XUd getSideBarOuterDotDataManager() {
        FragmentActivity fragmentActivity;
        if (this.destroyed || (fragmentActivity = this.activity) == null) {
            return null;
        }
        if (this.sidebarViewModel == null) {
            this.sidebarViewModel = HomeSideBarServiceProxy.INSTANCE.getSideBarOuterDotDataManager(fragmentActivity);
        }
        return this.sidebarViewModel;
    }

    @Override // X.InterfaceC852400XPf
    public int getBadgeCount() {
        C853210XSi c853210XSi;
        C856190Xba state = getState();
        if (state != null) {
            c853210XSi = state.a;
        } else {
            c853210XSi = null;
        }
        if (c853210XSi == null || !c853210XSi.LIZ) {
            return 0;
        }
        return c853210XSi.LIZIZ;
    }

    @Override // X.InterfaceC852400XPf
    public int getShowingBadgeType() {
        C853210XSi c853210XSi;
        C856190Xba state = getState();
        if (state != null && (c853210XSi = state.a) != null && c853210XSi.LIZ) {
            if (c853210XSi.LIZIZ <= 0) {
                return 1;
            }
            return 2;
        }
        return -1;
    }

    @Override // X.InterfaceC852400XPf
    public boolean hasAnyDotTipShowing() {
        C853210XSi c853210XSi;
        C856190Xba state = getState();
        if (state == null || (c853210XSi = state.a) == null || !c853210XSi.LIZ) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        InterfaceC829820Wa9 homeSideBarAbility;
        super.onDestroy();
        C1BQX.LIZIZ.LIZLLL("MessageSideBarLogic", "onDestroy");
        this.destroyed = true;
        InterfaceC2209471BSs interfaceC2209471BSs = this.bottomTabChangeListener;
        if (interfaceC2209471BSs != null) {
            C0M1D.LIZ(this.activity).Wh(interfaceC2209471BSs);
        }
        InterfaceC565180LzN interfaceC565180LzN = this.sidebarOpenListener;
        if (interfaceC565180LzN != null && (homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility()) != null) {
            homeSideBarAbility.LJJJJZ(interfaceC565180LzN);
        }
        InterfaceC853710XUg interfaceC853710XUg = this.sidebarLogic;
        if (interfaceC853710XUg != null) {
            interfaceC853710XUg.LJIIIZ("homepage_notification", this);
        }
        this.sidebarLogic = null;
        this.sidebarViewModel = null;
    }

    public final void init() {
        HomeSideBarEntranceLogicManager homeSideBarEntranceLogicManagerI31;
        InterfaceC829820Wa9 homeSideBarAbility;
        if (this.sidebarOpenListener == null) {
            this.sidebarOpenListener = new InterfaceC565180LzN() { // from class: X.0XbY
                public boolean a;

                @Override // X.InterfaceC565180LzN
                public final void onClose() {
                    String strCurrentShowTab;
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null) {
                        strCurrentShowTab = bottomTabAbility.currentShowTab();
                    } else {
                        strCurrentShowTab = null;
                    }
                    if (Intrinsics.areEqual(strCurrentShowTab, "homepage_notification")) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("recover enablePaging to ");
                        sb.append(this.a);
                        ALog.i("MessageSideBarLogic", StringBuilderCache.release(sb));
                        C565630M0g c565630M0g = AbstractC21647719h2.w;
                        FragmentActivity fragmentActivity = this.b.activity;
                        c565630M0g.getClass();
                        C565630M0g.LIZ(fragmentActivity).Ol1("MessageSideBarLogic#onSideBarClose", this.a);
                    }
                    this.a = false;
                }

                @Override // X.InterfaceC565180LzN
                public final void onOpen() {
                    String strCurrentShowTab;
                    boolean zBooleanValue;
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null) {
                        strCurrentShowTab = bottomTabAbility.currentShowTab();
                    } else {
                        strCurrentShowTab = null;
                    }
                    if (Intrinsics.areEqual(strCurrentShowTab, "homepage_notification")) {
                        Pair<Boolean, String> value = this.b.getStateManager().a.getValue();
                        if (value != null) {
                            zBooleanValue = value.getFirst().booleanValue();
                        } else {
                            zBooleanValue = true;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("enablePaging = ");
                        sb.append(zBooleanValue);
                        ALog.i("MessageSideBarLogic", StringBuilderCache.release(sb));
                        this.a = zBooleanValue;
                        C565630M0g c565630M0g = AbstractC21647719h2.w;
                        FragmentActivity fragmentActivity = this.b.activity;
                        c565630M0g.getClass();
                        C565630M0g.LIZ(fragmentActivity).Ol1("MessageSideBarLogic#onSideBarOpen", true);
                    }
                }
            };
        }
        InterfaceC565180LzN interfaceC565180LzN = this.sidebarOpenListener;
        if (interfaceC565180LzN != null && (homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility()) != null) {
            homeSideBarAbility.LJIJJLI(this.fragment, interfaceC565180LzN);
        }
        if (C0XOL.LIZIZ.LJIJJLI()) {
            if (this.bottomTabChangeListener == null) {
                this.bottomTabChangeListener = new InterfaceC2209471BSs() { // from class: X.0XbZ
                    public final void LIZ(String str, String str2, boolean z, boolean z2) {
                        if (Intrinsics.areEqual(str, "NOTIFICATION")) {
                            this.a.getStateManager().Ol1("MessageSideBarLogic#onBottomTabToNotification", true);
                        }
                    }

                    @Override // X.InterfaceC2209471BSs
                    public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
                        LIZ(str, str2, z, z2);
                    }
                };
            }
            InterfaceC2209471BSs interfaceC2209471BSs = this.bottomTabChangeListener;
            if (interfaceC2209471BSs != null) {
                C0M1D.LIZ(this.activity).x7(interfaceC2209471BSs);
            }
        }
        C0XT3 globalSideBarEntranceAbility = HomeSideBarServiceProxy.INSTANCE.getGlobalSideBarEntranceAbility();
        Integer numValueOf = null;
        if (globalSideBarEntranceAbility != null) {
            homeSideBarEntranceLogicManagerI31 = globalSideBarEntranceAbility.I31("homepage_notification");
        } else {
            homeSideBarEntranceLogicManagerI31 = null;
        }
        this.sidebarLogic = homeSideBarEntranceLogicManagerI31;
        if (homeSideBarEntranceLogicManagerI31 != null) {
            homeSideBarEntranceLogicManagerI31.LJJIIZI("homepage_notification", this);
        }
        InterfaceC853710XUg interfaceC853710XUg = this.sidebarLogic;
        if (interfaceC853710XUg != null) {
            interfaceC853710XUg.LIZJ("homepage_notification");
        }
        if (this.sidebarLogic == null) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sidebarLogic is null, MainActivityHashCode=");
            LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
            if (mainActivityLifecycleOwner != null) {
                numValueOf = Integer.valueOf(mainActivityLifecycleOwner.hashCode());
            }
            sb.append(numValueOf);
            c1bqx.LIZ("MessageSideBarLogic", StringBuilderCache.release(sb));
            Ensure.ensureNotReachHereWithLogType("HomeSideBar", new Throwable(), "sidebarLogic = null new");
        }
    }

    public final void onClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        C1BQX.LIZIZ.LIZLLL("MessageSideBarLogic", "onClick, call onEntranceClick");
        InterfaceC853710XUg interfaceC853710XUg = this.sidebarLogic;
        if (interfaceC853710XUg != null) {
            interfaceC853710XUg.LIZLLL(v, "homepage_notification");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageSideBarLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.activity = (FragmentActivity) getInjectionAware().get(FragmentActivity.class, null);
        this.fragment = (Fragment) getInjectionAware().get(Fragment.class, null);
        this.stateManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 481));
    }

    @Override // X.InterfaceC852400XPf
    public void hideDotTips(String businessId, int i) {
        C853210XSi c853210XSi;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        C856190Xba state = getState();
        if (state != null && (c853210XSi = state.a) != null && c853210XSi.LIZ && c853210XSi.LIZIZ <= 0) {
            setState(AFLambdaS378S0000000_20.get$arr$(157));
        }
    }

    @Override // X.InterfaceC852400XPf
    public void showDotTips(String businessId, C853280XSp c853280XSp, C1021060cZJ c1021060cZJ, Function1<? super Integer, Unit> function1) {
        String strOH0;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        InterfaceC853680XUd sideBarOuterDotDataManager = getSideBarOuterDotDataManager();
        if (sideBarOuterDotDataManager == null || (strOH0 = sideBarOuterDotDataManager.oH0(null)) == null) {
            strOH0 = "";
        }
        setState(new ALambdaS71S1000000_20(strOH0, 10));
    }

    @Override // X.InterfaceC852400XPf
    public void updateNumberDotTips(String businessId, final int i, Function1<? super Boolean, Unit> function1, C853280XSp c853280XSp, Integer num, C1021060cZJ c1021060cZJ, Function1<? super Integer, Unit> function12) {
        final String strKY0;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        if (i > 0) {
            InterfaceC853680XUd sideBarOuterDotDataManager = getSideBarOuterDotDataManager();
            if (sideBarOuterDotDataManager == null || (strKY0 = sideBarOuterDotDataManager.KY0(null)) == null) {
                strKY0 = "";
            }
            setState(new Function1<C856190Xba, C856190Xba>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.homesidebar.MessageSideBarLogic.updateNumberDotTips.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ C856190Xba invoke(C856190Xba c856190Xba) {
                    C856190Xba setState = c856190Xba;
                    Intrinsics.checkNotNullParameter(setState, "$this$setState");
                    return new C856190Xba(new C853210XSi(true, i, strKY0));
                }
            });
            return;
        }
        setState(AFLambdaS378S0000000_20.get$arr$(158));
    }
}
