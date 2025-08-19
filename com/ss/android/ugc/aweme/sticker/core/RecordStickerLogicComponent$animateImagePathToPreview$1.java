package com.ss.android.ugc.aweme.sticker.core;

import X.C1DWT;
import X.C1G59;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent$animateImagePathToPreview$1", f = "RecordStickerLogicComponent.kt", i = {}, l = {2509}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class RecordStickerLogicComponent$animateImagePathToPreview$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $key;
    public final /* synthetic */ MediaData $mediaData;
    public final /* synthetic */ String $resizeIndex;
    public final /* synthetic */ Effect $sticker;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ RecordStickerLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordStickerLogicComponent$animateImagePathToPreview$1(RecordStickerLogicComponent recordStickerLogicComponent, String str, String str2, MediaData mediaData, Effect effect, Continuation<? super RecordStickerLogicComponent$animateImagePathToPreview$1> continuation) {
        super(2, continuation);
        this.this$0 = recordStickerLogicComponent;
        this.$key = str;
        this.$resizeIndex = str2;
        this.$mediaData = mediaData;
        this.$sticker = effect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecordStickerLogicComponent$animateImagePathToPreview$1 recordStickerLogicComponent$animateImagePathToPreview$1 = new RecordStickerLogicComponent$animateImagePathToPreview$1(this.this$0, this.$key, this.$resizeIndex, this.$mediaData, this.$sticker, continuation);
        recordStickerLogicComponent$animateImagePathToPreview$1.L$0 = obj;
        return recordStickerLogicComponent$animateImagePathToPreview$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objAwait = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objAwait);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objAwait);
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new RecordStickerLogicComponent$animateImagePathToPreview$1$deferred$1(this.this$0, this.$resizeIndex, this.$mediaData, this.$sticker, null), 3, null);
            this.label = 1;
            objAwait = deferredAsync$default.await(this);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Pair pair = (Pair) objAwait;
        int iLJJJJI = this.this$0.N0().LJJJJI(CollectionsKt__CollectionsJVMKt.listOf(this.$key), CollectionsKt__CollectionsJVMKt.listOf(pair.getFirst()));
        C1DWT c1dwt = C1DWT.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("animateImageToPreview ret: ");
        sb.append(iLJJJJI);
        sb.append(", key: ");
        sb.append(this.$key);
        sb.append(", resultPath: ");
        sb.append((String) pair.getFirst());
        sb.append(' ');
        sb.append(((Boolean) pair.getSecond()).booleanValue());
        sb.append('}');
        C1G59.LJIILJJIL(c1dwt, "aigc_unify", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }
}
