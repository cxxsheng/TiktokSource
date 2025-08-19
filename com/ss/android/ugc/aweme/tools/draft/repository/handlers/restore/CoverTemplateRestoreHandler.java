package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C1098190eZi;
import X.C2268221DjV;
import X.C426490GhA;
import X.C429090GlM;
import X.InterfaceC426510GhC;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback;
import com.bytedance.creationkit.jni.NPPreset;
import com.bytedance.creationkit.jni.ResourcePriorityStrategy;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftRepositoryUtilsKt;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.CoverTemplateRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S1220100_9;
import kotlin.jvm.internal.ALambdaS283S0300000_9;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CoverTemplateRestoreHandler implements InterfaceC426510GhC {
    public static final /* synthetic */ int LIZIZ = 0;
    public Disposable LIZ;

    @Override // X.InterfaceC426510GhC
    public final void LIZJ() {
        LJ();
    }

    public final void LJ() {
        Disposable disposable;
        Disposable disposable2 = this.LIZ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LIZ) != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC426510GhC
    public final void LIZLLL(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public static List LJFF(C426490GhA c426490GhA) {
        if (c426490GhA.LIZ.LLJILLL()) {
            if (c426490GhA.LIZ.LJJLIIIIJ() instanceof InfiniProjectData) {
                InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = c426490GhA.LIZ.LJJLIIIIJ();
                Intrinsics.checkNotNull(infiniProjectDraftDataLJJLIIIIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData");
                InfiniPackData coverPackData = ((InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ).getCoverPackData();
                if (coverPackData != null && coverPackData.getEditPageEffectData() != null) {
                    InfiniEditEffectData editPageEffectData = coverPackData.getEditPageEffectData();
                    Intrinsics.checkNotNull(editPageEffectData);
                    if (editPageEffectData.getSlideGenericTemplateModel() != null) {
                        InfiniEditEffectData editPageEffectData2 = coverPackData.getEditPageEffectData();
                        Intrinsics.checkNotNull(editPageEffectData2);
                        SlideGenericTemplateModel slideGenericTemplateModel = editPageEffectData2.getSlideGenericTemplateModel();
                        Intrinsics.checkNotNull(slideGenericTemplateModel);
                        if (slideGenericTemplateModel.getUseGenericTemplate()) {
                            InfiniEditEffectData editPageEffectData3 = coverPackData.getEditPageEffectData();
                            Intrinsics.checkNotNull(editPageEffectData3);
                            SlideGenericTemplateModel slideGenericTemplateModel2 = editPageEffectData3.getSlideGenericTemplateModel();
                            Intrinsics.checkNotNull(slideGenericTemplateModel2);
                            String genericTemplateStr = slideGenericTemplateModel2.getGenericTemplateStr();
                            if (genericTemplateStr != null && genericTemplateStr.length() != 0) {
                                InfiniEditEffectData editPageEffectData4 = coverPackData.getEditPageEffectData();
                                Intrinsics.checkNotNull(editPageEffectData4);
                                SlideGenericTemplateModel slideGenericTemplateModel3 = editPageEffectData4.getSlideGenericTemplateModel();
                                Intrinsics.checkNotNull(slideGenericTemplateModel3);
                                List listListOf = CollectionsKt__CollectionsJVMKt.listOf(slideGenericTemplateModel3);
                                if (listListOf != null) {
                                    return listListOf;
                                }
                            }
                        }
                    }
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZ(C426490GhA params) {
        C429090GlM c429090GlM;
        Intrinsics.checkNotNullParameter(params, "params");
        List<SlideGenericTemplateModel> listLJFF = LJFF(params);
        if (!(listLJFF instanceof Collection) || !listLJFF.isEmpty()) {
            for (SlideGenericTemplateModel slideGenericTemplateModel : listLJFF) {
                if (slideGenericTemplateModel == null) {
                    c429090GlM = C429090GlM.LJI;
                } else {
                    C2268221DjV.LIZ().LJJJLZIJ();
                    AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
                    appGenericTemplateService.LJJIJL();
                    GenericTemplate genericTemplate = new GenericTemplate((CKGenericTemplateModel) GsonUtil.fromJson(slideGenericTemplateModel.getGenericTemplateStr(), CKGenericTemplateModel.class));
                    C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                    ToolsLogUtil.i(c1098190eZi, "CoverTemplateRestoreHandler after check: isGenericTemplateReady() start");
                    C2268221DjV.LIZ().LJJJLZIJ();
                    boolean zIsGenericTemplateReady = appGenericTemplateService.isGenericTemplateReady(genericTemplate);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CoverTemplateRestoreHandler after check: isGenericTemplateReady() end, isReady = ");
                    sb.append(zIsGenericTemplateReady);
                    ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
                    if (zIsGenericTemplateReady) {
                        c429090GlM = C429090GlM.LJI;
                    } else {
                        c429090GlM = C429090GlM.LJII;
                    }
                }
                if (Intrinsics.areEqual(c429090GlM, C429090GlM.LJII)) {
                    return C429090GlM.LJII;
                }
            }
        }
        return C429090GlM.LJI;
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZIZ(final C426490GhA params, final Function1<? super Integer, Unit> progressCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        final List listLJFF = LJFF(params);
        LJ();
        DraftMobUtils.LJIILIIL(params.LIZ, false, "GenericTemplateRestoreHandler", null);
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        ToolsLogUtil.i(c1098190eZi, "CoverTemplateRestoreHandler GenericTemplate downloadResource start");
        C429090GlM c429090GlM = (C429090GlM) Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.CoverTemplateRestoreHandler$downloadResource$result$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<C429090GlM> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                this.LIZ.LIZ = DraftRepositoryUtilsKt.LJ(progressCallback, 120L, 1.5d, new ALambdaS534S0200000_9((SingleEmitter) emitter, (SingleEmitter<C429090GlM>) params, (C426490GhA) 45));
                final AtomicInteger atomicInteger = new AtomicInteger(listLJFF.size());
                List<SlideGenericTemplateModel> list = listLJFF;
                final CoverTemplateRestoreHandler coverTemplateRestoreHandler = this.LIZ;
                for (final SlideGenericTemplateModel slideGenericTemplateModel : list) {
                    final GenericTemplate genericTemplate = new GenericTemplate((CKGenericTemplateModel) GsonUtil.fromJson(slideGenericTemplateModel.getGenericTemplateStr(), CKGenericTemplateModel.class));
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    C2268221DjV.LIZ().LJJJLZIJ();
                    AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
                    final boolean zIsGenericTemplateReady = appGenericTemplateService.isGenericTemplateReady(genericTemplate);
                    C2268221DjV.LIZ().LJJJLZIJ();
                    appGenericTemplateService.LJIIIIZZ(genericTemplate, ResourcePriorityStrategy.InsertFrontAndPauseRunning, new NPGenericTemplatePresetProcessCallback() { // from class: X.0GYi
                        @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                        public final void onProgress(float f) {
                            C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("CoverTemplateRestoreHandler GenericTemplate downloadResource onProgress: onProgress: ");
                            sb.append(f);
                            ToolsLogUtil.d(c1098190eZi2, StringBuilderCache.release(sb));
                        }

                        @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                        public final void onFailure(NPError nPError) {
                            String template_id;
                            CKGenericTemplateModel genericTemplateModel;
                            C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("CoverTemplateRestoreHandler GenericTemplate downloadResource onFailure: ");
                            GenericTemplate genericTemplate2 = genericTemplate;
                            String msg = null;
                            if (genericTemplate2 != null && (genericTemplateModel = genericTemplate2.getGenericTemplateModel()) != null) {
                                template_id = genericTemplateModel.getTemplate_id();
                            } else {
                                template_id = null;
                            }
                            sb.append(template_id);
                            sb.append(", onFailure");
                            ToolsLogUtil.e(c1098190eZi2, StringBuilderCache.release(sb));
                            CoverTemplateRestoreHandler coverTemplateRestoreHandler2 = coverTemplateRestoreHandler;
                            SlideGenericTemplateModel slideGenericTemplateModel2 = slideGenericTemplateModel;
                            boolean z = zIsGenericTemplateReady;
                            long j = jCurrentTimeMillis;
                            coverTemplateRestoreHandler2.getClass();
                            CreativeMonitorExperiment.LJII("tools_edit_generic_template_download_perf", new ALambdaS0S1220100_9(slideGenericTemplateModel2, z, j, "draft restore", false, nPError, 0));
                            if (atomicInteger.decrementAndGet() == 0) {
                                SingleEmitter<C429090GlM> singleEmitter = emitter;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("message: ");
                                if (nPError != null) {
                                    msg = nPError.getMsg();
                                }
                                sb2.append(msg);
                                singleEmitter.onSuccess(new C429090GlM(-702, null, StringBuilderCache.release(sb2), true, 5, null, 16));
                            }
                            coverTemplateRestoreHandler.LJ();
                        }

                        @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                        public final void onSuccess(NPPreset nPPreset) {
                            String template_id;
                            CKGenericTemplateModel genericTemplateModel;
                            C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("CoverTemplateRestoreHandler GenericTemplate downloadResource onSuccess: ");
                            GenericTemplate genericTemplate2 = genericTemplate;
                            if (genericTemplate2 != null && (genericTemplateModel = genericTemplate2.getGenericTemplateModel()) != null) {
                                template_id = genericTemplateModel.getTemplate_id();
                            } else {
                                template_id = null;
                            }
                            sb.append(template_id);
                            sb.append(", currentPreset: ");
                            sb.append(nPPreset);
                            ToolsLogUtil.i(c1098190eZi2, StringBuilderCache.release(sb));
                            CoverTemplateRestoreHandler coverTemplateRestoreHandler2 = coverTemplateRestoreHandler;
                            SlideGenericTemplateModel slideGenericTemplateModel2 = slideGenericTemplateModel;
                            boolean z = zIsGenericTemplateReady;
                            long j = jCurrentTimeMillis;
                            coverTemplateRestoreHandler2.getClass();
                            CreativeMonitorExperiment.LJII("tools_edit_generic_template_download_perf", new ALambdaS0S1220100_9(slideGenericTemplateModel2, z, j, "draft restore", true, null, 0));
                            if (atomicInteger.decrementAndGet() == 0) {
                                coverTemplateRestoreHandler.getClass();
                                emitter.onSuccess(C429090GlM.LJI);
                            }
                            coverTemplateRestoreHandler.LJ();
                        }
                    });
                }
            }
        }).timeout(120L, TimeUnit.SECONDS, new SingleSource() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.CoverTemplateRestoreHandler$downloadResource$result$2
            @Override // io.reactivex.SingleSource
            public final void subscribe(SingleObserver<? super C429090GlM> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                CoverTemplateRestoreHandler coverTemplateRestoreHandler = this.a;
                MapModeKtxKt.runOnUiThread(coverTemplateRestoreHandler, 0L, new ALambdaS283S0300000_9((SingleObserver) it, (SingleObserver<? super C429090GlM>) coverTemplateRestoreHandler, (CoverTemplateRestoreHandler) listLJFF, (List<SlideGenericTemplateModel>) 18));
            }
        }).blockingGet();
        DraftMobUtils.LJIILIIL(params.LIZ, true, "CoverTemplateRestoreHandler", null);
        ToolsLogUtil.i(c1098190eZi, "CoverTemplateRestoreHandler GenericTemplate downloadResource end");
        Intrinsics.checkNotNull(c429090GlM);
        return c429090GlM;
    }
}
