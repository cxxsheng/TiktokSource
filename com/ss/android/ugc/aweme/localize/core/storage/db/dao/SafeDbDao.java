package com.ss.android.ugc.aweme.localize.core.storage.db.dao;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SafeDbDao<E> {
    public final String LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public final Lazy LIZLLL;

    public SafeDbDao(String tableName, String uid) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = tableName;
        this.LIZIZ = uid;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 314));
    }
}
