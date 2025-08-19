package com.bytedance.im.core.model.csbbox;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CSBMessageModel {
    public long LIZ;
    public long LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public String LJ;
    public Map<String, String> LJFF;

    public CSBMessageModel() {
        this.LIZ = -1L;
        this.LIZIZ = -1L;
        this.LIZJ = "";
        this.LJ = "";
        this.LJFF = MapsKt__MapsKt.emptyMap();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Msg(index=");
        sb.append(this.LIZ);
        sb.append(", id=");
        sb.append(this.LIZIZ);
        sb.append(", cId='");
        sb.append(this.LIZJ);
        sb.append("', create=");
        sb.append(this.LIZLLL);
        sb.append(", content='");
        sb.append(this.LJ);
        sb.append("', ext='");
        sb.append(this.LJFF);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public CSBMessageModel(CSBMessageModel other) {
        Intrinsics.checkNotNullParameter(other, "other");
        this.LIZ = -1L;
        this.LIZIZ = -1L;
        this.LIZJ = "";
        this.LJ = "";
        this.LJFF = MapsKt__MapsKt.emptyMap();
        this.LIZ = other.LIZ;
        this.LIZIZ = other.LIZIZ;
        this.LIZJ = other.LIZJ;
        this.LIZLLL = other.LIZLLL;
        this.LJ = other.LJ;
        Map<String, String> map = other.LJFF;
        if (map != null) {
            this.LJFF = new HashMap(map);
        }
    }
}
