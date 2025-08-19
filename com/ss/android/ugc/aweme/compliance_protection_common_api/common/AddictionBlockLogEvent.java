package com.ss.android.ugc.aweme.compliance_protection_common_api.common;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AddictionBlockLogEvent implements Serializable {

    @SerializedName("enter_from")
    public final String enterFrom;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String scene;

    public final AddictionBlockLogEvent copy(String str, String str2) {
        return new AddictionBlockLogEvent(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddictionBlockLogEvent)) {
            return false;
        }
        AddictionBlockLogEvent addictionBlockLogEvent = (AddictionBlockLogEvent) obj;
        return Intrinsics.areEqual(this.enterFrom, addictionBlockLogEvent.enterFrom) && Intrinsics.areEqual(this.scene, addictionBlockLogEvent.scene);
    }

    public int hashCode() {
        String str = this.enterFrom;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.scene;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddictionBlockLogEvent(enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", scene=");
        sb.append(this.scene);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getScene() {
        return this.scene;
    }

    public AddictionBlockLogEvent() {
        this("", "");
    }

    public AddictionBlockLogEvent(String str, String str2) {
        this.enterFrom = str;
        this.scene = str2;
    }
}
