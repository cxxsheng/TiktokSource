package com.ss.android.ugc.aweme.tools.imagetemplate.provider;

import X.C544310LGg;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.imagetemplate.ResourceItem;
import com.ss.android.ugc.aweme.services.imagetemplate.TemplateDataItem;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.imagetemplate.provider.ExternalImageTemplateService$parallelLoadTemplateResources$2$resourcesDownloadJob$1", f = "ExternalImageTemplateService.kt", i = {}, l = {199}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ExternalImageTemplateService$parallelLoadTemplateResources$2$resourcesDownloadJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ TemplateDataItem $templateItem;
    public int label;
    public final /* synthetic */ ExternalImageTemplateService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExternalImageTemplateService$parallelLoadTemplateResources$2$resourcesDownloadJob$1(ExternalImageTemplateService externalImageTemplateService, TemplateDataItem templateDataItem, Continuation<? super ExternalImageTemplateService$parallelLoadTemplateResources$2$resourcesDownloadJob$1> continuation) {
        super(2, continuation);
        this.this$0 = externalImageTemplateService;
        this.$templateItem = templateDataItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExternalImageTemplateService$parallelLoadTemplateResources$2$resourcesDownloadJob$1(this.this$0, this.$templateItem, continuation);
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$templateItem, null);
            this.label = 1;
            obj = TimeoutKt.withTimeoutOrNull(5000L, anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.imagetemplate.provider.ExternalImageTemplateService$parallelLoadTemplateResources$2$resourcesDownloadJob$1$1", f = "ExternalImageTemplateService.kt", i = {}, l = {CameraPositionSearchWaitTime.DEFAULT}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.imagetemplate.provider.ExternalImageTemplateService$parallelLoadTemplateResources$2$resourcesDownloadJob$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ TemplateDataItem $templateItem;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ ExternalImageTemplateService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ExternalImageTemplateService externalImageTemplateService, TemplateDataItem templateDataItem, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = externalImageTemplateService;
            this.$templateItem = templateDataItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$templateItem, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<ResourceItem> list;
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
                ExternalImageTemplateService externalImageTemplateService = this.this$0;
                TemplateDataItem templateDataItem = this.$templateItem;
                this.label = 1;
                externalImageTemplateService.getClass();
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                if (cancellableContinuationImpl.isActive()) {
                    String templateID = templateDataItem.getTemplateID();
                    if (templateID != null && templateID.length() != 0 && (list = templateDataItem.getList()) != null && !list.isEmpty()) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C544310LGg c544310LGg = C544310LGg.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[loadTemplateResource:downloadTemplateResources] start ======> templateID = ");
                        sb.append(templateDataItem.getTemplateID());
                        sb.append(", isBuildIn = ");
                        sb.append(false);
                        c544310LGg.LJIILIIL(StringBuilderCache.release(sb));
                        BuildersKt__Builders_commonKt.launch$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ExternalImageTemplateService$downloadTemplateResources$2$1(false, templateDataItem, externalImageTemplateService, jCurrentTimeMillis, cancellableContinuationImpl, null), 2, null);
                    } else {
                        C544310LGg.LIZJ.LJIILL("coroutine is not active or templateItem is null.");
                        Unit unit = Unit.INSTANCE;
                        Result.m1866constructorimpl(unit);
                        cancellableContinuationImpl.resumeWith(unit);
                    }
                }
                Object result = cancellableContinuationImpl.getResult();
                if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (result != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    result = Unit.INSTANCE;
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }
}
