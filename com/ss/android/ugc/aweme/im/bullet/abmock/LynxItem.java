package com.ss.android.ugc.aweme.im.bullet.abmock;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LynxItem implements Serializable {

    @SerializedName("bundle")
    public final String bundle;

    @SerializedName("channel")
    public final String channel;

    public final LynxItem copy(String str, String str2) {
        return new LynxItem(str, str2);
    }

    public int hashCode() {
        String str = this.bundle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.channel;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxItem(bundle=");
        sb.append(this.bundle);
        sb.append(", channel=");
        sb.append(this.channel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBundle() {
        return this.bundle;
    }

    public final String getChannel() {
        return this.channel;
    }

    public LynxItem() {
        this(null, null);
    }

    public boolean equals(Object obj) {
        if (obj instanceof LynxItem) {
            LynxItem lynxItem = (LynxItem) obj;
            if (Intrinsics.areEqual(lynxItem.bundle, this.bundle) && Intrinsics.areEqual(lynxItem.channel, this.channel)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public LynxItem(String str, String str2) {
        this.bundle = str;
        this.channel = str2;
    }
}
