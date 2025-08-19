package com.ss.android.ugc.aweme.miniapp_api.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes30.dex */
public final class StickersConfig {

    @SerializedName("customsticker_open")
    public final int customStickerOpen;

    @SerializedName("hashtagsticker_open")
    public final int hashTagStickerOpen;

    @SerializedName("mentionsticker_open")
    public final int mentionStickerOpen;

    @SerializedName("textsticker_open")
    public final int textStickerOpen;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.textStickerOpen), Integer.valueOf(this.hashTagStickerOpen), Integer.valueOf(this.mentionStickerOpen), Integer.valueOf(this.customStickerOpen)};
    }

    public final StickersConfig copy(int i, int i2, int i3, int i4) {
        return new StickersConfig(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StickersConfig) {
            return CheckNpe.checkEqual(((StickersConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("StickersConfig:%s,%s,%s,%s", getObjects());
    }

    public final int getCustomStickerOpen() {
        return this.customStickerOpen;
    }

    public final int getHashTagStickerOpen() {
        return this.hashTagStickerOpen;
    }

    public final int getMentionStickerOpen() {
        return this.mentionStickerOpen;
    }

    public final int getTextStickerOpen() {
        return this.textStickerOpen;
    }

    public StickersConfig() {
        this(1, 1, 1, 1);
    }

    public StickersConfig(int i, int i2, int i3, int i4) {
        this.textStickerOpen = i;
        this.hashTagStickerOpen = i2;
        this.mentionStickerOpen = i3;
        this.customStickerOpen = i4;
    }
}
