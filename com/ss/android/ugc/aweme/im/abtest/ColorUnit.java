package com.ss.android.ugc.aweme.im.abtest;

import X.C1728540uyP;
import android.app.Activity;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ColorUnit {

    @SerializedName("color_dark")
    public final String colorDark;

    @SerializedName("color_light")
    public final String colorLight;

    @SerializedName("color_name")
    public final String colorName;

    @SerializedName("color_type")
    public final Integer colorType = 0;

    public final String getColorDark() {
        return this.colorDark;
    }

    public final String getColorLight() {
        return this.colorLight;
    }

    public final String getColorName() {
        return this.colorName;
    }

    public final Integer getColorType() {
        return this.colorType;
    }

    private final Resources getResource() {
        if (C1728540uyP.LIZ() != null) {
            Activity activityLIZ = C1728540uyP.LIZ();
            Intrinsics.checkNotNull(activityLIZ);
            Resources resources = activityLIZ.getResources();
            Intrinsics.checkNotNull(resources);
            return resources;
        }
        Resources resources2 = ApplicationUtil.INSTANCE.getApplication().getResources();
        Intrinsics.checkNotNull(resources2);
        return resources2;
    }

    public final String rgba() throws Resources.NotFoundException {
        int iIntValue;
        Integer num = this.colorType;
        if (num != null && num.intValue() == 0) {
            Map<String, Integer> map = SettingsOneCardConfig.LIZ;
            Integer num2 = SettingsOneCardConfig.LIZ.get(this.colorName);
            Resources resource = getResource();
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 0;
            }
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resource, iIntValue);
            if (iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor == 0) {
                return "#00000000";
            }
            return argb2rgba(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        }
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            String str = this.colorDark;
            if (str != null) {
                return str;
            }
            return "";
        }
        String str2 = this.colorLight;
        if (str2 != null) {
            return str2;
        }
        return "";
    }

    private final String argb2rgba(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        String hexString = Integer.toHexString((i >>> 24) | (i << 8));
        Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String upperCase = hexString.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        sb.append(upperCase);
        return StringBuilderCache.release(sb);
    }
}
