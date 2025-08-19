package com.bytedance.timon.foundation.impl;

import X.C1243490iM4;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.foundation.interfaces.ILogger;
import com.bytedance.timon.foundation.interfaces.ITimonLogger;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class LocalTimonLogger implements ITimonLogger {
    public static volatile LocalTimonLogger LIZ;

    public static LocalTimonLogger LIZIZ() {
        if (LIZ == null) {
            synchronized (LocalTimonLogger.class) {
                if (LIZ == null) {
                    LIZ = new LocalTimonLogger();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timon.foundation.interfaces.ITimonLogger
    public final void LIZ(int i, String str, final Map map) {
        String strRelease;
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(map.keySet(), null, null, null, 0, null, new Function1<String, String>() { // from class: com.bytedance.timon.foundation.impl.LocalTimonLogger$report$paramsContent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(String str2) {
                String str3 = str2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str3);
                sb.append(':');
                sb.append((String) map.get(str3));
                return StringBuilderCache.release(sb);
            }
        }, 31, null);
        ILogger iLoggerLIZLLL = C1243490iM4.LIZLLL();
        StringBuilder sb = new StringBuilder("id=");
        sb.append(i);
        sb.append('(');
        sb.append(strJoinToString$default);
        sb.append(") ");
        if (str != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("withToken(");
            sb2.append(str);
            sb2.append(')');
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = null;
        }
        sb.append(strRelease);
        iLoggerLIZLLL.i("TimonLogger", sb.toString());
    }
}
