package com.ss.android.ugc.aweme.arch.helper;

import X.C11IS;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;

/* loaded from: classes35.dex */
public final class CommentEventForceFillWhiteList {
    public static final C11IS LIZ;
    public static final Set<String> LIZIZ;

    static {
        AFLambdaS397S0000000_39 aFLambdaS397S0000000_39 = AFLambdaS397S0000000_39.get$arr$(196);
        C11IS c11is = new C11IS();
        aFLambdaS397S0000000_39.invoke(c11is);
        LIZ = c11is;
        LIZIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"search_params", "rhap_retriever_names", "g_recall_reason"});
    }
}
