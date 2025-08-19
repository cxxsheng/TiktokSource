package com.ss.android.ugc.aweme.editSticker.text.template;

import X.C734400Skd;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TextContent {

    @SerializedName("bounding_box")
    public List<Float> boundingBox;
    public float duration;
    public final String fontId;
    public String fontName;
    public float height;
    public int index;
    public boolean isMainTitle;
    public int marginLeft;
    public int marginTop;

    @SerializedName("start_time")
    public float startTime;

    @SerializedName("text_params")
    public C734400Skd textParams;
    public String value;
    public String widgetName;
    public float width;

    public final List<Float> getBoundingBox() {
        return this.boundingBox;
    }

    public final float getDuration() {
        return this.duration;
    }

    public final String getFontId() {
        return this.fontId;
    }

    public final String getFontName() {
        return this.fontName;
    }

    public final float getHeight() {
        return this.height;
    }

    public final int getIndex() {
        return this.index;
    }

    public final int getMarginLeft() {
        return this.marginLeft;
    }

    public final int getMarginTop() {
        return this.marginTop;
    }

    public final float getStartTime() {
        return this.startTime;
    }

    public final C734400Skd getTextParams() {
        return this.textParams;
    }

    public final String getValue() {
        return this.value;
    }

    public final String getWidgetName() {
        return this.widgetName;
    }

    public final float getWidth() {
        return this.width;
    }

    public final boolean isMainTitle() {
        return this.isMainTitle;
    }

    public TextContent() {
        this(0, "", 0.0f, 0.0f, CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f)), null, 0.0f, 0.0f, 0, 0, false, null, null, null);
    }

    public final void setDuration(float f) {
        this.duration = f;
    }

    public final void setFontName(String str) {
        this.fontName = str;
    }

    public final void setHeight(float f) {
        this.height = f;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setMainTitle(boolean z) {
        this.isMainTitle = z;
    }

    public final void setMarginLeft(int i) {
        this.marginLeft = i;
    }

    public final void setMarginTop(int i) {
        this.marginTop = i;
    }

    public final void setStartTime(float f) {
        this.startTime = f;
    }

    public final void setTextParams(C734400Skd c734400Skd) {
        this.textParams = c734400Skd;
    }

    public final void setWidgetName(String str) {
        this.widgetName = str;
    }

    public final void setWidth(float f) {
        this.width = f;
    }

    public final void setBoundingBox(List<Float> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.boundingBox = list;
    }

    public final void setValue(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.value = str;
    }

    public TextContent(int i, String value, float f, float f2, List<Float> boundingBox, C734400Skd c734400Skd, float f3, float f4, int i2, int i3, boolean z, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(boundingBox, "boundingBox");
        this.index = i;
        this.value = value;
        this.startTime = f;
        this.duration = f2;
        this.boundingBox = boundingBox;
        this.textParams = c734400Skd;
        this.width = f3;
        this.height = f4;
        this.marginLeft = i2;
        this.marginTop = i3;
        this.isMainTitle = z;
        this.fontId = str;
        this.fontName = str2;
        this.widgetName = str3;
    }
}
