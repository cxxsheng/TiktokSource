package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.GlobalProxyLancet;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes40.dex */
public final class ContentInfo extends CommonInfo {

    @SerializedName("animation_time")
    public final int animationTime;

    @SerializedName("bg_color")
    public final String bgColor;

    public final Object[] LIZ() {
        return new Object[]{this.bgColor, Integer.valueOf(this.animationTime)};
    }

    public final ContentInfo copy(String bgColor, int i) {
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        return new ContentInfo(bgColor, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ContentInfo) {
            return CheckNpe.checkEqual(((ContentInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ContentInfo:%s,%s", LIZ());
    }

    public final int getAnimationTime() {
        return this.animationTime;
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public ContentInfo() {
        this("", 100);
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.model.CommonInfo
    public int getFontColor() {
        String strM851getFontColor = m851getFontColor();
        if (StringsKt__StringsKt.isBlank(strM851getFontColor)) {
            strM851getFontColor = "#271F21";
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strM851getFontColor);
    }

    public ContentInfo(String bgColor, int i) {
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        this.bgColor = bgColor;
        this.animationTime = i;
    }
}
