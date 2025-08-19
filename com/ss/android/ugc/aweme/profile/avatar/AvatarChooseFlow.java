package com.ss.android.ugc.aweme.profile.avatar;

import X.C539700KzN;
import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS60S1000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public final class AvatarChooseFlow {
    public static Observable LIZ(final FragmentActivity activity, String targetDir) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(targetDir, "targetDir");
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.profile.avatar.AvatarChooseFlow$startChooseAvatar$chooseObservable$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<String> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("AvatarChooseFlow");
                if ((fragmentFindFragmentByTag instanceof C539700KzN) && fragmentFindFragmentByTag != null) {
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                }
                C539700KzN c539700KzN = new C539700KzN();
                c539700KzN.c = new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.profile.avatar.AvatarChooseFlow$startChooseAvatar$chooseObservable$1$1$frag$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        String path = str;
                        Intrinsics.checkNotNullParameter(path, "path");
                        emitter.onNext(path);
                        emitter.onComplete();
                        return Unit.INSTANCE;
                    }
                };
                fragmentTransactionBeginTransaction.add(c539700KzN, "AvatarChooseFlow");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        if (!StringsKt__StringsKt.isBlank(targetDir)) {
            observableCreate = observableCreate.observeOn(Schedulers.io()).map(new AFunctionS445S0100000_12((Function1) new ALambdaS60S1000000_9(targetDir, 17), 32));
        }
        Observable observableObserveOn = observableCreate.observeOn(Schedulers.io()).doOnNext(new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(606), 85)).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
