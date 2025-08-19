package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.view;

import X.C676260QXt;
import X.C677850Qbc;
import android.app.Activity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.view.LoraHistoryListAdapter$handleFailedTaskOld$1", f = "LoraHistoryListAdapter.kt", i = {}, l = {883, 884}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class LoraHistoryListAdapter$handleFailedTaskOld$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AigcGenerationStruct $task;
    public int label;
    public final /* synthetic */ LoraHistoryListAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraHistoryListAdapter$handleFailedTaskOld$1(LoraHistoryListAdapter loraHistoryListAdapter, AigcGenerationStruct aigcGenerationStruct, Continuation<? super LoraHistoryListAdapter$handleFailedTaskOld$1> continuation) {
        super(2, continuation);
        this.this$0 = loraHistoryListAdapter;
        this.$task = aigcGenerationStruct;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoraHistoryListAdapter$handleFailedTaskOld$1(this.this$0, this.$task, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.view.LoraHistoryListAdapter$handleFailedTaskOld$1$1", f = "LoraHistoryListAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.view.LoraHistoryListAdapter$handleFailedTaskOld$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ LoraHistoryListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LoraHistoryListAdapter loraHistoryListAdapter, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = loraHistoryListAdapter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Activity activity = this.this$0.a;
                C677850Qbc c677850Qbc = new C677850Qbc();
                c677850Qbc.LIZ.LIZ = this.this$0.a.getString(R.string.__res_0x7f11741b);
                c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                CreativeStyleToastFactory.LIZ(activity, c677850Qbc).show();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            Deferred<Boolean> deferredInvoke = this.this$0.c.invoke(CollectionsKt__CollectionsJVMKt.listOf(this.$task));
            this.label = 1;
            obj = deferredInvoke.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 2;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
