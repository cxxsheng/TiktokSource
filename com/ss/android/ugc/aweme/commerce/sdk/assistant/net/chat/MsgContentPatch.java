package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MsgContentPatch {

    @SerializedName("msg_id")
    public final String msgId;

    @SerializedName("patch")
    public final List<Patch> patchList;

    @SerializedName("version")
    public final int version;

    public final MsgContentPatch copy(String str, List<Patch> list, int i) {
        return new MsgContentPatch(str, list, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MsgContentPatch)) {
            return false;
        }
        MsgContentPatch msgContentPatch = (MsgContentPatch) obj;
        return Intrinsics.areEqual(this.msgId, msgContentPatch.msgId) && Intrinsics.areEqual(this.patchList, msgContentPatch.patchList) && this.version == msgContentPatch.version;
    }

    public int hashCode() {
        String str = this.msgId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Patch> list = this.patchList;
        return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.version;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgContentPatch(msgId=");
        sb.append(this.msgId);
        sb.append(", patchList=");
        sb.append(this.patchList);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getMsgId() {
        return this.msgId;
    }

    public final List<Patch> getPatchList() {
        return this.patchList;
    }

    public final int getVersion() {
        return this.version;
    }

    public MsgContentPatch() {
        this(null, null, 0);
    }

    public MsgContentPatch(String str, List<Patch> list, int i) {
        this.msgId = str;
        this.patchList = list;
        this.version = i;
    }
}
