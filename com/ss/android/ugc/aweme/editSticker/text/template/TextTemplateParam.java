package com.ss.android.ugc.aweme.editSticker.text.template;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TextTemplateParam {

    @SerializedName("bounding_box")
    public List<Float> boundingBox;
    public float duration;

    @SerializedName("order_in_layer")
    public int layer;
    public List<Float> position;
    public float rotation;
    public List<Float> scale;

    @SerializedName("start_time")
    public float startTime;

    @SerializedName("text_list")
    public List<TextContent> textList;

    public final List<Float> getBoundingBox() {
        return this.boundingBox;
    }

    public final float getDuration() {
        return this.duration;
    }

    public final int getLayer() {
        return this.layer;
    }

    public final List<Float> getPosition() {
        return this.position;
    }

    public final float getRotation() {
        return this.rotation;
    }

    public final List<Float> getScale() {
        return this.scale;
    }

    public final float getStartTime() {
        return this.startTime;
    }

    public final List<TextContent> getTextList() {
        return this.textList;
    }

    public final String toJsonString() {
        String json = GsonProtectorUtils.toJson(CukaieManifest.LJ(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextTemplateParam() {
        Float fValueOf = Float.valueOf(0.0f);
        this(CollectionsKt__CollectionsKt.mutableListOf(fValueOf, fValueOf), 0.0f, CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(1.0f), Float.valueOf(1.0f)), 0, 0.0f, 0.0f, CollectionsKt__CollectionsKt.mutableListOf(fValueOf, fValueOf, fValueOf, fValueOf), new ArrayList());
    }

    public final void setDuration(float f) {
        this.duration = f;
    }

    public final void setLayer(int i) {
        this.layer = i;
    }

    public final void setRotation(float f) {
        this.rotation = f;
    }

    public final void setStartTime(float f) {
        this.startTime = f;
    }

    public final void setBoundingBox(List<Float> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.boundingBox = list;
    }

    public final void setPosition(List<Float> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.position = list;
    }

    public final void setScale(List<Float> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.scale = list;
    }

    public final void setTextList(List<TextContent> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.textList = list;
    }

    public TextTemplateParam(List<Float> position, float f, List<Float> scale, int i, float f2, float f3, List<Float> boundingBox, List<TextContent> textList) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(scale, "scale");
        Intrinsics.checkNotNullParameter(boundingBox, "boundingBox");
        Intrinsics.checkNotNullParameter(textList, "textList");
        this.position = position;
        this.rotation = f;
        this.scale = scale;
        this.layer = i;
        this.startTime = f2;
        this.duration = f3;
        this.boundingBox = boundingBox;
        this.textList = textList;
    }
}
