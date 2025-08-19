package com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover;

import X.C2274291DtI;
import X.C756150Tec;
import X.C756160Ted;
import android.app.Activity;
import android.net.Uri;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverComponent$onAddCameraMedias$1$metaInfo$1", f = "ImagesPublishCoverComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImagesPublishCoverComponent$onAddCameraMedias$1$metaInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C756160Ted>, Object> {
    public final /* synthetic */ boolean $isVideo;
    public final /* synthetic */ String $path;
    public int label;
    public final /* synthetic */ ImagesPublishCoverComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagesPublishCoverComponent$onAddCameraMedias$1$metaInfo$1(ImagesPublishCoverComponent imagesPublishCoverComponent, String str, boolean z, Continuation<? super ImagesPublishCoverComponent$onAddCameraMedias$1$metaInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = imagesPublishCoverComponent;
        this.$path = str;
        this.$isVideo = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImagesPublishCoverComponent$onAddCameraMedias$1$metaInfo$1(this.this$0, this.$path, this.$isVideo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C756160Ted> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Activity activityLJ = C2274291DtI.LJ(this.this$0);
            Uri uri = Uri.parse(this.$path);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            return C756150Tec.LIZJ(activityLJ, uri, this.$isVideo, null);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
