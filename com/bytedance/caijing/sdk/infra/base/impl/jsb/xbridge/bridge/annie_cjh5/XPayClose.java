package com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.annie_cjh5;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.api.container.IBulletHelper;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class XPayClose extends IXPayBaseMethod {
    public final String h = "ttcjpay.close";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.h;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod
    public final void LIZ(Context context, JSONObject params, IXPayBaseMethod.AnonymousClass2 callback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        boolean zOptBoolean = params.optBoolean("disable_animation", false);
        try {
            IBulletHelper iBulletHelperLIZIZ = LIZIZ();
            if (iBulletHelperLIZIZ != null) {
                iBulletHelperLIZIZ.finishActivity(zOptBoolean);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.js.xb.br.ann16.xpa7", "calnat", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
