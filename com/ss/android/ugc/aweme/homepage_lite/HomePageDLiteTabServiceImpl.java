package com.ss.android.ugc.aweme.homepage_lite;

import X.AbstractC21647719h2;
import X.C0M1D;
import X.C1140780fgP;
import X.C1BTA;
import X.C1BXN;
import X.C1D5G;
import X.C565630M0g;
import X.InterfaceC1036180cxh;
import X.InterfaceC1140790fgQ;
import X.InterfaceC2209471BSs;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.homepage.config.HomePageRightEntranceList;
import com.ss.android.ugc.aweme.homepage.tab.top.DyliteHomeTabCenterOnConfigurationSettings;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class HomePageDLiteTabServiceImpl implements IHomePageDLiteTabService {
    public static final C1140780fgP Companion = new Object() { // from class: X.0fgP
    };
    public static final AtomicBoolean foldAdaptation = new AtomicBoolean(false);
    public DuxPopover bubble;
    public final Lazy keva$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(323));
    public Function0<Unit> mOnDismiss;
    public Function0<Unit> mOnShow;
    public InterfaceC1140790fgQ ugTaskCardPitayaToolCallBack;

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService
    public String getCurrentPageName() {
        return getCurrentPage();
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService
    public void invokeOnTaskDismiss() {
        Function0<Unit> function0 = this.mOnDismiss;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public boolean isOpenFoldAdaptation() {
        return foldAdaptation.getAndSet(false);
    }

    private final Keva getKeva() {
        Object value = this.keva$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public boolean hasLuckyBagGuideShown() {
        return Keva.getRepo("MONEY_LITE_TAB_SWIPE_GUIDE").getBoolean("key_has_lucky_bag_guide_shown", false);
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService
    public boolean hasShowLuckyEntranceGuide() {
        return getKeva().getBoolean("key_has_lucky_entrance_guide_shown", false);
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService
    public boolean isCameraBottomEntrance() {
        return C1BTA.LIZIZ.LJIIJ("homepage_publish", "homepage_bottom");
    }

    public boolean isEmptyRightFirstEntrance() {
        if (C1BTA.LIZIZ.LIZIZ() == null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService
    public boolean isLuckyBagBottomEntrance() {
        return C1BTA.LIZIZ.LJIIJ("homepage_lucky_bag", "homepage_bottom");
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService
    public boolean isTopRightLuckyBagBubbleShowing() {
        DuxPopover duxPopover = this.bubble;
        if (duxPopover != null) {
            return duxPopover.isShowing();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService
    public boolean isCameraRightFirstEntrance() {
        return Intrinsics.areEqual(C1BTA.LIZIZ.LIZIZ(), HomePageRightEntranceList.HOMEPAGE_RIGHT_CAMERA.getId());
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService
    public boolean isLuckyBagRightFirstEntrance() {
        return Intrinsics.areEqual(C1BTA.LIZIZ.LIZIZ(), HomePageRightEntranceList.HOMEPAGE_RIGHT_LUCKY_BAG.getId());
    }

    public void updateShowLuckyEntranceGuide() {
        if (!getKeva().getBoolean("key_has_lucky_entrance_guide_shown", false)) {
            getKeva().storeBoolean("key_has_lucky_entrance_guide_shown", true);
        }
    }

    private final String getCurrentPage() {
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity == null) {
            return "";
        }
        if (validTopActivity instanceof IMainActivity) {
            String strDoGetFragmentTabName = doGetFragmentTabName(validTopActivity);
            if (strDoGetFragmentTabName == null) {
                return "";
            }
            return strDoGetFragmentTabName;
        }
        String simpleName = validTopActivity.getClass().getSimpleName();
        Intrinsics.checkNotNull(simpleName);
        return simpleName;
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService
    public void initUGTaskCardPitayaTollCallBack(InterfaceC1140790fgQ ugTaskCardPitayaTollCallBack) {
        Intrinsics.checkNotNullParameter(ugTaskCardPitayaTollCallBack, "ugTaskCardPitayaTollCallBack");
        this.ugTaskCardPitayaToolCallBack = ugTaskCardPitayaTollCallBack;
    }

    public JSONObject invokeUGTaskCardPitayaTest(JSONObject message) {
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC1140790fgQ interfaceC1140790fgQ = this.ugTaskCardPitayaToolCallBack;
        if (interfaceC1140790fgQ != null) {
            interfaceC1140790fgQ.LIZ(message);
            return null;
        }
        return null;
    }

    public void invokeOnTaskShow(boolean z) {
        Function0<Unit> function0 = this.mOnShow;
        if (function0 != null) {
            function0.invoke();
        }
        if (!z) {
            Keva.getRepo("MONEY_LITE_TAB_SWIPE_GUIDE").storeBoolean("key_has_lucky_bag_guide_shown", true);
        }
    }

    public final void tryDismissDuxPopover(DuxPopover duxPopover) {
        if (duxPopover != null && duxPopover.isShowing()) {
            ALog.d("HomePageMoneyLiteTabServiceImpl", "duxPopover dismissDirectly is called.");
            duxPopover.LJFF();
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        if (((Boolean) DyliteHomeTabCenterOnConfigurationSettings.LIZ.getValue()).booleanValue() && C1BXN.LIZIZ.d8()) {
            foldAdaptation.set(true);
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                topTabAbility.refreshTabContainer();
            }
        }
    }

    private final String doGetFragmentTabName(Context context) {
        String strCurrentShowTab;
        String strCurrentShowTab2;
        AbstractC21647719h2 abstractC21647719h2LIZ;
        CommonPageFragment commonPageFragmentDl1;
        CommonPageFragment commonPageFragmentDl12;
        CommonPageFragment commonPageFragmentDl13;
        boolean z;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentShowTab = topTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab2 = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab2 = null;
        }
        if (context instanceof FragmentActivity) {
            AbstractC21647719h2.w.getClass();
            abstractC21647719h2LIZ = C565630M0g.LIZ((FragmentActivity) context);
        } else {
            abstractC21647719h2LIZ = null;
        }
        if (abstractC21647719h2LIZ != null && abstractC21647719h2LIZ.isCurrentPager("page_feed")) {
            if (abstractC21647719h2LIZ != null && abstractC21647719h2LIZ.hl1() == 0) {
                z = true;
            } else {
                z = false;
            }
            boolean zAreEqual = Intrinsics.areEqual(strCurrentShowTab2, "homepage_home");
            if (z) {
                if (zAreEqual) {
                    ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                    if (topTabAbility2 == null) {
                        return null;
                    }
                    if (strCurrentShowTab == null) {
                        strCurrentShowTab = "";
                    }
                    return topTabAbility2.getEnterFrom(strCurrentShowTab, true);
                }
                IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility2 == null) {
                    return null;
                }
                if (strCurrentShowTab2 == null) {
                    strCurrentShowTab2 = "";
                }
                return bottomTabAbility2.getEnterFrom(strCurrentShowTab2, true);
            }
        }
        if (abstractC21647719h2LIZ != null && abstractC21647719h2LIZ.isCurrentPager("page_profile")) {
            if (abstractC21647719h2LIZ != null) {
                commonPageFragmentDl13 = abstractC21647719h2LIZ.dl1("page_profile");
            } else {
                commonPageFragmentDl13 = null;
            }
            if ((commonPageFragmentDl13 instanceof Fragment) && commonPageFragmentDl13 != null) {
                return "page_profile";
            }
        }
        if (abstractC21647719h2LIZ != null && abstractC21647719h2LIZ.isCurrentPager("page_setting")) {
            if (abstractC21647719h2LIZ != null) {
                commonPageFragmentDl12 = abstractC21647719h2LIZ.dl1("page_setting");
            } else {
                commonPageFragmentDl12 = null;
            }
            if ((commonPageFragmentDl12 instanceof Fragment) && commonPageFragmentDl12 != null) {
                return "page_setting";
            }
        }
        if (abstractC21647719h2LIZ != null && abstractC21647719h2LIZ.isCurrentPager("page_side_bar")) {
            if (abstractC21647719h2LIZ != null) {
                commonPageFragmentDl1 = abstractC21647719h2LIZ.dl1("page_side_bar");
            } else {
                commonPageFragmentDl1 = null;
            }
            if ((commonPageFragmentDl1 instanceof Fragment) && commonPageFragmentDl1 != null) {
                return "page_side_bar";
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService
    public void showPopViewCallBack(Function0<Unit> onShow, Function0<Unit> onDismiss) {
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        this.mOnShow = onShow;
        this.mOnDismiss = onDismiss;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void observeMainPageChange(Activity activity, final DuxPopover duxPopover) {
        if (activity instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) activity;
            AbstractC21647719h2.w.getClass();
            final AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity);
            abstractC21647719h2LIZ.ul1((LifecycleOwner) activity, new Observer() { // from class: X.0fe8
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    String pagerNameByIndex = abstractC21647719h2LIZ.getPagerNameByIndex(((Number) obj).intValue());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pageName=");
                    sb.append(pagerNameByIndex);
                    ALog.d("HomePageMoneyLiteTabServiceImpl", StringBuilderCache.release(sb));
                    if (!Intrinsics.areEqual("page_feed", pagerNameByIndex)) {
                        this.tryDismissDuxPopover(duxPopover);
                    }
                }
            });
            C0M1D.LIZ(fragmentActivity).x7(new InterfaceC2209471BSs() { // from class: X.0fe9
                public final void LIZ(String str, String str2, boolean z, boolean z2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("toFragmentTag=");
                    sb.append(str);
                    sb.append(", lastFragmentTag=");
                    sb.append(str2);
                    ALog.d("HomePageMoneyLiteTabServiceImpl", StringBuilderCache.release(sb));
                    this.a.tryDismissDuxPopover(duxPopover);
                }

                @Override // X.InterfaceC2209471BSs
                public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
                    LIZ(str, str2, z, z2);
                }
            });
        }
        GoldBoosterDowngradeImpl.LIZ().luckyCatFragmentChange().skip(1L).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(this, duxPopover, 35), 78));
    }

    private final DuxPopover generateDuxPopover(Activity activity, String str, long j, DuxPopover.OnBubbleClickListener onBubbleClickListener, DuxPopover.OnBubbleDismissListener onBubbleDismissListener, InterfaceC1036180cxh listener) {
        DuxPopover.Builder builder = new DuxPopover.Builder(activity);
        builder.LJJIIJ = true;
        builder.setOutSideTouchable(false);
        builder.setUseDefaultView(true);
        builder.LJI = false;
        builder.LJFF = true;
        builder.LJIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
        builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        builder.setAutoDismissDelayMillis(j);
        builder.setNeedArrow(true);
        builder.setOnClickListener(onBubbleClickListener);
        builder.setOnDismissListener(onBubbleDismissListener);
        builder.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        builder.LJIJJLI = listener;
        builder.setBubbleText(str);
        return builder.build();
    }

    public void showDuxPopoverInTopRight(Activity activity, View view, String bubbleText, long j, DuxPopover.OnBubbleClickListener onBubbleClickListener, DuxPopover.OnBubbleDismissListener onBubbleDismissListener, InterfaceC1036180cxh onBubbleShowListener) {
        int measuredWidth;
        Context context;
        Context context2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bubbleText, "bubbleText");
        Intrinsics.checkNotNullParameter(onBubbleClickListener, "onBubbleClickListener");
        Intrinsics.checkNotNullParameter(onBubbleDismissListener, "onBubbleDismissListener");
        Intrinsics.checkNotNullParameter(onBubbleShowListener, "onBubbleShowListener");
        DuxPopover duxPopoverGenerateDuxPopover = generateDuxPopover(activity, bubbleText, j, onBubbleClickListener, onBubbleDismissListener, onBubbleShowListener);
        this.bubble = duxPopoverGenerateDuxPopover;
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility != null) {
            mPFHomeTabBubbleAbility.df0("dylite_top_right_lucky_bag_bubble");
        }
        int bubbledWidth = duxPopoverGenerateDuxPopover.getBubbledWidth();
        if (view != null) {
            measuredWidth = view.getMeasuredWidth();
        } else {
            measuredWidth = 0;
        }
        int i = bubbledWidth / 2;
        float f = i;
        Context context3 = null;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        int iDip2Px = (int) (f + UIUtils.dip2Px(context, 22.0f));
        int i2 = i - (measuredWidth / 2);
        if (view != null) {
            context2 = view.getContext();
        } else {
            context2 = null;
        }
        int iDip2Px2 = i2 - ((int) UIUtils.dip2Px(context2, 2.0f));
        if (view != null) {
            context3 = view.getContext();
        }
        duxPopoverGenerateDuxPopover.show(view, 80, true, iDip2Px, -iDip2Px2, (int) UIUtils.dip2Px(context3, 4.0f));
        observeMainPageChange(activity, duxPopoverGenerateDuxPopover);
    }
}
