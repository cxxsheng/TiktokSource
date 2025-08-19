package com.ss.android.ugc.aweme.album.preview;

import X.C1868270ybm;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.tools.utils.FileUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene$onActivityCreated$1$fileExists$1", f = "PreviewLivePhotoScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class PreviewLivePhotoScene$onActivityCreated$1$fileExists$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ long $start;
    public int label;
    public final /* synthetic */ PreviewLivePhotoScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewLivePhotoScene$onActivityCreated$1$fileExists$1(PreviewLivePhotoScene previewLivePhotoScene, long j, Continuation<? super PreviewLivePhotoScene$onActivityCreated$1$fileExists$1> continuation) {
        super(2, continuation);
        this.this$0 = previewLivePhotoScene;
        this.$start = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreviewLivePhotoScene$onActivityCreated$1$fileExists$1(this.this$0, this.$start, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String fileLocalUriPath;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            MyMediaModel myMediaModel = this.this$0.b;
            String fileLocalUriPath2 = null;
            if (myMediaModel != null) {
                fileLocalUriPath = myMediaModel.getFileLocalUriPath();
            } else {
                fileLocalUriPath = null;
            }
            boolean zLIZJ = FileUtils.LIZJ(fileLocalUriPath);
            C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[checkFileExists] exist:");
            sb.append(zLIZJ);
            sb.append(" cost:");
            sb.append(System.currentTimeMillis() - this.$start);
            sb.append("ms. this:");
            MyMediaModel myMediaModel2 = this.this$0.b;
            if (myMediaModel2 != null) {
                fileLocalUriPath2 = myMediaModel2.getFileLocalUriPath();
            }
            sb.append(fileLocalUriPath2);
            StringBuilderCache.release(sb);
            c1868270ybm.LIZLLL("PreviewLivePhotoScene");
            return Boxing.boxBoolean(zLIZJ);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
