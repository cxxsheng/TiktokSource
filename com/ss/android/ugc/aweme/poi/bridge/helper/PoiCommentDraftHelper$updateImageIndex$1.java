package com.ss.android.ugc.aweme.poi.bridge.helper;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.helper.PoiCommentDraftHelper$updateImageIndex$1", f = "PoiCommentDraftHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class PoiCommentDraftHelper$updateImageIndex$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ int $fromPosition;
    public final /* synthetic */ Function2<Boolean, Throwable, Unit> $onResult;
    public final /* synthetic */ AVPublishInfo $publishInfo;
    public final /* synthetic */ int $toPosition;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PoiCommentDraftHelper$updateImageIndex$1(AVPublishInfo aVPublishInfo, int i, int i2, Function2<? super Boolean, ? super Throwable, Unit> function2, String str, Continuation<? super PoiCommentDraftHelper$updateImageIndex$1> continuation) {
        super(2, continuation);
        this.$publishInfo = aVPublishInfo;
        this.$fromPosition = i;
        this.$toPosition = i2;
        this.$onResult = function2;
        this.$creationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiCommentDraftHelper$updateImageIndex$1(this.$publishInfo, this.$fromPosition, this.$toPosition, this.$onResult, this.$creationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Object objCreateFailure;
        List<ImageEditBean> imageAlbumItems;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Lazy lazy = PoiCommentDraftHelper.LIZ;
            Object objLJ = PoiCommentDraftHelper.LJ(this.$publishInfo, this.$fromPosition, this.$toPosition);
            Function2<Boolean, Throwable, Unit> function2 = this.$onResult;
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objLJ);
            if (thM1869exceptionOrNullimpl != null && function2 != null) {
                function2.invoke(Boxing.boxBoolean(false), thM1869exceptionOrNullimpl);
            }
            AVPublishInfo aVPublishInfo = this.$publishInfo;
            String str = this.$creationId;
            int i = this.$fromPosition;
            int i2 = this.$toPosition;
            Function2<Boolean, Throwable, Unit> function22 = this.$onResult;
            if (Result.m1873isSuccessimpl(objLJ)) {
                ((Boolean) objLJ).booleanValue();
                if (str.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    objCreateFailure = ResultKt.createFailure(new IllegalArgumentException("creation id is empty"));
                    Result.m1866constructorimpl(objCreateFailure);
                } else {
                    IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
                    if (iExternalService != null) {
                        AwemeDraft awemeDraftQueryDraft = iExternalService.draftService().queryDraft(1, str);
                        if (awemeDraftQueryDraft == null) {
                            objCreateFailure = ResultKt.createFailure(new IllegalStateException("AwemeDraft is null"));
                            Result.m1866constructorimpl(objCreateFailure);
                        } else {
                            ImageAlbumData imageAlbumDataLJJL = awemeDraftQueryDraft.LJJL();
                            if (imageAlbumDataLJJL != null && (imageAlbumItems = imageAlbumDataLJJL.getImageAlbumItems()) != null && !imageAlbumItems.isEmpty()) {
                                if (i >= 0 && i < imageAlbumItems.size() && i2 >= 0 && i2 < imageAlbumItems.size()) {
                                    try {
                                        Intrinsics.checkNotNull(imageAlbumItems, "null cannot be cast to non-null type kotlin.collections.MutableList<com.ss.android.ugc.aweme.images.ImageEditBean>");
                                        TypeIntrinsics.asMutableList(imageAlbumItems);
                                        imageAlbumItems.add(i2, imageAlbumItems.remove(i));
                                        iExternalService.draftService().updateDraft(DraftSaveFrom.LOCAL_LIFE, awemeDraftQueryDraft);
                                        BaseShortVideoContext videoContext = aVPublishInfo.getVideoContext();
                                        if (videoContext != null) {
                                            iExternalService.localLifeService().updateVideoContextImageIndex(videoContext, i, i2);
                                        }
                                        objCreateFailure = Boolean.TRUE;
                                        Result.m1866constructorimpl(objCreateFailure);
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.br.h.poi39", "udrimpos7bwljw6a", "java/lang/Exception", ProfileManager.VERSION);
                                        objCreateFailure = ResultKt.createFailure(e);
                                        Result.m1866constructorimpl(objCreateFailure);
                                    }
                                } else {
                                    objCreateFailure = ResultKt.createFailure(new IllegalArgumentException("position out of bounds"));
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                            } else {
                                objCreateFailure = ResultKt.createFailure(new IllegalStateException("DB draft image items is null or empty"));
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                        }
                    } else {
                        objCreateFailure = ResultKt.createFailure(new RuntimeException("IExternalService is null"));
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                }
                Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl2 != null) {
                    if (function22 != null) {
                        function22.invoke(Boxing.boxBoolean(false), thM1869exceptionOrNullimpl2);
                    }
                    PoiCommentDraftHelper.LJ(aVPublishInfo, i2, i);
                }
                if (Result.m1873isSuccessimpl(objCreateFailure)) {
                    ((Boolean) objCreateFailure).booleanValue();
                    if (function22 != null) {
                        function22.invoke(Boxing.boxBoolean(true), null);
                    }
                    PoiCommentImgKevaHelper.LIZ(aVPublishInfo);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
