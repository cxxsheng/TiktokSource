package com.bytedance.caijing.sdk.infra.base.impl.alipay;

import android.app.Activity;
import android.os.Bundle;
import com.alipay.sdk.app.AuthTask;
import com.alipay.sdk.app.OpenAuthTask;
import com.alipay.sdk.app.PayTask;
import com.bytedance.caijing.sdk.infra.base.api.alipay.AliPayAuthCallback;
import com.bytedance.caijing.sdk.infra.base.api.alipay.AliPayService;
import com.bytedance.caijing.sdk.infra.base.api.alipay.OpenAuthTaskCallBack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class AliPayServiceImpl implements AliPayService {
    @Override // com.bytedance.caijing.sdk.infra.base.api.alipay.AliPayService
    public final boolean isDuplex(int i) {
        return 5000 == i;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.alipay.AliPayService
    public final boolean isNotInstalled(int i) {
        return 4001 == i;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.alipay.AliPayService
    public final boolean isOk(int i) {
        return 9000 == i;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.alipay.AliPayService
    public final boolean isSysErr(int i) {
        return 4000 == i;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.alipay.AliPayService
    public final Object createPayTask(Activity activity) {
        return new PayTask(activity);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.alipay.AliPayService
    public final String getVersion(Object obj) {
        PayTask payTask;
        if (!(obj instanceof PayTask) || (payTask = (PayTask) obj) == null) {
            return null;
        }
        return payTask.getVersion();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.alipay.AliPayService
    public final String executePay(Object obj, String str, boolean z) {
        PayTask payTask;
        if (!(obj instanceof PayTask) || (payTask = (PayTask) obj) == null) {
            return null;
        }
        return payTask.pay(str, z);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.alipay.AliPayService
    public final void authAlipay(final Activity activity, final String str, final boolean z, final AliPayAuthCallback aliPayAuthCallback) {
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: com.bytedance.caijing.sdk.infra.base.impl.alipay.AliPayServiceImpl$authAlipay$authRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Map<String, String> mapAuthV2 = new AuthTask(activity).authV2(str, z);
                AliPayAuthCallback aliPayAuthCallback2 = aliPayAuthCallback;
                if (aliPayAuthCallback2 != null) {
                    aliPayAuthCallback2.onAuthResult(mapAuthV2);
                }
            }
        }));
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.alipay.AliPayService
    public final void openAuthTaskExecute(Activity activity, String scheme, Map<String, String> map, final OpenAuthTaskCallBack openAuthTaskCallBack) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        new OpenAuthTask(activity).execute(scheme, OpenAuthTask.BizType.Deduct, map, new OpenAuthTask.Callback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.alipay.AliPayServiceImpl.openAuthTaskExecute.1
            @Override // com.alipay.sdk.app.OpenAuthTask.Callback
            public final void onResult(int i, String str, Bundle bundle) {
                OpenAuthTaskCallBack openAuthTaskCallBack2 = openAuthTaskCallBack;
                if (openAuthTaskCallBack2 != null) {
                    openAuthTaskCallBack2.onResult(i, str, bundle);
                }
            }
        }, true);
    }
}
