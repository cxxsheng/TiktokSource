package com.dragon.reader.lib.datalevel.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CatalogResult extends Result {
    public final String LIZ;
    public final List<Catalog> LIZIZ;
    public final LinkedHashMap<String, ChapterItem> LIZJ;
    public final HashMap<String, Object> LIZLLL;

    public CatalogResult() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CatalogResult)) {
            return false;
        }
        CatalogResult catalogResult = (CatalogResult) obj;
        return Intrinsics.areEqual(this.LIZ, catalogResult.LIZ) && Intrinsics.areEqual(this.LIZIZ, catalogResult.LIZIZ) && Intrinsics.areEqual(this.LIZJ, catalogResult.LIZJ) && Intrinsics.areEqual(this.LIZLLL, catalogResult.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        List<Catalog> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        LinkedHashMap<String, ChapterItem> linkedHashMap = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (linkedHashMap != null ? linkedHashMap.hashCode() : 0)) * 31;
        HashMap<String, Object> map = this.LIZLLL;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CatalogResult(book id='");
        sb.append(this.LIZ);
        sb.append("', chapter size=");
        sb.append(this.LIZJ.size());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CatalogResult(String str, List list, LinkedHashMap linkedHashMap, HashMap map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        super(true);
        map = (i & 8) != 0 ? null : map;
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = linkedHashMap;
        this.LIZLLL = map;
    }
}
