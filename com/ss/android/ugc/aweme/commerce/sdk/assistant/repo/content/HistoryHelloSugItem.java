package com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content;

import X.C2326131Fui;
import X.InterfaceC2326081Fud;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class HistoryHelloSugItem implements InterfaceC2326081Fud {
    public static final C2326131Fui Companion = new Object() { // from class: X.1Fui
    };

    @SerializedName("id")
    public final long id;

    @SerializedName("sug_list")
    public final List<HistoryHelloSugData> list;

    @SerializedName("module_type")
    public final String moduleType;

    @SerializedName("show_agree_guide")
    public final boolean showAgreeGuide;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("welcome_info")
    public final List<HistoryWelcomeInfoData> welcomeInfo;

    public final HistoryHelloSugItem copy(String str, String str2, List<HistoryHelloSugData> list, List<HistoryWelcomeInfoData> list2, boolean z, long j) {
        return new HistoryHelloSugItem(str, str2, list, list2, z, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HistoryHelloSugItem)) {
            return false;
        }
        HistoryHelloSugItem historyHelloSugItem = (HistoryHelloSugItem) obj;
        return Intrinsics.areEqual(this.title, historyHelloSugItem.title) && Intrinsics.areEqual(this.moduleType, historyHelloSugItem.moduleType) && Intrinsics.areEqual(this.list, historyHelloSugItem.list) && Intrinsics.areEqual(this.welcomeInfo, historyHelloSugItem.welcomeInfo) && this.showAgreeGuide == historyHelloSugItem.showAgreeGuide && this.id == historyHelloSugItem.id;
    }

    @Override // X.InterfaceC2326081Fud
    public String getMessageType() {
        return "hello_sug";
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.moduleType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<HistoryHelloSugData> list = this.list;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<HistoryWelcomeInfoData> list2 = this.welcomeInfo;
        int iHashCode4 = (iHashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31;
        int i = this.showAgreeGuide ? 1231 : 1237;
        long j = this.id;
        return ((iHashCode4 + i) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HistoryHelloSugItem(title=");
        sb.append(this.title);
        sb.append(", moduleType=");
        sb.append(this.moduleType);
        sb.append(", list=");
        sb.append(this.list);
        sb.append(", welcomeInfo=");
        sb.append(this.welcomeInfo);
        sb.append(", showAgreeGuide=");
        sb.append(this.showAgreeGuide);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC2326081Fud
    public long getId() {
        return this.id;
    }

    public final List<HistoryHelloSugData> getList() {
        return this.list;
    }

    public final String getModuleType() {
        return this.moduleType;
    }

    public final boolean getShowAgreeGuide() {
        return this.showAgreeGuide;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<HistoryWelcomeInfoData> getWelcomeInfo() {
        return this.welcomeInfo;
    }

    public HistoryHelloSugItem() {
        this(null, null, null, null, false, 0L);
    }

    @Override // X.InterfaceC2326081Fud
    public String toJson(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        String json = GsonProtectorUtils.toJson(gson, this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public HistoryHelloSugItem(String str, String str2, List<HistoryHelloSugData> list, List<HistoryWelcomeInfoData> list2, boolean z, long j) {
        this.title = str;
        this.moduleType = str2;
        this.list = list;
        this.welcomeInfo = list2;
        this.showAgreeGuide = z;
        this.id = j;
    }
}
