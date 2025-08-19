package com.ss.android.ugc.aweme.tools.imagetemplate;

import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateParams;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.imagetemplate.SimpleImageTemplateComponent$realApplyTemplateOpti$1$adjustJob$1", f = "SimpleImageTemplateComponent.kt", i = {}, l = {178}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class SimpleImageTemplateComponent$realApplyTemplateOpti$1$adjustJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ String $imgUri;
    public final /* synthetic */ String $mediaId;
    public int label;
    public final /* synthetic */ SimpleImageTemplateComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleImageTemplateComponent$realApplyTemplateOpti$1$adjustJob$1(SimpleImageTemplateComponent simpleImageTemplateComponent, String str, String str2, Continuation<? super SimpleImageTemplateComponent$realApplyTemplateOpti$1$adjustJob$1> continuation) {
        super(2, continuation);
        this.this$0 = simpleImageTemplateComponent;
        this.$mediaId = str;
        this.$imgUri = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SimpleImageTemplateComponent$realApplyTemplateOpti$1$adjustJob$1(this.this$0, this.$mediaId, this.$imgUri, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.imagetemplate.SimpleImageTemplateComponent$realApplyTemplateOpti$1$adjustJob$1$1", f = "SimpleImageTemplateComponent.kt", i = {}, l = {179}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.imagetemplate.SimpleImageTemplateComponent$realApplyTemplateOpti$1$adjustJob$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        public final /* synthetic */ String $imgUri;
        public final /* synthetic */ String $mediaId;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ SimpleImageTemplateComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SimpleImageTemplateComponent simpleImageTemplateComponent, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = simpleImageTemplateComponent;
            this.$mediaId = str;
            this.$imgUri = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$mediaId, this.$imgUri, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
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
                ImageTemplateParams imageTemplateParams = this.this$0.c;
                String str = this.$mediaId;
                String str2 = this.$imgUri;
                this.label = 1;
                imageTemplateUtils.getClass();
                obj = ImageTemplateUtils.LIZIZ(imageTemplateParams, str, str2, coroutineScope, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$mediaId, this.$imgUri, null);
            this.label = 1;
            obj = TimeoutKt.withTimeoutOrNull(500L, anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
