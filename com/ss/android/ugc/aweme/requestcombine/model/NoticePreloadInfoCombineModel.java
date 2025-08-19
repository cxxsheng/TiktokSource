package com.ss.android.ugc.aweme.requestcombine.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticePreloadConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class NoticePreloadInfoCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public NoticePreloadConfig noticePreloadInfo;

    public final NoticePreloadInfoCombineModel copy(NoticePreloadConfig noticePreloadConfig) {
        return new NoticePreloadInfoCombineModel(noticePreloadConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NoticePreloadInfoCombineModel) && Intrinsics.areEqual(this.noticePreloadInfo, ((NoticePreloadInfoCombineModel) obj).noticePreloadInfo);
    }

    public int hashCode() {
        NoticePreloadConfig noticePreloadConfig = this.noticePreloadInfo;
        if (noticePreloadConfig == null) {
            return 0;
        }
        return noticePreloadConfig.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticePreloadInfoCombineModel(noticePreloadInfo=");
        sb.append(this.noticePreloadInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final NoticePreloadConfig getNoticePreloadInfo() {
        return this.noticePreloadInfo;
    }

    public NoticePreloadInfoCombineModel() {
        this(null);
    }

    public final void setNoticePreloadInfo(NoticePreloadConfig noticePreloadConfig) {
        this.noticePreloadInfo = noticePreloadConfig;
    }

    public NoticePreloadInfoCombineModel(NoticePreloadConfig noticePreloadConfig) {
        this.noticePreloadInfo = noticePreloadConfig;
    }
}
