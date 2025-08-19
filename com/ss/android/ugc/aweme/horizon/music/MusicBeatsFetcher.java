package com.ss.android.ugc.aweme.horizon.music;

import X.C0LW9;
import X.C114R;
import Y.AConsumerS125S0100000_38;
import android.util.LruCache;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS89S1000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MusicBeatsFetcher {
    public static final LruCache<String, C0LW9> LIZ = new LruCache<>(32);
    public static final C114R LIZIZ = new C114R();

    public static Observable LIZ(String url, String awemeId) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        LruCache<String, C0LW9> lruCache = LIZ;
        if (lruCache.get(awemeId) != null) {
            Observable observableJust = Observable.just(lruCache.get(awemeId));
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
        C114R c114r = LIZIZ;
        c114r.getClass();
        Observable<C0LW9> observableDoOnEach = c114r.LIZ.getMusicBeats(url).doOnEach(new AConsumerS125S0100000_38((Function1) new ALambdaS89S1000000_38(awemeId, 7), 99));
        Intrinsics.checkNotNullExpressionValue(observableDoOnEach, "doOnEach(...)");
        return observableDoOnEach;
    }
}
