package com.bytedance.ies.ugc.aweme.ab;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public final class PinchScaleScene {

    @SerializedName("enter_from")
    public final String enterFrom;

    @SerializedName("page_type")
    public final String pageType;

    public final PinchScaleScene copy(String str, String str2) {
        return new PinchScaleScene(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PinchScaleScene)) {
            return false;
        }
        PinchScaleScene pinchScaleScene = (PinchScaleScene) obj;
        return Intrinsics.areEqual(this.pageType, pinchScaleScene.pageType) && Intrinsics.areEqual(this.enterFrom, pinchScaleScene.enterFrom);
    }

    public int hashCode() {
        String str = this.pageType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.enterFrom;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PinchScaleScene(pageType=");
        sb.append(this.pageType);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getPageType() {
        return this.pageType;
    }

    public PinchScaleScene() {
        this(null, null);
    }

    public final boolean check(PinchScaleScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!checkParam(scene.pageType, this.pageType) || !checkParam(scene.enterFrom, this.enterFrom)) {
            return false;
        }
        return true;
    }

    public PinchScaleScene(String str, String str2) {
        this.pageType = str;
        this.enterFrom = str2;
    }

    private final boolean checkParam(String str, String str2) {
        if (str == null || StringsKt__StringsKt.isBlank(str) || str2 == null || StringsKt__StringsKt.isBlank(str2)) {
            return false;
        }
        if (Intrinsics.areEqual(str2, "*")) {
            return true;
        }
        return Intrinsics.areEqual(str, str2);
    }
}
