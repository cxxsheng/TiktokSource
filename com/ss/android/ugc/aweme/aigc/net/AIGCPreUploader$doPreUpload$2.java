package com.ss.android.ugc.aweme.aigc.net;

import X.C0GYD;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.net.AIGCPreUploader$doPreUpload$2", f = "AIGCPreUploader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCPreUploader$doPreUpload$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ Effect $effect;
    public final /* synthetic */ String $scene;
    public final /* synthetic */ List<String> $uploadFileList;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCPreUploader$doPreUpload$2(String str, List<String> list, Effect effect, String str2, Continuation<? super AIGCPreUploader$doPreUpload$2> continuation) {
        super(2, continuation);
        this.$creationId = str;
        this.$uploadFileList = list;
        this.$effect = effect;
        this.$scene = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIGCPreUploader$doPreUpload$2 aIGCPreUploader$doPreUpload$2 = new AIGCPreUploader$doPreUpload$2(this.$creationId, this.$uploadFileList, this.$effect, this.$scene, continuation);
        aIGCPreUploader$doPreUpload$2.L$0 = obj;
        return aIGCPreUploader$doPreUpload$2;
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            C0GYD c0gyd = new C0GYD(this.$creationId);
            AIGCPreUploader.LIZIZ.put(this.$creationId, c0gyd);
            c0gyd.LIZ = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AIGCPreUploader$doPreUpload$2$job$1(this.$uploadFileList, this.$creationId, this.$effect, this.$scene, c0gyd, null), 3, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
