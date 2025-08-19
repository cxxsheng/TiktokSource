package com.bytedance.minigame.merge.appbase.service.protocol.aweme;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class FollowAwemeModel {
    public final boolean hasFollowedCallback;
    public final String secUid;
    public final String uid;

    private Object[] getObjects() {
        return new Object[]{this.uid, this.secUid, Boolean.valueOf(this.hasFollowedCallback)};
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
            return CheckNpe.checkEqual(((FollowAwemeModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FollowAwemeModel:%s,%s,%s", getObjects());
    }

    public final boolean getHasFollowedCallback() {
        return this.hasFollowedCallback;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final String getUid() {
        return this.uid;
    }

    public FollowAwemeModel(String uid, String secUid, boolean z) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        this.uid = uid;
        this.secUid = secUid;
        this.hasFollowedCallback = z;
    }
}
