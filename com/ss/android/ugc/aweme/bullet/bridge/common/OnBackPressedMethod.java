package com.ss.android.ugc.aweme.bullet.bridge.common;

import X.AbstractC1506330pC0;
import X.C1517820pUX;
import X.InterfaceC537170KvI;
import X.RunnableC1517810pUW;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.ALambdaS175S0101000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class OnBackPressedMethod extends AbstractC1506330pC0 {
    public final C1517820pUX a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public final RunnableC1517810pUW e;

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "onBackPressed";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        IBulletActivityWrapper activityWrapper = getActivityWrapper();
        if (activityWrapper != null) {
            activityWrapper.LJ(this.a);
        }
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        super.release();
        if (this.c) {
            if (!this.d) {
                ThreadUtils.LIZ(this.e);
            }
            Object context = getContext();
            if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.removeObserver(this);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0pUW] */
    public OnBackPressedMethod(ContextProviderFactory contextProviderFactory) {
        boolean zHitJsbMemoryOptimization;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        IBulletService iBulletService;
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = new C1517820pUX();
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iBulletService = (IBulletService) serviceManager.getService(IBulletService.class)) != null) {
            zHitJsbMemoryOptimization = iBulletService.hitJsbMemoryOptimization();
        } else {
            zHitJsbMemoryOptimization = true;
        }
        this.b = zHitJsbMemoryOptimization;
        this.d = true;
        if (!zHitJsbMemoryOptimization) {
            Object context = getContext();
            if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.addObserver(this);
            }
        }
        this.e = new Runnable() { // from class: X.0pUW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LifecycleOwner lifecycleOwner2;
                Lifecycle lifecycle2;
                Object context2 = this.a.getContext();
                if ((context2 instanceof LifecycleOwner) && (lifecycleOwner2 = (LifecycleOwner) context2) != null && (lifecycle2 = lifecycleOwner2.getLifecycle()) != null) {
                    lifecycle2.addObserver(this.a);
                }
            }
        };
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Thread looperThread;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        if (!this.c && this.b) {
            this.c = true;
            Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            if (looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper != null) {
                looperThread = ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
            } else {
                looperThread = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(looperThread, ThreadMethodProxy.currentThread());
            this.d = zAreEqual;
            if (zAreEqual) {
                Object context = getContext();
                if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                    lifecycle.addObserver(this);
                }
            } else {
                ThreadUtils.runOnUiThread(this.e);
            }
        }
        int iOptInt = params.optInt("actionType", 0);
        if (iOptInt == 0) {
            IBulletActivityWrapper activityWrapper = getActivityWrapper();
            if (activityWrapper != null && activityWrapper.LIZIZ().contains(this.a)) {
                activityWrapper.LJ(this.a);
            }
        } else {
            IBulletActivityWrapper activityWrapper2 = getActivityWrapper();
            if (activityWrapper2 != null) {
                if (!activityWrapper2.LIZIZ().contains(this.a)) {
                    activityWrapper2.LIZLLL(this.a);
                }
                this.a.a = new ALambdaS175S0101000_31(this, iOptInt, 1);
            }
        }
        iReturn.onSuccess(null);
    }
}
