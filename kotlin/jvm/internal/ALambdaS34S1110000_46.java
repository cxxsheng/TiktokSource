package kotlin.jvm.internal;

import X.C1BTA;
import X.C1BUJ;
import X.C1BVU;
import X.C1BVY;
import X.C2207811BMi;
import X.C2210071BVa;
import X.InterfaceC2210131BVg;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.ui.bottom.MainBottomTabViewNew;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes42.dex */
public class ALambdaS34S1110000_46 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS34S1110000_46 aLambdaS34S1110000_46) {
        C1BVU c1bvuLLIILZL = ((MFTopTabComponent) aLambdaS34S1110000_46.l1).LLIILZL(aLambdaS34S1110000_46.s0);
        if (c1bvuLLIILZL != null) {
            c1bvuLLIILZL.z4(aLambdaS34S1110000_46.z2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS34S1110000_46 aLambdaS34S1110000_46) {
        C1BVU c1bvuLLIILZL = ((MFTopTabComponent) aLambdaS34S1110000_46.l1).LLIILZL(aLambdaS34S1110000_46.s0);
        if (c1bvuLLIILZL != null) {
            c1bvuLLIILZL.k4(aLambdaS34S1110000_46.z2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS34S1110000_46 aLambdaS34S1110000_46) {
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("degradeTabDot, tabId:");
        sb.append(aLambdaS34S1110000_46.s0);
        sb.append(" needDisappear:");
        sb.append(aLambdaS34S1110000_46.z2);
        c1buj.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
        int badgeStyle = ((MPFBottomTabComponent) aLambdaS34S1110000_46.l1).getBadgeStyle(aLambdaS34S1110000_46.s0);
        if (badgeStyle != 1) {
            if (badgeStyle == 2 || badgeStyle == 3) {
                ((MPFBottomTabComponent) aLambdaS34S1110000_46.l1).LLILLIZIL(3, null, aLambdaS34S1110000_46.s0, false);
                MPFBottomTabComponent mPFBottomTabComponent = (MPFBottomTabComponent) aLambdaS34S1110000_46.l1;
                String str = aLambdaS34S1110000_46.s0;
                mPFBottomTabComponent.showRedPoint(str, 0, str, "", null, null, null, null);
            }
        } else if (aLambdaS34S1110000_46.z2) {
            ((MPFBottomTabComponent) aLambdaS34S1110000_46.l1).LLILLIZIL(3, null, aLambdaS34S1110000_46.s0, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0064 A[PHI: r1
      0x0064: PHI (r1v4 boolean) = (r1v3 boolean), (r1v6 boolean) binds: [B:21:0x0061, B:18:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS34S1110000_46 r5) {
        /*
            X.1BMi r2 = X.C2207811BMi.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setBottomBarOpacity businessId "
            r1.append(r0)
            java.lang.String r0 = r5.s0
            r1.append(r0)
            java.lang.String r0 = " opacity "
            r1.append(r0)
            boolean r0 = r5.z2
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "MPFBottomTabComponent"
            r2.LIZLLL(r0, r1)
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent r0 = (com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent) r0
            X.1BNI r1 = r0.d
            java.lang.String r0 = r0.g
            X.1BN7 r4 = r1.LIZ(r0)
            boolean r0 = r5.z2
            r3 = 1
            r2 = 0
            if (r0 == 0) goto L49
            java.lang.Object r1 = r5.l1
            com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent r1 = (com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent) r1
            if (r4 == 0) goto L47
            boolean r0 = r4.isDarkMode()
            if (r0 != r3) goto L47
        L41:
            r1.LLIIJI(r3, r2)
        L44:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L47:
            r3 = 0
            goto L41
        L49:
            java.lang.Object r2 = r5.l1
            com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent r2 = (com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent) r2
            if (r4 == 0) goto L60
            boolean r0 = r4.isDarkMode()
            if (r0 != r3) goto L60
            r1 = 1
        L56:
            boolean r0 = r4.LJ()
            if (r0 != r3) goto L64
        L5c:
            r2.LLIIJI(r1, r3)
            goto L44
        L60:
            r1 = 0
            if (r4 == 0) goto L64
            goto L56
        L64:
            r3 = 0
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS34S1110000_46.invoke$1(kotlin.jvm.internal.ALambdaS34S1110000_46):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS34S1110000_46 aLambdaS34S1110000_46) {
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("degradeTabDot, tabId:");
        sb.append(aLambdaS34S1110000_46.s0);
        sb.append(" needDisappear:");
        sb.append(aLambdaS34S1110000_46.z2);
        c1buj.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
        C1BVU c1bvuLLIILZL = ((MFTopTabComponent) aLambdaS34S1110000_46.l1).LLIILZL(aLambdaS34S1110000_46.s0);
        if (c1bvuLLIILZL != null) {
            boolean z = aLambdaS34S1110000_46.z2;
            MFTopTabComponent mFTopTabComponent = (MFTopTabComponent) aLambdaS34S1110000_46.l1;
            String str = aLambdaS34S1110000_46.s0;
            int badgeStyle = c1bvuLLIILZL.getBadgeStyle();
            if (badgeStyle != 1) {
                if (badgeStyle == 2 || badgeStyle == 3) {
                    mFTopTabComponent.LLIL(3, Integer.valueOf(badgeStyle), str, false);
                    c1bvuLLIILZL.p4(0, null);
                }
            } else if (z) {
                mFTopTabComponent.LLIL(3, Integer.valueOf(badgeStyle), str, false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS34S1110000_46 aLambdaS34S1110000_46) {
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MPFBottomTabComponent caller:");
        sb.append(aLambdaS34S1110000_46.s0);
        sb.append(" setVisibilityWithAnim: ");
        sb.append(aLambdaS34S1110000_46.z2);
        c2207811BMi.LIZLLL("HsBottomTabVisibility", StringBuilderCache.release(sb));
        if (aLambdaS34S1110000_46.z2) {
            MainBottomTabViewNew mainBottomTabViewNew = ((MPFBottomTabComponent) aLambdaS34S1110000_46.l1).h;
            if (mainBottomTabViewNew != null) {
                if (!mainBottomTabViewNew.j) {
                    mainBottomTabViewNew.LJ();
                    mainBottomTabViewNew.LIZLLL();
                    mainBottomTabViewNew.j = true;
                }
                if (!mainBottomTabViewNew.h.isStarted() && (mainBottomTabViewNew.getVisibility() != 0 || mainBottomTabViewNew.getAlpha() != 1.0f || mainBottomTabViewNew.getTranslationY() != 0.0f)) {
                    mainBottomTabViewNew.i.cancel();
                    mainBottomTabViewNew.h.start();
                }
            }
        } else {
            MainBottomTabViewNew mainBottomTabViewNew2 = ((MPFBottomTabComponent) aLambdaS34S1110000_46.l1).h;
            if (mainBottomTabViewNew2 != null) {
                if (!mainBottomTabViewNew2.j) {
                    mainBottomTabViewNew2.LJ();
                    mainBottomTabViewNew2.LIZLLL();
                    mainBottomTabViewNew2.j = true;
                }
                if (!mainBottomTabViewNew2.i.isStarted() && (mainBottomTabViewNew2.getVisibility() != 8 || mainBottomTabViewNew2.getAlpha() != 0.0f || mainBottomTabViewNew2.getTranslationY() != mainBottomTabViewNew2.getMeasuredHeight())) {
                    mainBottomTabViewNew2.h.cancel();
                    mainBottomTabViewNew2.i.start();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS34S1110000_46 aLambdaS34S1110000_46) {
        if (C1BTA.LIZIZ.LJIIJ(aLambdaS34S1110000_46.s0, "homepage_home")) {
            MFTopTabComponent mFTopTabComponent = (MFTopTabComponent) aLambdaS34S1110000_46.l1;
            InterfaceC2210131BVg interfaceC2210131BVg = mFTopTabComponent.n;
            if ((interfaceC2210131BVg instanceof C2210071BVa) && mFTopTabComponent.e != null) {
                Intrinsics.checkNotNull(interfaceC2210131BVg, "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.tab.top.MultiTabsContainer");
                C2210071BVa c2210071BVa = (C2210071BVa) interfaceC2210131BVg;
                String tabId = aLambdaS34S1110000_46.s0;
                c2210071BVa.getClass();
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                C1BVY c1bvy = c2210071BVa.LJIILL;
                if (c1bvy == null || c1bvy.LIZIZ(tabId) <= 0 || c1bvy.LIZ(tabId) <= 0) {
                    if (aLambdaS34S1110000_46.z2) {
                        InterfaceC2210131BVg interfaceC2210131BVg2 = ((MFTopTabComponent) aLambdaS34S1110000_46.l1).n;
                        Intrinsics.checkNotNull(interfaceC2210131BVg2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.tab.top.MultiTabsContainer");
                        C2210071BVa c2210071BVa2 = (C2210071BVa) interfaceC2210131BVg2;
                        int tabPosition = ((MFTopTabComponent) aLambdaS34S1110000_46.l1).getTabPosition(aLambdaS34S1110000_46.s0);
                        if (tabPosition >= 0) {
                            if (c2210071BVa2.LJIIZILJ()) {
                                c2210071BVa2.LJIIL().LJIILJJIL(tabPosition, true);
                            }
                        } else {
                            c2210071BVa2.getClass();
                        }
                    } else {
                        InterfaceC2210131BVg interfaceC2210131BVg3 = ((MFTopTabComponent) aLambdaS34S1110000_46.l1).n;
                        Intrinsics.checkNotNull(interfaceC2210131BVg3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.tab.top.MultiTabsContainer");
                        C2210071BVa c2210071BVa3 = (C2210071BVa) interfaceC2210131BVg3;
                        int tabPosition2 = ((MFTopTabComponent) aLambdaS34S1110000_46.l1).getTabPosition(aLambdaS34S1110000_46.s0);
                        if (tabPosition2 >= 0) {
                            if (c2210071BVa3.LJIIZILJ()) {
                                c2210071BVa3.LJIIL().LJIIL(tabPosition2, true);
                            }
                        } else {
                            c2210071BVa3.getClass();
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S1110000_46(String str, boolean z, MPFBottomTabComponent mPFBottomTabComponent, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.z2 = z;
        this.l1 = mPFBottomTabComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S1110000_46(String str, boolean z, MFTopTabComponent mFTopTabComponent, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.z2 = z;
        this.l1 = mFTopTabComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S1110000_46(MFTopTabComponent mFTopTabComponent, String str, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = mFTopTabComponent;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S1110000_46(String str, MFTopTabComponent mFTopTabComponent, boolean z, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = mFTopTabComponent;
        this.z2 = z;
    }
}
