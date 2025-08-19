package com.ss.android.ugc.aweme.share.command;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CommandTransPlaylet implements Serializable {

    @SerializedName("id")
    public final String id;

    @SerializedName("series_name")
    public final String seriesName;

    public final CommandTransPlaylet copy(String str, String str2) {
        return new CommandTransPlaylet(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommandTransPlaylet)) {
            return false;
        }
        CommandTransPlaylet commandTransPlaylet = (CommandTransPlaylet) obj;
        return Intrinsics.areEqual(this.id, commandTransPlaylet.id) && Intrinsics.areEqual(this.seriesName, commandTransPlaylet.seriesName);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.seriesName;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommandTransPlaylet(id=");
        sb.append(this.id);
        sb.append(", seriesName=");
        sb.append(this.seriesName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final String getSeriesName() {
        return this.seriesName;
    }

    public CommandTransPlaylet() {
        this("", "");
    }

    public CommandTransPlaylet(String str, String str2) {
        this.id = str;
        this.seriesName = str2;
    }
}
