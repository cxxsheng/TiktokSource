package com.ss.android.ugc.aweme.servicimpl.aicreation.queue.serviceimpl.template;

import X.C0GQE;
import X.C0GYJ;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcAsyncTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.creative.AigcTemplateCoverImg;
import com.ss.ugc.aweme.creative.CoverImgModel;
import com.ss.ugc.aweme.pixelplastic.AigcItem;
import com.ss.ugc.aweme.pixelplastic.AigcSlotParams;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsJVMKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.serviceimpl.template.AsyncTemplateUtilKt$downloadAigcTemplateResource$1$1$1$1", f = "AsyncTemplateUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AsyncTemplateUtilKt$downloadAigcTemplateResource$1$1$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0GQE $templateAigcRequestModel;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncTemplateUtilKt$downloadAigcTemplateResource$1$1$1$1(C0GQE c0gqe, Continuation<? super AsyncTemplateUtilKt$downloadAigcTemplateResource$1$1$1$1> continuation) {
        super(2, continuation);
        this.$templateAigcRequestModel = c0gqe;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AsyncTemplateUtilKt$downloadAigcTemplateResource$1$1$1$1 asyncTemplateUtilKt$downloadAigcTemplateResource$1$1$1$1 = new AsyncTemplateUtilKt$downloadAigcTemplateResource$1$1$1$1(this.$templateAigcRequestModel, continuation);
        asyncTemplateUtilKt$downloadAigcTemplateResource$1$1$1$1.L$0 = obj;
        return asyncTemplateUtilKt$downloadAigcTemplateResource$1$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AwemeDraft awemeDraft, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(awemeDraft, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AigcTemplateCoverImg aigcTemplateCoverImg;
        AigcTemplateCoverImg aigcTemplateCoverImg2;
        String preAigcResult;
        AigcItem aigcItem;
        CoverImgModel coverImgModel;
        InfiniProjectData infiniProjectData;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        AigcInfoModel aigcInfoModel;
        AigcAsyncTemplateInfo aigcAsyncTemplateInfo;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AwemeDraft awemeDraft = (AwemeDraft) this.L$0;
            InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = awemeDraft.LJJLIIIIJ();
            String str = null;
            if ((infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) && (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) != null && (packData = infiniProjectData.getPackData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (aigcInfoModel = editPageEffectData.getAigcInfoModel()) != null && (aigcAsyncTemplateInfo = aigcInfoModel.getAigcAsyncTemplateInfo()) != null) {
                C0GQE c0gqe = this.$templateAigcRequestModel;
                aigcAsyncTemplateInfo.setTaskStatus(3);
                aigcAsyncTemplateInfo.setAigcResult(GsonUtil.toJson(c0gqe.LIZ()));
            }
            if (awemeDraft.LJLJLJ().getCoverImgModel() == null) {
                awemeDraft.LJLJLJ().setCoverImgModel(new CoverImgModel(null, null, null, null));
            }
            CoverImgModel coverImgModel2 = awemeDraft.LJLJLJ().getCoverImgModel();
            if (coverImgModel2 != null) {
                aigcTemplateCoverImg = coverImgModel2.getAigcTemplateCoverImg();
            } else {
                aigcTemplateCoverImg = null;
            }
            if (aigcTemplateCoverImg == null && (coverImgModel = awemeDraft.LJLJLJ().getCoverImgModel()) != null) {
                coverImgModel.setAigcTemplateCoverImg(new AigcTemplateCoverImg(null));
            }
            CoverImgModel coverImgModel3 = awemeDraft.LJLJLJ().getCoverImgModel();
            if (coverImgModel3 != null && (aigcTemplateCoverImg2 = coverImgModel3.getAigcTemplateCoverImg()) != null) {
                C0GYJ c0gyjLIZ = this.$templateAigcRequestModel.LIZ();
                Lazy lazy = AsyncTemplateUtilKt.LIZ;
                Iterator<T> it = c0gyjLIZ.LJFF().iterator();
                while (true) {
                    if (it.hasNext()) {
                        List<AigcItem> aigcItems = ((AigcSlotParams) it.next()).getAigcItems();
                        if (aigcItems != null && (aigcItem = (AigcItem) CollectionsKt___CollectionsKt.firstOrNull((List) aigcItems)) != null) {
                            preAigcResult = aigcItem.getPreAigcResult();
                        } else {
                            preAigcResult = null;
                        }
                        if (StringExtKt.isNotNullOrEmpty(preAigcResult) && preAigcResult != null && StringsKt__StringsJVMKt.endsWith$default(preAigcResult, "png", false, 2, null) && FileUtils.LIZ(preAigcResult)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("enterEditPageForAigcTemplate getFirstAigcResult aigcResult:");
                            sb.append(preAigcResult);
                            AsyncTemplateUtilKt.LIZJ(StringBuilderCache.release(sb));
                            str = preAigcResult;
                            break;
                        }
                    } else {
                        AsyncTemplateUtilKt.LIZJ("enterEditPageForAigcTemplate getFirstAigcResult null");
                        break;
                    }
                }
                aigcTemplateCoverImg2.setAigcResultImg(str);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
