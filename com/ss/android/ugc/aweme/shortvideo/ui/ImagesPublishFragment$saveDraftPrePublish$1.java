package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0GGK;
import X.C0TIW;
import X.C2268221DjV;
import X.C749690TMe;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PreStartPublishServiceFrom;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment$saveDraftPrePublish$1", f = "ImagesPublishFragment.kt", i = {}, l = {1725}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImagesPublishFragment$saveDraftPrePublish$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bundle $bundle;
    public int label;
    public final /* synthetic */ ImagesPublishFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagesPublishFragment$saveDraftPrePublish$1(ImagesPublishFragment imagesPublishFragment, Bundle bundle, Continuation<? super ImagesPublishFragment$saveDraftPrePublish$1> continuation) {
        super(2, continuation);
        this.this$0 = imagesPublishFragment;
        this.$bundle = bundle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImagesPublishFragment$saveDraftPrePublish$1(this.this$0, this.$bundle, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objMo960saveDraft0E7RQCE;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objMo960saveDraft0E7RQCE = ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C2268221DjV.LIZ().LJJLIIIJL();
            DraftSaveService draftSaveService = C0GGK.LIZIZ;
            VideoPublishEditModel videoPublishEditModelBV = this.this$0.BV();
            SaveRequest saveRequestSave = SaveRequestKt.save(DraftSaveFrom.PRE_PUBLISH, new ALambdaS893S0100000_9(this.this$0, 565));
            this.label = 1;
            objMo960saveDraft0E7RQCE = draftSaveService.mo960saveDraft0E7RQCE(videoPublishEditModelBV, saveRequestSave, this);
            if (objMo960saveDraft0E7RQCE == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Bundle bundle = this.$bundle;
        ImagesPublishFragment imagesPublishFragment = this.this$0;
        if (Result.m1873isSuccessimpl(objMo960saveDraft0E7RQCE)) {
            AwemeDraft awemeDraft = (AwemeDraft) objMo960saveDraft0E7RQCE;
            C0TIW c0tiw = C0TIW.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveDraftPrePublish save draft success, creationId:");
            sb.append(awemeDraft.LJJIII());
            sb.append(", stage:");
            sb.append(awemeDraft.LJLJLLL());
            c0tiw.LJIIJ(StringBuilderCache.release(sb));
            PublishModel publishModelLIZIZ = C749690TMe.LIZIZ(bundle);
            List<String> list = imagesPublishFragment.C1;
            List<ImageEditBean> imageAlbumItems = imagesPublishFragment.BV().getImageAlbumData().getImageAlbumItems();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageAlbumItems, 10));
            Iterator<T> it = imageAlbumItems.iterator();
            while (it.hasNext()) {
                arrayList.add(((ImageEditBean) it.next()).getOriginalImageInfo().getOriginPath());
            }
            ((ArrayList) list).addAll(arrayList);
            VideoPublishEditModel videoPublishEditModelLIZLLL = PublishExtKt.LIZLLL(awemeDraft, imagesPublishFragment.BV(), "ImagesPublishFragment");
            Intrinsics.checkNotNullParameter(videoPublishEditModelLIZLLL, "<set-?>");
            imagesPublishFragment.g = videoPublishEditModelLIZLLL;
            C0TIW c0tiw2 = C0TIW.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("saveDraftPrePublish >>> reAssign mModel 2 >>> onDraftSaveSuccess >>> mModel = ");
            sb2.append(imagesPublishFragment.BV());
            c0tiw2.LJIIJ(StringBuilderCache.release(sb2));
            publishModelLIZIZ.setEditModel(imagesPublishFragment.BV());
            publishModelLIZIZ.setDraft(awemeDraft);
            c0tiw2.LJIIJ("saveDraftPrePublish fromNewDraft:true, prestartOnePublsihTask by PublishScheduler");
            PublishScheduler.prestartOnePublsihTask(PreStartPublishServiceFrom.PUBLISH_PAGE, publishModelLIZIZ, "imagePage");
            imagesPublishFragment.L1 = false;
            imagesPublishFragment.H1.onNext(Boxing.boxBoolean(imagesPublishFragment.L1));
        }
        ImagesPublishFragment imagesPublishFragment2 = this.this$0;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objMo960saveDraft0E7RQCE);
        if (thM1869exceptionOrNullimpl != null) {
            C0TIW c0tiw3 = C0TIW.LIZJ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("saveDraftPrePublish save draft failed, msg:");
            String message = thM1869exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "null";
            }
            sb3.append(message);
            sb3.append(", stop prePublish");
            c0tiw3.LJIIJ(StringBuilderCache.release(sb3));
            imagesPublishFragment2.L1 = false;
            imagesPublishFragment2.H1.onNext(Boxing.boxBoolean(imagesPublishFragment2.L1));
        }
        return Unit.INSTANCE;
    }
}
