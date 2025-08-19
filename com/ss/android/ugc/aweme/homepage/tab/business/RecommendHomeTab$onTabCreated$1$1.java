package com.ss.android.ugc.aweme.homepage.tab.business;

import X.C962230b2Q;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabBubble;
import com.ss.android.ugc.aweme.homepage.tab.business.RecommendHomeTab;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes17.dex */
public /* synthetic */ class RecommendHomeTab$onTabCreated$1$1 extends FunctionReferenceImpl implements Function1<C962230b2Q, Unit> {
    public RecommendHomeTab$onTabCreated$1$1(Object obj) {
        super(1, obj, RecommendHomeTab.class, "tryShowHotGuide", "tryShowHotGuide(Lcom/ss/android/ugc/aweme/feed/guide/RecommendBubbleStruct;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C962230b2Q c962230b2Q) {
        invoke2(c962230b2Q);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final C962230b2Q c962230b2Q) {
        final RecommendHomeTab recommendHomeTab = (RecommendHomeTab) this.receiver;
        recommendHomeTab.getClass();
        if (c962230b2Q != null && !TextUtils.isEmpty(c962230b2Q.LIZ)) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1Df5
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r6v0, types: [X.1DfA] */
                /* JADX WARN: Type inference failed for: r7v0, types: [X.0b5j] */
                /* JADX WARN: Type inference failed for: r8v0, types: [X.1DfD] */
                @Override // java.lang.Runnable
                public final void run() {
                    C1BS2 iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility();
                    View tabContentView = null;
                    if (iMFViewPagerAbility != null && iMFViewPagerAbility.getViewPager() != null && recommendHomeTab.b.LJIIIIZZ() && C2210121BVf.LIZIZ(recommendHomeTab.LJJLI()) && recommendHomeTab.LJJIJLIJ() != null) {
                        MultiTabBubble multiTabBubble = MultiTabBubble.RECOMMEND;
                        final RecommendHomeTab recommendHomeTab2 = recommendHomeTab;
                        C2210121BVf.LIZ(multiTabBubble, new InterfaceC2210461BWn() { // from class: X.1DfB
                            @Override // X.InterfaceC2210461BWn
                            public final void LIZIZ() {
                                LIZ();
                            }

                            @Override // X.InterfaceC2210461BWn
                            public final void LIZ() {
                                C1BWQ c1bwq = recommendHomeTab2.c;
                                if (c1bwq != null) {
                                    c1bwq.LIZ();
                                }
                            }
                        });
                        RecommendHomeTab recommendHomeTab3 = recommendHomeTab;
                        final C1BWQ c1bwq = recommendHomeTab3.c;
                        FragmentActivity fragmentActivityLJJIJLIJ = recommendHomeTab3.LJJIJLIJ();
                        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                        if (topTabAbility != null) {
                            tabContentView = topTabAbility.getTabContentView(recommendHomeTab.LJJLI());
                        }
                        final C962230b2Q c962230b2Q2 = c962230b2Q;
                        String str = c962230b2Q2.LIZ;
                        final ?? r7 = new InterfaceC2265641DfL() { // from class: X.0b5j
                            @Override // X.InterfaceC2265641DfL
                            public final void bubbleShow() {
                                c962230b2Q2.LIZIZ.invoke();
                            }
                        };
                        final ?? r8 = new InterfaceC2265631DfK() { // from class: X.1DfD
                            @Override // X.InterfaceC2265631DfK
                            public final void bubbleDismiss() {
                                c962230b2Q2.LIZJ.invoke();
                            }
                        };
                        final RecommendHomeTab recommendHomeTab4 = recommendHomeTab;
                        final ?? r6 = new InterfaceC2265621DfJ() { // from class: X.1DfA
                            @Override // X.InterfaceC2265621DfJ
                            public final void clickBubble() {
                                c962230b2Q2.LIZLLL.invoke();
                                recommendHomeTab4.c.LIZ();
                                c962230b2Q2.LIZJ.invoke();
                            }
                        };
                        c1bwq.getClass();
                        C2210121BVf.LIZ(MultiTabBubble.NEARBY_GUIDE_FULL, new InterfaceC2210461BWn() { // from class: X.1Df7
                            @Override // X.InterfaceC2210461BWn
                            public final void LIZIZ() {
                                LIZ();
                            }

                            @Override // X.InterfaceC2210461BWn
                            public final void LIZ() {
                                DuxPopover duxPopover = c1bwq.LIZ;
                                if (duxPopover != null && duxPopover.isShowing()) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c1bwq.LIZ);
                                }
                            }
                        });
                        DuxPopover duxPopover = c1bwq.LIZ;
                        if (duxPopover != null && duxPopover.isShowing()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c1bwq.LIZ);
                        }
                        C0XF5 sideBarEntranceAbility = HomeSideBarServiceProxy.INSTANCE.getSideBarEntranceAbility(fragmentActivityLJJIJLIJ);
                        if (sideBarEntranceAbility != null) {
                            sideBarEntranceAbility.dismissShowingBubble();
                        }
                        DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivityLJJIJLIJ);
                        builder.setNeedArrow(true);
                        builder.setYOffset(-20);
                        builder.setOutSideTouchable(true);
                        builder.setAutoDismissDelayMillis(6000L);
                        builder.setBubbleText(str);
                        builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLJJIJLIJ, R.color.__res_0x7f0601d2));
                        builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.1Df6
                            @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                            public final void bubbleDismiss() {
                                C1BWQ c1bwq2 = c1bwq;
                                InterfaceC2265631DfK interfaceC2265631DfK = r8;
                                if (interfaceC2265631DfK != null) {
                                    c1bwq2.getClass();
                                    interfaceC2265631DfK.bubbleDismiss();
                                }
                                c1bwq2.LIZ = null;
                                HomepageCommonService.LJII().LJIJI(false);
                                C2210121BVf.LIZJ(MultiTabBubble.NEARBY_GUIDE_FULL);
                            }
                        });
                        InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.1Df8
                            @Override // X.InterfaceC1036180cxh
                            public final void bubbleShow() {
                                InterfaceC2265641DfL interfaceC2265641DfL = r7;
                                if (interfaceC2265641DfL != null) {
                                    interfaceC2265641DfL.bubbleShow();
                                }
                                HomepageCommonService.LJII().LJIJI(true);
                            }
                        };
                        builder.getClass();
                        builder.LJIJJLI = interfaceC1036180cxh;
                        builder.setOnClickListener(new DuxPopover.OnBubbleClickListener() { // from class: X.1Df9
                            @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
                            public final void clickBubble() {
                                InterfaceC2265621DfJ interfaceC2265621DfJ = r6;
                                if (interfaceC2265621DfJ != null) {
                                    interfaceC2265621DfJ.clickBubble();
                                }
                                HomepageCommonService.LJII().LJIJI(false);
                            }
                        });
                        DuxPopover duxPopoverBuild = builder.build();
                        c1bwq.LIZ = duxPopoverBuild;
                        duxPopoverBuild.show(tabContentView, 80, true);
                    }
                }
            });
        }
    }
}
