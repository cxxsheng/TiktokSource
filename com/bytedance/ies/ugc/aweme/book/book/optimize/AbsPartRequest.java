package com.bytedance.ies.ugc.aweme.book.book.optimize;

import X.C09I5;
import X.C2386009Gl;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes33.dex */
public abstract class AbsPartRequest<response> {
    public final CoroutineScope LIZ;
    public final BookDetailParams LIZIZ;
    public final BehaviorSubject<C09I5<response>> LIZJ;
    public C09I5<? extends response> LIZLLL;
    public boolean LJ;

    public abstract Object LIZIZ(Continuation<? super C09I5<? extends response>> continuation);

    public abstract String LIZJ();

    public void LIZLLL() {
    }

    public final Observable<C09I5<response>> LIZ() {
        BehaviorSubject<C09I5<response>> behaviorSubject = this.LIZJ;
        final ALambdaS922S0100000_38 aLambdaS922S0100000_38 = new ALambdaS922S0100000_38(this, 26);
        Observable<C09I5<response>> observableFilter = behaviorSubject.filter(new Predicate(aLambdaS922S0100000_38) { // from class: X.103b
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS922S0100000_38, "function");
                this.a = aLambdaS922S0100000_38;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableFilter, "filter(...)");
        return observableFilter;
    }

    public final void LJ() {
        this.LJ = this.LIZIZ.isRetry();
        BehaviorSubject<C09I5<response>> behaviorSubject = this.LIZJ;
        BuildersKt__Builders_commonKt.launch$default(this.LIZ, new C2386009Gl(CoroutineExceptionHandler.Key, behaviorSubject), null, new AbsPartRequest$requestData$2(this, behaviorSubject, null), 2, null);
    }

    public AbsPartRequest(CoroutineScope mainScope, BookDetailParams params) {
        Intrinsics.checkNotNullParameter(mainScope, "mainScope");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = mainScope;
        this.LIZIZ = params;
        BehaviorSubject<C09I5<response>> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.LIZJ = behaviorSubjectCreate;
    }
}
