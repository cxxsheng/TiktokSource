package com.ss.android.ugc.aweme.homepage.bubble;

import X.AbstractC1022140cb3;
import X.AbstractC21633419ej;
import X.AbstractC21647719h2;
import X.C1360070lO6;
import X.C1360080lO7;
import X.C1360090lO8;
import X.C1360100lO9;
import X.C1360120lOB;
import X.C1BN0;
import X.C1FKJ;
import X.C2208361BOl;
import X.InterfaceC1234520i7b;
import X.InterfaceC1352940lCb;
import X.InterfaceC2266531Dgm;
import Y.AObjectS166S0100000_29;
import Y.AObserverS259S0100000_29;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeExecutor;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.homepage.bubble.BubbleTabStatusManager;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.local_test.services.homepage.IHomepageDebugService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes24.dex */
public final class BubbleTabStatusManager implements InterfaceC2266531Dgm {
    public final Context LIZ;
    public final ConcurrentHashMap<String, Pair<Boolean, AbstractC1022140cb3>> LIZIZ;
    public final ConcurrentHashMap<String, List<InterfaceC1352940lCb>> LIZJ;
    public final Lazy LIZLLL;
    public final C1360070lO6 LJ;
    public final C1360080lO7 LJFF;
    public final C1360090lO8 LJI;
    public final AObserverS259S0100000_29 LJII;
    public final AObjectS166S0100000_29 LJIIIIZZ;

