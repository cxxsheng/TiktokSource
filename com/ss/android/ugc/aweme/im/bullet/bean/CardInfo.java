package com.ss.android.ugc.aweme.im.bullet.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class CardInfo implements Serializable {

    @SerializedName("card_id")
    public final String cardId;

    @SerializedName("card_key")
    public final String cardKey;

    @SerializedName("card_type")
    public final String cardType;

    @SerializedName("scene_type")
    public final String sceneType;

    public final CardInfo copy(String str, String str2, String str3, String str4) {
        return new CardInfo(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CardInfo)) {
            return false;
        }
        CardInfo cardInfo = (CardInfo) obj;
        return Intrinsics.areEqual(this.cardType, cardInfo.cardType) && Intrinsics.areEqual(this.cardKey, cardInfo.cardKey) && Intrinsics.areEqual(this.sceneType, cardInfo.sceneType) && Intrinsics.areEqual(this.cardId, cardInfo.cardId);
    }

    public int hashCode() {
        String str = this.cardType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cardKey;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sceneType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cardId;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardInfo(cardType=");
        sb.append(this.cardType);
        sb.append(", cardKey=");
        sb.append(this.cardKey);
        sb.append(", sceneType=");
        sb.append(this.sceneType);
        sb.append(", cardId=");
        sb.append(this.cardId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final String getCardKey() {
        return this.cardKey;
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final String getSceneType() {
        return this.sceneType;
    }

    public CardInfo(String str, String str2, String str3, String str4) {
        this.cardType = str;
        this.cardKey = str2;
        this.sceneType = str3;
        this.cardId = str4;
    }
}
