package com.ss.android.ugc.aweme.im.b2c.api;

import X.C1754050vdY;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class ConsultingModeGuideConfig implements Serializable {
    public final String SP_KEY_IM_ENTERPRISE_SHOW_COUNT = "sp_key_im_enterprise_show_count";
    public final String SP_KEY_IM_ENTERPRISE_SHOW_TIME = "sp_key_im_enterprise_show_time";

    @SerializedName("cancel")
    public final String cancel;

    @SerializedName("confirm")
    public final String confirm;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String description;

    @SerializedName("freq_config")
    public final GuideFrequencyConfig frequencyConfig;

    @SerializedName("hint_img_url")
    public final String hintImgUrl;

    @SerializedName("style")
    public final Integer style;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final String getCancel() {
        return this.cancel;
    }

    public final String getConfirm() {
        return this.confirm;
    }

    public final String getDescription() {
        return this.description;
    }

    public final GuideFrequencyConfig getFrequencyConfig() {
        return this.frequencyConfig;
    }

    public final String getHintImgUrl() {
        return this.hintImgUrl;
    }

    public final Integer getStyle() {
        return this.style;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getShowCountKey() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.SP_KEY_IM_ENTERPRISE_SHOW_COUNT);
        sb.append('_');
        sb.append(this.style);
        return StringBuilderCache.release(sb);
    }

    public final String getShowTimeKey() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.SP_KEY_IM_ENTERPRISE_SHOW_TIME);
        sb.append('_');
        sb.append(this.style);
        return StringBuilderCache.release(sb);
    }

    public final boolean isGuideDialog() {
        Integer num;
        Integer num2 = this.style;
        if ((num2 != null && num2.intValue() == 1) || ((num = this.style) != null && num.intValue() == 2)) {
            return true;
        }
        return false;
    }

    public final void showGuide() {
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        int i = c1754050vdYLJ.LIZ.getInt(getShowCountKey(), 0);
        C1754050vdY.LJ().LIZ.storeInt(getShowCountKey(), i + 1);
        C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
        c1754050vdYLJ2.LIZ.storeLong(getShowTimeKey(), System.currentTimeMillis());
    }

    public final boolean canShowGuide() {
        int iIntValue;
        int iIntValue2;
        Integer intervalHours;
        Integer maxShown;
        int i = C1754050vdY.LJ().LIZ.getInt(getShowCountKey(), 0);
        GuideFrequencyConfig guideFrequencyConfig = this.frequencyConfig;
        if (guideFrequencyConfig != null && (maxShown = guideFrequencyConfig.getMaxShown()) != null) {
            iIntValue = maxShown.intValue();
        } else {
            iIntValue = 0;
        }
        if (i > iIntValue) {
            return false;
        }
        long j = C1754050vdY.LJ().LIZ.getLong(getShowTimeKey(), 0L);
        if (j == 0) {
            return true;
        }
        GuideFrequencyConfig guideFrequencyConfig2 = this.frequencyConfig;
        if (guideFrequencyConfig2 != null && (intervalHours = guideFrequencyConfig2.getIntervalHours()) != null) {
            iIntValue2 = intervalHours.intValue();
        } else {
            iIntValue2 = 0;
        }
        if (j + (iIntValue2 * 60 * 60 * 1000) < System.currentTimeMillis()) {
            return false;
        }
        return true;
    }
}
