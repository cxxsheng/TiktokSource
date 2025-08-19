package com.ss.android.ugc.gamora.editor.effectsticker.fetcher;

import X.C0RVP;
import X.C1098190eZi;
import X.C2268221DjV;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback;
import com.bytedance.creationkit.jni.NPPreset;
import com.bytedance.creationkit.jni.ResourcePriorityStrategy;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.CreateEnableMockDownloadFail;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.repository.api.IGenericTemplateResourceDownloader;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS130S0400000_9;
import kotlin.jvm.internal.ALambdaS283S0300000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DefaultGenericTemplateResourceDownloader implements IGenericTemplateResourceDownloader {
    public final EditEffectPanelPerfMonitor LIZ;

    public DefaultGenericTemplateResourceDownloader(EditEffectPanelPerfMonitor editEffectPanelPerfMonitor) {
        Intrinsics.checkNotNullParameter(editEffectPanelPerfMonitor, "editEffectPanelPerfMonitor");
        this.LIZ = editEffectPanelPerfMonitor;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IGenericTemplateResourceDownloader
    public final boolean isGenericTemplateReady(GenericTemplate genericTemplate) {
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        C2268221DjV.LIZ().LJJJLZIJ();
        return AppGenericTemplateService.LIZ.isGenericTemplateReady(genericTemplate);
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IGenericTemplateResourceDownloader
    public final void LIZJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        ToolsLogUtil.d(C1098190eZi.LIZIZ, "cancelGenericTemplateTask empty impl");
        GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
        if (genericTemplate != null && genericTemplate.getGenericTemplateModel() != null) {
            C2268221DjV.LIZ().LJJJLZIJ();
            AppGenericTemplateService.LIZ.LJIJ(genericTemplate);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IGenericTemplateResourceDownloader
    public final void LIZ(Effect effect, final IFetchEffectListener iFetchEffectListener) {
        final CKGenericTemplateModel genericTemplateModel;
        Intrinsics.checkNotNullParameter(effect, "effect");
        iFetchEffectListener.onStart(effect);
        final GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
        if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            C2268221DjV.LIZ().LJJJLZIJ();
            AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
            final boolean zIsGenericTemplateReady = appGenericTemplateService.isGenericTemplateReady(genericTemplate);
            NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback = new NPGenericTemplatePresetProcessCallback() { // from class: com.ss.android.ugc.gamora.editor.effectsticker.fetcher.DefaultGenericTemplateResourceDownloader$fetchGenericTemplate$1$genericTemplatePresetProcessCallback$1
                @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                public final void onProgress(final float f) {
                    ThreadExtensionKt.LIZLLL(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.gamora.editor.effectsticker.fetcher.DefaultGenericTemplateResourceDownloader$fetchGenericTemplate$1$genericTemplatePresetProcessCallback$1$onProgress$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("fetchGenericTemplate onProgress: ");
                            sb.append(f);
                            ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb));
                            return Unit.INSTANCE;
                        }
                    });
                }

                @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                public final void onSuccess(NPPreset nPPreset) {
                    EditSlideGenericPerfMonitor.LJ(genericTemplateModel, zIsGenericTemplateReady, true, jCurrentTimeMillis, "preload", null, 0, false, 224);
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS130S0400000_9(genericTemplate, nPPreset, this, iFetchEffectListener, 14));
                }

                @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                public final void onFailure(NPError nPError) {
                    Integer numValueOf;
                    String msg;
                    Integer numValueOf2;
                    String msg2;
                    Integer numValueOf3;
                    Integer numValueOf4;
                    String msg3;
                    C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GenericTemplate download onFailure/onCancel, errorCode=");
                    String msg4 = null;
                    if (nPError != null) {
                        numValueOf = Integer.valueOf(nPError.getCode());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(",desc=");
                    if (nPError != null) {
                        msg = nPError.getMsg();
                    } else {
                        msg = null;
                    }
                    sb.append(msg);
                    ToolsLogUtil.e(c1098190eZi, StringBuilderCache.release(sb));
                    if (nPError != null && nPError.getCode() == -108) {
                        EditEffectPanelPerfMonitor editEffectPanelPerfMonitor = this.LIZ;
                        GenericTemplate genericTemplate2 = genericTemplate;
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        if (nPError != null) {
                            numValueOf4 = Integer.valueOf(nPError.getCode());
                            msg3 = nPError.getMsg();
                            msg4 = nPError.getMsg();
                        } else {
                            numValueOf4 = null;
                            msg3 = null;
                        }
                        editEffectPanelPerfMonitor.LJIJJ(genericTemplate2, jCurrentTimeMillis2, numValueOf4, msg3, msg4, false);
                        return;
                    }
                    EditEffectPanelPerfMonitor editEffectPanelPerfMonitor2 = this.LIZ;
                    GenericTemplate genericTemplate3 = genericTemplate;
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    if (nPError != null) {
                        numValueOf2 = Integer.valueOf(nPError.getCode());
                        msg2 = nPError.getMsg();
                    } else {
                        numValueOf2 = null;
                        msg2 = null;
                    }
                    EditEffectPanelPerfMonitor.LJIL(editEffectPanelPerfMonitor2, genericTemplate3, jCurrentTimeMillis3, numValueOf2, msg2, null, null, 48);
                    GenericTemplate genericTemplate4 = genericTemplate;
                    if (nPError != null) {
                        numValueOf3 = Integer.valueOf(nPError.getCode());
                        msg4 = nPError.getMsg();
                    } else {
                        numValueOf3 = null;
                    }
                    EditSlideGenericPerfMonitor.LIZJ(genericTemplate4, numValueOf3, msg4);
                    EditSlideGenericPerfMonitor.LJ(genericTemplateModel, zIsGenericTemplateReady, false, jCurrentTimeMillis, "preload", nPError, 0, false, 192);
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS283S0300000_9(iFetchEffectListener, genericTemplate, nPError, 28));
                }
            };
            C2268221DjV.LIZ().LJJJLZIJ();
            appGenericTemplateService.LJIILL(genericTemplate);
            EditSlideGenericPerfMonitor.LJIILLIIL(genericTemplate, System.currentTimeMillis());
            this.LIZ.LJJII(genericTemplate, System.currentTimeMillis());
            C2268221DjV.LIZ().LJJJLZIJ();
            appGenericTemplateService.LJIIIIZZ(genericTemplate, ResourcePriorityStrategy.InsertFrontOnly, nPGenericTemplatePresetProcessCallback);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IGenericTemplateResourceDownloader
    public final void LIZIZ(Effect effect, final C0RVP c0rvp, final boolean z, final boolean z2) {
        final CKGenericTemplateModel genericTemplateModel;
        ResourcePriorityStrategy resourcePriorityStrategy;
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (!GenericTemplateExtKt.isGenericTemplate(effect)) {
            ToolsLogUtil.d(C1098190eZi.LIZIZ, "[fetchGenericTemplate] error is not genericTemplate template");
            if (c0rvp != null) {
                c0rvp.onFailed(effect, new ExceptionResult(-1), null);
                return;
            }
            return;
        }
        if (((Boolean) CreateEnableMockDownloadFail.LIZ.getValue()).booleanValue()) {
            if (c0rvp != null) {
                c0rvp.onFailed(effect, new ExceptionResult(-1001), null);
                return;
            }
            return;
        }
        final GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
        if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            C2268221DjV.LIZ().LJJJLZIJ();
            AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
            final boolean zIsGenericTemplateReady = appGenericTemplateService.isGenericTemplateReady(genericTemplate);
            NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback = new NPGenericTemplatePresetProcessCallback() { // from class: com.ss.android.ugc.gamora.editor.effectsticker.fetcher.DefaultGenericTemplateResourceDownloader$downloadGenericTemplate$1$genericTemplatePresetProcessCallback$1
                @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                public final void onProgress(final float f) {
                    final GenericTemplate genericTemplate2 = genericTemplate;
                    final C0RVP c0rvp2 = c0rvp;
                    ThreadExtensionKt.LIZLLL(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.gamora.editor.effectsticker.fetcher.DefaultGenericTemplateResourceDownloader$downloadGenericTemplate$1$genericTemplatePresetProcessCallback$1$onProgress$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            String title;
                            String template_id;
                            CKGenericTemplateModel genericTemplateModel2;
                            CKGenericTemplateModel genericTemplateModel3;
                            float f2 = f * 100;
                            C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("GenericTemplate download onProgress: ");
                            sb.append(f);
                            sb.append(", tempProgress：");
                            sb.append(f2);
                            ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb));
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("downloadGenericTemplate onProgress，effect: ");
                            GenericTemplate genericTemplate3 = genericTemplate2;
                            if (genericTemplate3 != null && (genericTemplateModel3 = genericTemplate3.getGenericTemplateModel()) != null) {
                                title = genericTemplateModel3.getTitle();
                            } else {
                                title = null;
                            }
                            sb2.append(title);
                            sb2.append(", effectId: ");
                            GenericTemplate genericTemplate4 = genericTemplate2;
                            if (genericTemplate4 != null && (genericTemplateModel2 = genericTemplate4.getGenericTemplateModel()) != null) {
                                template_id = genericTemplateModel2.getTemplate_id();
                            } else {
                                template_id = null;
                            }
                            sb2.append(template_id);
                            StringBuilderCache.release(sb2);
                            C0RVP c0rvp3 = c0rvp2;
                            if (c0rvp3 != null) {
                                c0rvp3.onProgress(genericTemplate2, (int) f2, null);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }

                @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                public final void onSuccess(final NPPreset nPPreset) {
                    EditSlideGenericPerfMonitor.LJ(genericTemplateModel, zIsGenericTemplateReady, true, jCurrentTimeMillis, "download", null, 0, z2, 96);
                    final GenericTemplate genericTemplate2 = genericTemplate;
                    final DefaultGenericTemplateResourceDownloader defaultGenericTemplateResourceDownloader = this;
                    final boolean z3 = zIsGenericTemplateReady;
                    final C0RVP c0rvp2 = c0rvp;
                    ThreadExtensionKt.LIZLLL(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.gamora.editor.effectsticker.fetcher.DefaultGenericTemplateResourceDownloader$downloadGenericTemplate$1$genericTemplatePresetProcessCallback$1$onSuccess$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:44:0x00d8  */
                        @Override // kotlin.jvm.functions.Function0
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                            /*
                                r5 = this;
                                X.0eZi r3 = X.C1098190eZi.LIZIZ
                                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                java.lang.String r0 = "GenericTemplate download onSuccess: "
                                r1.append(r0)
                                com.ss.android.ugc.aweme.sticker.template.GenericTemplate r0 = r2
                                r2 = 0
                                if (r0 == 0) goto Le8
                                com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r0.getGenericTemplateModel()
                                if (r0 == 0) goto Le8
                                java.lang.String r0 = r0.getTemplate_id()
                            L1a:
                                r1.append(r0)
                                java.lang.String r0 = ", currentPreset: "
                                r1.append(r0)
                                com.bytedance.creationkit.jni.NPPreset r0 = r3
                                r1.append(r0)
                                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.i(r3, r0)
                                com.ss.android.ugc.gamora.editor.effectsticker.fetcher.DefaultGenericTemplateResourceDownloader r0 = r4
                                com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor r4 = r0.LIZ
                                com.ss.android.ugc.aweme.sticker.template.GenericTemplate r3 = r2
                                long r0 = java.lang.System.currentTimeMillis()
                                r4.LJJIFFI(r3, r0)
                                X.0Tsv r0 = X.C2268221DjV.LIZ()
                                r0.LJJJLZIJ()
                                com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService r3 = com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService.LIZ
                                com.ss.android.ugc.aweme.sticker.template.GenericTemplate r1 = r2
                                com.bytedance.creationkit.jni.NPPreset r0 = r3
                                r3.LJIILJJIL(r1, r0)
                                com.ss.android.ugc.aweme.sticker.template.GenericTemplate r0 = r2
                                boolean r0 = com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt.isEffectTypeOfGenericTemplate(r0)
                                if (r0 == 0) goto L91
                                com.bytedance.creationkit.jni.NPPreset r0 = r3
                                if (r0 == 0) goto L91
                                com.bytedance.ies.nle.editor_jni.NLEModel r0 = r0.getContentModel()
                                if (r0 == 0) goto L91
                                java.util.ArrayList r0 = r0.LJJJJJL()
                                if (r0 == 0) goto L91
                                java.util.Iterator r4 = r0.iterator()
                            L67:
                                boolean r0 = r4.hasNext()
                                if (r0 == 0) goto Le6
                                java.lang.Object r3 = r4.next()
                                r0 = r3
                                com.bytedance.ies.nle.editor_jni.NLEResourceNode r0 = (com.bytedance.ies.nle.editor_jni.NLEResourceNode) r0
                                com.bytedance.ies.nle.editor_jni.NLEResType r1 = r0.LJIIIIZZ()
                                com.bytedance.ies.nle.editor_jni.NLEResType r0 = com.bytedance.ies.nle.editor_jni.NLEResType.EFFECT
                                if (r1 != r0) goto L67
                            L7c:
                                com.bytedance.ies.nle.editor_jni.NLEResourceNode r3 = (com.bytedance.ies.nle.editor_jni.NLEResourceNode) r3
                                if (r3 == 0) goto L91
                                java.lang.String r1 = r3.LJ()
                                if (r1 == 0) goto L91
                                int r0 = r1.length()
                                if (r0 <= 0) goto L91
                                com.ss.android.ugc.aweme.sticker.template.GenericTemplate r0 = r2
                                r0.setFilePath(r1)
                            L91:
                                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                java.lang.String r0 = "downloadGenericTemplate onSuccess，effect: "
                                r1.append(r0)
                                com.ss.android.ugc.aweme.sticker.template.GenericTemplate r0 = r2
                                if (r0 == 0) goto Le4
                                com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r0.getGenericTemplateModel()
                                if (r0 == 0) goto Le4
                                java.lang.String r0 = r0.getTitle()
                            La8:
                                r1.append(r0)
                                java.lang.String r0 = ", effectId: "
                                r1.append(r0)
                                com.ss.android.ugc.aweme.sticker.template.GenericTemplate r0 = r2
                                if (r0 == 0) goto Le2
                                com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r0.getGenericTemplateModel()
                                if (r0 == 0) goto Le2
                                java.lang.String r0 = r0.getTemplate_id()
                            Lbe:
                                r1.append(r0)
                                com.bytedance.memoryx.StringBuilderCache.release(r1)
                                boolean r0 = r5
                                if (r0 == 0) goto Ld8
                                X.0RVP r1 = r6
                                boolean r0 = r1 instanceof X.InterfaceC431510GpG
                                if (r0 == 0) goto Ld8
                                X.0GpG r1 = (X.InterfaceC431510GpG) r1
                                com.ss.android.ugc.aweme.sticker.template.GenericTemplate r0 = r2
                                r1.LJIIIZ(r0)
                            Ld5:
                                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                return r0
                            Ld8:
                                X.0RVP r1 = r6
                                if (r1 == 0) goto Ld5
                                com.ss.android.ugc.aweme.sticker.template.GenericTemplate r0 = r2
                                r1.onSuccess(r0, r2)
                                goto Ld5
                            Le2:
                                r0 = r2
                                goto Lbe
                            Le4:
                                r0 = r2
                                goto La8
                            Le6:
                                r3 = r2
                                goto L7c
                            Le8:
                                r0 = r2
                                goto L1a
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.effectsticker.fetcher.DefaultGenericTemplateResourceDownloader$downloadGenericTemplate$1$genericTemplatePresetProcessCallback$1$onSuccess$1.invoke():java.lang.Object");
                        }
                    });
                }

                @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                public final void onFailure(NPError nPError) {
                    Integer numValueOf;
                    String msg;
                    Integer numValueOf2;
                    String msg2;
                    Integer numValueOf3;
                    Integer numValueOf4;
                    String msg3;
                    C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GenericTemplate download onFailure/onCancel, errorCode=");
                    String msg4 = null;
                    if (nPError != null) {
                        numValueOf = Integer.valueOf(nPError.getCode());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(",desc=");
                    if (nPError != null) {
                        msg = nPError.getMsg();
                    } else {
                        msg = null;
                    }
                    sb.append(msg);
                    ToolsLogUtil.e(c1098190eZi, StringBuilderCache.release(sb));
                    if (nPError != null && nPError.getCode() == -108) {
                        EditEffectPanelPerfMonitor editEffectPanelPerfMonitor = this.LIZ;
                        GenericTemplate genericTemplate2 = genericTemplate;
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        if (nPError != null) {
                            numValueOf4 = Integer.valueOf(nPError.getCode());
                            msg3 = nPError.getMsg();
                            msg4 = nPError.getMsg();
                        } else {
                            numValueOf4 = null;
                            msg3 = null;
                        }
                        editEffectPanelPerfMonitor.LJIJJ(genericTemplate2, jCurrentTimeMillis2, numValueOf4, msg3, msg4, z);
                        return;
                    }
                    EditEffectPanelPerfMonitor editEffectPanelPerfMonitor2 = this.LIZ;
                    GenericTemplate genericTemplate3 = genericTemplate;
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    if (nPError != null) {
                        numValueOf2 = Integer.valueOf(nPError.getCode());
                        msg2 = nPError.getMsg();
                    } else {
                        numValueOf2 = null;
                        msg2 = null;
                    }
                    EditEffectPanelPerfMonitor.LJIL(editEffectPanelPerfMonitor2, genericTemplate3, jCurrentTimeMillis3, numValueOf2, msg2, Boolean.valueOf(z), null, 32);
                    GenericTemplate genericTemplate4 = genericTemplate;
                    if (nPError != null) {
                        numValueOf3 = Integer.valueOf(nPError.getCode());
                        msg4 = nPError.getMsg();
                    } else {
                        numValueOf3 = null;
                    }
                    EditSlideGenericPerfMonitor.LIZJ(genericTemplate4, numValueOf3, msg4);
                    EditSlideGenericPerfMonitor.LJ(genericTemplateModel, zIsGenericTemplateReady, false, jCurrentTimeMillis, "download", nPError, 0, false, 192);
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS283S0300000_9(c0rvp, genericTemplate, nPError, 27));
                }
            };
            C2268221DjV.LIZ().LJJJLZIJ();
            appGenericTemplateService.LJIILL(genericTemplate);
            EditSlideGenericPerfMonitor.LJIILLIIL(genericTemplate, System.currentTimeMillis());
            this.LIZ.LJJII(genericTemplate, System.currentTimeMillis());
            C2268221DjV.LIZ().LJJJLZIJ();
            if (z2) {
                resourcePriorityStrategy = ResourcePriorityStrategy.InsertFrontOnly;
            } else {
                resourcePriorityStrategy = ResourcePriorityStrategy.InsertFrontAndPauseRunning;
            }
            appGenericTemplateService.LJIIIIZZ(genericTemplate, resourcePriorityStrategy, nPGenericTemplatePresetProcessCallback);
        }
    }
}
