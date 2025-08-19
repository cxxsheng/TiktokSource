package kotlin.collections.unsigned;

import java.util.RandomAccess;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.collections.AbstractList;
import kotlin.collections.ArraysKt___ArraysKt;

/* loaded from: classes49.dex */
public final class UArraysKt___UArraysJvmKt$asList$4 extends AbstractList<UShort> implements RandomAccess {
    public final /* synthetic */ short[] $this_asList;

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int getSize() {
        return UShortArray.m2206getSizeimpl(this.$this_asList);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return UShortArray.m2208isEmptyimpl(this.$this_asList);
    }

    public UArraysKt___UArraysJvmKt$asList$4(short[] sArr) {
        this.$this_asList = sArr;
    }

    /* renamed from: contains-xj2QHRw, reason: not valid java name */
    public boolean m2391containsxj2QHRw(short s) {
        return UShortArray.m2201containsxj2QHRw(this.$this_asList, s);
    }

    /* renamed from: get-Mh2AYeg, reason: not valid java name */
    public short m2392getMh2AYeg(int i) {
        return UShortArray.m2205getMh2AYeg(this.$this_asList, i);
    }

    /* renamed from: indexOf-xj2QHRw, reason: not valid java name */
    public int m2393indexOfxj2QHRw(short s) {
        return ArraysKt___ArraysKt.indexOf(this.$this_asList, s);
    }

    /* renamed from: lastIndexOf-xj2QHRw, reason: not valid java name */
    public int m2394lastIndexOfxj2QHRw(short s) {
        return ArraysKt___ArraysKt.lastIndexOf(this.$this_asList, s);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int i) {
        return UShort.m2141boximpl(m2392getMh2AYeg(i));
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof UShort)) {
            return false;
        }
        return m2391containsxj2QHRw(((UShort) obj).m2197unboximpl());
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof UShort)) {
            return -1;
        }
        return m2393indexOfxj2QHRw(((UShort) obj).m2197unboximpl());
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof UShort)) {
            return -1;
        }
        return m2394lastIndexOfxj2QHRw(((UShort) obj).m2197unboximpl());
    }
}
