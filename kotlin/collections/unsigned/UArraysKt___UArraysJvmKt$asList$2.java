package kotlin.collections.unsigned;

import java.util.RandomAccess;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.collections.AbstractList;
import kotlin.collections.ArraysKt___ArraysKt;

/* loaded from: classes49.dex */
public final class UArraysKt___UArraysJvmKt$asList$2 extends AbstractList<ULong> implements RandomAccess {
    public final /* synthetic */ long[] $this_asList;

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int getSize() {
        return ULongArray.m2101getSizeimpl(this.$this_asList);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return ULongArray.m2103isEmptyimpl(this.$this_asList);
    }

    public UArraysKt___UArraysJvmKt$asList$2(long[] jArr) {
        this.$this_asList = jArr;
    }

    /* renamed from: contains-VKZWuLQ, reason: not valid java name */
    public boolean m2383containsVKZWuLQ(long j) {
        return ULongArray.m2096containsVKZWuLQ(this.$this_asList, j);
    }

    /* renamed from: get-s-VKNKU, reason: not valid java name */
    public long m2384getsVKNKU(int i) {
        return ULongArray.m2100getsVKNKU(this.$this_asList, i);
    }

    /* renamed from: indexOf-VKZWuLQ, reason: not valid java name */
    public int m2385indexOfVKZWuLQ(long j) {
        return ArraysKt___ArraysKt.indexOf(this.$this_asList, j);
    }

    /* renamed from: lastIndexOf-VKZWuLQ, reason: not valid java name */
    public int m2386lastIndexOfVKZWuLQ(long j) {
        return ArraysKt___ArraysKt.lastIndexOf(this.$this_asList, j);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int i) {
        return ULong.m2034boximpl(m2384getsVKNKU(i));
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof ULong)) {
            return false;
        }
        return m2383containsVKZWuLQ(((ULong) obj).m2092unboximpl());
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof ULong)) {
            return -1;
        }
        return m2385indexOfVKZWuLQ(((ULong) obj).m2092unboximpl());
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof ULong)) {
            return -1;
        }
        return m2386lastIndexOfVKZWuLQ(((ULong) obj).m2092unboximpl());
    }
}
