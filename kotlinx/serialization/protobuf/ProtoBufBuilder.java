package kotlinx.serialization.protobuf;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.modules.SerializersModule;

/* loaded from: classes17.dex */
public final class ProtoBufBuilder {
    public boolean encodeDefaults;
    public SerializersModule serializersModule;

    public final boolean getEncodeDefaults() {
        return this.encodeDefaults;
    }

    public final SerializersModule getSerializersModule() {
        return this.serializersModule;
    }

    public final void setEncodeDefaults(boolean z) {
        this.encodeDefaults = z;
    }

    public final void setSerializersModule(SerializersModule serializersModule) {
        Intrinsics.checkNotNullParameter(serializersModule, "<set-?>");
        this.serializersModule = serializersModule;
    }

    public ProtoBufBuilder(ProtoBuf proto) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        this.encodeDefaults = proto.getEncodeDefaults$kotlinx_serialization_protobuf();
        this.serializersModule = proto.getSerializersModule();
    }
}
