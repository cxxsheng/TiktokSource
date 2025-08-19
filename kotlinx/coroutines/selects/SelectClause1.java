package kotlinx.coroutines.selects;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes6.dex */
public interface SelectClause1<Q> extends SelectClause {
    @Override // kotlinx.coroutines.selects.SelectClause
    /* synthetic */ Object getClauseObject();

    @Override // kotlinx.coroutines.selects.SelectClause
    /* synthetic */ Function3<SelectInstance<?>, Object, Object, Function1<Throwable, Unit>> getOnCancellationConstructor();

    @Override // kotlinx.coroutines.selects.SelectClause
    /* synthetic */ Function3<Object, Object, Object, Object> getProcessResFunc();

    @Override // kotlinx.coroutines.selects.SelectClause
    /* synthetic */ Function3<Object, SelectInstance<?>, Object, Unit> getRegFunc();
}
