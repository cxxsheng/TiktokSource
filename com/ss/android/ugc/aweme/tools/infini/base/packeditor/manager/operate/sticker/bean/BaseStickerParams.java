package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean;

import X.C713800RsV;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class BaseStickerParams {
    public float alpha;
    public C713800RsV animation;
    public boolean editable;
    public final boolean editorProEnabled;
    public long endTime;
    public boolean hasKeyFrames;
    public int layer;
    public boolean mirrorX;
    public boolean mirrorY;
    public String presetUUIDs;
    public String previewIconPath;
    public float rotation;
    public float scale;
    public NLETrackSlot slot;
    public long startTime;
    public int subLayer;
    public final Type type;
    public boolean useNewEffectProtocol;
    public String uuid;
    public float x;
    public float y;

    @Deprecated(message = "not welcome params")
    public static /* synthetic */ void getEditorProEnabled$annotations() {
    }

    public final void whyMustInterface() {
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final C713800RsV getAnimation() {
        return this.animation;
    }

    public final boolean getEditable() {
        return this.editable;
    }

    public final boolean getEditorProEnabled() {
        return this.editorProEnabled;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final boolean getHasKeyFrames() {
        return this.hasKeyFrames;
    }

    public final int getLayer() {
        return this.layer;
    }

    public final boolean getMirrorX() {
        return this.mirrorX;
    }

    public final boolean getMirrorY() {
        return this.mirrorY;
    }

    public final String getPresetUUIDs() {
        return this.presetUUIDs;
    }

    public final String getPreviewIconPath() {
        return this.previewIconPath;
    }

    public final float getRotation() {
        return this.rotation;
    }

    public final float getScale() {
        return this.scale;
    }

    public final NLETrackSlot getSlot() {
        return this.slot;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final int getSubLayer() {
        return this.subLayer;
    }

    public final Type getType() {
        return this.type;
    }

    public final boolean getUseNewEffectProtocol() {
        return this.useNewEffectProtocol;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type AUTO_SUBTITLE;
        public static final Type CUTOUT_TEMPLATE;
        public static final Type IMAGE;
        public static final Type INFO;
        public static final Type LYRIC;
        public static final Type NATIVE_COMPILE;
        public static final Type PIXEL_TEMPLATE_RESOURCE_SLOT;
        public static final Type TEXT;
        public static final Type TEXT_TEMPLATE;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("LYRIC", 0);
            LYRIC = type;
            Type type2 = new Type("IMAGE", 1);
            IMAGE = type2;
            Type type3 = new Type("TEXT", 2);
            TEXT = type3;
            Type type4 = new Type("INFO", 3);
            INFO = type4;
            Type type5 = new Type("AUTO_SUBTITLE", 4);
            AUTO_SUBTITLE = type5;
            Type type6 = new Type("TEXT_TEMPLATE", 5);
            TEXT_TEMPLATE = type6;
            Type type7 = new Type("PIXEL_TEMPLATE_RESOURCE_SLOT", 6);
            PIXEL_TEMPLATE_RESOURCE_SLOT = type7;
            Type type8 = new Type("NATIVE_COMPILE", 7);
            NATIVE_COMPILE = type8;
            Type type9 = new Type("CUTOUT_TEMPLATE", 8);
            CUTOUT_TEMPLATE = type9;
            Type[] typeArr = {type, type2, type3, type4, type5, type6, type7, type8, type9};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    public String toString() {
        whyMustInterface();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseStickerParams(layer=");
        sb.append(this.layer);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(", x=");
        sb.append(this.x);
        sb.append(", y=");
        sb.append(this.y);
        sb.append(", rotation=");
        sb.append(this.rotation);
        sb.append(", alpha=");
        sb.append(this.alpha);
        sb.append(", scale=");
        sb.append(this.scale);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setAlpha(float f) {
        this.alpha = f;
    }

    public final void setAnimation(C713800RsV c713800RsV) {
        this.animation = c713800RsV;
    }

    public final void setEditable(boolean z) {
        this.editable = z;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setHasKeyFrames(boolean z) {
        this.hasKeyFrames = z;
    }

    public final void setLayer(int i) {
        this.layer = i;
    }

    public final void setMirrorX(boolean z) {
        this.mirrorX = z;
    }

    public final void setMirrorY(boolean z) {
        this.mirrorY = z;
    }

    public final void setPresetUUIDs(String str) {
        this.presetUUIDs = str;
    }

    public final void setPreviewIconPath(String str) {
        this.previewIconPath = str;
    }

    public final void setRotation(float f) {
        this.rotation = f;
    }

    public final void setScale(float f) {
        this.scale = f;
    }

    public final void setSlot(NLETrackSlot nLETrackSlot) {
        this.slot = nLETrackSlot;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setSubLayer(int i) {
        this.subLayer = i;
    }

    public final void setUseNewEffectProtocol(boolean z) {
        this.useNewEffectProtocol = z;
    }

    public final void setUuid(String str) {
        this.uuid = str;
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final void setY(float f) {
        this.y = f;
    }

    public BaseStickerParams(Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.endTime = -2L;
        this.x = 0.5f;
        this.y = 0.5f;
        this.alpha = 1.0f;
        this.scale = 1.0f;
        this.editable = true;
    }
}
