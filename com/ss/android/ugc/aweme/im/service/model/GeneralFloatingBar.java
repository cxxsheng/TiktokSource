package com.ss.android.ugc.aweme.im.service.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GeneralFloatingBar {

    @SerializedName("bar_badge")
    public String barBadge;

    @SerializedName("bar_data")
    public List<BarDataExtModel> barData;

    @SerializedName("bar_icon")
    public String barIcon;

    @SerializedName("id")
    public String barId = "";

    @SerializedName("bar_text")
    public String barText;
    public CharSequence barText2;

    @SerializedName("bar_type")
    public int barType;

    @SerializedName("btn_action")
    public String btnAction;

    @SerializedName("btn_text")
    public String btnText;
    public boolean doubleLine;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra;

    @SerializedName("mob_extra")
    public Map<String, String> mobExtra;

    @SerializedName("priority")
    public int priority;
    public Integer rightOperation;

    @SerializedName("sort_time")
    public long sortTime;

    @SerializedName("version")
    public long version;

    @Deprecated(message = "use barText2")
    public static /* synthetic */ void getBarText$annotations() {
    }

    public final String getBarBadge() {
        return this.barBadge;
    }

    public final List<BarDataExtModel> getBarData() {
        return this.barData;
    }

    public final String getBarIcon() {
        return this.barIcon;
    }

    public final String getBarId() {
        return this.barId;
    }

    public final String getBarText() {
        return this.barText;
    }

    public final CharSequence getBarText2() {
        return this.barText2;
    }

    public final int getBarType() {
        return this.barType;
    }

    public final String getBtnAction() {
        return this.btnAction;
    }

    public final String getBtnText() {
        return this.btnText;
    }

    public final boolean getDoubleLine() {
        return this.doubleLine;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final Map<String, String> getMobExtra() {
        return this.mobExtra;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final Integer getRightOperation() {
        return this.rightOperation;
    }

    public final long getSortTime() {
        return this.sortTime;
    }

    public final long getVersion() {
        return this.version;
    }

    public int hashCode() {
        return this.barId.hashCode();
    }

    public final void setBarBadge(String str) {
        this.barBadge = str;
    }

    public final void setBarData(List<BarDataExtModel> list) {
        this.barData = list;
    }

    public final void setBarIcon(String str) {
        this.barIcon = str;
    }

    public final void setBarText(String str) {
        this.barText = str;
    }

    public final void setBarText2(CharSequence charSequence) {
        this.barText2 = charSequence;
    }

    public final void setBarType(int i) {
        this.barType = i;
    }

    public final void setBtnAction(String str) {
        this.btnAction = str;
    }

    public final void setBtnText(String str) {
        this.btnText = str;
    }

    public final void setDoubleLine(boolean z) {
        this.doubleLine = z;
    }

    public final void setExtra(Map<String, String> map) {
        this.extra = map;
    }

    public final void setMobExtra(Map<String, String> map) {
        this.mobExtra = map;
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public final void setRightOperation(Integer num) {
        this.rightOperation = num;
    }

    public final void setSortTime(long j) {
        this.sortTime = j;
    }

    public final void setVersion(long j) {
        this.version = j;
    }

    public final void setBarId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.barId = str;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GeneralFloatingBar) || ((GeneralFloatingBar) obj).hashCode() != hashCode()) {
            return false;
        }
        return true;
    }
}
