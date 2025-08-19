package com.ss.android.ugc.aweme.homepage.pizza;

import X.C1790480waJ;
import X.C1790680wad;
import X.C1791160wbP;
import X.C1791600wc7;
import X.C1791610wc8;
import X.C1919320zw7;
import X.C1BUJ;
import X.C1BXY;
import X.C1BYD;
import X.C1BYF;
import X.C20199513u2;
import X.C2210661BXh;
import X.C2210671BXi;
import X.C2254751D6w;
import X.C561620Ltd;
import X.InterfaceC1790950wb4;
import X.InterfaceC1791130wbM;
import X.InterfaceC2210721BXn;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IHomePizzaAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.experiment.HomeBubbleConsumeNew;
import com.ss.android.ugc.aweme.homepage.experiment.HpTabPerfOptConfig;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.pizza.HomeBubblePzConsumeManager;
import com.ss.android.ugc.aweme.homepage.pizza.HomeDotStrategyEnable;
import com.ss.android.ugc.aweme.homepage.pizza.HomeTabPzAbility;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS30S2200000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes42.dex */
public final class HomeTabPzAbility implements C1BXY {
    public final ConcurrentHashMap<String, C1BYD> a = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, InterfaceC1790950wb4> b = new ConcurrentHashMap<>();
    public InterfaceC1790950wb4 c;
    public HomeBubblePzConsumeManager d;

    @Override // X.C1BXY
    public final void CU0() {
    }

    @Override // X.C1BXY
    public final boolean gP() {
        InterfaceC1791130wbM engine;
        C561620Ltd listener = C561620Ltd.LIZ;
        Intrinsics.checkNotNullParameter(listener, "listener");
        IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
        if (homePizzaAbility != null && (engine = homePizzaAbility.getEngine()) != null) {
            return engine.LIZIZ();
        }
        return true;
    }

    @Override // X.C1BXY
    public final void dN0(String str) {
        HomeBubblePzConsumeManager homeBubblePzConsumeManager = this.d;
        if (homeBubblePzConsumeManager != null) {
            if (str == null) {
                str = "";
            }
            homeBubblePzConsumeManager.LIZIZ.put(str, null);
        }
    }

    @Override // X.C1BXY
    public final void LLFFF(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Lazy lazy = HomeBubbleConsumeNew.LIZ;
        if (((Boolean) HomeBubbleConsumeNew.LIZ.getValue()).booleanValue()) {
            this.d = new HomeBubblePzConsumeManager(activity);
        }
    }

    @Override // X.C1BXY
    public final String U5(C20199513u2 c20199513u2) {
        String strU5;
        IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
        if (homePizzaAbility == null || (strU5 = homePizzaAbility.U5(c20199513u2)) == null) {
            return "";
        }
        return strU5;
    }

