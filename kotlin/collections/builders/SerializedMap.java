package kotlin.collections.builders;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class SerializedMap implements Externalizable {
    public static final Companion Companion = new Companion(null);
    public static final long serialVersionUID = 0;
    public Map<?, ?> map;

    private final Object readResolve() {
        return this.map;
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    public SerializedMap() {
        this(MapsKt__MapsKt.emptyMap());
    }

    public SerializedMap(Map<?, ?> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.map = map;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput output) throws IOException {
        Intrinsics.checkNotNullParameter(output, "output");
        output.writeByte(0);
        output.writeInt(this.map.size());
        for (Map.Entry<?, ?> entry : this.map.entrySet()) {
            output.writeObject(entry.getKey());
            output.writeObject(entry.getValue());
        }
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput input) throws InvalidObjectException {
        Intrinsics.checkNotNullParameter(input, "input");
        byte b = input.readByte();
        if (b == 0) {
            int i = input.readInt();
            if (i >= 0) {
                Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder(i);
                for (int i2 = 0; i2 < i; i2++) {
                    mapCreateMapBuilder.put(input.readObject(), input.readObject());
                }
                this.map = MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Illegal size value: ");
            sb.append(i);
            sb.append('.');
            throw new InvalidObjectException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Unsupported flags value: ");
        sb2.append((int) b);
        throw new InvalidObjectException(StringBuilderCache.release(sb2));
    }
}
