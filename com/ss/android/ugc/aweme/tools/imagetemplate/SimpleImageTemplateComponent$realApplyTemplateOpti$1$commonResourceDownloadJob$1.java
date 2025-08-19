package com.ss.android.ugc.aweme.tools.imagetemplate;

import X.C0U52;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ResourceManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.imagetemplate.SimpleImageTemplateComponent$realApplyTemplateOpti$1$commonResourceDownloadJob$1", f = "SimpleImageTemplateComponent.kt", i = {}, l = {188}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class SimpleImageTemplateComponent$realApplyTemplateOpti$1$commonResourceDownloadJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0U52 $template;
    public int label;
    public final /* synthetic */ SimpleImageTemplateComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleImageTemplateComponent$realApplyTemplateOpti$1$commonResourceDownloadJob$1(SimpleImageTemplateComponent simpleImageTemplateComponent, C0U52 c0u52, Continuation<? super SimpleImageTemplateComponent$realApplyTemplateOpti$1$commonResourceDownloadJob$1> continuation) {
        super(2, continuation);
        this.this$0 = simpleImageTemplateComponent;
        this.$template = c0u52;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SimpleImageTemplateComponent$realApplyTemplateOpti$1$commonResourceDownloadJob$1(this.this$0, this.$template, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.imagetemplate.SimpleImageTemplateComponent$realApplyTemplateOpti$1$commonResourceDownloadJob$1$1", f = "SimpleImageTemplateComponent.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.imagetemplate.SimpleImageTemplateComponent$realApplyTemplateOpti$1$commonResourceDownloadJob$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C0U52 $template;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ SimpleImageTemplateComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SimpleImageTemplateComponent simpleImageTemplateComponent, C0U52 c0u52, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = simpleImageTemplateComponent;
            this.$template = c0u52;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$template, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                ImageTemplateUtils imageTemplateUtils = ImageTemplateUtils.LIZ;
                ResourceManager resourceManagerU0 = this.this$0.u0();
                C0U52 c0u52 = this.$template;
                this.label = 1;
                imageTemplateUtils.getClass();
                if (ImageTemplateUtils.LIZLLL(resourceManagerU0, c0u52, false, coroutineScope, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$template, null);
            this.label = 1;
            obj = TimeoutKt.withTimeoutOrNull(8000L, anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
