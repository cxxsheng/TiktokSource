package kotlin.collections.builders;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class SerializedCollection implements Externalizable {
    public static final Companion Companion = new Companion(null);
    public static final long serialVersionUID = 0;
    public Collection<?> collection;
    public final int tag;

    private final Object readResolve() {
        return this.collection;
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    public SerializedCollection() {
        this(CollectionsKt__CollectionsKt.emptyList(), 0);
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput output) throws IOException {
        Intrinsics.checkNotNullParameter(output, "output");
        output.writeByte(this.tag);
        output.writeInt(this.collection.size());
        Iterator<?> it = this.collection.iterator();
        while (it.hasNext()) {
            output.writeObject(it.next());
        }
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput input) throws InvalidObjectException {
        Collection<?> collectionBuild;
        Intrinsics.checkNotNullParameter(input, "input");
        byte b = input.readByte();
        int i = b & 1;
        if ((b & (-2)) == 0) {
            int i2 = input.readInt();
            if (i2 >= 0) {
                int i3 = 0;
                if (i != 0) {
                    if (i == 1) {
                        Set setCreateSetBuilder = SetsKt__SetsJVMKt.createSetBuilder(i2);
                        while (i3 < i2) {
                            setCreateSetBuilder.add(input.readObject());
                            i3++;
                        }
                        collectionBuild = SetsKt__SetsJVMKt.build(setCreateSetBuilder);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unsupported collection type tag: ");
                        sb.append(i);
                        sb.append('.');
                        throw new InvalidObjectException(StringBuilderCache.release(sb));
                    }
                } else {
                    List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder(i2);
                    while (i3 < i2) {
                        listCreateListBuilder.add(input.readObject());
                        i3++;
                    }
                    collectionBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
                }
                this.collection = collectionBuild;
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Illegal size value: ");
            sb2.append(i2);
            sb2.append('.');
            throw new InvalidObjectException(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Unsupported flags value: ");
        sb3.append((int) b);
        sb3.append('.');
        throw new InvalidObjectException(StringBuilderCache.release(sb3));
    }

    public SerializedCollection(Collection<?> collection, int i) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        this.collection = collection;
        this.tag = i;
    }
}
