package com.ss.android.ugc.aweme.feed.skylight.container.ui;

import androidx.core.util.Predicate;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public abstract class SecType {
    public static final Lazy<List<SecType>> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(452));
    public static final Set<SecType> LJ = new LinkedHashSet();
    public final Set<Integer> LIZ;
    public final Predicate<Object> LIZIZ;
    public final String LIZJ;

    public SecType(Set<Integer> types, Predicate<Object> predicate, String sectionName) {
        Intrinsics.checkNotNullParameter(types, "types");
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        this.LIZ = types;
        this.LIZIZ = predicate;
        this.LIZJ = sectionName;
    }
}
