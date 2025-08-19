package com.ss.android.ugc.aweme.innerpush.api.banner;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ChatIconRes {
    public Integer bgDrawableId;
    public CharSequence mainText;
    public Integer textSize;
    public String url;

    /* JADX WARN: Multi-variable type inference failed */
    public ChatIconRes() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 15, 0 == true ? 1 : 0);
    }

    public final ChatIconRes copy(CharSequence charSequence, String str, Integer num, Integer num2) {
        return new ChatIconRes(charSequence, str, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatIconRes)) {
            return false;
        }
        ChatIconRes chatIconRes = (ChatIconRes) obj;
        return Intrinsics.areEqual(this.mainText, chatIconRes.mainText) && Intrinsics.areEqual(this.url, chatIconRes.url) && Intrinsics.areEqual(this.bgDrawableId, chatIconRes.bgDrawableId) && Intrinsics.areEqual(this.textSize, chatIconRes.textSize);
    }

    public int hashCode() {
        CharSequence charSequence = this.mainText;
        int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
        String str = this.url;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.bgDrawableId;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.textSize;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatIconRes(mainText=");
        sb.append((Object) this.mainText);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", bgDrawableId=");
        sb.append(this.bgDrawableId);
        sb.append(", textSize=");
        sb.append(this.textSize);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getBgDrawableId() {
        return this.bgDrawableId;
    }

    public final CharSequence getMainText() {
        return this.mainText;
    }

    public final Integer getTextSize() {
        return this.textSize;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setBgDrawableId(Integer num) {
        this.bgDrawableId = num;
    }

    public final void setMainText(CharSequence charSequence) {
        this.mainText = charSequence;
    }

    public final void setTextSize(Integer num) {
        this.textSize = num;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public ChatIconRes(CharSequence charSequence, String str, Integer num, Integer num2) {
        this.mainText = charSequence;
        this.url = str;
        this.bgDrawableId = num;
        this.textSize = num2;
    }

    public /* synthetic */ ChatIconRes(CharSequence charSequence, String str, Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : charSequence, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2);
    }
}
