package com.ss.android.ugc.aweme.tools.infini.launch;

import X.C0LCC;
import X.C1879060ytB;
import X.C1879080ytD;
import X.C1879100ytF;
import X.C2268221DjV;
import X.C754690TcG;
import X.C760440TlX;
import X.C761090Tma;
import X.C762400Toh;
import X.C766790Tvm;
import X.InterfaceC1876150yoU;
import X.InterfaceC1879140ytJ;
import X.InterfaceC718340Rzp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.NPFILLMODE;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt;
import com.ss.android.ugc.aweme.property.ToolsFollowUseTemplateRatio;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateScene;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.InfiniTrackModel;
import com.ss.android.ugc.aweme.tools.infini.launch.AnnualMemoryPackComposer2NLEModel;
import com.ss.android.ugc.aweme.tools.infini.launch.PixelPlasticPackComposer2NLEModelKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.pixelplastic.AlbumAutoFilmPerformanceMob;
import com.ss.ugc.aweme.pixelplastic.PixelMaterialGCC;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticEnterFrom;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticPerformanceMob;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS292S0300000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class AnnualMemoryPackComposer2NLEModel implements InterfaceC718340Rzp {
    public static final C0LCC LIZIZ = new C0LCC();
    public static CKGenericTemplateModel LIZJ;
    public static long LIZLLL;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(639));

    @Override // X.InterfaceC718340Rzp
    public final NLEModel LIZ(PackComposer composer, Pair<Integer, Integer> surfaceSize, final CreationData creationData, final InfiniPackData data) throws InterruptedException {
        C762400Toh c762400Toh;
        PixelPlasticContextModel contextModel;
        PixelPlasticPerformanceMob performanceMob;
        PixelPlasticContextModel contextModel2;
        AlbumAutoFilmPerformanceMob albumAutoFilmPerformanceMob;
        PixelPlasticContextModel contextModel3;
        PixelPlasticPerformanceMob performanceMob2;
        PixelPlasticContextModel contextModel4;
        PixelPlasticPerformanceMob performanceMob3;
        PixelPlasticContextModel contextModel5;
        PixelPlasticPerformanceMob performanceMob4;
        PixelPlasticContextModel contextModel6;
        AlbumAutoFilmPerformanceMob albumAutoFilmPerformanceMob2;
        PixelPlasticContextModel contextModel7;
        Intrinsics.checkNotNullParameter(composer, "composer");
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        Intrinsics.checkNotNullParameter(data, "data");
        final CKGenericTemplateModel cKGenericTemplateModel = LIZJ;
        if (cKGenericTemplateModel == null) {
            return new DefaultPackComposer2NLEModel().LIZ(composer, surfaceSize, creationData, data);
        }
        if (creationData != null) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            C760440TlX c760440TlX = C760440TlX.LIZ;
            boolean zLLLZ = CreationReviewerExtKt.LLLZ(creationData);
            PixelPlasticEnterFrom mvSource = null;
            if (ToolsFollowUseTemplateRatio.LIZ()) {
                c762400Toh = new C762400Toh(((InterfaceC1876150yoU) this.LIZ.getValue()).LJI(new GenericTemplate(cKGenericTemplateModel)));
            } else {
                c762400Toh = null;
            }
            InfiniTrackModel infiniTrackModelLIZIZ = c760440TlX.LIZIZ(composer, surfaceSize, c762400Toh, zLLLZ, ToolsFollowUseTemplateRatio.LIZ());
            C754690TcG.LIZIZ(new ALambdaS292S0300000_18(creationData, data, infiniTrackModelLIZIZ, 60));
            NLEModel nLEModelLIZ = new C766790Tvm(infiniTrackModelLIZIZ).LIZ();
            C761090Tma c761090Tma = C761090Tma.LIZJ;
            c761090Tma.LJIIJ("PixelPlasticPackComposer2NLEModel start build buildNLE");
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = 2;
            NPApplyTarget nPApplyTarget = new NPApplyTarget(nLEModelLIZ);
            nPApplyTarget.setEnableCloneSlots(true);
            nPApplyTarget.setNPFillMode(NPFILLMODE.NPCrop);
            PixelPlasticModel pixelPlasticModel = creationData.getPixelPlasticModel();
            if (pixelPlasticModel != null && (contextModel7 = pixelPlasticModel.getContextModel()) != null) {
                mvSource = contextModel7.getMvSource();
            }
            nPApplyTarget.setLoopDecode(Intrinsics.areEqual(mvSource, PixelPlasticEnterFrom.PageAnchor.INSTANCE));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("flexibleSlots -- set loopDecode to ");
            sb.append(nPApplyTarget.getLoopDecode());
            c761090Tma.LJIIJ(StringBuilderCache.release(sb));
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            PixelPlasticModel pixelPlasticModel2 = creationData.getPixelPlasticModel();
            if (pixelPlasticModel2 != null && (contextModel6 = pixelPlasticModel2.getContextModel()) != null && (albumAutoFilmPerformanceMob2 = contextModel6.getAlbumAutoFilmPerformanceMob()) != null) {
                albumAutoFilmPerformanceMob2.setTimestampApplyTemplateStart(jCurrentTimeMillis2);
            }
            PixelPlasticModel pixelPlasticModel3 = creationData.getPixelPlasticModel();
            if (pixelPlasticModel3 != null && (contextModel5 = pixelPlasticModel3.getContextModel()) != null && (performanceMob4 = contextModel5.getPerformanceMob()) != null) {
                performanceMob4.setTimestampApplyTemplateStart(jCurrentTimeMillis2);
            }
            InterfaceC1879140ytJ interfaceC1879140ytJ = new InterfaceC1879140ytJ() { // from class: X.0TmZ
                @Override // X.InterfaceC1879140ytJ
                public final void LIZ(ArrayList<TrackChangeInfo> arrayList) {
                }

                @Override // X.InterfaceC1879140ytJ
                public final void LIZJ() {
                }

                @Override // X.InterfaceC1879140ytJ
                public final void LIZLLL(NPError nPError) {
                    C761090Tma c761090Tma2 = C761090Tma.LIZJ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("PixelPlasticPackComposer2NLEModel applyGenericTemplate onFailure ");
                    sb2.append(cKGenericTemplateModel.getTemplate_id());
                    c761090Tma2.LJIIJ(StringBuilderCache.release(sb2));
                    intRef.element = 0;
                    C0LCC c0lcc = AnnualMemoryPackComposer2NLEModel.LIZIZ;
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                    c0lcc.getClass();
                    AnnualMemoryPackComposer2NLEModel.LIZLLL = jCurrentTimeMillis3;
                    countDownLatch.countDown();
                }

                @Override // X.InterfaceC1879140ytJ
                public final void onProgress(float f) {
                    C761090Tma c761090Tma2 = C761090Tma.LIZJ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("PixelPlasticPackComposer2NLEModel onProgress: ");
                    sb2.append(f);
                    sb2.append(", ");
                    sb2.append(cKGenericTemplateModel.getTemplate_id());
                    c761090Tma2.LJIIJ(StringBuilderCache.release(sb2));
                }

                @Override // X.InterfaceC1879140ytJ
                public final void LIZIZ(GenericTemplate genericTemplate, TaskStatus taskStatus) {
                    Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
                    Intrinsics.checkNotNullParameter(taskStatus, "taskStatus");
                }

                @Override // X.InterfaceC1879140ytJ
                public final void LJ(NPApplyTarget nPApplyTarget2, ArrayList<TrackChangeInfo> arrayList) {
                    SlideGenericTemplateModel slideGenericTemplateModel;
                    Object obj;
                    String str;
                    int index;
                    List<PixelMaterialGCC> pixelMaterialGCC;
                    int iValueOf;
                    String name;
                    String name2;
                    PixelPlasticContextModel contextModel8;
                    PixelPlasticEnterFrom mvSource2;
                    PixelPlasticContextModel contextModel9;
                    PixelPlasticEnterFrom mvSource3;
                    Object obj2;
                    MvMobModel mvMobModel;
                    PixelPlasticContextModel contextModel10;
                    PixelPlasticEnterFrom fromMvScene;
                    String name3;
                    PixelPlasticContextModel contextModel11;
                    PixelPlasticEnterFrom fromMvSource;
                    C761090Tma c761090Tma2 = C761090Tma.LIZJ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("PixelPlasticPackComposer2NLEModel applyGenericTemplate onSuccess ");
                    sb2.append(cKGenericTemplateModel.getTemplate_id());
                    c761090Tma2.LJIIJ(StringBuilderCache.release(sb2));
                    intRef.element = 1;
                    AnnualMemoryPackComposer2NLEModel annualMemoryPackComposer2NLEModel = this;
                    CreationData creationData2 = creationData;
                    InfiniPackData infiniPackData = data;
                    CKGenericTemplateModel cKGenericTemplateModel2 = cKGenericTemplateModel;
                    annualMemoryPackComposer2NLEModel.getClass();
                    InfiniEditEffectData editPageEffectData = infiniPackData.getEditPageEffectData();
                    if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null) {
                        slideGenericTemplateModel.setApplied(true);
                        slideGenericTemplateModel.setTemplateId(cKGenericTemplateModel2.getTemplate_id());
                        slideGenericTemplateModel.setTemplateName(cKGenericTemplateModel2.getTitle());
                        slideGenericTemplateModel.setType(Long.valueOf(cKGenericTemplateModel2.getType()));
                        slideGenericTemplateModel.setUseGenericTemplate(true);
                        slideGenericTemplateModel.setGenericTemplateStr(GsonUtil.toJson(cKGenericTemplateModel2));
                        Map<String, Object> business_data = cKGenericTemplateModel2.getBusiness_data();
                        String name4 = null;
                        if (business_data != null) {
                            obj = business_data.get("music_id");
                        } else {
                            obj = null;
                        }
                        if (obj instanceof String) {
                            str = (String) obj;
                        } else {
                            str = null;
                        }
                        slideGenericTemplateModel.setMusicId(str);
                        slideGenericTemplateModel.setRequestId(cKGenericTemplateModel2.getReq_id());
                        slideGenericTemplateModel.setConvertToClips(false);
                        if (CreationReviewerExtKt.LIZIZ(creationData2)) {
                            index = GenericTemplateScene.MultiToOne.getIndex();
                        } else {
                            index = GenericTemplateScene.Follow.getIndex();
                        }
                        slideGenericTemplateModel.setScene(index);
                        PixelPlasticModel pixelPlasticModel4 = creationData2.getPixelPlasticModel();
                        if (pixelPlasticModel4 != null) {
                            pixelMaterialGCC = pixelPlasticModel4.getPixelMaterialGCC();
                        } else {
                            pixelMaterialGCC = null;
                        }
                        slideGenericTemplateModel.setPixelMaterialGCC(pixelMaterialGCC);
                        List<PixelRequireMaterial> listLIZJ = PixelPlasticPackComposer2NLEModelKt.LIZJ(cKGenericTemplateModel2, false);
                        if (listLIZJ != null) {
                            iValueOf = Integer.valueOf(listLIZJ.size());
                        } else {
                            iValueOf = 0;
                        }
                        slideGenericTemplateModel.setMvSlotCnt(iValueOf);
                        if (StringExtKt.isNotNullOrEmpty(CreationReviewerExtKt.LJJJJJ(creationData2, null))) {
                            slideGenericTemplateModel.setMvSource(CreationReviewerExtKt.LJJJJJ(creationData2, null));
                            MvMobModel mvMobModel2 = slideGenericTemplateModel.getMvMobModel();
                            if (mvMobModel2 != null) {
                                mvMobModel2.setMvSource(CreationReviewerExtKt.LJJJJJ(creationData2, null));
                            }
                        } else {
                            PixelPlasticModel pixelPlasticModel5 = creationData2.getPixelPlasticModel();
                            if (pixelPlasticModel5 != null && (contextModel9 = pixelPlasticModel5.getContextModel()) != null && (mvSource3 = contextModel9.getMvSource()) != null) {
                                name = mvSource3.getName();
                            } else {
                                name = null;
                            }
                            slideGenericTemplateModel.setMvSource(name);
                            MvMobModel mvMobModel3 = slideGenericTemplateModel.getMvMobModel();
                            if (mvMobModel3 != null) {
                                PixelPlasticModel pixelPlasticModel6 = creationData2.getPixelPlasticModel();
                                if (pixelPlasticModel6 != null && (contextModel8 = pixelPlasticModel6.getContextModel()) != null && (mvSource2 = contextModel8.getMvSource()) != null) {
                                    name2 = mvSource2.getName();
                                } else {
                                    name2 = null;
                                }
                                mvMobModel3.setMvSource(name2);
                            }
                        }
                        if (!CreationReviewerExtKt.LIZIZ(creationData2)) {
                            slideGenericTemplateModel.setFromMVId(slideGenericTemplateModel.getTemplateId());
                            MvMobModel mvMobModel4 = slideGenericTemplateModel.getMvMobModel();
                            if (mvMobModel4 != null) {
                                mvMobModel4.setFromMVId(slideGenericTemplateModel.getTemplateId());
                            }
                        }
                        MvMobModel mvMobModel5 = slideGenericTemplateModel.getMvMobModel();
                        if (mvMobModel5 != null) {
                            PixelPlasticModel pixelPlasticModel7 = creationData2.getPixelPlasticModel();
                            if (pixelPlasticModel7 != null && (contextModel11 = pixelPlasticModel7.getContextModel()) != null && (fromMvSource = contextModel11.getFromMvSource()) != null) {
                                name3 = fromMvSource.getName();
                            } else {
                                name3 = null;
                            }
                            mvMobModel5.setFromMvSource(name3);
                        }
                        MvMobModel mvMobModel6 = slideGenericTemplateModel.getMvMobModel();
                        if (mvMobModel6 != null) {
                            mvMobModel6.setTemplateSubType(C0U83.LJIIIIZZ(cKGenericTemplateModel2));
                        }
                        String loki_id = cKGenericTemplateModel2.getLoki_id();
                        if (loki_id != null && !StringsKt__StringsKt.isBlank(loki_id) && !Intrinsics.areEqual("0", cKGenericTemplateModel2.getLoki_id())) {
                            slideGenericTemplateModel.setTemplateLokiId(cKGenericTemplateModel2.getLoki_id());
                        }
                        MvMobModel mvMobModel7 = slideGenericTemplateModel.getMvMobModel();
                        if (mvMobModel7 != null) {
                            PixelPlasticModel pixelPlasticModel8 = creationData2.getPixelPlasticModel();
                            if (pixelPlasticModel8 != null && (contextModel10 = pixelPlasticModel8.getContextModel()) != null && (fromMvScene = contextModel10.getFromMvScene()) != null) {
                                name4 = fromMvScene.getName();
                            }
                            mvMobModel7.setFromMvScene(name4);
                        }
                        Map<String, Object> business_data2 = cKGenericTemplateModel2.getBusiness_data();
                        if (business_data2 != null && (obj2 = business_data2.get("provider")) != null && (mvMobModel = slideGenericTemplateModel.getMvMobModel()) != null) {
                            mvMobModel.setProvider(String.valueOf(NumberOperationKt.toInt(obj2)));
                        }
                    }
                    CreationReviewerExtKt.Y(creationData2);
                    C0LCC c0lcc = AnnualMemoryPackComposer2NLEModel.LIZIZ;
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                    c0lcc.getClass();
                    AnnualMemoryPackComposer2NLEModel.LIZLLL = jCurrentTimeMillis3;
                    countDownLatch.countDown();
                }
            };
            C1879060ytB c1879060ytB = new C1879060ytB(creationData, new GenericTemplate(cKGenericTemplateModel), nPApplyTarget, C2268221DjV.LIZ().LJJIJL().LIZIZ(creationData.getEditContextModel().getCreationId(), DraftResourceType.EFFECT_CACHE), null, null, null, null, 384);
            if (!C1879080ytD.LIZJ(c1879060ytB)) {
                C1879080ytD.LIZLLL(c1879060ytB);
            }
            C1879100ytF c1879100ytF = new C1879100ytF(c1879060ytB, interfaceC1879140ytJ);
            C1879080ytD.LIZ = c1879100ytF;
            c1879100ytF.LIZ();
            try {
                countDownLatch.await(((Number) PixelPlasticFollowApplyTemplateAwaitTime.LIZ.getValue()).intValue(), TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.lau.ann44", "bunle", "java/lang/InterruptedException", ProfileManager.VERSION);
                C761090Tma c761090Tma2 = C761090Tma.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("InterruptedException=");
                sb2.append(e.getMessage());
                c761090Tma2.LJIIJ(StringBuilderCache.release(sb2));
            }
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            PixelPlasticModel pixelPlasticModel4 = creationData.getPixelPlasticModel();
            if (pixelPlasticModel4 != null && (contextModel4 = pixelPlasticModel4.getContextModel()) != null && (performanceMob3 = contextModel4.getPerformanceMob()) != null) {
                performanceMob3.setApplyModelStatus(intRef.element);
            }
            PixelPlasticModel pixelPlasticModel5 = creationData.getPixelPlasticModel();
            if (pixelPlasticModel5 != null && (contextModel3 = pixelPlasticModel5.getContextModel()) != null && (performanceMob2 = contextModel3.getPerformanceMob()) != null) {
                performanceMob2.setApplyModelDuration(jCurrentTimeMillis3 - jCurrentTimeMillis);
            }
            PixelPlasticModel pixelPlasticModel6 = creationData.getPixelPlasticModel();
            if (pixelPlasticModel6 != null && (contextModel2 = pixelPlasticModel6.getContextModel()) != null && (albumAutoFilmPerformanceMob = contextModel2.getAlbumAutoFilmPerformanceMob()) != null) {
                albumAutoFilmPerformanceMob.setTimestampApplyTemplateEnd(jCurrentTimeMillis3);
            }
            PixelPlasticModel pixelPlasticModel7 = creationData.getPixelPlasticModel();
            if (pixelPlasticModel7 != null && (contextModel = pixelPlasticModel7.getContextModel()) != null && (performanceMob = contextModel.getPerformanceMob()) != null) {
                performanceMob.setTimestampApplyTemplateEnd(jCurrentTimeMillis3);
            }
            C761090Tma.LIZJ.LJIIJ("PixelPlasticPackComposer2NLEModel end build buildNLE");
            return nLEModelLIZ;
        }
        return new DefaultPackComposer2NLEModel().LIZ(composer, surfaceSize, creationData, data);
    }
}
