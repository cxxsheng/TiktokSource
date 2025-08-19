package com.ss.android.ugc.aweme.live.livehostimpl.compliance;

import X.C858660XfZ;
import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.common.serviceimpl.ComplianceSettingsServiceImpl;
import com.ss.android.ugc.aweme.live.livehostimpl.compliance.HandleChildCertificationResult;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HandleChildCertificationResult implements ByteXGenericLifecycleObserver {
    public static final HandleChildCertificationResult a = new HandleChildCertificationResult();
    public static final AtomicBoolean b = new AtomicBoolean(false);

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onCertificationActivityDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onCertificationActivityDestroy() {
        ComplianceServiceProvider.settingsService().LIZJ("HandleChildCertificationResult onCertificationActivityDestroy");
        if (b.getAndSet(false)) {
            ComplianceSettingsServiceImpl.LJIIIIZZ().LJ(new C858660XfZ(TokenEnum.CERTIFICATION_PAGE_DESTROY).LIZJ(), new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.live.livehostimpl.compliance.HandleChildCertificationResult.onCertificationActivityDestroy.1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            });
        }
    }

    @JvmStatic
    public static final void LIZ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        b.set(true);
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.isFinishing() || activity.isDestroyed()) {
                a.onCertificationActivityDestroy();
                return;
            }
        }
        if (context instanceof AppCompatActivity) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "HandleChildCertificationResult_deal");
            AsyncStackHandler.postAtFrontOfQueue(transmitHandler, new Runnable() { // from class: X.0jle
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Lifecycle lifecycle = ((ComponentActivity) context).getLifecycle();
                    HandleChildCertificationResult handleChildCertificationResult = HandleChildCertificationResult.a;
                    lifecycle.removeObserver(handleChildCertificationResult);
                    ((ComponentActivity) context).getLifecycle().addObserver(handleChildCertificationResult);
                }
            });
        }
    }
}
