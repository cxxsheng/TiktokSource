package com.bytedance.android.livesdk.message.interceptor;

import X.AbstractC1602990rhu;
import X.C2428109Wq;
import X.C2536909q8;
import X.InterfaceC1410460mhN;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.google.gson.Gson;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS81S1000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes25.dex */
public final class CommonFilterInterceptor implements IInterceptor {
    public static final CommonFilterInterceptor a = new CommonFilterInterceptor();
    public static final Map<String, String> b;
    public static final List<InterfaceC1410460mhN> c;

    static {
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        b = linkedHashMap;
        c = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1410460mhN[]{new InterfaceC1410460mhN() { // from class: X.0mhO
            @Override // X.InterfaceC1410460mhN
            public final String get(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return linkedHashMap.get(key);
            }
        }, new InterfaceC1410460mhN() { // from class: X.0mhM
            @Override // X.InterfaceC1410460mhN
            public final String get(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                Gson gson = C937190aO2.LIZ;
                return (String) C937180aO1.LJ(key, String.class, "", false);
            }
        }});
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IInterceptor
    public final boolean onMessage(IMessage msg) {
        AbstractC1602990rhu abstractC1602990rhu;
        CommonMessageData commonMessageData;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (((msg instanceof C2536909q8) || (msg instanceof C2428109Wq)) && (msg instanceof AbstractC1602990rhu) && (abstractC1602990rhu = (AbstractC1602990rhu) msg) != null && (commonMessageData = abstractC1602990rhu.baseMessage) != null) {
            String str = commonMessageData.msgProcessFilterK;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = commonMessageData.msgProcessFilterV;
            if (str3 != null) {
                str2 = str3;
            }
            if (str.length() != 0 && str2.length() != 0) {
                return !Intrinsics.areEqual(str2, SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.mapNotNull(CollectionsKt___CollectionsKt.asSequence(c), new ALambdaS81S1000000_30(str, 9))));
            }
        }
        return false;
    }
}
