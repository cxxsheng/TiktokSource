package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.content;

import X.C2326121Fuh;
import X.C414240G5z;
import X.C958970axA;
import X.InterfaceC2326081Fud;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class HistoryWelcomeDataItem implements InterfaceC2326081Fud {
    public static final C2326121Fuh Companion = new Object() { // from class: X.1Fuh
    };

    @SerializedName("card_data")
    public final String cardData;

    @SerializedName("id")
    public final long id;

    @SerializedName("leading_word")
    public final C958970axA leadingWord;

    @SerializedName("module_type")
    public final String moduleType;

    @SerializedName("raw_config")
    public final C414240G5z rawConfig;

    @SerializedName("show_agree_guide")
    public final boolean showAgreeGuide;

    public final HistoryWelcomeDataItem copy(String str, C958970axA c958970axA, String str2, C414240G5z c414240G5z, boolean z, long j) {
        return new HistoryWelcomeDataItem(str, c958970axA, str2, c414240G5z, z, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HistoryWelcomeDataItem)) {
            return false;
        }
        HistoryWelcomeDataItem historyWelcomeDataItem = (HistoryWelcomeDataItem) obj;
        return Intrinsics.areEqual(this.moduleType, historyWelcomeDataItem.moduleType) && Intrinsics.areEqual(this.leadingWord, historyWelcomeDataItem.leadingWord) && Intrinsics.areEqual(this.cardData, historyWelcomeDataItem.cardData) && Intrinsics.areEqual(this.rawConfig, historyWelcomeDataItem.rawConfig) && this.showAgreeGuide == historyWelcomeDataItem.showAgreeGuide && this.id == historyWelcomeDataItem.id;
    }

    @Override // X.InterfaceC2326081Fud
    public String getMessageType() {
        return "receive_chat_welcome_msg";
    }

    public int hashCode() {
        String str = this.moduleType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C958970axA c958970axA = this.leadingWord;
        int iHashCode2 = (iHashCode + (c958970axA == null ? 0 : c958970axA.hashCode())) * 31;
        String str2 = this.cardData;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C414240G5z c414240G5z = this.rawConfig;
        int iHashCode4 = (iHashCode3 + (c414240G5z != null ? c414240G5z.hashCode() : 0)) * 31;
        int i = this.showAgreeGuide ? 1231 : 1237;
        long j = this.id;
        return ((iHashCode4 + i) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HistoryWelcomeDataItem(moduleType=");
        sb.append(this.moduleType);
        sb.append(", leadingWord=");
        sb.append(this.leadingWord);
        sb.append(", cardData=");
        sb.append(this.cardData);
        sb.append(", rawConfig=");
        sb.append(this.rawConfig);
        sb.append(", showAgreeGuide=");
        sb.append(this.showAgreeGuide);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCardData() {
        return this.cardData;
    }

    @Override // X.InterfaceC2326081Fud
    public long getId() {
        return this.id;
    }

    public final C958970axA getLeadingWord() {
        return this.leadingWord;
    }

    public final String getModuleType() {
        return this.moduleType;
    }

    public final C414240G5z getRawConfig() {
        return this.rawConfig;
    }

    public final boolean getShowAgreeGuide() {
        return this.showAgreeGuide;
    }

    public HistoryWelcomeDataItem() {
        this(null, null, null, null, false, 0L);
    }

    @Override // X.InterfaceC2326081Fud
    public String toJson(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        String json = GsonProtectorUtils.toJson(gson, this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public HistoryWelcomeDataItem(String str, C958970axA c958970axA, String str2, C414240G5z c414240G5z, boolean z, long j) {
        this.moduleType = str;
        this.leadingWord = c958970axA;
        this.cardData = str2;
        this.rawConfig = c414240G5z;
        this.showAgreeGuide = z;
        this.id = j;
    }
}
