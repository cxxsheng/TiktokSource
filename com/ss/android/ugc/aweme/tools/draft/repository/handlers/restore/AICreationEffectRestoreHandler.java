package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C0GU1;
import X.C1301720jrz;
import X.C1G59;
import X.C416440GEl;
import X.C418540GMn;
import X.C426490GhA;
import X.C429090GlM;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.property.AICreationEnableSuite;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcTemplateInfoGCC;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AlbumAutoFilmCCGModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GeneralPostThemeCCGModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateSubType;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideEffectMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.TemplateMusicInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.DynamicTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationEffectRestoreHandler extends BaseEffectDownloadHandler<EditPageSlideEffectMobModel> {
    public final String LIZIZ = "infini_edit_page_effect_restore";

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
    public final String LJIIIIZZ() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
    public final boolean LJIILJJIL(EditPageSlideEffectMobModel obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
    public final String LJ(EditPageSlideEffectMobModel editPageSlideEffectMobModel) {
        EditPageSlideEffectMobModel obj = editPageSlideEffectMobModel;
        Intrinsics.checkNotNullParameter(obj, "obj");
        Effect effect = obj.getEffect();
        if (effect != null) {
            return C418540GMn.LJJIII(effect);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
    public final String LJI(EditPageSlideEffectMobModel editPageSlideEffectMobModel) {
        EditPageSlideEffectMobModel obj = editPageSlideEffectMobModel;
        Intrinsics.checkNotNullParameter(obj, "obj");
        Effect effect = obj.getEffect();
        if (effect != null) {
            return effect.getUnzipPath();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
    public final List<EditPageSlideEffectMobModel> LJFF(AwemeDraft draft) {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Intrinsics.checkNotNullParameter(draft, "draft");
        if (draft.LLJILLL()) {
            InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = draft.LJJLIIIIJ();
            Intrinsics.checkNotNull(infiniProjectDraftDataLJJLIIIIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData");
            List<InfiniPackData> packData = ((InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ).getPackData();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(packData, 10));
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                InfiniEditEffectData editPageEffectData = ((InfiniPackData) it.next()).getEditPageEffectData();
                if (editPageEffectData == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null) {
                    editPageSlideEffectMobModel = new EditPageSlideEffectMobModel("", "", "", "", "", "", null, null, false, null, null, null, null, null, null, null, null, false, null, false, null, false, null, null);
                }
                arrayList.add(editPageSlideEffectMobModel);
            }
            return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        }
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler, X.InterfaceC426510GhC
    public final C429090GlM LIZ(C426490GhA params) {
        InfiniPackData infiniPackData;
        InfiniPackData infiniPackData2;
        InfiniPackData infiniPackData3;
        InfiniPackData infiniPackData4;
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkResourceValidity, isInfiniDraft: ");
        sb.append(params.LIZ.LLJILLL());
        sb.append(", isInfiniProjectData: ");
        sb.append(params.LIZ.LJJLIIIIJ() instanceof InfiniProjectData);
        C1G59.LJII(C416440GEl.LIZIZ, "AICreationEffectRestoreHandler", StringBuilderCache.release(sb));
        if (params.LIZ.LLJILLL() && (params.LIZ.LJJLIIIIJ() instanceof InfiniProjectData)) {
            InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = params.LIZ.LJJLIIIIJ();
            Intrinsics.checkNotNull(infiniProjectDraftDataLJJLIIIIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData");
            InfiniProjectData infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ;
            InfiniPackData infiniPackData5 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniProjectData.getPackData());
            if ((infiniPackData5 != null && InfiniPackDataReviewerExtKt.LJJIL(infiniPackData5) && !AvOutsideServiceImpl.LIZ().abTestService().abAICreationEnable()) || (((infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniProjectData.getPackData())) != null && InfiniPackDataReviewerExtKt.LJJJJ(infiniPackData) && (infiniPackData4 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniProjectData.getPackData())) != null && !InfiniPackDataReviewerExtKt.LJJLIIIJJIZ(infiniPackData4) && !AICreationEnableSuite.LIZ()) || ((infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniProjectData.getPackData())) != null && InfiniPackDataReviewerExtKt.LJJJJ(infiniPackData2) && (infiniPackData3 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniProjectData.getPackData())) != null && InfiniPackDataReviewerExtKt.LJJLIIIJJIZ(infiniPackData3)))) {
                final Context context = params.LIZJ.get();
                if (context != null) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "AICreationEffectRestoreHandler_forGroupChanged");
                    transmitHandler.post(new Runnable() { // from class: X.0Gm3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f112681, context);
                        }
                    });
                }
                InfiniPackData infiniPackData6 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniProjectData.getPackData());
                if (infiniPackData6 != null) {
                    infiniPackData6.setEditPageEffectData(new InfiniEditEffectData(new EditPageSlideEffectMobModel("", "", "", "", "", "", null, null, false, null, null, null, null, null, null, null, null, false, null, false, null, false, null, null), "", "", new StickerInfo(), new SlideImageTemplateModel(null, null, null, false, null, null, null, null, null), new SlideGenericTemplateModel(null, null, null, false, false, false, null, null, null, null, null, false, -1, null, null, null, null, null, null, null, null, new MvMobModel(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null), null, null, null, GenericTemplateSubType.Normal, false, null, new TemplateMusicInfo(null, 0.0f), false, null, null, new AigcTemplateInfoGCC(null, null)), new SlideEffectMusicModel(false, false, null, false, 1.0f, null), new EditImageTemplateModel("", null, false, null, null), new AlbumAutoFilmCCGModel(false, "", null, null, false), new GeneralPostThemeCCGModel(false, "general_post", null, null, null), null, null, null, null, false, new DynamicTemplateInfo(null, 0L, -1L, null, false)));
                }
            }
        }
        return super.LIZ(params);
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
    public final void LJIILIIL(EditPageSlideEffectMobModel obj, String path) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(path, "path");
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler, X.InterfaceC426510GhC
    public final C429090GlM LIZIZ(C426490GhA params, Function1<? super Integer, Unit> progressCallback) throws Throwable {
        String unzipPath;
        String strLJJIII;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AICreationEffectRestoreHandler] ");
        sb.append(this.LIZIZ);
        sb.append(" starts download");
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        DraftMobUtils.LJIILIIL(params.LIZ, false, this.LIZIZ, null);
        HashSet hashSet = (HashSet) params.LJ.get(this.LIZIZ);
        if (hashSet == null) {
            return C429090GlM.LJI;
        }
        C0GU1 c0gu1 = this.LIZ;
        Context context = params.LIZJ.get();
        if (context != null) {
            C1301720jrz.LIZIZ(new ALambdaS534S0200000_9(context, c0gu1, 42));
        }
        Map<String, Effect> mapLIZ = BaseEffectDownloadHandlerKt.LIZ(c0gu1, hashSet, progressCallback);
        LJIIJJI(params.LIZ, mapLIZ);
        ArrayList arrayList = new ArrayList();
        DraftMobUtils.LJIILIIL(params.LIZ, true, this.LIZIZ, null);
        for (EditPageSlideEffectMobModel obj : LJFF(params.LIZ)) {
            if (LJIILL(obj)) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                Effect effect = obj.getEffect();
                if (effect != null) {
                    unzipPath = effect.getUnzipPath();
                } else {
                    unzipPath = null;
                }
                Effect effect2 = obj.getEffect();
                if (effect2 != null) {
                    strLJJIII = C418540GMn.LJJIII(effect2);
                } else {
                    strLJJIII = null;
                }
                Effect effect3 = mapLIZ.get(strLJJIII);
                if (effect3 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[AICreationEffectRestoreHandler] ");
                    sb2.append(this.LIZIZ);
                    sb2.append(" replace path: ");
                    sb2.append(unzipPath);
                    sb2.append(" -> ");
                    sb2.append(effect3.getUnzipPath());
                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
                    AwemeDraft draft = params.LIZ;
                    String path = effect3.getUnzipPath();
                    Intrinsics.checkNotNullParameter(draft, "draft");
                    Intrinsics.checkNotNullParameter(path, "path");
                    LJIILIIL(obj, path);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[AICreationEffectRestoreHandler] ");
                    sb3.append(this.LIZIZ);
                    sb3.append(" download failed");
                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return C429090GlM.LJI;
        }
        return LJIIJ(params, mapLIZ, arrayList);
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
    public final C429090GlM LJIIJ(C426490GhA params, Map<String, ? extends Effect> idToEffectsMap, List<? extends EditPageSlideEffectMobModel> failedObjects) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(idToEffectsMap, "idToEffectsMap");
        Intrinsics.checkNotNullParameter(failedObjects, "failedObjects");
        InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = params.LIZ.LJJLIIIIJ();
        Intrinsics.checkNotNull(infiniProjectDraftDataLJJLIIIIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) ((InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ).getPackData());
        if (infiniPackData != null) {
            infiniPackData.setEditPageEffectData(new InfiniEditEffectData(new EditPageSlideEffectMobModel("", "", "", "", "", "", null, null, false, null, null, null, null, null, null, null, null, false, null, false, null, false, null, null), "", "", new StickerInfo(), new SlideImageTemplateModel(null, null, null, false, null, null, null, null, null), new SlideGenericTemplateModel(null, null, null, false, false, false, null, null, null, null, null, false, -1, null, null, null, null, null, null, null, null, new MvMobModel(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null), null, null, null, GenericTemplateSubType.Normal, false, null, new TemplateMusicInfo(null, 0.0f), false, null, null, new AigcTemplateInfoGCC(null, null)), new SlideEffectMusicModel(false, false, null, false, 1.0f, null), new EditImageTemplateModel("", null, false, null, null), new AlbumAutoFilmCCGModel(false, "", null, null, false), new GeneralPostThemeCCGModel(false, "general_post", null, null, null), null, null, null, null, false, new DynamicTemplateInfo(null, 0L, -1L, null, false)));
        }
        return super.LJIIJ(params, idToEffectsMap, failedObjects);
    }
}
