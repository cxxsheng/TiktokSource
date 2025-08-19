package com.ss.android.ugc.gamora.editor.text.content;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TextContentData implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("interact_info")
    public final List<InteractInfo> interactInfo;

    @SerializedName("is_modified")
    public final boolean isModify;

    @SerializedName("text_content")
    public String textContent;

    public final TextContentData copy(String str, boolean z, List<InteractInfo> list, String str2) {
        return new TextContentData(str, z, list, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextContentData)) {
            return false;
        }
        TextContentData textContentData = (TextContentData) obj;
        return Intrinsics.areEqual(this.content, textContentData.content) && this.isModify == textContentData.isModify && Intrinsics.areEqual(this.interactInfo, textContentData.interactInfo) && Intrinsics.areEqual(this.textContent, textContentData.textContent);
    }

    public int hashCode() {
        String str = this.content;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.isModify ? 1231 : 1237)) * 31;
        List<InteractInfo> list = this.interactInfo;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.textContent;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextContentData(content=");
        sb.append(this.content);
        sb.append(", isModify=");
        sb.append(this.isModify);
        sb.append(", interactInfo=");
        sb.append(this.interactInfo);
        sb.append(", textContent=");
        sb.append(this.textContent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContent() {
        return this.content;
    }

    public final List<InteractInfo> getInteractInfo() {
        return this.interactInfo;
    }

    public final String getTextContent() {
        return this.textContent;
    }

    public final boolean isModify() {
        return this.isModify;
    }

    public TextContentData() {
        this("", false, CollectionsKt__CollectionsKt.emptyList(), "");
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setTextContent(String str) {
        this.textContent = str;
    }

    public TextContentData(String str, boolean z, List<InteractInfo> list, String str2) {
        this.content = str;
        this.isModify = z;
        this.interactInfo = list;
        this.textContent = str2;
    }
}
