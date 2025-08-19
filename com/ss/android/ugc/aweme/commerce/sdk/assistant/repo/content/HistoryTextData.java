package com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content;

import X.C21294118Eu;
import X.InterfaceC2326081Fud;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class HistoryTextData implements InterfaceC2326081Fud {
    public static final C21294118Eu Companion = new Object() { // from class: X.18Eu
    };

    @SerializedName("id")
    public final long id;

    @SerializedName("text")
    public final String text;

    public final HistoryTextData copy(String str, long j) {
        return new HistoryTextData(str, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HistoryTextData)) {
            return false;
        }
        HistoryTextData historyTextData = (HistoryTextData) obj;
        return Intrinsics.areEqual(this.text, historyTextData.text) && this.id == historyTextData.id;
    }

    @Override // X.InterfaceC2326081Fud
    public String getMessageType() {
        return "simple_text";
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.id;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HistoryTextData(text=");
        sb.append(this.text);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC2326081Fud
    public long getId() {
        return this.id;
    }

    public final String getText() {
        return this.text;
    }

    public HistoryTextData() {
        this(null, 0L);
    }

    @Override // X.InterfaceC2326081Fud
    public String toJson(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        String json = GsonProtectorUtils.toJson(gson, this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public HistoryTextData(String str, long j) {
        this.text = str;
        this.id = j;
    }
}
