package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component;

import X.C419170GOy;
import X.C676260QXt;
import X.C677850Qbc;
import android.app.Activity;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitArchivesUIComponent$deleteAIPortraitModel$1", f = "AIProfilePortraitArchivesUIComponent.kt", i = {}, l = {318, 322, 332, 340, 345}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIProfilePortraitArchivesUIComponent$deleteAIPortraitModel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $modelId;
    public final /* synthetic */ long $startTime;
    public int label;
    public final /* synthetic */ C419170GOy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIProfilePortraitArchivesUIComponent$deleteAIPortraitModel$1(String str, long j, C419170GOy c419170GOy, Continuation<? super AIProfilePortraitArchivesUIComponent$deleteAIPortraitModel$1> continuation) {
        super(2, continuation);
        this.$modelId = str;
        this.$startTime = j;
        this.this$0 = c419170GOy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIProfilePortraitArchivesUIComponent$deleteAIPortraitModel$1(this.$modelId, this.$startTime, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitArchivesUIComponent$deleteAIPortraitModel$1$1", f = "AIProfilePortraitArchivesUIComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitArchivesUIComponent$deleteAIPortraitModel$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ C419170GOy this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C419170GOy c419170GOy, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = c419170GOy;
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
                Activity activity = this.this$0.getActivity();
                C677850Qbc c677850Qbc = new C677850Qbc();
                c677850Qbc.LIZ.LIZ = "删除失败，请重试";
                c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                CreativeStyleToastFactory.LIZ(activity, c677850Qbc).show();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitArchivesUIComponent$deleteAIPortraitModel$1$2", f = "AIProfilePortraitArchivesUIComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitArchivesUIComponent$deleteAIPortraitModel$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ C419170GOy this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(C419170GOy c419170GOy, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = c419170GOy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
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
                Activity activity = this.this$0.getActivity();
                C677850Qbc c677850Qbc = new C677850Qbc();
                c677850Qbc.LIZ.LIZ = "删除成功";
                c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                CreativeStyleToastFactory.LIZ(activity, c677850Qbc).show();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitArchivesUIComponent$deleteAIPortraitModel$1$3", f = "AIProfilePortraitArchivesUIComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitArchivesUIComponent$deleteAIPortraitModel$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ C419170GOy this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(C419170GOy c419170GOy, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = c419170GOy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, continuation);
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
                Activity activity = this.this$0.getActivity();
                C677850Qbc c677850Qbc = new C677850Qbc();
                c677850Qbc.LIZ.LIZ = "删除失败，请重试";
                c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                CreativeStyleToastFactory.LIZ(activity, c677850Qbc).show();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00be A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c8  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitArchivesUIComponent$deleteAIPortraitModel$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
