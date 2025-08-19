package com.bytedance.locallife.live.lynx.syncjsb;

import X.AbstractC1511000pJX;
import X.C02MG;
import X.C1511100pJh;
import X.InterfaceC1511230pJu;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS488S0000000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PostMsgMethod extends AbstractC1511000pJX {
    @Override // X.AbstractC1511000pJX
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
    @Override // X.AbstractC1511000pJX
    public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        String strLIZLLL = C1511100pJh.LIZLLL(data, "eventName");
        HashMap mapLIZJ = C1511100pJh.LIZJ(MiPushMessage.KEY_EXTRA, data);
        HashMap mapLIZJ2 = C1511100pJh.LIZJ("params", data);
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        JsonObject jsonObjectPostMsg = ((InterfaceC1511230pJu) LifeServiceManager.LIZ(InterfaceC1511230pJu.class)).postMsg(strLIZLLL, C1511100pJh.LJ(mapLIZJ, new ALambdaS915S0100000_31(this, 112)), C1511100pJh.LJ(mapLIZJ2, null), AFLambdaS488S0000000_31.get$arr$(4));
        if (jsonObjectPostMsg.get("status").getAsInt() == 0) {
            return AbstractC1511000pJX.LIZIZ(null);
        }
        Pair[] pairArr = new Pair[1];
        JsonElement jsonElement = jsonObjectPostMsg.get("data");
        if (jsonElement == null) {
            str = "";
        } else {
            ?? LJII = C02MG.LJII(jsonElement);
            boolean z = !LJII.isEmpty();
            str = LJII;
            if (!z) {
                ?? LJI = C02MG.LJI(jsonElement);
                boolean z2 = !LJI.isEmpty();
                str = LJI;
                if (!z2) {
                    String string = jsonElement.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "resultData.toString()");
                    str = string;
                }
            }
        }
        pairArr[0] = TuplesKt.to("data", str);
        return AbstractC1511000pJX.LIZLLL(this, MapsKt__MapsKt.mutableMapOf(pairArr), 1);
    }
}
