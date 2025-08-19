package com.bytedance.android.shopping.anchorv4.dto.elements;

import X.C317670CQo;
import X.C323120Cep;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PriceElement implements Serializable {
    public static final C317670CQo Companion = new Object() { // from class: X.0CQo
    };

    @SerializedName("action")
    public final Action action;

    @SerializedName("bg_type")
    public final int bgType;

    @SerializedName("comma")
    public final boolean comma;

    @SerializedName("font")
    public final C323120Cep font;

    @SerializedName("is_strike_through")
    public final boolean isStrikeThrough;

    @SerializedName("prefix")
    public final TextElement prefix;

    @SerializedName("price_info")
    public final PriceInfo priceInfo;

    @SerializedName("price_type")
    public final int priceType;

    @SerializedName("states")
    public final List<PriceElement> states;

    @SerializedName("status_id")
    public final String statusId;

    @SerializedName("suffix")
    public final TextElement suffix;

    public final PriceElement copy(Action action, TextElement textElement, PriceInfo priceInfo, C323120Cep c323120Cep, boolean z, TextElement textElement2, boolean z2, String str, List<PriceElement> list, int i, int i2) {
        return new PriceElement(action, textElement, priceInfo, c323120Cep, z, textElement2, z2, str, list, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PriceElement)) {
            return false;
        }
        PriceElement priceElement = (PriceElement) obj;
        return Intrinsics.areEqual(this.action, priceElement.action) && Intrinsics.areEqual(this.prefix, priceElement.prefix) && Intrinsics.areEqual(this.priceInfo, priceElement.priceInfo) && Intrinsics.areEqual(this.font, priceElement.font) && this.isStrikeThrough == priceElement.isStrikeThrough && Intrinsics.areEqual(this.suffix, priceElement.suffix) && this.comma == priceElement.comma && Intrinsics.areEqual(this.statusId, priceElement.statusId) && Intrinsics.areEqual(this.states, priceElement.states) && this.bgType == priceElement.bgType && this.priceType == priceElement.priceType;
    }

    public int hashCode() {
        Action action = this.action;
        int iHashCode = (action == null ? 0 : action.hashCode()) * 31;
        TextElement textElement = this.prefix;
        int iHashCode2 = (iHashCode + (textElement == null ? 0 : textElement.hashCode())) * 31;
        PriceInfo priceInfo = this.priceInfo;
        int iHashCode3 = (iHashCode2 + (priceInfo == null ? 0 : priceInfo.hashCode())) * 31;
        C323120Cep c323120Cep = this.font;
        int iHashCode4 = (((iHashCode3 + (c323120Cep == null ? 0 : c323120Cep.hashCode())) * 31) + (this.isStrikeThrough ? 1231 : 1237)) * 31;
        TextElement textElement2 = this.suffix;
        int iHashCode5 = (((iHashCode4 + (textElement2 == null ? 0 : textElement2.hashCode())) * 31) + (this.comma ? 1231 : 1237)) * 31;
        String str = this.statusId;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        List<PriceElement> list = this.states;
        return ((((iHashCode6 + (list != null ? list.hashCode() : 0)) * 31) + this.bgType) * 31) + this.priceType;
    }

    public String toString() {
        return "PriceElement(action=" + this.action + ", prefix=" + this.prefix + ", priceInfo=" + this.priceInfo + ", font=" + this.font + ", isStrikeThrough=" + this.isStrikeThrough + ", suffix=" + this.suffix + ", comma=" + this.comma + ", statusId=" + this.statusId + ", states=" + this.states + ", bgType=" + this.bgType + ", priceType=" + this.priceType + ')';
    }

    public final Action getAction() {
        return this.action;
    }

    public final int getBgType() {
        return this.bgType;
    }

    public final boolean getComma() {
        return this.comma;
    }

    public final C323120Cep getFont() {
        return this.font;
    }

    public final TextElement getPrefix() {
        return this.prefix;
    }

    public final PriceInfo getPriceInfo() {
        return this.priceInfo;
    }

    public final int getPriceType() {
        return this.priceType;
    }

    public final List<PriceElement> getStates() {
        return this.states;
    }

    public final String getStatusId() {
        return this.statusId;
    }

    public final TextElement getSuffix() {
        return this.suffix;
    }

    public final boolean isStrikeThrough() {
        return this.isStrikeThrough;
    }

    public PriceElement() {
        this(null, null, null, null, false, null, false, null, null, 0, 0);
    }

    public PriceElement(Action action, TextElement textElement, PriceInfo priceInfo, C323120Cep c323120Cep, boolean z, TextElement textElement2, boolean z2, String str, List<PriceElement> list, int i, int i2) {
        this.action = action;
        this.prefix = textElement;
        this.priceInfo = priceInfo;
        this.font = c323120Cep;
        this.isStrikeThrough = z;
        this.suffix = textElement2;
        this.comma = z2;
        this.statusId = str;
        this.states = list;
        this.bgType = i;
        this.priceType = i2;
    }
}
