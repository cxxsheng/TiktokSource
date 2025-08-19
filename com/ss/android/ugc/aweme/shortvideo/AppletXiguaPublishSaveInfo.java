package com.ss.android.ugc.aweme.shortvideo;

import O.O;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AppletXiguaPublishSaveInfo implements Serializable {

    @SerializedName("cover_Path")
    public String coverPath;

    @SerializedName("cover_type")
    public String coverType;

    @SerializedName("douyin_uid")
    public String douyinUid;

    @SerializedName("enter_from")
    public String enterFrom;

    @SerializedName("enter_time")
    public long enterTime;

    @SerializedName("exclusive_open")
    public boolean exclusiveOpen;

    @SerializedName("incentive_user")
    public int incentiveUser;

    @SerializedName("is_exclusive")
    public int isExclusive;

    @SerializedName("is_original")
    public boolean isOriginal;

    @SerializedName("original_open")
    public boolean originalOpen;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("title_edit")
    public String titleEdit;

    @SerializedName("type")
    public String type;

    @SerializedName("video_original_status")
    public int videoOriginalStatus;

    @SerializedName("xigua_uid")
    public String xiguaUid;

    public final AppletXiguaPublishSaveInfo copy(int i, boolean z, int i2, String xiguaUid, String douyinUid, String enterFrom, String type, boolean z2, boolean z3, String title, String coverPath, String coverType, String titleEdit, long j, int i3) {
        Intrinsics.checkNotNullParameter(xiguaUid, "xiguaUid");
        Intrinsics.checkNotNullParameter(douyinUid, "douyinUid");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(coverPath, "coverPath");
        Intrinsics.checkNotNullParameter(coverType, "coverType");
        Intrinsics.checkNotNullParameter(titleEdit, "titleEdit");
        return new AppletXiguaPublishSaveInfo(i, z, i2, xiguaUid, douyinUid, enterFrom, type, z2, z3, title, coverPath, coverType, titleEdit, j, i3);
    }

    public String toString() {
        return O.C("AppletXiguaPublishSaveInfo(incentiveUser=", Integer.valueOf(this.incentiveUser), ", isOriginal=", Boolean.valueOf(this.isOriginal), ", isExclusive=", Integer.valueOf(this.isExclusive), ", xiguaUid=", this.xiguaUid, ", douyinUid=", this.douyinUid, ", enterFrom=", this.enterFrom, ", type=", this.type, ", originalOpen=", Boolean.valueOf(this.originalOpen), ", exclusiveOpen=", Boolean.valueOf(this.exclusiveOpen), ", title=", this.title, ", coverPath=", this.coverPath, ", coverType=", this.coverType, ", titleEdit=", this.titleEdit, ", enterTime=", Long.valueOf(this.enterTime), ", videoOriginalStatus=", Integer.valueOf(this.videoOriginalStatus), ')');
    }

    public final String getCoverPath() {
        return this.coverPath;
    }

    public final String getCoverType() {
        return this.coverType;
    }

    public final String getDouyinUid() {
        return this.douyinUid;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final long getEnterTime() {
        return this.enterTime;
    }

    public final boolean getExclusiveOpen() {
        return this.exclusiveOpen;
    }

    public final int getIncentiveUser() {
        return this.incentiveUser;
    }

    public final boolean getOriginalOpen() {
        return this.originalOpen;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleEdit() {
        return this.titleEdit;
    }

    public final String getType() {
        return this.type;
    }

    public final int getVideoOriginalStatus() {
        return this.videoOriginalStatus;
    }

    public final String getXiguaUid() {
        return this.xiguaUid;
    }

    public final int isExclusive() {
        return this.isExclusive;
    }

    public final boolean isOriginal() {
        return this.isOriginal;
    }

    public AppletXiguaPublishSaveInfo() {
        this(0, false, 0, "", "", "", "", false, false, "", "", "", "", 0L, 0);
    }

    public int hashCode() {
        int i;
        int i2;
        int i3 = this.incentiveUser * 31;
        int i4 = 1231;
        if (this.isOriginal) {
            i = 1231;
        } else {
            i = 1237;
        }
        int iHashCode = (((((((((((i3 + i) * 31) + this.isExclusive) * 31) + this.xiguaUid.hashCode()) * 31) + this.douyinUid.hashCode()) * 31) + this.enterFrom.hashCode()) * 31) + this.type.hashCode()) * 31;
        if (this.originalOpen) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        int i5 = (iHashCode + i2) * 31;
        if (!this.exclusiveOpen) {
            i4 = 1237;
        }
        return ((((i5 + i4) * 31) + this.title.hashCode()) * 31) + this.coverPath.hashCode();
    }

    public final void setEnterTime(long j) {
        this.enterTime = j;
    }

    public final void setExclusive(int i) {
        this.isExclusive = i;
    }

    public final void setExclusiveOpen(boolean z) {
        this.exclusiveOpen = z;
    }

    public final void setIncentiveUser(int i) {
        this.incentiveUser = i;
    }

    public final void setOriginal(boolean z) {
        this.isOriginal = z;
    }

    public final void setOriginalOpen(boolean z) {
        this.originalOpen = z;
    }

    public final void setVideoOriginalStatus(int i) {
        this.videoOriginalStatus = i;
    }

    public final void setCoverPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.coverPath = str;
    }

    public final void setCoverType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.coverType = str;
    }

    public final void setDouyinUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.douyinUid = str;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setTitleEdit(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.titleEdit = str;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    public final void setXiguaUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.xiguaUid = str;
    }

    public final boolean equalsWithoutTitle(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(AppletXiguaPublishSaveInfo.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.AppletXiguaPublishSaveInfo");
        AppletXiguaPublishSaveInfo appletXiguaPublishSaveInfo = (AppletXiguaPublishSaveInfo) obj;
        if (this.incentiveUser == appletXiguaPublishSaveInfo.incentiveUser && this.isOriginal == appletXiguaPublishSaveInfo.isOriginal && this.isExclusive == appletXiguaPublishSaveInfo.isExclusive && Intrinsics.areEqual(this.xiguaUid, appletXiguaPublishSaveInfo.xiguaUid) && Intrinsics.areEqual(this.douyinUid, appletXiguaPublishSaveInfo.douyinUid) && Intrinsics.areEqual(this.enterFrom, appletXiguaPublishSaveInfo.enterFrom) && Intrinsics.areEqual(this.type, appletXiguaPublishSaveInfo.type) && this.originalOpen == appletXiguaPublishSaveInfo.originalOpen && this.exclusiveOpen == appletXiguaPublishSaveInfo.exclusiveOpen && Intrinsics.areEqual(this.coverPath, appletXiguaPublishSaveInfo.coverPath)) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(AppletXiguaPublishSaveInfo.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.AppletXiguaPublishSaveInfo");
        AppletXiguaPublishSaveInfo appletXiguaPublishSaveInfo = (AppletXiguaPublishSaveInfo) obj;
        if (this.incentiveUser == appletXiguaPublishSaveInfo.incentiveUser && this.isOriginal == appletXiguaPublishSaveInfo.isOriginal && this.isExclusive == appletXiguaPublishSaveInfo.isExclusive && Intrinsics.areEqual(this.xiguaUid, appletXiguaPublishSaveInfo.xiguaUid) && Intrinsics.areEqual(this.douyinUid, appletXiguaPublishSaveInfo.douyinUid) && Intrinsics.areEqual(this.enterFrom, appletXiguaPublishSaveInfo.enterFrom) && Intrinsics.areEqual(this.type, appletXiguaPublishSaveInfo.type) && this.originalOpen == appletXiguaPublishSaveInfo.originalOpen && this.exclusiveOpen == appletXiguaPublishSaveInfo.exclusiveOpen && Intrinsics.areEqual(this.title, appletXiguaPublishSaveInfo.title) && Intrinsics.areEqual(this.coverPath, appletXiguaPublishSaveInfo.coverPath)) {
            return true;
        }
        return false;
    }

    public AppletXiguaPublishSaveInfo(int i, boolean z, int i2, String xiguaUid, String douyinUid, String enterFrom, String type, boolean z2, boolean z3, String title, String coverPath, String coverType, String titleEdit, long j, int i3) {
        Intrinsics.checkNotNullParameter(xiguaUid, "xiguaUid");
        Intrinsics.checkNotNullParameter(douyinUid, "douyinUid");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(coverPath, "coverPath");
        Intrinsics.checkNotNullParameter(coverType, "coverType");
        Intrinsics.checkNotNullParameter(titleEdit, "titleEdit");
        this.incentiveUser = i;
        this.isOriginal = z;
        this.isExclusive = i2;
        this.xiguaUid = xiguaUid;
        this.douyinUid = douyinUid;
        this.enterFrom = enterFrom;
        this.type = type;
        this.originalOpen = z2;
        this.exclusiveOpen = z3;
        this.title = title;
        this.coverPath = coverPath;
        this.coverType = coverType;
        this.titleEdit = titleEdit;
        this.enterTime = j;
        this.videoOriginalStatus = i3;
    }
}
