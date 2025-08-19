package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class GuideSearchWordsExtra implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("hint_text")
    public String hintText;

    @SerializedName("impr_extra")
    public String imprExtra;

    @SerializedName("mask_type")
    public String maskType;

    @SerializedName("type")
    public String type;

    public static final class Companion {
    }

    public final String getHintText() {
        return this.hintText;
    }

    public final String getImprExtra() {
        return this.imprExtra;
    }

    public final String getMaskType() {
        return this.maskType;
    }

    public final String getType() {
        return this.type;
    }

    public final boolean getShouldBindSelect() {
        return Intrinsics.areEqual(this.type, ProfileManager.VERSION);
    }

    public final void setHintText(String str) {
        this.hintText = str;
    }

    public final void setImprExtra(String str) {
        this.imprExtra = str;
    }

    public final void setMaskType(String str) {
        this.maskType = str;
    }

    public final void setType(String str) {
        this.type = str;
    }
}
