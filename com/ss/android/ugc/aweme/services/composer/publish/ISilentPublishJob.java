package com.ss.android.ugc.aweme.services.composer.publish;

import android.content.Intent;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* loaded from: classes5.dex */
public interface ISilentPublishJob extends Job {
    void doPublish();

    void modifyIntent(Function1<? super Intent, Unit> function1);

    /* loaded from: classes6.dex */
    public static final class DefaultImpls {
        public static <E extends CoroutineContext.Element> E get(ISilentPublishJob iSilentPublishJob, CoroutineContext.Key<E> key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return (E) Job.DefaultImpls.get(iSilentPublishJob, key);
        }

        public static CoroutineContext minusKey(ISilentPublishJob iSilentPublishJob, CoroutineContext.Key<?> key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return Job.DefaultImpls.minusKey(iSilentPublishJob, key);
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
        public static Job plus(ISilentPublishJob iSilentPublishJob, Job other) {
            Intrinsics.checkNotNullParameter(other, "other");
            Job.DefaultImpls.plus((Job) iSilentPublishJob, other);
            return other;
        }

        public static CoroutineContext plus(ISilentPublishJob iSilentPublishJob, CoroutineContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return Job.DefaultImpls.plus(iSilentPublishJob, context);
        }

        public static <R> R fold(ISilentPublishJob iSilentPublishJob, R r, Function2<? super R, ? super CoroutineContext.Element, ? extends R> operation) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            return (R) Job.DefaultImpls.fold(iSilentPublishJob, r, operation);
        }
    }
}
