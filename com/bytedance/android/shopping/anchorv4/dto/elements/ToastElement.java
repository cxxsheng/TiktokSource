package com.bytedance.android.shopping.anchorv4.dto.elements;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LinkedTreeMap;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ToastElement implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final TextWithOneIconElement content;

    @SerializedName("duration")
    public final Float duration;

    @SerializedName("track_params")
    public final LinkedTreeMap<String, Object> trackParams;

    public final ToastElement copy(TextWithOneIconElement textWithOneIconElement, Float f, LinkedTreeMap<String, Object> linkedTreeMap) {
        return new ToastElement(textWithOneIconElement, f, linkedTreeMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ToastElement)) {
            return false;
        }
        ToastElement toastElement = (ToastElement) obj;
        return Intrinsics.areEqual(this.content, toastElement.content) && Intrinsics.areEqual((Object) this.duration, (Object) toastElement.duration) && Intrinsics.areEqual(this.trackParams, toastElement.trackParams);
    }

    public int hashCode() {
        TextWithOneIconElement textWithOneIconElement = this.content;
        int iHashCode = (textWithOneIconElement == null ? 0 : textWithOneIconElement.hashCode()) * 31;
        Float f = this.duration;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        LinkedTreeMap<String, Object> linkedTreeMap = this.trackParams;
        return iHashCode2 + (linkedTreeMap != null ? linkedTreeMap.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToastElement(content=");
        sb.append(this.content);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", trackParams=");
        sb.append(this.trackParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TextWithOneIconElement getContent() {
        return this.content;
    }

    public final Float getDuration() {
        return this.duration;
    }

    public final LinkedTreeMap<String, Object> getTrackParams() {
        return this.trackParams;
    }

    public ToastElement() {
        this(null, null, null);
    }

    public ToastElement(TextWithOneIconElement textWithOneIconElement, Float f, LinkedTreeMap<String, Object> linkedTreeMap) {
        this.content = textWithOneIconElement;
        this.duration = f;
        this.trackParams = linkedTreeMap;
    }
}
