package com.ss.android.ugc.aweme.feed.alien_card.template.ab;

import X.C8250034b;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("feed_card_template_downgrade")
/* loaded from: classes12.dex */
public final class AlienCardTemplateDownGradeSetting {

    @Group(isDefault = true, value = "默认")
    public static final C8250034b LIZ = new C8250034b(false, CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(283));

    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
    public static boolean LIZ() {
        C8250034b c8250034b;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (LocalTest.get().isCloseAlienCardControl()) {
            c8250034b = LIZ;
        } else {
            c8250034b = (C8250034b) LIZIZ.getValue();
        }
        return c8250034b.LIZIZ();
    }

    public static boolean LIZIZ(String str) {
        C8250034b c8250034b;
        if (LocalTest.get().isCloseAlienCardControl()) {
            c8250034b = LIZ;
        } else {
            c8250034b = (C8250034b) LIZIZ.getValue();
        }
        List<String> listLIZ = c8250034b.LIZ();
        if (listLIZ != null && CollectionsKt___CollectionsKt.contains(listLIZ, str)) {
            return true;
        }
        return false;
    }
}
