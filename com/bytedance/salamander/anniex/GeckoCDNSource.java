package com.bytedance.salamander.anniex;

import X.C0IIZ;
import X.C1531410pqS;
import X.C21286518Bw;
import X.C21286618Bx;
import X.C2305421F5t;
import X.C468330IIa;
import X.C471200ITb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.salamander.adapter.SLThread;
import kotlin.jvm.internal.ALambdaS233S0300000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class GeckoCDNSource {
    public String LIZ;

    public final String LIZ() {
        try {
            String str = this.LIZ;
            if (str == null) {
                str = "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/cdn/api/scheme_config/api.roma.config.json";
            }
            C21286518Bw c21286518BwLIZ = C21286618Bx.LIZ(str);
            Intrinsics.checkNotNull(c21286518BwLIZ);
            Intrinsics.checkNotNull(c21286518BwLIZ);
            c21286518BwLIZ.LJ("sdkVersion", ProfileManager.VERSION);
            String url = c21286518BwLIZ.LIZLLL();
            Intrinsics.checkNotNullParameter(url, "url");
            String strAddCommonParamsForCDNMultiVersionURL = GeckoXAdapter.Companion.addCommonParamsForCDNMultiVersionURL(C1531410pqS.LIZ(url));
            if (strAddCommonParamsForCDNMultiVersionURL == null) {
                return "";
            }
            return strAddCommonParamsForCDNMultiVersionURL;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sal1.ann1.gec27", "gur", "java/lang/Throwable", ProfileManager.VERSION);
            return "";
        }
    }

    public final void LIZIZ(C0IIZ<C2305421F5t> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C468330IIa c468330IIa = new C468330IIa(callback);
        SLThread.Companion companion = SLThread.LIZ;
        ALambdaS233S0300000_10 aLambdaS233S0300000_10 = new ALambdaS233S0300000_10(this, (GeckoCDNSource) callback, (C0IIZ<C2305421F5t>) c468330IIa, (C468330IIa) 1);
        C471200ITb c471200ITb = C471200ITb.LIZLLL;
        Intrinsics.checkNotNull(c471200ITb, "null cannot be cast to non-null type com.bytedance.salamander.adapter.Queue");
        companion.runOnThread(0.0d, c471200ITb, aLambdaS233S0300000_10);
    }
}
