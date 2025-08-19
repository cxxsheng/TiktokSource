package com.ss.android.ugc.aweme.bullet.bridge.common;

import X.AbstractC1506330pC0;
import X.C1349560l79;
import X.C1349570l7A;
import X.C556160Lkp;
import X.RunnableC1349580l7B;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.bullet.bridge.common.UserFollowMethod;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.musicprovider.util.RunOnThreadKt;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class UserFollowMethod extends AbstractC1506330pC0 {
    public static final String g = C1349560l79.class.getSimpleName();
    public final String a;
    public final C1349570l7A b;
    public final boolean c;
    public boolean d;
    public boolean e;
    public final RunnableC1349580l7B f;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        EventBusWrapper.unregister(this.b);
        try {
            RunOnThreadKt.LIZ(new ALambdaS553S0200000_28(getContext(), this, 15));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.br.com.use37", "odes", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        super.release();
        EventBusWrapper.unregister(this.b);
        if (this.d) {
            if (!this.e) {
                ThreadUtils.LIZ(this.f);
            }
            Object context = getContext();
            if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.removeObserver(this);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0l7B] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0l7A] */
    public UserFollowMethod(ContextProviderFactory contextProviderFactory) {
        boolean zHitJsbMemoryOptimization;
        IBulletService iBulletService;
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "userFollowStatusChange";
        final WeakReference weakReference = new WeakReference(this);
        this.b = new Object(weakReference) { // from class: X.0l7A
            public final WeakReference<UserFollowMethod> LIZ;

            {
                Intrinsics.checkNotNullParameter(weakReference, "userFollowMethodRef");
                this.LIZ = weakReference;
            }

            @Subscribe
            public final void onFollowStatusChanged(FollowStatus event) throws JSONException {
                String userId;
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.getFollowFrom() == hashCode() || (userId = event.getUserId()) == null) {
                    return;
                }
                int i = 1;
                if (event.getFollowStatus() != 1) {
                    i = 0;
                }
                UserFollowMethod userFollowMethod = this.LIZ.get();
                if (userFollowMethod != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("user_id", userId);
                    jSONObject.put("follow_stat", i);
                    userFollowMethod.sendEvent("H5_userFollowStatusChange", jSONObject);
                }
            }
        };
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iBulletService = (IBulletService) serviceManager.getService(IBulletService.class)) != null) {
            zHitJsbMemoryOptimization = iBulletService.hitJsbMemoryOptimization();
        } else {
            zHitJsbMemoryOptimization = true;
        }
        this.c = zHitJsbMemoryOptimization;
        this.e = true;
        if (!zHitJsbMemoryOptimization) {
            try {
                RunOnThreadKt.LIZ(new ALambdaS553S0200000_28(getContext(), this, 14));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.br.com.use37", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        EventBusWrapper.register(this.b);
        this.f = new Runnable() { // from class: X.0l7B
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LifecycleOwner lifecycleOwner;
                Lifecycle lifecycle;
                Object context = this.a.getContext();
                if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                    lifecycle.addObserver(this.a);
                }
            }
        };
    }

    @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
    public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
        int i;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i2 = 1;
        if (!this.d && this.c) {
            this.d = true;
            Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            Thread looperThread = null;
            if (looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper != null) {
                looperThread = ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
            }
            boolean zAreEqual = Intrinsics.areEqual(looperThread, ThreadMethodProxy.currentThread());
            this.e = zAreEqual;
            if (zAreEqual) {
                Object context = getContext();
                if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                    lifecycle.addObserver(this);
                }
            } else {
                ThreadUtils.runOnUiThread(this.f);
            }
        }
        String strOptString = params.optString("user_id", "");
        int iOptInt = params.optInt("follow_stat", -1);
        Intrinsics.checkNotNull(strOptString);
        if (strOptString.length() != 0 && iOptInt != -1) {
            IUserService iUserService = C556160Lkp.LIZ;
            if (iOptInt == 1) {
                i = 1;
            } else {
                i = 0;
            }
            FollowStatus followStatus = new FollowStatus(strOptString, i);
            followStatus.setFollowFrom(hashCode());
            iUserService.LJJII(followStatus);
            if (iOptInt != 1) {
                i2 = 0;
            }
            User user = new User();
            user.setUid(strOptString);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(g);
            sb.append('_');
            sb.append(hashCode());
            StringBuilderCache.release(sb);
            iUserService.LJJJLZIJ(i2, user);
            callback.onComplete(new JSONObject());
            return;
        }
        callback.onError(-1, "param illegal");
    }
}
