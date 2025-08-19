package com.ss.android.ugc.aweme.im.innerstream.impl.feed.component;

import X.C0GJ5;
import X.C559440Lq7;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.innerstream.impl.feed.component.AwemePublishComponent$toPublishEditPage$1$1", f = "AwemePublishComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AwemePublishComponent$toPublishEditPage$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $schema;
    public int label;
    public final /* synthetic */ C559440Lq7 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemePublishComponent$toPublishEditPage$1$1(C559440Lq7 c559440Lq7, String str, Continuation<? super AwemePublishComponent$toPublishEditPage$1$1> continuation) {
        super(2, continuation);
        this.this$0 = c559440Lq7;
        this.$schema = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AwemePublishComponent$toPublishEditPage$1$1(this.this$0, this.$schema, continuation);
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
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcLoraService().publishMultiPortraitWithoutDraft(IAIGCLoraService.Business.IM_GROUP_CHAT, this.this$0.LIZIZ.LJIIIZ(), this.$schema, new IAIGCLoraService.MultiPortraitMobParam("chat_group_photo_detail", "", "chat_group_photo", C0GJ5.LIZ.intValue(), null, ""));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
