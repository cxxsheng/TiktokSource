package com.ss.android.ugc.aweme.share.command;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CommandTransVsProStruct implements Serializable {

    @SerializedName("room_cover")
    public final UrlModel roomCover;

    @SerializedName("room_desc")
    public final String roomDesc;

    @SerializedName("room_extra")
    public final String roomExtra;

    public final CommandTransVsProStruct copy(UrlModel urlModel, String str, String str2) {
        return new CommandTransVsProStruct(urlModel, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommandTransVsProStruct)) {
            return false;
        }
        CommandTransVsProStruct commandTransVsProStruct = (CommandTransVsProStruct) obj;
        return Intrinsics.areEqual(this.roomCover, commandTransVsProStruct.roomCover) && Intrinsics.areEqual(this.roomDesc, commandTransVsProStruct.roomDesc) && Intrinsics.areEqual(this.roomExtra, commandTransVsProStruct.roomExtra);
    }

    public int hashCode() {
        UrlModel urlModel = this.roomCover;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.roomDesc;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.roomExtra;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommandTransVsProStruct(roomCover=");
        sb.append(this.roomCover);
        sb.append(", roomDesc=");
        sb.append(this.roomDesc);
        sb.append(", roomExtra=");
        sb.append(this.roomExtra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getRoomCover() {
        return this.roomCover;
    }

    public final String getRoomDesc() {
        return this.roomDesc;
    }

    public final String getRoomExtra() {
        return this.roomExtra;
    }

    public CommandTransVsProStruct(UrlModel urlModel, String str, String str2) {
        this.roomCover = urlModel;
        this.roomDesc = str;
        this.roomExtra = str2;
    }
}
