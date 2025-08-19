package com.bytedance.ies.ugc.aweme.tempo.impl;

import X.C1001050c32;
import X.C1001060c33;
import X.InterfaceC1002360c59;
import X.InterfaceC1868850yci;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.evil.EvilView;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.Params;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class ETKitHelper {
    public final EvilView LIZ;
    public final C1001060c33 LIZIZ;

    public ETKitHelper(EvilView evilView) {
        this.LIZ = evilView;
        C1001050c32 c1001050c32 = new C1001050c32(null);
        c1001050c32.LIZ(new InterfaceC1002360c59() { // from class: X.0cQY
            @Override // X.InterfaceC1002360c59
            public final void LIZ(Context context, C1002320c55 trackModel) {
                String url;
                Intrinsics.checkNotNullParameter(trackModel, "trackModel");
                Params params = trackModel.LIZIZ;
                EvilView evilView2 = this.LIZ.LIZ;
                if (evilView2 != null) {
                    url = evilView2.getUrl();
                } else {
                    url = null;
                }
                params.put("url", url);
            }
        });
        this.LIZIZ = c1001050c32.LIZIZ();
        evilView.LJI(new InterfaceC1868850yci() { // from class: X.0cQZ
            @Override // X.InterfaceC1868850yci
            public final void LIZJ(String str, C1017240cT9 loadResult, JSONObject metricsInfo) {
                Intrinsics.checkNotNullParameter(loadResult, "loadResult");
                Intrinsics.checkNotNullParameter(metricsInfo, "metricsInfo");
            }

            @Override // X.InterfaceC1868850yci
            public final void LIZIZ(C1017240cT9 loadResult) {
                Intrinsics.checkNotNullParameter(loadResult, "loadResult");
                this.LIZ.LIZIZ.LIZ("tempo_load_result", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", "false")));
            }

            @Override // X.InterfaceC1868850yci
            public final void LIZ(String str, C1017240cT9 loadResult, JSONObject metricsInfo) {
                Intrinsics.checkNotNullParameter(loadResult, "loadResult");
                Intrinsics.checkNotNullParameter(metricsInfo, "metricsInfo");
                C1001060c33 c1001060c33 = this.LIZ.LIZIZ;
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("status", "true");
                if (str == null) {
                    str = "";
                }
                pairArr[1] = TuplesKt.to("url", str);
                pairArr[2] = TuplesKt.to("metrics", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(metricsInfo));
                c1001060c33.LIZ("tempo_load_result", MapsKt__MapsKt.mutableMapOf(pairArr));
            }
        });
        ALambdaS907S0100000_23 aLambdaS907S0100000_23 = new ALambdaS907S0100000_23(this, 19);
        if (!evilView.i.contains(aLambdaS907S0100000_23)) {
            evilView.i.add(aLambdaS907S0100000_23);
        }
    }
}
