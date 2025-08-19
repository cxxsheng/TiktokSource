package com.bytedance.android.shopping.anchorv4.components;

import X.C326370Ck4;
import com.bytedance.android.shopping.anchorv4.dto.adapter.JsonToStringAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PendantsComponentVO implements Serializable {
    public static final C326370Ck4 Companion = new C326370Ck4();

    @JsonAdapter(JsonToStringAdapter.class)
    public final String data;
    public final Frame frame;
    public final String schema;
    public final Timing timing;

    public final PendantsComponentVO copy(String str, String str2, Frame frame, Timing timing) {
        return new PendantsComponentVO(str, str2, frame, timing);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PendantsComponentVO)) {
            return false;
        }
        PendantsComponentVO pendantsComponentVO = (PendantsComponentVO) obj;
        return Intrinsics.areEqual(this.schema, pendantsComponentVO.schema) && Intrinsics.areEqual(this.data, pendantsComponentVO.data) && Intrinsics.areEqual(this.frame, pendantsComponentVO.frame) && Intrinsics.areEqual(this.timing, pendantsComponentVO.timing);
    }

    public int hashCode() {
        String str = this.schema;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.data;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Frame frame = this.frame;
        int iHashCode3 = (iHashCode2 + (frame == null ? 0 : frame.hashCode())) * 31;
        Timing timing = this.timing;
        return iHashCode3 + (timing != null ? timing.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantsComponentVO(schema=");
        sb.append(this.schema);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", frame=");
        sb.append(this.frame);
        sb.append(", timing=");
        sb.append(this.timing);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getData() {
        return this.data;
    }

    public final Frame getFrame() {
        return this.frame;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final Timing getTiming() {
        return this.timing;
    }

    public PendantsComponentVO() {
        this(null, null, null, null);
    }

    public PendantsComponentVO(String str, String str2, Frame frame, Timing timing) {
        this.schema = str;
        this.data = str2;
        this.frame = frame;
        this.timing = timing;
    }
}
