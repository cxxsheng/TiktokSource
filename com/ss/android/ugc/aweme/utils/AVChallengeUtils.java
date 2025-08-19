package com.ss.android.ugc.aweme.utils;

import Y.AConsumerS97S0100000_9;
import Y.AFunctionS443S0100000_9;
import Y.AOSubscribeS33S1000000_12;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AVChallengeUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static Disposable LIZ(List challengeId, Function1 consumer) {
        Intrinsics.checkNotNullParameter(challengeId, "challengeId");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(challengeId, 10));
        Iterator it = challengeId.iterator();
        while (it.hasNext()) {
            arrayList.add(Observable.create(new AOSubscribeS33S1000000_12((String) it.next(), 5)).subscribeOn(Schedulers.io()));
        }
        Disposable disposableSubscribe = Observable.zip(arrayList, new AFunctionS443S0100000_9(AFLambdaS359S0000000_7.get$arr$(357), 18)).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(consumer, 1021), 97), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(consumer, 1022), 97));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
