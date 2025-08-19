package com.bytedance.im.core.client;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes37.dex */
public class RecentLinkConfig implements Serializable, Parcelable {

    @SerializedName("index_v2_base")
    public long baseIndexV2;

    @SerializedName("enable")
    public int enable;

    @SerializedName("fallback_strategy")
    public int fallbackStrategy;

    @SerializedName("load_newer_on_fetch_conversation_info")
    public boolean loadNewerOnFetchConversationInfo;

    @SerializedName("load_newer_on_fetch_conversation_info_max_msg_count")
    public int loadNewerOnFetchConversationInfoMaxMsgCount;
    public int maxPullToOldWhenRepair;

    @SerializedName("migrate_at_least_one_inbox")
    public boolean migrateAtLeastOneInbox;

    @SerializedName("pull_from_net_if_no_indexv2")
    public boolean pullFromNetIfNoIndexV2;
    public boolean pullMoreMsgWhenInit;
    public static final Parcelable.Creator<RecentLinkConfig> CREATOR = new C445510HSg(RecentLinkConfig.class);
    public static int FALLBACK_NORMAL = 0;
    public static int FALLBACK_CLEAR = 1;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.migrateAtLeastOneInbox ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.fallbackStrategy);
        parcel.writeInt(this.enable);
        parcel.writeLong(this.baseIndexV2);
        parcel.writeByte(this.pullFromNetIfNoIndexV2 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.loadNewerOnFetchConversationInfo ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.loadNewerOnFetchConversationInfoMaxMsgCount);
        parcel.writeByte(this.pullMoreMsgWhenInit ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.maxPullToOldWhenRepair);
    }

    public RecentLinkConfig() {
        this.fallbackStrategy = FALLBACK_NORMAL;
        this.enable = 1;
        this.baseIndexV2 = 1L;
        this.loadNewerOnFetchConversationInfoMaxMsgCount = 20;
        this.pullMoreMsgWhenInit = true;
        this.maxPullToOldWhenRepair = 10;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecentLinkConfig{enable=");
        sb.append(this.enable);
        sb.append(", baseIndexV2=");
        sb.append(this.baseIndexV2);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public RecentLinkConfig(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        this.fallbackStrategy = FALLBACK_NORMAL;
        this.enable = 1;
        this.baseIndexV2 = 1L;
        this.loadNewerOnFetchConversationInfoMaxMsgCount = 20;
        this.pullMoreMsgWhenInit = true;
        this.maxPullToOldWhenRepair = 10;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.migrateAtLeastOneInbox = z;
        this.fallbackStrategy = parcel.readInt();
        this.enable = parcel.readInt();
        this.baseIndexV2 = parcel.readLong();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.pullFromNetIfNoIndexV2 = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.loadNewerOnFetchConversationInfo = z3;
        this.loadNewerOnFetchConversationInfoMaxMsgCount = parcel.readInt();
        this.pullMoreMsgWhenInit = parcel.readByte() != 0;
        this.maxPullToOldWhenRepair = parcel.readInt();
    }
}
