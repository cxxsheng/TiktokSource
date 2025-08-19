package com.bytedance.android.xr.business.helper.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CoLogSheetRequest {
    public final String file_key;
    public final String from_uid;
    public final String payload;
    public final String room_id;
    public final int type;

    private Object[] getObjects() {
        return new Object[]{this.room_id, this.from_uid, Integer.valueOf(this.type), this.payload, this.file_key};
    }

    public final CoLogSheetRequest copy(String room_id, String from_uid, int i, String payload, String file_key) {
        Intrinsics.checkNotNullParameter(room_id, "room_id");
        Intrinsics.checkNotNullParameter(from_uid, "from_uid");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(file_key, "file_key");
        return new CoLogSheetRequest(room_id, from_uid, i, payload, file_key);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CoLogSheetRequest) {
            return CheckNpe.checkEqual(((CoLogSheetRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CoLogSheetRequest:%s,%s,%s,%s,%s", getObjects());
    }

    public final String getFile_key() {
        return this.file_key;
    }

    public final String getFrom_uid() {
        return this.from_uid;
    }

    public final String getPayload() {
        return this.payload;
    }

    public final String getRoom_id() {
        return this.room_id;
    }

    public final int getType() {
        return this.type;
    }

    public CoLogSheetRequest(String room_id, String from_uid, int i, String payload, String file_key) {
        Intrinsics.checkNotNullParameter(room_id, "room_id");
        Intrinsics.checkNotNullParameter(from_uid, "from_uid");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(file_key, "file_key");
        this.room_id = room_id;
        this.from_uid = from_uid;
        this.type = i;
        this.payload = payload;
        this.file_key = file_key;
    }
}
