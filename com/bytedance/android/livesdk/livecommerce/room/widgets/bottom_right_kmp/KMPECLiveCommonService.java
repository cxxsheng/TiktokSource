package com.bytedance.android.livesdk.livecommerce.room.widgets.bottom_right_kmp;

import X.C0OY9;
import X.C19884812kN;
import X.C19884912kO;
import X.C624970OWm;
import X.C625010OWq;
import com.bytedance.kmp.shopping.live.common.IECLiveCommonService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class KMPECLiveCommonService implements IECLiveCommonService {
    public static volatile KMPECLiveCommonService LIZ;

    public static KMPECLiveCommonService LJJLIIJ() {
        if (LIZ == null) {
            synchronized (KMPECLiveCommonService.class) {
                if (LIZ == null) {
                    LIZ = new KMPECLiveCommonService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.kmp.shopping.live.common.IECLiveCommonService
    public final String getHost() {
        String strLJII;
        C625010OWq c625010OWq = C624970OWm.LIZ.LIZ;
        if (c625010OWq == null || (strLJII = c625010OWq.LJII()) == null) {
            return "";
        }
        return strLJII;
    }

    @Override // com.bytedance.kmp.shopping.live.common.IECLiveCommonService
    public final Object LJJIJL(String str, String str2, Map<String, String> map, Continuation<? super String> continuation) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            C19884812kN c19884812kNLIZ = C19884912kO.LIZ((String) entry.getKey(), (String) entry.getValue());
            if (c19884812kNLIZ != null) {
                arrayList.add(c19884812kNLIZ);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        String strBody = C0OY9.LJ(StringBuilderCache.release(sb), arrayList).body();
        Intrinsics.checkNotNullExpressionValue(strBody, "body(...)");
        return strBody;
    }
}
