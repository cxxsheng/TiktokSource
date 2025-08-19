package kotlinx.serialization.protobuf.internal;

/* loaded from: classes17.dex */
public final class ProtobufDecodingKt {
    public static final ProtobufReader makeDelimited(ProtobufReader protobufReader, long j) {
        ByteArrayInput byteArrayInputObjectInput;
        if (j == 19500) {
            byteArrayInputObjectInput = protobufReader.objectTaglessInput();
        } else {
            byteArrayInputObjectInput = protobufReader.objectInput();
        }
        return new ProtobufReader(byteArrayInputObjectInput);
    }

    public static final ProtobufReader makeDelimitedForced(ProtobufReader protobufReader, long j) {
        ByteArrayInput byteArrayInputObjectInput;
        if (j == 19500) {
            byteArrayInputObjectInput = protobufReader.objectTaglessInput();
        } else {
            byteArrayInputObjectInput = protobufReader.objectInput();
        }
        return new ProtobufReader(byteArrayInputObjectInput);
    }
}
