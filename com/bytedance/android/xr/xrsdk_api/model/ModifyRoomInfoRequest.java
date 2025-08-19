package com.bytedance.android.xr.xrsdk_api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ModifyRoomInfoRequest {
    public final Map<String, String> ext;
    public final long room_id;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.room_id), this.ext};
    }

    public final ModifyRoomInfoRequest copy(long j, Map<String, String> ext) {
        Intrinsics.checkNotNullParameter(ext, "ext");
        return new ModifyRoomInfoRequest(j, ext);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ModifyRoomInfoRequest) {
            return CheckNpe.checkEqual(((ModifyRoomInfoRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ModifyRoomInfoRequest:%s,%s", getObjects());
    }

    public final Map<String, String> getExt() {
        return this.ext;
    }

    public final long getRoom_id() {
        return this.room_id;
    }

    public ModifyRoomInfoRequest(long j, Map<String, String> ext) {
        Intrinsics.checkNotNullParameter(ext, "ext");
        this.room_id = j;
        this.ext = ext;
    }
}
