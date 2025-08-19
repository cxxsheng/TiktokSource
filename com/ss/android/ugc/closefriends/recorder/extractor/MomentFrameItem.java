package com.ss.android.ugc.closefriends.recorder.extractor;

import X.C1770030w3K;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.creative.CreativeSuppressCheck;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MomentFrameItem implements Serializable {
    public static final C1770030w3K Companion = new Object() { // from class: X.0w3K
    };

    @CreativeSuppressCheck
    public final int index;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String path;

    @SerializedName("timeStamp")
    public long timeStamp;

    @CreativeSuppressCheck
    public final int type;

    public final MomentFrameItem copy(String str, int i, int i2) {
        return new MomentFrameItem(str, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MomentFrameItem)) {
            return false;
        }
        MomentFrameItem momentFrameItem = (MomentFrameItem) obj;
        return Intrinsics.areEqual(this.path, momentFrameItem.path) && this.type == momentFrameItem.type && this.index == momentFrameItem.index;
    }

    public int hashCode() {
        String str = this.path;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.type) * 31) + this.index;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentFrameItem(path=");
        sb.append(this.path);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", index=");
        sb.append(this.index);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getPath() {
        return this.path;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final int getType() {
        return this.type;
    }

    public MomentFrameItem() {
        this("", 1, -1);
    }

    public final void setTimeStamp(long j) {
        this.timeStamp = j;
    }

    public MomentFrameItem(String str, int i, int i2) {
        this.path = str;
        this.type = i;
        this.index = i2;
        this.timeStamp = -1L;
    }
}
