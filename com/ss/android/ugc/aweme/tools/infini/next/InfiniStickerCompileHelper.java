package com.ss.android.ugc.aweme.tools.infini.next;

import X.C0SE1;
import X.C0SFP;
import X.C0SJ5;
import X.C1G59;
import X.C2268221DjV;
import X.C418520GMl;
import X.C713750RsQ;
import X.C728120SaV;
import X.C732820Si5;
import X.C733480Sj9;
import X.C733560SjH;
import X.C733610SjM;
import X.C733630SjO;
import X.C735480SmN;
import X.C737090Soy;
import X.C760580Tll;
import X.InterfaceC722080SDz;
import X.InterfaceC730710Seg;
import X.InterfaceC732660Shp;
import X.InterfaceC733950Sju;
import X.InterfaceC741680SwN;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.InfiniProjectStickerData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.model.InteractStickerData;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.gamora.editor.EditPageNextStepWatchman;
import com.ss.android.ugc.gamora.editor.v2.sticker.service.StickerContainerServiceImpl;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniStickerCompileHelper {
    public static final InfiniStickerCompileHelper LIZ = new InfiniStickerCompileHelper();

    public static void LIZIZ(InterfaceC730710Seg editStickerApiV2, InfiniProjectStickerData project) {
        Intrinsics.checkNotNullParameter(editStickerApiV2, "editStickerApiV2");
        Intrinsics.checkNotNullParameter(project, "project");
        InterfaceC722080SDz interactCompileApi = editStickerApiV2.hf0().getInteractCompileApi();
        if (interactCompileApi != null) {
            interactCompileApi.EB(project);
        }
    }

    public static void LIZJ(InterfaceC741680SwN pack, InterfaceC730710Seg editStickerApiV2, final CreationData creationData, Pair previewSize) {
        List<InterfaceC733950Sju> listAM;
        Object next;
        boolean z;
        ArrayList arrayList;
        InteractStickerData interactStickerDataG00;
        String str;
        StickerContainerServiceImpl stickerContainerServiceImpl;
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(editStickerApiV2, "editStickerApiV2");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(previewSize, "previewSize");
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(creationData, 361));
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        InterfaceC732660Shp editStickerServiceApi = editStickerApiV2.hf0().getEditStickerServiceApi();
        if (editStickerServiceApi != null && (listAM = editStickerServiceApi.AM()) != null) {
            Iterator<T> it = listAM.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    InterfaceC733950Sju interfaceC733950Sju = (InterfaceC733950Sju) next;
                    if ((interfaceC733950Sju instanceof StickerContainerServiceImpl) && (stickerContainerServiceImpl = (StickerContainerServiceImpl) interfaceC733950Sju) != null) {
                        str = stickerContainerServiceImpl.LIZIZ;
                    } else {
                        str = null;
                    }
                    if (Intrinsics.areEqual(str, pack.getData().getUuid())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InterfaceC733950Sju interfaceC733950Sju2 = (InterfaceC733950Sju) next;
            if (interfaceC733950Sju2 == null) {
                return;
            }
            List<BaseSticker> listLJLLI = interfaceC733950Sju2.LJLLI();
            ArrayList arrayList3 = new ArrayList();
            Iterator<T> it2 = listLJLLI.iterator();
            while (true) {
                z = true;
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                BaseSticker baseSticker = (BaseSticker) next2;
                if (!(baseSticker instanceof C733480Sj9) || !C732820Si5.LJ((C733480Sj9) baseSticker)) {
                    arrayList3.add(next2);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                Object next3 = it3.next();
                if (C737090Soy.LIZ((BaseSticker) next3)) {
                    arrayList4.add(next3);
                }
            }
            int iIntValue = ((Number) previewSize.getFirst()).intValue();
            int iIntValue2 = ((Number) previewSize.getSecond()).intValue();
            Iterator it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                BaseSticker baseSticker2 = (BaseSticker) it4.next();
                if (InfiniPackDataReviewerExtKt.LJJIJIL(pack.getData()) || C760580Tll.LJIIJ(pack) || InfiniPackDataReviewerExtKt.LJJIJLIJ(pack.getData())) {
                    PreviewRenderInfo previewInfo = pack.getEditor().LJIIJ().LJJIII().getPreviewInfo();
                    iIntValue = previewInfo.getCanvasWidthOnSurface();
                    iIntValue2 = previewInfo.getCanvasHeightOnSurface();
                }
                final long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                C0SE1 c0se1LIZ = C735480SmN.LIZ(baseSticker2);
                if (c0se1LIZ != null) {
                    StickerItemModel stickerItemModelLIZIZ = c0se1LIZ.LIZIZ(baseSticker2.LJJJIL(), iIntValue, iIntValue2, (String) lazy.getValue());
                    if (stickerItemModelLIZIZ != null) {
                        arrayList2.add(stickerItemModelLIZIZ);
                        map.put(stickerItemModelLIZIZ, baseSticker2);
                    }
                }
                if (baseSticker2 instanceof C733610SjM) {
                    List listLIZJ = C733560SjH.LIZJ((C733610SjM) baseSticker2, baseSticker2.LJJJIL());
                    if (!((ArrayList) listLIZJ).isEmpty()) {
                        arrayList2.addAll(listLIZJ);
                    }
                }
                InfiniStickerCompileHelper infiniStickerCompileHelper = LIZ;
                final int iLJJLI = baseSticker2.LJJLI();
                infiniStickerCompileHelper.getClass();
                final long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                CreativeMonitorExperiment.LJII("tool_performance_single_text_sticker_output", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.next.InfiniStickerCompileHelper$mobCompileSingleStickerPerf$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                        EventMapBuilder creativeMobEvent = eventMapBuilder;
                        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                        creativeMobEvent.appendParam("duration", jElapsedRealtime3 - jElapsedRealtime2);
                        creativeMobEvent.appendParam("ts_start", jElapsedRealtime2);
                        creativeMobEvent.appendParam("ts_end", jElapsedRealtime3);
                        creativeMobEvent.appendParam("sticker_type", iLJJLI);
                        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(creationData));
                        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(creationData));
                        creativeMobEvent.appendParam("enter_from", creationData.getEditReportModel().getEnterFrom());
                        creativeMobEvent.appendParam("shoot_way", creationData.getEditReportModel().getShootWay());
                        return Unit.INSTANCE;
                    }
                });
                z = true;
            }
            final long jElapsedRealtime4 = SystemClock.elapsedRealtime();
            if (arrayList2.isEmpty()) {
                ToolsLogUtil.d(C418520GMl.LIZIZ, "[InfiniStickerCompileHelper.kt compileSinglePackSticker], sticker compile, reason: stickerModels is null");
                InfoStickerModel infoStickerModel = pack.getData().getStickerData().getInfoStickerModel();
                if (infoStickerModel != null) {
                    if (ABManager.getInstance().getBooleanValue(z, "sticker_commit_opt", 31744, z)) {
                        PackEditor.LIZ(pack.getEditor());
                        InfiniStickerCompileHelper infiniStickerCompileHelper2 = LIZ;
                        List arrayList5 = infoStickerModel.stickers;
                        if (arrayList5 == null) {
                            arrayList5 = new ArrayList();
                        }
                        String infoStickerDraftDir = infoStickerModel.infoStickerDraftDir;
                        Intrinsics.checkNotNullExpressionValue(infoStickerDraftDir, "infoStickerDraftDir");
                        infiniStickerCompileHelper2.getClass();
                        LIZ(arrayList5, map, pack, infoStickerDraftDir, iIntValue, iIntValue2);
                        pack.getEditor().LIZIZ();
                    } else {
                        InfiniStickerCompileHelper infiniStickerCompileHelper3 = LIZ;
                        List arrayList6 = infoStickerModel.stickers;
                        if (arrayList6 == null) {
                            arrayList6 = new ArrayList();
                        }
                        String infoStickerDraftDir2 = infoStickerModel.infoStickerDraftDir;
                        Intrinsics.checkNotNullExpressionValue(infoStickerDraftDir2, "infoStickerDraftDir");
                        infiniStickerCompileHelper3.getClass();
                        LIZ(arrayList6, map, pack, infoStickerDraftDir2, iIntValue, iIntValue2);
                    }
                }
            } else {
                InfoStickerModel infoStickerModel2 = pack.getData().getStickerData().getInfoStickerModel();
                if (infoStickerModel2 == null) {
                    infoStickerModel2 = new InfoStickerModel(C2268221DjV.LIZ().LJJIJL().LIZIZ(creationData.getEditContextModel().getCreationId(), DraftResourceType.ROOT));
                }
                pack.getData().getStickerData().setInfoStickerModel(infoStickerModel2);
                List<StickerItemModel> list = infoStickerModel2.stickers;
                if (list != null) {
                    ArrayList arrayList7 = new ArrayList();
                    for (Object obj : list) {
                        if (((StickerItemModel) obj).isSubtitle()) {
                            arrayList7.add(obj);
                        }
                    }
                    Iterator it5 = arrayList7.iterator();
                    while (it5.hasNext()) {
                        Object next4 = it5.next();
                        Intrinsics.checkNotNull(next4);
                        arrayList2.add(next4);
                    }
                }
                if (ABManager.getInstance().getBooleanValue(true, "sticker_commit_opt", 31744, true)) {
                    PackEditor.LIZ(pack.getEditor());
                    String infoStickerDraftDir3 = infoStickerModel2.infoStickerDraftDir;
                    Intrinsics.checkNotNullExpressionValue(infoStickerDraftDir3, "infoStickerDraftDir");
                    arrayList = arrayList2;
                    LIZ(arrayList, map, pack, infoStickerDraftDir3, iIntValue, iIntValue2);
                    pack.getEditor().LIZIZ();
                } else {
                    String infoStickerDraftDir4 = infoStickerModel2.infoStickerDraftDir;
                    Intrinsics.checkNotNullExpressionValue(infoStickerDraftDir4, "infoStickerDraftDir");
                    arrayList = arrayList2;
                    LIZ(arrayList, map, pack, infoStickerDraftDir4, iIntValue, iIntValue2);
                }
                InfoStickerModel infoStickerModel3 = pack.getData().getStickerData().getInfoStickerModel();
                if (infoStickerModel3 != null) {
                    infoStickerModel3.stickers = arrayList;
                }
            }
            final long jElapsedRealtime5 = SystemClock.elapsedRealtime();
            InfiniPackStickerData stickerData = pack.getData().getStickerData();
            InterfaceC722080SDz interactCompileApi = editStickerApiV2.hf0().getInteractCompileApi();
            if (interactCompileApi != null) {
                interactStickerDataG00 = interactCompileApi.g00(pack.getData().getUuid());
            } else {
                interactStickerDataG00 = null;
            }
            stickerData.setInteractStickerData(interactStickerDataG00);
            C0SJ5.LIZIZ(creationData, C0SJ5.LIZ(creationData));
            final long jElapsedRealtime6 = SystemClock.elapsedRealtime();
            final int size = arrayList4.size();
            final long jElapsedRealtime7 = SystemClock.elapsedRealtime();
            CreativeMonitorExperiment.LJII("tool_performance_text_sticker_output", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.next.InfiniStickerCompileHelper$mobCompileStickersPerf$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("duration", jElapsedRealtime7 - jElapsedRealtime);
                    creativeMobEvent.appendParam("ts_start", jElapsedRealtime);
                    creativeMobEvent.appendParam("ts_sticker_compile_done", jElapsedRealtime4);
                    creativeMobEvent.appendParam("ts_modify_nle_done", jElapsedRealtime5);
                    creativeMobEvent.appendParam("ts_pack_sticker_data_done", jElapsedRealtime6);
                    creativeMobEvent.appendParam("ts_end", jElapsedRealtime7);
                    creativeMobEvent.appendParam("sticker_cnt", size);
                    creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(creationData));
                    creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(creationData));
                    creativeMobEvent.appendParam("enter_from", creationData.getEditReportModel().getEnterFrom());
                    creativeMobEvent.appendParam("shoot_way", creationData.getEditReportModel().getShootWay());
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static void LIZ(List list, Map map, InterfaceC741680SwN interfaceC741680SwN, String str, int i, int i2) {
        String strRelease;
        String stickerNleUuid;
        long j;
        TextStickerV2 textStickerV2;
        TextStickerV2 textStickerV22;
        C0SFP c0sfpLLIILII;
        TextStickerModel textStickerModel;
        TextStickerV2 textStickerV23;
        C0SFP c0sfpLLIILII2;
        TextStickerModel textStickerModel2;
        String stickerNleUuid2;
        HashSet<String> hashSet = new HashSet<>();
        HashMap map2 = (HashMap) map;
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if ((value instanceof TextStickerV2) && (textStickerV23 = (TextStickerV2) value) != null && (c0sfpLLIILII2 = textStickerV23.LLIILII()) != null && (textStickerModel2 = c0sfpLLIILII2.LIZIZ) != null && (stickerNleUuid2 = textStickerModel2.getStickerNleUuid()) != null && StringExtKt.isNotNullOrEmpty(stickerNleUuid2)) {
                hashSet.add(stickerNleUuid2);
            }
        }
        interfaceC741680SwN.getEditor().LJIILJJIL().k5(hashSet);
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                StickerItemModel stickerItemModel = (StickerItemModel) list.get(i3);
                if (!stickerItemModel.isSubtitle() && !stickerItemModel.isSubtitleRule() && stickerItemModel.isImageStickerLayer) {
                    if (FileUtils.LIZJ(stickerItemModel.path)) {
                        strRelease = stickerItemModel.path;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(new File(stickerItemModel.path).getName());
                        strRelease = StringBuilderCache.release(sb);
                    }
                    if (!FileUtils.LIZJ(strRelease)) {
                        EditPageNextStepWatchman.LIZ("200020", "");
                        C418520GMl c418520GMl = C418520GMl.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("sticker compile, infoSticker not exist ");
                        sb2.append(stickerItemModel);
                        C1G59.LJIIIZ(c418520GMl, new Exception(StringBuilderCache.release(sb2)));
                    } else {
                        BaseSticker baseSticker = (BaseSticker) map2.get(stickerItemModel);
                        C713750RsQ c713750RsQ = new C713750RsQ();
                        boolean z = baseSticker instanceof TextStickerV2;
                        if (z && (textStickerV22 = (TextStickerV2) baseSticker) != null && (c0sfpLLIILII = textStickerV22.LLIILII()) != null && (textStickerModel = c0sfpLLIILII.LIZIZ) != null) {
                            stickerNleUuid = textStickerModel.getStickerNleUuid();
                        } else {
                            stickerNleUuid = null;
                        }
                        c713750RsQ.LIZJ = stickerNleUuid;
                        c713750RsQ.LIZIZ = strRelease;
                        c713750RsQ.LJI = stickerItemModel.startTime;
                        CreationData creationData = interfaceC741680SwN.getCreationData();
                        if (creationData != null && CreationReviewerExtKt.LLLLLLZ(creationData)) {
                            j = -2;
                        } else {
                            j = stickerItemModel.endTime;
                        }
                        c713750RsQ.LJII = j;
                        c713750RsQ.LJIIIIZZ = C733630SjO.LIZ(stickerItemModel.type, stickerItemModel.layerWeight);
                        if (!InfiniPackDataReviewerExtKt.LJJIJIL(interfaceC741680SwN.getData()) && !InfiniPackDataReviewerExtKt.LJJIJLIJ(interfaceC741680SwN.getData())) {
                            if (!((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwN.getData().getOriginDataList())).is9to16()) {
                                c713750RsQ.LJ = i / interfaceC741680SwN.getData().getSyntheticData().getCanvasWidthOnSurface();
                                c713750RsQ.LJFF = i2 / interfaceC741680SwN.getData().getSyntheticData().getCanvasHeightOnSurface();
                            }
                        } else {
                            c713750RsQ.LJ = 1.0f;
                            c713750RsQ.LJFF = 1.0f;
                        }
                        if (z && (textStickerV2 = (TextStickerV2) baseSticker) != null) {
                            Map<String, String> mapLIZIZ = C728120SaV.LIZIZ(textStickerV2);
                            if (mapLIZIZ == null) {
                                mapLIZIZ = MapsKt__MapsKt.emptyMap();
                            }
                            Intrinsics.checkNotNullParameter(mapLIZIZ, "<set-?>");
                            c713750RsQ.LJIIIZ = mapLIZIZ;
                        }
                        interfaceC741680SwN.getEditor().LJIILJJIL().A5(c713750RsQ);
                        if (baseSticker != null && (baseSticker instanceof TextStickerV2)) {
                            TextStickerV2 textStickerV24 = (TextStickerV2) baseSticker;
                            if (!TextUtils.equals(c713750RsQ.LIZJ, textStickerV24.LLIILII().LIZIZ.getStickerNleUuid())) {
                                textStickerV24.LLIILII().LIZIZ.setStickerNleUuid(c713750RsQ.LIZJ);
                                arrayList.add(new Pair(Integer.valueOf(i3), baseSticker));
                            }
                        }
                    }
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Pair pair = (Pair) it2.next();
                StickerItemModel stickerItemModel2 = (StickerItemModel) list.get(((Number) pair.getFirst()).intValue());
                int iIntValue = ((Number) pair.getFirst()).intValue();
                TextStickerV2 textStickerV25 = (TextStickerV2) pair.getSecond();
                int i4 = stickerItemModel2.layerWeight;
                String path = stickerItemModel2.path;
                Intrinsics.checkNotNullExpressionValue(path, "path");
                list.set(iIntValue, C733560SjH.LIZLLL(textStickerV25, i4, path));
            }
        }
    }
}
