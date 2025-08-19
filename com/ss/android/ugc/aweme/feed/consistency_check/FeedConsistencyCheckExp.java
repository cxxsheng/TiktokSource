package com.ss.android.ugc.aweme.feed.consistency_check;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("feed_consistency_check_ids")
/* loaded from: classes.dex */
public final class FeedConsistencyCheckExp {

    @Group(isDefault = true, value = "关闭")
    public static final String[] LIZ = new String[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedConsistencyCheckExp$componentIds$2) new Function0<Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.feed.consistency_check.FeedConsistencyCheckExp$componentIds$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object[]] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<? extends String> invoke() {
            ABManager aBManager = ABManager.getInstance();
            String[] strArr = FeedConsistencyCheckExp.LIZ;
            ?? r0 = (Object[]) aBManager.getValueSafely(true, "feed_consistency_check_ids", 31744, strArr);
            if (r0 == 0) {
                String[] strArr2 = FeedConsistencyCheckExp.LIZ;
            } else {
                strArr = r0;
            }
            return ArraysKt___ArraysKt.toSet(strArr);
        }
    });

    public static boolean LIZ(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        return ((Set) LIZIZ.getValue()).contains(componentId);
    }
}
