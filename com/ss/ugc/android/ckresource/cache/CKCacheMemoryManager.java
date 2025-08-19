package com.ss.ugc.android.ckresource.cache;

import com.ss.ugc.android.davinciresource.jni.CKDownloadInfo;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

/* loaded from: classes47.dex */
public final class CKCacheMemoryManager {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(714));

    public final CopyOnWriteArrayList<CKDownloadInfo> LIZ() {
        return (CopyOnWriteArrayList) this.LIZ.getValue();
    }
}
