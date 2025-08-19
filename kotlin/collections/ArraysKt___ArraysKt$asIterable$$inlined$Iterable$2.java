package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlin.jvm.internal.markers.KMappedMarker;

/* loaded from: classes43.dex */
public final class ArraysKt___ArraysKt$asIterable$$inlined$Iterable$2 implements Iterable<Byte>, KMappedMarker {
    public final /* synthetic */ byte[] $this_asIterable$inlined;

    @Override // java.lang.Iterable
    public Iterator<Byte> iterator() {
        return ArrayIteratorsKt.iterator(this.$this_asIterable$inlined);
    }

    public ArraysKt___ArraysKt$asIterable$$inlined$Iterable$2(byte[] bArr) {
        this.$this_asIterable$inlined = bArr;
    }
}
