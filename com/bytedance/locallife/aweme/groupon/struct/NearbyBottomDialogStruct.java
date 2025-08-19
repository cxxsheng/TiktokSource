package com.bytedance.locallife.aweme.groupon.struct;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyBottomDialogStruct {

    @SerializedName("half_screen")
    public NearbyHalfScreenStruct halfScreen;

    public final NearbyBottomDialogStruct copy(NearbyHalfScreenStruct nearbyHalfScreenStruct) {
        return new NearbyBottomDialogStruct(nearbyHalfScreenStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NearbyBottomDialogStruct) && Intrinsics.areEqual(this.halfScreen, ((NearbyBottomDialogStruct) obj).halfScreen);
    }

    public int hashCode() {
        NearbyHalfScreenStruct nearbyHalfScreenStruct = this.halfScreen;
        if (nearbyHalfScreenStruct == null) {
            return 0;
        }
        return nearbyHalfScreenStruct.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyBottomDialogStruct(halfScreen=");
        sb.append(this.halfScreen);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final NearbyHalfScreenStruct getHalfScreen() {
        return this.halfScreen;
    }

    public NearbyBottomDialogStruct() {
        this(null);
    }

    public final void setHalfScreen(NearbyHalfScreenStruct nearbyHalfScreenStruct) {
        this.halfScreen = nearbyHalfScreenStruct;
    }

    public NearbyBottomDialogStruct(NearbyHalfScreenStruct nearbyHalfScreenStruct) {
        this.halfScreen = nearbyHalfScreenStruct;
    }
}
