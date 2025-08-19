package com.ss.android.ugc.aweme.pay.service;

import X.InterfaceC19858112g4;
import X.InterfaceC19859512gI;
import android.content.Context;
import android.content.Intent;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class EmptyPayService implements IPayService {
    @Override // com.ss.android.ugc.aweme.pay.service.IPayService
    public final void LIZ(String wxAppId) {
        Intrinsics.checkNotNullParameter(wxAppId, "wxAppId");
        ExceptionMonitor.ensureNotReachHere("EmptyPayService initWalletSDKContext");
    }

    @Override // com.ss.android.ugc.aweme.pay.service.IPayService
    public final InterfaceC19859512gI LIZIZ(WeakReference<Context> weakReference, InterfaceC19858112g4 interfaceC19858112g4) {
        ExceptionMonitor.ensureNotReachHere("EmptyPayService newPayTransaction");
        return new InterfaceC19859512gI() { // from class: X.12gH
            @Override // X.InterfaceC19859512gI
            public final void LIZIZ(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.pay.service.IPayService
    public final void onWxIntent(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        ExceptionMonitor.ensureNotReachHere("EmptyPayService onWxIntent");
    }
}
