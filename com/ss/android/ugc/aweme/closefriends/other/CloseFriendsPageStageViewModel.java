package com.ss.android.ugc.aweme.closefriends.other;

import X.C03WC;
import X.C1301280jrH;
import Y.AConsumerS115S0100000_28;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class CloseFriendsPageStageViewModel extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public CloseFriendsPageStage a = CloseFriendsPageStage.CAMERA;
    public final PublishSubject<C1301280jrH> b;
    public final CompositeDisposable c;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.c.clear();
    }

    public CloseFriendsPageStageViewModel() {
        PublishSubject<C1301280jrH> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.b = publishSubjectCreate;
        this.c = new CompositeDisposable();
    }

    public final void Yk1(Function1<? super C1301280jrH, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C03WC.LIZ(this.b.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(callback, (Function1<? super Bundle, Unit>) 50), 24), new AConsumerS115S0100000_28((Function1) AFLambdaS356S0000000_4.get$arr$(203), 24)), this.c);
    }
}
