package com.ss.android.ugc.aweme.friends.friendlist.v2;

import X.C113H;
import X.C113I;
import X.C113K;
import X.C1DCZ;
import X.C381850ErM;
import X.InterfaceC194792112t;
import Y.AConsumerS125S0100000_38;
import android.os.SystemClock;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS62S0100100_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FriendListNewArchRepo implements InterfaceC194792112t {
    public final C381850ErM LIZ;
    public boolean LIZIZ;
    public final PublishSubject<C113K> LIZJ;
    public Disposable LIZLLL;

    @Override // X.InterfaceC194792112t
    public final PublishSubject LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC194792112t
    public final void onDestroy() {
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC194792112t
    public final void LIZ() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZLLL = C1DCZ.LIZIZ.LIZLLL().LIZLLL().LIZJ(this.LIZ).LIZ.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS62S0100100_38(this, jElapsedRealtime, 2), 89), new AConsumerS125S0100000_38((Function1) AFLambdaS383S0000000_25.get$arr$(351), 89));
    }

    public FriendListNewArchRepo(C381850ErM param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ = param;
        PublishSubject<C113K> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZJ = publishSubjectCreate;
    }

    public final void LIZJ(C113K c113k) {
        C113I c113i;
        C113H c113h;
        if ((c113k instanceof C113I) && (c113i = (C113I) c113k) != null && (c113h = c113i.LIZ) != null && c113h.LIZ()) {
            this.LIZIZ = true;
        }
        this.LIZJ.onNext(c113k);
    }
}
