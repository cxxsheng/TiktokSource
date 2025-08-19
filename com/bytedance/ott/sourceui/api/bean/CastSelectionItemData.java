package com.bytedance.ott.sourceui.api.bean;

import android.graphics.drawable.Drawable;
import com.bytedance.ott.sourceui.api.common.interfaces.OnCastClickListener;
import com.bytedance.ott.sourceui.api.live.option.suboption.OptionLabelInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes14.dex */
public final class CastSelectionItemData {
    public OnCastClickListener clickListener;
    public Drawable icon;
    public String subTitle;
    public Drawable subTitleIcon;

    /* renamed from: switch, reason: not valid java name */
    public Boolean f23switch;
    public Boolean switchStatus;
    public OptionLabelInfo tag;
    public String title;

    private Object[] getObjects() {
        return new Object[]{this.icon, this.title, this.f23switch, this.switchStatus, this.clickListener, this.subTitle, this.subTitleIcon, this.tag};
    }

    public final CastSelectionItemData copy(Drawable drawable, String str, Boolean bool, Boolean bool2, OnCastClickListener onCastClickListener, String str2, Drawable drawable2, OptionLabelInfo optionLabelInfo) {
        return new CastSelectionItemData(drawable, str, bool, bool2, onCastClickListener, str2, drawable2, optionLabelInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CastSelectionItemData) {
            return CheckNpe.checkEqual(((CastSelectionItemData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CastSelectionItemData:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final OnCastClickListener getClickListener() {
        return this.clickListener;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final Drawable getSubTitleIcon() {
        return this.subTitleIcon;
    }

    public final Boolean getSwitch() {
        return this.f23switch;
    }

    public final Boolean getSwitchStatus() {
        return this.switchStatus;
    }

    public final OptionLabelInfo getTag() {
        return this.tag;
    }

    public final String getTitle() {
        return this.title;
    }

    public CastSelectionItemData() {
        this(null, null, Boolean.FALSE, Boolean.FALSE, null, null, null, null);
    }

    public final void setClickListener(OnCastClickListener onCastClickListener) {
        this.clickListener = onCastClickListener;
    }

    public final void setIcon(Drawable drawable) {
        this.icon = drawable;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setSubTitleIcon(Drawable drawable) {
        this.subTitleIcon = drawable;
    }

    public final void setSwitch(Boolean bool) {
        this.f23switch = bool;
    }

    public final void setSwitchStatus(Boolean bool) {
        this.switchStatus = bool;
    }

    public final void setTag(OptionLabelInfo optionLabelInfo) {
        this.tag = optionLabelInfo;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public CastSelectionItemData(Drawable drawable, String str, Boolean bool, Boolean bool2, OnCastClickListener onCastClickListener, String str2, Drawable drawable2, OptionLabelInfo optionLabelInfo) {
        this.icon = drawable;
        this.title = str;
        this.f23switch = bool;
        this.switchStatus = bool2;
        this.clickListener = onCastClickListener;
        this.subTitle = str2;
        this.subTitleIcon = drawable2;
        this.tag = optionLabelInfo;
    }
}
