package com.larus.business.markdown.api.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class TableConfig {
    public final Integer bottomRoundCornerRadius;
    public final Integer cellHorizontalPadding;
    public final Integer cellMaxWidth;
    public final Integer cellVerticalPadding;
    public final boolean enableCopyButton;
    public final boolean enableFullScreenButton;
    public final boolean enableTableTitle;
    public final boolean enableTableWidthMatchParent;
    public final Integer tableBorderColor;
    public final Integer tableBorderWidth;
    public final Integer tableHeaderRowBackgroundColor;
    public final Integer tableOddRowBackgroundColor;
    public final Integer tableTextColor;
    public final Float tableTextSize;
    public final String tableTitle;
    public final Integer tableTitleSize;
    public final Integer tableWidth;
    public final TitleStyle titleStyle;
    public final Integer topRoundCornerRadius;

    public final TableConfig copy(boolean z, Float f, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, String tableTitle, Integer num10, boolean z2, boolean z3, boolean z4, TitleStyle titleStyle, Integer num11, Integer num12) {
        Intrinsics.checkNotNullParameter(tableTitle, "tableTitle");
        Intrinsics.checkNotNullParameter(titleStyle, "titleStyle");
        return new TableConfig(z, f, num, num2, num3, num4, num5, num6, num7, num8, num9, tableTitle, num10, z2, z3, z4, titleStyle, num11, num12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TableConfig)) {
            return false;
        }
        TableConfig tableConfig = (TableConfig) obj;
        return this.enableTableTitle == tableConfig.enableTableTitle && Intrinsics.areEqual((Object) this.tableTextSize, (Object) tableConfig.tableTextSize) && Intrinsics.areEqual(this.tableBorderWidth, tableConfig.tableBorderWidth) && Intrinsics.areEqual(this.tableBorderColor, tableConfig.tableBorderColor) && Intrinsics.areEqual(this.tableTextColor, tableConfig.tableTextColor) && Intrinsics.areEqual(this.bottomRoundCornerRadius, tableConfig.bottomRoundCornerRadius) && Intrinsics.areEqual(this.topRoundCornerRadius, tableConfig.topRoundCornerRadius) && Intrinsics.areEqual(this.tableWidth, tableConfig.tableWidth) && Intrinsics.areEqual(this.cellMaxWidth, tableConfig.cellMaxWidth) && Intrinsics.areEqual(this.cellVerticalPadding, tableConfig.cellVerticalPadding) && Intrinsics.areEqual(this.cellHorizontalPadding, tableConfig.cellHorizontalPadding) && Intrinsics.areEqual(this.tableTitle, tableConfig.tableTitle) && Intrinsics.areEqual(this.tableTitleSize, tableConfig.tableTitleSize) && this.enableCopyButton == tableConfig.enableCopyButton && this.enableFullScreenButton == tableConfig.enableFullScreenButton && this.enableTableWidthMatchParent == tableConfig.enableTableWidthMatchParent && this.titleStyle == tableConfig.titleStyle && Intrinsics.areEqual(this.tableOddRowBackgroundColor, tableConfig.tableOddRowBackgroundColor) && Intrinsics.areEqual(this.tableHeaderRowBackgroundColor, tableConfig.tableHeaderRowBackgroundColor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v37, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v39, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v62 */
    /* JADX WARN: Type inference failed for: r0v63 */
    public int hashCode() {
        boolean z = this.enableTableTitle;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        Float f = this.tableTextSize;
        int iHashCode = (i + (f == null ? 0 : f.hashCode())) * 31;
        Integer num = this.tableBorderWidth;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.tableBorderColor;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.tableTextColor;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.bottomRoundCornerRadius;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.topRoundCornerRadius;
        int iHashCode6 = (iHashCode5 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.tableWidth;
        int iHashCode7 = (iHashCode6 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.cellMaxWidth;
        int iHashCode8 = (iHashCode7 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.cellVerticalPadding;
        int iHashCode9 = (iHashCode8 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.cellHorizontalPadding;
        int iHashCode10 = (((iHashCode9 + (num9 == null ? 0 : num9.hashCode())) * 31) + this.tableTitle.hashCode()) * 31;
        Integer num10 = this.tableTitleSize;
        int iHashCode11 = (iHashCode10 + (num10 == null ? 0 : num10.hashCode())) * 31;
        ?? r02 = this.enableCopyButton;
        int i2 = r02;
        if (r02 != 0) {
            i2 = 1;
        }
        int i3 = (iHashCode11 + i2) * 31;
        ?? r03 = this.enableFullScreenButton;
        int i4 = r03;
        if (r03 != 0) {
            i4 = 1;
        }
        int iHashCode12 = (((((i3 + i4) * 31) + (this.enableTableWidthMatchParent ? 1 : 0)) * 31) + this.titleStyle.hashCode()) * 31;
        Integer num11 = this.tableOddRowBackgroundColor;
        int iHashCode13 = (iHashCode12 + (num11 == null ? 0 : num11.hashCode())) * 31;
        Integer num12 = this.tableHeaderRowBackgroundColor;
        return iHashCode13 + (num12 != null ? num12.hashCode() : 0);
    }

    public String toString() {
        return "TableConfig(enableTableTitle=" + this.enableTableTitle + ", tableTextSize=" + this.tableTextSize + ", tableBorderWidth=" + this.tableBorderWidth + ", tableBorderColor=" + this.tableBorderColor + ", tableTextColor=" + this.tableTextColor + ", bottomRoundCornerRadius=" + this.bottomRoundCornerRadius + ", topRoundCornerRadius=" + this.topRoundCornerRadius + ", tableWidth=" + this.tableWidth + ", cellMaxWidth=" + this.cellMaxWidth + ", cellVerticalPadding=" + this.cellVerticalPadding + ", cellHorizontalPadding=" + this.cellHorizontalPadding + ", tableTitle=" + this.tableTitle + ", tableTitleSize=" + this.tableTitleSize + ", enableCopyButton=" + this.enableCopyButton + ", enableFullScreenButton=" + this.enableFullScreenButton + ", enableTableWidthMatchParent=" + this.enableTableWidthMatchParent + ", titleStyle=" + this.titleStyle + ", tableOddRowBackgroundColor=" + this.tableOddRowBackgroundColor + ", tableHeaderRowBackgroundColor=" + this.tableHeaderRowBackgroundColor + ')';
    }

    public final Integer getBottomRoundCornerRadius() {
        return this.bottomRoundCornerRadius;
    }

    public final Integer getCellHorizontalPadding() {
        return this.cellHorizontalPadding;
    }

    public final Integer getCellMaxWidth() {
        return this.cellMaxWidth;
    }

    public final Integer getCellVerticalPadding() {
        return this.cellVerticalPadding;
    }

    public final boolean getEnableCopyButton() {
        return this.enableCopyButton;
    }

    public final boolean getEnableFullScreenButton() {
        return this.enableFullScreenButton;
    }

    public final boolean getEnableTableTitle() {
        return this.enableTableTitle;
    }

    public final boolean getEnableTableWidthMatchParent() {
        return this.enableTableWidthMatchParent;
    }

    public final Integer getTableBorderColor() {
        return this.tableBorderColor;
    }

    public final Integer getTableBorderWidth() {
        return this.tableBorderWidth;
    }

    public final Integer getTableHeaderRowBackgroundColor() {
        return this.tableHeaderRowBackgroundColor;
    }

    public final Integer getTableOddRowBackgroundColor() {
        return this.tableOddRowBackgroundColor;
    }

    public final Integer getTableTextColor() {
        return this.tableTextColor;
    }

    public final Float getTableTextSize() {
        return this.tableTextSize;
    }

    public final String getTableTitle() {
        return this.tableTitle;
    }

    public final Integer getTableTitleSize() {
        return this.tableTitleSize;
    }

    public final Integer getTableWidth() {
        return this.tableWidth;
    }

    public final TitleStyle getTitleStyle() {
        return this.titleStyle;
    }

    public final Integer getTopRoundCornerRadius() {
        return this.topRoundCornerRadius;
    }

    public TableConfig() {
        this(false, null, null, null, null, null, null, null, null, null, null, "", null, false, false, true, TitleStyle.LARGE, null, null);
    }

    public TableConfig(boolean z, Float f, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, String tableTitle, Integer num10, boolean z2, boolean z3, boolean z4, TitleStyle titleStyle, Integer num11, Integer num12) {
        Intrinsics.checkNotNullParameter(tableTitle, "tableTitle");
        Intrinsics.checkNotNullParameter(titleStyle, "titleStyle");
        this.enableTableTitle = z;
        this.tableTextSize = f;
        this.tableBorderWidth = num;
        this.tableBorderColor = num2;
        this.tableTextColor = num3;
        this.bottomRoundCornerRadius = num4;
        this.topRoundCornerRadius = num5;
        this.tableWidth = num6;
        this.cellMaxWidth = num7;
        this.cellVerticalPadding = num8;
        this.cellHorizontalPadding = num9;
        this.tableTitle = tableTitle;
        this.tableTitleSize = num10;
        this.enableCopyButton = z2;
        this.enableFullScreenButton = z3;
        this.enableTableWidthMatchParent = z4;
        this.titleStyle = titleStyle;
        this.tableOddRowBackgroundColor = num11;
        this.tableHeaderRowBackgroundColor = num12;
    }
}
