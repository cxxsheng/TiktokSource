package com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry;

import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes45.dex */
public final class TaskUIHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZ(Context context, boolean z, Function1 function1, Continuation continuation) {
        if (!z) {
            Object objInvoke = function1.invoke(continuation);
            if (objInvoke == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objInvoke;
            }
            return Unit.INSTANCE;
        }
        CoroutineScope coroutineScopePlus = CoroutineScopeKt.plus(CoroutineScopeKt.MainScope(), JobKt__JobKt.Job$default((Job) null, 1, (Object) null));
        BuildersKt__Builders_commonKt.launch$default(coroutineScopePlus, null, null, new TaskUIHelper$runWithLoading$2(function1, context, coroutineScopePlus, null), 3, null);
        return Unit.INSTANCE;
    }
}
