package com.ss.android.ugc.aweme.bizmodule.diamond.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class NearbyTopUserCard {

    @SerializedName("nearby_active_status")
    public final int activeStatus;

    @SerializedName("sub_title")
    public final List<String> subTitles;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("user")
    public final User user;

    public final NearbyTopUserCard copy(int i, String str, List<String> list, User user) {
        return new NearbyTopUserCard(i, str, list, user);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyTopUserCard)) {
            return false;
        }
        NearbyTopUserCard nearbyTopUserCard = (NearbyTopUserCard) obj;
        return this.activeStatus == nearbyTopUserCard.activeStatus && Intrinsics.areEqual(this.title, nearbyTopUserCard.title) && Intrinsics.areEqual(this.subTitles, nearbyTopUserCard.subTitles) && Intrinsics.areEqual(this.user, nearbyTopUserCard.user);
    }

    public int hashCode() {
        int i = this.activeStatus * 31;
        String str = this.title;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.subTitles;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        User user = this.user;
        return iHashCode2 + (user != null ? user.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyTopUserCard(activeStatus=");
        sb.append(this.activeStatus);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", subTitles=");
        sb.append(this.subTitles);
        sb.append(", user=");
        sb.append(this.user);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getActiveStatus() {
        return this.activeStatus;
    }

    public final List<String> getSubTitles() {
        return this.subTitles;
    }

    public final String getTitle() {
        return this.title;
    }

    public final User getUser() {
        return this.user;
    }

    public NearbyTopUserCard() {
        this(-1, null, null, null);
    }

    public NearbyTopUserCard(int i, String str, List<String> list, User user) {
        this.activeStatus = i;
        this.title = str;
        this.subTitles = list;
        this.user = user;
    }
}
