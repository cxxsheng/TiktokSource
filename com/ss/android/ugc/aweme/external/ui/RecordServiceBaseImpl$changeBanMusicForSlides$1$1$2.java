package com.ss.android.ugc.aweme.external.ui;

import android.net.Uri;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.services.external.ui.SlidesConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl$changeBanMusicForSlides$1$1$2", f = "RecordServiceBaseImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class RecordServiceBaseImpl$changeBanMusicForSlides$1$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SlidesConfig $it;
    public final /* synthetic */ Tarot $tarot;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordServiceBaseImpl$changeBanMusicForSlides$1$1$2(Tarot tarot, SlidesConfig slidesConfig, Continuation<? super RecordServiceBaseImpl$changeBanMusicForSlides$1$1$2> continuation) {
        super(2, continuation);
        this.$tarot = tarot;
        this.$it = slidesConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecordServiceBaseImpl$changeBanMusicForSlides$1$1$2(this.$tarot, this.$it, continuation);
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
            Tarot tarot = this.$tarot;
            Uri uri = Uri.parse(String.valueOf(this.$it.getVideoPath()));
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            tarot.LIZ(2, uri);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
