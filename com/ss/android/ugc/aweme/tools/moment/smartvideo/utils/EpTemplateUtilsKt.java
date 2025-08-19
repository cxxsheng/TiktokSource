package com.ss.android.ugc.aweme.tools.moment.smartvideo.utils;

import X.C02AC;
import X.C424470Gdu;
import X.C434170GtY;
import cn.everphoto.model.EpTemplate;
import cn.everphoto.model.MergedTemplateItem;
import cn.everphoto.model.TemplateResponseItem;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class EpTemplateUtilsKt {
    public static final boolean LIZ(EpTemplate epTemplate) {
        MergedTemplateItem mergedTemplateItem;
        TemplateResponseItem cutSameInfo;
        boolean z;
        boolean z2;
        if (epTemplate != null && (mergedTemplateItem = epTemplate.getMergedTemplateItem()) != null && (cutSameInfo = mergedTemplateItem.getCutSameInfo()) != null) {
            if (cutSameInfo.isNLETemplateUrlEmpty()) {
                CreativeMonitorExperiment.LJII("nle_template_url_empty", new ALambdaS902S0100000_18(cutSameInfo, 917));
            }
            if (C424470Gdu.LIZ()) {
                return true;
            }
            if (cutSameInfo.getNleTemplateUrl().length() > 0 && !Intrinsics.areEqual(cutSameInfo.getNleTemplateUrl(), "not_set") && cutSameInfo.getNleTemplateMd5().length() > 0 && !Intrinsics.areEqual(cutSameInfo.getNleTemplateMd5(), "not_set")) {
                z = true;
            } else {
                z = false;
            }
            String templateVersion = cutSameInfo.getTemplateVersion();
            if (templateVersion.length() <= 0) {
                templateVersion = "1.0.0";
            }
            String stringValue = ABManager.getInstance().getStringValue(true, "smart_video_version_threshold_for_nle_template", 31744, "40.0.0");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getValue(...)");
            if (C02AC.LIZ(templateVersion, stringValue) > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (C434170GtY.LIZ() && z && z2) {
                return true;
            }
        }
        return false;
    }
}
