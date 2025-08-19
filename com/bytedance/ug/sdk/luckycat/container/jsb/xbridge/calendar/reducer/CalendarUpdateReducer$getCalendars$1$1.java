package com.bytedance.ug.sdk.luckycat.container.jsb.xbridge.calendar.reducer;

import X.C567430M7e;
import android.database.Cursor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

@DebugMetadata(c = "com.bytedance.ug.sdk.luckycat.container.jsb.xbridge.calendar.reducer.CalendarUpdateReducer$getCalendars$1$1", f = "CalendarUpdateReducer.kt", i = {0, 0}, l = {129}, m = "invokeSuspend", n = {"$this$sequence", "calendar"}, s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
public final class CalendarUpdateReducer$getCalendars$1$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super C567430M7e>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Cursor $it;
    public Object L$0;
    public Object L$1;
    public int label;
    public SequenceScope p$;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalendarUpdateReducer$getCalendars$1$1(Cursor cursor, Continuation continuation) {
        super(2, continuation);
        this.$it = cursor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CalendarUpdateReducer$getCalendars$1$1 calendarUpdateReducer$getCalendars$1$1 = new CalendarUpdateReducer$getCalendars$1$1(this.$it, continuation);
        calendarUpdateReducer$getCalendars$1$1.p$ = (SequenceScope) obj;
        return calendarUpdateReducer$getCalendars$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope<? super C567430M7e> sequenceScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SequenceScope sequenceScope;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                sequenceScope = (SequenceScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            sequenceScope = this.p$;
        }
        while (this.$it.moveToNext()) {
            long j = this.$it.getLong(0);
            String string = this.$it.getString(1);
            String string2 = this.$it.getString(2);
            String string3 = this.$it.getString(3);
            C567430M7e c567430M7e = new C567430M7e(j, string, this.$it.getInt(5), string2, this.$it.getString(4), string3, this.$it.getString(6));
            this.L$0 = sequenceScope;
            this.L$1 = c567430M7e;
            this.label = 1;
            if (sequenceScope.yield(c567430M7e, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
