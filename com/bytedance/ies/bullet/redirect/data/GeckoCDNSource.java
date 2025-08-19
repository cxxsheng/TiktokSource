package com.bytedance.ies.bullet.redirect.data;

import X.C1531410pqS;
import X.C2305251F5c;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.settings.data.IBulletSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class GeckoCDNSource {
    public String LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(158));

    public final String LIZ() {
        Object objCreateFailure;
        String strLIZ;
        C2305251F5c annieXRedirectConfig;
        try {
            IBulletSettings iBulletSettings = (IBulletSettings) this.LIZIZ.getValue();
            if ((iBulletSettings == null || (annieXRedirectConfig = iBulletSettings.getAnnieXRedirectConfig()) == null || (strLIZ = annieXRedirectConfig.LIZ()) == null) && (strLIZ = this.LIZ) == null) {
                strLIZ = "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/cdn/api/scheme_config/api.roma.config.json";
            }
            String string = Uri.parse(strLIZ).buildUpon().appendQueryParameter("sdkVersion", ProfileManager.VERSION).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "uriBuilder.build().toString()");
            objCreateFailure = C1531410pqS.LIZ(string);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.red8.dat.gec27", "gur", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "";
        }
        return (String) objCreateFailure;
    }
}
