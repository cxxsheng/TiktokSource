package com.bytedance.bdp.appbase.service.protocol.aweme;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class FollowAwemeModel {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final FollowAwemeModel copy(String uid, String secUid, boolean z) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        return new FollowAwemeModel(uid, secUid, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FollowAwemeModel) {
            return CheckNpe.checkEqual(((FollowAwemeModel) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FollowAwemeModel:%s,%s,%s", LIZ());
    }

    public final boolean getHasFollowedCallback() {
        return this.LIZJ;
    }

    public final String getSecUid() {
        return this.LIZIZ;
    }

    public final String getUid() {
        return this.LIZ;
    }

    public FollowAwemeModel(String uid, String secUid, boolean z) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        this.LIZ = uid;
        this.LIZIZ = secUid;
        this.LIZJ = z;
    }
}
