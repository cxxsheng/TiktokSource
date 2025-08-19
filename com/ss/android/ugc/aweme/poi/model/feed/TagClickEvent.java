package com.ss.android.ugc.aweme.poi.model.feed;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class TagClickEvent implements Serializable {

    @SerializedName("event_type")
    public final int eventType;

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("event_name")
    public final String mobEventName;

    @SerializedName("extra_params")
    public final String mobExtraParams;

    @SerializedName("toast_content")
    public final String toastContent;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.eventType), this.jumpUrl, this.toastContent, this.mobEventName, this.mobExtraParams};
    }

    public final TagClickEvent copy(int i, String jumpUrl, String toastContent, String mobEventName, String mobExtraParams) {
        Intrinsics.checkNotNullParameter(jumpUrl, "jumpUrl");
        Intrinsics.checkNotNullParameter(toastContent, "toastContent");
        Intrinsics.checkNotNullParameter(mobEventName, "mobEventName");
        Intrinsics.checkNotNullParameter(mobExtraParams, "mobExtraParams");
        return new TagClickEvent(i, jumpUrl, toastContent, mobEventName, mobExtraParams);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TagClickEvent) {
            return CheckNpe.checkEqual(((TagClickEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TagClickEvent:%s,%s,%s,%s,%s", LIZ());
    }

    public final int getEventType() {
        return this.eventType;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final String getMobEventName() {
        return this.mobEventName;
    }

    public final String getMobExtraParams() {
        return this.mobExtraParams;
    }

    public final String getToastContent() {
        return this.toastContent;
    }

    public TagClickEvent() {
        this(0, "", "", "", "");
    }

    public TagClickEvent(int i, String jumpUrl, String toastContent, String mobEventName, String mobExtraParams) {
        Intrinsics.checkNotNullParameter(jumpUrl, "jumpUrl");
        Intrinsics.checkNotNullParameter(toastContent, "toastContent");
        Intrinsics.checkNotNullParameter(mobEventName, "mobEventName");
        Intrinsics.checkNotNullParameter(mobExtraParams, "mobExtraParams");
        this.eventType = i;
        this.jumpUrl = jumpUrl;
        this.toastContent = toastContent;
        this.mobEventName = mobEventName;
        this.mobExtraParams = mobExtraParams;
    }
}
