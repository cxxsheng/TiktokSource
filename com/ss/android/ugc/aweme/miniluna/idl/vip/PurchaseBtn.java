package com.ss.android.ugc.aweme.miniluna.idl.vip;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.NetColour;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PurchaseBtn {

    @SerializedName("colours")
    public final List<NetColour> colours;

    @SerializedName("purchase_action_text")
    public final String purchaseActionText;

    public final PurchaseBtn copy(String str, List<NetColour> list) {
        return new PurchaseBtn(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PurchaseBtn)) {
            return false;
        }
        PurchaseBtn purchaseBtn = (PurchaseBtn) obj;
        return Intrinsics.areEqual(this.purchaseActionText, purchaseBtn.purchaseActionText) && Intrinsics.areEqual(this.colours, purchaseBtn.colours);
    }

    public int hashCode() {
        String str = this.purchaseActionText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<NetColour> list = this.colours;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PurchaseBtn(purchaseActionText=");
        sb.append(this.purchaseActionText);
        sb.append(", colours=");
        sb.append(this.colours);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<NetColour> getColours() {
        return this.colours;
    }

    public final String getPurchaseActionText() {
        return this.purchaseActionText;
    }

    public PurchaseBtn() {
        this(null, null);
    }

    public PurchaseBtn(String str, List<NetColour> list) {
        this.purchaseActionText = str;
        this.colours = list;
    }
}
