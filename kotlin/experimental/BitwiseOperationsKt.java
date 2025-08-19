package kotlin.experimental;

/* loaded from: classes.dex */
public final class BitwiseOperationsKt {
    public static final byte and(byte b, byte b2) {
        return (byte) (b & b2);
    }

    public static final short and(short s, short s2) {
        return (short) (s & s2);
    }

    public static final byte inv(byte b) {
        return (byte) (~b);
    }

    public static final short inv(short s) {
        return (short) (~s);
    }

    public static final byte or(byte b, byte b2) {
        return (byte) (b | b2);
    }

    public static final short or(short s, short s2) {
        return (short) (s | s2);
    }

    public static final byte xor(byte b, byte b2) {
        return (byte) (b ^ b2);
    }

    public static final short xor(short s, short s2) {
        return (short) (s ^ s2);
    }
}
