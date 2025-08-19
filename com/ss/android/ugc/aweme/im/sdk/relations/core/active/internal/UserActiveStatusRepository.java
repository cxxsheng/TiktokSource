package com.ss.android.ugc.aweme.im.sdk.relations.core.active.internal;

import X.C1853550yE2;
import X.C1854230yF8;
import X.InterfaceC530330KkG;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class UserActiveStatusRepository {
    public static final /* synthetic */ int LJIIJ = 0;
    public C1854230yF8 LIZ;
    public InterfaceC530330KkG LJ;
    public Disposable LJIIIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(653));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(651));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(652));
    public final boolean LJFF = true;
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(715));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(713));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(714));

    public final ConcurrentHashMap<String, GroupActiveInfo> LIZ() {
        return (ConcurrentHashMap) this.LIZJ.getValue();
    }

    public final ConcurrentHashMap<String, C1853550yE2> LIZJ() {
        return (ConcurrentHashMap) this.LIZIZ.getValue();
    }

    public final Long LIZIZ(String secUid) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        C1853550yE2 c1853550yE2 = LIZJ().get(secUid);
        if (c1853550yE2 != null) {
            return Long.valueOf(c1853550yE2.LIZ);
        }
        return null;
    }
}
