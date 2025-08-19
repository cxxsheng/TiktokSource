package com.ss.android.ugc.aweme.ml.video.channel.repository.updateaweme;

import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AwemeUpdateManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(733));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(734));

    public static void LIZ(Aweme newAweme) {
        Intrinsics.checkNotNullParameter(newAweme, "newAweme");
        Iterator it = ((List) LIZIZ.getValue()).iterator();
        while (it.hasNext()) {
            ((IAwemeProcessor) it.next()).LIZIZ(newAweme);
        }
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Aweme awemeLLIIIZ = ((IAwemeService) value).LLIIIZ(newAweme);
        if (!Intrinsics.areEqual(awemeLLIIIZ, newAweme)) {
            for (IAwemeProcessor iAwemeProcessor : (List) LIZIZ.getValue()) {
                if (awemeLLIIIZ != null) {
                    iAwemeProcessor.LIZLLL(newAweme, awemeLLIIIZ);
                }
            }
        }
        Iterator it2 = ((List) LIZIZ.getValue()).iterator();
        while (it2.hasNext()) {
            ((IAwemeProcessor) it2.next()).LIZJ(newAweme);
        }
    }
}
