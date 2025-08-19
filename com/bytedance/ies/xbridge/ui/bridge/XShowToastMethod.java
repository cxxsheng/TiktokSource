package com.bytedance.ies.xbridge.ui.bridge;

import X.AbstractC1500780p33;
import X.C1500770p32;
import X.C1500790p34;
import X.C1500940p3J;
import android.content.Context;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostStyleUIDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.ToastBuilder;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.model.results.XDefaultResultModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class XShowToastMethod extends AbstractC1500780p33 {
    @Override // X.AbstractC1500780p33
    public final void LIZ(C1500770p32 params, C1500790p34 callback, XBridgePlatformType type) {
        XBaseRuntime instance;
        IHostStyleUIDepend iHostStyleUIDepend;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        Context context = (Context) provideContext(Context.class);
        if (context == null) {
            callback.LIZ();
            return;
        }
        String str = params.LIZ;
        Boolean boolShowToast = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("message");
            str = null;
        }
        String str2 = params.LIZIZ;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("type");
            str2 = null;
        }
        ToastBuilder toastBuilder = new ToastBuilder(context, str, str2, params.LIZJ, null, null);
        XBaseRuntime xBaseRuntime = (XBaseRuntime) provideContext(XBaseRuntime.class);
        if ((xBaseRuntime != null && (iHostStyleUIDepend = xBaseRuntime.LJFF) != null) || ((instance = XBaseRuntime.Companion.getINSTANCE()) != null && (iHostStyleUIDepend = instance.LJFF) != null)) {
            boolShowToast = iHostStyleUIDepend.showToast(toastBuilder);
        }
        if (!Intrinsics.areEqual(boolShowToast, Boolean.TRUE)) {
            new C1500940p3J().showToast(toastBuilder);
        }
        callback.LIZIZ(new XDefaultResultModel(), "");
    }
}
