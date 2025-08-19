package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.AbstractC21633419ej;
import X.AbstractC2208801BQd;
import X.AbstractC854350XWs;
import X.C039G;
import X.C0O4K;
import X.C0XHQ;
import X.C0XSF;
import X.C0XX1;
import X.C0XX2;
import X.C0XXC;
import X.C0XXT;
import X.C0XXZ;
import X.C1BKP;
import X.C1BN0;
import X.C788130Up6;
import X.C854340XWr;
import X.C854370XWu;
import X.C854410XWy;
import X.C854580XXp;
import X.C858800Xfn;
import X.InterfaceC1234520i7b;
import X.InterfaceC854330XWq;
import Y.ACallableS11S1100000_20;
import Y.ACallableS407S0100000_20;
import Y.AContinuationS306S0200000_20;
import Y.AContinuationS94S1100000_20;
import Y.AObserverS250S0100000_20;
import android.app.Dialog;
import android.os.Bundle;
import android.os.Looper;
import androidx.collection.RenamedArrayMap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.homepage.controller.MPFHomeControllerGuideComponent$controllerStateListener$1;
import com.ss.android.ugc.aweme.homepage.controller.setting.HomePageControllerSetting;
import com.ss.android.ugc.aweme.sidebar.LiteComponentManager;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MPFHomePageControllerComponent extends BaseComponent<ViewModel> implements C0XXT {
    public static final int s;

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ Collection f10397t;
    public boolean a;
    public boolean b;
    public boolean c;
    public C0XX1 d;
    public Dialog f;
    public C854410XWy g;

    /* renamed from: m, reason: collision with root package name */
    public long f10398m;
    public boolean r;
    public final C0XSF e = new LiteComponentManager<AbstractC854350XWs>() { // from class: X.0XSF
    };
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 454));
    public final List<InterfaceC854330XWq> i = new ArrayList();
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 455));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 292));
    public final C854370XWu l = new InterfaceC1234520i7b() { // from class: X.0XWu
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
            Dialog dialog;
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            if (otherTabChangeInfo.LJ) {
                return;
            }
            String str = otherTabChangeInfo.LIZJ;
            if ((Intrinsics.areEqual(str, "homepage_home") || Intrinsics.areEqual(str, "homepage_hot_container")) && (dialog = this.a.f) != null) {
                dialog.cancel();
            }
        }
    };
    public String n = "";
    public final Set<String> o = new LinkedHashSet();
    public String p = "click";
    public String q = "empty";

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return f10397t;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFHomePageControllerComponent";
    }

    @Override // X.C0XXT
    public final String Ix0() {
        return this.n;
    }

    @Override // X.C0XXT
    public final String getEnterMethod() {
        return this.p;
    }

    @Override // X.C0XXT
    public final boolean isOpen() {
        Dialog dialog = this.f;
        if (dialog != null) {
            return dialog.isShowing();
        }
        return false;
    }

    static {
        ArrayList arrayList = new ArrayList(6);
        f10397t = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(103, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(104, 0, State.ON_PAUSE, false, "onPause"));
        arrayList.add(new C0O4K(105, 0, State.ON_DESTROY, false, "onDestroy"));
        arrayList.add(new C0O4K(106, 0, State.ON_CONFIGURATION_CHANGED, false, "onConfigurationChanged"));
        s = 2;
    }

    public final void LLIIII() {
        C0XX1 c0xx1;
        List<C854340XWr> listLIZIZ;
        HomePageControllerSetting.LIZ.getClass();
        C0XX1 c0xx1LIZ = HomePageControllerSetting.LIZ();
        this.d = c0xx1LIZ;
        Boolean boolValueOf = null;
        if (c0xx1LIZ == null || c0xx1LIZ.LIZIZ() == null || ((c0xx1 = this.d) != null && (listLIZIZ = c0xx1.LIZIZ()) != null && listLIZIZ.size() == 0)) {
            this.d = HomePageControllerSetting.LIZIZ;
        }
        C0XX1 c0xx12 = this.d;
        if (c0xx12 != null) {
            boolValueOf = Boolean.valueOf(LLI(c0xx12));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open initComponentsManager res ");
        sb.append(boolValueOf);
        ALog.i("MPFHPCComponent", StringBuilderCache.release(sb));
    }

    @Override // X.C0XXT
    public final void Ob1(MPFHomeControllerGuideComponent$controllerStateListener$1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.i).remove(listener);
    }

    @Override // X.C0XXT
    public final void ck1(String bizId) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        this.o.add(bizId);
    }

    @Override // X.C0XXT
    public final void pt0(InterfaceC854330XWq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.i).add(listener);
    }

    @Override // X.C0XXT
    public final void ie(String exitMethod) {
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        this.r = true;
        this.q = exitMethod;
        Dialog dialog = this.f;
        if (dialog != null) {
            dialog.cancel();
        }
    }

    @Override // X.C0XXT
    public final void B21(C854580XXp callback) {
        boolean z;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.a) {
            if (this.e.d.size() >= s) {
                z = true;
            } else {
                z = false;
            }
            callback.onResult(z);
            return;
        }
        Task.callInBackground(new ACallableS407S0100000_20(this, 17)).continueWith(new AContinuationS306S0200000_20(this, callback, 0), Task.UI_THREAD_EXECUTOR);
    }

    public final void LLFZ(C0XX1 c0xx1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ensureInitComponents ");
        sb.append(this.a);
        ALog.i("MPFHPCComponent", StringBuilderCache.release(sb));
        if (c0xx1 != null && !this.a) {
            Boolean boolValueOf = Boolean.valueOf(LLI(c0xx1));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ensureInitComponents ");
            sb2.append(boolValueOf);
            ALog.i("MPFHPCComponent", StringBuilderCache.release(sb2));
        }
    }

    @Override // X.C0XXT
    public final void open(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            if (!this.a) {
                Task.callInBackground(new ACallableS407S0100000_20(this, 15)).continueWith(new AContinuationS94S1100000_20(this, enterMethod, 0), Task.UI_THREAD_EXECUTOR);
                return;
            } else {
                LLII(enterMethod);
                return;
            }
        }
        if (!this.a) {
            Task.call(new ACallableS407S0100000_20(this, 16)).continueWith(new AContinuationS94S1100000_20(this, enterMethod, 1), Task.UI_THREAD_EXECUTOR);
        } else {
            Task.call(new ACallableS11S1100000_20(this, enterMethod, 1), Task.UI_THREAD_EXECUTOR);
        }
    }

    public final boolean LLI(C0XX1 c0xx1) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Fragment fragment;
        Map<String, Object> linkedHashMap;
        if (c0xx1 == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initComponentsManager ");
        sb.append(this.a);
        ALog.i("MPFHPCComponent", StringBuilderCache.release(sb));
        if (this.a) {
            return false;
        }
        List<C854340XWr> listLIZIZ = c0xx1.LIZIZ();
        if (listLIZIZ != null) {
            for (C854340XWr c854340XWr : listLIZIZ) {
                List<C0XHQ> listLIZIZ2 = c854340XWr.LIZIZ();
                if (listLIZIZ2 != null) {
                    for (C0XHQ c0xhq : listLIZIZ2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("initModuleComponents, ");
                        sb2.append(c0xhq.LIZIZ());
                        ALog.i("MPFHPCComponent", StringBuilderCache.release(sb2));
                        RenamedArrayMap<String, Class<? extends AbstractC854350XWs>> renamedArrayMap = C0XXZ.LIZ;
                        String businessType = c0xhq.LIZJ();
                        Intrinsics.checkNotNullParameter(businessType, "businessType");
                        Class<? extends AbstractC854350XWs> cls = C0XXZ.LIZ.get(businessType);
                        if (cls != null && (fragment = getFragment()) != null) {
                            String strLIZJ = c854340XWr.LIZJ();
                            String strLIZIZ = c0xhq.LIZIZ();
                            String strLIZJ2 = c0xhq.LIZJ();
                            C0XXC c0xxcLIZ = c0xhq.LIZ();
                            if (c0xxcLIZ != null) {
                                linkedHashMap = c0xxcLIZ.LJIIJJI();
                            } else {
                                linkedHashMap = new LinkedHashMap<>();
                            }
                            AbstractC854350XWs abstractC854350XWsNewInstance = cls.getConstructor(C0XX2.class).newInstance(new C0XX2(fragment, strLIZJ, strLIZIZ, strLIZJ2, linkedHashMap));
                            if (abstractC854350XWsNewInstance.LIZ() && LIZIZ(c0xhq.LIZIZ()) == null) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("load module components, ");
                                sb3.append(c0xhq.LIZIZ());
                                ALog.i("MPFHPCComponent", StringBuilderCache.release(sb3));
                                C0XSF c0xsf = this.e;
                                String strLIZIZ2 = c0xhq.LIZIZ();
                                Intrinsics.checkNotNull(abstractC854350XWsNewInstance);
                                c0xsf.LIZ(strLIZIZ2, abstractC854350XWsNewInstance);
                            }
                        }
                    }
                }
            }
        }
        this.a = true;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02af  */
    /* JADX WARN: Type inference failed for: r5v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLII(java.lang.String r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 869
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFHomePageControllerComponent.LLII(java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LJ(C0XXT.class, this, activity);
            return;
        }
        if (i == 102) {
            C1BKP c1bkpLIZ = C858800Xfn.LIZ("homepage_home");
            if (c1bkpLIZ != null) {
                c1bkpLIZ.LJFF((AbstractC2208801BQd) this.j.getValue());
            }
            ((AbstractC21633419ej) this.k.getValue()).rl1(getActivity(), new AObserverS250S0100000_20(this, 26));
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.kf1(this.l);
                return;
            }
            return;
        }
        if (i == 103) {
            Dialog dialog = this.f;
            if (dialog != null && dialog.isShowing()) {
                LJIJ();
                return;
            }
            return;
        }
        if (i == 104) {
            Dialog dialog2 = this.f;
            if (dialog2 != null && dialog2.isShowing()) {
                LJIIJJI();
                return;
            }
            return;
        }
        if (i == 105) {
            Dialog dialog3 = this.f;
            if (dialog3 != null) {
                dialog3.cancel();
            }
            ((ArrayList) this.i).clear();
            this.f = null;
            LJIIIZ();
            LIZJ();
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(C0XXT.class, this);
            C1BKP c1bkpLIZ2 = C858800Xfn.LIZ("homepage_home");
            if (c1bkpLIZ2 != null) {
                c1bkpLIZ2.LIZJ((AbstractC2208801BQd) this.j.getValue());
                return;
            }
            return;
        }
        if (i == 106) {
            Dialog dialog4 = this.f;
            if (dialog4 != null) {
                dialog4.cancel();
            }
            this.c = true;
        }
    }
}
