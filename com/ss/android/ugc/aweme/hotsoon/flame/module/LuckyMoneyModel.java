package com.ss.android.ugc.aweme.hotsoon.flame.module;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LuckyMoneyModel implements Serializable {

    @SerializedName("back_close")
    public final boolean backClose;

    @SerializedName("cover")
    public final LuckyMoneyCoverModel cover;

    @SerializedName("log_extra")
    public final Map<String, String> logExtra;

    @SerializedName("lottery_page_type")
    public final int lotteryPageType;

    @SerializedName("send_message_name")
    public final String name;

    @SerializedName("popup_name")
    public final String popupName;

    @SerializedName("show_guide")
    public final boolean showGuide;

    @SerializedName("token")
    public final String token;

    public final LuckyMoneyModel copy(String str, LuckyMoneyCoverModel luckyMoneyCoverModel, String str2, Map<String, String> map, int i, String str3, boolean z, boolean z2) {
        return new LuckyMoneyModel(str, luckyMoneyCoverModel, str2, map, i, str3, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LuckyMoneyModel)) {
            return false;
        }
        LuckyMoneyModel luckyMoneyModel = (LuckyMoneyModel) obj;
        return Intrinsics.areEqual(this.popupName, luckyMoneyModel.popupName) && Intrinsics.areEqual(this.cover, luckyMoneyModel.cover) && Intrinsics.areEqual(this.token, luckyMoneyModel.token) && Intrinsics.areEqual(this.logExtra, luckyMoneyModel.logExtra) && this.lotteryPageType == luckyMoneyModel.lotteryPageType && Intrinsics.areEqual(this.name, luckyMoneyModel.name) && this.showGuide == luckyMoneyModel.showGuide && this.backClose == luckyMoneyModel.backClose;
    }

    public int hashCode() {
        String str = this.popupName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        LuckyMoneyCoverModel luckyMoneyCoverModel = this.cover;
        int iHashCode2 = (iHashCode + (luckyMoneyCoverModel == null ? 0 : luckyMoneyCoverModel.hashCode())) * 31;
        String str2 = this.token;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.logExtra;
        int iHashCode4 = (((iHashCode3 + (map == null ? 0 : map.hashCode())) * 31) + this.lotteryPageType) * 31;
        String str3 = this.name;
        return ((((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.showGuide ? 1231 : 1237)) * 31) + (this.backClose ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LuckyMoneyModel(popupName=");
        sb.append(this.popupName);
        sb.append(", cover=");
        sb.append(this.cover);
        sb.append(", token=");
        sb.append(this.token);
        sb.append(", logExtra=");
        sb.append(this.logExtra);
        sb.append(", lotteryPageType=");
        sb.append(this.lotteryPageType);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", showGuide=");
        sb.append(this.showGuide);
        sb.append(", backClose=");
        sb.append(this.backClose);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getBackClose() {
        return this.backClose;
    }

    public final LuckyMoneyCoverModel getCover() {
        return this.cover;
    }

    public final Map<String, String> getLogExtra() {
        return this.logExtra;
    }

    public final int getLotteryPageType() {
        return this.lotteryPageType;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPopupName() {
        return this.popupName;
    }

    public final boolean getShowGuide() {
        return this.showGuide;
    }

    public final String getToken() {
        return this.token;
    }

    public LuckyMoneyModel() {
        this("", null, "", null, 0, "", false, false);
    }

    public LuckyMoneyModel(String str, LuckyMoneyCoverModel luckyMoneyCoverModel, String str2, Map<String, String> map, int i, String str3, boolean z, boolean z2) {
        this.popupName = str;
        this.cover = luckyMoneyCoverModel;
        this.token = str2;
        this.logExtra = map;
        this.lotteryPageType = i;
        this.name = str3;
        this.showGuide = z;
        this.backClose = z2;
    }
}
