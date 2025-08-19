package com.ss.android.ugc.aweme.feed.quick.component.digg;

import X.C1062680deR;
import X.C10JK;
import X.C1328370kYy;
import X.C14C2;
import X.C14C3;
import X.C14C4;
import X.C21629419e5;
import X.C788780Uq9;
import X.InterfaceC1067880dmp;
import Y.ACallableS24S1100000_40;
import Y.AObjectS175S0100000_38;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.component.digg.GlobalDiggStateManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS565S0200000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes36.dex */
public final class GlobalDiggStateManager {
    public static final WeakHashMap<InterfaceC1067880dmp, C14C3> LIZ = new WeakHashMap<>();
    public static final WeakHashMap<InterfaceC1067880dmp, C14C4> LIZIZ = new WeakHashMap<>();
    public static final QLiveData<C10JK> LIZJ = new QLiveData<>();
    public static final C1328370kYy LIZLLL;
    public static final TransmitHandler LJ;

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0kYy] */
    static {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "GlobalDiggStateManager_<clinit>_mainHandler");
        LIZLLL = new Object() { // from class: X.0kYy
            @Subscribe
            public final void subscribeDiggUpdateEvent(C788780Uq9 c788780Uq9) {
                if (c788780Uq9 == null) {
                    return;
                }
                WeakHashMap<InterfaceC1067880dmp, C14C3> weakHashMap = GlobalDiggStateManager.LIZ;
                String aid = c788780Uq9.LIZ;
                Intrinsics.checkNotNullExpressionValue(aid, "aid");
                GlobalDiggStateManager.LIZ(aid, c788780Uq9.LIZIZ);
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void subscribeVisitorDiggEvent(C1328290kYq event) {
                Intrinsics.checkNotNullParameter(event, "event");
                boolean z = false;
                if (event.LIZ()) {
                    Object obj = event.LIZIZ;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                    Aweme aweme = (Aweme) obj;
                    WeakHashMap<InterfaceC1067880dmp, C14C3> weakHashMap = GlobalDiggStateManager.LIZ;
                    String aid = aweme.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    if (aweme.getUserDigg() == 1) {
                        z = true;
                    }
                    GlobalDiggStateManager.LIZ(aid, z);
                    return;
                }
                if (event.LIZ != 5) {
                    return;
                }
                Object obj2 = event.LIZIZ;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.ugc.aweme.visitor.api.VisitorEvent.LoginParams");
                Iterator<String> it = ((C1328320kYt) obj2).LIZ.iterator();
                while (it.hasNext()) {
                    GlobalDiggStateManager.LIZ(it.next(), false);
                }
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GlobalDiggStateManager_<clinit>_manHandler");
        LJ = transmitHandler;
    }

    public static void LIZJ(final Function0 function0) {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            function0.invoke();
        } else {
            LJ.post(new Runnable(function0) { // from class: X.14C5
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(function0, "function");
                    this.a = function0;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
    }

    public static void LIZLLL(InterfaceC1067880dmp interfaceC1067880dmp) {
        LifecycleObserver lifecycleObserver;
        if (interfaceC1067880dmp == null) {
            return;
        }
        WeakHashMap<InterfaceC1067880dmp, C14C3> weakHashMap = LIZ;
        if (weakHashMap.containsKey(interfaceC1067880dmp)) {
            C14C3 c14c3Remove = weakHashMap.remove(interfaceC1067880dmp);
            if (c14c3Remove != null && c14c3Remove.LIZIZ != null && (lifecycleObserver = c14c3Remove.LIZJ) != null) {
                c14c3Remove.LIZIZ.removeObserver(lifecycleObserver);
            }
            if (weakHashMap.isEmpty()) {
                C1328370kYy c1328370kYy = LIZLLL;
                if (EventBusWrapper.isRegistered(c1328370kYy)) {
                    EventBusWrapper.unregister(c1328370kYy);
                }
            }
        }
        LIZJ(new ALambdaS871S0100000_40(interfaceC1067880dmp, 126));
    }

    public static void LIZ(String str, boolean z) {
        Collection<C14C3> collectionValues = LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            try {
                ((C14C3) it.next()).LIZ.LIZIZ(SetsKt__SetsKt.hashSetOf(str), z);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.q.com3.dig1.glo12", "nodigsta1u", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.w("GlobalDiggStateManager", "notifyDiggStateUpdate but error", th);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.14C2] */
    public static void LIZIZ(final InterfaceC1067880dmp interfaceC1067880dmp, LifecycleOwner lifecycleOwner) {
        C14C2 c14c2;
        if (interfaceC1067880dmp == null) {
            return;
        }
        WeakHashMap<InterfaceC1067880dmp, C14C3> weakHashMap = LIZ;
        if (!weakHashMap.containsKey(interfaceC1067880dmp)) {
            Lifecycle lifecycle = null;
            if (lifecycleOwner != null && lifecycleOwner.getLifecycle() != null) {
                c14c2 = new ByteXGenericLifecycleObserver(interfaceC1067880dmp) { // from class: X.14C2
                    public final WeakReference<InterfaceC1067880dmp> a;

                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        InterfaceC1067880dmp interfaceC1067880dmp2 = this.a.get();
                        if (interfaceC1067880dmp2 != null) {
                            GlobalDiggStateManager.LIZLLL(interfaceC1067880dmp2);
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(interfaceC1067880dmp, "listener");
                        this.a = new WeakReference<>(interfaceC1067880dmp);
                    }
                };
            } else {
                c14c2 = null;
            }
            if (lifecycleOwner != null) {
                lifecycle = lifecycleOwner.getLifecycle();
            }
            weakHashMap.put(interfaceC1067880dmp, new C14C3(interfaceC1067880dmp, lifecycle, c14c2));
            if (c14c2 != null) {
                lifecycleOwner.getLifecycle().addObserver(c14c2);
            }
            C1328370kYy c1328370kYy = LIZLLL;
            if (!EventBusWrapper.isRegistered(c1328370kYy)) {
                EventBusWrapper.register(c1328370kYy);
            }
        }
        AObjectS175S0100000_38 aObjectS175S0100000_38 = new AObjectS175S0100000_38(interfaceC1067880dmp, 30);
        LIZIZ.put(interfaceC1067880dmp, new C14C4(interfaceC1067880dmp, aObjectS175S0100000_38));
        LIZJ(new ALambdaS565S0200000_40(lifecycleOwner, (LifecycleOwner) aObjectS175S0100000_38, (Observer<C10JK>) 15));
    }

    public static void LJ(String aid, C1062680deR state, String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Task.callInBackground(new ACallableS24S1100000_40(state, aid, 0));
        EventBusWrapper.post(new C788780Uq9(state.LIZIZ, aid));
        C21629419e5 c21629419e5 = new C21629419e5(13, aid);
        c21629419e5.LJIIL = enterMethod;
        c21629419e5.LIZLLL = enterFrom;
        EventBusWrapper.post(c21629419e5);
    }
}
