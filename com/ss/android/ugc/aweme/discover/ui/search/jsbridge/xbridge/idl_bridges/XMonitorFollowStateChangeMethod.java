package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges;

import X.AbstractC1124910fGo;
import X.C1166420gLl;
import X.InterfaceC1124920fGp;
import X.InterfaceC1124940fGr;
import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleObserver;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes19.dex */
public final class XMonitorFollowStateChangeMethod extends AbstractC1124910fGo implements StatefulMethod {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 162));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 163));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 164));
    public int f;

    @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod
    public final String getName() {
        return "monitorFollowStateChange";
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFollowEvent(final FollowStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        IBulletContainer iBulletContainer = (IBulletContainer) this.d.getValue();
        if (iBulletContainer != null) {
            iBulletContainer.onEvent(new IEvent(this, status) { // from class: X.0fHB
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
                    throw new UnsupportedOperationException("Method not decompiled: X.C1125140fHB.<init>(com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.XMonitorFollowStateChangeMethod, com.ss.android.ugc.aweme.profile.model.FollowStatus):void");
                }
            });
        }
    }

    public final void LIZJ(int i) {
        ComponentActivity componentActivity;
        ComponentActivity componentActivity2;
        if (this.f == i) {
            return;
        }
        if (i == 1) {
            EventBusWrapper.register(this);
            Context context = (Context) this.c.getValue();
            if ((context instanceof FragmentActivity) && (componentActivity2 = (ComponentActivity) context) != null) {
                componentActivity2.getLifecycle().addObserver((LifecycleObserver) this.e.getValue());
            }
        } else {
            EventBusWrapper.unregister(this);
            Context context2 = (Context) this.c.getValue();
            if ((context2 instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context2) != null) {
                componentActivity.getLifecycle().removeObserver((LifecycleObserver) this.e.getValue());
            }
        }
        this.f = i;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        int iIntValue;
        InterfaceC1124920fGp params = (InterfaceC1124920fGp) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            Number operation = params.getOperation();
            if (operation != null) {
                iIntValue = operation.intValue();
            } else {
                iIntValue = 0;
            }
            LIZJ(iIntValue);
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1124940fGr.class)), null, 2, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xmo", "h", "java/lang/Exception", ProfileManager.VERSION);
            C1166420gLl.LIZ(e, "monitorFollowStateChange");
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
