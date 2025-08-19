package com.ss.android.ugc.aweme.visionsearch.model.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class Room implements Serializable {

    @SerializedName("cover")
    public final com.ss.android.ugc.aweme.base.model.UrlModel cover;

    @SerializedName("id")
    public long id;

    @SerializedName("id_str")
    public String idStr;

    @SerializedName("owner")
    public final LiveUser owner;

    @SerializedName("owner_user_id")
    public long ownerUserID;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("user_count")
    public int userCount;

    public final Room copy(long j, String idStr, String title, long j2, int i, LiveUser liveUser, com.ss.android.ugc.aweme.base.model.UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(idStr, "idStr");
        Intrinsics.checkNotNullParameter(title, "title");
        return new Room(j, idStr, title, j2, i, liveUser, urlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Room)) {
            return false;
        }
        Room room = (Room) obj;
        return this.id == room.id && Intrinsics.areEqual(this.idStr, room.idStr) && Intrinsics.areEqual(this.title, room.title) && this.ownerUserID == room.ownerUserID && this.userCount == room.userCount && Intrinsics.areEqual(this.owner, room.owner) && Intrinsics.areEqual(this.cover, room.cover);
    }

    public int hashCode() {
        long j = this.id;
        int iHashCode = ((((((int) (j ^ (j >>> 32))) * 31) + this.idStr.hashCode()) * 31) + this.title.hashCode()) * 31;
        long j2 = this.ownerUserID;
        int i = (((iHashCode + ((int) ((j2 >>> 32) ^ j2))) * 31) + this.userCount) * 31;
        LiveUser liveUser = this.owner;
        int iHashCode2 = (i + (liveUser == null ? 0 : liveUser.hashCode())) * 31;
        com.ss.android.ugc.aweme.base.model.UrlModel urlModel = this.cover;
        return iHashCode2 + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Room(id=");
        sb.append(this.id);
        sb.append(", idStr=");
        sb.append(this.idStr);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", ownerUserID=");
        sb.append(this.ownerUserID);
        sb.append(", userCount=");
        sb.append(this.userCount);
        sb.append(", owner=");
        sb.append(this.owner);
        sb.append(", cover=");
        sb.append(this.cover);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final com.ss.android.ugc.aweme.base.model.UrlModel getCover() {
        return this.cover;
    }

    public final long getId() {
        return this.id;
    }

    public final String getIdStr() {
        return this.idStr;
    }

    public final LiveUser getOwner() {
        return this.owner;
    }

    public final long getOwnerUserID() {
        return this.ownerUserID;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getUserCount() {
        return this.userCount;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setOwnerUserID(long j) {
        this.ownerUserID = j;
    }

    public final void setUserCount(int i) {
        this.userCount = i;
    }

    public final void setIdStr(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.idStr = str;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public Room(long j, String idStr, String title, long j2, int i, LiveUser liveUser, com.ss.android.ugc.aweme.base.model.UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(idStr, "idStr");
        Intrinsics.checkNotNullParameter(title, "title");
        this.id = j;
        this.idStr = idStr;
        this.title = title;
        this.ownerUserID = j2;
        this.userCount = i;
        this.owner = liveUser;
        this.cover = urlModel;
    }
}
