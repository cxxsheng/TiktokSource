package com.bytedance.im.core.internal.db.splitdb.migrate;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class MigrateStateReporter extends MultiInstanceBaseObject {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Map<String, Integer> e;
    public long f;
    public String g;

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MigrateStateReporter(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(imSdkContext, 65));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(imSdkContext, 66));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(imSdkContext, 68));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(imSdkContext, 69));
        this.e = new LinkedHashMap();
        this.f = -1L;
        this.g = "";
    }

    public final <T> void g3(String str, Iterable<? extends T> iterable, final Function1<? super T, String> function1) {
        for (List list : CollectionsKt___CollectionsKt.chunked(iterable, 10)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SplitDBMigrateState ");
            sb.append(str);
            sb.append(' ');
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(list, ", ", null, null, 0, null, new Function1<T, CharSequence>() { // from class: com.bytedance.im.core.internal.db.splitdb.migrate.MigrateStateReporter$logLeakData$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ CharSequence invoke(Object obj) {
                    return function1.invoke(obj);
                }
            }, 30, null));
            logi(StringBuilderCache.release(sb));
        }
    }
}
