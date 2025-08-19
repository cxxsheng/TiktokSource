package com.ss.android.ugc.aweme.task.tribute.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class PayTributePendantConfig {

    @SerializedName("border_color")
    public final String borderColor;

    @SerializedName("border_width")
    public final double borderWidth;

    @SerializedName("exit_duration")
    public final int exitDuration;

    @SerializedName("full_display_duration")
    public final int fullDisplayDuration;

    @SerializedName("has_border")
    public final boolean hasBorder;

    @SerializedName("icon_size")
    public final String iconSize;

    @SerializedName("need_login_guide")
    public final boolean needLoginGuide;

    @SerializedName("pendant_rules")
    public final Map<String, List<String>> pendantRules;

    @SerializedName("pendant_size")
    public final String pendantSize;

    @SerializedName("pendant_style")
    public final String pendantStyle;

    @SerializedName("position")
    public final Position position;

    @SerializedName("process_bar_background_color")
    public final String processBarBackgroundColor;

    @SerializedName("process_bar_color")
    public final String processBarColor;

    @SerializedName("process_bar_enable")
    public final boolean processBarEnable;

    @SerializedName("scenes")
    public final List<String> scenes;

    @SerializedName("state_contents")
    public final Map<String, PayTributeStateContent> stateContents;

    @SerializedName("tab_bg")
    public final List<String> tabBg;

    @SerializedName("text_color")
    public final String textColor;

    @SerializedName("tip_conf")
    public final PayTributeTipConf tipConf;

    public final PayTributePendantConfig copy(List<String> list, Map<String, ? extends List<String>> map, String str, Position position, String str2, String str3, List<String> list2, boolean z, String str4, double d, boolean z2, String str5, String str6, String str7, Map<String, PayTributeStateContent> map2, boolean z3, int i, int i2, PayTributeTipConf payTributeTipConf) {
        return new PayTributePendantConfig(list, map, str, position, str2, str3, list2, z, str4, d, z2, str5, str6, str7, map2, z3, i, i2, payTributeTipConf);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PayTributePendantConfig)) {
            return false;
        }
        PayTributePendantConfig payTributePendantConfig = (PayTributePendantConfig) obj;
        return Intrinsics.areEqual(this.scenes, payTributePendantConfig.scenes) && Intrinsics.areEqual(this.pendantRules, payTributePendantConfig.pendantRules) && Intrinsics.areEqual(this.pendantStyle, payTributePendantConfig.pendantStyle) && Intrinsics.areEqual(this.position, payTributePendantConfig.position) && Intrinsics.areEqual(this.pendantSize, payTributePendantConfig.pendantSize) && Intrinsics.areEqual(this.iconSize, payTributePendantConfig.iconSize) && Intrinsics.areEqual(this.tabBg, payTributePendantConfig.tabBg) && this.hasBorder == payTributePendantConfig.hasBorder && Intrinsics.areEqual(this.borderColor, payTributePendantConfig.borderColor) && Double.compare(this.borderWidth, payTributePendantConfig.borderWidth) == 0 && this.processBarEnable == payTributePendantConfig.processBarEnable && Intrinsics.areEqual(this.processBarColor, payTributePendantConfig.processBarColor) && Intrinsics.areEqual(this.processBarBackgroundColor, payTributePendantConfig.processBarBackgroundColor) && Intrinsics.areEqual(this.textColor, payTributePendantConfig.textColor) && Intrinsics.areEqual(this.stateContents, payTributePendantConfig.stateContents) && this.needLoginGuide == payTributePendantConfig.needLoginGuide && this.fullDisplayDuration == payTributePendantConfig.fullDisplayDuration && this.exitDuration == payTributePendantConfig.exitDuration && Intrinsics.areEqual(this.tipConf, payTributePendantConfig.tipConf);
    }

    public int hashCode() {
        List<String> list = this.scenes;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Map<String, List<String>> map = this.pendantRules;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.pendantStyle;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Position position = this.position;
        int iHashCode4 = (iHashCode3 + (position == null ? 0 : position.hashCode())) * 31;
        String str2 = this.pendantSize;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.iconSize;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list2 = this.tabBg;
        int iHashCode7 = (((iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31) + (this.hasBorder ? 1231 : 1237)) * 31;
        String str4 = this.borderColor;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.borderWidth);
        int i = (((iHashCode8 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + (this.processBarEnable ? 1231 : 1237)) * 31;
        String str5 = this.processBarColor;
        int iHashCode9 = (i + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.processBarBackgroundColor;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.textColor;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Map<String, PayTributeStateContent> map2 = this.stateContents;
        int iHashCode12 = (((((((iHashCode11 + (map2 == null ? 0 : map2.hashCode())) * 31) + (this.needLoginGuide ? 1231 : 1237)) * 31) + this.fullDisplayDuration) * 31) + this.exitDuration) * 31;
        PayTributeTipConf payTributeTipConf = this.tipConf;
        return iHashCode12 + (payTributeTipConf != null ? payTributeTipConf.hashCode() : 0);
    }

    public String toString() {
        return "PayTributePendantConfig(scenes=" + this.scenes + ", pendantRules=" + this.pendantRules + ", pendantStyle=" + this.pendantStyle + ", position=" + this.position + ", pendantSize=" + this.pendantSize + ", iconSize=" + this.iconSize + ", tabBg=" + this.tabBg + ", hasBorder=" + this.hasBorder + ", borderColor=" + this.borderColor + ", borderWidth=" + this.borderWidth + ", processBarEnable=" + this.processBarEnable + ", processBarColor=" + this.processBarColor + ", processBarBackgroundColor=" + this.processBarBackgroundColor + ", textColor=" + this.textColor + ", stateContents=" + this.stateContents + ", needLoginGuide=" + this.needLoginGuide + ", fullDisplayDuration=" + this.fullDisplayDuration + ", exitDuration=" + this.exitDuration + ", tipConf=" + this.tipConf + ')';
    }

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final double getBorderWidth() {
        return this.borderWidth;
    }

    public final int getExitDuration() {
        return this.exitDuration;
    }

    public final int getFullDisplayDuration() {
        return this.fullDisplayDuration;
    }

    public final boolean getHasBorder() {
        return this.hasBorder;
    }

    public final String getIconSize() {
        return this.iconSize;
    }

    public final boolean getNeedLoginGuide() {
        return this.needLoginGuide;
    }

    public final Map<String, List<String>> getPendantRules() {
        return this.pendantRules;
    }

    public final String getPendantSize() {
        return this.pendantSize;
    }

    public final String getPendantStyle() {
        return this.pendantStyle;
    }

    public final Position getPosition() {
        return this.position;
    }

    public final String getProcessBarBackgroundColor() {
        return this.processBarBackgroundColor;
    }

    public final String getProcessBarColor() {
        return this.processBarColor;
    }

    public final boolean getProcessBarEnable() {
        return this.processBarEnable;
    }

    public final List<String> getScenes() {
        return this.scenes;
    }

    public final Map<String, PayTributeStateContent> getStateContents() {
        return this.stateContents;
    }

    public final List<String> getTabBg() {
        return this.tabBg;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final PayTributeTipConf getTipConf() {
        return this.tipConf;
    }

    public PayTributePendantConfig() {
        this(null, null, null, null, null, null, null, false, null, 0.0d, false, null, null, null, null, false, 0, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PayTributePendantConfig(List<String> list, Map<String, ? extends List<String>> map, String str, Position position, String str2, String str3, List<String> list2, boolean z, String str4, double d, boolean z2, String str5, String str6, String str7, Map<String, PayTributeStateContent> map2, boolean z3, int i, int i2, PayTributeTipConf payTributeTipConf) {
        this.scenes = list;
        this.pendantRules = map;
        this.pendantStyle = str;
        this.position = position;
        this.pendantSize = str2;
        this.iconSize = str3;
        this.tabBg = list2;
        this.hasBorder = z;
        this.borderColor = str4;
        this.borderWidth = d;
        this.processBarEnable = z2;
        this.processBarColor = str5;
        this.processBarBackgroundColor = str6;
        this.textColor = str7;
        this.stateContents = map2;
        this.needLoginGuide = z3;
        this.fullDisplayDuration = i;
        this.exitDuration = i2;
        this.tipConf = payTributeTipConf;
    }
}
