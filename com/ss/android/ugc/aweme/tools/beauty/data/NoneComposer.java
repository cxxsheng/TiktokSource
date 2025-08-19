package com.ss.android.ugc.aweme.tools.beauty.data;

import X.C1392970mFA;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class NoneComposer {
    public static final C1392970mFA Companion = new Object() { // from class: X.0mFA
    };
    public final String effectId;
    public final int iconResId;
    public final String itemName;
    public final String resourceId;

    private Object[] getObjects() {
        return new Object[]{this.effectId, this.resourceId, Integer.valueOf(this.iconResId), this.itemName};
    }

    public final NoneComposer copy(String effectId, String resourceId, int i, String itemName) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        return new NoneComposer(effectId, resourceId, i, itemName);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NoneComposer) {
            return CheckNpe.checkEqual(((NoneComposer) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NoneComposer:%s,%s,%s,%s", getObjects());
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final int getIconResId() {
        return this.iconResId;
    }

    public final String getItemName() {
        return this.itemName;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public NoneComposer(String effectId, String resourceId, int i, String itemName) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        this.effectId = effectId;
        this.resourceId = resourceId;
        this.iconResId = i;
        this.itemName = itemName;
    }
}
