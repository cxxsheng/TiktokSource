package com.ss.android.ugc.aweme.homepage.operation.sync;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes.dex */
public final class HomeOperationSyncMsgStorage {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("home_operation_sync", 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((HomeOperationSyncMsgStorage$gson$2) new Function0<Gson>() { // from class: com.ss.android.ugc.aweme.homepage.operation.sync.HomeOperationSyncMsgStorage$gson$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Gson invoke() {
            return GsonProvider.CC.get().getGson();
        }
    });

    public static Map LIZ() {
        long jLongValue;
        Keva keva = LIZ;
        long j = keva.getLong("cmd_version", 0L);
        Map<String, ?> all = keva.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (StringsKt__StringsJVMKt.startsWith$default(key, "msg", false, 2, null)) {
                String strSubstring = key.substring(4);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strSubstring);
                if (longOrNull != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                if (jLongValue > j && (value instanceof String)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        return linkedHashMap;
    }
}
