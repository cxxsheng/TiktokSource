package com.ss.android.ugc.aweme.pad_impl.feed;

import X.C1BKW;
import X.C1BKX;
import X.C1BNB;
import X.C1BNM;
import X.C1BQV;
import X.C1FFA;
import X.C1FFB;
import X.C1FFC;
import X.C1FJM;
import X.C2250271Cve;
import X.C2307771FEu;
import X.C2307811FEy;
import X.C2384211IEu;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.pad.topic.PadTabBubbleTimeManager;
import com.ss.android.ugc.aweme.pad.topic.PadTabRedPointTimeManager;
import com.ss.android.ugc.aweme.pad.topic.PadTopicTabDataManager;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes47.dex */
public final class PadHomeTab extends C1BQV implements C1FJM, C1BNB {
    public PadTabRedPointTimeManager c;
    public PadTabBubbleTimeManager d;
    public C2307811FEy e;
    public final Lazy f;

    @Override // X.C1FJM
    public final String LJJIJIIJIL(int i, String str) {
        return null;
    }

    @Override // X.C1BQV
    public final boolean LJJJJLI() {
        return true;
    }

    @Override // X.C1FJM
    public final void j4() {
    }

    @Override // X.C1FJM
    public final String LJJIII() {
        return title();
    }

    @Override // X.C1BQV, X.C1BN7
    public final int LJJIJ() {
        return Intrinsics.areEqual(tabId(), "homepage_pad_cinema") ? 1 : 0;
    }

    @Override // X.C1BQV
    public final void LJJJJZ() {
        super.LJJJJZ();
        C2250271Cve.LIZIZ.LJIJJ(this.a);
    }

    @Override // X.C1BQV
    public final boolean LJJJIL() {
        if (Intrinsics.areEqual("homepage_pad_cinema", tabId())) {
            return false;
        }
        return super.LJJJIL();
    }

    public final C1FFA LJJLI() {
        Object objLJIJJ = C2250271Cve.LIZIZ.LJIJJ(this.a);
        if (objLJIJJ instanceof C1FFA) {
            return (C1FFA) objLJIJJ;
        }
        return null;
    }

    @Override // X.C1BQV, X.C1BN7
    public final Fragment fragment() {
        C1FFB c1ffbLJJLIIIIJ = LJJLIIIIJ(tabId());
        if (c1ffbLJJLIIIIJ != null) {
            return c1ffbLJJLIIIIJ.fragment();
        }
        C1FFC c1ffc = C1FFC.LIZIZ;
        String str = this.a.LJ;
        Intrinsics.checkNotNull(str);
        C1BNM c1bnm = this.a;
        Fragment fragmentLJ = c1ffc.LJ(str, c1bnm.LJI, c1bnm.LIZLLL, LJJLI());
        if (fragmentLJ == null) {
            return super.fragment();
        }
        return fragmentLJ;
    }

