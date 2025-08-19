package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class LiveReservationUser extends User {

    @SerializedName("is_reserve")
    public boolean isReserve;

    @SerializedName("date_id")
    public String reserveId = "";

    @SerializedName("start_time")
    public String time = "";

    public final String getReserveId() {
        return this.reserveId;
    }

    public final String getTime() {
        return this.time;
    }

    public final boolean isReserve() {
        return this.isReserve;
    }

    @Override // com.ss.android.ugc.aweme.profile.model.User
    public int hashCode() {
        int iHashCode;
        String str = this.reserveId;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.time;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        }
        return i + iHashCode2;
    }

    public final void setReserve(boolean z) {
        this.isReserve = z;
    }

    public final void setReserveId(String str) {
        this.reserveId = str;
    }

    public final void setTime(String str) {
        this.time = str;
    }

    @Override // com.ss.android.ugc.aweme.profile.model.User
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
        if (!Intrinsics.areEqual(LiveReservationUser.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.model.LiveReservationUser");
        LiveReservationUser liveReservationUser = (LiveReservationUser) obj;
        if (Intrinsics.areEqual(this.reserveId, liveReservationUser.reserveId) && Intrinsics.areEqual(this.time, liveReservationUser.time)) {
            return true;
        }
        return false;
    }
}
