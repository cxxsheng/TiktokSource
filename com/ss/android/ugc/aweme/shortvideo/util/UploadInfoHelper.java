package com.ss.android.ugc.aweme.shortvideo.util;

import O.O;
import X.C0GHI;
import X.C0TEQ;
import X.C0TM0;
import X.C1776250wDM;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C2325508x8;
import X.C531260Kll;
import X.C749630TLy;
import X.C749640TLz;
import X.InterfaceC744940T3x;
import android.os.Build;
import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.property.AigcStickerExtraMetaEnable;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMusicInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.AwemeAigcStruct;
import com.ss.ugc.aweme.creative.RecordSegmentStickerModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;

/* loaded from: classes11.dex */
public final class UploadInfoHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJIJ(String str) {
        if (str == null) {
            return null;
        }
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return Base64.encodeToString(bytes, 2);
    }

    public static String LJIJJ(InterfaceC744940T3x dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        if (AigcStickerExtraMetaEnable.LIZ()) {
            return dataProvider.Yn();
        }
        String string = new JSONArray().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @JvmStatic
    public static final TemplateInfo LJIIJJI(InterfaceC744940T3x args) {
        DescriptionData data;
        TemplateInfo templateInfo;
        Intrinsics.checkNotNullParameter(args, "args");
        ArrayList<ImportVideoInfo> arrayListVk = args.Vk();
        if (arrayListVk != null) {
            Iterator<ImportVideoInfo> it = arrayListVk.iterator();
            while (it.hasNext()) {
                String reallyImportPath = it.next().getReallyImportPath();
                DescriptionDataWrapper descriptionDataWrapperLJII = LJII(reallyImportPath, FileAdapterUtils.LJIJ(reallyImportPath, true));
                if (descriptionDataWrapperLJII != null && (data = descriptionDataWrapperLJII.getData()) != null && (templateInfo = data.getTemplateInfo()) != null) {
                    return templateInfo;
                }
            }
        }
        return null;
    }

    public static String LJIJI(InterfaceC744940T3x dataProvider) {
        RecordSegmentStickerModel recordSegmentStickerModelNr;
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        if (!AigcStickerExtraMetaEnable.LIZ() || (recordSegmentStickerModelNr = dataProvider.Nr()) == null || !Intrinsics.areEqual(recordSegmentStickerModelNr.getStickerType(), "ai_music_prop")) {
            return null;
        }
        return GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, new AIGCMusicInfo(recordSegmentStickerModelNr.getStickerId()));
    }

    public static AIGCInfo LIZ(InterfaceC744940T3x interfaceC744940T3x) {
        AwemeAigcStruct awemeAigcStructLJIIJJI;
        String aigcType;
        AICreationEditModel aiCreationEditModel;
        String effectExtra;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelRl = interfaceC744940T3x.rl();
        String effectExtra2 = null;
        if (editPageSlideEffectMobModelRl != null && editPageSlideEffectMobModelRl.isAICreationProp()) {
            awemeAigcStructLJIIJJI = EditReportModelKt.LJIIJ(editPageSlideEffectMobModelRl, interfaceC744940T3x.getAigcInfoModel());
        } else {
            RecordSegmentStickerModel recordSegmentStickerModelNr = interfaceC744940T3x.Nr();
            if (recordSegmentStickerModelNr != null && (aigcType = recordSegmentStickerModelNr.getAigcType()) != null && aigcType.length() != 0) {
                awemeAigcStructLJIIJJI = EditReportModelKt.LJIIJJI(recordSegmentStickerModelNr, interfaceC744940T3x.rl(), interfaceC744940T3x.getAigcInfoModel());
            } else {
                awemeAigcStructLJIIJJI = null;
            }
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModelRl2 = interfaceC744940T3x.rl();
        if (editPageSlideEffectMobModelRl2 != null && (aiCreationEditModel = editPageSlideEffectMobModelRl2.getAiCreationEditModel()) != null && (effectExtra = aiCreationEditModel.getEffectExtra()) != null) {
            effectExtra2 = effectExtra;
        } else {
            RecordSegmentStickerModel recordSegmentStickerModelNr2 = interfaceC744940T3x.Nr();
            if (recordSegmentStickerModelNr2 != null) {
                effectExtra2 = recordSegmentStickerModelNr2.getEffectExtra();
            }
        }
        return LIZIZ(awemeAigcStructLJIIJJI, effectExtra2);
    }

    @JvmStatic
    public static final String LJ(InterfaceC744940T3x dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        try {
            String strLIZJ = C2325508x8.LIZJ(new DescriptionDataWrapper(new DescriptionData("aweme", dataProvider.LJIIJJI(), "", "", null, C749640TLz.LIZ(new ALambdaS849S0100000_18(dataProvider, 300)), LIZ(dataProvider), LIZJ(dataProvider), LJIJJ(dataProvider), LJIJI(dataProvider))));
            Intrinsics.checkNotNullExpressionValue(strLIZJ, "toJson(...)");
            return strLIZJ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.uti.upl2", "gemet1i", "java/lang/Throwable", ProfileManager.VERSION);
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UploadInfoHelper generateMetaInfo error: ");
            sb.append(th.getMessage());
            C1G59.LJI(c0ghi, StringBuilderCache.release(sb));
            return "";
        }
    }

    @JvmStatic
    public static final AwemeAigcStruct LJFF(InterfaceC744940T3x args) {
        DescriptionData data;
        AIGCInfo aigcInfo;
        Intrinsics.checkNotNullParameter(args, "args");
        ArrayList<ImportVideoInfo> arrayListVk = args.Vk();
        if (arrayListVk != null) {
            Iterator<ImportVideoInfo> it = arrayListVk.iterator();
            while (it.hasNext()) {
                String reallyImportPath = it.next().getReallyImportPath();
                DescriptionDataWrapper descriptionDataWrapperLJII = LJII(reallyImportPath, FileAdapterUtils.LJIJ(reallyImportPath, true));
                if (descriptionDataWrapperLJII != null && (data = descriptionDataWrapperLJII.getData()) != null && (aigcInfo = data.getAigcInfo()) != null) {
                    CreativeMonitorExperiment.LJII("aweme_aigc_generated_meta_info", new ALambdaS902S0100000_18(aigcInfo, 395));
                    Integer numValueOf = Integer.valueOf(aigcInfo.isAIGC());
                    String originStickerId = aigcInfo.getOriginStickerId();
                    if (originStickerId == null) {
                        originStickerId = aigcInfo.getStickerId();
                    }
                    return new AwemeAigcStruct(numValueOf, originStickerId, aigcInfo.getStickerId(), Integer.valueOf(aigcInfo.getAigcType()), null, aigcInfo.getExtra());
                }
            }
        }
        return null;
    }

    @JvmStatic
    public static final String LJI(InterfaceC744940T3x args) {
        DescriptionData data;
        String aiGeneratedMusic;
        C749630TLy c749630TLyLIZIZ;
        Intrinsics.checkNotNullParameter(args, "args");
        ArrayList<ImportVideoInfo> arrayListVk = args.Vk();
        if (arrayListVk != null) {
            Iterator<ImportVideoInfo> it = arrayListVk.iterator();
            while (it.hasNext()) {
                ImportVideoInfo next = it.next();
                String reallyImportPath = next.getReallyImportPath();
                if (reallyImportPath != null && (c749630TLyLIZIZ = C2268221DjV.LIZ().LJLLILLLL().LIZIZ(reallyImportPath)) != null) {
                    String strLIZ = c749630TLyLIZIZ.LIZ();
                    if (strLIZ != null) {
                        return strLIZ;
                    }
                } else {
                    DescriptionDataWrapper descriptionDataWrapperLJII = LJII(next.getReallyImportPath(), FileAdapterUtils.LJIJ(next.getReallyImportPath(), true));
                    if (descriptionDataWrapperLJII != null && (data = descriptionDataWrapperLJII.getData()) != null && (aiGeneratedMusic = data.getAiGeneratedMusic()) != null) {
                        return aiGeneratedMusic;
                    }
                }
            }
        }
        return null;
    }

    public static String LJIIIIZZ(String str) {
        String str2;
        DescriptionData data;
        if (Build.MODEL.equals(FileMetaInfoQueryManager.LIZ(str, "Model"))) {
            str2 = "system_camera";
        } else {
            str2 = "other";
        }
        String strLIZ = FileMetaInfoQueryManager.LIZ(str, "UserComment");
        if (strLIZ != null) {
            try {
                DescriptionDataWrapper descriptionDataWrapper = (DescriptionDataWrapper) C2325508x8.LIZ(strLIZ, DescriptionDataWrapper.class);
                if (descriptionDataWrapper != null && (data = descriptionDataWrapper.getData()) != null) {
                    String product = data.getProduct();
                    if (product != null) {
                        return product;
                    }
                }
            } catch (Exception e) {
                String str3 = str2;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.upl2", "gimori", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJI(C0GHI.LIZIZ, O.C("UploadInfoHelper getImageOrigin parse userComment error: ", str));
                return str3;
            }
        }
        return str2;
    }

    public static String LJIIIZ(String str) {
        boolean z;
        String strLIZ;
        DescriptionData data;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (!z && (strLIZ = FileMetaInfoQueryManager.LIZ(str, "UserComment")) != null) {
            try {
                DescriptionDataWrapper descriptionDataWrapper = (DescriptionDataWrapper) C2325508x8.LIZ(strLIZ, DescriptionDataWrapper.class);
                if (descriptionDataWrapper != null && (data = descriptionDataWrapper.getData()) != null) {
                    String propList = data.getPropList();
                    if (propList != null) {
                        return propList;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.upl2", "gimpro4li", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJI(C0GHI.LIZIZ, O.C("UploadInfoHelper getImagePropList parse userComment error: ", str));
                return "";
            }
        }
        return "";
    }

    @JvmStatic
    public static final String LJIIJ(InterfaceC744940T3x args) {
        DescriptionData data;
        String stickerExtraInfo;
        Intrinsics.checkNotNullParameter(args, "args");
        ArrayList<ImportVideoInfo> arrayListVk = args.Vk();
        if (arrayListVk != null) {
            Iterator<ImportVideoInfo> it = arrayListVk.iterator();
            while (it.hasNext()) {
                ImportVideoInfo next = it.next();
                DescriptionDataWrapper descriptionDataWrapperLJII = LJII(next.getReallyImportPath(), FileAdapterUtils.LJIJ(next.getReallyImportPath(), true));
                if (descriptionDataWrapperLJII != null && (data = descriptionDataWrapperLJII.getData()) != null && (stickerExtraInfo = data.getStickerExtraInfo()) != null) {
                    return stickerExtraInfo;
                }
            }
        }
        String string = new JSONArray().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static List LJIILIIL(CreationData creationData) {
        if (!Intrinsics.areEqual(creationData.getEditReportModel().getContentSource(), "upload")) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        creationData.getEditReportModel().getContentSource();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0GHI c0ghi = C0GHI.LIZIZ;
        C1G59.LJIILIIL(c0ghi, "UploadInfoHelper parse meta info start");
        List list = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(creationData.getEditorData().getPackData()), AFLambdaS375S0000000_18.get$arr$(155)));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadInfoHelper parse meta info end: ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        return list;
    }

    @JvmStatic
    public static final String LJIILJJIL(VideoPublishEditModel editModel) {
        String strLJIIZILJ;
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        if (editModel.isUploadVideo() && !Lists.isEmpty(editModel.importInfoList) && !editModel.isSmartVideoType()) {
            StringBuilder sb = new StringBuilder();
            ArrayList<ImportVideoInfo> arrayList = editModel.importInfoList;
            if (arrayList != null) {
                Iterator<ImportVideoInfo> it = arrayList.iterator();
                while (it.hasNext()) {
                    ImportVideoInfo next = it.next();
                    if (FileAdapterUtils.LJIJ(next.getReallyImportPath(), true)) {
                        strLJIIZILJ = LJIIIZ(next.getReallyImportPath());
                    } else {
                        strLJIIZILJ = LJIIZILJ(next.getReallyImportPath());
                    }
                    if (strLJIIZILJ.length() > 0) {
                        if (sb.length() > 0) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        sb.append(strLJIIZILJ);
                    }
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return "";
    }

    public static String LJIILLIIL(String str) {
        boolean z;
        DescriptionData data;
        String product;
        HashMap<String, String> metaData = VEUtils.getMetaData(str);
        if (metaData != null && !metaData.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "other";
        }
        if (metaData.containsKey("com.android.information")) {
            return "aweme";
        }
        String str2 = metaData.get("LvMetaInfo");
        if (str2 == null || str2.length() == 0) {
            str2 = metaData.get("com.apple.quicktime.artwork");
        }
        DescriptionDataWrapper descriptionDataWrapper = (DescriptionDataWrapper) C2325508x8.LIZ(str2, DescriptionDataWrapper.class);
        if (descriptionDataWrapper == null || (data = descriptionDataWrapper.getData()) == null || (product = data.getProduct()) == null) {
            return "other";
        }
        return product;
    }

    public static String LJIIZILJ(String str) {
        boolean z;
        DescriptionDataWrapper descriptionDataWrapper;
        DescriptionData data;
        String propList;
        boolean z2 = false;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        HashMap<String, String> metaData = VEUtils.getMetaData(str);
        if (metaData == null || metaData.isEmpty()) {
            z2 = true;
        }
        if (z2) {
            return "";
        }
        try {
            descriptionDataWrapper = (DescriptionDataWrapper) C2325508x8.LIZ(metaData.get("com.apple.quicktime.artwork"), DescriptionDataWrapper.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.upl2", "gvipro4li", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJI(C1776250wDM.LIZIZ, O.C("getVideoPropList: ", e.getMessage()));
            descriptionDataWrapper = null;
        }
        if (descriptionDataWrapper == null || (data = descriptionDataWrapper.getData()) == null || (propList = data.getPropList()) == null) {
            return "";
        }
        return propList;
    }

    public static TemplateInfo LIZJ(InterfaceC744940T3x interfaceC744940T3x) {
        SlideGenericTemplateModel slideGenericTemplateModelCj;
        SlideGenericTemplateModel slideGenericTemplateModelCj2;
        SlideGenericTemplateModel slideGenericTemplateModelCj3;
        SlideGenericTemplateModel slideGenericTemplateModelCj4;
        Long type;
        SlideGenericTemplateModel slideGenericTemplateModelCj5;
        String templateId;
        SlideGenericTemplateModel slideGenericTemplateModelCj6;
        AVUploadMiscInfoStruct aVUploadMiscInfoStructOl = interfaceC744940T3x.ol();
        if (aVUploadMiscInfoStructOl != null) {
            if (interfaceC744940T3x.getEditContextModel().isPhotoMvMode() || interfaceC744940T3x.Km() || interfaceC744940T3x.LJJI()) {
                return null;
            }
            String str = aVUploadMiscInfoStructOl.mvThemeId;
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                return new TemplateInfo(aVUploadMiscInfoStructOl.mvThemeId, aVUploadMiscInfoStructOl.mvType, LJIJ(aVUploadMiscInfoStructOl.mvName), Boolean.FALSE);
            }
        }
        if (interfaceC744940T3x.cj() != null && (slideGenericTemplateModelCj2 = interfaceC744940T3x.cj()) != null && slideGenericTemplateModelCj2.getUseGenericTemplate() && (slideGenericTemplateModelCj3 = interfaceC744940T3x.cj()) != null && slideGenericTemplateModelCj3.getType() != null && (slideGenericTemplateModelCj4 = interfaceC744940T3x.cj()) != null && (type = slideGenericTemplateModelCj4.getType()) != null && C0TM0.LIZIZ((int) type.longValue()) && (slideGenericTemplateModelCj5 = interfaceC744940T3x.cj()) != null && (templateId = slideGenericTemplateModelCj5.getTemplateId()) != null && !StringsKt__StringsKt.isBlank(templateId) && !interfaceC744940T3x.Gm() && (slideGenericTemplateModelCj6 = interfaceC744940T3x.cj()) != null) {
            return new TemplateInfo(slideGenericTemplateModelCj6.getTemplateId(), C0TM0.LIZ(slideGenericTemplateModelCj6), LJIJ(slideGenericTemplateModelCj6.getTemplateName()), Boolean.FALSE);
        }
        if (!interfaceC744940T3x.Jm() || interfaceC744940T3x.Wl() || (slideGenericTemplateModelCj = interfaceC744940T3x.cj()) == null) {
            return null;
        }
        return new TemplateInfo(slideGenericTemplateModelCj.getTemplateId(), C0TM0.LIZ(slideGenericTemplateModelCj), LJIJ(slideGenericTemplateModelCj.getTemplateName()), Boolean.TRUE);
    }

    public static List LJIIL(VideoPublishEditModel videoPublishEditModel) {
        ArrayList arrayList;
        if (videoPublishEditModel.isUploadVideo() && !Lists.isEmpty(videoPublishEditModel.importInfoList)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1G59.LJIILIIL(C0GHI.LIZIZ, "UploadInfoHelper parse meta info start");
            ArrayList<ImportVideoInfo> arrayList2 = videoPublishEditModel.importInfoList;
            if (arrayList2 != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator<ImportVideoInfo> it = arrayList2.iterator();
                while (it.hasNext()) {
                    ImportVideoInfo next = it.next();
                    UploadMediaInfo uploadMediaInfo = new UploadMediaInfo("", 0L, 0L, "");
                    if (FileAdapterUtils.LJIJ(next.getReallyImportPath(), true)) {
                        uploadMediaInfo.setUploadOrigin(LJIIIIZZ(next.getReallyImportPath()));
                    } else {
                        uploadMediaInfo.setUploadOrigin(LJIILLIIL(next.getReallyImportPath()));
                    }
                    uploadMediaInfo.setCreateTimestamp(-1L);
                    uploadMediaInfo.setModifyTimestamp(-1L);
                    arrayList.add(uploadMediaInfo);
                }
            } else {
                arrayList = null;
            }
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UploadInfoHelper parse meta info end: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
            if (arrayList == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @JvmStatic
    public static final String LIZLLL(C531260Kll imgPath, CreationData creationData) {
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        try {
            InterfaceC744940T3x interfaceC744940T3xLIZIZ = new C0TEQ(creationData).LIZIZ(0);
            String strLIZJ = C2325508x8.LIZJ(new DescriptionDataWrapper(new DescriptionData("aweme", CreationReviewerExtKt.LJJIJIIJI(creationData), null, null, null, C749640TLz.LIZ(new ALambdaS849S0100000_18(imgPath, 299)), LIZ(interfaceC744940T3xLIZIZ), LIZJ(interfaceC744940T3xLIZIZ), LJIJJ(interfaceC744940T3xLIZIZ), LJIJI(interfaceC744940T3xLIZIZ))));
            Intrinsics.checkNotNullExpressionValue(strLIZJ, "toJson(...)");
            return strLIZJ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.uti.upl2", "geimmet1i", "java/lang/Throwable", ProfileManager.VERSION);
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UploadInfoHelper generateImageMetaInfo error: ");
            sb.append(th.getMessage());
            C1G59.LJI(c0ghi, StringBuilderCache.release(sb));
            return "";
        }
    }

    public static DescriptionDataWrapper LJII(String str, boolean z) {
        boolean z2;
        String strLIZ;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            return null;
        }
        if (z) {
            strLIZ = FileMetaInfoQueryManager.LIZ(str, "UserComment");
        } else {
            HashMap<String, String> metaData = VEUtils.getMetaData(str);
            if (metaData == null || metaData.isEmpty()) {
                return null;
            }
            strLIZ = metaData.get("com.apple.quicktime.artwork");
        }
        try {
            if (StringExtKt.isNotNullOrEmpty(strLIZ)) {
                return (DescriptionDataWrapper) C2325508x8.LIZ(strLIZ, DescriptionDataWrapper.class);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.upl2", "gfimet4", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJI(C1776250wDM.LIZIZ, O.C("getVideoPropList: ", e.getMessage()));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003f A[Catch: all -> 0x0078, TRY_ENTER, TryCatch #1 {all -> 0x0078, blocks: (B:22:0x003f, B:35:0x0074, B:29:0x0051, B:31:0x005d, B:33:0x006b, B:34:0x0070, B:25:0x0047, B:27:0x004c), top: B:47:0x0047 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0051 A[Catch: all -> 0x0078, TryCatch #1 {all -> 0x0078, blocks: (B:22:0x003f, B:35:0x0074, B:29:0x0051, B:31:0x005d, B:33:0x006b, B:34:0x0070, B:25:0x0047, B:27:0x004c), top: B:47:0x0047 }] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.shortvideo.util.AIGCInfo LIZIZ(com.ss.ugc.aweme.AwemeAigcStruct r11, java.lang.String r12) {
        /*
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/lang/Throwable"
            java.lang.String r3 = "foraigci"
            java.lang.String r2 = "c.s.a.u.aw.sho.uti.upl2"
            r7 = 0
            if (r11 == 0) goto Lc
            goto Le
        Lc:
            r6 = r7
            goto L1d
        Le:
            java.lang.String r1 = r11.extra     // Catch: java.lang.Throwable -> L21
            if (r1 == 0) goto Lc
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L21
            if (r0 == 0) goto Lc
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L21
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L21
        L1d:
            kotlin.Result.m1866constructorimpl(r6)     // Catch: java.lang.Throwable -> L21
            goto L2c
        L21:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r6)
        L2c:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r6)
            if (r0 == 0) goto L33
            r6 = r7
        L33:
            org.json.JSONObject r6 = (org.json.JSONObject) r6
            if (r6 != 0) goto L3c
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
        L3c:
            if (r11 == 0) goto L3f
            goto L47
        L3f:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r12)     // Catch: java.lang.Throwable -> L78
            if (r0 != 0) goto L51
            r12 = r7
            goto L74
        L47:
            int r1 = r11.aigcType     // Catch: java.lang.Throwable -> L78
            r0 = 4
            if (r1 == r0) goto L51
            int r1 = r11.aigcType     // Catch: java.lang.Throwable -> L78
            r0 = 6
            if (r1 != r0) goto L3f
        L51:
            java.lang.String r1 = "portrait_scene"
            r0 = 2
            r6.put(r1, r0)     // Catch: java.lang.Throwable -> L78
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r12)     // Catch: java.lang.Throwable -> L78
            if (r0 == 0) goto L70
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.AigcEffectInheritanceAddToMetadata.LIZ     // Catch: java.lang.Throwable -> L78
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L78
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L78
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L78
            if (r0 == 0) goto L70
            java.lang.String r0 = "effect_extra"
            r6.put(r0, r12)     // Catch: java.lang.Throwable -> L78
        L70:
            java.lang.String r12 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r6)     // Catch: java.lang.Throwable -> L78
        L74:
            kotlin.Result.m1866constructorimpl(r12)     // Catch: java.lang.Throwable -> L78
            goto L83
        L78:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            java.lang.Object r12 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r12)
        L83:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r12)
            if (r0 == 0) goto L8a
            r12 = r7
        L8a:
            java.lang.String r12 = (java.lang.String) r12
            kotlin.jvm.internal.ALambdaS902S0100000_18 r1 = new kotlin.jvm.internal.ALambdaS902S0100000_18
            r0 = 394(0x18a, float:5.52E-43)
            r1.<init>(r11, r0)
            java.lang.String r0 = "aweme_aigc_generated_meta_info"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r1)
            if (r11 == 0) goto La7
            com.ss.android.ugc.aweme.shortvideo.util.AIGCInfo r7 = new com.ss.android.ugc.aweme.shortvideo.util.AIGCInfo
            int r8 = r11.isStickerAigc
            int r9 = r11.aigcType
            java.lang.String r10 = r11.aigcStickerId
            java.lang.String r11 = r11.originalStickerId
            r7.<init>(r8, r9, r10, r11, r12)
        La7:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.util.UploadInfoHelper.LIZIZ(com.ss.ugc.aweme.AwemeAigcStruct, java.lang.String):com.ss.android.ugc.aweme.shortvideo.util.AIGCInfo");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJIILL(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r8, boolean r9) {
        /*
            java.lang.String r0 = "creationData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLF(r8)
            java.lang.String r7 = ""
            if (r0 != 0) goto La2
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLZ(r8)
            if (r0 != 0) goto La2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r8.getEditorData()
            java.util.List r0 = r0.getPackData()
            java.util.Iterator r6 = r0.iterator()
        L24:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L98
            java.lang.Object r0 = r6.next()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            java.util.List r0 = r0.getOriginDataList()
            java.util.Iterator r5 = r0.iterator()
        L38:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L24
            java.lang.Object r4 = r5.next()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData r4 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData) r4
            r3 = 1
            if (r9 == 0) goto L75
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0TMX r1 = r0.LJLLILLLL()
            java.lang.String r0 = r4.getDraftDirFilePath()
            X.0TLy r0 = r1.LIZIZ(r0)
            if (r0 == 0) goto L5f
            java.lang.String r1 = r0.LJ()
            if (r1 != 0) goto L60
        L5f:
            r1 = r7
        L60:
            int r0 = r1.length()
            if (r0 <= 0) goto L38
            int r0 = r2.length()
            if (r0 <= 0) goto L71
            java.lang.String r0 = ","
            r2.append(r0)
        L71:
            r2.append(r1)
            goto L38
        L75:
            com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode r0 = r4.getType()
            int[] r1 = X.C535220Ks9.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r3) goto L8f
            r0 = 2
            if (r1 != r0) goto L5f
            java.lang.String r0 = r4.getDraftDirFilePath()
            java.lang.String r1 = LJIIIZ(r0)
            goto L60
        L8f:
            java.lang.String r0 = r4.getDraftDirFilePath()
            java.lang.String r1 = LJIIZILJ(r0)
            goto L60
        L98:
            java.lang.String r1 = r2.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        La2:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.util.UploadInfoHelper.LJIILL(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, boolean):java.lang.String");
    }
}