    @Override // X.C1BQV, X.C1BN7
    public final String title() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tabContext=");
        sb.append(this.a);
        ALog.i("PadHomeTab", StringBuilderCache.release(sb));
        String str = this.a.LJFF;
        if (str != null) {
            return str;
        }
        return "";
    }

    @Override // X.C1BQV, X.C1BN7
    public final boolean isDarkMode() {
        if (TiktokSkinHelper.isNightMode()) {
            return true;
        }
        if (!Intrinsics.areEqual(tabId(), "homepage_pad_cinema") && !Intrinsics.areEqual(tabId(), "homepage_mediumvideo")) {
            C1FFA c1ffaLJJLI = LJJLI();
            if (c1ffaLJJLI == null || !Intrinsics.areEqual(c1ffaLJJLI.LIZ(), Boolean.TRUE)) {
                return true;
            }
            return false;
        }
        C1FFA c1ffaLJJLI2 = LJJLI();
        if (c1ffaLJJLI2 != null) {
            c1ffaLJJLI2.LJIIIIZZ(Boolean.TRUE);
        }
        return false;
    }

    @Override // X.C1BQV, X.C1BN7
    public final Integer LIZIZ() {
        LinkedList<C2307771FEu> linkedListLJI;
        C2307771FEu c2307771FEuPeek;
        String strLJ;
        C2307811FEy c2307811FEy = this.e;
        Integer numValueOf = null;
        if (c2307811FEy != null) {
            ALog.i("PadTabLottieTimeManager", "tabId: " + c2307811FEy.LIZJ + ", curTime: " + c2307811FEy.LIZJ() + " getIndicatorColor, isShowing: " + c2307811FEy.LJI + ", lottieConfigs: " + c2307811FEy.LJI());
            if (c2307811FEy.LJI && (linkedListLJI = c2307811FEy.LJI()) != null && (c2307771FEuPeek = linkedListLJI.peek()) != null && (strLJ = c2307771FEuPeek.LJ()) != null) {
                try {
                    ALog.i("PadTabLottieTimeManager", "tabId: " + c2307811FEy.LIZJ + ", getIndicatorColor: " + strLJ);
                    numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLJ));
                    return numValueOf;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad1.top6.pad44", "gind1col", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("PadTabLottieTimeManager", "tabId: " + c2307811FEy.LIZJ + ", parse indicator color fail, error msg: " + e.getMessage());
                }
            }
        }
        return numValueOf;
    }

    public final C1FFB LJJLIIIIJ(String str) {
        return (C1FFB) ((Map) this.f.getValue()).get(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadHomeTab(C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(tabContext, 939));
    }

    @Override // X.C1BQV
    public final void LJJJLL(Bundle bundle) {
        PadTabRedPointTimeManager padTabRedPointTimeManager = this.c;
        if (padTabRedPointTimeManager != null) {
            padTabRedPointTimeManager.LIZ();
        }
        PadTabBubbleTimeManager padTabBubbleTimeManager = this.d;
        if (padTabBubbleTimeManager != null) {
            padTabBubbleTimeManager.LIZ();
        }
        C2307811FEy c2307811FEy = this.e;
        if (c2307811FEy != null) {
            c2307811FEy.LIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0081  */
    @Override // X.C1BQV, X.C1BN7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.os.Bundle r6) {
        /*
            r5 = this;
            X.1FFA r3 = r5.LJJLI()
            com.ss.android.ugc.aweme.pad.topic.PadTabRedPointTimeManager r1 = new com.ss.android.ugc.aweme.pad.topic.PadTabRedPointTimeManager
            java.lang.String r0 = r5.tabId()
            r1.<init>(r0, r3)
            r5.c = r1
            com.ss.android.ugc.aweme.pad.topic.PadTabBubbleTimeManager r1 = new com.ss.android.ugc.aweme.pad.topic.PadTabBubbleTimeManager
            java.lang.String r0 = r5.tabId()
            r1.<init>(r0, r3)
            r5.d = r1
            X.1FEy r2 = new X.1FEy
            java.lang.String r1 = r5.tabId()
            java.lang.String r0 = r5.title()
            r2.<init>(r3, r1, r0)
            r5.e = r2
            com.ss.android.ugc.aweme.pad.topic.PadTabRedPointTimeManager r0 = r5.c
            if (r0 == 0) goto L30
            r0.LIZIZ()
        L30:
            com.ss.android.ugc.aweme.pad.topic.PadTabBubbleTimeManager r0 = r5.d
            if (r0 == 0) goto L37
            r0.LIZIZ()
        L37:
            X.1FEy r0 = r5.e
            if (r0 == 0) goto L3e
            r0.LIZIZ()
        L3e:
            X.1FFC r0 = X.C1FFC.LIZIZ
            java.util.HashMap r1 = r0.LIZLLL()
            r4 = 1
            if (r1 == 0) goto L95
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto Lc7
            java.util.Set r0 = r1.entrySet()
            java.util.Iterator r3 = r0.iterator()
        L55:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lc7
            java.lang.Object r2 = r3.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            kotlin.jvm.internal.ALambdaS526S0200000_1 r1 = new kotlin.jvm.internal.ALambdaS526S0200000_1
            r0 = 45
            r1.<init>(r2, r5, r0)
            java.lang.Object r0 = com.im.infra.utils.IMExtKt.LJIL(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L55
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L55
            r0 = 1
        L77:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            boolean r0 = r1.booleanValue()
            if (r0 == 0) goto L95
            r1.booleanValue()
            X.1FFA r0 = r5.LJJLI()
            if (r0 == 0) goto L95
            java.lang.String r1 = r0.LJFF()
            if (r1 == 0) goto L95
            X.1FFC r0 = X.C1FFC.LIZIZ
            r0.LIZJ(r1)
        L95:
            java.lang.String r1 = "homepage_mediumvideo"
            java.lang.String r0 = r5.tabId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Lad
            java.lang.String r1 = "homepage_mediumvideo_feed"
            java.lang.String r0 = r5.tabId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lbc
        Lad:
            X.1IEu r1 = X.C2384211IEu.LIZIZ
            X.1FFA r0 = r5.LJJLI()
            if (r0 == 0) goto Lbd
            int r4 = r0.LJ()
        Lb9:
            r1.LJIILL(r4)
        Lbc:
            return
        Lbd:
            com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate r0 = com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate.INSTANCE
            boolean r0 = r0.isPad()
            if (r0 != 0) goto Lb9
            r4 = 0
            goto Lb9
        Lc7:
            r0 = 0
            goto L77
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.feed.PadHomeTab.LIZ(android.os.Bundle):void");
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJIILIIL(String exitType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(exitType, "exitType");
        C1BKX.LIZJ(params, exitType);
        C1FFB c1ffbLJJLIIIIJ = LJJLIIIIJ(tabId());
        if (c1ffbLJJLIIIIJ != null) {
            c1ffbLJJLIIIIJ.LJIILIIL(exitType, params);
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJJ(Bundle bundle, String exitType) {
        Intrinsics.checkNotNullParameter(exitType, "exitType");
        C1FFB c1ffbLJJLIIIIJ = LJJLIIIIJ(tabId());
        if (c1ffbLJJLIIIIJ != null) {
            c1ffbLJJLIIIIJ.LJII(exitType);
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final Map<String, String> LJLL(MainPageMobEvent event, C1BKW publicMobParams) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TuplesKt.to("tab_name", tabId());
        return linkedHashMap;
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJI(Bundle bundle, String enterType) {
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        PadTabRedPointTimeManager padTabRedPointTimeManager = this.c;
        if (padTabRedPointTimeManager != null) {
            padTabRedPointTimeManager.LJFF();
        }
        PadTabBubbleTimeManager padTabBubbleTimeManager = this.d;
        if (padTabBubbleTimeManager != null) {
            padTabBubbleTimeManager.LJFF();
        }
        C2307811FEy c2307811FEy = this.e;
        if (c2307811FEy != null) {
            c2307811FEy.LJFF();
        }
        if (bundle != null) {
            C1FFC c1ffc = C1FFC.LIZIZ;
            String strTabId = tabId();
            String string = bundle.getString("enter_from", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c1ffc.LJI(strTabId, string);
        }
        C1FFB c1ffbLJJLIIIIJ = LJJLIIIIJ(tabId());
        if (c1ffbLJJLIIIIJ != null) {
            c1ffbLJJLIIIIJ.LJI(bundle, enterType);
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LLLILZLLLI(String refreshType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        TypeIntrinsics.asMutableMap(params);
        if (!params.containsKey("tab_name")) {
            params.put("tab_name", tabId());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_homepage_pad_tab", (Map<String, String>) params, "com.ss.android.ugc.aweme.pad_impl.feed.PadHomeTab", "com.ss.android.ugc.aweme.pad_impl.feed.PadHomeTab", "onRefreshMob", "(Ljava/util/Map;Ljava/lang/String;)V", "0");
        C2384211IEu.LIZIZ.LJIIIIZZ(this.a.LIZIZ, tabId(), refreshType, params);
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LIZLLL(String enterType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        PadTabRedPointTimeManager padTabRedPointTimeManager = this.c;
        if (padTabRedPointTimeManager != null) {
            padTabRedPointTimeManager.LJFF();
        }
        PadTabBubbleTimeManager padTabBubbleTimeManager = this.d;
        if (padTabBubbleTimeManager != null) {
            padTabBubbleTimeManager.LJFF();
        }
        C2307811FEy c2307811FEy = this.e;
        if (c2307811FEy != null) {
            c2307811FEy.LJFF();
        }
        TypeIntrinsics.asMutableMap(params);
        if (!params.containsKey("tab_name")) {
            params.put("tab_name", tabId());
        }
        C1FFC c1ffc = C1FFC.LIZIZ;
        String strTabId = tabId();
        String str = (String) params.get("enter_from");
        if (str == null) {
            str = "";
        }
        c1ffc.LJI(strTabId, str);
        C1FFB c1ffbLJJLIIIIJ = LJJLIIIIJ(tabId());
        if (c1ffbLJJLIIIIJ != null) {
            c1ffbLJJLIIIIJ.LIZLLL(enterType, params);
        }
    }

    @Override // X.InterfaceC2308071FFy
    public final void LJIIIZ(int i, Throwable th, String str, boolean z) {
        String message;
        C2307811FEy c2307811FEy;
        C2307771FEu c2307771FEuPeek;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMaterialLoadFinished, materialType: ");
        sb.append(i);
        sb.append(", success: ");
        sb.append(z);
        sb.append(", url: ");
        sb.append(str);
        sb.append(", throwable: ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        ALog.i("PadHomeTab", StringBuilderCache.release(sb));
        if (z && (c2307811FEy = this.e) != null) {
            c2307811FEy.LJI = true;
            long jLIZJ = c2307811FEy.LIZJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tabId: ");
            sb2.append(c2307811FEy.LIZJ);
            sb2.append(", curTime: ");
            sb2.append(jLIZJ);
            sb2.append(" showLottieSuccess, lottieConfigs: ");
            sb2.append(c2307811FEy.LJI());
            ALog.i("PadTabLottieTimeManager", StringBuilderCache.release(sb2));
            LinkedList<C2307771FEu> linkedListLJI = c2307811FEy.LJI();
            if (linkedListLJI != null && (c2307771FEuPeek = linkedListLJI.peek()) != null && jLIZJ >= c2307771FEuPeek.LJIIJ()) {
                Lazy lazy = PadTopicTabDataManager.LIZ;
                String tabId = c2307811FEy.LIZJ;
                String strLIZLLL = c2307771FEuPeek.LIZLLL();
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(tabId);
                sb3.append('_');
                sb3.append(strLIZLLL);
                sb3.append("_key_lottie_show_times");
                String strRelease = StringBuilderCache.release(sb3);
                PadTopicTabDataManager.LIZ().storeInt(strRelease, PadTopicTabDataManager.LIZ().getInt(strRelease, 0) + 1);
            }
        }
    }
}