    @Override // X.InterfaceC2266531Dgm
    public final void onDestroy() {
        FragmentActivity fragmentActivity;
        Context context = this.LIZ;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            fragmentActivity.getLifecycle().removeObserver(this.LJ);
            CleanModeExecutor.INSTANCE.removeNonHolderCleanObserver(fragmentActivity, this.LJIIIIZZ);
        }
        AbstractC21633419ej abstractC21633419ej = (AbstractC21633419ej) this.LIZLLL.getValue();
        if (abstractC21633419ej != null) {
            AObserverS259S0100000_29 observer = this.LJII;
            Intrinsics.checkNotNullParameter(observer, "observer");
            abstractC21633419ej.b.removeObserver(observer);
        }
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.zM0(this.LJFF, "root");
        }
        C2208361BOl.LJI(this.LJI);
        EventBusWrapper.unregister(this);
    }

    @Subscribe
    public final void onTopTabScrollEndEvent(C1360120lOB event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ("onTopTabScrollEnd");
    }

    public final void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkTabStatus, source: ");
        sb.append(str);
        ALog.i("BubbleTabStatusManager", StringBuilderCache.release(sb));
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0lCa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean zBooleanValue;
                BubbleTabStatusManager bubbleTabStatusManager = this.a;
                for (Map.Entry<String, List<InterfaceC1352940lCb>> entry : bubbleTabStatusManager.LIZJ.entrySet()) {
                    String key = entry.getKey();
                    Pair<Boolean, AbstractC1022140cb3> pair = bubbleTabStatusManager.LIZIZ.get(key);
                    if (pair != null) {
                        zBooleanValue = pair.getFirst().booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    Pair<Boolean, AbstractC1022140cb3> pairLIZ = C1FKJ.LIZ(entry.getKey(), (AbstractC21647719h2) bubbleTabStatusManager.LIZLLL.getValue(), bubbleTabStatusManager.LIZ);
                    bubbleTabStatusManager.LIZIZ.put(key, pairLIZ);
                    if (zBooleanValue != pairLIZ.getFirst().booleanValue()) {
                        List<InterfaceC1352940lCb> list = bubbleTabStatusManager.LIZJ.get(key);
                        if (list != null) {
                            for (InterfaceC1352940lCb interfaceC1352940lCb : list) {
                                boolean zBooleanValue2 = pairLIZ.getFirst().booleanValue();
                                pairLIZ.getSecond();
                                interfaceC1352940lCb.LIZ(zBooleanValue2);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("是否能够展示气泡: ");
                                sb2.append(pairLIZ.getFirst().booleanValue());
                                sb2.append("\n原因：");
                                sb2.append(pairLIZ.getSecond());
                                StringBuilderCache.release(sb2);
                                IHomepageDebugService homepageDebugService = ((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).getHomepageDebugService();
                                if (homepageDebugService == null || homepageDebugService.isBubbleTabStatusToastSwitch()) {
                                }
                            }
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("checkTabStatus, tabId: ");
                        sb3.append(key);
                        sb3.append(" tabStatus change,\noldTabStatus: ");
                        sb3.append(zBooleanValue);
                        sb3.append(", \nnewTabStatus: ");
                        sb3.append(pairLIZ);
                        ALog.i("BubbleTabStatusManager", StringBuilderCache.release(sb3));
                    }
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0lO8, com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0i7b, X.0lO7] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0lO6, androidx.lifecycle.LifecycleObserver] */
    public BubbleTabStatusManager(Context context) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = new ConcurrentHashMap<>();
        this.LIZJ = new ConcurrentHashMap<>();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 369));
        this.LIZLLL = lazy;
        ?? r6 = new ByteXGenericLifecycleObserver() { // from class: X.0lO6
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                } else if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                this.a.LIZ("onMainActivityPause");
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                this.a.LIZ("onMainActivityResume");
            }
        };
        this.LJ = r6;
        ?? r4 = new InterfaceC1234520i7b() { // from class: X.0lO7
            @Override // X.InterfaceC1234520i7b
            public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                this.a.LIZ("onBottomTabChange");
            }
        };
        this.LJFF = r4;
        ?? r3 = new C1360100lO9() { // from class: X.0lO8
            @Override // com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent
            public final void LIZ(MultiTabChangeEvent.Reason reason, C781740Uen params) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                Intrinsics.checkNotNullParameter(params, "params");
                this.LIZ.LIZ("onTabMove");
            }
        };
        this.LJI = r3;
        AObserverS259S0100000_29 aObserverS259S0100000_29 = new AObserverS259S0100000_29(this, 84);
        this.LJII = aObserverS259S0100000_29;
        AObjectS166S0100000_29 aObjectS166S0100000_29 = new AObjectS166S0100000_29(this, 144);
        this.LJIIIIZZ = aObjectS166S0100000_29;
        ALog.d("MsgReachHandler-MPFHomeBubbleComponent", "tabStatusManager init");
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            fragmentActivity.getLifecycle().addObserver(r6);
            AbstractC21633419ej abstractC21633419ej = (AbstractC21633419ej) lazy.getValue();
            if (abstractC21633419ej != null) {
                abstractC21633419ej.rl1(fragmentActivity, aObserverS259S0100000_29);
            }
            CleanModeExecutor.INSTANCE.observeNonHolderClean(fragmentActivity, aObjectS166S0100000_29);
        }
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != 0) {
            mPFTabChangeAbility.yV(r4, "root");
        }
        C2208361BOl.LIZ(r3);
        EventBusWrapper.register(this);
    }

    @Override // X.InterfaceC2266531Dgm
    public final void A3(String tabId, InterfaceC1352940lCb listener) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        List<InterfaceC1352940lCb> list = this.LIZJ.get(tabId);
        if (list != null) {
            list.remove(listener);
        }
    }

    @Override // X.InterfaceC2266531Dgm
    public final void h6(String tabId, InterfaceC1352940lCb listener) {
        List<InterfaceC1352940lCb> list;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LIZJ.get(tabId) == null) {
            this.LIZJ.put(tabId, new ArrayList());
            this.LIZIZ.put(tabId, C1FKJ.LIZ(tabId, (AbstractC21647719h2) this.LIZLLL.getValue(), this.LIZ));
        }
        List<InterfaceC1352940lCb> list2 = this.LIZJ.get(tabId);
        if (list2 != null && !list2.contains(listener) && (list = this.LIZJ.get(tabId)) != null) {
            list.add(listener);
        }
    }
}
