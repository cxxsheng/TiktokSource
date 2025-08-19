package kotlinx.serialization.protobuf;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.modules.SerializersModule;

/* loaded from: classes17.dex */
public final class ProtoBufImpl extends ProtoBuf {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProtoBufImpl(boolean z, SerializersModule serializersModule) {
        super(z, serializersModule, null);
        Intrinsics.checkNotNullParameter(serializersModule, "serializersModule");
    }
}
