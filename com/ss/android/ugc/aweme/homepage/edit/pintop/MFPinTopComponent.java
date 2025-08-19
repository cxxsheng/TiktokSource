package com.ss.android.ugc.aweme.homepage.edit.pintop;

import X.C039G;
import X.C0M4G;
import X.C0O4K;
import X.C1013230cMg;
import X.C1302550jtK;
import X.C1790680wad;
import X.C1791160wbP;
import X.C1BN0;
import X.C1BYM;
import X.C1BYS;
import X.C21626919dg;
import X.C320680Cat;
import X.C320780Cb3;
import X.C788130Up6;
import X.InterfaceC1006720cCB;
import X.InterfaceC1009050cFw;
import X.InterfaceC1013930cNo;
import X.InterfaceC1234520i7b;
import X.InterfaceC1791130wbM;
import X.InterfaceC2208541BPd;
import X.InterfaceC2210911BYg;
import X.InterfaceC2210961BYl;
import X.InterfaceC2210971BYm;
import X.InterfaceC2211021BYr;
import Y.AObjectS182S0100000_46;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IHomePizzaAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.HpPinTopAdaptPadExp;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeExecutor;
import com.ss.android.ugc.aweme.homepage.edit.PinTopDismissReason;
import com.ss.android.ugc.aweme.homepage.edit.PinTopFailedReason;
import com.ss.android.ugc.aweme.homepage.edit.model.PinTopParamsType;
import com.ss.android.ugc.aweme.homepage.edit.model.PinTopTriggerType;
import com.ss.android.ugc.aweme.homepage.edit.pintop.component.PzPinTopTask;
import com.ss.android.ugc.aweme.homepage.edit.pintop.timer.TabTabStayTimer;
import com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility;
import com.ss.android.ugc.aweme.pizza_impl.component.PzComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS126S1200000_46;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MFPinTopComponent extends BaseComponent<ViewModel> implements InterfaceC1009050cFw, InterfaceC2211021BYr, InterfaceC2210911BYg {
    public static final /* synthetic */ Collection j;
    public InterfaceC2210971BYm c;
    public InterfaceC2210961BYl d;
    public boolean e;
    public PzPinTopTask f;
    public TabTabStayTimer g;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 278));
    public final List<String> b = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"pin_top_snack_bar", "pin_top_complex_snackbar", "pin_top_mid_window", "pin_top_bottom_window"});
    public final List<InterfaceC1013930cNo> h = new ArrayList();
    public final Lazy i = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS877S0100000_46(this, 758));

    static {
        ArrayList arrayList = new ArrayList(6);
        j = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(103, 0, State.ON_STOP, false, "onStop"));
        arrayList.add(new C0O4K(104, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(105, 0, State.ON_DESTROY, false, "onDestroy"));
        arrayList.add(new C0O4K(106, 0, State.ON_CONFIGURATION_CHANGED, false, "onConfigurationChanged"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return j;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFPinTopComponent";
    }

    @Override // X.InterfaceC1009050cFw
    public final void Kj() {
        InterfaceC2210971BYm interfaceC2210971BYm = this.c;
        if (interfaceC2210971BYm != null) {
            interfaceC2210971BYm.LIZIZ(PinTopDismissReason.DISMISS_ELSE);
        }
    }

    public final void LLFZ() {
        this.f = null;
        this.e = false;
        this.c = null;
    }

    @Override // X.InterfaceC2210911BYg
    public final void LJJZZIII(InterfaceC2210961BYl interfaceC2210961BYl) {
        this.d = interfaceC2210961BYl;
    }

    @Override // X.InterfaceC2210911BYg
    public final void LLF(InterfaceC2210971BYm interfaceC2210971BYm) {
        this.c = interfaceC2210971BYm;
    }

    @Override // X.InterfaceC1009050cFw
    public final void bp(InterfaceC1013930cNo tracker) {
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        ((ArrayList) this.h).remove(tracker);
    }

    @Override // X.InterfaceC1009050cFw
    public final void ys0(InterfaceC1013930cNo tracker) {
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        ((ArrayList) this.h).add(tracker);
    }

    @Override // X.InterfaceC1009050cFw
    public final void Mo0(C1013230cMg componentConfig) {
        PinTopParamsType pinTopParamsType;
        Intrinsics.checkNotNullParameter(componentConfig, "componentConfig");
        if (componentConfig.LJFF != null) {
            pinTopParamsType = PinTopParamsType.CUSTOM;
        } else {
            pinTopParamsType = PinTopParamsType.COMMON;
        }
        LLII(componentConfig, pinTopParamsType, PinTopTriggerType.CUSTOM);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC1009050cFw.class, this, activity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2211021BYr
    public final void LJLJI(String tabId) {
        C1BYM c1bymLIZ;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C320780Cb3 c320780Cb3LIZ = C320680Cat.LIZ(tabId);
        if (c320780Cb3LIZ != null && (c1bymLIZ = c320780Cb3LIZ.LIZ()) != null && (strLIZIZ = c1bymLIZ.LIZIZ()) != null) {
            LLII(new C1013230cMg(strLIZIZ, tabId, new InterfaceC2208541BPd() { // from class: X.1BYi
                @Override // X.InterfaceC2208541BPd
                public final void LJ(PinTopFailedReason reason, String str) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                }

                @Override // X.InterfaceC2208541BPd
                public final void onSuccess() {
                }
            }, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 56), PinTopParamsType.COMMON, PinTopTriggerType.COMMON);
        }
    }

    public final List<InterfaceC1013930cNo> LLI(String str) {
        ArrayList arrayList = new ArrayList();
        List<InterfaceC1013930cNo> list = this.h;
        ArrayList arrayList2 = new ArrayList();
        for (InterfaceC1013930cNo interfaceC1013930cNo : list) {
            if (Intrinsics.areEqual(interfaceC1013930cNo.LIZ(), str)) {
                arrayList2.add(interfaceC1013930cNo);
            }
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    @Override // X.InterfaceC1009050cFw
    public final void ym(final String componentId, String tabId, final InterfaceC1006720cCB callback) {
        InterfaceC1791130wbM engine;
        PzComponent pzComponentHd;
        InterfaceC1791130wbM engine2;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC1006720cCB interfaceC1006720cCB = new InterfaceC1006720cCB() { // from class: X.0cCA
            @Override // X.InterfaceC1006720cCB
            public final void LIZ(PzPinTopTask pzPinTopTask, PinTopFailedReason reason, String str) {
                String msg;
                int i;
                Intrinsics.checkNotNullParameter(reason, "reason");
                InterfaceC1006720cCB interfaceC1006720cCB2 = callback;
                if (interfaceC1006720cCB2 != null) {
                    interfaceC1006720cCB2.LIZ(pzPinTopTask, reason, str);
                }
                if (str == null) {
                    String strName = reason.name();
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    msg = strName.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(msg, "toLowerCase(...)");
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    String strName2 = reason.name();
                    Locale ROOT2 = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                    String lowerCase = strName2.toLowerCase(ROOT2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    sb.append(lowerCase);
                    sb.append(": ");
                    sb.append(str);
                    msg = StringBuilderCache.release(sb);
                }
                if (reason.getErrorCode() > 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                String componentId2 = componentId;
                int errorCode = reason.getErrorCode();
                Intrinsics.checkNotNullParameter(componentId2, "componentId");
                Intrinsics.checkNotNullParameter(msg, "msg");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("component_id", componentId2);
                eventMapBuilderNewBuilder.appendParam("status", i);
                eventMapBuilderNewBuilder.appendParam("code", errorCode);
                eventMapBuilderNewBuilder.appendParam("msg", msg);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("pin_top_component_check", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.edit.mob.HomepagePinTopComponentCheckHelper", "com.ss.android.ugc.aweme.homepage.edit.mob.HomepagePinTopComponentCheckHelper", "checkPinTopComponent", "(Ljava/lang/String;IILjava/lang/String;)V", ProfileManager.VERSION);
            }
        };
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        IHomePizzaAbility homePizzaAbility = ezHomePage.getHomePizzaAbility();
        if (homePizzaAbility != null) {
            engine = homePizzaAbility.getEngine();
        } else {
            engine = null;
        }
        C1791160wbP c1791160wbP = new C1791160wbP();
        c1791160wbP.LIZ = componentId;
        c1791160wbP.LIZJ = true;
        c1791160wbP.LJFF = false;
        List<String> showLocs = CollectionsKt__CollectionsJVMKt.listOf(tabId);
        Intrinsics.checkNotNullParameter(showLocs, "showLocs");
        c1791160wbP.LIZIZ = showLocs;
        C1790680wad c1790680wadLIZ = c1791160wbP.LIZ();
        if (engine != null && (pzComponentHd = engine.hd(c1790680wadLIZ)) != null) {
            IHomePizzaAbility homePizzaAbility2 = ezHomePage.getHomePizzaAbility();
            if (homePizzaAbility2 != null && (engine2 = homePizzaAbility2.getEngine()) != null) {
                engine2.LIZLLL(pzComponentHd, new ALambdaS126S1200000_46(interfaceC1006720cCB, pzComponentHd, tabId, 5));
                return;
            } else {
                interfaceC1006720cCB.LIZ(null, PinTopFailedReason.UNKNOWN, null);
                return;
            }
        }
        interfaceC1006720cCB.LIZ(null, PinTopFailedReason.COMPONENT_ID_NOT_REGISTER, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007e A[PHI: r6
      0x007e: PHI (r6v9 X.1BYM) = (r6v8 X.1BYM), (r6v11 X.1BYM) binds: [B:39:0x00a9, B:25:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b0  */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.1BPr] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLII(final X.C1013230cMg r23, final com.ss.android.ugc.aweme.homepage.edit.model.PinTopParamsType r24, final com.ss.android.ugc.aweme.homepage.edit.model.PinTopTriggerType r25) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.edit.pintop.MFPinTopComponent.LLII(X.0cMg, com.ss.android.ugc.aweme.homepage.edit.model.PinTopParamsType, com.ss.android.ugc.aweme.homepage.edit.model.PinTopTriggerType):void");
    }

    @Override // X.InterfaceC1009050cFw
    public final void XP(String componentId, String tabId, InterfaceC2208541BPd interfaceC2208541BPd, String str, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Mo0(new C1013230cMg(componentId, tabId, interfaceC2208541BPd, null, map, new C1BYS(str, 5)));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        C1302550jtK c1302550jtK;
        Configuration configuration;
        InterfaceC2210971BYm interfaceC2210971BYm;
        ScrollableViewPager viewPager;
        ScrollableViewPager viewPager2;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            TabTabStayTimer tabTabStayTimer = new TabTabStayTimer();
            this.g = tabTabStayTimer;
            tabTabStayTimer.LJ = this;
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.kf1(new InterfaceC1234520i7b() { // from class: X.1BYK
                    /* JADX WARN: Removed duplicated region for block: B:41:0x00b2  */
                    @Override // X.InterfaceC1234520i7b
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LJLLLLLL(java.lang.String r12, X.C14ED r13) {
                        /*
                            r11 = this;
                            java.lang.String r0 = "tabId"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                            java.lang.String r0 = "otherTabChangeInfo"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                            com.ss.android.ugc.aweme.homepage.edit.pintop.MFPinTopComponent r0 = r11.a
                            X.1BYm r1 = r0.c
                            if (r1 == 0) goto L15
                            com.ss.android.ugc.aweme.homepage.edit.PinTopDismissReason r0 = com.ss.android.ugc.aweme.homepage.edit.PinTopDismissReason.TAB_SWITCH
                            r1.LIZIZ(r0)
                        L15:
                            java.lang.String r1 = r13.LIZLLL
                            java.lang.String r0 = "root"
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                            r5 = 0
                            r2 = 1
                            java.lang.String r1 = "homepage_home"
                            if (r0 == 0) goto L8b
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r1)
                            if (r0 == 0) goto Lb2
                            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
                            if (r0 == 0) goto Lb2
                            java.lang.String r9 = r0.currentShowTab(r2)
                        L33:
                            com.ss.android.ugc.aweme.homepage.edit.pintop.MFPinTopComponent r0 = r11.a
                            com.ss.android.ugc.aweme.homepage.edit.pintop.timer.TabTabStayTimer r6 = r0.g
                            if (r6 == 0) goto L85
                            java.lang.StringBuilder r10 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "changeTab: "
                            r10.append(r0)
                            r10.append(r9)
                            java.lang.String r0 = ", lastTabStayTime:"
                            r10.append(r0)
                            java.lang.String r1 = r6.LIZ
                            if (r1 != 0) goto L89
                            java.lang.String r0 = ""
                        L50:
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                            r3 = 0
                            if (r0 == 0) goto L86
                            long r0 = java.lang.System.currentTimeMillis()
                            long r7 = r6.LIZIZ
                            long r0 = r0 - r7
                            long r7 = r6.LIZJ
                            long r0 = r0 + r7
                            r2 = 1000(0x3e8, float:1.401E-42)
                            long r7 = (long) r2
                            long r0 = r0 / r7
                        L66:
                            r10.append(r0)
                            com.bytedance.memoryx.StringBuilderCache.release(r10)
                            if (r9 == 0) goto Lcd
                            int r0 = r9.length()
                            if (r0 == 0) goto Lcd
                            int r2 = com.ss.android.ugc.aweme.homepage.edit.pintop.timer.TabTabStayTimer.LIZIZ(r9)
                            if (r2 > 0) goto Lb4
                            r6.LIZ = r5
                            r6.LIZIZ = r3
                            r6.LIZJ = r3
                            io.reactivex.disposables.CompositeDisposable r0 = r6.LIZLLL
                            r0.clear()
                        L85:
                            return
                        L86:
                            r0 = 0
                            goto L66
                        L89:
                            r0 = r1
                            goto L50
                        L8b:
                            java.lang.String r0 = r13.LIZLLL
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                            if (r0 == 0) goto Lb2
                            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
                            if (r0 == 0) goto Lb0
                            java.lang.String r0 = r0.currentShowTab()
                        L9d:
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                            if (r0 == 0) goto Lb2
                            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
                            if (r1 == 0) goto Lb2
                            int r0 = r13.LIZ
                            java.lang.String r9 = r1.getTabId(r0, r2)
                            goto L33
                        Lb0:
                            r0 = r5
                            goto L9d
                        Lb2:
                            r9 = r5
                            goto L33
                        Lb4:
                            r6.LIZ = r9
                            long r0 = java.lang.System.currentTimeMillis()
                            r6.LIZIZ = r0
                            r6.LIZJ = r3
                            io.reactivex.disposables.CompositeDisposable r0 = r6.LIZLLL
                            r0.clear()
                            long r1 = (long) r2
                            X.1BYV r0 = new X.1BYV
                            r0.<init>()
                            r6.LIZLLL(r1, r0)
                            return
                        Lcd:
                            r6.LIZ = r5
                            r6.LIZIZ = r3
                            r6.LIZJ = r3
                            io.reactivex.disposables.CompositeDisposable r0 = r6.LIZLLL
                            r0.clear()
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1BYK.LJLLLLLL(java.lang.String, X.14ED):void");
                    }
                });
            }
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            IScrollSwitchAbility iScrollSwitchAbility = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, activity);
            if (iScrollSwitchAbility != null && (viewPager2 = iScrollSwitchAbility.getViewPager()) != null) {
                viewPager2.LIZJ((ViewPager.OnPageChangeListener) this.i.getValue());
            }
            C21626919dg c21626919dgLIZ = C0M4G.LIZ(getActivity());
            CleanModeExecutor cleanModeExecutor = CleanModeExecutor.INSTANCE;
            Fragment fragment = getFragment();
            String eventType = c21626919dgLIZ.getEventType();
            if (eventType == null) {
                eventType = "";
            }
            cleanModeExecutor.observeNonHolderClean(fragment, eventType, new AObjectS182S0100000_46(this, 136));
            return;
        }
        if (i == 102) {
            TabTabStayTimer tabTabStayTimer2 = this.g;
            if (tabTabStayTimer2 != null) {
                tabTabStayTimer2.LIZJ();
                return;
            }
            return;
        }
        if (i == 103) {
            TabTabStayTimer tabTabStayTimer3 = this.g;
            if (tabTabStayTimer3 != null) {
                tabTabStayTimer3.LIZJ += System.currentTimeMillis() - tabTabStayTimer3.LIZIZ;
                tabTabStayTimer3.LIZLLL.clear();
                return;
            }
            return;
        }
        if (i == 104) {
            TabTabStayTimer tabTabStayTimer4 = this.g;
            if (tabTabStayTimer4 != null) {
                tabTabStayTimer4.LJ = null;
                tabTabStayTimer4.LIZ();
            }
            this.g = null;
            ((ArrayList) this.h).clear();
            C788130Up6 c788130Up62 = C788130Up6.LIZ;
            FragmentActivity activity2 = getActivity();
            c788130Up62.getClass();
            IScrollSwitchAbility iScrollSwitchAbility2 = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, activity2);
            if (iScrollSwitchAbility2 != null && (viewPager = iScrollSwitchAbility2.getViewPager()) != null) {
                viewPager.LJJIJLIJ((ViewPager.OnPageChangeListener) this.i.getValue());
                return;
            }
            return;
        }
        if (i == 105) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(InterfaceC1009050cFw.class, this);
            return;
        }
        if (i == 106 && (c039g instanceof C1302550jtK) && (c1302550jtK = (C1302550jtK) c039g) != null && (configuration = c1302550jtK.LIZ) != null) {
            InterfaceC2210961BYl interfaceC2210961BYl = this.d;
            if (interfaceC2210961BYl != null) {
                interfaceC2210961BYl.onConfigurationChanged(configuration);
            }
            if (!HpPinTopAdaptPadExp.LIZ() && (interfaceC2210971BYm = this.c) != null) {
                interfaceC2210971BYm.LIZIZ(PinTopDismissReason.DISMISS_ELSE);
            }
        }
    }
}
