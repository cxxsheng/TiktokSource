package com.bytedance.android.livesdk.livecommerce.playback.model;

import X.C620360OEt;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class EnterRoomInfo implements Serializable {
    public static final C620360OEt Companion = new Object() { // from class: X.0OEt
    };
    public static final long serialVersionUID = 1;
    public final String enterRoomSchema;
    public final String enterRoomText;
    public final boolean liveStatus;
    public final String roomId;

    public final EnterRoomInfo copy(String str, String str2, String str3, boolean z) {
        return new EnterRoomInfo(str, str2, str3, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterRoomInfo)) {
            return false;
        }
        EnterRoomInfo enterRoomInfo = (EnterRoomInfo) obj;
        return Intrinsics.areEqual(this.roomId, enterRoomInfo.roomId) && Intrinsics.areEqual(this.enterRoomSchema, enterRoomInfo.enterRoomSchema) && Intrinsics.areEqual(this.enterRoomText, enterRoomInfo.enterRoomText) && this.liveStatus == enterRoomInfo.liveStatus;
    }

    public int hashCode() {
        String str = this.roomId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.enterRoomSchema;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.enterRoomText;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.liveStatus ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterRoomInfo(roomId=");
        sb.append(this.roomId);
        sb.append(", enterRoomSchema=");
        sb.append(this.enterRoomSchema);
        sb.append(", enterRoomText=");
        sb.append(this.enterRoomText);
        sb.append(", liveStatus=");
        sb.append(this.liveStatus);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnterRoomSchema() {
        return this.enterRoomSchema;
    }

    public final String getEnterRoomText() {
        return this.enterRoomText;
    }

    public final boolean getLiveStatus() {
        return this.liveStatus;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public EnterRoomInfo() {
        this(null, null, null, false);
    }

    public EnterRoomInfo(String str, String str2, String str3, boolean z) {
        this.roomId = str;
        this.enterRoomSchema = str2;
        this.enterRoomText = str3;
        this.liveStatus = z;
    }
}
