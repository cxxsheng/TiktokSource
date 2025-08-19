package com.bytedance.android.shopping.anchorv4.voavhs.shop;

import com.bytedance.android.shopping.anchorv4.dto.base.Background;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4ShopAmbient implements Serializable {

    @SerializedName("background")
    public final Background backGround;

    @SerializedName("douship_shading")
    public final ImageModel shading;

    @SerializedName("douship_slogan")
    public final TextWithOneIconElement slogan;

    @SerializedName("douship_title")
    public final TextWithOneIconElement title;

    public final AnchorV4ShopAmbient copy(Background background, TextWithOneIconElement textWithOneIconElement, TextWithOneIconElement textWithOneIconElement2, ImageModel imageModel) {
        return new AnchorV4ShopAmbient(background, textWithOneIconElement, textWithOneIconElement2, imageModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4ShopAmbient)) {
            return false;
        }
        AnchorV4ShopAmbient anchorV4ShopAmbient = (AnchorV4ShopAmbient) obj;
        return Intrinsics.areEqual(this.backGround, anchorV4ShopAmbient.backGround) && Intrinsics.areEqual(this.title, anchorV4ShopAmbient.title) && Intrinsics.areEqual(this.slogan, anchorV4ShopAmbient.slogan) && Intrinsics.areEqual(this.shading, anchorV4ShopAmbient.shading);
    }

    public int hashCode() {
        Background background = this.backGround;
        int iHashCode = (background == null ? 0 : background.hashCode()) * 31;
        TextWithOneIconElement textWithOneIconElement = this.title;
        int iHashCode2 = (iHashCode + (textWithOneIconElement == null ? 0 : textWithOneIconElement.hashCode())) * 31;
        TextWithOneIconElement textWithOneIconElement2 = this.slogan;
        int iHashCode3 = (iHashCode2 + (textWithOneIconElement2 == null ? 0 : textWithOneIconElement2.hashCode())) * 31;
        ImageModel imageModel = this.shading;
        return iHashCode3 + (imageModel != null ? imageModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4ShopAmbient(backGround=");
        sb.append(this.backGround);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", slogan=");
        sb.append(this.slogan);
        sb.append(", shading=");
        sb.append(this.shading);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Background getBackGround() {
        return this.backGround;
    }

    public final ImageModel getShading() {
        return this.shading;
    }

    public final TextWithOneIconElement getSlogan() {
        return this.slogan;
    }

    public final TextWithOneIconElement getTitle() {
        return this.title;
    }

    public AnchorV4ShopAmbient() {
        this(null, null, null, null);
    }

    public AnchorV4ShopAmbient(Background background, TextWithOneIconElement textWithOneIconElement, TextWithOneIconElement textWithOneIconElement2, ImageModel imageModel) {
        this.backGround = background;
        this.title = textWithOneIconElement;
        this.slogan = textWithOneIconElement2;
        this.shading = imageModel;
    }
}
