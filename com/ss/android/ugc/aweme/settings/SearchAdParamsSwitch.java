package com.ss.android.ugc.aweme.settings;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchAdParamsSwitch {

    @SerializedName("chunk_bug_fix_switch")
    public Boolean isChunkBugFixSwitch;

    @SerializedName("on_switch")
    public Boolean isSwitch;

    public final SearchAdParamsSwitch copy(Boolean bool, Boolean bool2) {
        return new SearchAdParamsSwitch(bool, bool2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchAdParamsSwitch)) {
            return false;
        }
        SearchAdParamsSwitch searchAdParamsSwitch = (SearchAdParamsSwitch) obj;
        return Intrinsics.areEqual(this.isSwitch, searchAdParamsSwitch.isSwitch) && Intrinsics.areEqual(this.isChunkBugFixSwitch, searchAdParamsSwitch.isChunkBugFixSwitch);
    }

    public int hashCode() {
        Boolean bool = this.isSwitch;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.isChunkBugFixSwitch;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAdParamsSwitch(isSwitch=");
        sb.append(this.isSwitch);
        sb.append(", isChunkBugFixSwitch=");
        sb.append(this.isChunkBugFixSwitch);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean isChunkBugFixSwitch() {
        return this.isChunkBugFixSwitch;
    }

    public final Boolean isSwitch() {
        return this.isSwitch;
    }

    public SearchAdParamsSwitch() {
        this(Boolean.FALSE, Boolean.FALSE);
    }

    public final void setChunkBugFixSwitch(Boolean bool) {
        this.isChunkBugFixSwitch = bool;
    }

    public final void setSwitch(Boolean bool) {
        this.isSwitch = bool;
    }

    public SearchAdParamsSwitch(Boolean bool, Boolean bool2) {
        this.isSwitch = bool;
        this.isChunkBugFixSwitch = bool2;
    }
}
