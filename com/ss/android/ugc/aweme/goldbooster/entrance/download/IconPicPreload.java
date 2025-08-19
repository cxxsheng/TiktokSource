package com.ss.android.ugc.aweme.goldbooster.entrance.download;

import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import android.text.TextUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashSet;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS63S1000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class IconPicPreload {
    public static final HashSet<String> LIZ = new HashSet<>();

    public static void LIZ(final String str) {
        if (!TextUtils.isEmpty(str) && !CollectionsKt___CollectionsKt.contains(LIZ, str)) {
            Observable.create(new ObservableOnSubscribe() { // from class: X.0238
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<String> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    String str2 = str;
                    Intrinsics.checkNotNull(str2);
                    emitter.onNext(str2);
                    emitter.onComplete();
                }
            }).subscribeOn(Schedulers.io()).flatMap(new AFunctionS445S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(290), 12)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(291), 38), new AConsumerS99S0100000_12((Function1) new ALambdaS63S1000000_12(str, 70), 38));
        }
    }
}
