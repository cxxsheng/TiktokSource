package com.ss.android.ugc.aweme.poi.content.manager;

import X.C2268221DjV;
import X.C567970M9g;
import X.C751360TSp;
import X.C756580TfJ;
import android.content.Context;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.poi.content.manager.PoiCommentDraftManager;
import com.ss.android.ugc.aweme.services.external.poi.content.CommentImageEvent;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.content.manager.PoiCommentDraftManager$mergePoiDraft$1", f = "PoiCommentDraftManager.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PoiCommentDraftManager$mergePoiDraft$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ List<String> $contributeImageList;
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ VideoPublishEditModel $newVideoPublishEditModel;
    public final /* synthetic */ Function1<Boolean, Unit> $saveDone;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PoiCommentDraftManager$mergePoiDraft$1(List<String> list, String str, Context context, VideoPublishEditModel videoPublishEditModel, Function1<? super Boolean, Unit> function1, Continuation<? super PoiCommentDraftManager$mergePoiDraft$1> continuation) {
        super(2, continuation);
        this.$contributeImageList = list;
        this.$creationId = str;
        this.$context = context;
        this.$newVideoPublishEditModel = videoPublishEditModel;
        this.$saveDone = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiCommentDraftManager$mergePoiDraft$1(this.$contributeImageList, this.$creationId, this.$context, this.$newVideoPublishEditModel, this.$saveDone, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<String> list;
        List<ImageEditBean> imageAlbumItems;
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
            List<String> list2 = this.$contributeImageList;
            String str = this.$creationId;
            this.label = 1;
            obj = PoiCommentDraftManager.LIZIZ(str, list2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        ArrayList arrayList = (ArrayList) obj;
        if (arrayList != null && !arrayList.isEmpty() && (list = this.$contributeImageList) != null && !list.isEmpty()) {
            List<ImageEditBean> imageAlbumItems2 = C751360TSp.LIZJ(this.$context, PoiCommentDraftManager.LIZ(arrayList, this.$contributeImageList), PoiCommentDraftManager.LIZLLL(this.$context)).getImageAlbumItems();
            ImageAlbumData imageAlbumData = this.$newVideoPublishEditModel.getImageAlbumData();
            if (imageAlbumData != null) {
                imageAlbumItems = imageAlbumData.getImageAlbumItems();
            } else {
                imageAlbumItems = null;
            }
            ArrayList arrayListLIZ = C567970M9g.LIZ(imageAlbumItems);
            if (arrayListLIZ == null) {
                arrayListLIZ = new ArrayList();
            }
            arrayListLIZ.addAll(0, imageAlbumItems2);
            this.$newVideoPublishEditModel.setImageAlbumData(new ImageAlbumData(arrayListLIZ, null, null, null));
            EventBusWrapper.postSticky(new CommentImageEvent(this.$creationId, 100));
        }
        C2268221DjV.LIZ().LJJIIZ();
        DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
        ExecutorService executorService = C756580TfJ.LIZ;
        final String str2 = this.$creationId;
        final VideoPublishEditModel videoPublishEditModel = this.$newVideoPublishEditModel;
        final Function1<Boolean, Unit> function1 = this.$saveDone;
        executorService.execute(new Runnable() { // from class: X.0Gk2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String creationId;
                ImageAlbumData imageAlbumData2;
                List<ImageEditBean> imageAlbumItems3;
                C2268221DjV.LIZ().LJJIIZ();
                AwemeDraft awemeDraftQueryDraft = DraftServiceOld.LIZ.queryDraft(str2);
                if (awemeDraftQueryDraft != null) {
                    List<ImageEditBean> imageAlbumItems4 = null;
                    VideoPublishEditModel videoPublishEditModelLJJJI = C2268221DjV.LIZ().LJIIZILJ().LJJJI(awemeDraftQueryDraft, null, "PoiCommentImage");
                    EditContextModel editContextModel = videoPublishEditModelLJJJI.getEditContextModel();
                    if (editContextModel != null) {
                        creationId = editContextModel.getCreationId();
                    } else {
                        creationId = null;
                    }
                    if (Intrinsics.areEqual(creationId, str2) && (imageAlbumData2 = videoPublishEditModelLJJJI.getImageAlbumData()) != null && (imageAlbumItems3 = imageAlbumData2.getImageAlbumItems()) != null && (!imageAlbumItems3.isEmpty())) {
                        VideoPublishEditModel videoPublishEditModel2 = videoPublishEditModel;
                        ImageAlbumData imageAlbumData3 = videoPublishEditModel2.getImageAlbumData();
                        if (imageAlbumData3 != null) {
                            imageAlbumItems4 = imageAlbumData3.getImageAlbumItems();
                        }
                        ArrayList arrayListLIZ2 = C567970M9g.LIZ(imageAlbumItems4);
                        if (arrayListLIZ2 == null) {
                            arrayListLIZ2 = new ArrayList();
                        }
                        arrayListLIZ2.addAll(0, imageAlbumItems3);
                        videoPublishEditModel2.setImageAlbumData(new ImageAlbumData(arrayListLIZ2, null, null, null));
                    }
                }
                PoiCommentDraftManager.LJ(videoPublishEditModel, function1);
            }
        });
        return Unit.INSTANCE;
    }
}
