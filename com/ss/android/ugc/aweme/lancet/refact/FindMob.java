package com.ss.android.ugc.aweme.lancet.refact;

import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FindMob {
    public static final FindMob INSTANCE = new FindMob();
    public static final Set<String> eventNames = SetsKt__SetsKt.emptySet();

    @JvmStatic
    public static final void check(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
