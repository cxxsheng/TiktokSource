package com.ss.android.ugc.aweme.socialnotice.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ContentWithIconStruct implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("icon_index")
    public final List<IconWithIndexStruct> iconIndexModel;

    public final ContentWithIconStruct copy(String str, List<IconWithIndexStruct> list) {
        return new ContentWithIconStruct(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContentWithIconStruct)) {
            return false;
        }
        ContentWithIconStruct contentWithIconStruct = (ContentWithIconStruct) obj;
        return Intrinsics.areEqual(this.content, contentWithIconStruct.content) && Intrinsics.areEqual(this.iconIndexModel, contentWithIconStruct.iconIndexModel);
    }

    public int hashCode() {
        String str = this.content;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<IconWithIndexStruct> list = this.iconIndexModel;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContentWithIconStruct(content=");
        sb.append(this.content);
        sb.append(", iconIndexModel=");
        sb.append(this.iconIndexModel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContent() {
        return this.content;
    }

    public final List<IconWithIndexStruct> getIconIndexModel() {
        return this.iconIndexModel;
    }

    public ContentWithIconStruct(String str, List<IconWithIndexStruct> list) {
        this.content = str;
        this.iconIndexModel = list;
    }
}
