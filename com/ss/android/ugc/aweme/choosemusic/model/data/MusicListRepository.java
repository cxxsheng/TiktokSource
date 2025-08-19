package com.ss.android.ugc.aweme.choosemusic.model.data;

import X.C1368510lbi;
import X.C1369660ldZ;
import X.C1369680ldb;
import X.C1DPV;
import X.C1DPW;
import X.C350690DiC;
import com.bytedance.jedi.model.combine.CombineExtensionsKt;
import com.bytedance.jedi.model.ext.cache.guava.LruCache;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.jedi.model.repository.Repository;
import com.ss.android.ugc.aweme.music.network.MusicApiService;
import com.ss.android.ugc.aweme.music.network.ShootModeConverter;
import com.ss.android.ugc.aweme.music.network.bean.MusicPickResponse;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS440S0000000_27;
import kotlin.jvm.internal.AFLambdaS487S0000000_29;
import kotlin.jvm.internal.ALambdaS605S0200000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MusicListRepository extends Repository {
    public static final Lazy<MusicListRepository> d = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS327S0000000_29.get$arr$(177));
    public final C1DPW a;
    public final C1369660ldZ b;
    public boolean c;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0ldZ, com.bytedance.jedi.model.cache.ICache] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1DPW, com.bytedance.jedi.model.fetcher.IFetcher] */
    public MusicListRepository() {
        ?? r1 = new AbstractFetcher<C1DPV, MusicPickResponse, C1DPV, MusicPickResponse>() { // from class: X.1DPW
            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertKeyActual(Object req) {
                Intrinsics.checkNotNullParameter(req, "req");
                return req;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable<MusicPickResponse> requestActual(C1DPV c1dpv) {
                Observable<MusicPickResponse> observableMusicPick;
                C1DPV req = c1dpv;
                Intrinsics.checkNotNullParameter(req, "req");
                Lazy lazy = MusicApiService.LIZ;
                Integer numValueOf = Integer.valueOf(req.LIZ);
                String str = req.LIZIZ;
                boolean z = req.LIZJ;
                int i = req.LIZLLL;
                int i2 = req.LJ;
                String str2 = req.LJFF;
                String str3 = req.LJI;
                Integer num = req.LJII;
                String str4 = req.LJIIIIZZ;
                if (MusicApiService.LJFF()) {
                    observableMusicPick = MusicApiService.LIZJ().commerceMusicPick(numValueOf, str, Boolean.valueOf(z));
                } else {
                    observableMusicPick = MusicApiService.LIZJ().musicPick(numValueOf, str, z, Integer.valueOf(i), Integer.valueOf(ShootModeConverter.LIZ(i2)), str2, str3, num, str4);
                }
                Observable<MusicPickResponse> observableSubscribeOn = observableMusicPick.observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io());
                Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                return observableSubscribeOn;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertValActual(Object req, Object obj) {
                Intrinsics.checkNotNullParameter(req, "req");
                return obj;
            }
        };
        this.a = r1;
        ?? r0 = new LruCache<C1DPV, MusicPickResponse>() { // from class: X.0ldZ
        };
        this.b = r0;
        sync(C350690DiC.LIZJ(r1), C350690DiC.LIZ(r0), C1369680ldb.LIZ(AFLambdaS487S0000000_29.get$arr$(0), AFLambdaS440S0000000_27.get$arr$(1)));
    }

    public final Observable LJJ(C1DPV mediaRequestParam, C1368510lbi musicRequestType) {
        Intrinsics.checkNotNullParameter(mediaRequestParam, "mediaRequestParam");
        Intrinsics.checkNotNullParameter(musicRequestType, "musicRequestType");
        return CombineExtensionsKt.withCache(this.a, this.b, new CombineExtensionsKt.AnonymousClass1()).applyStrategy(new ALambdaS605S0200000_29(this, musicRequestType, 1)).request(mediaRequestParam);
    }
}
