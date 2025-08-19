package com.bytedance.ies.ugc.aweme.book.book.optimize;

import X.AnonymousClass1040;
import X.C09I5;
import X.C192258103h;
import X.C192259103i;
import X.C192263103m;
import X.InterfaceC192265103o;
import Y.AConsumerS125S0100000_38;
import androidx.collection.RenamedLruCache;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.model.VideoResponse;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class BookRequestManager {
    public final BookDetailParams LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38(this, 20));

    public final Observable<C09I5<VideoResponse>> LIZIZ() {
        RenamedLruCache<Integer, BookRequestPreload> renamedLruCache = C192258103h.LIZJ;
        BookRequestPreload bookRequestPreloadLIZ = C192259103i.LIZ(this.LIZ);
        if (bookRequestPreloadLIZ != null) {
            Observable<C09I5<VideoResponse>> observableDoOnNext = bookRequestPreloadLIZ.LIZLLL.LIZ().doOnNext(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(22), 10));
            Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
            return observableDoOnNext;
        }
        return null;
    }

    public BookRequestManager(BookDetailParams bookDetailParams) {
        this.LIZ = bookDetailParams;
    }

    public final Observable<C09I5<AnonymousClass1040>> LIZ(boolean z) {
        AbsRequestManager absRequestManager = (AbsRequestManager) this.LIZIZ.getValue();
        BookDetailParams bookDetailParams = absRequestManager.LIZ;
        if (bookDetailParams != null) {
            bookDetailParams.setRetry(z);
        }
        absRequestManager.LIZJ = z;
        Iterator it = ((List) absRequestManager.LIZLLL.getValue()).iterator();
        while (it.hasNext() && !((InterfaceC192265103o) it.next()).LIZIZ(absRequestManager.LIZ, (C192263103m) absRequestManager.LJ.getValue())) {
        }
        Observable observable = (Observable) absRequestManager.LIZIZ.getValue();
        final ALambdaS922S0100000_38 aLambdaS922S0100000_38 = new ALambdaS922S0100000_38(absRequestManager, (AbsRequestManager<Object>) 27);
        Observable<C09I5<AnonymousClass1040>> observableFilter = observable.filter(new Predicate(aLambdaS922S0100000_38) { // from class: X.103n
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
}
