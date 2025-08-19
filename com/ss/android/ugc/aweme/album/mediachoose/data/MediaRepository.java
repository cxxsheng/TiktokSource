package com.ss.android.ugc.aweme.album.mediachoose.data;

import X.AbstractC678180Qc9;
import X.C1369680ldb;
import X.C15F6;
import X.C350690DiC;
import X.C678130Qc4;
import X.C678150Qc6;
import X.C678200QcB;
import X.C678590Qco;
import X.C678640Qct;
import X.C678850QdE;
import com.bytedance.jedi.model.combine.CombineExtensionsKt;
import com.bytedance.jedi.model.ext.cache.guava.LruCache;
import com.bytedance.jedi.model.fetcher.IFetcher;
import com.bytedance.jedi.model.repository.Repository;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS429S0000000_16;
import kotlin.jvm.internal.AFLambdaS478S0000000_16;
import kotlin.jvm.internal.ALambdaS75S0010000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class MediaRepository extends Repository {
    public static final Lazy<MediaRepository> e = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(93));
    public final C678640Qct a;
    public final C678640Qct b;
    public final C678640Qct c;
    public final C678850QdE d;

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0QdE, com.bytedance.jedi.model.cache.ICache] */
    public MediaRepository() {
        C678640Qct c678640Qct = new C678640Qct();
        this.a = c678640Qct;
        C678640Qct c678640Qct2 = new C678640Qct();
        this.b = c678640Qct2;
        this.c = new C678640Qct();
        ?? r3 = new LruCache<C678150Qc6, C678590Qco>() { // from class: X.0QdE
        };
        this.d = r3;
        C15F6 c15f6LIZ = C1369680ldb.LIZ(AFLambdaS478S0000000_16.get$arr$(0), AFLambdaS429S0000000_16.get$arr$(1));
        sync(C350690DiC.LIZJ(c678640Qct), C350690DiC.LIZ(r3), c15f6LIZ);
        sync(C350690DiC.LIZJ(c678640Qct2), C350690DiC.LIZ(r3), c15f6LIZ);
    }

    public final Observable<C678590Qco> LJJ(C678150Qc6 mediaRequestParam, AbstractC678180Qc9 mediaRequestType, boolean z) {
        IFetcher iFetcherApplyStrategy;
        Intrinsics.checkNotNullParameter(mediaRequestParam, "mediaRequestParam");
        Intrinsics.checkNotNullParameter(mediaRequestType, "mediaRequestType");
        if (Intrinsics.areEqual(mediaRequestType, C678200QcB.LIZ)) {
            iFetcherApplyStrategy = CombineExtensionsKt.withCache(this.a, this.d, new CombineExtensionsKt.AnonymousClass1()).applyStrategy(new ALambdaS75S0010000_16(z, 0));
        } else if (Intrinsics.areEqual(mediaRequestType, new AbstractC678180Qc9() { // from class: X.0QcA
        })) {
            iFetcherApplyStrategy = this.b;
        } else if (Intrinsics.areEqual(mediaRequestType, C678130Qc4.LIZ)) {
            iFetcherApplyStrategy = this.c;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return iFetcherApplyStrategy.request(mediaRequestParam);
    }
}
