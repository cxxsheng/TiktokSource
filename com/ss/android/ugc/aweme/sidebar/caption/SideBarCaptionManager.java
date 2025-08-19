package com.ss.android.ugc.aweme.sidebar.caption;

import X.C0XD3;
import X.C0XUT;
import X.C0XUW;
import X.C0XUZ;
import X.C0XYD;
import X.C854660XXx;
import X.InterfaceC2306861FBh;
import X.InterfaceC853700XUf;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.homepage.config.HomePageLeftEntranceList;
import com.ss.android.ugc.aweme.homepage.tab.mob.HomepageGuideComponentMobHelper;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.caption.SideBarCaptionManager;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarCaptionConsumeTypeExp;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SideBarCaptionManager {
    public static boolean LJIILLIIL;
    public static boolean LJIIZILJ;
    public final FragmentActivity LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public C0XUZ LJIIJJI;
    public Map<String, ? extends Object> LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;

    static {
        new Companion();
    }

    public static C854660XXx LIZIZ() {
        C0XYD c0xydTr;
        InterfaceC853700XUf mPFHomeCaptionAbility = EzHomePage.getMPFHomeCaptionAbility();
        if (mPFHomeCaptionAbility != null) {
            c0xydTr = mPFHomeCaptionAbility.Tr();
        } else {
            c0xydTr = null;
        }
        if (!(c0xydTr instanceof C854660XXx)) {
            return null;
        }
        return (C854660XXx) c0xydTr;
    }

    public SideBarCaptionManager(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(594));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(596));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(595));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(925));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(597));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(926));
    }

    public final void LIZ(int i) {
        InterfaceC853700XUf mPFHomeCaptionAbility;
        C0XUT c0xut;
        String str;
        C854660XXx c854660XXxLIZIZ = LIZIZ();
        if (!this.LJIILL && i == 0 && c854660XXxLIZIZ != null && c854660XXxLIZIZ.LIZ()) {
            C0XUW c0xuw = c854660XXxLIZIZ.LIZJ;
            if (c0xuw instanceof C0XUT) {
                c0xut = (C0XUT) c0xuw;
            } else {
                c0xut = null;
            }
            InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
            String str2 = "";
            if (c0xut == null || (str = c0xut.LJIILIIL) == null) {
                str = "";
            }
            String id = HomePageLeftEntranceList.HOMEPAGE_LEFT_SIDEBAR.getId();
            String str3 = this.LJIIIZ;
            if (str3 != null) {
                str2 = str3;
            }
            HomepageGuideComponentMobHelper.LJII(c854660XXxLIZIZ.LIZLLL, str, id, str2, "enter_navigation", c854660XXxLIZIZ.LIZIZ, this.LJIIJ);
            this.LJIILL = true;
        }
        if (i == ((Number) HomeSideBarCaptionConsumeTypeExp.LIZ.getValue()).intValue() && (mPFHomeCaptionAbility = EzHomePage.getMPFHomeCaptionAbility()) != null) {
            mPFHomeCaptionAbility.rl0();
        }
    }

    public static final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:46:0x00bf  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00c2 A[EDGE_INSN: B:48:0x00c2->B:47:0x00c2 BREAK  A[LOOP:0: B:16:0x003c->B:50:?]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void LIZ(java.lang.String r12, final java.lang.String r13, final java.lang.String r14, final java.lang.String r15, final java.lang.String r16, android.content.Context r17, final boolean r18) {
            /*
                r4 = 0
                if (r12 == 0) goto La0
                int r0 = r12.length()
                if (r0 == 0) goto La0
                r2 = r17
                if (r2 == 0) goto La0
                if (r12 == 0) goto Lc2
                int r0 = r12.length()
                if (r0 == 0) goto Lc2
                android.net.Uri r5 = android.net.Uri.parse(r12)
                java.lang.String r0 = r5.getPath()
                java.lang.String r1 = "land_tab"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 != 0) goto L2f
                java.lang.String r0 = r5.getHost()
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 == 0) goto Lc2
            L2f:
                java.util.Set r1 = r5.getQueryParameterNames()
                java.lang.String r0 = "getQueryParameterNames(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                java.util.Iterator r3 = r1.iterator()
            L3c:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto Lc2
                java.lang.Object r1 = r3.next()
                java.lang.String r1 = (java.lang.String) r1
                java.lang.String r0 = "tabid"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 == 0) goto L3c
                java.lang.String r1 = r5.getQueryParameter(r1)
                com.ss.android.ugc.aweme.homepage.config.HomePageLeftEntranceList r0 = com.ss.android.ugc.aweme.homepage.config.HomePageLeftEntranceList.HOMEPAGE_LEFT_SIDEBAR
                java.lang.String r0 = r0.getId()
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 == 0) goto Lc2
                r11 = 1
            L61:
                java.lang.String r3 = ""
                r9 = r16
                r5 = r15
                r8 = r14
                if (r11 == 0) goto L74
                com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
                X.0Wa9 r0 = r0.getHomeSideBarAbility()
                if (r0 == 0) goto L74
                r0.LJJLIIJ(r3, r8, r5, r9)
            L74:
                int r1 = r8.hashCode()
                r0 = -2032255763(0xffffffff86de3ced, float:-8.359664E-35)
                if (r1 == r0) goto Laa
                if (r1 == 0) goto La1
                r0 = 2018227211(0x784bb40b, float:1.6526374E34)
                if (r1 != r0) goto Lb2
                java.lang.String r0 = "homepage_sidebar"
                boolean r0 = r8.equals(r0)
                if (r0 == 0) goto Lb2
                java.lang.String r6 = "lottie"
            L8e:
                X.0XKo r4 = new X.0XKo
                r10 = r18
                r7 = r13
                r4.<init>()
                com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r2, r12)
                r0.withCallback(r4)
                r0.open()
            La0:
                return
            La1:
                boolean r0 = r8.equals(r3)
                if (r0 == 0) goto Lb2
                java.lang.String r6 = "bubble"
                goto L8e
            Laa:
                java.lang.String r0 = "sidebar_deformation"
                boolean r0 = r8.equals(r0)
                if (r0 != 0) goto Lbf
            Lb2:
                r3 = 0
                java.lang.String r1 = "deformation"
                r0 = 2
                boolean r0 = kotlin.text.StringsKt.endsWith$default(r8, r1, r4, r0, r3)
                if (r0 != 0) goto Lbf
                java.lang.String r6 = "unknown"
                goto L8e
            Lbf:
                java.lang.String r6 = "foreignization"
                goto L8e
            Lc2:
                r11 = 0
                goto L61
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.caption.SideBarCaptionManager.Companion.LIZ(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, android.content.Context, boolean):void");
        }

        public static void LIZIZ(final Context context, final String str, boolean z, final boolean z2, final String enterFrom, final String entranceStatus, final String businessId, final String componentId) {
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(entranceStatus, "entranceStatus");
            Intrinsics.checkNotNullParameter(businessId, "businessId");
            Intrinsics.checkNotNullParameter(componentId, "componentId");
            if (str != null && str.length() != 0 && context != null) {
                C0XD3 c0xd3 = new C0XD3();
                c0xd3.LIZJ = businessId;
                c0xd3.LJ(str);
                SideBarMobHelper.LJIILLIIL(c0xd3.LIZ(), true, entranceStatus, null);
                if (z && !AccountProxyService.userService().isLogin()) {
                    AccountProxyService.showLogin(context, (String) IPadCommonServiceDelegate.INSTANCE.LJJIIJ(AFLambdaS318S0000000_20.get$arr$(592), AFLambdaS318S0000000_20.get$arr$(593)), "click", null, new AccountProxyService.OnLoginCallback() { // from class: X.0XKp
                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                            AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                        }

                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final void onResultOK() {
                            Context context2 = context;
                            SideBarCaptionManager.Companion.LIZ(str, enterFrom, entranceStatus, businessId, componentId, context2, z2);
                        }
                    });
                } else {
                    LIZ(str, enterFrom, entranceStatus, businessId, componentId, context, z2);
                }
            }
        }
    }
}
