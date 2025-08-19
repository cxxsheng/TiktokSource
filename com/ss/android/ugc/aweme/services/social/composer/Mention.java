package com.ss.android.ugc.aweme.services.social.composer;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class Mention {
    public int layerWeight;
    public String nickName;
    public float offsetX;
    public float offsetY;
    public float rotate;
    public float scale;
    public String secId;
    public int showSticker;
    public int showTitle;
    public String uid;

    public final Mention copy(String str, String str2, String str3, int i, float f, float f2, float f3, float f4, int i2, int i3) {
        return new Mention(str, str2, str3, i, f, f2, f3, f4, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Mention)) {
            return false;
        }
        Mention mention = (Mention) obj;
        return Intrinsics.areEqual(this.uid, mention.uid) && Intrinsics.areEqual(this.nickName, mention.nickName) && Intrinsics.areEqual(this.secId, mention.secId) && this.layerWeight == mention.layerWeight && Float.compare(this.offsetX, mention.offsetX) == 0 && Float.compare(this.offsetY, mention.offsetY) == 0 && Float.compare(this.rotate, mention.rotate) == 0 && Float.compare(this.scale, mention.scale) == 0 && this.showSticker == mention.showSticker && this.showTitle == mention.showTitle;
    }

    public int hashCode() {
        String str = this.uid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nickName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.secId;
        return ((((((((((((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.layerWeight) * 31) + Float.floatToIntBits(this.offsetX)) * 31) + Float.floatToIntBits(this.offsetY)) * 31) + Float.floatToIntBits(this.rotate)) * 31) + Float.floatToIntBits(this.scale)) * 31) + this.showSticker) * 31) + this.showTitle;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Mention(uid=");
        sb.append(this.uid);
        sb.append(", nickName=");
        sb.append(this.nickName);
        sb.append(", secId=");
        sb.append(this.secId);
        sb.append(", layerWeight=");
        sb.append(this.layerWeight);
        sb.append(", offsetX=");
        sb.append(this.offsetX);
        sb.append(", offsetY=");
        sb.append(this.offsetY);
        sb.append(", rotate=");
        sb.append(this.rotate);
        sb.append(", scale=");
        sb.append(this.scale);
        sb.append(", showSticker=");
        sb.append(this.showSticker);
        sb.append(", showTitle=");
        sb.append(this.showTitle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getLayerWeight() {
        return this.layerWeight;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final float getOffsetX() {
        return this.offsetX;
    }

    public final float getOffsetY() {
        return this.offsetY;
    }

    public final float getRotate() {
        return this.rotate;
    }

    public final float getScale() {
        return this.scale;
    }

    public final String getSecId() {
        return this.secId;
    }

    public final int getShowSticker() {
        return this.showSticker;
    }

    public final int getShowTitle() {
        return this.showTitle;
    }

    public final String getUid() {
        return this.uid;
    }

    public Mention() {
        this(null, null, null, 0, 0.5f, 0.73f, 0.0f, 1.0f, 1, 1);
    }

    public final void setLayerWeight(int i) {
        this.layerWeight = i;
    }

    public final void setNickName(String str) {
        this.nickName = str;
    }

    public final void setOffsetX(float f) {
        this.offsetX = f;
    }

    public final void setOffsetY(float f) {
        this.offsetY = f;
    }

    public final void setRotate(float f) {
        this.rotate = f;
    }

    public final void setScale(float f) {
        this.scale = f;
    }

    public final void setSecId(String str) {
        this.secId = str;
    }

    public final void setShowSticker(int i) {
        this.showSticker = i;
    }

    public final void setShowTitle(int i) {
        this.showTitle = i;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public Mention(String str, String str2, String str3, int i, float f, float f2, float f3, float f4, int i2, int i3) {
        this.uid = str;
        this.nickName = str2;
        this.secId = str3;
        this.layerWeight = i;
        this.offsetX = f;
        this.offsetY = f2;
        this.rotate = f3;
        this.scale = f4;
        this.showSticker = i2;
        this.showTitle = i3;
    }
}
