package com.ss.android.ugc.aweme.homepage.tab.business;

import X.C962220b2P;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabBubble;
import com.ss.android.ugc.aweme.homepage.tab.business.RecommendHomeTab;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes17.dex */
public /* synthetic */ class RecommendHomeTab$onTabCreated$1$2 extends FunctionReferenceImpl implements Function1<C962220b2P, Unit> {
    public RecommendHomeTab$onTabCreated$1$2(Object obj) {
        super(1, obj, RecommendHomeTab.class, "tryShowHotGuideV2", "tryShowHotGuideV2(Lcom/ss/android/ugc/aweme/feed/guide/RecommendBubbleStructV2;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C962220b2P c962220b2P) {
        invoke2(c962220b2P);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final C962220b2P c962220b2P) {
        final RecommendHomeTab recommendHomeTab = (RecommendHomeTab) this.receiver;
        recommendHomeTab.getClass();
        if (c962220b2P != null && !TextUtils.isEmpty(null)) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1Df4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ITopTabAbility topTabAbility;
                    View tabContentView;
                    C1BS2 iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility();
                    if (iMFViewPagerAbility != null && iMFViewPagerAbility.getViewPager() != null && recommendHomeTab.b.LJIIIIZZ() && recommendHomeTab.LJJIJLIJ() != null && C2210121BVf.LIZIZ(recommendHomeTab.LJJLI())) {
                        MultiTabBubble multiTabBubble = MultiTabBubble.RECOMMEND;
                        final RecommendHomeTab recommendHomeTab2 = recommendHomeTab;
                        C2210121BVf.LIZ(multiTabBubble, new InterfaceC2210461BWn() { // from class: X.1DfC
                            @Override // X.InterfaceC2210461BWn
                            public final void LIZIZ() {
                                LIZ();
                            }

                            @Override // X.InterfaceC2210461BWn
                            public final void LIZ() {
                                recommendHomeTab2.c.LIZ();
                            }
                        });
                        FragmentActivity fragmentActivityLJJIJLIJ = recommendHomeTab.LJJIJLIJ();
                        if (fragmentActivityLJJIJLIJ != null && (topTabAbility = EzHomePage.getTopTabAbility()) != null && (tabContentView = topTabAbility.getTabContentView(recommendHomeTab.LJJLI())) != null) {
                            DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivityLJJIJLIJ);
                            builder.setNeedArrow(true);
                            builder.setYOffset(20);
                            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
                            builder.setXOffset(-(UnitUtils.dp2px(130.0d) - tabContentView.getWidth()));
                            builder.setArrowOffset((((tabContentView.getWidth() * 1.0f) / 2) + UnitUtils.dp2px(130.0d)) - tabContentView.getWidth());
                            builder.setOutSideTouchable(true);
                            builder.setAutoDismissDelayMillis(6000L);
                            c962220b2P.getClass();
                            builder.setBubbleText("");
                            final C962220b2P c962220b2P2 = c962220b2P;
                            InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.1DfF
                                @Override // X.InterfaceC1036180cxh
                                public final void bubbleShow() {
                                    c962220b2P2.getClass();
                                    throw null;
                                }
                            };
                            builder.getClass();
                            builder.LJIJJLI = interfaceC1036180cxh;
                            final C962220b2P c962220b2P3 = c962220b2P;
                            builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.1DfG
                                @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                                public final void bubbleDismiss() {
                                    c962220b2P3.getClass();
                                    throw null;
                                }
                            });
                            final C962220b2P c962220b2P4 = c962220b2P;
                            builder.setOnClickListener(new DuxPopover.OnBubbleClickListener() { // from class: X.1DfH
                                @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
                                public final void clickBubble() {
                                    c962220b2P4.getClass();
                                    throw null;
                                }
                            });
                            final C1BWQ c1bwq = recommendHomeTab.c;
                            synchronized (c1bwq) {
                                Activity activity = builder.LIZ;
                                C2210121BVf.LIZ(MultiTabBubble.NEARBY_GUIDE_FULL, new InterfaceC2210461BWn() { // from class: X.1DfI
                                    @Override // X.InterfaceC2210461BWn
                                    public final void LIZIZ() {
                                        LIZ();
                                    }

                                    @Override // X.InterfaceC2210461BWn
                                    public final void LIZ() {
                                        c1bwq.getClass();
                                    }
                                });
                                DuxPopover duxPopover = c1bwq.LIZIZ;
                                if (duxPopover != null && duxPopover.isShowing()) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c1bwq.LIZIZ);
                                    c1bwq.LIZIZ = null;
                                }
                                C0XF5 sideBarEntranceAbility = HomeSideBarServiceProxy.INSTANCE.getSideBarEntranceAbility(activity);
                                if (sideBarEntranceAbility != null) {
                                    sideBarEntranceAbility.dismissShowingBubble();
                                }
                                DuxPopover duxPopoverBuild = builder.build();
                                c1bwq.LIZIZ = duxPopoverBuild;
                                duxPopoverBuild.show(tabContentView, 80, false);
                            }
                        }
                    }
                }
            });
        }
    }
}
