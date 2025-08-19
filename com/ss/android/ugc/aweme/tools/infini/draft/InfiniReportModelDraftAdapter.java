package com.ss.android.ugc.aweme.tools.infini.draft;

import X.AbstractC749260TKn;
import X.C0RJG;
import X.C1289670jYY;
import X.C2317371Fga;
import X.C545390LKk;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.ComposerType;
import com.ss.android.ugc.aweme.services.composer.CreationTmpResource;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.draft.AlbumComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.BizDataComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.CameraComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.DataConfigComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FeatureConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FlowConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.IComposerDaftModel;
import com.ss.android.ugc.aweme.services.composer.draft.InfiniEditorComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.PublishComposerDraftModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.debugtool.DebugForceRemoveContentSourceSwitch;
import com.ss.ugc.aweme.creative.CreationModel;
import com.ss.ugc.aweme.creative.ReportModel;
import com.ss.ugc.aweme.creative.TemplateParams;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS422S0000000_9;
import kotlin.jvm.internal.AFLambdaS425S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KMutableProperty0;

/* loaded from: classes5.dex */
public final class InfiniReportModelDraftAdapter extends AbstractC749260TKn<ReportModel> {
    public final String LIZJ;

    @Override // X.InterfaceC428300Gk5
    public final String LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC749240TKl
    public final Object LIZJ() {
        EditReportModel editReportModel = this.LIZIZ.getEditReportModel();
        editReportModel.setContentType(CreationReviewerExtKt.LJJIL(this.LIZIZ));
        editReportModel.setContentSource(CreationReviewerExtKt.LJJIJLIJ(this.LIZIZ));
        editReportModel.setShootWay(this.LIZIZ.getEditReportModel().getShootWay());
        editReportModel.setCreativeRecommendmobModel(this.LIZIZ.getEditReportModel().getCreativeRecommendmobModel());
        editReportModel.setTemplateModelStickerEdited(this.LIZIZ.getEditReportModel().getTemplateModelStickerEdited());
        if (((Boolean) DebugForceRemoveContentSourceSwitch.LIZ.getValue()).booleanValue()) {
            editReportModel.setContentSource(null);
        }
        editReportModel.setRestoreCrashSource(null);
        return editReportModel;
    }

    public static List LJI(CreationModel creationModel) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C545390LKk[]{new C545390LKk(creationModel.getAlbumConfigDraftString(), AlbumComposerDraftModel.class, ComposerType.AlbumType.INSTANCE, AFLambdaS425S0000000_12.get$arr$(33)), new C545390LKk(creationModel.getBizdataConfigDraftString(), BizDataComposerDraftModel.class, ComposerType.BizDataType.INSTANCE, AFLambdaS422S0000000_9.get$arr$(64)), new C545390LKk(creationModel.getCameraConfigDraftString(), CameraComposerDraftModel.class, ComposerType.CameraType.INSTANCE, AFLambdaS422S0000000_9.get$arr$(65)), new C545390LKk(creationModel.getDataConfigDraftString(), DataConfigComposerDraftModel.class, ComposerType.DataConfigType.INSTANCE, AFLambdaS422S0000000_9.get$arr$(66)), new C545390LKk(creationModel.getFeatureConfigDraftString(), FeatureConfigDraftModel.class, ComposerType.FeatureConfigType.INSTANCE, AFLambdaS425S0000000_12.get$arr$(34)), new C545390LKk(creationModel.getFlowConfigDraftString(), FlowConfigDraftModel.class, ComposerType.FlowConfigType.INSTANCE, AFLambdaS425S0000000_12.get$arr$(35)), new C545390LKk(creationModel.getInfiniEditorConfigDraftString(), InfiniEditorComposerDraftModel.class, ComposerType.EditorType.INSTANCE, AFLambdaS422S0000000_9.get$arr$(67)), new C545390LKk(creationModel.getPublishConfigDraftString(), PublishComposerDraftModel.class, ComposerType.PublishType.INSTANCE, AFLambdaS422S0000000_9.get$arr$(68))});
    }

    @Override // X.InterfaceC749250TKm
    public final void LJ(Object obj) {
        CreationModel creationModel;
        CreationData creationData = this.LIZIZ;
        EditReportModel editReportModel = (EditReportModel) AbstractC749260TKn.LJFF(EditReportModel.class, obj);
        TemplateParams templateParams = new TemplateParams(null, null, null, null);
        templateParams.setAiUploadFromGroupId(C1289670jYY.LIZIZ());
        templateParams.setAiUploadLastGroupId(C0RJG.LIZ);
        templateParams.setAiUploadFromTemplateId(C1289670jYY.LIZIZ);
        editReportModel.setTemplateParams(templateParams);
        if (((Boolean) DebugForceRemoveContentSourceSwitch.LIZ.getValue()).booleanValue()) {
            editReportModel.setContentSource(null);
        }
        CreationModel creationModel2 = editReportModel.getCreationModel();
        if (creationModel2 != null) {
            try {
                Iterator it = LJI(creationModel2).iterator();
                while (it.hasNext()) {
                    LJII(this.LIZIZ, (C545390LKk) it.next());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.dr.inf54", "con1fdr", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        creationData.setEditReportModel(editReportModel);
        EditReportModel editReportModel2 = this.LIZIZ.getEditReportModel();
        if (editReportModel2 != null && (creationModel = editReportModel2.getCreationModel()) != null && !TextUtils.isEmpty(creationModel.getPresetTrackParamsForEvents())) {
            try {
                this.LIZIZ.getEditReportModel().setPresetTrackParamsForEvents((Map) C2317371Fga.LIZIZ.fromJson(creationModel.getPresetTrackParamsForEvents(), new TypeToken<Map<String, ? extends Map<String, ? extends String>>>() { // from class: X.088z
                }.getType()));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.dr.inf54", "con1fdr", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniReportModelDraftAdapter(KMutableProperty0<ReportModel> draftProperty, CreationData creationData) {
        super(draftProperty, creationData);
        Intrinsics.checkNotNullParameter(draftProperty, "draftProperty");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZJ = "ReportModel";
    }

    public static void LJII(CreationData creationData, C545390LKk c545390LKk) {
        Object objInvoke;
        String str = c545390LKk.LIZ;
        if (str != null) {
            if (creationData.getCreation() == null) {
                creationData.setCreation(new Creation(null, null, null, null, null, null, null, null, null, null, null, null, null, null, new CreationTmpResource(null), null, null, null, null, null, null, null, null, null));
            }
            IComposerDaftModel iComposerDaftModel = (IComposerDaftModel) GsonProtectorUtils.fromJson(C2317371Fga.LIZIZ, str, (Class) c545390LKk.LIZIZ);
            String tag = null;
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
            Object obj = c545390LKk.LIZJ;
            if (iComposerDaftModel != null) {
                tag = iComposerDaftModel.getTag();
            }
            Function1 function1FindConfigBuilder = iComposerServiceComposerService.findConfigBuilder(obj, tag);
            if (function1FindConfigBuilder != null && (objInvoke = function1FindConfigBuilder.invoke(iComposerDaftModel)) != null) {
                c545390LKk.LIZLLL.invoke(creationData, objInvoke);
            }
        }
    }
}
