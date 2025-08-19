package com.ss.android.ugc.aweme.hotsoon.flame.module;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SendFlameGuide {

    @SerializedName("guide_key")
    public final String guideKey;

    @SerializedName("text")
    public final String text;

    private Object[] getObjects() {
        return new Object[]{this.guideKey, this.text};
    }

    public final SendFlameGuide copy(String guideKey, String text) {
        Intrinsics.checkNotNullParameter(guideKey, "guideKey");
        Intrinsics.checkNotNullParameter(text, "text");
        return new SendFlameGuide(guideKey, text);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SendFlameGuide) {
            return CheckNpe.checkEqual(((SendFlameGuide) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SendFlameGuide:%s,%s", getObjects());
    }

    public final String getGuideKey() {
        return this.guideKey;
    }

    public final String getText() {
        return this.text;
    }

    public SendFlameGuide(String guideKey, String text) {
        Intrinsics.checkNotNullParameter(guideKey, "guideKey");
        Intrinsics.checkNotNullParameter(text, "text");
        this.guideKey = guideKey;
        this.text = text;
    }
}
