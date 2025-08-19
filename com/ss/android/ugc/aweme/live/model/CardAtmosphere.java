package com.ss.android.ugc.aweme.live.model;

import X.C2343621Ghp;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class CardAtmosphere implements Serializable {
    public static final C2343621Ghp Companion = new Object() { // from class: X.1Ghp
    };

    @SerializedName("atmosphere_type")
    public final Integer atmosphereType;

    @SerializedName("icon")
    public final UrlModel icon;

    @SerializedName("num")
    public final Integer num;

    @SerializedName("text")
    public final String text;

    public final CardAtmosphere copy(Integer num, Integer num2, String str, UrlModel urlModel) {
        return new CardAtmosphere(num, num2, str, urlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CardAtmosphere)) {
            return false;
        }
        CardAtmosphere cardAtmosphere = (CardAtmosphere) obj;
        return Intrinsics.areEqual(this.atmosphereType, cardAtmosphere.atmosphereType) && Intrinsics.areEqual(this.num, cardAtmosphere.num) && Intrinsics.areEqual(this.text, cardAtmosphere.text) && Intrinsics.areEqual(this.icon, cardAtmosphere.icon);
    }

    public int hashCode() {
        Integer num = this.atmosphereType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.num;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.text;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        UrlModel urlModel = this.icon;
        return iHashCode3 + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardAtmosphere(atmosphereType=");
        sb.append(this.atmosphereType);
        sb.append(", num=");
        sb.append(this.num);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getAtmosphereType() {
        return this.atmosphereType;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final Integer getNum() {
        return this.num;
    }

    public final String getText() {
        return this.text;
    }

    public CardAtmosphere() {
        this(null, null, null, null);
    }

    public CardAtmosphere(Integer num, Integer num2, String str, UrlModel urlModel) {
        this.atmosphereType = num;
        this.num = num2;
        this.text = str;
        this.icon = urlModel;
    }
}
