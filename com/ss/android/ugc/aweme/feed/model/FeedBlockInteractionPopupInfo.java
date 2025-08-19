package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class FeedBlockInteractionPopupInfo implements Serializable {

    @SerializedName("buttons")
    public final List<ButtonInfo> _buttons;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String _content;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String _title;

    public final FeedBlockInteractionPopupInfo copy(String str, String str2, List<ButtonInfo> list) {
        return new FeedBlockInteractionPopupInfo(str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedBlockInteractionPopupInfo)) {
            return false;
        }
        FeedBlockInteractionPopupInfo feedBlockInteractionPopupInfo = (FeedBlockInteractionPopupInfo) obj;
        return Intrinsics.areEqual(this._title, feedBlockInteractionPopupInfo._title) && Intrinsics.areEqual(this._content, feedBlockInteractionPopupInfo._content) && Intrinsics.areEqual(this._buttons, feedBlockInteractionPopupInfo._buttons);
    }

    public int hashCode() {
        String str = this._title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this._content;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<ButtonInfo> list = this._buttons;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedBlockInteractionPopupInfo(_title=");
        sb.append(this._title);
        sb.append(", _content=");
        sb.append(this._content);
        sb.append(", _buttons=");
        sb.append(this._buttons);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public FeedBlockInteractionPopupInfo() {
        this(null, null, null);
    }

    public final String getContent() {
        String str = this._content;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getTitle() {
        String str = this._title;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final List<ButtonInfo> getButtons() {
        List<ButtonInfo> listEmptyList = this._buttons;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt___CollectionsKt.filterNotNull(listEmptyList);
    }

    public FeedBlockInteractionPopupInfo(String str) {
        this(str, null, null);
    }

    public FeedBlockInteractionPopupInfo(String str, String str2) {
        this(str, str2, null);
    }

    public FeedBlockInteractionPopupInfo(String str, String str2, List<ButtonInfo> list) {
        this._title = str;
        this._content = str2;
        this._buttons = list;
    }
}
