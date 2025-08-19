package com.bytedance.unisus.proto.network;

import com.bytedance.unisus.proto.Proto;
import com.bytedance.unisus.proto.Serializer;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.nio.ByteBuffer;
import java.util.Objects;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.text.Charsets;

/* loaded from: classes30.dex */
public final class NetworkError implements Proto {
    public int errorCode;
    public String errorMessage;
    public ErrorType type;

    private Object[] getObjects() {
        return new Object[]{this.type, Integer.valueOf(this.errorCode), this.errorMessage};
    }

    public final ErrorType component1() {
        return this.type;
    }

    public final int component2() {
        return this.errorCode;
    }

    public final String component3() {
        return this.errorMessage;
    }

    public final NetworkError copy(ErrorType errorType, int i, String str) {
        return new NetworkError(errorType, i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NetworkError) {
            return CheckNpe.checkEqual(((NetworkError) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NetworkError:%s,%s,%s", getObjects());
    }

    public NetworkError() {
        this(ErrorType.NO_ERROR, 0, "");
    }

    @Override // com.bytedance.unisus.proto.Serializable
    public void _serialize(Serializer serializer) {
        byte b = this.type.id;
        serializer.ensureCapacity(3);
        serializer.getBuffer().put((byte) 8);
        serializer.getBuffer().put(b);
        int i = this.errorCode;
        serializer.ensureCapacity(6);
        serializer.getBuffer().put((byte) 21);
        serializer.getBuffer().putInt(i);
        serializer.invoke(3, this.errorMessage);
    }

    @Override // com.bytedance.unisus.proto.Deserializable
    public void _parse(int i, ByteBuffer byteBuffer) {
        AFLambdaS393S0000000_35 aFLambdaS393S0000000_35 = AFLambdaS393S0000000_35.get$arr$(33);
        if (i != 8) {
            if (i != 21) {
                if (i == 26) {
                    int iLimit = byteBuffer.limit();
                    byte[] bArr = new byte[iLimit];
                    byteBuffer.get(bArr, 0, iLimit);
                    this.errorMessage = new String(bArr, Charsets.UTF_8);
                    return;
                }
                return;
            }
            this.errorCode = byteBuffer.getInt();
            return;
        }
        this.type = aFLambdaS393S0000000_35.invoke$3(byteBuffer);
    }

    public enum ErrorType {
        NO_ERROR((byte) 0),
        TTNET_ERROR((byte) 1),
        BAD_RESPONSE_STATUS((byte) 2),
        UNKNOWN_EXCEPTION((byte) 9);

        public final byte id;

        ErrorType(byte b) {
            this.id = b;
        }
    }

    public NetworkError(ErrorType errorType, int i, String str) {
        this.type = errorType;
        this.errorCode = i;
        this.errorMessage = str;
    }
}
