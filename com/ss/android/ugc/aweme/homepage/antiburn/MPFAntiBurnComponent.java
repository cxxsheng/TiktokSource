package com.ss.android.ugc.aweme.homepage.antiburn;

import X.AbstractC21633419ej;
import X.C039G;
import X.C0O4K;
import X.C1918820zvJ;
import X.C1BKQ;
import X.C1BN0;
import X.C1BRZ;
import X.C1BTA;
import X.C2209671BTm;
import X.C2209831BUc;
import X.C2254881D7j;
import X.C2254911D7m;
import X.C2254931D7o;
import X.C2254941D7p;
import X.C782350Ufm;
import X.C788130Up6;
import X.InterfaceC1234520i7b;
import X.InterfaceC1340580ksf;
import X.InterfaceC2207741BMb;
import X.InterfaceC2210011BUu;
import X.InterfaceC2254961D7r;
import X.RunnableC2254891D7k;
import X.RunnableC2254901D7l;
import Y.AObserverS274S0100000_48;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.homepage.antiburn.AntiBurnFrequencyManager;
import com.ss.android.ugc.aweme.homepage.antiburn.ab.AntiBurnBugfixInitPublishIconExp;
import com.ss.android.ugc.aweme.main.experiment.AntiBurnTimeoutGrayExp;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class MPFAntiBurnComponent extends BaseComponent<ViewModel> implements InterfaceC2210011BUu {
    public static final /* synthetic */ Collection i;
    public final Lazy a = LazyKt__LazyJVMKt.lazy((MPFAntiBurnComponent$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.homepage.antiburn.MPFAntiBurnComponent$handler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "MPFAntiBurnComponent$handler$2_invoke");
            return transmitHandler;
        }
    });
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 262));
    public final AObserverS274S0100000_48 c = new AObserverS274S0100000_48(this, 5);
    public final C2254941D7p d = new InterfaceC1234520i7b() { // from class: X.1D7p
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            if (otherTabChangeInfo.LJ) {
                return;
            }
            this.a.LLIIIZ("onTopTabChange");
            this.a.LLIIII("onTopTabChange");
        }
    };
    public final C2254931D7o e = new InterfaceC1234520i7b() { // from class: X.1D7o
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            if (otherTabChangeInfo.LJ) {
                return;
            }
            this.a.LLIIIL("onBottomTabChange");
            this.a.LLII("onBottomTabChange");
        }
    };
    public final RunnableC2254901D7l f = RunnableC2254901D7l.a;
    public final RunnableC2254891D7k g = new Runnable() { // from class: X.1D7k
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C782350Ufm viewModel;
            MutableLiveData<Float> mutableLiveData;
            C1918820zvJ.LIZ.getClass();
            float fLIZ = C1918820zvJ.LIZ("bottom", true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("antiBurnBottomSelectedAlpha: ");
            sb.append(fLIZ);
            sb.append(", source: reduceBottomGrayRunnable");
            ALog.i("AntiBurnComponent", StringBuilderCache.release(sb));
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.c) != null) {
                mutableLiveData.setValue(Float.valueOf(fLIZ));
            }
            this.a.hu(fLIZ);
            AntiBurnFrequencyManager.LIZLLL("bottom");
            C0NHE.LIZ(fLIZ, "bottom");
        }
    };
    public final C2254911D7m h = new C1BRZ() { // from class: X.1D7m
        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.C1BRZ
        public final void onClick(View view) {
            String strCurrentShowTab;
            if (!(view instanceof InterfaceC2209031BRa)) {
                return;
            }
            String currentTabId = ((InterfaceC2209031BRa) view).getCurrentTabId();
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bottomTabClickListener, onClick: clickTabId = ");
            sb.append(currentTabId);
            sb.append(", currentTabId = ");
            sb.append(strCurrentShowTab);
            ALog.i("AntiBurnComponent", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(currentTabId, strCurrentShowTab)) {
                this.LIZ.LLIIIL("onBottomClickCurrentTab");
                this.LIZ.LLII("onBottomClickCurrentTab");
            } else {
                if (!Intrinsics.areEqual(currentTabId, "homepage_publish")) {
                    return;
                }
                this.LIZ.LLIIIL("onBottomClickCurrentTab");
            }
        }
    };

    static {
        ArrayList arrayList = new ArrayList(4);
        i = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(103, 0, State.ON_PAUSE, false, "onPause"));
        arrayList.add(new C0O4K(104, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return i;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFAntiBurnComponent";
    }

    public final Handler LLI() {
        return (Handler) this.a.getValue();
    }

    @Override // X.InterfaceC2210011BUu
    public final void aC0() {
        LLIIIZ("onClickCurrentTopTab");
        LLIIII("onClickCurrentTopTab");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onBottomHomeTabClickEvent(C1BKQ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LLIIIL("onBottomHomeTabClick");
        LLII("onBottomHomeTabClick");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEntranceTouchEvent(C2254881D7j event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ.getAction() == 0) {
            LLIIIZ("onEntranceTouch");
        }
    }

    public final void LLFZ(String str) {
        if (Intrinsics.areEqual(str, "top")) {
            QmiHandler.removeCallbacks2(LLI(), this.f);
            return;
        }
        if (Intrinsics.areEqual(str, "bottom")) {
            QmiHandler.removeCallbacks2(LLI(), this.g);
        } else {
            if (str != null) {
                return;
            }
            QmiHandler.removeCallbacks2(LLI(), this.f);
            QmiHandler.removeCallbacks2(LLI(), this.g);
        }
    }

    public final void hu(final float f) {
        if (((Boolean) AntiBurnBugfixInitPublishIconExp.LIZ.getValue()).booleanValue()) {
            C1BTA.LIZIZ.LJIILIIL(new Runnable() { // from class: X.1D7n
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C788130Up6 c788130Up6 = C788130Up6.LIZ;
                    FragmentActivity activity = this.a.getActivity();
                    c788130Up6.getClass();
                    InterfaceC2254961D7r interfaceC2254961D7r = (InterfaceC2254961D7r) C788130Up6.LJFF(InterfaceC2254961D7r.class, activity);
                    if (interfaceC2254961D7r != null) {
                        interfaceC2254961D7r.hu(f);
                    }
                }
            });
            return;
        }
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        InterfaceC2254961D7r interfaceC2254961D7r = (InterfaceC2254961D7r) C788130Up6.LJFF(InterfaceC2254961D7r.class, activity);
        if (interfaceC2254961D7r == null) {
            return;
        }
        interfaceC2254961D7r.hu(f);
    }

    public final void LLII(String str) {
        Integer numLIZJ = AntiBurnTimeoutGrayExp.LIZJ("bottom");
        if (AntiBurnTimeoutGrayExp.LIZ() && numLIZJ != null) {
            if (AntiBurnFrequencyManager.LIZIZ("bottom")) {
                ALog.i("AntiBurnComponent", "resumeBottomGray fail, isOverLimit: true");
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("postBottomReduceGrayRunnable: source = ");
            sb.append(str);
            sb.append(", post timeout = ");
            sb.append(numLIZJ);
            ALog.i("AntiBurnComponent", StringBuilderCache.release(sb));
            LLI().postDelayed(this.g, numLIZJ.intValue() * 1000);
        }
    }

    public final void LLIIII(String str) {
        Integer numLIZJ = AntiBurnTimeoutGrayExp.LIZJ("top");
        if (AntiBurnTimeoutGrayExp.LIZ() && numLIZJ != null) {
            if (AntiBurnFrequencyManager.LIZIZ("top")) {
                ALog.i("AntiBurnComponent", "reduceTopGray fail, isOverLimit: true");
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("postTopReduceGrayRunnable: source = ");
            sb.append(str);
            sb.append(", post timeout = ");
            sb.append(numLIZJ);
            ALog.i("AntiBurnComponent", StringBuilderCache.release(sb));
            LLI().postDelayed(this.f, numLIZJ.intValue() * 1000);
        }
    }

    public final void LLIIIL(String str) {
        C782350Ufm viewModel;
        MutableLiveData<Float> mutableLiveData;
        LLFZ("bottom");
        if (AntiBurnFrequencyManager.LIZIZ("bottom")) {
            ALog.i("AntiBurnComponent", "resumeBottomGray fail, isOverLimit: true");
            return;
        }
        C1918820zvJ.LIZ.getClass();
        float fLIZ = C1918820zvJ.LIZ("bottom", false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resumeBottomGray, source: ");
        sb.append(str);
        sb.append(", alpha: ");
        sb.append(fLIZ);
        ALog.i("AntiBurnComponent", StringBuilderCache.release(sb));
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.c) != null) {
            mutableLiveData.setValue(Float.valueOf(fLIZ));
        }
        hu(fLIZ);
    }

    public final void LLIIIZ(String str) {
        C2209671BTm viewModel;
        MutableLiveData<Float> mutableLiveData;
        LLFZ("top");
        if (AntiBurnFrequencyManager.LIZIZ("top")) {
            ALog.i("AntiBurnComponent", "resumeTopGray fail, isOverLimit: true");
            return;
        }
        C1918820zvJ.LIZ.getClass();
        float fLIZ = C1918820zvJ.LIZ("top", false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resumeTopGray, source: ");
        sb.append(str);
        sb.append(", alpha: ");
        sb.append(fLIZ);
        ALog.i("AntiBurnComponent", StringBuilderCache.release(sb));
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && (viewModel = topTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.j) != null) {
            mutableLiveData.setValue(Float.valueOf(fLIZ));
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i2, State state, Bundle bundle, C039G c039g, boolean z) {
        C782350Ufm viewModel;
        MutableLiveData<Float> mutableLiveData;
        C2209671BTm viewModel2;
        MutableLiveData<Float> mutableLiveData2;
        super.run(i2, state, bundle, c039g, z);
        if (i2 == 101) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(InterfaceC2210011BUu.class, this, activity);
            EventBusWrapper.register(this);
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.yV(this.d, "homepage_home");
            }
            C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility2 != null) {
                mPFTabChangeAbility2.yV(this.e, "root");
            }
            InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
            C2254911D7m clickListener = this.h;
            Intrinsics.checkNotNullParameter(clickListener, "clickListener");
            InterfaceC2207741BMb interfaceC2207741BMbLJFF = C2209831BUc.LJFF();
            if (interfaceC2207741BMbLJFF != null) {
                interfaceC2207741BMbLJFF.Wf1(clickListener);
            }
            ((AbstractC21633419ej) this.b.getValue()).ul1(getActivity(), this.c);
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null && (viewModel2 = topTabAbility.getViewModel()) != null && (mutableLiveData2 = viewModel2.j) != null) {
                C1918820zvJ.LIZ.getClass();
                mutableLiveData2.setValue(Float.valueOf(C1918820zvJ.LIZ("top", false)));
            }
            C1918820zvJ.LIZ.getClass();
            float fLIZ = C1918820zvJ.LIZ("bottom", false);
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.c) != null) {
                mutableLiveData.setValue(Float.valueOf(fLIZ));
            }
            hu(fLIZ);
            return;
        }
        if (i2 == 102) {
            LLIIII("onResume");
            LLII("onResume");
        } else if (i2 == 103) {
            LLFZ(null);
        } else if (i2 == 104) {
            LLFZ(null);
            EventBusWrapper.unregister(this);
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(InterfaceC2210011BUu.class, this);
        }
    }
}
