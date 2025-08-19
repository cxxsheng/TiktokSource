package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet;

import X.AbstractC1506330pC0;
import X.C1166420gLl;
import X.InterfaceC537170KvI;
import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class MonitorFollowStateChangeMethod extends AbstractC1506330pC0 {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public int d;

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "monitorFollowStateChange";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFollowEvent(final FollowStatus status) {
        IBulletContainer iBulletContainer;
        Intrinsics.checkNotNullParameter(status, "status");
        IContextProvider iContextProvider = (IContextProvider) this.b.getValue();
        if (iContextProvider != null && (iBulletContainer = (IBulletContainer) iContextProvider.provideInstance()) != null) {
            iBulletContainer.onEvent(new IEvent(this, status) { // from class: X.0fHA
                public final Object LIZ;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "onFollowStateChange";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZ;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
                {
                    /*
                        r3 = this;
                        r3.<init>()
                        org.json.JSONObject r2 = new org.json.JSONObject
                        r2.<init>()
                        int r1 = r5.getFollowStatus()
                        r4.getClass()
                        if (r1 == 0) goto L3c
                        r0 = 1
                        if (r1 == r0) goto L39
                        r0 = 2
                        if (r1 == r0) goto L36
                        r0 = 4
                        if (r1 != r0) goto L3c
                        java.lang.String r1 = "requested"
                    L1c:
                        java.lang.String r0 = "follow_str"
                        r2.put(r0, r1)
                        java.lang.String r1 = "user_id"
                        java.lang.String r0 = r5.getUserId()
                        r2.put(r1, r0)
                        java.lang.String r1 = "sec_user_id"
                        java.lang.String r0 = r5.getSecUserId()
                        r2.put(r1, r0)
                        r3.LIZ = r2
                        return
                    L36:
                        java.lang.String r1 = "double_follow"
                        goto L1c
                    L39:
                        java.lang.String r1 = "followed"
                        goto L1c
                    L3c:
                        java.lang.String r1 = "unfollow"
                        goto L1c
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1125130fHA.<init>(com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.MonitorFollowStateChangeMethod, com.ss.android.ugc.aweme.profile.model.FollowStatus):void");
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MonitorFollowStateChangeMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(contextProviderFactory, 152));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(contextProviderFactory, 153));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 154));
    }

    public final void LIZIZ(int i) {
        ComponentActivity componentActivity;
        ComponentActivity componentActivity2;
        if (this.d == i) {
            return;
        }
        Context context = null;
        if (i == 1) {
            EventBusWrapper.register(this);
            IContextProvider iContextProvider = (IContextProvider) this.a.getValue();
            if (iContextProvider != null) {
                context = (Context) iContextProvider.provideInstance();
            }
            if ((context instanceof FragmentActivity) && (componentActivity2 = (ComponentActivity) context) != null) {
                componentActivity2.getLifecycle().addObserver((LifecycleObserver) this.c.getValue());
            }
        } else {
            EventBusWrapper.unregister(this);
            IContextProvider iContextProvider2 = (IContextProvider) this.a.getValue();
            if (iContextProvider2 != null) {
                context = (Context) iContextProvider2.provideInstance();
            }
            if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
                componentActivity.getLifecycle().removeObserver((LifecycleObserver) this.c.getValue());
            }
        }
        this.d = i;
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            LIZIZ(params.optInt("operation"));
            iReturn.onSuccess(new JSONArray());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.bul.mon34", "h", "java/lang/Exception", ProfileManager.VERSION);
            C1166420gLl.LIZ(e, "monitorFollowStateChange");
            iReturn.onFailed(0, e.getMessage());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
