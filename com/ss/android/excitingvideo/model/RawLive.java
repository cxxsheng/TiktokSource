package com.ss.android.excitingvideo.model;

import X.C1856360yIZ;
import X.C968830bD4;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class RawLive {

    @SerializedName("cover")
    public final UrlModel cover;

    @SerializedName("extra_info")
    public final C1856360yIZ extraInfo;

    @SerializedName("id")
    public final long id;

    @SerializedName("id_str")
    public final String idStr;

    @SerializedName("owner")
    public final C968830bD4 owner;

    @SerializedName("owner_open_id")
    public final String ownerOpenId;

    @SerializedName("stream_url")
    public final StreamUrl streamUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final RawLive copy(long j, String str, String str2, String str3, UrlModel urlModel, StreamUrl streamUrl, C968830bD4 c968830bD4, C1856360yIZ c1856360yIZ) {
        return new RawLive(j, str, str2, str3, urlModel, streamUrl, c968830bD4, c1856360yIZ);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RawLive)) {
            return false;
        }
        RawLive rawLive = (RawLive) obj;
        return this.id == rawLive.id && Intrinsics.areEqual(this.idStr, rawLive.idStr) && Intrinsics.areEqual(this.ownerOpenId, rawLive.ownerOpenId) && Intrinsics.areEqual(this.title, rawLive.title) && Intrinsics.areEqual(this.cover, rawLive.cover) && Intrinsics.areEqual(this.streamUrl, rawLive.streamUrl) && Intrinsics.areEqual(this.owner, rawLive.owner) && Intrinsics.areEqual(this.extraInfo, rawLive.extraInfo);
    }

    public int hashCode() {
        long j = this.id;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.idStr;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ownerOpenId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UrlModel urlModel = this.cover;
        int iHashCode4 = (iHashCode3 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        StreamUrl streamUrl = this.streamUrl;
        int iHashCode5 = (iHashCode4 + (streamUrl == null ? 0 : streamUrl.hashCode())) * 31;
        C968830bD4 c968830bD4 = this.owner;
        int iHashCode6 = (iHashCode5 + (c968830bD4 == null ? 0 : c968830bD4.hashCode())) * 31;
        C1856360yIZ c1856360yIZ = this.extraInfo;
        return iHashCode6 + (c1856360yIZ != null ? c1856360yIZ.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RawLive(id=");
        sb.append(this.id);
        sb.append(", idStr=");
        sb.append(this.idStr);
        sb.append(", ownerOpenId=");
        sb.append(this.ownerOpenId);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", cover=");
        sb.append(this.cover);
        sb.append(", streamUrl=");
        sb.append(this.streamUrl);
        sb.append(", owner=");
        sb.append(this.owner);
        sb.append(", extraInfo=");
        sb.append(this.extraInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getCover() {
        return this.cover;
    }

    public final C1856360yIZ getExtraInfo() {
        return this.extraInfo;
    }

    public final long getId() {
        return this.id;
    }

    public final String getIdStr() {
        return this.idStr;
    }

    public final C968830bD4 getOwner() {
        return this.owner;
    }

    public final String getOwnerOpenId() {
        return this.ownerOpenId;
    }

    public final StreamUrl getStreamUrl() {
        return this.streamUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public RawLive() {
        this(0L, null, null, null, null, null, null, null);
    }

    public RawLive(long j, String str, String str2, String str3, UrlModel urlModel, StreamUrl streamUrl, C968830bD4 c968830bD4, C1856360yIZ c1856360yIZ) {
        this.id = j;
        this.idStr = str;
        this.ownerOpenId = str2;
        this.title = str3;
        this.cover = urlModel;
        this.streamUrl = streamUrl;
        this.owner = c968830bD4;
        this.extraInfo = c1856360yIZ;
    }
}
