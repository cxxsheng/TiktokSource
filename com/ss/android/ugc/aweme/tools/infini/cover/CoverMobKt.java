package com.ss.android.ugc.aweme.tools.infini.cover;

import X.C2268221DjV;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.List;
import kotlin.jvm.internal.ALambdaS87S0110000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class CoverMobKt {
    public static final String LIZIZ(CreationData creationData) {
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        String templateId;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackDataLIZLLL = CoverExtKt.LIZLLL(creationData);
        if (infiniPackDataLIZLLL == null || (editPageEffectData = infiniPackDataLIZLLL.getEditPageEffectData()) == null || (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) == null || (templateId = slideGenericTemplateModel.getTemplateId()) == null) {
            return "";
        }
        return templateId;
    }

    public static final boolean LJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!StringExtKt.isNotNullOrEmpty(LIZIZ(creationData)) && !LIZJ(creationData)) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ(CreationData creationData) {
        InfiniPackStickerData stickerData;
        InfoStickerModel infoStickerModel;
        List<StickerItemModel> list;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackDataLIZLLL = CoverExtKt.LIZLLL(creationData);
        if (infiniPackDataLIZLLL != null && (stickerData = infiniPackDataLIZLLL.getStickerData()) != null && (infoStickerModel = stickerData.getInfoStickerModel()) != null && (list = infoStickerModel.stickers) != null) {
            for (StickerItemModel stickerItemModel : list) {
                if (stickerItemModel != null) {
                    if (stickerItemModel.isTextSticker()) {
                        return true;
                    }
                    if (stickerItemModel.isTextTemplateSticker() && !((TextTemplateStickerModel) GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), stickerItemModel.extra, TextTemplateStickerModel.class)).getInPixelTemplate()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final EventMapBuilder LIZLLL(CreationData creationData) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_way", creationData.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("content_type", CreationReviewerExtKt.LJJIL(creationData));
        eventMapBuilderNewBuilder.appendParam("is_note", CreationReviewerExtKt.LLLZ(creationData) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("content_source", creationData.getEditReportModel().getContentSource());
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
        eventMapBuilderNewBuilder.appendParam("is_multi_content", MobUtilsKt.LJJJJZ(creationData));
        return eventMapBuilderNewBuilder;
    }

    public static final void LIZ(CreationData creationData, boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("click_set_cover", new ALambdaS87S0110000_17(creationData, z, 14));
    }
}