    @Override // X.C1BXY
    public final void F90(String str) {
        boolean z;
        IHomePizzaAbility homePizzaAbility;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C1BUJ.LIZIZ.LIZIZ("Lottie", "hideLottie empty tabId", new Throwable());
            return;
        }
        InterfaceC1790950wb4 interfaceC1790950wb4 = this.b.get(str);
        if (interfaceC1790950wb4 != null) {
            EzHomePage ezHomePage = EzHomePage.INSTANCE;
            IHomePizzaAbility homePizzaAbility2 = ezHomePage.getHomePizzaAbility();
            if (homePizzaAbility2 != null && homePizzaAbility2.z9(interfaceC1790950wb4) && (homePizzaAbility = ezHomePage.getHomePizzaAbility()) != null) {
                homePizzaAbility.Q4(interfaceC1790950wb4);
            }
            this.b.remove(str);
            return;
        }
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideLottie before verify.tabid:");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        if (HpHomeLogPerformanceOptExp.LIZ()) {
            return;
        }
        c1buj.getClass();
        PLog.LIZJ("Lottie", strRelease);
    }

    @Override // X.C1BXY
    public final void a20(Function1<? super C2210671BXi, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        final C2210671BXi c2210671BXi = new C2210671BXi();
        block.invoke(c2210671BXi);
        if (!C2254751D6w.LIZIZ.LIZIZ()) {
            InterfaceC2210721BXn interfaceC2210721BXn = c2210671BXi.LIZIZ;
            if (interfaceC2210721BXn != null) {
                C2210661BXh.LIZ(interfaceC2210721BXn, C1791610wc8.LIZJ("pizza not enable"), null, null);
                return;
            }
            return;
        }
        IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
        if (homePizzaAbility == null) {
            InterfaceC2210721BXn interfaceC2210721BXn2 = c2210671BXi.LIZIZ;
            if (interfaceC2210721BXn2 != null) {
                C2210661BXh.LIZ(interfaceC2210721BXn2, C1791610wc8.LIZJ("HomePizzaAbility is null"), null, null);
                return;
            }
            return;
        }
        homePizzaAbility.ay0().submit(new Runnable() { // from class: X.1BXf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                C2210601BXb c2210601BXb;
                C1BYD c1bydLIZ;
                boolean z;
                InterfaceC1790950wb4 interfaceC1790950wb4Hd;
                C1791600wc7 c1791600wc7LIZJ;
                C2210631BXe c2210631BXe = c2210671BXi.LIZ;
                HomeTabPzAbility homeTabPzAbility = this;
                String str = c2210631BXe.LIZ;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabId");
                    str = null;
                }
                String componentId = c2210631BXe.LIZIZ;
                if (componentId == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("componentId");
                    componentId = null;
                }
                List<String> showLocs = c2210631BXe.LIZJ;
                if (showLocs == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("locs");
                    showLocs = null;
                }
                String str2 = c2210631BXe.LIZLLL;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("badgeType");
                    str2 = null;
                }
                List<C1790480waJ> list = c2210631BXe.LJ;
                AbstractC1790870waw abstractC1790870waw = c2210631BXe.LJFF;
                homeTabPzAbility.getClass();
                if (!C2254751D6w.LIZIZ.LIZIZ()) {
                    c2210601BXb = new C2210601BXb(C1791610wc8.LIZJ("Pizza not enable"), null, null);
                } else if (TextUtils.isEmpty(str)) {
                    C1BUJ.LIZIZ.LIZIZ("Dot", "verifyBadgeV2 empty tabId", new Throwable());
                    c2210601BXb = new C2210601BXb(C1791610wc8.LIZ("tabId is null"), null, null);
                } else {
                    try {
                        c1bydLIZ = homeTabPzAbility.LIZ(str, componentId, str2, showLocs);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.piz1.hom19", "verifyBadgeV2", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (c1bydLIZ != null) {
                        c2210601BXb = new C2210601BXb(C1791600wc7.LIZJ.LIZIZ(c1bydLIZ.LIZ), null, c1bydLIZ.LIZ);
                    } else {
                        C1791160wbP c1791160wbP = new C1791160wbP();
                        Intrinsics.checkNotNullParameter(componentId, "componentId");
                        c1791160wbP.LIZ = componentId;
                        Intrinsics.checkNotNullParameter(showLocs, "showLocs");
                        c1791160wbP.LIZIZ = showLocs;
                        c1791160wbP.LIZJ = HomeDotStrategyEnable.LIZ();
                        if (!HomeDotStrategyEnable.LIZ()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c1791160wbP.LJFF = z;
                        c1791160wbP.LIZLLL = true;
                        c1791160wbP.LJI = list;
                        c1791160wbP.LJIIIIZZ = abstractC1790870waw;
                        c1791160wbP.LJIIIZ = "badge";
                        C1790680wad c1790680wadLIZ = c1791160wbP.LIZ();
                        EzHomePage ezHomePage = EzHomePage.INSTANCE;
                        IHomePizzaAbility homePizzaAbility2 = ezHomePage.getHomePizzaAbility();
                        if (homePizzaAbility2 != null && (interfaceC1790950wb4Hd = homePizzaAbility2.hd(c1790680wadLIZ)) != null) {
                            IHomePizzaAbility homePizzaAbility3 = ezHomePage.getHomePizzaAbility();
                            if (homePizzaAbility3 == null || (c1791600wc7LIZJ = homePizzaAbility3.Zx(interfaceC1790950wb4Hd)) == null) {
                                c1791600wc7LIZJ = C1791610wc8.LIZJ("");
                            }
                            c2210601BXb = new C2210601BXb(c1791600wc7LIZJ, interfaceC1790950wb4Hd, null);
                        } else {
                            Result.m1866constructorimpl(null);
                            objCreateFailure = null;
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                C1BUJ c1buj = C1BUJ.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("verifyBadge exception:");
                                sb.append(thM1869exceptionOrNullimpl);
                                c1buj.LIZ("Dot", StringBuilderCache.release(sb));
                            }
                            c2210601BXb = new C2210601BXb(C1791610wc8.LIZJ(""), null, null);
                        }
                    }
                }
                final C1791600wc7 c1791600wc7 = c2210601BXb.LIZ;
                final InterfaceC1790950wb4 interfaceC1790950wb4 = c2210601BXb.LIZIZ;
                final InterfaceC1790950wb4 interfaceC1790950wb42 = c2210601BXb.LIZJ;
                final C2210671BXi c2210671BXi2 = c2210671BXi;
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BXg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC2210721BXn interfaceC2210721BXn3 = c2210671BXi2.LIZIZ;
                        if (interfaceC2210721BXn3 != null) {
                            C2210661BXh.LIZ(interfaceC2210721BXn3, c1791600wc7, interfaceC1790950wb4, interfaceC1790950wb42);
                        }
                    }
                });
            }
        });
    }

    @Override // X.C1BXY
    public final void jk0(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C1BUJ.LIZIZ.LIZIZ("Lottie", "consumeLottie empty tabId", new Throwable());
            return;
        }
        InterfaceC1790950wb4 interfaceC1790950wb4 = this.b.get(str);
        if (interfaceC1790950wb4 != null) {
            IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
            if (homePizzaAbility != null) {
                homePizzaAbility.M7(interfaceC1790950wb4);
                return;
            }
            return;
        }
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("consumeLottie before verify.tabid:");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        if (HpHomeLogPerformanceOptExp.LIZ()) {
            return;
        }
        c1buj.getClass();
        PLog.LIZJ("Lottie", strRelease);
    }

    @Override // X.C1BXY
    public final InterfaceC1790950wb4 Hd1(String str, String badgeType) {
        String str2;
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        if (!C2254751D6w.LIZIZ.LIZIZ()) {
            return null;
        }
        if (!TextUtils.isEmpty(badgeType)) {
            C1BYD c1byd = this.a.get(str);
            if (c1byd != null) {
                str2 = c1byd.LIZIZ;
            } else {
                str2 = null;
            }
            if (!Intrinsics.areEqual(badgeType, str2)) {
                return null;
            }
        }
        C1BYD c1byd2 = this.a.get(str);
        if (c1byd2 == null) {
            return null;
        }
        return c1byd2.LIZ;
    }

    @Override // X.C1BXY
    public final String Ho0(int i, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pz_other_");
                    sb.append(id);
                    return StringBuilderCache.release(sb);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(id);
                sb2.append("_tab_lottie");
                return StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("pz_bubble_");
            sb3.append(id);
            return StringBuilderCache.release(sb3);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("pz_badge_");
        sb4.append(id);
        return StringBuilderCache.release(sb4);
    }

    @Override // X.C1BXY
    public final void AG(String str, String str2) {
        IHomePizzaAbility homePizzaAbility;
        if (!C2254751D6w.LIZIZ.LIZIZ()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            C1BUJ.LIZIZ.LIZIZ("Dot", "hideBadge empty tabId", new Throwable());
            return;
        }
        C1BYD c1byd = this.a.get(str);
        if (c1byd != null) {
            if (!TextUtils.isEmpty(str2) && !Intrinsics.areEqual(str2, c1byd.LIZIZ)) {
                C1BUJ c1buj = C1BUJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hideBadge not match type:");
                sb.append(str2);
                sb.append(". ");
                sb.append(c1byd.LIZ.state());
                sb.append(".tabid:");
                sb.append(str);
                sb.append("\tcomponent:");
                sb.append(c1byd.LIZ.id());
                String strRelease = StringBuilderCache.release(sb);
                if (!HpHomeLogPerformanceOptExp.LIZ()) {
                    c1buj.getClass();
                    PLog.LJFF("Dot", strRelease);
                    return;
                }
                return;
            }
            EzHomePage ezHomePage = EzHomePage.INSTANCE;
            IHomePizzaAbility homePizzaAbility2 = ezHomePage.getHomePizzaAbility();
            if (homePizzaAbility2 != null && homePizzaAbility2.z9(c1byd.LIZ) && (homePizzaAbility = ezHomePage.getHomePizzaAbility()) != null) {
                homePizzaAbility.Q4(c1byd.LIZ);
            }
            TypeIntrinsics.asMutableMap(this.a).remove(str);
            return;
        }
        C1BUJ c1buj2 = C1BUJ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("hideBadge before verify.tabid:");
        sb2.append(str);
        sb2.append("\tcomponent:");
        sb2.append((String) null);
        String strRelease2 = StringBuilderCache.release(sb2);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c1buj2.getClass();
            PLog.LIZJ("Dot", strRelease2);
        }
    }

    @Override // X.C1BXY
    public final void Er(String str, String str2) {
        if (!C2254751D6w.LIZIZ.LIZIZ()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            C1BUJ.LIZIZ.LIZIZ("Dot", "consumeBadge empty tabId", new Throwable());
            return;
        }
        C1BYD c1byd = this.a.get(str);
        if (c1byd != null) {
            if (!TextUtils.isEmpty(str2) && !Intrinsics.areEqual(str2, c1byd.LIZIZ)) {
                C1BUJ c1buj = C1BUJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("consumeBadge not match type:");
                sb.append(str2);
                sb.append(". ");
                sb.append(c1byd.LIZ.state());
                sb.append(".tabid:");
                sb.append(str);
                sb.append("\tcomponent:");
                sb.append(c1byd.LIZ.id());
                String strRelease = StringBuilderCache.release(sb);
                if (!HpHomeLogPerformanceOptExp.LIZ()) {
                    c1buj.getClass();
                    PLog.LJFF("Dot", strRelease);
                    return;
                }
                return;
            }
            IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
            if (homePizzaAbility != null) {
                homePizzaAbility.M7(c1byd.LIZ);
                return;
            }
            return;
        }
        C1BUJ c1buj2 = C1BUJ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("consumeBadge before verify.tabid:");
        sb2.append(str);
        sb2.append("\tcomponent:");
        sb2.append((String) null);
        String strRelease2 = StringBuilderCache.release(sb2);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c1buj2.getClass();
            PLog.LIZJ("Dot", strRelease2);
        }
    }

    @Override // X.C1BXY
    public final boolean Hz0(String str, String componentId, List<String> locs) {
        String str2;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(locs, "locs");
        Pair<Boolean, InterfaceC1790950wb4> pairLJ = LJ(str, componentId, locs);
        boolean zBooleanValue = pairLJ.getFirst().booleanValue();
        InterfaceC1790950wb4 second = pairLJ.getSecond();
        if (zBooleanValue && second != null) {
            ConcurrentHashMap<String, InterfaceC1790950wb4> concurrentHashMap = this.b;
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            if (concurrentHashMap.get(str2) != null) {
                F90(str);
            }
            ConcurrentHashMap<String, InterfaceC1790950wb4> concurrentHashMap2 = this.b;
            if (str == null) {
                str = "";
            }
            concurrentHashMap2.put(str, second);
        }
        return zBooleanValue;
    }

    public final InterfaceC1790950wb4 LIZIZ(String str, String str2, List<String> list) {
        List<String> listLJII;
        InterfaceC1790950wb4 interfaceC1790950wb4 = this.b.get(str);
        if (interfaceC1790950wb4 == null || !Intrinsics.areEqual(interfaceC1790950wb4.id(), str2) || (listLJII = interfaceC1790950wb4.LJII()) == null || !listLJII.equals(list)) {
            return null;
        }
        return interfaceC1790950wb4;
    }

    @Override // X.C1BXY
    public final void A80(boolean z, InterfaceC1790950wb4 interfaceC1790950wb4, String str) {
        if (interfaceC1790950wb4 == null || !C2254751D6w.LIZIZ.LIZIZ()) {
            return;
        }
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideBubble. tabId:");
        sb.append(str);
        sb.append("\tcomponentId:");
        sb.append(interfaceC1790950wb4.id());
        sb.append("\tblocked:");
        sb.append(z);
        sb.append("\tisBlockedComponent:");
        sb.append(Intrinsics.areEqual(interfaceC1790950wb4, this.c));
        c1buj.LIZLLL("Bubble", StringBuilderCache.release(sb));
        if (z || !Intrinsics.areEqual(interfaceC1790950wb4, this.c)) {
            IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
            if (homePizzaAbility != null) {
                homePizzaAbility.z9(interfaceC1790950wb4);
            }
            if (z) {
                return;
            }
        }
        this.c = null;
    }

    @Override // X.C1BXY
    public final void M00(String str, String componentId, List<String> locs) {
        boolean z;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(locs, "locs");
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C1BUJ.LIZIZ.LIZIZ("Lottie", "showLottie empty tabId", new Throwable());
            return;
        }
        InterfaceC1790950wb4 interfaceC1790950wb4LIZIZ = LIZIZ(str, componentId, locs);
        if (interfaceC1790950wb4LIZIZ != null) {
            IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
            if (homePizzaAbility != null) {
                homePizzaAbility.ka(interfaceC1790950wb4LIZIZ);
                return;
            }
            return;
        }
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showLottie before verify.tabid:");
        sb.append(str);
        sb.append("\tcomponentId:");
        sb.append(componentId);
        sb.append("\tlocs:");
        sb.append(locs);
        c1buj.LIZ("Lottie", StringBuilderCache.release(sb));
    }

    @Override // X.C1BXY
    public final void An0(boolean z, InterfaceC1790950wb4 interfaceC1790950wb4, String str) {
        InterfaceC1790950wb4 interfaceC1790950wb42;
        if (interfaceC1790950wb4 == null || !C2254751D6w.LIZIZ.LIZIZ()) {
            return;
        }
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showBubble. tabId:");
        sb.append(str);
        sb.append("\tcomponentId:");
        sb.append(interfaceC1790950wb4.id());
        sb.append("\tblocked:");
        sb.append(z);
        sb.append("\tisBlockedComponent:");
        sb.append(Intrinsics.areEqual(interfaceC1790950wb4, this.c));
        c1buj.LIZLLL("Bubble", StringBuilderCache.release(sb));
        if (z || !Intrinsics.areEqual(interfaceC1790950wb4, this.c)) {
            IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
            if (homePizzaAbility != null) {
                homePizzaAbility.ka(interfaceC1790950wb4);
            }
            final HomeBubblePzConsumeManager homeBubblePzConsumeManager = this.d;
            if (homeBubblePzConsumeManager != null) {
                if (str == null) {
                    str = "";
                }
                if (!homeBubblePzConsumeManager.LIZJ) {
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BY4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            HomeBubblePzConsumeManager homeBubblePzConsumeManager2 = homeBubblePzConsumeManager;
                            if (!homeBubblePzConsumeManager2.LIZJ) {
                                homeBubblePzConsumeManager2.LIZJ = true;
                                if (!homeBubblePzConsumeManager2.LIZ.isFinishing() || !homeBubblePzConsumeManager2.LIZ.isDestroyed()) {
                                    C0M1D.LIZ(homeBubblePzConsumeManager2.LIZ).x7((InterfaceC2209471BSs) homeBubblePzConsumeManager2.LIZLLL.getValue());
                                    C565630M0g c565630M0g = AbstractC21647719h2.w;
                                    FragmentActivity fragmentActivity = homeBubblePzConsumeManager2.LIZ;
                                    c565630M0g.getClass();
                                    C565630M0g.LIZ(fragmentActivity).Dl1(homeBubblePzConsumeManager2.LIZ, (Observer) homeBubblePzConsumeManager2.LJ.getValue());
                                    InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
                                    if (homeSideBarAbility != null) {
                                        homeSideBarAbility.LJLJJLL((C1BYH) homeBubblePzConsumeManager2.LJFF.getValue());
                                    }
                                }
                            }
                        }
                    });
                }
                C1BYF c1byf = (C1BYF) ((LinkedHashMap) homeBubblePzConsumeManager.LIZIZ).get(str);
                if (c1byf != null) {
                    interfaceC1790950wb42 = c1byf.LIZ;
                } else {
                    interfaceC1790950wb42 = null;
                }
                if (!Intrinsics.areEqual(interfaceC1790950wb42, interfaceC1790950wb4)) {
                    homeBubblePzConsumeManager.LIZIZ.put(str, new C1BYF(interfaceC1790950wb4, SystemClock.elapsedRealtime()));
                } else {
                    C1BYF c1byf2 = (C1BYF) ((LinkedHashMap) homeBubblePzConsumeManager.LIZIZ).get(str);
                    if (c1byf2 != null) {
                        c1byf2.LIZIZ = SystemClock.elapsedRealtime();
                    }
                }
            }
            if (z) {
                this.c = interfaceC1790950wb4;
            }
        }
    }

    public final Pair<Boolean, InterfaceC1790950wb4> LJ(String str, String componentId, List<String> showLocs) {
        boolean z;
        Object objCreateFailure;
        InterfaceC1790950wb4 interfaceC1790950wb4LIZIZ;
        InterfaceC1790950wb4 interfaceC1790950wb4Hd;
        IHomePizzaAbility homePizzaAbility;
        C1791600wc7 c1791600wc7Zx;
        boolean z2 = false;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C1BUJ.LIZIZ.LIZIZ("Lottie", "verifyLottie empty tabId", new Throwable());
            return new Pair<>(Boolean.FALSE, null);
        }
        try {
            interfaceC1790950wb4LIZIZ = LIZIZ(str, componentId, showLocs);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.piz1.hom19", "rea1verlot", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (interfaceC1790950wb4LIZIZ != null) {
            return new Pair<>(Boolean.valueOf(interfaceC1790950wb4LIZIZ.LIZ()), null);
        }
        C1791160wbP c1791160wbP = new C1791160wbP();
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        c1791160wbP.LIZ = componentId;
        Intrinsics.checkNotNullParameter(showLocs, "showLocs");
        c1791160wbP.LIZIZ = showLocs;
        c1791160wbP.LIZJ = true;
        c1791160wbP.LJFF = false;
        c1791160wbP.LIZLLL = true;
        C1790680wad c1790680wadLIZ = c1791160wbP.LIZ();
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        IHomePizzaAbility homePizzaAbility2 = ezHomePage.getHomePizzaAbility();
        if (homePizzaAbility2 != null && (interfaceC1790950wb4Hd = homePizzaAbility2.hd(c1790680wadLIZ)) != null) {
            IHomePizzaAbility homePizzaAbility3 = ezHomePage.getHomePizzaAbility();
            if (homePizzaAbility3 != null && (c1791600wc7Zx = homePizzaAbility3.Zx(interfaceC1790950wb4Hd)) != null && !c1791600wc7Zx.LJ()) {
                z2 = true;
            }
            boolean z3 = !z2;
            if (z3 && (homePizzaAbility = ezHomePage.getHomePizzaAbility()) != null) {
                homePizzaAbility.fd(interfaceC1790950wb4Hd);
            }
            C1BUJ c1buj = C1BUJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("verifyLottie result:");
            sb.append(z3);
            sb.append(". tabid:");
            sb.append(str);
            sb.append(", componentId:");
            sb.append(componentId);
            sb.append(", locs:");
            sb.append(showLocs);
            String strRelease = StringBuilderCache.release(sb);
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c1buj.getClass();
                PLog.LJFF("Lottie", strRelease);
            }
            return new Pair<>(Boolean.valueOf(z3), interfaceC1790950wb4Hd);
        }
        Result.m1866constructorimpl(null);
        objCreateFailure = null;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1BUJ c1buj2 = C1BUJ.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("verifyLottie exception:");
            sb2.append(thM1869exceptionOrNullimpl);
            c1buj2.LIZ("Lottie", StringBuilderCache.release(sb2));
        }
        return new Pair<>(Boolean.TRUE, null);
    }

    @Override // X.C1BXY
    public final void Tg0(boolean z, InterfaceC1790950wb4 interfaceC1790950wb4, String str) {
        InterfaceC1790950wb4 interfaceC1790950wb42;
        if (interfaceC1790950wb4 == null || !C2254751D6w.LIZIZ.LIZIZ()) {
            return;
        }
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("consumeBubble. tabId:");
        sb.append(str);
        sb.append("\tcomponentId:");
        sb.append(interfaceC1790950wb4.id());
        sb.append("\tblocked:");
        sb.append(z);
        sb.append("\tisBlockedComponent:");
        sb.append(Intrinsics.areEqual(interfaceC1790950wb4, this.c));
        c1buj.LIZLLL("Bubble", StringBuilderCache.release(sb));
        if (z || !Intrinsics.areEqual(interfaceC1790950wb4, this.c)) {
            IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
            if (homePizzaAbility != null) {
                homePizzaAbility.M7(interfaceC1790950wb4);
            }
            HomeBubblePzConsumeManager homeBubblePzConsumeManager = this.d;
            if (homeBubblePzConsumeManager != null) {
                if (str == null) {
                    str = "";
                }
                C1BYF c1byf = (C1BYF) ((LinkedHashMap) homeBubblePzConsumeManager.LIZIZ).get(str);
                if (c1byf != null) {
                    interfaceC1790950wb42 = c1byf.LIZ;
                } else {
                    interfaceC1790950wb42 = null;
                }
                if (Intrinsics.areEqual(interfaceC1790950wb42, interfaceC1790950wb4)) {
                    homeBubblePzConsumeManager.LIZIZ.put(str, null);
                }
            }
            if (z) {
                return;
            }
        }
        this.c = null;
    }

    public final C1BYD LIZ(String str, String str2, String str3, List list) {
        List<String> listLJII;
        C1BYD c1byd = this.a.get(str);
        if (c1byd == null || !Intrinsics.areEqual(c1byd.LIZ.id(), str2) || !Intrinsics.areEqual(c1byd.LIZIZ, str3) || (listLJII = c1byd.LIZ.LJII()) == null || !listLJII.equals(list)) {
            return null;
        }
        return c1byd;
    }

    @Override // X.C1BXY
    public final void k60(String tabId, String badgeType, C1791600wc7 result, InterfaceC1790950wb4 interfaceC1790950wb4) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.LJ() && interfaceC1790950wb4 != null) {
            IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
            if (homePizzaAbility != null) {
                homePizzaAbility.fd(interfaceC1790950wb4);
            }
            C1BYD c1byd = this.a.get(tabId);
            if (c1byd != null) {
                AG(tabId, c1byd.LIZIZ);
            }
            this.a.put(tabId, new C1BYD(interfaceC1790950wb4, badgeType));
        }
    }

    @Override // X.C1BXY
    public final void xK(final String str, final List locs, final String componentId, final Function1 callback) {
        ExecutorService executorServiceAy0;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(locs, "locs");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
        if (homePizzaAbility != null && (executorServiceAy0 = homePizzaAbility.ay0()) != null) {
            executorServiceAy0.submit(new Runnable() { // from class: X.1BY9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Pair<Boolean, InterfaceC1790950wb4> pairLJ = this.a.LJ(str, componentId, locs);
                    final boolean zBooleanValue = pairLJ.getFirst().booleanValue();
                    final InterfaceC1790950wb4 second = pairLJ.getSecond();
                    final HomeTabPzAbility homeTabPzAbility = this.a;
                    final String str2 = str;
                    final Function1<Boolean, Unit> function1 = callback;
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BYA
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (zBooleanValue && second != null) {
                                ConcurrentHashMap<String, InterfaceC1790950wb4> concurrentHashMap = homeTabPzAbility.b;
                                String str3 = str2;
                                String str4 = "";
                                if (str3 == null) {
                                    str3 = "";
                                }
                                if (concurrentHashMap.get(str3) != null) {
                                    homeTabPzAbility.F90(str2);
                                }
                                ConcurrentHashMap<String, InterfaceC1790950wb4> concurrentHashMap2 = homeTabPzAbility.b;
                                String str5 = str2;
                                if (str5 != null) {
                                    str4 = str5;
                                }
                                concurrentHashMap2.put(str4, second);
                            }
                            function1.invoke(Boolean.valueOf(zBooleanValue));
                        }
                    });
                }
            });
        }
    }

    @Override // X.C1BXY
    public final void bk(String str, String componentId, String badgeType, List locs) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(locs, "locs");
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        if (!C2254751D6w.LIZIZ.LIZIZ()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            C1BUJ.LIZIZ.LIZIZ("Dot", "showBadge empty tabId", new Throwable());
            return;
        }
        C1BYD c1bydLIZ = LIZ(str, componentId, badgeType, locs);
        if (c1bydLIZ != null) {
            IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
            if (homePizzaAbility != null) {
                homePizzaAbility.ka(c1bydLIZ.LIZ);
                return;
            }
            return;
        }
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showBadge before verify.tabid:");
        sb.append(str);
        sb.append("\tcomponentId:");
        sb.append(componentId);
        sb.append("\tlocs:");
        sb.append(locs);
        sb.append("\ttype:");
        sb.append(badgeType);
        c1buj.LIZ("Dot", StringBuilderCache.release(sb));
    }

    @Override // X.C1BXY
    public final void no0(final String str, String componentId, List<String> locs, final String badgeType, final Function1<? super C1791600wc7, Unit> callback) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(locs, "locs");
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!C2254751D6w.LIZIZ.LIZIZ()) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0wc9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    callback.invoke(C1791610wc8.LIZJ(""));
                }
            });
            return;
        }
        Pair pairLIZJ = LIZJ(str, componentId, badgeType, false, locs, null);
        final C1791600wc7 c1791600wc7 = (C1791600wc7) pairLIZJ.getFirst();
        final InterfaceC1790950wb4 interfaceC1790950wb4 = (InterfaceC1790950wb4) pairLIZJ.getSecond();
        if (C1919320zw7.LIZLLL) {
            AsyncStackHandler.postAtFrontOfQueue(ThreadUtils.getMainThreadHandler(), new Runnable() { // from class: X.1BYB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1791600wc7 c1791600wc72 = c1791600wc7;
                    InterfaceC1790950wb4 interfaceC1790950wb42 = interfaceC1790950wb4;
                    if (c1791600wc72.LJ() && interfaceC1790950wb42 != null) {
                        ConcurrentHashMap<String, C1BYD> concurrentHashMap = this.a;
                        String str2 = str;
                        String str3 = "";
                        if (str2 == null) {
                            str2 = "";
                        }
                        C1BYD c1byd = concurrentHashMap.get(str2);
                        if (c1byd != null) {
                            this.AG(str, c1byd.LIZIZ);
                        }
                        C1BYD c1byd2 = new C1BYD(interfaceC1790950wb42, badgeType);
                        ConcurrentHashMap<String, C1BYD> concurrentHashMap2 = this.a;
                        String str4 = str;
                        if (str4 != null) {
                            str3 = str4;
                        }
                        concurrentHashMap2.put(str3, c1byd2);
                    }
                    callback.invoke(c1791600wc72);
                }
            });
        } else {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BYC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1791600wc7 c1791600wc72 = c1791600wc7;
                    InterfaceC1790950wb4 interfaceC1790950wb42 = interfaceC1790950wb4;
                    if (c1791600wc72.LJ() && interfaceC1790950wb42 != null) {
                        ConcurrentHashMap<String, C1BYD> concurrentHashMap = this.a;
                        String str2 = str;
                        String str3 = "";
                        if (str2 == null) {
                            str2 = "";
                        }
                        C1BYD c1byd = concurrentHashMap.get(str2);
                        if (c1byd != null) {
                            this.AG(str, c1byd.LIZIZ);
                        }
                        C1BYD c1byd2 = new C1BYD(interfaceC1790950wb42, badgeType);
                        ConcurrentHashMap<String, C1BYD> concurrentHashMap2 = this.a;
                        String str4 = str;
                        if (str4 != null) {
                            str3 = str4;
                        }
                        concurrentHashMap2.put(str3, c1byd2);
                    }
                    callback.invoke(c1791600wc72);
                }
            });
        }
    }

    @Override // X.C1BXY
    public final C1791600wc7 wv0(String str, String componentId, String badgeType, List locs, List list) {
        String str2;
        String str3 = str;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(locs, "locs");
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        if (!C2254751D6w.LIZIZ.LIZIZ()) {
            return C1791610wc8.LIZJ("");
        }
        Pair pairLIZJ = LIZJ(str3, componentId, badgeType, false, locs, list);
        C1791600wc7 c1791600wc7 = (C1791600wc7) pairLIZJ.getFirst();
        InterfaceC1790950wb4 interfaceC1790950wb4 = (InterfaceC1790950wb4) pairLIZJ.getSecond();
        if (c1791600wc7.LJ() && interfaceC1790950wb4 != null) {
            ConcurrentHashMap<String, C1BYD> concurrentHashMap = this.a;
            if (str3 == null) {
                str2 = "";
            } else {
                str2 = str3;
            }
            C1BYD c1byd = concurrentHashMap.get(str2);
            if (c1byd != null) {
                AG(str3, c1byd.LIZIZ);
            }
            C1BYD c1byd2 = new C1BYD(interfaceC1790950wb4, badgeType);
            ConcurrentHashMap<String, C1BYD> concurrentHashMap2 = this.a;
            if (str3 == null) {
                str3 = "";
            }
            concurrentHashMap2.put(str3, c1byd2);
        }
        return c1791600wc7;
    }

    @Override // X.C1BXY
    public final void Jq(String str, String componentId, List<String> locs, List<C1790480waJ> list, Function2<? super C1791600wc7, ? super InterfaceC1790950wb4, Unit> callback) {
        InterfaceC1790950wb4 interfaceC1790950wb4Hd;
        List<String> listLJII;
        String strId;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(locs, "locs");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!C2254751D6w.LIZIZ.LIZIZ()) {
            callback.invoke(C1791610wc8.LIZJ(""), null);
            return;
        }
        InterfaceC1790950wb4 interfaceC1790950wb4 = this.c;
        if (!HpTabPerfOptConfig.LIZIZ()) {
            C1BUJ c1buj = C1BUJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("verify component. tabId:");
            sb.append(str);
            sb.append(" \tcomponentId:");
            sb.append(componentId);
            sb.append(". blockedComponent: ");
            if (interfaceC1790950wb4 != null) {
                strId = interfaceC1790950wb4.id();
            } else {
                strId = null;
            }
            sb.append(strId);
            String strRelease = StringBuilderCache.release(sb);
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c1buj.getClass();
                PLog.LJFF("Bubble", strRelease);
            }
        }
        if (interfaceC1790950wb4 != null && Intrinsics.areEqual(interfaceC1790950wb4.id(), componentId) && (listLJII = interfaceC1790950wb4.LJII()) != null && listLJII.equals(locs)) {
            callback.invoke(C1791600wc7.LIZJ.LIZIZ(interfaceC1790950wb4), interfaceC1790950wb4);
            return;
        }
        C1791160wbP c1791160wbP = new C1791160wbP();
        c1791160wbP.LIZ = componentId;
        c1791160wbP.LIZIZ = locs;
        c1791160wbP.LIZJ = HomeBubbleStrategyEnable.LIZ();
        c1791160wbP.LJFF = !HomeBubbleStrategyEnable.LIZ();
        c1791160wbP.LIZLLL = true;
        c1791160wbP.LJI = list;
        c1791160wbP.LJII = true;
        c1791160wbP.LJIIIZ = "bubble";
        C1790680wad c1790680wadLIZ = c1791160wbP.LIZ();
        IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
        if (homePizzaAbility != null && (interfaceC1790950wb4Hd = homePizzaAbility.hd(c1790680wadLIZ)) != null) {
            homePizzaAbility.jR0(interfaceC1790950wb4Hd, new ALambdaS30S2200000_46(str, componentId, (String) callback, (Function2<? super C1791600wc7, ? super InterfaceC1790950wb4, Unit>) interfaceC1790950wb4Hd, (InterfaceC1790950wb4) 1));
        } else {
            callback.invoke(C1791610wc8.LIZ(""), null);
        }
    }

    @Override // X.C1BXY
    public final void sp0(String str, String componentId, List<String> locs, List<C1790480waJ> list, Function2<? super C1791600wc7, ? super InterfaceC1790950wb4, Unit> callback) {
        InterfaceC1790950wb4 interfaceC1790950wb4Hd;
        List<String> listLJII;
        String strId;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(locs, "locs");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!C2254751D6w.LIZIZ.LIZIZ()) {
            callback.invoke(C1791610wc8.LIZJ("pizza_not_enable"), null);
            return;
        }
        InterfaceC1790950wb4 interfaceC1790950wb4 = this.c;
        if (!HpTabPerfOptConfig.LIZIZ()) {
            C1BUJ c1buj = C1BUJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("verify component. tabId:");
            sb.append(str);
            sb.append(" \tcomponentId:");
            sb.append(componentId);
            sb.append(". blockedComponent: ");
            if (interfaceC1790950wb4 != null) {
                strId = interfaceC1790950wb4.id();
            } else {
                strId = null;
            }
            sb.append(strId);
            String strRelease = StringBuilderCache.release(sb);
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c1buj.getClass();
                PLog.LJFF("Bubble", strRelease);
            }
        }
        if (interfaceC1790950wb4 != null && Intrinsics.areEqual(interfaceC1790950wb4.id(), componentId) && (listLJII = interfaceC1790950wb4.LJII()) != null && listLJII.equals(locs)) {
            callback.invoke(C1791600wc7.LIZJ.LIZIZ(interfaceC1790950wb4), interfaceC1790950wb4);
            return;
        }
        C1791160wbP c1791160wbP = new C1791160wbP();
        c1791160wbP.LIZ = componentId;
        c1791160wbP.LIZIZ = locs;
        c1791160wbP.LIZJ = HomeBubbleStrategyEnable.LIZ();
        c1791160wbP.LJFF = !HomeBubbleStrategyEnable.LIZ();
        c1791160wbP.LIZLLL = true;
        c1791160wbP.LJI = list;
        c1791160wbP.LJIIIZ = "bubble";
        C1790680wad c1790680wadLIZ = c1791160wbP.LIZ();
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        IHomePizzaAbility homePizzaAbility = ezHomePage.getHomePizzaAbility();
        if (homePizzaAbility != null && (interfaceC1790950wb4Hd = homePizzaAbility.hd(c1790680wadLIZ)) != null) {
            IHomePizzaAbility homePizzaAbility2 = ezHomePage.getHomePizzaAbility();
            if (homePizzaAbility2 != null) {
                homePizzaAbility2.jR0(interfaceC1790950wb4Hd, new ALambdaS30S2200000_46(str, componentId, (String) callback, (Function2<? super C1791600wc7, ? super InterfaceC1790950wb4, Unit>) interfaceC1790950wb4Hd, (InterfaceC1790950wb4) 0));
                return;
            }
            return;
        }
        callback.invoke(C1791610wc8.LIZ("create_pizza_component_failed"), null);
    }

    @Override // X.C1BXY
    public final void um(final String str, final String componentId, final List<String> locs, final String badgeType, final List<C1790480waJ> list, final Function1<? super C1791600wc7, Unit> callback) {
        ExecutorService executorServiceAy0;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(locs, "locs");
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!C2254751D6w.LIZIZ.LIZIZ()) {
            callback.invoke(C1791610wc8.LIZJ(""));
            return;
        }
        IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
        if (homePizzaAbility != null && (executorServiceAy0 = homePizzaAbility.ay0()) != null) {
            executorServiceAy0.submit(new Runnable() { // from class: X.1BY8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Pair pairLIZJ = this.a.LIZJ(str, componentId, badgeType, false, locs, list);
                    final C1791600wc7 c1791600wc7 = (C1791600wc7) pairLIZJ.getFirst();
                    final InterfaceC1790950wb4 interfaceC1790950wb4 = (InterfaceC1790950wb4) pairLIZJ.getSecond();
                    final HomeTabPzAbility homeTabPzAbility = this.a;
                    final String str2 = str;
                    final String str3 = badgeType;
                    final Function1<C1791600wc7, Unit> function1 = callback;
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BY7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (c1791600wc7.LJ() && interfaceC1790950wb4 != null) {
                                ConcurrentHashMap<String, C1BYD> concurrentHashMap = homeTabPzAbility.a;
                                String str4 = str2;
                                String str5 = "";
                                if (str4 == null) {
                                    str4 = "";
                                }
                                C1BYD c1byd = concurrentHashMap.get(str4);
                                if (c1byd != null) {
                                    homeTabPzAbility.AG(str2, c1byd.LIZIZ);
                                }
                                C1BYD c1byd2 = new C1BYD(interfaceC1790950wb4, str3);
                                ConcurrentHashMap<String, C1BYD> concurrentHashMap2 = homeTabPzAbility.a;
                                String str6 = str2;
                                if (str6 != null) {
                                    str5 = str6;
                                }
                                concurrentHashMap2.put(str5, c1byd2);
                            }
                            function1.invoke(c1791600wc7);
                        }
                    });
                }
            });
        }
    }

    @Override // X.C1BXY
    public final void iI0(final String str, final String componentId, final List<String> locs, final String badgeType, final List<C1790480waJ> list, final Function2<? super C1791600wc7, ? super InterfaceC1790950wb4, Unit> callback) {
        ExecutorService executorServiceAy0;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(locs, "locs");
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!C2254751D6w.LIZIZ.LIZIZ()) {
            callback.invoke(C1791610wc8.LIZJ(""), null);
            return;
        }
        IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
        if (homePizzaAbility == null || (executorServiceAy0 = homePizzaAbility.ay0()) == null || executorServiceAy0.submit(new Runnable() { // from class: X.1BY6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Pair pairLIZJ = this.a.LIZJ(str, componentId, badgeType, true, locs, list);
                final C1791600wc7 c1791600wc7 = (C1791600wc7) pairLIZJ.getFirst();
                final InterfaceC1790950wb4 interfaceC1790950wb4 = (InterfaceC1790950wb4) pairLIZJ.getSecond();
                final Function2<C1791600wc7, InterfaceC1790950wb4, Unit> function2 = callback;
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0972
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        function2.invoke(c1791600wc7, interfaceC1790950wb4);
                    }
                });
            }
        }) == null) {
            callback.invoke(C1791610wc8.LIZJ(""), null);
        }
    }

    public final Pair LIZJ(String str, String componentId, String str2, boolean z, List showLocs, List list) {
        Object objCreateFailure;
        C1BYD c1bydLIZ;
        boolean z2;
        InterfaceC1790950wb4 interfaceC1790950wb4Hd;
        C1791600wc7 c1791600wc7LIZJ;
        IHomePizzaAbility homePizzaAbility;
        InterfaceC1790950wb4 interfaceC1790950wb4;
        if (!C2254751D6w.LIZIZ.LIZIZ()) {
            return new Pair(C1791610wc8.LIZJ(""), null);
        }
        if (TextUtils.isEmpty(str)) {
            C1BUJ.LIZIZ.LIZIZ("Dot", "verifyBadge empty tabId", new Throwable());
            return new Pair(C1791610wc8.LIZ(""), null);
        }
        try {
            c1bydLIZ = LIZ(str, componentId, str2, showLocs);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.piz1.hom19", "rea1verbad", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (c1bydLIZ != null) {
            C1791600wc7 c1791600wc7LIZIZ = C1791600wc7.LIZJ.LIZIZ(c1bydLIZ.LIZ);
            if (z) {
                interfaceC1790950wb4 = c1bydLIZ.LIZ;
            } else {
                interfaceC1790950wb4 = null;
            }
            return new Pair(c1791600wc7LIZIZ, interfaceC1790950wb4);
        }
        C1791160wbP c1791160wbP = new C1791160wbP();
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        c1791160wbP.LIZ = componentId;
        Intrinsics.checkNotNullParameter(showLocs, "showLocs");
        c1791160wbP.LIZIZ = showLocs;
        c1791160wbP.LIZJ = HomeDotStrategyEnable.LIZ();
        if (!HomeDotStrategyEnable.LIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        c1791160wbP.LJFF = z2;
        c1791160wbP.LIZLLL = true;
        c1791160wbP.LJI = list;
        c1791160wbP.LJII = z;
        c1791160wbP.LJIIIZ = "badge";
        C1790680wad c1790680wadLIZ = c1791160wbP.LIZ();
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        IHomePizzaAbility homePizzaAbility2 = ezHomePage.getHomePizzaAbility();
        if (homePizzaAbility2 != null && (interfaceC1790950wb4Hd = homePizzaAbility2.hd(c1790680wadLIZ)) != null) {
            IHomePizzaAbility homePizzaAbility3 = ezHomePage.getHomePizzaAbility();
            if (homePizzaAbility3 == null || (c1791600wc7LIZJ = homePizzaAbility3.Zx(interfaceC1790950wb4Hd)) == null) {
                c1791600wc7LIZJ = C1791610wc8.LIZJ("");
            }
            if (!z && c1791600wc7LIZJ.LJ() && (homePizzaAbility = ezHomePage.getHomePizzaAbility()) != null) {
                homePizzaAbility.fd(interfaceC1790950wb4Hd);
            }
            if (!HpTabPerfOptConfig.LIZIZ()) {
                C1BUJ c1buj = C1BUJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("verifyBadge result:");
                sb.append(c1791600wc7LIZJ);
                sb.append(". tabid:");
                sb.append(str);
                sb.append(", componentId:");
                sb.append(componentId);
                sb.append(", type:");
                sb.append(str2);
                sb.append(", locs:");
                sb.append(showLocs);
                String strRelease = StringBuilderCache.release(sb);
                if (!HpHomeLogPerformanceOptExp.LIZ()) {
                    c1buj.getClass();
                    PLog.LJFF("Dot", strRelease);
                }
            }
            return new Pair(c1791600wc7LIZJ, interfaceC1790950wb4Hd);
        }
        Result.m1866constructorimpl(null);
        objCreateFailure = null;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1BUJ c1buj2 = C1BUJ.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("verifyBadge exception:");
            sb2.append(thM1869exceptionOrNullimpl);
            c1buj2.LIZ("Dot", StringBuilderCache.release(sb2));
        }
        return new Pair(C1791610wc8.LIZJ(""), null);
    }
}
