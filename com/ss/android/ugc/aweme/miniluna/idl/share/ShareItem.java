package com.ss.android.ugc.aweme.miniluna.idl.share;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ShareItem {

    @SerializedName("item_id")
    public final String itemId;

    @SerializedName("item_type")
    public final String itemType;

    private Object[] getObjects() {
        return new Object[]{this.itemType, this.itemId};
    }

    public final ShareItem copy(String itemType, String itemId) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        return new ShareItem(itemType, itemId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ShareItem) {
            return CheckNpe.checkEqual(((ShareItem) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ShareItem:%s,%s", getObjects());
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getItemType() {
        return this.itemType;
    }

    public ShareItem(String itemType, String itemId) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.itemType = itemType;
        this.itemId = itemId;
    }
}
