package kotlin.collections.unsigned;

import java.util.RandomAccess;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.collections.AbstractList;
import kotlin.collections.ArraysKt___ArraysKt;

/* loaded from: classes49.dex */
public final class UArraysKt___UArraysJvmKt$asList$3 extends AbstractList<UByte> implements RandomAccess {
    public final /* synthetic */ byte[] $this_asList;

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int getSize() {
        return UByteArray.m1943getSizeimpl(this.$this_asList);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return UByteArray.m1945isEmptyimpl(this.$this_asList);
    }

    public UArraysKt___UArraysJvmKt$asList$3(byte[] bArr) {
        this.$this_asList = bArr;
    }

    /* renamed from: contains-7apg3OU, reason: not valid java name */
    public boolean m2387contains7apg3OU(byte b) {
        return UByteArray.m1938contains7apg3OU(this.$this_asList, b);
    }

    /* renamed from: get-w2LRezQ, reason: not valid java name */
    public byte m2388getw2LRezQ(int i) {
        return UByteArray.m1942getw2LRezQ(this.$this_asList, i);
    }

    /* renamed from: indexOf-7apg3OU, reason: not valid java name */
    public int m2389indexOf7apg3OU(byte b) {
        return ArraysKt___ArraysKt.indexOf(this.$this_asList, b);
    }

    /* renamed from: lastIndexOf-7apg3OU, reason: not valid java name */
    public int m2390lastIndexOf7apg3OU(byte b) {
        return ArraysKt___ArraysKt.lastIndexOf(this.$this_asList, b);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int i) {
        return UByte.m1878boximpl(m2388getw2LRezQ(i));
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof UByte)) {
            return false;
        }
        return m2387contains7apg3OU(((UByte) obj).m1934unboximpl());
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof UByte)) {
            return -1;
        }
        return m2389indexOf7apg3OU(((UByte) obj).m1934unboximpl());
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof UByte)) {
            return -1;
        }
        return m2390lastIndexOf7apg3OU(((UByte) obj).m1934unboximpl());
    }
}
