package com.ss.android.ugc.aweme.discover.model.commodity.select;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class RenderLine implements Serializable, Parcelable {
    public static final CREATOR CREATOR = new CREATOR();
    public transient String a;
    public transient String b;

    @SerializedName("bg_end_color")
    public String bgEndColor;

    @SerializedName("bg_start_color")
    public String bgStartColor;

    @SerializedName("bottom_padding")
    public int bottomPadding;

    @SerializedName("enable_ceiling")
    public boolean enableCeiling;

    @SerializedName("enable_center_alignment")
    public boolean enableCenterAlignment;

    @SerializedName("enable_scroll")
    public boolean enableScroll;

    @SerializedName("enable_show")
    public Boolean enableShow;

    @SerializedName("font_size")
    public Integer fontSize;

    @SerializedName("height")
    public int height;

    @SerializedName("inner_width_margin")
    public Integer innerWidthMargin;

    @SerializedName("item_gap")
    public int itemGap;

    @SerializedName("left_padding")
    public int leftPadding;

    @SerializedName("mini_space")
    public int miniSpace;

    @SerializedName("query_id")
    public String queryId;

    @SerializedName("render")
    public List<RenderItem> renderItemList;

    @SerializedName("right_padding")
    public int rightPadding;

    @SerializedName("top_corner_radius")
    public Integer topCornerRadius;

    @SerializedName("top_padding")
    public int topPadding;

    @SerializedName("component_width_strategy")
    public String widthStrategy;

    @SerializedName("without_quick_filter")
    public boolean withoutQuickFilter;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getBgEndColor() {
        return this.bgEndColor;
    }

    public final String getBgStartColor() {
        return this.bgStartColor;
    }

    public final int getBottomPadding() {
        return this.bottomPadding;
    }

    public final boolean getEnableCeiling() {
        return this.enableCeiling;
    }

    public final boolean getEnableCenterAlignment() {
        return this.enableCenterAlignment;
    }

    public final boolean getEnableScroll() {
        return this.enableScroll;
    }

    public final Boolean getEnableShow() {
        return this.enableShow;
    }

    public final Integer getFontSize() {
        return this.fontSize;
    }

    public final String getGroupId() {
        return this.b;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getImprId() {
        return this.a;
    }

    public final Integer getInnerWidthMargin() {
        return this.innerWidthMargin;
    }

    public final int getItemGap() {
        return this.itemGap;
    }

    public final int getLeftPadding() {
        return this.leftPadding;
    }

    public final int getMiniSpace() {
        return this.miniSpace;
    }

    public final String getQueryId() {
        return this.queryId;
    }

    public final List<RenderItem> getRenderItemList() {
        return this.renderItemList;
    }

    public final int getRightPadding() {
        return this.rightPadding;
    }

    public final Integer getTopCornerRadius() {
        return this.topCornerRadius;
    }

    public final int getTopPadding() {
        return this.topPadding;
    }

    public final String getWidthStrategy() {
        return this.widthStrategy;
    }

    public final boolean getWithoutQuickFilter() {
        return this.withoutQuickFilter;
    }

    public RenderLine() {
        this.miniSpace = -1;
        this.itemGap = -1;
        this.widthStrategy = "fromServer";
    }

    public final RenderLine deepCopyParcel() {
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
        try {
            writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            CREATOR.getClass();
            return new RenderLine(parcelObtain);
        } finally {
            parcelObtain.recycle();
        }
    }

    public static final class CREATOR implements Parcelable.Creator<RenderLine> {
        @Override // android.os.Parcelable.Creator
        public final RenderLine[] newArray(int i) {
            return new RenderLine[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RenderLine createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RenderLine(parcel);
        }
    }

    public final void setBgEndColor(String str) {
        this.bgEndColor = str;
    }

    public final void setBgStartColor(String str) {
        this.bgStartColor = str;
    }

    public final void setBottomPadding(int i) {
        this.bottomPadding = i;
    }

    public final void setEnableCeiling(boolean z) {
        this.enableCeiling = z;
    }

    public final void setEnableCenterAlignment(boolean z) {
        this.enableCenterAlignment = z;
    }

    public final void setEnableScroll(boolean z) {
        this.enableScroll = z;
    }

    public final void setEnableShow(Boolean bool) {
        this.enableShow = bool;
    }

    public final void setFontSize(Integer num) {
        this.fontSize = num;
    }

    public final void setGroupId(String str) {
        this.b = str;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setImprId(String str) {
        this.a = str;
    }

    public final void setInnerWidthMargin(Integer num) {
        this.innerWidthMargin = num;
    }

    public final void setItemGap(int i) {
        this.itemGap = i;
    }

    public final void setLeftPadding(int i) {
        this.leftPadding = i;
    }

    public final void setMiniSpace(int i) {
        this.miniSpace = i;
    }

    public final void setQueryId(String str) {
        this.queryId = str;
    }

    public final void setRenderItemList(List<RenderItem> list) {
        this.renderItemList = list;
    }

    public final void setRightPadding(int i) {
        this.rightPadding = i;
    }

    public final void setTopCornerRadius(Integer num) {
        this.topCornerRadius = num;
    }

    public final void setTopPadding(int i) {
        this.topPadding = i;
    }

    public final void setWidthStrategy(String str) {
        this.widthStrategy = str;
    }

    public final void setWithoutQuickFilter(boolean z) {
        this.withoutQuickFilter = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RenderLine(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        Boolean bool;
        Integer num;
        Integer num2;
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.enableScroll = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.enableCeiling = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.enableCenterAlignment = z3;
        Object value = parcel.readValue(Boolean.TYPE.getClassLoader());
        if (value instanceof Boolean) {
            bool = (Boolean) value;
        } else {
            bool = null;
        }
        this.enableShow = bool;
        this.height = parcel.readInt();
        this.leftPadding = parcel.readInt();
        this.rightPadding = parcel.readInt();
        this.topPadding = parcel.readInt();
        this.bottomPadding = parcel.readInt();
        Class cls = Integer.TYPE;
        Object value2 = parcel.readValue(cls.getClassLoader());
        if (value2 instanceof Integer) {
            num = (Integer) value2;
        } else {
            num = null;
        }
        this.fontSize = num;
        Object value3 = parcel.readValue(cls.getClassLoader());
        if (value3 instanceof Integer) {
            num2 = (Integer) value3;
        } else {
            num2 = null;
        }
        this.innerWidthMargin = num2;
        this.miniSpace = parcel.readInt();
        this.itemGap = parcel.readInt();
        this.renderItemList = parcel.createTypedArrayList(RenderItem.CREATOR);
        this.widthStrategy = parcel.readString();
        this.queryId = parcel.readString();
        this.bgStartColor = parcel.readString();
        this.bgEndColor = parcel.readString();
        Object value4 = parcel.readValue(cls.getClassLoader());
        this.topCornerRadius = value4 instanceof Integer ? (Integer) value4 : null;
        this.withoutQuickFilter = parcel.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeByte(this.enableScroll ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableCeiling ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableCenterAlignment ? (byte) 1 : (byte) 0);
        parcel.writeValue(this.enableShow);
        parcel.writeInt(this.height);
        parcel.writeInt(this.leftPadding);
        parcel.writeInt(this.rightPadding);
        parcel.writeInt(this.topPadding);
        parcel.writeInt(this.bottomPadding);
        parcel.writeValue(this.fontSize);
        parcel.writeValue(this.innerWidthMargin);
        parcel.writeInt(this.miniSpace);
        parcel.writeInt(this.itemGap);
        parcel.writeTypedList(this.renderItemList);
        parcel.writeString(this.widthStrategy);
        parcel.writeString(this.queryId);
        parcel.writeString(this.bgStartColor);
        parcel.writeString(this.bgEndColor);
        parcel.writeValue(this.topCornerRadius);
        parcel.writeByte(this.withoutQuickFilter ? (byte) 1 : (byte) 0);
    }
}
