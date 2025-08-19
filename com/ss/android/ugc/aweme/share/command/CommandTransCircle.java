package com.ss.android.ugc.aweme.share.command;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CommandTransCircle implements Serializable {

    @SerializedName("name")
    public final String name;

    @SerializedName("id")
    public final String sales;

    public final CommandTransCircle copy(String str, String str2) {
        return new CommandTransCircle(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommandTransCircle)) {
            return false;
        }
        CommandTransCircle commandTransCircle = (CommandTransCircle) obj;
        return Intrinsics.areEqual(this.name, commandTransCircle.name) && Intrinsics.areEqual(this.sales, commandTransCircle.sales);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sales;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommandTransCircle(name=");
        sb.append(this.name);
        sb.append(", sales=");
        sb.append(this.sales);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getName() {
        return this.name;
    }

    public final String getSales() {
        return this.sales;
    }

    public CommandTransCircle() {
        this("", "");
    }

    public CommandTransCircle(String str, String str2) {
        this.name = str;
        this.sales = str2;
    }
}
