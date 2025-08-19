package com.ss.android.ugc.aweme.ad.download.push;

import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class DownloadInnerPushContent extends BannerInfo {
    public final String actionText;
    public final long cid;
    public final String des;
    public final String downloadUrl;
    public final String imageUrl;
    public final String logExtra;
    public final String title;
    public final int type;

    public final DownloadInnerPushContent copy(String imageUrl, String title, String des, String actionText, int i, String downloadUrl, long j, String logExtra) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(des, "des");
        Intrinsics.checkNotNullParameter(actionText, "actionText");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        return new DownloadInnerPushContent(imageUrl, title, des, actionText, i, downloadUrl, j, logExtra);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DownloadInnerPushContent) {
            return CheckNpe.checkEqual(((DownloadInnerPushContent) obj).getObjects(), getObjects());
        }
        return false;
    }

    public final Object[] getObjects() {
        return new Object[]{this.imageUrl, this.title, this.des, this.actionText, Integer.valueOf(this.type), this.downloadUrl, Long.valueOf(this.cid), this.logExtra};
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DownloadInnerPushContent:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getActionText() {
        return this.actionText;
    }

    public final long getCid() {
        return this.cid;
    }

    public final String getDes() {
        return this.des;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public DownloadInnerPushContent(String imageUrl, String title, String des, String actionText, int i, String downloadUrl, long j, String logExtra) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(des, "des");
        Intrinsics.checkNotNullParameter(actionText, "actionText");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        this.imageUrl = imageUrl;
        this.title = title;
        this.des = des;
        this.actionText = actionText;
        this.type = i;
        this.downloadUrl = downloadUrl;
        this.cid = j;
        this.logExtra = logExtra;
    }
}
