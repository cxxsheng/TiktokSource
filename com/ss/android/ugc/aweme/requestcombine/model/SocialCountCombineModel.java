package com.ss.android.ugc.aweme.requestcombine.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SocialCountCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public NoticeList noticeList;

    private Object[] getObjects() {
        return new Object[]{this.noticeList};
    }

    public final SocialCountCombineModel copy(NoticeList noticeList) {
        Intrinsics.checkNotNullParameter(noticeList, "noticeList");
        return new SocialCountCombineModel(noticeList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SocialCountCombineModel) {
            return CheckNpe.checkEqual(((SocialCountCombineModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SocialCountCombineModel:%s", getObjects());
    }

    public final NoticeList getNoticeList() {
        return this.noticeList;
    }

    public final void setNoticeList(NoticeList noticeList) {
        Intrinsics.checkNotNullParameter(noticeList, "<set-?>");
        this.noticeList = noticeList;
    }

    public SocialCountCombineModel(NoticeList noticeList) {
        Intrinsics.checkNotNullParameter(noticeList, "noticeList");
        this.noticeList = noticeList;
    }
}
