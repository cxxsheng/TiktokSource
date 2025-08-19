package com.ss.android.ugc.aweme.album.extra;

import X.C2268221DjV;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.extra.PixelPlasticVideoImageMixedAdapter$savePortraitFile$2", f = "PixelPlasticVideoImageMixedAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PixelPlasticVideoImageMixedAdapter$savePortraitFile$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
    public final /* synthetic */ String $fileName;
    public final /* synthetic */ String $sourcePath;
    public int label;
    public final /* synthetic */ PixelPlasticVideoImageMixedAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixelPlasticVideoImageMixedAdapter$savePortraitFile$2(PixelPlasticVideoImageMixedAdapter pixelPlasticVideoImageMixedAdapter, String str, String str2, Continuation<? super PixelPlasticVideoImageMixedAdapter$savePortraitFile$2> continuation) {
        super(2, continuation);
        this.this$0 = pixelPlasticVideoImageMixedAdapter;
        this.$sourcePath = str;
        this.$fileName = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PixelPlasticVideoImageMixedAdapter$savePortraitFile$2(this.this$0, this.$sourcePath, this.$fileName, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return C2268221DjV.LIZ().LJLL().LJ(this.this$0.LLLZI()).LIZJ(this.$sourcePath, this.$fileName, DraftResourceType.INFINI_PREVIEW);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
