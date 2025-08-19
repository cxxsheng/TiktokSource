package com.ss.android.ugc.aweme.hamlet.impl.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class NotificationInfo {
    public final String channelName;
    public final String contentText;
    public final String contentTitle;
    public final String worldName;

    public final NotificationInfo copy(String channelName, String contentTitle, String contentText, String str) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(contentTitle, "contentTitle");
        Intrinsics.checkNotNullParameter(contentText, "contentText");
        return new NotificationInfo(channelName, contentTitle, contentText, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationInfo)) {
            return false;
        }
        NotificationInfo notificationInfo = (NotificationInfo) obj;
        return Intrinsics.areEqual(this.channelName, notificationInfo.channelName) && Intrinsics.areEqual(this.contentTitle, notificationInfo.contentTitle) && Intrinsics.areEqual(this.contentText, notificationInfo.contentText) && Intrinsics.areEqual(this.worldName, notificationInfo.worldName);
    }

    public int hashCode() {
        int iHashCode = ((((this.channelName.hashCode() * 31) + this.contentTitle.hashCode()) * 31) + this.contentText.hashCode()) * 31;
        String str = this.worldName;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NotificationInfo(channelName=");
        sb.append(this.channelName);
        sb.append(", contentTitle=");
        sb.append(this.contentTitle);
        sb.append(", contentText=");
        sb.append(this.contentText);
        sb.append(", worldName=");
        sb.append(this.worldName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final String getContentText() {
        return this.contentText;
    }

    public final String getContentTitle() {
        return this.contentTitle;
    }

    public final String getWorldName() {
        return this.worldName;
    }

    public NotificationInfo(String channelName, String contentTitle, String contentText, String str) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(contentTitle, "contentTitle");
        Intrinsics.checkNotNullParameter(contentText, "contentText");
        this.channelName = channelName;
        this.contentTitle = contentTitle;
        this.contentText = contentText;
        this.worldName = str;
    }
}
