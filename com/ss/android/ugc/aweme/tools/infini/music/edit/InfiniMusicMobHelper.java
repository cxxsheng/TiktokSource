package com.ss.android.ugc.aweme.tools.infini.music.edit;

import X.C0TRM;
import X.C21074087h;
import X.C432510Gqs;
import X.C711530Roq;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniMusicMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("cancel_volume_application", new ALambdaS893S0100000_9(creationData, 975));
    }

    public static void LIZLLL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("confirm_volume_application", new ALambdaS893S0100000_9(creationData, 976));
    }

    public static void LJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("volume_application_notification", new ALambdaS893S0100000_9(creationData, 977));
    }

    public static String LIZ(CreationData creationData, String str, String str2, String str3) {
        SlideGenericTemplateModel slideGenericTemplateModel;
        String strLJJLIIIJLJLI;
        String textStruct;
        String str4;
        FlashMobInfoStruct flashMobInfoStruct;
        InfiniEditEffectData editPageEffectData;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (!C0TRM.LJIJI()) {
            return "";
        }
        try {
            JsonObject jsonObject = new JsonObject();
            if (StringExtKt.isNotNullOrEmpty(str)) {
                C21074087h.LIZ.getClass();
                jsonObject.addProperty("bach_result", C21074087h.LIZIZ(str));
            }
            if (StringExtKt.isNotNullOrEmpty(str2)) {
                jsonObject.addProperty("cloud_result", str2);
            }
            if (StringExtKt.isNotNullOrEmpty(str3)) {
                jsonObject.addProperty("cloud_creation", str3);
            }
            boolean z = true;
            if (!ABManager.getInstance().getBooleanValue(true, "music_request_with_recommend_extra", 31744, true)) {
                return FormatExtensionKtKt.toJSONString(jsonObject);
            }
            String strLJJZZIII = CreationReviewerExtKt.LJJZZIII(creationData);
            String strLJJJJJL = CreationReviewerExtKt.LJJJJJL(creationData);
            if (StringExtKt.isNotNullOrEmpty(strLJJZZIII)) {
                if (StringExtKt.isNotNullOrEmpty(strLJJJJJL)) {
                    strLJJZZIII = strLJJZZIII + ',' + strLJJJJJL;
                }
            } else {
                strLJJZZIII = strLJJJJJL;
            }
            if (StringExtKt.isNotNullOrEmpty(strLJJZZIII)) {
                jsonObject.addProperty("prop_list", strLJJZZIII);
            }
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
            if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null) {
                slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel();
            } else {
                slideGenericTemplateModel = null;
            }
            if (slideGenericTemplateModel == null || !slideGenericTemplateModel.getUseGenericTemplate()) {
                z = false;
            }
            if (z) {
                if (slideGenericTemplateModel == null || (strLJJLIIIJLJLI = slideGenericTemplateModel.getTemplateId()) == null) {
                    strLJJLIIIJLJLI = "";
                }
            } else {
                strLJJLIIIJLJLI = CreationReviewerExtKt.LJJLIIIJLJLI(creationData);
            }
            if (StringExtKt.isNotNullOrEmpty(strLJJLIIIJLJLI)) {
                jsonObject.addProperty("mv_id", strLJJLIIIJLJLI);
            }
            String strLJJL = CreationReviewerExtKt.LJJL(creationData);
            if (StringExtKt.isNotNullOrEmpty(strLJJL)) {
                jsonObject.addProperty("sticker_ids", strLJJL);
            }
            String first = CreationReviewerExtKt.LJIJ(creationData).getFirst();
            if (StringExtKt.isNotNullOrEmpty(first)) {
                jsonObject.addProperty("filter_ids", first);
            }
            InteractStickerStruct flashMobStickerStruct = creationData.getEditorData().getProjectStickerData().getFlashMobStickerStruct();
            if (flashMobStickerStruct == null || (textStruct = flashMobStickerStruct.getTextStruct()) == null) {
                textStruct = "";
            }
            if (StringExtKt.isNotNullOrEmpty(textStruct)) {
                jsonObject.addProperty("flash_sticker_text", textStruct);
            }
            C711530Roq mediaCount = creationData.getEditorData().getMediaCount();
            jsonObject.addProperty("pic_cnt", Integer.valueOf(mediaCount.LIZIZ));
            jsonObject.addProperty("video_cnt", Integer.valueOf(mediaCount.LIZ));
            jsonObject.addProperty("shoot_way", creationData.getEditReportModel().getShootWay());
            jsonObject.addProperty("content_source", CreationReviewerExtKt.LJJIJLIJ(creationData));
            jsonObject.addProperty("content_type", CreationReviewerExtKt.LJJIL(creationData));
            jsonObject.addProperty("mix_type", CreationReviewerExtKt.LJJLIIIJJI(creationData));
            jsonObject.addProperty("music_id", creationData.getEditorData().getAudioData().getMusicId());
            InteractStickerStruct flashMobStickerStruct2 = creationData.getEditorData().getProjectStickerData().getFlashMobStickerStruct();
            if (flashMobStickerStruct2 == null || (flashMobInfoStruct = flashMobStickerStruct2.flashMobInfo) == null || (str4 = flashMobInfoStruct.id) == null) {
                str4 = "";
            }
            jsonObject.addProperty("flash_mob_id", str4);
            jsonObject.addProperty("video_cnt", Integer.valueOf(creationData.getEditorData().getMediaCount().LIZ));
            jsonObject.addProperty("pic_cnt", Integer.valueOf(creationData.getEditorData().getMediaCount().LIZIZ));
            jsonObject.addProperty("material_info", creationData.getEditReportModel().getMaterialInfo());
            jsonObject.addProperty("follow_item_id", creationData.getEditReportModel().getFollowItemId());
            return FormatExtensionKtKt.toJSONString(jsonObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.mu.edi.inf162", "grec2expwlocfea", "java/lang/Exception", ProfileManager.VERSION);
            C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            ToolsLogUtil.e(c432510Gqs, String.valueOf(Unit.INSTANCE));
            return "";
        }
    }
}
