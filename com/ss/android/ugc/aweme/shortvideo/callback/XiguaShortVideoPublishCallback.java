package com.ss.android.ugc.aweme.shortvideo.callback;

import X.C0GHI;
import X.C1301720jrz;
import X.C1FEY;
import X.C1G59;
import X.C2268221DjV;
import X.C416000GCt;
import X.C502410JgK;
import X.C519560KJb;
import X.C520050KKy;
import X.C545560LLb;
import X.C749650TMa;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.PublishDraftManager;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishException;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishedEditHelper;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS138S1200000_9;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes11.dex */
public final class XiguaShortVideoPublishCallback implements PublishCallback {
    public String publishId = "";

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "XiguaShortVideoPublishCallback";
    }

    public final void onError(VideoPublishException e, PublishModel model) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(model, "model");
    }

    public final String getPublishId() {
        return this.publishId;
    }

    public final void onCancel() {
        C545560LLb.LIZJ.LJIIJ("XiguaShortVideoPublishCallback onCancel");
    }

    public final void setPublishId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.publishId = value;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onNoClickProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdateV2(String str, float f) {
        PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onFinish(EndResult result, PublishModel model) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        PublishCallback.DefaultImpls.onFinish(this, result, model);
        if (result instanceof C502410JgK) {
            onSuccess(((C502410JgK) result).LIZ, model);
        } else if (result instanceof C520050KKy) {
            onError(new VideoPublishException(((C520050KKy) result).LIZ.LIZLLL, false), model);
        } else {
            if (result instanceof C519560KJb) {
                onCancel();
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public final void onSuccess(CreateBaseAwemeResponse response, PublishModel model) {
        UploadSaveModel saveModel;
        String localFinalPath;
        VideoPublishEditModel videoPublishEditModel;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(model, "model");
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShortVideoPublishCallback onSuccess hash=");
        sb.append(hashCode());
        sb.append("\n ");
        sb.append(Log.getStackTraceString(new Throwable()));
        c545560LLb.LJIIJ(StringBuilderCache.release(sb));
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("args is ");
        sb2.append(model.getEditModel());
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb2));
        if (model.getPublishType() == 0) {
            BaseShortVideoContext editModel = model.getEditModel();
            Intrinsics.checkNotNull(editModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
            VideoPublishEditModel videoPublishEditModel2 = (VideoPublishEditModel) editModel;
            localFinalPath = videoPublishEditModel2.getLocalFinalPath();
            saveModel = videoPublishEditModel2.getPublishModel().getSaveModel();
        } else {
            saveModel = null;
            localFinalPath = null;
        }
        if (!TextUtils.isEmpty(localFinalPath)) {
            response.setSaveModel(saveModel);
            FileUtils.LJIJ(C1FEY.LJIIJJI);
        }
        PublishedEditHelper.LIZ.getClass();
        PublishedEditHelper.LJ(response, model);
        if (model.getPublishType() == 0) {
            BaseShortVideoContext editModel2 = model.getEditModel();
            if ((editModel2 instanceof VideoPublishEditModel) && (videoPublishEditModel = (VideoPublishEditModel) editModel2) != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ShortVideoPublishCallback [onSuccess]: video creationId = ");
                sb3.append(videoPublishEditModel.getEditContextModel().getCreationId());
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
                ALambdaS241S0300000_18 aLambdaS241S0300000_18 = new ALambdaS241S0300000_18(this, response, videoPublishEditModel, 23);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                String draftPrimaryKey = videoPublishEditModel.getDraftPrimaryKey();
                if (draftPrimaryKey == null && (draftPrimaryKey = videoPublishEditModel.getEditContextModel().getCreationId()) == null) {
                    draftPrimaryKey = "";
                }
                if (!C416000GCt.LIZ()) {
                    C1301720jrz.LIZLLL(new ALambdaS138S1200000_9(draftPrimaryKey, (String) objectRef, (Ref.ObjectRef<AwemeDraft>) aLambdaS241S0300000_18, (Function1<? super AwemeDraft, Unit>) 5));
                } else {
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new XiguaShortVideoPublishCallback$queryDraftAsync$1(draftPrimaryKey, objectRef, aLambdaS241S0300000_18, null), 2, null);
                }
            } else {
                return;
            }
        }
        if (model.getEditModel() instanceof VideoPublishEditModel) {
            BaseShortVideoContext editModel3 = model.getEditModel();
            Intrinsics.checkNotNull(editModel3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
            String draftPrimaryKey2 = editModel3.getDraftPrimaryKey();
            C749650TMa.LIZ.getClass();
            if (Intrinsics.areEqual(draftPrimaryKey2, C749650TMa.LJFF())) {
                C749650TMa.LJIIJ("");
            }
        }
    }

    public final void handleAfterVideoPublished(CreateBaseAwemeResponse createBaseAwemeResponse, VideoPublishEditModel videoPublishEditModel, AwemeDraft awemeDraft) {
        String strLJJIJIIJI;
        DraftMonitorLog.LIZIZ("ShortVideoPublishCallback handleAfterDeleteDraftForVideo");
        if (awemeDraft != null) {
            strLJJIJIIJI = awemeDraft.LJJIJIIJI();
        } else {
            strLJJIJIIJI = null;
        }
        PublishDraftManager.LIZJ(videoPublishEditModel, strLJJIJIIJI, "xigua_publish_success");
        if (!PublishScheduler.nextPublishTaskExist()) {
            C545560LLb.LIZJ.LJIIJ("OriginFramesUploader CleanRecordIntermediateFile");
            C2268221DjV.LIZ().LJIILLIIL().cleanInvalidIntermediateFile("publish_page");
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdate(String stage, State state, PublishModel model, Object obj) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(model, "model");
        PublishCallback.DefaultImpls.onStageUpdate(this, stage, state, model, obj);
        if (Intrinsics.areEqual(stage, "STAGE_XIGUA_DELETE_DRAFT")) {
            C1301720jrz.LIZLLL(new ALambdaS849S0100000_18(model, 42));
            C749650TMa.LIZ.getClass();
            C749650TMa.LJIIJ(null);
        }
        model.setDraft(null);
    }
}
