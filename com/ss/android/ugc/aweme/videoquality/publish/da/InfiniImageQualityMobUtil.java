package com.ss.android.ugc.aweme.videoquality.publish.da;

import X.C0RME;
import X.C0T5T;
import X.C2317371Fga;
import X.C760300TlJ;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdjustData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniNativeTextData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.text.NativeTextTemplateModel;
import com.ss.android.ugc.aweme.videoquality.meta.IgnoreNullMutableMap;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityMaterialType;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import com.ss.ugc.aweme.creative.FilterModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS147S1200000_18;
import kotlin.jvm.internal.ALambdaS292S0300000_18;
import kotlin.jvm.internal.ALambdaS40S2200000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class InfiniImageQualityMobUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static float LIZ(InfiniPackSyntheticData encodeData) {
        Intrinsics.checkNotNullParameter(encodeData, "encodeData");
        return encodeData.getPreviewDrawWidth() / encodeData.getPreviewDrawHeight();
    }

    public static String LIZJ(String str) {
        String str2 = str;
        Object obj = str2;
        if (str2 != null) {
            boolean zContains$default = StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "/", false, 2, (Object) null);
            obj = str2;
            if (zContains$default) {
                int size = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"/"}, false, 0, 6, (Object) null).size();
                obj = str2;
                if (size > 1) {
                    obj = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"/"}, false, 0, 6, (Object) null).get(1);
                }
            }
        }
        return (String) obj;
    }

    public static void LJ(IgnoreNullMutableMap ignoreNullMutableMap) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("did", TeaAgent.getServerDeviceId());
        linkedHashMap.put("uid", C2317371Fga.LJIJI.getCurrentUserID());
        linkedHashMap.put("os", 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Android ");
        sb.append(Build.VERSION.RELEASE);
        linkedHashMap.put("system", StringBuilderCache.release(sb));
        linkedHashMap.put("effect_version", "1960282_sourcecode_9d7a0ae8c6d");
        linkedHashMap.put("ve_version", "19.6.0.282");
        linkedHashMap.put("device", Build.MODEL);
        ignoreNullMutableMap.put("common", linkedHashMap);
    }

    public static void LJIIIIZZ(CreationData creationData, List packList) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(packList, "packList");
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        VideoQualityWatchDog.LJIILL(new ALambdaS147S1200000_18(creationData, (CreationData) packList, (List<InfiniPackData>) "scene_edit", (String) 9));
    }

    public static int LIZIZ(InfiniClipOriginalData originalData, InfiniPackSyntheticData encodeData) {
        boolean z;
        Intrinsics.checkNotNullParameter(originalData, "originalData");
        Intrinsics.checkNotNullParameter(encodeData, "encodeData");
        boolean zIs9to16 = originalData.is9to16();
        boolean z2 = true;
        if (zIs9to16) {
            return 1;
        }
        if (encodeData.getExportSizeType() == 0 && encodeData.getUseCanvasSize()) {
            z = true;
        } else {
            z = false;
        }
        if (encodeData.getExportSizeType() == 0 || encodeData.getExportSizeType() != 1) {
            z2 = false;
        }
        if (!z && !z2) {
            return 3;
        }
        return 2;
    }

    public static int LIZLLL(InfiniClipOriginalData infiniClipOriginalData, InfiniPackSyntheticData infiniPackSyntheticData) {
        if (infiniClipOriginalData.getOriginWidth() == infiniPackSyntheticData.getImageUploadData().getWidth() && infiniClipOriginalData.getOriginHeight() == infiniPackSyntheticData.getImageUploadData().getHeight() && infiniClipOriginalData.getOriginFileSize() == infiniPackSyntheticData.getImageUploadData().getSize()) {
            return 1;
        }
        return 0;
    }

    public static void LJFF(CreationData creationData, IgnoreNullMutableMap ignoreNullMutableMap, List list) {
        String editFilterId;
        String editFilterName;
        int i;
        String templateId;
        NativeTextTemplateModel templateItem;
        SlideGenericTemplateModel slideGenericTemplateModel;
        List<StickerItemModel> list2;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InfiniPackData infiniPackData = (InfiniPackData) it.next();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("source_count", Integer.valueOf(creationData.getEditorData().getPackData().size()));
            InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(infiniClipOriginalData.getOriginWidth());
            sb.append('x');
            sb.append(infiniClipOriginalData.getOriginHeight());
            linkedHashMap.put("source_resolution", StringBuilderCache.release(sb));
            String strLIZJ = LIZJ(infiniClipOriginalData.getOriginMimeType());
            String str = "";
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            linkedHashMap.put("source_encode_type", strLIZJ);
            linkedHashMap.put("source_file_size", Long.valueOf(infiniClipOriginalData.getOriginFileSize()));
            String originColorSpace = infiniClipOriginalData.getOriginColorSpace();
            if (originColorSpace == null) {
                originColorSpace = "";
            }
            linkedHashMap.put("source_color_space", originColorSpace);
            linkedHashMap.put("source_rotation", Integer.valueOf(infiniClipOriginalData.getOriginRotation()));
            InfiniPackSyntheticData syntheticData = infiniPackData.getSyntheticData();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(syntheticData.getPreviewDrawWidth());
            sb2.append('x');
            sb2.append(syntheticData.getPreviewDrawHeight());
            linkedHashMap.put("resize_resolution", StringBuilderCache.release(sb2));
            linkedHashMap.put("resize_format", "raw");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(syntheticData.getImageUploadData().getWidth());
            sb3.append('x');
            sb3.append(syntheticData.getImageUploadData().getHeight());
            linkedHashMap.put("encode_resolution", StringBuilderCache.release(sb3));
            String strLIZJ2 = LIZJ(syntheticData.getImageUploadData().getMimeType());
            if (strLIZJ2 != null) {
                str = strLIZJ2;
            }
            linkedHashMap.put("encode_type", str);
            linkedHashMap.put("encode_size", Long.valueOf(syntheticData.getImageUploadData().getSize()));
            linkedHashMap.put("encode_colorspace", syntheticData.getImageUploadData().getColorSpace());
            linkedHashMap.put("encode_isreencode", Integer.valueOf(LIZLLL((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList()), syntheticData)));
            linkedHashMap.put("edit_canvas_type", Integer.valueOf(LIZIZ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList()), syntheticData)));
            linkedHashMap.put("edit_canvas_ratio", Float.valueOf(LIZ(syntheticData)));
            linkedHashMap.put("edit_canvas_width", Integer.valueOf(syntheticData.getPreviewDrawWidth()));
            linkedHashMap.put("edit_canvas_height", Integer.valueOf(syntheticData.getPreviewDrawHeight()));
            C0T5T.LJ(new ALambdaS292S0300000_18((Map) linkedHashMap, (Map<String, Object>) creationData, (CreationData) infiniPackData, (InfiniPackData) 70));
            linkedHashMap.put("pack_uuid", infiniPackData.getUuid());
            int i2 = 0;
            linkedHashMap.put("publish_type", 0);
            linkedHashMap.put("fast_import", 0);
            linkedHashMap.put("is_edit", Integer.valueOf(infiniPackData.getEditedData().getHasEdited() ? 1 : 0));
            linkedHashMap.put("edit_enhance", Integer.valueOf(creationData.getEditorData().getAutoEnhanceInfo().isOn() ? 1 : 0));
            FilterModel filterModel = infiniPackData.getFilterModel();
            Long lValueOf = null;
            if (filterModel != null) {
                editFilterId = filterModel.getEditFilterId();
            } else {
                editFilterId = null;
            }
            linkedHashMap.put("edit_filter_id", editFilterId);
            FilterModel filterModel2 = infiniPackData.getFilterModel();
            if (filterModel2 != null) {
                editFilterName = filterModel2.getEditFilterName();
            } else {
                editFilterName = null;
            }
            linkedHashMap.put("edit_filter_name", editFilterName);
            StringBuilder sb4 = new StringBuilder();
            InfoStickerModel infoStickerModel = infiniPackData.getStickerData().getInfoStickerModel();
            if (infoStickerModel != null && (list2 = infoStickerModel.stickers) != null) {
                for (StickerItemModel stickerItemModel : list2) {
                    if (!stickerItemModel.isTextSticker()) {
                        if (sb4.length() > 0) {
                            sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        sb4.append(stickerItemModel.stickerId);
                    }
                }
            }
            linkedHashMap.put("edit_sticker_id", sb4.toString());
            InfiniAdjustData adjustData = infiniPackData.getAdjustData();
            if (adjustData != null && adjustData.hasAdjust()) {
                i = 1;
            } else {
                i = 0;
            }
            linkedHashMap.put("edit_crop_image", Integer.valueOf(i));
            linkedHashMap.put("edit_is_use_pixel_template", Integer.valueOf(InfiniPackDataReviewerExtKt.LJJIJIL(infiniPackData) ? 1 : 0));
            InfiniEditEffectData editPageEffectData = infiniPackData.getEditPageEffectData();
            if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null) {
                templateId = slideGenericTemplateModel.getTemplateId();
            } else {
                templateId = null;
            }
            linkedHashMap.put("edit_pixel_template_id", templateId);
            if (infiniPackData.getBrushData().getUseBrush() == 1) {
                i2 = 1;
            }
            linkedHashMap.put("is_painted", Integer.valueOf(i2));
            if (C760300TlJ.LIZIZ(infiniPackData)) {
                InfiniNativeTextData nativeTextData = infiniPackData.getNativeTextData();
                if (nativeTextData != null && (templateItem = nativeTextData.getTemplateItem()) != null) {
                    lValueOf = Long.valueOf(templateItem.getTemplateId());
                }
                linkedHashMap.put("native_text_template_id", lValueOf);
            }
            arrayList.add(linkedHashMap);
        }
        ignoreNullMutableMap.put("multiMedia", arrayList);
    }

    public static void LJII(CreationData creationData, InfiniPackData packData, String baseScene, String str) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(packData, "packData");
        Intrinsics.checkNotNullParameter(baseScene, "baseScene");
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        VideoQualityWatchDog.LJIILL(new ALambdaS40S2200000_18(creationData, packData, baseScene, str, 2));
    }

    public static void LJI(final CreationData creationData, final String baseScene, final InfiniClipOriginalData infiniClipOriginalData, final InfiniPackSyntheticData infiniPackSyntheticData, final InfiniPackData packData, final String str) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(packData, "packData");
        Intrinsics.checkNotNullParameter(baseScene, "baseScene");
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        VideoQualityWatchDog.LJIILL(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.videoquality.publish.da.InfiniImageQualityMobUtil$mobSingleImageQualityParams$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                final CreationData creationData2 = creationData;
                final String str2 = baseScene;
                final InfiniClipOriginalData infiniClipOriginalData2 = infiniClipOriginalData;
                final InfiniPackSyntheticData infiniPackSyntheticData2 = infiniPackSyntheticData;
                final InfiniPackData infiniPackData = packData;
                final String str3 = str;
                CreativeMonitorExperiment.LJII("image_album_quality", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.videoquality.publish.da.InfiniImageQualityMobUtil$mobSingleImageQualityParams$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                        int iLJIIJJI;
                        boolean z;
                        boolean z2;
                        boolean z3;
                        final EventMapBuilder creativeMobEvent = eventMapBuilder;
                        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                        creativeMobEvent.appendParam("material_type", VideoQualityMaterialType.IMAGE.getLabel());
                        C0RME.LIZ(creationData2, creativeMobEvent);
                        creativeMobEvent.appendParam("enter_from", creationData2.getEditReportModel().getShootEnterFrom());
                        int i = 1;
                        creativeMobEvent.appendParam("is_infini", 1);
                        final CreationData creationData3 = creationData2;
                        final InfiniPackData infiniPackData2 = infiniPackData;
                        final String str4 = str2;
                        final String str5 = str3;
                        C0T5T.LJ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.videoquality.publish.da.InfiniImageQualityMobUtil.mobSingleImageQualityParams.1.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                VideoQualityBaseMobUtils.LIZ(creativeMobEvent, creationData3, CollectionsKt__CollectionsJVMKt.listOf(infiniPackData2), false, str4, str5);
                                return Unit.INSTANCE;
                            }
                        });
                        creativeMobEvent.appendParam("base_scene", str2);
                        InfiniClipOriginalData infiniClipOriginalData3 = infiniClipOriginalData2;
                        if (infiniClipOriginalData3 != null && infiniPackSyntheticData2 != null) {
                            creativeMobEvent.appendParam("origin_width", infiniClipOriginalData3.getOriginWidth());
                            creativeMobEvent.appendParam("origin_height", infiniClipOriginalData3.getOriginHeight());
                            creativeMobEvent.appendParam("origin_fileSize", infiniClipOriginalData3.getOriginFileSize());
                            creativeMobEvent.appendParam("origin_degree", infiniClipOriginalData3.getOriginRotation());
                            creativeMobEvent.appendParam("origin_encode_type", InfiniImageQualityMobUtil.LIZJ(infiniClipOriginalData3.getOriginMimeType()));
                            creativeMobEvent.appendParam("origin_color_space", infiniClipOriginalData3.getOriginColorSpace());
                            InfiniPackSyntheticData infiniPackSyntheticData3 = infiniPackSyntheticData2;
                            InfiniClipOriginalData infiniClipOriginalData4 = infiniClipOriginalData2;
                            creativeMobEvent.appendParam("encode_width", infiniPackSyntheticData3.getImageUploadData().getWidth());
                            creativeMobEvent.appendParam("encode_height", infiniPackSyntheticData3.getImageUploadData().getHeight());
                            creativeMobEvent.appendParam("encode_fileSize", infiniPackSyntheticData3.getImageUploadData().getSize());
                            creativeMobEvent.appendParam("encode_isreencode", InfiniImageQualityMobUtil.LIZLLL(infiniClipOriginalData4, infiniPackSyntheticData3));
                            creativeMobEvent.appendParam("encode_type", InfiniImageQualityMobUtil.LIZJ(infiniPackSyntheticData3.getImageUploadData().getMimeType()));
                            creativeMobEvent.appendParam("encode_color_space", infiniPackSyntheticData3.getImageUploadData().getColorSpace());
                            creativeMobEvent.appendParam("edit_canvas_type", InfiniImageQualityMobUtil.LIZIZ(infiniClipOriginalData4, infiniPackSyntheticData3));
                            creativeMobEvent.appendParam("edit_canvas_ratio", Float.valueOf(InfiniImageQualityMobUtil.LIZ(infiniPackSyntheticData3)));
                            creativeMobEvent.appendParam("edit_canvas_width", infiniPackSyntheticData3.getPreviewDrawWidth());
                            creativeMobEvent.appendParam("edit_canvas_height", infiniPackSyntheticData3.getPreviewDrawHeight());
                            if (infiniPackSyntheticData2.getExportSizeType() == 0 && infiniPackSyntheticData2.getUseCanvasSize()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (infiniPackSyntheticData2.getExportSizeType() != 0 && infiniPackSyntheticData2.getExportSizeType() == 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z && !z2) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            creativeMobEvent.appendParam("encode_use_canvas", Boolean.valueOf(z3));
                        }
                        InfiniPackData infiniPackData3 = infiniPackData;
                        if (infiniPackData3 != null) {
                            iLJIIJJI = InfiniPackDataReviewerExtKt.LJIIJJI(infiniPackData3);
                        } else {
                            iLJIIJJI = 0;
                        }
                        creativeMobEvent.appendParam("use_crop", iLJIIJJI);
                        creativeMobEvent.appendParam("is_edit", infiniPackData.getEditedData().getHasEdited() ? 1 : 0);
                        if (infiniPackData.getBrushData().getUseBrush() != 1) {
                            i = 0;
                        }
                        creativeMobEvent.appendParam("is_painted", i);
                        if (creationData2.getShootModel().getHDPhotoISO() != null) {
                            creativeMobEvent.appendParam("te_preview_iso_when_take_picture", creationData2.getShootModel().getHDPhotoISO());
                        }
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }
}
