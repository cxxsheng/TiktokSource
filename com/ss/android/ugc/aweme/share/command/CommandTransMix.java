package com.ss.android.ugc.aweme.share.command;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CommandTransMix implements Serializable {

    @SerializedName("id")
    public final String id;

    @SerializedName("mix_name")
    public final String mixName;

    public final CommandTransMix copy(String str, String str2) {
        return new CommandTransMix(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommandTransMix)) {
            return false;
        }
        CommandTransMix commandTransMix = (CommandTransMix) obj;
        return Intrinsics.areEqual(this.id, commandTransMix.id) && Intrinsics.areEqual(this.mixName, commandTransMix.mixName);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mixName;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommandTransMix(id=");
        sb.append(this.id);
        sb.append(", mixName=");
        sb.append(this.mixName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final String getMixName() {
        return this.mixName;
    }

    public CommandTransMix() {
        this(null, null);
    }

    public CommandTransMix(String str, String str2) {
        this.id = str;
        this.mixName = str2;
    }
}
