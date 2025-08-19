package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0SH7;
import X.C0UCM;
import X.C1776250wDM;
import X.C1G59;
import X.C2276561Dwx;
import X.C418540GMn;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C699860RQn;
import X.C723090SHw;
import X.InterfaceC716520Rwt;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import android.app.Activity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.google.gson.Gson;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoExtra;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniShootModel;
import com.ss.android.ugc.aweme.shortvideo.model.ExtraMentionUserModel;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipGenericTemplateDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creative.AigcLoraCoverImgModel;
import com.ss.ugc.aweme.creative.CoverImgModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.RecordPropModel;
import com.ss.ugc.aweme.creative.RecordSegmentStickerModel;
import com.ss.ugc.aweme.creative.RecordStickerModel;
import com.ss.ugc.aweme.creative.ShootModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS89S0400000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class HistoryUnifyAIGCEditUpdateHelper {
    public static final /* synthetic */ KProperty<Object>[] LJIIJ;
    public final Activity LIZ;
    public final ObjectContainer LIZIZ;
    public final C680150QfK LIZJ;
    public final C680150QfK LIZLLL;
    public final C680160QfL LJ;
    public final C680160QfL LJFF;
    public final C680160QfL LJI;
    public final C680160QfL LJII;
    public final C680150QfK LJIIIIZZ;
    public final Lazy LJIIIZ;

    public final CreationData LIZ() {
        return (CreationData) this.LIZJ.getValue(this, LJIIJ[0]);
    }

    public final InfiniWindowsPreviewApi LIZIZ() {
        return (InfiniWindowsPreviewApi) this.LIZLLL.getValue(this, LJIIJ[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(HistoryUnifyAIGCEditUpdateHelper.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(HistoryUnifyAIGCEditUpdateHelper.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(HistoryUnifyAIGCEditUpdateHelper.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(HistoryUnifyAIGCEditUpdateHelper.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/aweme/shortvideo/preview/EditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(HistoryUnifyAIGCEditUpdateHelper.class, "gestureApi", "getGestureApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(HistoryUnifyAIGCEditUpdateHelper.class, "toolbarApi", "getToolbarApi()Lcom/ss/android/ugc/aweme/toolbar/ToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(HistoryUnifyAIGCEditUpdateHelper.class, "musicPlayApi", "getMusicPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        LJIIJ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    public HistoryUnifyAIGCEditUpdateHelper(Activity activity, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.LIZ = activity;
        this.LIZIZ = diContainer;
        this.LIZJ = C680170QfM.LIZ(diContainer, CreationData.class);
        this.LIZLLL = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.LJ = new C680160QfL(diContainer.LJIILJJIL(InterfaceC756950Tfu.class));
        this.LJFF = new C680160QfL(diContainer.LJIILJJIL(InterfaceC716520Rwt.class));
        this.LJI = new C680160QfL(diContainer.LJIILJJIL(InfiniGesturesApi.class));
        this.LJII = new C680160QfL(diContainer.LJIILJJIL(C0UCM.class));
        this.LJIIIIZZ = C680170QfM.LIZ(diContainer, C0SH7.class);
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(741));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(List<String> resultPaths, List<String> downloadPaths) {
        int i;
        InterfaceC741680SwN interfaceC741680SwNR5;
        PackEditorRuntime editor;
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ;
        InterfaceC732090Sgu interfaceC732090SguLJJLIIIIJ;
        MutableLiveData mutableLiveDataDg0;
        C723090SHw c723090SHw;
        AVMusic aVMusic;
        InterfaceC741680SwN interfaceC741680SwNR52;
        PackEditorRuntime editor2;
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ2;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        String effectId;
        String strLJIIJ;
        String strLJJ;
        String extra;
        String json;
        String string;
        CoverImgModel coverImgModel;
        AigcLoraCoverImgModel aigcLoraCoverImgModel;
        String taskId;
        int aigcType;
        Effect backupEffect;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel3;
        AICreationEditModel aiCreationEditModel;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel4;
        AICreationEditModel aiCreationEditModel2;
        AICreationQueueInfo aiCreationQueueInfo;
        String strLJJI;
        Intrinsics.checkNotNullParameter(resultPaths, "resultPaths");
        Intrinsics.checkNotNullParameter(downloadPaths, "downloadPaths");
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePacksForImage resultPaths: ");
        ArrayList arrayList = (ArrayList) resultPaths;
        sb.append(arrayList.size());
        sb.append(" downloadPaths: ");
        sb.append(downloadPaths.size());
        C1G59.LJIILJJIL(c1776250wDM, "AICreation_aigc_unify_2", StringBuilderCache.release(sb));
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) LIZ().getEditorData().getPackData());
        InterfaceC741680SwN interfaceC741680SwNR53 = null;
        boolean zIsPlaying = false;
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            Effect effect = editPageSlideEffectMobModel.getEffect();
            editPageSlideEffectMobModel.setAICreationProp(false);
            AICreationEditModel aiCreationEditModel3 = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel3 != null) {
                aiCreationEditModel3.setRawMediaList(downloadPaths);
            }
            editPageSlideEffectMobModel.setAICreationForSave(false);
            RecordPropModel recordPropModel = LIZ().getRecordPropModel();
            String customizedPropId = editPageSlideEffectMobModel.getCustomizedPropId();
            if (customizedPropId == null) {
                customizedPropId = editPageSlideEffectMobModel.getEffectListString();
            }
            recordPropModel.setPropId(customizedPropId);
            RecordSegmentStickerModel[] recordSegmentStickerModelArr = new RecordSegmentStickerModel[1];
            String customizedPropId2 = editPageSlideEffectMobModel.getCustomizedPropId();
            if (customizedPropId2 == null) {
                customizedPropId2 = editPageSlideEffectMobModel.getEffectListString();
            }
            Effect effect2 = editPageSlideEffectMobModel.getEffect();
            if (effect2 != null) {
                effectId = effect2.getEffectId();
            } else {
                effectId = null;
            }
            Effect effect3 = editPageSlideEffectMobModel.getEffect();
            if (effect3 != null) {
                strLJIIJ = C418540GMn.LJIIJ(effect3);
            } else {
                strLJIIJ = null;
            }
            Effect effect4 = editPageSlideEffectMobModel.getEffect();
            if (effect4 != null) {
                strLJJ = C418540GMn.LJJ(effect4);
            } else {
                strLJJ = null;
            }
            Effect effect5 = editPageSlideEffectMobModel.getEffect();
            if (effect5 != null) {
                extra = effect5.getExtra();
            } else {
                extra = null;
            }
            Float fValueOf = Float.valueOf(C699860RQn.LIZ(-1.0f, extra));
            Effect effect6 = editPageSlideEffectMobModel.getEffect();
            if (effect6 != null) {
                json = GsonProtectorUtils.toJson((Gson) this.LJIIIZ.getValue(), FormatExtensionKtKt.toJSONString(new AigcInfoExtra(EditReportModelKt.LJI(effect6), null)));
            } else {
                json = null;
            }
            recordSegmentStickerModelArr[0] = new RecordSegmentStickerModel(customizedPropId2, effectId, strLJIIJ, strLJJ, fValueOf, json, null);
            recordPropModel.setRecordStickerModel(new RecordStickerModel(CollectionsKt__CollectionsKt.mutableListOf(recordSegmentStickerModelArr)));
            LIZ().getPublishModel().setCoverImagePath((String) arrayList.get(0));
            InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) LIZ().getEditorData().getPackData());
            if (infiniPackData2 != null) {
                infiniPackData2.setCoverUrl((String) arrayList.get(0));
                if (CreationReviewerExtKt.LJIIJJI(LIZ(), true) && (effect == null || (strLJJI = C418540GMn.LJJI(effect)) == null || strLJJI.length() == 0)) {
                    CreationData creationDataLIZ = LIZ();
                    InfiniEditEffectData infiniEditEffectDataLJJJJLL = CreationReviewerExtKt.LJJJJLL(LIZ());
                    if (infiniEditEffectDataLJJJJLL != null && (editPageSlideEffectMobModel4 = infiniEditEffectDataLJJJJLL.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel2 = editPageSlideEffectMobModel4.getAiCreationEditModel()) != null && (aiCreationQueueInfo = aiCreationEditModel2.getAiCreationQueueInfo()) != null) {
                        taskId = aiCreationQueueInfo.getTaskId();
                    } else {
                        taskId = null;
                    }
                    String str = (String) arrayList.get(0);
                    InfiniEditEffectData infiniEditEffectDataLJJJJLL2 = CreationReviewerExtKt.LJJJJLL(LIZ());
                    if (infiniEditEffectDataLJJJJLL2 != null && (editPageSlideEffectMobModel3 = infiniEditEffectDataLJJJJLL2.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel3.getAiCreationEditModel()) != null) {
                        aigcType = aiCreationEditModel.getAigcType();
                    } else {
                        aigcType = -1;
                    }
                    InfiniEditEffectData infiniEditEffectDataLJJJJLL3 = CreationReviewerExtKt.LJJJJLL(LIZ());
                    if (infiniEditEffectDataLJJJJLL3 == null || (editPageSlideEffectMobModel2 = infiniEditEffectDataLJJJJLL3.getEditPageSlideEffectMobModel()) == null || (backupEffect = editPageSlideEffectMobModel2.getEffect()) == null) {
                        AICreationEditModel aICreationEditModelLJJIFFI = CreationReviewerExtKt.LJJIFFI(LIZ());
                        if (aICreationEditModelLJJIFFI != null) {
                            backupEffect = aICreationEditModelLJJIFFI.getBackupEffect();
                        } else {
                            backupEffect = null;
                        }
                    }
                    CreationReviewerExtKt.d0(creationDataLIZ, new AigcLivePhotoInfo(-1, taskId, null, 0, backupEffect, 0, 0, false, str, null, aigcType, "lora", true, false, false, null, null));
                }
            }
            PublishModel publishModel = LIZ().getPublishModel();
            if (publishModel != null && (coverImgModel = publishModel.getCoverImgModel()) != null && (aigcLoraCoverImgModel = coverImgModel.getAigcLoraCoverImgModel()) != null) {
                aigcLoraCoverImgModel.setAigcResultImg((String) arrayList.get(0));
            }
            LIZ().setShootModel(new InfiniShootModel(new ShootModel(new ArrayList(), null, 0, null, null, new ArrayList(), null, null, new ArrayList(), null, null, null, null, new ArrayList(), new ArrayList(), null, null, null, null, null, null), "", new ExtraMentionUserModel(), null, null, 0, null, false, false, null, null, false, null, 0, 0, -1.0f, null, false, null, 0, false, null, null, null, null, null));
            LIZ().getEditReportModel().setEnterMethod("aigc_edit_sync");
            LIZ().getEditReportModel().setContentSource("upload");
            LIZ().getEditContextModel().setDisableAddThumbnail(Boolean.TRUE);
            StickerInfo stickerInfo = LIZ().getStickerInfo();
            Effect effect7 = editPageSlideEffectMobModel.getEffect();
            if (effect7 != null) {
                string = Integer.valueOf(effect7.getProvider()).toString();
            } else {
                string = null;
            }
            stickerInfo.setPropProvider(string);
        }
        String str2 = (String) arrayList.get(0);
        TEImageFactory.ImageInfo imageInfo = TEImageFactory.getImageInfo(this.LIZ.getContentResolver(), str2);
        ClipComposer clipComposer = new ClipComposer();
        clipComposer.setFileUrl(str2);
        clipComposer.setFileUri(str2);
        clipComposer.setOriginWidth(imageInfo.getWidth());
        clipComposer.setOriginHeight(imageInfo.getHeight());
        clipComposer.setOriginMimeType(imageInfo.getMimeType());
        clipComposer.setOriginOrientation(imageInfo.getRotation());
        clipComposer.setFastImport(true);
        clipComposer.setFrom(InfiniResourceFrom.UPLOAD);
        clipComposer.setType(InfiniResourceMode.IMAGE);
        clipComposer.setAigcEffectId(LIZ().getRecordPropModel().getPropId());
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZIZ = LIZIZ();
        if (infiniWindowsPreviewApiLIZIZ != null) {
            PackEditorRuntime editor3 = infiniWindowsPreviewApiLIZIZ.r5().getEditor();
            editor3.LJIIJ().LJJJJL(CollectionsKt__CollectionsKt.arrayListOf(ClipGenericTemplateDecoration.class));
            infiniWindowsPreviewApiLIZIZ.RC(InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE, new ALambdaS89S0400000_9(clipComposer, infiniWindowsPreviewApiLIZIZ, editor3.LJIIJ().LJJLIIIIJ().LJIILIIL(), editor3, 37));
        }
        if (arrayList.size() > 1) {
            InfiniComposer infiniComposerInfini = CreationDslKt.infini(new ALambdaS482S0200000_9((List) resultPaths, (List<String>) this, (HistoryUnifyAIGCEditUpdateHelper) 206));
            Pair<Integer, Integer> pairLIZIZ = C2276561Dwx.LIZIZ(LIZ());
            InterfaceC756950Tfu interfaceC756950Tfu = (InterfaceC756950Tfu) this.LJ.getValue(this, LJIIJ[2]);
            if (interfaceC756950Tfu != null) {
                InterfaceC741680SwN[] interfaceC741680SwNArr = new InterfaceC741680SwN[1];
                InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZIZ2 = LIZIZ();
                if (infiniWindowsPreviewApiLIZIZ2 != null) {
                    interfaceC741680SwNR53 = infiniWindowsPreviewApiLIZIZ2.r5();
                }
                Intrinsics.checkNotNull(interfaceC741680SwNR53);
                interfaceC741680SwNArr[0] = interfaceC741680SwNR53;
                List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(interfaceC741680SwNArr);
                List<PackComposer> packs = infiniComposerInfini.getPacks();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(packs, 10));
                Iterator<T> it = packs.iterator();
                while (it.hasNext()) {
                    arrayList2.add(interfaceC756950Tfu.LJIILIIL((PackComposer) it.next(), pairLIZIZ));
                }
                listMutableListOf.addAll(arrayList2);
                InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZIZ3 = LIZIZ();
                if (infiniWindowsPreviewApiLIZIZ3 != null) {
                    InfiniWindowsPreviewApi.PackFrom packFrom = InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE;
                    InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZIZ4 = LIZIZ();
                    if (infiniWindowsPreviewApiLIZIZ4 != null) {
                        zIsPlaying = infiniWindowsPreviewApiLIZIZ4.isPlaying();
                    }
                    infiniWindowsPreviewApiLIZIZ3.K81(packFrom, true, zIsPlaying, new ALambdaS482S0200000_9(listMutableListOf, (List<InterfaceC741680SwN>) interfaceC756950Tfu, (InterfaceC756950Tfu) 205));
                }
            }
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZIZ5 = LIZIZ();
        if (infiniWindowsPreviewApiLIZIZ5 != null && (interfaceC741680SwNR52 = infiniWindowsPreviewApiLIZIZ5.r5()) != null && (editor2 = interfaceC741680SwNR52.getEditor()) != null && (iNLEMainTrackEditorRuntimeLJIIJ2 = editor2.LJIIJ()) != null) {
            iNLEMainTrackEditorRuntimeLJIIJ2.LJJJLL("aigc_sync");
        }
        C0SH7 c0sh7 = (C0SH7) this.LJIIIIZZ.getValue(this, LJIIJ[6]);
        if (c0sh7 != null && (mutableLiveDataDg0 = c0sh7.dg0()) != null && (c723090SHw = (C723090SHw) mutableLiveDataDg0.getValue()) != null && (aVMusic = c723090SHw.LIZ) != null) {
            i = aVMusic.duration;
        } else {
            i = 30000;
        }
        int iMin = Math.min(i / 1000, 30);
        long j = iMin * 1000;
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZIZ6 = LIZIZ();
        if (infiniWindowsPreviewApiLIZIZ6 != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApiLIZIZ6.r5()) != null && (editor = interfaceC741680SwNR5.getEditor()) != null && (iNLEMainTrackEditorRuntimeLJIIJ = editor.LJIIJ()) != null && (interfaceC732090SguLJJLIIIIJ = iNLEMainTrackEditorRuntimeLJIIJ.LJJLIIIIJ()) != null) {
            interfaceC732090SguLJJLIIIIJ.LJIIJJI(1.0f, 0L, j, 0L, j, "AICreationProcessMusicDuration");
        }
        LIZ().getPublishModel().setCoverTsp(iMin);
    }
}
