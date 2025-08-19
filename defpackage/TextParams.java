package defpackage;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class TextParams implements Serializable {

    @SerializedName("autoAdaptDpiEnabled")
    public final boolean autoAdaptDpiEnabled;

    @SerializedName("bloomPath")
    public final String bloomPath;

    @SerializedName("boldValue")
    public final double boldValue;

    @SerializedName("canvas")
    public final boolean canvas;

    @SerializedName("canvasColor")
    public final List<Double> canvasColor;

    @SerializedName("canvasCustomized")
    public final boolean canvasCustomized;

    @SerializedName("canvasOffsetCustomized")
    public final List<Double> canvasOffsetCustomized;

    @SerializedName("canvasRoundCorner")
    public final boolean canvasRoundCorner;

    @SerializedName("canvasRoundRadiusScale")
    public final double canvasRoundRadiusScale;

    @SerializedName("canvasSplitPadding")
    public final double canvasSplitPadding;

    @SerializedName("canvasSplitThreshold")
    public final double canvasSplitThreshold;

    @SerializedName("canvasWHCustomized")
    public final List<Double> canvasWHCustomized;

    @SerializedName("canvasWrapped")
    public final boolean canvasWrapped;

    @SerializedName("decorationOffset")
    public final double decorationOffset;

    @SerializedName("decorationWidth")
    public final double decorationWidth;

    @SerializedName("fallbackFontPathList")
    public final List<String> fallbackFontPathList;

    @SerializedName("globalAlpha")
    public final double globalAlpha;

    @SerializedName("innerPadding")
    public final double innerPadding;

    @SerializedName("italicDegree")
    public final int italicDegree;

    @SerializedName("letterSpacing")
    public final double letterSpacing;

    @SerializedName("lineMaxWidth")
    public final double lineMaxWidth;

    @SerializedName("lineSpacing")
    public final double lineSpacing;

    @SerializedName("oneLineCutOff")
    public final boolean oneLineCutOff;

    @SerializedName("richText")
    public final RichText richText;

    @SerializedName("selectedColor")
    public final List<Double> selectedColor;

    @SerializedName("shapeFlipX")
    public final boolean shapeFlipX;

    @SerializedName("shapeFlipY")
    public final boolean shapeFlipY;

    @SerializedName("shapePath")
    public final String shapePath;

    @SerializedName("typeSettingAlign")
    public final int typeSettingAlign;

    @SerializedName("typeSettingKind")
    public final int typeSettingKind;

    @SerializedName("version")
    public final String version;

    private Object[] getObjects() {
        return new Object[]{this.richText, Boolean.valueOf(this.autoAdaptDpiEnabled), this.bloomPath, Double.valueOf(this.boldValue), Boolean.valueOf(this.canvas), this.canvasColor, Boolean.valueOf(this.canvasCustomized), this.canvasOffsetCustomized, Boolean.valueOf(this.canvasRoundCorner), Double.valueOf(this.canvasRoundRadiusScale), Double.valueOf(this.canvasSplitPadding), Double.valueOf(this.canvasSplitThreshold), this.canvasWHCustomized, Boolean.valueOf(this.canvasWrapped), Double.valueOf(this.decorationOffset), Double.valueOf(this.decorationWidth), this.fallbackFontPathList, Double.valueOf(this.globalAlpha), Double.valueOf(this.innerPadding), Integer.valueOf(this.italicDegree), Double.valueOf(this.letterSpacing), Double.valueOf(this.lineMaxWidth), Double.valueOf(this.lineSpacing), Boolean.valueOf(this.oneLineCutOff), this.selectedColor, Boolean.valueOf(this.shapeFlipX), Boolean.valueOf(this.shapeFlipY), this.shapePath, Integer.valueOf(this.typeSettingAlign), Integer.valueOf(this.typeSettingKind), this.version};
    }

    public final TextParams copy(RichText richText, boolean z, String bloomPath, double d, boolean z2, List<Double> canvasColor, boolean z3, List<Double> canvasOffsetCustomized, boolean z4, double d2, double d3, double d4, List<Double> canvasWHCustomized, boolean z5, double d5, double d6, List<String> fallbackFontPathList, double d7, double d8, int i, double d9, double d10, double d11, boolean z6, List<Double> selectedColor, boolean z7, boolean z8, String shapePath, int i2, int i3, String version) {
        Intrinsics.checkNotNullParameter(richText, "richText");
        Intrinsics.checkNotNullParameter(bloomPath, "bloomPath");
        Intrinsics.checkNotNullParameter(canvasColor, "canvasColor");
        Intrinsics.checkNotNullParameter(canvasOffsetCustomized, "canvasOffsetCustomized");
        Intrinsics.checkNotNullParameter(canvasWHCustomized, "canvasWHCustomized");
        Intrinsics.checkNotNullParameter(fallbackFontPathList, "fallbackFontPathList");
        Intrinsics.checkNotNullParameter(selectedColor, "selectedColor");
        Intrinsics.checkNotNullParameter(shapePath, "shapePath");
        Intrinsics.checkNotNullParameter(version, "version");
        return new TextParams(richText, z, bloomPath, d, z2, canvasColor, z3, canvasOffsetCustomized, z4, d2, d3, d4, canvasWHCustomized, z5, d5, d6, fallbackFontPathList, d7, d8, i, d9, d10, d11, z6, selectedColor, z7, z8, shapePath, i2, i3, version);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TextParams) {
            return CheckNpe.checkEqual(((TextParams) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TextParams:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getAutoAdaptDpiEnabled() {
        return this.autoAdaptDpiEnabled;
    }

    public final String getBloomPath() {
        return this.bloomPath;
    }

    public final double getBoldValue() {
        return this.boldValue;
    }

    public final boolean getCanvas() {
        return this.canvas;
    }

    public final List<Double> getCanvasColor() {
        return this.canvasColor;
    }

    public final boolean getCanvasCustomized() {
        return this.canvasCustomized;
    }

    public final List<Double> getCanvasOffsetCustomized() {
        return this.canvasOffsetCustomized;
    }

    public final boolean getCanvasRoundCorner() {
        return this.canvasRoundCorner;
    }

    public final double getCanvasRoundRadiusScale() {
        return this.canvasRoundRadiusScale;
    }

    public final double getCanvasSplitPadding() {
        return this.canvasSplitPadding;
    }

    public final double getCanvasSplitThreshold() {
        return this.canvasSplitThreshold;
    }

    public final List<Double> getCanvasWHCustomized() {
        return this.canvasWHCustomized;
    }

    public final boolean getCanvasWrapped() {
        return this.canvasWrapped;
    }

    public final double getDecorationOffset() {
        return this.decorationOffset;
    }

    public final double getDecorationWidth() {
        return this.decorationWidth;
    }

    public final List<String> getFallbackFontPathList() {
        return this.fallbackFontPathList;
    }

    public final double getGlobalAlpha() {
        return this.globalAlpha;
    }

    public final double getInnerPadding() {
        return this.innerPadding;
    }

    public final int getItalicDegree() {
        return this.italicDegree;
    }

    public final double getLetterSpacing() {
        return this.letterSpacing;
    }

    public final double getLineMaxWidth() {
        return this.lineMaxWidth;
    }

    public final double getLineSpacing() {
        return this.lineSpacing;
    }

    public final boolean getOneLineCutOff() {
        return this.oneLineCutOff;
    }

    public final RichText getRichText() {
        return this.richText;
    }

    public final List<Double> getSelectedColor() {
        return this.selectedColor;
    }

    public final boolean getShapeFlipX() {
        return this.shapeFlipX;
    }

    public final boolean getShapeFlipY() {
        return this.shapeFlipY;
    }

    public final String getShapePath() {
        return this.shapePath;
    }

    public final int getTypeSettingAlign() {
        return this.typeSettingAlign;
    }

    public final int getTypeSettingKind() {
        return this.typeSettingKind;
    }

    public final String getVersion() {
        return this.version;
    }

    public TextParams(RichText richText, boolean z, String bloomPath, double d, boolean z2, List<Double> canvasColor, boolean z3, List<Double> canvasOffsetCustomized, boolean z4, double d2, double d3, double d4, List<Double> canvasWHCustomized, boolean z5, double d5, double d6, List<String> fallbackFontPathList, double d7, double d8, int i, double d9, double d10, double d11, boolean z6, List<Double> selectedColor, boolean z7, boolean z8, String shapePath, int i2, int i3, String version) {
        Intrinsics.checkNotNullParameter(richText, "richText");
        Intrinsics.checkNotNullParameter(bloomPath, "bloomPath");
        Intrinsics.checkNotNullParameter(canvasColor, "canvasColor");
        Intrinsics.checkNotNullParameter(canvasOffsetCustomized, "canvasOffsetCustomized");
        Intrinsics.checkNotNullParameter(canvasWHCustomized, "canvasWHCustomized");
        Intrinsics.checkNotNullParameter(fallbackFontPathList, "fallbackFontPathList");
        Intrinsics.checkNotNullParameter(selectedColor, "selectedColor");
        Intrinsics.checkNotNullParameter(shapePath, "shapePath");
        Intrinsics.checkNotNullParameter(version, "version");
        this.richText = richText;
        this.autoAdaptDpiEnabled = z;
        this.bloomPath = bloomPath;
        this.boldValue = d;
        this.canvas = z2;
        this.canvasColor = canvasColor;
        this.canvasCustomized = z3;
        this.canvasOffsetCustomized = canvasOffsetCustomized;
        this.canvasRoundCorner = z4;
        this.canvasRoundRadiusScale = d2;
        this.canvasSplitPadding = d3;
        this.canvasSplitThreshold = d4;
        this.canvasWHCustomized = canvasWHCustomized;
        this.canvasWrapped = z5;
        this.decorationOffset = d5;
        this.decorationWidth = d6;
        this.fallbackFontPathList = fallbackFontPathList;
        this.globalAlpha = d7;
        this.innerPadding = d8;
        this.italicDegree = i;
        this.letterSpacing = d9;
        this.lineMaxWidth = d10;
        this.lineSpacing = d11;
        this.oneLineCutOff = z6;
        this.selectedColor = selectedColor;
        this.shapeFlipX = z7;
        this.shapeFlipY = z8;
        this.shapePath = shapePath;
        this.typeSettingAlign = i2;
        this.typeSettingKind = i3;
        this.version = version;
    }
}
