package com.ss.android.ugc.aweme.feed.model.utils;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes44.dex */
public final class AwemeStatusUtils {
    public static final AwemeStatusUtils INSTANCE = new AwemeStatusUtils();
    public static final Map<Integer, StatusStruct> statusFlatMap = MapsKt__MapsKt.mapOf(TuplesKt.to(0, new StatusStruct(-1, 0, 0, 0)), TuplesKt.to(1, new StatusStruct(-1, 1, 0, 0)), TuplesKt.to(2, new StatusStruct(-1, 2, 0, 0)), TuplesKt.to(3, new StatusStruct(-1, 0, 0, 2)), TuplesKt.to(4, new StatusStruct(-1, 1, 1, 0)), TuplesKt.to(5, new StatusStruct(-1, 1, 2, 0)), TuplesKt.to(146, new StatusStruct(146, 2, 0, 0)), TuplesKt.to(161, new StatusStruct(161, 1, 0, 0)), TuplesKt.to(162, new StatusStruct(162, 1, 0, 0)), TuplesKt.to(163, new StatusStruct(163, 1, 0, 0)), TuplesKt.to(164, new StatusStruct(164, 1, 0, 0)));

    public static final class StatusStruct {
        public final int dontShareStatus;
        public final int partSee;
        public final int privateStatus;
        public final int userStatus;

        public final Object[] LIZIZ() {
            return new Object[]{Integer.valueOf(this.userStatus), Integer.valueOf(this.privateStatus), Integer.valueOf(this.partSee), Integer.valueOf(this.dontShareStatus)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof StatusStruct) {
                return CheckNpe.checkEqual(((StatusStruct) obj).LIZIZ(), LIZIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("AwemeStatusUtils$StatusStruct:%s,%s,%s,%s", LIZIZ());
        }

        public final int LIZ() {
            return this.dontShareStatus;
        }

        public final int LIZJ() {
            return this.partSee;
        }

        public final int LIZLLL() {
            return this.privateStatus;
        }

        public final int LJ() {
            return this.userStatus;
        }

        public StatusStruct(int i, int i2, int i3, int i4) {
            this.userStatus = i;
            this.privateStatus = i2;
            this.partSee = i3;
            this.dontShareStatus = i4;
        }
    }

    public static boolean LIZ(Aweme aweme) {
        AwemeStatus status;
        if (aweme != null && (status = aweme.getStatus()) != null && status.getRealStatus() != null) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(AwemeStatus awemeStatus, int i) {
        StatusStruct statusStruct;
        if (awemeStatus != null && (statusStruct = statusFlatMap.get(Integer.valueOf(i))) != null) {
            awemeStatus.setUserStatus(statusStruct.LJ());
            awemeStatus.setPrivateStatus(statusStruct.LIZLLL());
            awemeStatus.setPartSee(statusStruct.LIZJ());
            awemeStatus.setExcludeStatus(statusStruct.LIZ());
        }
    }
}
