package com.ss.android.ugc.aweme.share.command;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommandAiSearchInfo implements Serializable {

    @SerializedName("cover")
    public final UrlModel cover;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final CommandAiSearchInfo copy(UrlModel urlModel, String str) {
        return new CommandAiSearchInfo(urlModel, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommandAiSearchInfo)) {
            return false;
        }
        CommandAiSearchInfo commandAiSearchInfo = (CommandAiSearchInfo) obj;
        return Intrinsics.areEqual(this.cover, commandAiSearchInfo.cover) && Intrinsics.areEqual(this.title, commandAiSearchInfo.title);
    }

    public int hashCode() {
        UrlModel urlModel = this.cover;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.title;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommandAiSearchInfo(cover=");
        sb.append(this.cover);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getCover() {
        return this.cover;
    }

    public final String getTitle() {
        return this.title;
    }

    public CommandAiSearchInfo() {
        this(null, "");
    }

    public CommandAiSearchInfo(UrlModel urlModel, String str) {
        this.cover = urlModel;
        this.title = str;
    }
}
