package com.ss.android.ugc.aweme.notmaintenance.diamond;

import X.C021J;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyLifeCardGroupBuy;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "无引用，应已下线")
/* loaded from: classes.dex */
public final class NearbyLifeCard {

    @SerializedName("billboard")
    public final C021J billboardStruct;

    @SerializedName("button_type")
    public final int buttonType;

    @SerializedName("extends")
    public final List<Object> extendsStruct;

    @SerializedName("group_buy")
    public final NearbyLifeCardGroupBuy groupBuyStruct;

    @SerializedName("recommend_info")
    public final String recommendInfo;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("schema_title")
    public final String schemaTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final NearbyLifeCard copy(String str, String str2, String str3, NearbyLifeCardGroupBuy nearbyLifeCardGroupBuy, C021J c021j, List<Object> list, String str4, int i) {
        return new NearbyLifeCard(str, str2, str3, nearbyLifeCardGroupBuy, c021j, list, str4, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyLifeCard)) {
            return false;
        }
        NearbyLifeCard nearbyLifeCard = (NearbyLifeCard) obj;
        return Intrinsics.areEqual(this.title, nearbyLifeCard.title) && Intrinsics.areEqual(this.schema, nearbyLifeCard.schema) && Intrinsics.areEqual(this.schemaTitle, nearbyLifeCard.schemaTitle) && Intrinsics.areEqual(this.groupBuyStruct, nearbyLifeCard.groupBuyStruct) && Intrinsics.areEqual(this.billboardStruct, nearbyLifeCard.billboardStruct) && Intrinsics.areEqual(this.extendsStruct, nearbyLifeCard.extendsStruct) && Intrinsics.areEqual(this.recommendInfo, nearbyLifeCard.recommendInfo) && this.buttonType == nearbyLifeCard.buttonType;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.schema;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.schemaTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        NearbyLifeCardGroupBuy nearbyLifeCardGroupBuy = this.groupBuyStruct;
        int iHashCode4 = (iHashCode3 + (nearbyLifeCardGroupBuy == null ? 0 : nearbyLifeCardGroupBuy.hashCode())) * 31;
        C021J c021j = this.billboardStruct;
        int iHashCode5 = (iHashCode4 + (c021j == null ? 0 : c021j.hashCode())) * 31;
        List<Object> list = this.extendsStruct;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.recommendInfo;
        return ((iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.buttonType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyLifeCard(title=");
        sb.append(this.title);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", schemaTitle=");
        sb.append(this.schemaTitle);
        sb.append(", groupBuyStruct=");
        sb.append(this.groupBuyStruct);
        sb.append(", billboardStruct=");
        sb.append(this.billboardStruct);
        sb.append(", extendsStruct=");
        sb.append(this.extendsStruct);
        sb.append(", recommendInfo=");
        sb.append(this.recommendInfo);
        sb.append(", buttonType=");
        sb.append(this.buttonType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C021J getBillboardStruct() {
        return this.billboardStruct;
    }

    public final int getButtonType() {
        return this.buttonType;
    }

    public final List<Object> getExtendsStruct() {
        return this.extendsStruct;
    }

    public final NearbyLifeCardGroupBuy getGroupBuyStruct() {
        return this.groupBuyStruct;
    }

    public final String getRecommendInfo() {
        return this.recommendInfo;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getSchemaTitle() {
        return this.schemaTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isExtensionValid() {
        if (this.extendsStruct != null && (!r0.isEmpty())) {
            return true;
        }
        return false;
    }

    public final boolean isBillboardValid() {
        List<Object> listLIZ;
        C021J c021j = this.billboardStruct;
        if (c021j == null || (listLIZ = c021j.LIZ()) == null || !(!listLIZ.isEmpty())) {
            return false;
        }
        return true;
    }

    public final boolean isGroupBuyValid() {
        NearbyLifeCardGroupBuy nearbyLifeCardGroupBuy = this.groupBuyStruct;
        if (nearbyLifeCardGroupBuy != null && nearbyLifeCardGroupBuy.getItems() != null && this.groupBuyStruct.getItems().size() > 1) {
            return true;
        }
        return false;
    }

    public final boolean isValid() {
        if (isGroupBuyValid() && isBillboardValid() && isExtensionValid()) {
            return true;
        }
        return false;
    }

    public NearbyLifeCard(String str, String str2, String str3, NearbyLifeCardGroupBuy nearbyLifeCardGroupBuy, C021J c021j, List<Object> list, String str4, int i) {
        this.title = str;
        this.schema = str2;
        this.schemaTitle = str3;
        this.groupBuyStruct = nearbyLifeCardGroupBuy;
        this.billboardStruct = c021j;
        this.extendsStruct = list;
        this.recommendInfo = str4;
        this.buttonType = i;
    }
}
