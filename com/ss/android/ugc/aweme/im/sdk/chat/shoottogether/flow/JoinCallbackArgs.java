package com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.model.ShootTogetherMob;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class JoinCallbackArgs implements Serializable {

    @SerializedName(Constants.APP_ID)
    public final Integer appId;

    @SerializedName("conv_short_id")
    public final Long convShortId;

    @SerializedName("server_msg_id")
    public final Long serverMsgId;

    @SerializedName("track")
    public final ShootTogetherMob track;

    public final JoinCallbackArgs copy(Long l, Long l2, Integer num, ShootTogetherMob shootTogetherMob) {
        return new JoinCallbackArgs(l, l2, num, shootTogetherMob);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JoinCallbackArgs)) {
            return false;
        }
        JoinCallbackArgs joinCallbackArgs = (JoinCallbackArgs) obj;
        return Intrinsics.areEqual(this.convShortId, joinCallbackArgs.convShortId) && Intrinsics.areEqual(this.serverMsgId, joinCallbackArgs.serverMsgId) && Intrinsics.areEqual(this.appId, joinCallbackArgs.appId) && Intrinsics.areEqual(this.track, joinCallbackArgs.track);
    }

    public int hashCode() {
        Long l = this.convShortId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.serverMsgId;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.appId;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        ShootTogetherMob shootTogetherMob = this.track;
        return iHashCode3 + (shootTogetherMob != null ? shootTogetherMob.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JoinCallbackArgs(convShortId=");
        sb.append(this.convShortId);
        sb.append(", serverMsgId=");
        sb.append(this.serverMsgId);
        sb.append(", appId=");
        sb.append(this.appId);
        sb.append(", track=");
        sb.append(this.track);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getAppId() {
        return this.appId;
    }

    public final Long getConvShortId() {
        return this.convShortId;
    }

    public final Long getServerMsgId() {
        return this.serverMsgId;
    }

    public final ShootTogetherMob getTrack() {
        return this.track;
    }

    public JoinCallbackArgs(Long l, Long l2, Integer num, ShootTogetherMob shootTogetherMob) {
        this.convShortId = l;
        this.serverMsgId = l2;
        this.appId = num;
        this.track = shootTogetherMob;
    }
}
