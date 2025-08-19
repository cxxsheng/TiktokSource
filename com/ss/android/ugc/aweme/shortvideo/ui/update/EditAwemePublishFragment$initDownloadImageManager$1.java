package com.ss.android.ugc.aweme.shortvideo.ui.update;

import X.C1FEZ;
import X.C2268221DjV;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment$initDownloadImageManager$1", f = "EditAwemePublishFragment.kt", i = {1}, l = {1234, 1239}, m = "invokeSuspend", n = {"imageAlbumData"}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class EditAwemePublishFragment$initDownloadImageManager$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ArrayList<ImageUrlStruct> $images;
    public Object L$0;
    public int label;
    public final /* synthetic */ EditAwemePublishFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditAwemePublishFragment$initDownloadImageManager$1(EditAwemePublishFragment editAwemePublishFragment, ArrayList<ImageUrlStruct> arrayList, Continuation<? super EditAwemePublishFragment$initDownloadImageManager$1> continuation) {
        super(2, continuation);
        this.this$0 = editAwemePublishFragment;
        this.$images = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditAwemePublishFragment$initDownloadImageManager$1(this.this$0, this.$images, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment$initDownloadImageManager$1$1", f = "EditAwemePublishFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment$initDownloadImageManager$1$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ ImageAlbumData $imageAlbumData;
        public int label;
        public final /* synthetic */ EditAwemePublishFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ImageAlbumData imageAlbumData, EditAwemePublishFragment editAwemePublishFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$imageAlbumData = imageAlbumData;
            this.this$0 = editAwemePublishFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$imageAlbumData, this.this$0, continuation);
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
                ImageEditBean imageEditBean = (ImageEditBean) CollectionsKt___CollectionsKt.firstOrNull((List) this.$imageAlbumData.getImageAlbumItems());
                VideoPublishEditModel videoPublishEditModel = null;
                if (imageEditBean == null) {
                    return null;
                }
                VideoPublishEditModel videoPublishEditModel2 = this.this$0.d;
                if (videoPublishEditModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                } else {
                    videoPublishEditModel = videoPublishEditModel2;
                }
                Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
                C2268221DjV.LIZ().LJJJJLL().initVESDK();
                videoPublishEditModel.setNewVersion(3);
                videoPublishEditModel.mWorkspace = C1FEZ.LIZ();
                videoPublishEditModel.getTranscodingModel().setOutputWidth(imageEditBean.getWidth());
                videoPublishEditModel.getTranscodingModel().setOutputHeight(imageEditBean.getHeight());
                videoPublishEditModel.mVideoCanvasHeight = imageEditBean.getWidth();
                videoPublishEditModel.mVideoCanvasWidth = imageEditBean.getHeight();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003f A[LOOP:0: B:11:0x0039->B:13:0x003f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImageThumbnailContainer] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment$initDownloadImageManager$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
