package com.ss.android.ugc.closefriends.camera.shoot;

import Y.AConsumerS122S0100000_35;
import Y.AFunctionS467S0100000_35;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MomentShootEventCenter {
    public final PublishSubject<Integer> LIZ;
    public final CompositeDisposable LIZIZ;

    public MomentShootEventCenter() {
        PublishSubject<Integer> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZ = publishSubjectCreate;
        this.LIZIZ = new CompositeDisposable();
    }

    public final void LIZ(final int i, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        PublishSubject<Integer> publishSubject = this.LIZ;
        final Function1<Integer, Boolean> function1 = new Function1<Integer, Boolean>() { // from class: com.ss.android.ugc.closefriends.camera.shoot.MomentShootEventCenter$observeEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                boolean z;
                Integer it = num;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.intValue() == i) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        };
        Observable observableDoOnSubscribe = publishSubject.filter(new Predicate(function1) { // from class: X.0w9M
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(function1, "function");
                this.a = function1;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).map(new AFunctionS467S0100000_35(AFLambdaS365S0000000_12.get$arr$(917), 7)).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 173), 26));
        Intrinsics.checkNotNullExpressionValue(observableDoOnSubscribe, "doOnSubscribe(...)");
        observableDoOnSubscribe.subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(callback, (Function0<Unit>) 174), 26), new AConsumerS122S0100000_35(AFLambdaS356S0000000_4.get$arr$(633), 26));
    }
}
