package com.bytedance.android.livesdk.toolbarservice.utils;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;

/* loaded from: classes27.dex */
public final class ToolbarRuleUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static final class Rule {
        public final DataCenter LIZ;
        public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 374));
        public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 373));
        public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(425));

        public Rule(DataCenter dataCenter) {
            this.LIZ = dataCenter;
        }

        public final int LIZ(Integer num) {
            List list = (List) this.LIZIZ.getValue();
            int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends Integer>) list, num);
            if (iIndexOf == -1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cant find priority by group id :");
                sb.append(num);
                ALogger.i("ToolbarRuleUtil", StringBuilderCache.release(sb));
                return -1;
            }
            return list.size() - iIndexOf;
        }
    }
}
