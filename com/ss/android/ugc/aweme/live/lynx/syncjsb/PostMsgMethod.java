package com.ss.android.ugc.aweme.live.lynx.syncjsb;

import X.AbstractC1510460pIf;
import X.C1510510pIk;
import X.C513001sT;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.poi.PoiLiveServiceDelegate;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS488S0000000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PostMsgMethod extends AbstractC1510460pIf {
    @Override // X.AbstractC1510460pIf
    public final String LIZJ() {
        return "postLiveLifeMsg";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostMsgMethod(String uniqueKey) {
        super(uniqueKey);
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.Collection, java.util.List] */
    @Override // X.AbstractC1510460pIf
    public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        JsonObject jsonObjectPostMsg = PoiLiveServiceDelegate.LJIL().postMsg(C1510510pIk.LIZLLL(data, "eventName"), C1510510pIk.LJ(C1510510pIk.LIZJ(MiPushMessage.KEY_EXTRA, data), new ALambdaS915S0100000_31(this, 182)), C1510510pIk.LJ(C1510510pIk.LIZJ("params", data), null), AFLambdaS488S0000000_31.get$arr$(11));
        if (jsonObjectPostMsg.get("status").getAsInt() == 0) {
            return AbstractC1510460pIf.LIZIZ(null);
        }
        Pair[] pairArr = new Pair[1];
        JsonElement jsonElement = jsonObjectPostMsg.get("data");
        if (jsonElement == null) {
            str = "";
        } else {
            ?? LJII = C513001sT.LJII(jsonElement);
            boolean z = !LJII.isEmpty();
            str = LJII;
            if (!z) {
                ?? LJI = C513001sT.LJI(jsonElement);
                boolean z2 = !LJI.isEmpty();
                str = LJI;
                if (!z2) {
                    String string = jsonElement.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    str = string;
                }
            }
        }
        pairArr[0] = TuplesKt.to("data", str);
        return AbstractC1510460pIf.LIZLLL(this, MapsKt__MapsKt.mutableMapOf(pairArr), 1);
    }
}
