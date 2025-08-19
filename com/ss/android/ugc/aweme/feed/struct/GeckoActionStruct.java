package com.ss.android.ugc.aweme.feed.struct;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GeckoActionStruct {

    @SerializedName("action_type")
    public int actionType;

    @SerializedName("channel")
    public String channel;

    public final GeckoActionStruct copy(int i, String str) {
        return new GeckoActionStruct(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GeckoActionStruct)) {
            return false;
        }
        GeckoActionStruct geckoActionStruct = (GeckoActionStruct) obj;
        return this.actionType == geckoActionStruct.actionType && Intrinsics.areEqual(this.channel, geckoActionStruct.channel);
    }

    public int hashCode() {
        int i = this.actionType * 31;
        String str = this.channel;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeckoActionStruct(actionType=");
        sb.append(this.actionType);
        sb.append(", channel=");
        sb.append(this.channel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getActionType() {
        return this.actionType;
    }

    public final String getChannel() {
        return this.channel;
    }

    public GeckoActionStruct() {
        this(0, null);
    }

    public final void setActionType(int i) {
        this.actionType = i;
    }

    public final void setChannel(String str) {
        this.channel = str;
    }

    public GeckoActionStruct(int i, String str) {
        this.actionType = i;
        this.channel = str;
    }
}
