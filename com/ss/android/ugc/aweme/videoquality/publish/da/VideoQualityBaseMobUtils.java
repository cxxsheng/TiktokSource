package com.ss.android.ugc.aweme.videoquality.publish.da;

import X.C0T4T;
import X.C0T5T;
import X.C0TA7;
import X.C0TRD;
import X.C0TRE;
import X.C0TRF;
import X.C0TRG;
import X.C3210016f;
import X.C749640TLz;
import X.C754360Tbj;
import X.C754690TcG;
import X.C761380Tn3;
import X.C761400Tn5;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.property.OpenNewBrush;
import com.ss.android.ugc.aweme.shortvideo.beauty.EditBeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.factory.RefactorImageQualityEventAB;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.videoquality.watch.VQReportStage;
import com.ss.ugc.aweme.creative.FilterModel;
import com.ss.ugc.aweme.creative.PublishStageSettingParams;
import com.ss.ugc.aweme.creative.RecordSegmentStickerModel;
import com.ss.ugc.aweme.creative.RecordStickerModel;
import com.ss.ugc.aweme.creative.SourceStageRecordPreviewParams;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class VideoQualityBaseMobUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(Function2 function2, CreationData creationData, List list, boolean z, C0T4T c0t4t) {
        int i;
        String strIsPainted;
        Object objValueOf;
        List<RecordSegmentStickerModel> segmentStickerModels;
        RecordSegmentStickerModel recordSegmentStickerModel;
        Long runtimeUnableRemuxCode;
        VideoQualityParams videoQualityParams = creationData.getEditReportModel().getVideoQualityParams();
        if (videoQualityParams == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InfiniPackData infiniPackData = (InfiniPackData) it.next();
            arrayList.add(InfiniPackDataReviewerExtKt.LJJJJLL(infiniPackData) ? "livePhoto" : infiniPackData.getMode() == InfiniPackMode.SINGLE_IMAGE ? "picture" : UGCMonitor.TYPE_VIDEO);
        }
        function2.invoke("compile_type", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        SourceStageRecordPreviewParams cameraPreviewParams = videoQualityParams.getCameraPreviewParams();
        function2.invoke("set_shot_camera_resolution", cameraPreviewParams != null ? cameraPreviewParams.getSetShotCameraResolution() : null);
        function2.invoke("set_shot_preview_resolution", cameraPreviewParams != null ? cameraPreviewParams.getSetShotPreviewResolution() : null);
        function2.invoke("set_shot_output_resolution", cameraPreviewParams != null ? cameraPreviewParams.getSetShotOutputResolution() : null);
        function2.invoke("set_shot_bit_rate", cameraPreviewParams != null ? Long.valueOf(cameraPreviewParams.getRuntimeHwBenchmarkBitrate()) : null);
        List<C0TRE> list2 = c0t4t.LIZ;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C0TRE) it2.next()).LIZIZ);
        }
        function2.invoke("runtime_origin_material_type", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it3 = list2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((C0TRE) it3.next()).LIZLLL);
        }
        function2.invoke("runtime_origin_resolution", CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it4 = list2.iterator();
        while (it4.hasNext()) {
            arrayList4.add(((C0TRE) it4.next()).LJFF);
        }
        function2.invoke("runtime_origin_file_size", CollectionsKt___CollectionsKt.joinToString$default(arrayList4, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it5 = list2.iterator();
        while (it5.hasNext()) {
            arrayList5.add(Integer.valueOf(((C0TRE) it5.next()).LJI ? 1 : 0));
        }
        function2.invoke("is_fast_import", CollectionsKt___CollectionsKt.joinToString$default(arrayList5, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it6 = list2.iterator();
        while (it6.hasNext()) {
            arrayList6.add(Integer.valueOf(((C0TRE) it6.next()).LIZ ? 1 : 0));
        }
        function2.invoke("is_shoot", CollectionsKt___CollectionsKt.joinToString$default(arrayList6, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        if (z) {
            ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it7 = list2.iterator();
            while (it7.hasNext()) {
                arrayList7.add(((C0TRE) it7.next()).LJ);
            }
            function2.invoke("runtime_origin_bit_rate", CollectionsKt___CollectionsKt.joinToString$default(arrayList7, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it8 = list2.iterator();
            while (it8.hasNext()) {
                arrayList8.add(((C0TRE) it8.next()).LJIIIIZZ);
            }
            function2.invoke("runtime_origin_frame_rate", CollectionsKt___CollectionsKt.joinToString$default(arrayList8, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        } else {
            ArrayList arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it9 = list2.iterator();
            while (it9.hasNext()) {
                arrayList9.add(((C0TRE) it9.next()).LJIIIZ);
            }
            function2.invoke("runtime_origin_vqscore", CollectionsKt___CollectionsKt.joinToString$default(arrayList9, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        }
        C754690TcG.LIZ(new ALambdaS543S0200000_18(function2, (Function2<? super String, Object, Unit>) list2, (List<C0TRE>) 98));
        List<C0TRG> list3 = c0t4t.LIZIZ;
        ArrayList arrayList10 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it10 = list3.iterator();
        while (it10.hasNext()) {
            arrayList10.add(((C0TRG) it10.next()).LIZ);
        }
        function2.invoke("runtime_source_material_type", CollectionsKt___CollectionsKt.joinToString$default(arrayList10, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        ArrayList arrayList11 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it11 = list3.iterator();
        while (it11.hasNext()) {
            arrayList11.add(((C0TRG) it11.next()).LIZJ);
        }
        function2.invoke("runtime_source_resolution", CollectionsKt___CollectionsKt.joinToString$default(arrayList11, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        ArrayList arrayList12 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it12 = list3.iterator();
        while (it12.hasNext()) {
            arrayList12.add(((C0TRG) it12.next()).LJ);
        }
        function2.invoke("runtime_source_file_size", CollectionsKt___CollectionsKt.joinToString$default(arrayList12, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        if (z) {
            ArrayList arrayList13 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it13 = list3.iterator();
            while (it13.hasNext()) {
                arrayList13.add(((C0TRG) it13.next()).LIZLLL);
            }
            function2.invoke("runtime_source_bit_rate", CollectionsKt___CollectionsKt.joinToString$default(arrayList13, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        } else {
            ArrayList arrayList14 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it14 = list3.iterator();
            while (it14.hasNext()) {
                arrayList14.add(((C0TRG) it14.next()).LJII);
            }
            function2.invoke("runtime_source_vqscore", CollectionsKt___CollectionsKt.joinToString$default(arrayList14, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        }
        List<C0TRF> list4 = c0t4t.LIZJ;
        ArrayList arrayList15 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
        Iterator<T> it15 = list4.iterator();
        while (it15.hasNext()) {
            arrayList15.add(((C0TRF) it15.next()).LIZ);
        }
        function2.invoke("runtime_edit_material_type", CollectionsKt___CollectionsKt.joinToString$default(arrayList15, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        ArrayList arrayList16 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
        Iterator<T> it16 = list4.iterator();
        while (it16.hasNext()) {
            arrayList16.add(((C0TRF) it16.next()).LIZJ);
        }
        function2.invoke("runtime_edit_preview_resolution", CollectionsKt___CollectionsKt.joinToString$default(arrayList16, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        ArrayList arrayList17 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
        Iterator<T> it17 = list4.iterator();
        while (it17.hasNext()) {
            arrayList17.add(((C0TRF) it17.next()).LIZLLL);
        }
        function2.invoke("runtime_edit_surface_resolution", CollectionsKt___CollectionsKt.joinToString$default(arrayList17, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        ArrayList arrayList18 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
        Iterator<T> it18 = list4.iterator();
        while (it18.hasNext()) {
            arrayList18.add(Integer.valueOf(((C0TRF) it18.next()).LJ ? 1 : 0));
        }
        function2.invoke("runtime_publish_is_edit", CollectionsKt___CollectionsKt.joinToString$default(arrayList18, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        ArrayList arrayList19 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
        for (C0TRF c0trf : list4) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c0trf.LJI);
            sb.append('.');
            sb.append(c0trf.LJII);
            arrayList19.add(StringBuilderCache.release(sb));
        }
        function2.invoke("last_edit_render_change_reason", CollectionsKt___CollectionsKt.joinToString$default(arrayList19, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        List<C0TRD> list5 = c0t4t.LIZLLL;
        ArrayList arrayList20 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
        Iterator<T> it19 = list5.iterator();
        while (it19.hasNext()) {
            PublishStageSettingParams publishStageSettingParams = ((C0TRD) it19.next()).LJII;
            arrayList20.add(publishStageSettingParams != null ? publishStageSettingParams.getRuntimeOutputResolution() : null);
        }
        function2.invoke("set_publish_upload_resolution", CollectionsKt___CollectionsKt.joinToString$default(arrayList20, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        ArrayList arrayList21 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
        Iterator<T> it20 = list5.iterator();
        while (it20.hasNext()) {
            arrayList21.add(((C0TRD) it20.next()).LIZ);
        }
        function2.invoke("runtime_publish_upload_material_type", CollectionsKt___CollectionsKt.joinToString$default(arrayList21, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        ArrayList arrayList22 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
        Iterator<T> it21 = list5.iterator();
        while (it21.hasNext()) {
            arrayList22.add(((C0TRD) it21.next()).LIZJ);
        }
        function2.invoke("runtime_publish_upload_resolution", CollectionsKt___CollectionsKt.joinToString$default(arrayList22, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        ArrayList arrayList23 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
        Iterator<T> it22 = list5.iterator();
        while (it22.hasNext()) {
            arrayList23.add(((C0TRD) it22.next()).LJ);
        }
        function2.invoke("runtime_publish_upload_file_size", CollectionsKt___CollectionsKt.joinToString$default(arrayList23, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        ArrayList arrayList24 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
        Iterator<T> it23 = list5.iterator();
        while (it23.hasNext()) {
            arrayList24.add(Integer.valueOf(((C0TRD) it23.next()).LJFF ? 1 : 0));
        }
        function2.invoke("runtime_publish_upload_is_reencode", CollectionsKt___CollectionsKt.joinToString$default(arrayList24, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        ArrayList arrayList25 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
        Iterator<T> it24 = list5.iterator();
        while (it24.hasNext()) {
            arrayList25.add(((C0TRD) it24.next()).LJIIIZ);
        }
        function2.invoke("runtime_publish_upload_colorspace", CollectionsKt___CollectionsKt.joinToString$default(arrayList25, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        if (z) {
            ArrayList arrayList26 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
            Iterator<T> it25 = list5.iterator();
            while (it25.hasNext()) {
                PublishStageSettingParams publishStageSettingParams2 = ((C0TRD) it25.next()).LJII;
                arrayList26.add(publishStageSettingParams2 != null ? Long.valueOf(publishStageSettingParams2.getRuntimeHwBenchmarkBitrate()) : null);
            }
            function2.invoke("set_publish_upload_bit_rate", CollectionsKt___CollectionsKt.joinToString$default(arrayList26, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            ArrayList arrayList27 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
            Iterator<T> it26 = list5.iterator();
            while (it26.hasNext()) {
                arrayList27.add(((C0TRD) it26.next()).LIZLLL);
            }
            function2.invoke("runtime_publish_upload_bit_rate", CollectionsKt___CollectionsKt.joinToString$default(arrayList27, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            ArrayList arrayList28 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
            Iterator<T> it27 = list5.iterator();
            while (it27.hasNext()) {
                PublishStageSettingParams publishStageSettingParams3 = ((C0TRD) it27.next()).LJII;
                arrayList28.add(publishStageSettingParams3 != null ? Integer.valueOf(publishStageSettingParams3.getRuntimeEnableHd() ? 1 : 0) : null);
            }
            function2.invoke("set_publish_upload_enable_hd", CollectionsKt___CollectionsKt.joinToString$default(arrayList28, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            function2.invoke("abtest_publish_upload_enable_hd", Boolean.valueOf(C3210016f.LIZ()));
            function2.invoke("publish_hd_button_state", Boolean.valueOf(C0TA7.LIZJ(creationData)));
            ArrayList arrayList29 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
            Iterator<T> it28 = list5.iterator();
            while (it28.hasNext()) {
                arrayList29.add(((C0TRD) it28.next()).LJIIJJI);
            }
            function2.invoke("runtime_publish_upload_frame_rate", CollectionsKt___CollectionsKt.joinToString$default(arrayList29, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            ArrayList arrayList30 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
            Iterator<T> it29 = list5.iterator();
            while (it29.hasNext()) {
                arrayList30.add(((C0TRD) it29.next()).LJIILIIL);
            }
            function2.invoke("runtime_publish_upload_file_duration", CollectionsKt___CollectionsKt.joinToString$default(arrayList30, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            ArrayList arrayList31 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
            Iterator<T> it30 = list5.iterator();
            while (it30.hasNext()) {
                arrayList31.add(((C0TRD) it30.next()).LJIIL);
            }
            function2.invoke("runtime_publish_upload_encode_type", CollectionsKt___CollectionsKt.joinToString$default(arrayList31, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            ArrayList arrayList32 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
            Iterator<T> it31 = list5.iterator();
            while (it31.hasNext()) {
                arrayList32.add(((C0TRD) it31.next()).LJIIIIZZ);
            }
            function2.invoke("runtime_publish_upload_is_hdr", CollectionsKt___CollectionsKt.joinToString$default(arrayList32, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            ArrayList arrayList33 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
            Iterator<T> it32 = list5.iterator();
            while (it32.hasNext()) {
                arrayList33.add(((C0TRD) it32.next()).LJIIJ);
            }
            function2.invoke("runtime_publish_upload_depth", CollectionsKt___CollectionsKt.joinToString$default(arrayList33, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            ArrayList arrayList34 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
            Iterator<T> it33 = list5.iterator();
            while (it33.hasNext()) {
                PublishStageSettingParams publishStageSettingParams4 = ((C0TRD) it33.next()).LJII;
                arrayList34.add(Long.valueOf((publishStageSettingParams4 == null || (runtimeUnableRemuxCode = publishStageSettingParams4.getRuntimeUnableRemuxCode()) == null) ? 0L : runtimeUnableRemuxCode.longValue()));
            }
            function2.invoke("runtime_publish_upload_unable_remux_code", CollectionsKt___CollectionsKt.joinToString$default(arrayList34, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            ArrayList arrayList35 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
            Iterator<T> it34 = list5.iterator();
            while (it34.hasNext()) {
                arrayList35.add(((C0TRD) it34.next()).LJIILJJIL);
            }
            function2.invoke("runtime_publish_upload_vqscore", CollectionsKt___CollectionsKt.joinToString$default(arrayList35, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            ArrayList arrayList36 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
            Iterator<T> it35 = list5.iterator();
            while (it35.hasNext()) {
                arrayList36.add(((C0TRD) it35.next()).LJIILL);
            }
            i = 62;
            function2.invoke("runtime_source_vqscore", CollectionsKt___CollectionsKt.joinToString$default(arrayList36, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        } else {
            ArrayList arrayList37 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
            Iterator<T> it36 = list5.iterator();
            while (it36.hasNext()) {
                arrayList37.add(InfiniImageQualityMobUtil.LIZJ(((C0TRD) it36.next()).LJIIL));
            }
            function2.invoke("runtime_publish_upload_encode_type", CollectionsKt___CollectionsKt.joinToString$default(arrayList37, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            ArrayList arrayList38 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
            Iterator<T> it37 = list5.iterator();
            while (it37.hasNext()) {
                arrayList38.add(((C0TRD) it37.next()).LJIILJJIL);
            }
            i = 62;
            function2.invoke("runtime_publish_upload_vqscore", CollectionsKt___CollectionsKt.joinToString$default(arrayList38, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        }
        ArrayList arrayList39 = new ArrayList();
        Iterator it38 = list.iterator();
        while (it38.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList39, ((InfiniPackData) it38.next()).getOriginDataList());
        }
        ArrayList arrayList40 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList39, 10));
        Iterator it39 = arrayList39.iterator();
        while (it39.hasNext()) {
            arrayList40.add(Integer.valueOf(((InfiniClipOriginalData) it39.next()).isHDR() ? 1 : 0));
        }
        int i2 = i;
        function2.invoke("runtime_origin_is_hdr", CollectionsKt___CollectionsKt.joinToString$default(arrayList40, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, i2, null));
        function2.invoke("camera_position", Integer.valueOf(creationData.getShootModel().getDraftShootModel().getLastCameraPosition()));
        function2.invoke("record_effect_id", CreationReviewerExtKt.LJJZZIII(creationData));
        function2.invoke("hd_photo_state", Integer.valueOf(creationData.getShootModel().getTakeHDPhotoSuccess() == 1 ? 1 : 0));
        RecordStickerModel recordStickerModel = creationData.getRecordPropModel().getRecordStickerModel();
        function2.invoke("aigc_type", (recordStickerModel == null || (segmentStickerModels = recordStickerModel.getSegmentStickerModels()) == null || (recordSegmentStickerModel = (RecordSegmentStickerModel) CollectionsKt___CollectionsKt.lastOrNull((List) segmentStickerModels)) == null) ? null : recordSegmentStickerModel.getAigcType());
        ArrayList arrayList41 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it40 = list.iterator();
        while (it40.hasNext()) {
            arrayList41.add(Integer.valueOf(((InfiniPackData) it40.next()).getEditedData().getModifyInCrop() ? 1 : 0));
        }
        function2.invoke("is_edit_crop", CollectionsKt___CollectionsKt.joinToString$default(arrayList41, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, i2, null));
        ArrayList arrayList42 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it41 = list.iterator();
        while (it41.hasNext()) {
            InfiniPackData infiniPackData2 = (InfiniPackData) it41.next();
            if (InfiniPackDataReviewerExtKt.LJIL(infiniPackData2)) {
                InfoStickerModel infoStickerModel = infiniPackData2.getStickerData().getInfoStickerModel();
                objValueOf = Integer.valueOf(StringExtKt.isNotNullOrEmpty(infoStickerModel != null ? infoStickerModel.getNotEmptyInfoStickerIds() : null) ? 1 : 0);
            } else {
                objValueOf = "0";
            }
            arrayList42.add(objValueOf);
        }
        function2.invoke("is_edit_sticker", CollectionsKt___CollectionsKt.joinToString$default(arrayList42, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, i2, null));
        ArrayList arrayList43 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it42 = list.iterator();
        while (it42.hasNext()) {
            arrayList43.add(Integer.valueOf(InfiniPackDataReviewerExtKt.LJIILL((InfiniPackData) it42.next()) ? 1 : 0));
        }
        function2.invoke("is_edit_prop", CollectionsKt___CollectionsKt.joinToString$default(arrayList43, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, i2, null));
        ArrayList arrayList44 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it43 = list.iterator();
        while (it43.hasNext()) {
            InfiniPackData infiniPackData3 = (InfiniPackData) it43.next();
            FilterModel filterModel = infiniPackData3.getFilterModel();
            arrayList44.add(Integer.valueOf((StringExtKt.isNotNullOrEmpty(filterModel != null ? filterModel.getEditFilterId() : null) || (infiniPackData3.getFilterList().isEmpty() ^ true)) ? 1 : 0));
        }
        function2.invoke("is_edit_filter", CollectionsKt___CollectionsKt.joinToString$default(arrayList44, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, i2, null));
        EditBeautifySegmentInfo editBeautySegmentInfo = creationData.getEditBeautyModel().getEditBeautySegmentInfo();
        function2.invoke("is_edit_beauty", Integer.valueOf((editBeautySegmentInfo == null || !editBeautySegmentInfo.isUseEditBeautify()) ? 0 : 1));
        function2.invoke("is_edit_video_enhance", Integer.valueOf(creationData.getEditorData().getAutoEnhanceInfo().isOn() ? 1 : 0));
        ArrayList arrayList45 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it44 = list.iterator();
        while (it44.hasNext()) {
            arrayList45.add(Integer.valueOf(((InfiniPackData) it44.next()).getSmartBeautyData().isSmartBeauty() ? 1 : 0));
        }
        function2.invoke("is_edit_quality_improve", CollectionsKt___CollectionsKt.joinToString$default(arrayList45, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, i2, null));
        ArrayList arrayList46 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it45 = list.iterator();
        while (it45.hasNext()) {
            InfiniPackData infiniPackData4 = (InfiniPackData) it45.next();
            arrayList46.add(Integer.valueOf((infiniPackData4.getAiImageExpandData().getStatus() == 1 || C749640TLz.LIZJ(C749640TLz.LIZIZ(infiniPackData4))) ? 1 : 0));
        }
        function2.invoke("is_edit_ai_expand", CollectionsKt___CollectionsKt.joinToString$default(arrayList46, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, i2, null));
        if (OpenNewBrush.LIZ()) {
            ArrayList arrayList47 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it46 = list.iterator();
            while (it46.hasNext()) {
                arrayList47.add(Integer.valueOf(((InfiniPackData) it46.next()).getBrushData().getUseBrush()));
            }
            strIsPainted = CollectionsKt___CollectionsKt.joinToString$default(arrayList47, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, i2, null);
        } else {
            strIsPainted = creationData.getEditReportModel().isPainted();
        }
        function2.invoke("is_edit_brush", strIsPainted);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(Map map, CreationData creationData, InfiniPackData infiniPackData, boolean z) {
        VideoQualityParams videoQualityParams;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (infiniPackData == null || (videoQualityParams = creationData.getEditReportModel().getVideoQualityParams()) == null) {
            return;
        }
        LIZJ(new VideoQualityBaseMobUtils$mobCreationMaterialQualityBase$3$1(map), creationData, CollectionsKt__CollectionsJVMKt.listOf(infiniPackData), z, C754360Tbj.LIZ(VQReportStage.PUBLISH_FINISH, C0T5T.LIZ(creationData, true, z), videoQualityParams, CollectionsKt__CollectionsJVMKt.listOf(infiniPackData)));
        if (RefactorImageQualityEventAB.LIZ()) {
            map.put("changelogs", C761380Tn3.LIZIZ((PreviewRenderInfo) ((Pair) C761400Tn5.LIZ.getValue()).getSecond()));
        } else {
            map.put("changelogs", C761380Tn3.LIZIZ((PreviewRenderInfo) ((Pair) C761400Tn5.LIZIZ.getValue()).getSecond()));
        }
        if (creationData.getShootModel().getHDPhotoISO() != null) {
            map.put("te_preview_iso_when_take_picture", creationData.getShootModel().getHDPhotoISO());
        }
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, CreationData creationData, List packList, boolean z, String baseScene, String str) {
        VQReportStage vQReportStage;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(packList, "packList");
        Intrinsics.checkNotNullParameter(baseScene, "baseScene");
        VideoQualityParams videoQualityParams = creationData.getEditReportModel().getVideoQualityParams();
        if (videoQualityParams == null) {
            return;
        }
        if (Intrinsics.areEqual(baseScene, "scene_publish")) {
            vQReportStage = VQReportStage.PUBLISH_FINISH;
        } else {
            vQReportStage = VQReportStage.SAVE_LOCAL;
        }
        LIZJ(new VideoQualityBaseMobUtils$mobCreationMaterialQualityBase$1$1(eventMapBuilder), creationData, packList, z, C754360Tbj.LIZ(vQReportStage, C0T5T.LIZ(creationData, true, z), videoQualityParams, packList));
        if (str != null) {
            eventMapBuilder.appendParam("runtime_publish_item_id", str);
        }
    }
}
