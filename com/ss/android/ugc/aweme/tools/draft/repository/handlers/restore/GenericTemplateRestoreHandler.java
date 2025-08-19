package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C1098190eZi;
import X.C2268221DjV;
import X.C426490GhA;
import X.C429090GlM;
import X.InterfaceC426510GhC;
import android.content.Context;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback;
import com.bytedance.creationkit.jni.NPPreset;
import com.bytedance.creationkit.jni.ResourcePriorityStrategy;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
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
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.GenericTemplateRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S1220100_9;
import kotlin.jvm.internal.ALambdaS130S0400000_9;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class GenericTemplateRestoreHandler implements InterfaceC426510GhC {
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

    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(com.ss.android.ugc.aweme.draft.model.AwemeDraft r3) {
        /*
            boolean r0 = r3.LLJILLL()
            if (r0 == 0) goto L5d
            com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData r0 = r3.LJJLIIIIJ()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData
            if (r0 == 0) goto L5d
            com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData r1 = r3.LJJLIIIIJ()
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r1 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData) r1
            java.util.List r0 = r1.getPackData()
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r1 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r1
            if (r1 == 0) goto L5e
            java.lang.String r3 = r1.getCoverUrl()
            if (r3 != 0) goto L3d
            java.util.List r0 = r1.getOriginDataList()
            if (r0 == 0) goto L5e
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData) r0
            if (r0 == 0) goto L5e
            java.lang.String r3 = r0.getDraftDirFilePath()
        L3d:
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJIJIL(r1)
            if (r0 == 0) goto L5d
            if (r3 == 0) goto L5d
            int r0 = r3.length()
            if (r0 == 0) goto L5d
            com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer$Companion r2 = com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer.Companion
            java.io.File r1 = new java.io.File
            r1.<init>(r3)
            r0 = 400(0x190, float:5.6E-43)
            android.graphics.Bitmap r1 = X.C421910GZm.LIZ(r0, r1)
            java.lang.String r0 = "generic_template_restore_handler"
            r2.setFirstFrameUltraBitmap(r0, r1)
        L5d:
            return
        L5e:
            r3 = 0
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.GenericTemplateRestoreHandler.LJFF(com.ss.android.ugc.aweme.draft.model.AwemeDraft):void");
    }

    public static List LJI(C426490GhA c426490GhA) {
        if (c426490GhA.LIZ.LLJILLL()) {
            if (c426490GhA.LIZ.LJJLIIIIJ() instanceof InfiniProjectData) {
                InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = c426490GhA.LIZ.LJJLIIIIJ();
                Intrinsics.checkNotNull(infiniProjectDraftDataLJJLIIIIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData");
                List<InfiniPackData> packData = ((InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ).getPackData();
                ArrayList arrayList = new ArrayList();
                for (Object obj : packData) {
                    InfiniPackData infiniPackData = (InfiniPackData) obj;
                    if (infiniPackData.getEditPageEffectData() != null) {
                        InfiniEditEffectData editPageEffectData = infiniPackData.getEditPageEffectData();
                        Intrinsics.checkNotNull(editPageEffectData);
                        if (editPageEffectData.getSlideGenericTemplateModel() != null) {
                            InfiniEditEffectData editPageEffectData2 = infiniPackData.getEditPageEffectData();
                            Intrinsics.checkNotNull(editPageEffectData2);
                            SlideGenericTemplateModel slideGenericTemplateModel = editPageEffectData2.getSlideGenericTemplateModel();
                            Intrinsics.checkNotNull(slideGenericTemplateModel);
                            if (slideGenericTemplateModel.getUseGenericTemplate()) {
                                InfiniEditEffectData editPageEffectData3 = infiniPackData.getEditPageEffectData();
                                Intrinsics.checkNotNull(editPageEffectData3);
                                SlideGenericTemplateModel slideGenericTemplateModel2 = editPageEffectData3.getSlideGenericTemplateModel();
                                Intrinsics.checkNotNull(slideGenericTemplateModel2);
                                String genericTemplateStr = slideGenericTemplateModel2.getGenericTemplateStr();
                                if (genericTemplateStr != null && genericTemplateStr.length() != 0) {
                                    arrayList.add(obj);
                                }
                            }
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    InfiniEditEffectData editPageEffectData4 = ((InfiniPackData) it.next()).getEditPageEffectData();
                    Intrinsics.checkNotNull(editPageEffectData4);
                    SlideGenericTemplateModel slideGenericTemplateModel3 = editPageEffectData4.getSlideGenericTemplateModel();
                    Intrinsics.checkNotNull(slideGenericTemplateModel3);
                    arrayList2.add(slideGenericTemplateModel3);
                }
                return arrayList2;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsJVMKt.listOf(c426490GhA.LIZ.LJZ());
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00eb, code lost:
    
        if ((!r8.LIZ) != false) goto L57;
     */
    @Override // X.InterfaceC426510GhC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C429090GlM LIZ(X.C426490GhA r18) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.GenericTemplateRestoreHandler.LIZ(X.0GhA):X.0GlM");
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZIZ(final C426490GhA params, final Function1<? super Integer, Unit> progressCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        final List listLJI = LJI(params);
        LJ();
        DraftMobUtils.LJIILIIL(params.LIZ, false, "GenericTemplateRestoreHandler", null);
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        ToolsLogUtil.i(c1098190eZi, "GenericTemplateRestoreHandler GenericTemplate downloadResource start");
        C429090GlM c429090GlM = (C429090GlM) Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.GenericTemplateRestoreHandler$downloadResource$result$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<C429090GlM> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                this.LIZ.LIZ = DraftRepositoryUtilsKt.LJ(progressCallback, 120L, 1.5d, new ALambdaS534S0200000_9((SingleEmitter) emitter, (SingleEmitter<C429090GlM>) params, (C426490GhA) 47));
                final AtomicInteger atomicInteger = new AtomicInteger(listLJI.size());
                List<SlideGenericTemplateModel> list = listLJI;
                final GenericTemplateRestoreHandler genericTemplateRestoreHandler = this.LIZ;
                final C426490GhA c426490GhA = params;
                for (final SlideGenericTemplateModel slideGenericTemplateModel : list) {
                    final GenericTemplate genericTemplate = new GenericTemplate((CKGenericTemplateModel) GsonUtil.fromJson(slideGenericTemplateModel.getGenericTemplateStr(), CKGenericTemplateModel.class));
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    C2268221DjV.LIZ().LJJJLZIJ();
                    AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
                    final boolean zIsGenericTemplateReady = appGenericTemplateService.isGenericTemplateReady(genericTemplate);
                    C2268221DjV.LIZ().LJJJLZIJ();
                    appGenericTemplateService.LJIILL(genericTemplate);
                    C2268221DjV.LIZ().LJJJLZIJ();
                    appGenericTemplateService.LJIIIIZZ(genericTemplate, ResourcePriorityStrategy.InsertFrontAndPauseRunning, new NPGenericTemplatePresetProcessCallback() { // from class: X.0GYh
                        @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                        public final void onProgress(float f) {
                            C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("GenericTemplateRestoreHandler GenericTemplate downloadResource onProgress: onProgress: ");
                            sb.append(f);
                            ToolsLogUtil.d(c1098190eZi2, StringBuilderCache.release(sb));
                        }

                        @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                        public final void onSuccess(NPPreset nPPreset) {
                            String template_id;
                            CKGenericTemplateModel genericTemplateModel;
                            C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("GenericTemplateRestoreHandler GenericTemplate downloadResource onSuccess: ");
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
                            GenericTemplateRestoreHandler genericTemplateRestoreHandler2 = genericTemplateRestoreHandler;
                            SlideGenericTemplateModel slideGenericTemplateModel2 = slideGenericTemplateModel;
                            boolean z = zIsGenericTemplateReady;
                            long j = jCurrentTimeMillis;
                            genericTemplateRestoreHandler2.getClass();
                            CreativeMonitorExperiment.LJII("tools_edit_generic_template_download_perf", new ALambdaS0S1220100_9(slideGenericTemplateModel2, z, j, "draft restore", true, null, 1));
                            C2268221DjV.LIZ().LJJJLZIJ();
                            AppGenericTemplateService.LIZ.LJIILJJIL(genericTemplate, nPPreset);
                            if (atomicInteger.decrementAndGet() == 0) {
                                genericTemplateRestoreHandler.getClass();
                                GenericTemplateRestoreHandler genericTemplateRestoreHandler3 = genericTemplateRestoreHandler;
                                AwemeDraft awemeDraft = c426490GhA.LIZ;
                                genericTemplateRestoreHandler3.getClass();
                                GenericTemplateRestoreHandler.LJFF(awemeDraft);
                                emitter.onSuccess(C429090GlM.LJI);
                            }
                            genericTemplateRestoreHandler.LJ();
                        }

                        @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                        public final void onFailure(NPError nPError) {
                            String template_id;
                            String string;
                            CKGenericTemplateModel genericTemplateModel;
                            C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("GenericTemplateRestoreHandler GenericTemplate downloadResource onFailure: ");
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
                            GenericTemplateRestoreHandler genericTemplateRestoreHandler2 = genericTemplateRestoreHandler;
                            SlideGenericTemplateModel slideGenericTemplateModel2 = slideGenericTemplateModel;
                            boolean z = zIsGenericTemplateReady;
                            long j = jCurrentTimeMillis;
                            genericTemplateRestoreHandler2.getClass();
                            CreativeMonitorExperiment.LJII("tools_edit_generic_template_download_perf", new ALambdaS0S1220100_9(slideGenericTemplateModel2, z, j, "draft restore", false, nPError, 1));
                            if (atomicInteger.decrementAndGet() == 0) {
                                SingleEmitter<C429090GlM> singleEmitter = emitter;
                                Context context = c426490GhA.LIZJ.get();
                                if (context != null) {
                                    string = context.getString(R.string.__res_0x7f1135e9);
                                } else {
                                    string = null;
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("message: ");
                                if (nPError != null) {
                                    msg = nPError.getMsg();
                                }
                                sb2.append(msg);
                                singleEmitter.onSuccess(new C429090GlM(-702, string, StringBuilderCache.release(sb2), false, 5, null, 16));
                            }
                            genericTemplateRestoreHandler.LJ();
                        }
                    });
                }
            }
        }).timeout(120L, TimeUnit.SECONDS, new SingleSource() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.GenericTemplateRestoreHandler$downloadResource$result$2
            @Override // io.reactivex.SingleSource
            public final void subscribe(SingleObserver<? super C429090GlM> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                GenericTemplateRestoreHandler genericTemplateRestoreHandler = this.a;
                MapModeKtxKt.runOnUiThread(genericTemplateRestoreHandler, 0L, new ALambdaS130S0400000_9(params, (C426490GhA) it, (SingleObserver<? super C429090GlM>) genericTemplateRestoreHandler, (GenericTemplateRestoreHandler) listLJI, (List<SlideGenericTemplateModel>) 4));
            }
        }).blockingGet();
        DraftMobUtils.LJIILIIL(params.LIZ, true, "GenericTemplateRestoreHandler", null);
        ToolsLogUtil.i(c1098190eZi, "GenericTemplateRestoreHandler GenericTemplate downloadResource end");
        Intrinsics.checkNotNull(c429090GlM);
        return c429090GlM;
    }
}
