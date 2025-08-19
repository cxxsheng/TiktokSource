package com.ss.android.ugc.aweme.dislike.filter.checker;

import X.C1748690vUu;
import X.InterfaceC8391039m;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public abstract class ICommonFeedFilter<T> implements InterfaceC8391039m<T> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(194));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(193));

    public abstract boolean LIZJ();

    public abstract Function1<T, Set<String>> LIZLLL(String str);

    public abstract List<String> LJ(String str);

    public abstract T LJFF(Aweme aweme);

    public abstract String LJII(T t2);

    @Override // X.InterfaceC8391039m
    public final boolean LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return C1748690vUu.LIZIZ(LJ(scene));
    }

    public final void LJI(Object obj) {
        if (obj != null && LIZJ() && ((ConcurrentHashSet) this.LIZ.getValue()).add(obj)) {
            ((PublishSubject) this.LIZIZ.getValue()).onNext(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e9  */
    @Override // X.InterfaceC8391039m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dislike.filter.checker.ICommonFeedFilter.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):boolean");
    }
}
