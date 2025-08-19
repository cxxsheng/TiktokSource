package kotlin.jvm.internal;

import X.C11JD;
import X.C1BN7;
import X.C1BQV;
import X.C1BRB;
import X.C1BTG;
import X.C1BV4;
import X.C1BVU;
import X.C1BVV;
import X.C1BWG;
import X.C202371140g;
import X.C2207911BMs;
import X.C2209671BTm;
import X.C2210701BXl;
import X.C2264731Dds;
import X.InterfaceC1233950i6g;
import X.InterfaceC2209201BRr;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.smooth.preload.HomeTabPreloadStrategy;
import com.ss.android.ugc.aweme.homepage.tab.business.RecommendHomeTab;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent$pageChangeListener$1;
import com.ss.android.ugc.aweme.miniluna.vip.model.PayChannel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class ALambdaS188S0101000_46 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS188S0101000_46 aLambdaS188S0101000_46) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkOrder -> onSuccess code: ");
        sb.append(aLambdaS188S0101000_46.i1);
        sb.append(", payMethod: ");
        sb.append((PayChannel) aLambdaS188S0101000_46.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS188S0101000_46 aLambdaS188S0101000_46) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkOrder -> onFailed code: ");
        sb.append(aLambdaS188S0101000_46.i1);
        sb.append(", payMethod: ");
        sb.append((PayChannel) aLambdaS188S0101000_46.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS188S0101000_46 aLambdaS188S0101000_46) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkOrder -> onSuccess code: ");
        sb.append(aLambdaS188S0101000_46.i1);
        sb.append(", payMethod: ");
        sb.append((PayChannel) aLambdaS188S0101000_46.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS188S0101000_46 aLambdaS188S0101000_46) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkOrder -> onFailed code: ");
        sb.append(aLambdaS188S0101000_46.i1);
        sb.append(", payMethod: ");
        sb.append((PayChannel) aLambdaS188S0101000_46.l0);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS188S0101000_46 aLambdaS188S0101000_46) {
        String str;
        String str2;
        String str3;
        InterfaceC1233950i6g interfaceC1233950i6gLIZIZ;
        HomeTabPreloadStrategy homeTabPreloadStrategy;
        String str4;
        Integer numValueOf;
        Integer numLIZIZ;
        Boolean bool;
        String str5;
        String str6;
        final MFTopTabComponent$pageChangeListener$1 mFTopTabComponent$pageChangeListener$1 = (MFTopTabComponent$pageChangeListener$1) aLambdaS188S0101000_46.l0;
        int i = aLambdaS188S0101000_46.i1;
        mFTopTabComponent$pageChangeListener$1.getClass();
        C202371140g.LIZ.LJ(i);
        C2207911BMs c2207911BMs = mFTopTabComponent$pageChangeListener$1.e.d;
        C2207911BMs c2207911BMs2 = c2207911BMs.LIZLLL;
        if (c2207911BMs2 != null) {
            str = c2207911BMs2.LIZ;
        } else {
            str = null;
        }
        if (i < ((ArrayList) c2207911BMs.LIZJ).size()) {
            str2 = ((C2207911BMs) ((ArrayList) mFTopTabComponent$pageChangeListener$1.e.d.LIZJ).get(i)).LIZ;
        } else {
            str2 = str;
        }
        if (!Intrinsics.areEqual(str, str2)) {
            MFTopTabComponent mFTopTabComponent = mFTopTabComponent$pageChangeListener$1.e;
            C2207911BMs c2207911BMs3 = mFTopTabComponent.d.LIZLLL;
            if (c2207911BMs3 != null) {
                FlippableViewPager flippableViewPager = mFTopTabComponent.e;
                if (flippableViewPager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    flippableViewPager = null;
                }
                Object adapter = flippableViewPager.getAdapter();
                Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.main.IMainTabPagerAdapter");
                InterfaceC2209201BRr interfaceC2209201BRr = (InterfaceC2209201BRr) adapter;
                if (str == null) {
                    str5 = "";
                } else {
                    str5 = str;
                }
                interfaceC2209201BRr.Dd(str5, new ALambdaS877S0100000_46(c2207911BMs3, 798));
                C2207911BMs c2207911BMsLIZIZ = mFTopTabComponent.d.LIZIZ(c2207911BMs3.LJ);
                if (c2207911BMsLIZIZ != null) {
                    str6 = c2207911BMsLIZIZ.LIZ;
                } else {
                    str6 = null;
                }
                C1BVU c1bvuLLIILZL = mFTopTabComponent.LLIILZL(str6);
                if (c1bvuLLIILZL != null) {
                    c1bvuLLIILZL.y4(false);
                }
            }
        }
        if (i < ((ArrayList) mFTopTabComponent$pageChangeListener$1.e.d.LIZJ).size()) {
            C2207911BMs c2207911BMs4 = mFTopTabComponent$pageChangeListener$1.e.d;
            c2207911BMs4.LIZLLL = (C2207911BMs) ((ArrayList) c2207911BMs4.LIZJ).get(i);
            MFTopTabComponent mFTopTabComponent2 = mFTopTabComponent$pageChangeListener$1.e;
            C1BV4 c1bv4 = mFTopTabComponent2.f;
            if (c1bv4 != null) {
                C2207911BMs c2207911BMs5 = mFTopTabComponent2.d.LIZLLL;
                Intrinsics.checkNotNull(c2207911BMs5);
                c1bv4.LJFF(c2207911BMs5.LIZ);
            }
        }
        final MFTopTabComponent mFTopTabComponent3 = mFTopTabComponent$pageChangeListener$1.e;
        C2207911BMs c2207911BMs6 = mFTopTabComponent3.d.LIZLLL;
        if (c2207911BMs6 != null) {
            C1BN7 c1bn7 = c2207911BMs6.LJI;
            if (c1bn7 != null) {
                C2210701BXl c2210701BXl = C2210701BXl.LIZJ;
                String str7 = c2207911BMs6.LIZ;
                C2207911BMs c2207911BMs7 = c2207911BMs6.LIZIZ;
                if (c2207911BMs7 != null) {
                    str4 = c2207911BMs7.LIZ;
                    numValueOf = Integer.valueOf(c2207911BMs7.LJ);
                } else {
                    str4 = null;
                    numValueOf = null;
                }
                c2210701BXl.LJII(i, numValueOf, str7, str4);
                boolean zIsDarkMode = c1bn7.isDarkMode();
                boolean zL3 = c1bn7.l3();
                mFTopTabComponent$pageChangeListener$1.c = Boolean.valueOf(zIsDarkMode);
                mFTopTabComponent$pageChangeListener$1.d = Boolean.valueOf(zL3);
                C1BTG c1btg = C1BTG.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPageSelected, ");
                sb.append(c1bn7.tabId());
                sb.append(", currentDarkMode: ");
                sb.append(zIsDarkMode);
                sb.append(", currentBottomDarkMode: ");
                sb.append(zL3);
                c1btg.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
                C1BVU c1bvuLLIILZL2 = mFTopTabComponent3.LLIILZL(c1bn7.tabId());
                if (c1bvuLLIILZL2 == null || (numLIZIZ = c1bvuLLIILZL2.LIZIZ()) == null) {
                    numLIZIZ = c1bn7.LIZIZ();
                }
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null) {
                    C1BVV c1bvv = mFTopTabComponent3.g;
                    if (c1bvv != null) {
                        bool = c1bvv.LJIIIIZZ;
                    } else {
                        bool = null;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onPageSelected, topTabRealShowingDarkMode: ");
                    sb2.append(bool);
                    sb2.append(", viewModel.isDarkMode: ");
                    sb2.append(((C2209671BTm) mFTopTabComponent3.getViewModel()).b.getValue());
                    sb2.append(", bottom viewModel.isDarkMode: ");
                    sb2.append(bottomTabAbility.getViewModel().a.getValue());
                    c1btg.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb2));
                    if (!Intrinsics.areEqual(Boolean.valueOf(zIsDarkMode), ((C2209671BTm) mFTopTabComponent3.getViewModel()).b.getValue()) || !Intrinsics.areEqual(Boolean.valueOf(zL3), bottomTabAbility.getViewModel().a.getValue()) || (bool != null && !Intrinsics.areEqual(bool, Boolean.valueOf(zIsDarkMode)))) {
                        mFTopTabComponent$pageChangeListener$1.LIZ(zIsDarkMode, zL3, c1bn7);
                    }
                } else {
                    mFTopTabComponent$pageChangeListener$1.LIZ(zIsDarkMode, zL3, c1bn7);
                }
                mFTopTabComponent3.LLJ(Boolean.valueOf(zIsDarkMode), numLIZIZ);
                final String strTabId = c1bn7.tabId();
                if (C2264731Dds.LIZJ()) {
                    ThreadUtils.LIZJ(1000L, new Runnable() { // from class: X.1BUy
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1BN7 c1bn72;
                            MFTopTabComponent mFTopTabComponent4 = mFTopTabComponent3;
                            String str8 = strTabId;
                            try {
                                C2207911BMs c2207911BMs8 = mFTopTabComponent4.d.LIZLLL;
                                if (c2207911BMs8 != null) {
                                    c1bn72 = c2207911BMs8.LJI;
                                } else {
                                    c1bn72 = null;
                                }
                                if (c1bn72 instanceof RecommendHomeTab) {
                                    mFTopTabComponent4.focusAccessibility(str8);
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("已选中，");
                                sb3.append(mFTopTabComponent4.getTitle(str8));
                                sb3.append("，按钮");
                                mFTopTabComponent4.announceAccessibility(str8, StringBuilderCache.release(sb3));
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.top5.MFTopTabComponent$doRequestSelectedAccessibilityEvent$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    });
                }
                FlippableViewPager flippableViewPager2 = mFTopTabComponent3.e;
                if (flippableViewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    flippableViewPager2 = null;
                }
                Object adapter2 = flippableViewPager2.getAdapter();
                Intrinsics.checkNotNull(adapter2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.main.IMainTabPagerAdapter");
                ((InterfaceC2209201BRr) adapter2).Dd(c1bn7.tabId(), new ALambdaS220S1100000_46(c1bn7, str, 3));
                if ((c1bn7 instanceof C1BQV) && ((C1BQV) c1bn7).a.LIZJ == null) {
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BUx
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            C1BN7 c1bn72;
                            Integer numLIZIZ2;
                            boolean zIsCurrentDarkMode = mFTopTabComponent3.isCurrentDarkMode(false);
                            boolean zIsCurrentBottomDarkMode = mFTopTabComponent3.isCurrentBottomDarkMode(false);
                            MFTopTabComponent mFTopTabComponent4 = mFTopTabComponent3;
                            C2207911BMs c2207911BMs8 = mFTopTabComponent4.d.LIZLLL;
                            if (c2207911BMs8 != null && (c1bn72 = c2207911BMs8.LJI) != null) {
                                MFTopTabComponent$pageChangeListener$1 mFTopTabComponent$pageChangeListener$12 = mFTopTabComponent$pageChangeListener$1;
                                if (!Intrinsics.areEqual(((C2209671BTm) mFTopTabComponent4.getViewModel()).b.getValue(), Boolean.valueOf(zIsCurrentDarkMode))) {
                                    mFTopTabComponent$pageChangeListener$12.LIZ(zIsCurrentDarkMode, zIsCurrentBottomDarkMode, null);
                                    C1BVU c1bvuLLIILZL3 = mFTopTabComponent4.LLIILZL(c1bn72.tabId());
                                    if (c1bvuLLIILZL3 == null || (numLIZIZ2 = c1bvuLLIILZL3.LIZIZ()) == null) {
                                        numLIZIZ2 = c1bn72.LIZIZ();
                                    }
                                    mFTopTabComponent4.LLJ(Boolean.valueOf(zIsCurrentDarkMode), numLIZIZ2);
                                }
                            }
                        }
                    });
                }
                C1BRB c1brb = mFTopTabComponent3.j;
                if (c1brb != null) {
                    c1brb.LIZ(mFTopTabComponent3.d.LIZLLL);
                }
            }
            String tabId = c2207911BMs6.LIZ;
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            if (tabId.length() != 0 && (interfaceC1233950i6gLIZIZ = C11JD.LIZIZ("prelaod_tab_layout")) != null && (interfaceC1233950i6gLIZIZ instanceof HomeTabPreloadStrategy) && (homeTabPreloadStrategy = (HomeTabPreloadStrategy) interfaceC1233950i6gLIZIZ) != null) {
                homeTabPreloadStrategy.LJ(tabId);
            }
            C1BVV c1bvv2 = mFTopTabComponent3.g;
            if (c1bvv2 != null) {
                c1bvv2.LJFF(c2207911BMs6.LIZ);
            }
        }
        MFTopTabComponent mFTopTabComponent4 = mFTopTabComponent$pageChangeListener$1.e;
        C2207911BMs c2207911BMsLIZIZ2 = mFTopTabComponent4.d.LIZIZ(i);
        if (c2207911BMsLIZIZ2 != null) {
            str3 = c2207911BMsLIZIZ2.LIZ;
        } else {
            str3 = null;
        }
        C1BVU c1bvuLLIILZL3 = mFTopTabComponent4.LLIILZL(str3);
        if (c1bvuLLIILZL3 != null) {
            c1bvuLLIILZL3.y4(true);
        }
        ((C1BWG) mFTopTabComponent$pageChangeListener$1.e.getBubbleManager()).LIZ();
        mFTopTabComponent$pageChangeListener$1.e.updateContentDescription();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS188S0101000_46(MFTopTabComponent$pageChangeListener$1 mFTopTabComponent$pageChangeListener$1, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = mFTopTabComponent$pageChangeListener$1;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS188S0101000_46(int i, PayChannel payChannel, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = payChannel;
    }
}
