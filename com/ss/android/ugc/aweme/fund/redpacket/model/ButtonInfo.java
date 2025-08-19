package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.GlobalProxyLancet;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes40.dex */
public final class ButtonInfo extends CommonInfo {

    @SerializedName("bg_color")
    public final String bgColor;

    @SerializedName("text")
    public final String buttonText;

    @SerializedName("corner_radius")
    public final int radius;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.radius), this.bgColor, this.buttonText};
    }

    public final ButtonInfo copy(int i, String bgColor, String buttonText) {
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        return new ButtonInfo(i, bgColor, buttonText);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ButtonInfo) {
            return CheckNpe.checkEqual(((ButtonInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ButtonInfo:%s,%s,%s", LIZ());
    }

    /* renamed from: getBgColor, reason: collision with other method in class */
    public final String m850getBgColor() {
        return this.bgColor;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final int getRadius() {
        return this.radius;
    }

    public ButtonInfo() {
        this(22, "", "");
    }

    public final int getBgColor() {
        String str = this.bgColor;
        if (StringsKt__StringsKt.isBlank(str)) {
            str = "#ff376b";
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.model.CommonInfo
    public int getFontColor() {
        String strM851getFontColor = m851getFontColor();
        if (StringsKt__StringsKt.isBlank(strM851getFontColor)) {
            strM851getFontColor = "#FFFFFF";
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strM851getFontColor);
    }

    public ButtonInfo(int i, String bgColor, String buttonText) {
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        this.radius = i;
        this.bgColor = bgColor;
        this.buttonText = buttonText;
    }
}
