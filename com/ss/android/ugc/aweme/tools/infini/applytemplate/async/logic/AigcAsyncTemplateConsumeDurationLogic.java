package com.ss.android.ugc.aweme.tools.infini.applytemplate.async.logic;

import X.InterfaceC428520GkR;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.ToolsUtilKt;
import com.ss.android.ugc.tools.template.AiTemplateAsyncConsumeDuration;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes2.dex */
public final class AigcAsyncTemplateConsumeDurationLogic implements InterfaceC428520GkR {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(883));

    @Override // X.InterfaceC428520GkR
    public final long LIZ(String str) {
        Long l;
        if (((ConcurrentHashMap) this.LIZ.getValue()).containsKey(str) && (l = (Long) ((ConcurrentHashMap) this.LIZ.getValue()).get(str)) != null) {
            long jLongValue = l.longValue();
            if (jLongValue > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[AigcTemplateAsyncComponent] getTemplateAIGCConsumeDuration hit cache ");
                sb.append(jLongValue);
                ToolsUtilKt.LJI(StringBuilderCache.release(sb));
                return jLongValue;
            }
        }
        long jLongValue2 = ((Number) AiTemplateAsyncConsumeDuration.LIZ.getValue()).longValue();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[AigcTemplateAsyncComponent] getTemplateAIGCConsumeDuration calculate ");
        sb2.append(jLongValue2);
        sb2.append("   [should not be to here :(]");
        ToolsUtilKt.LJI(StringBuilderCache.release(sb2));
        return jLongValue2;
    }
}
