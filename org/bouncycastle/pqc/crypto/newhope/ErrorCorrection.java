package org.bouncycastle.pqc.crypto.newhope;

import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import org.bouncycastle.util.Arrays;

/* loaded from: classes41.dex */
public class ErrorCorrection {
    public static short LDDecode(int i, int i2, int i3, int i4) {
        return (short) (((((g(i) + g(i2)) + g(i3)) + g(i4)) - 98312) >>> 31);
    }

    public static int abs(int i) {
        int i2 = i >> 31;
        return (i ^ i2) - i2;
    }

    public static int f(int[] iArr, int i, int i2, int i3) {
        int i4 = (i3 * 2730) >> 25;
        int i5 = i4 - ((12288 - (i3 - (i4 * MessageConstant.CommandId.COMMAND_REGISTER))) >> 31);
        iArr[i] = (i5 >> 1) + (i5 & 1);
        int i6 = i5 - 1;
        iArr[i2] = (i6 >> 1) + (i6 & 1);
        return abs(i3 - ((iArr[i] * 2) * MessageConstant.CommandId.COMMAND_REGISTER));
    }

    public static int g(int i) {
        int i2 = (i * 2730) >> 27;
        int i3 = i2 - ((49155 - (i - (49156 * i2))) >> 31);
        return abs((((i3 >> 1) + (i3 & 1)) * 98312) - i);
    }

    public static void helpRec(short[] sArr, short[] sArr2, byte[] bArr, byte b) {
        byte[] bArr2 = new byte[8];
        bArr2[0] = b;
        byte[] bArr3 = new byte[32];
        ChaCha20.process(bArr, bArr2, bArr3, 0, 32);
        int[] iArr = new int[8];
        int i = 0;
        do {
            int i2 = ((bArr3[i >>> 3] >>> (i & 7)) & 1) * 4;
            int i3 = i + 256;
            int i4 = i + 512;
            int iF = f(iArr, 0, 4, (sArr2[i] * 8) + i2) + f(iArr, 1, 5, (sArr2[i3] * 8) + i2) + f(iArr, 2, 6, (sArr2[i4] * 8) + i2);
            int i5 = i + CameraPositionConfigMaxFrameSize.DEFAULT;
            int iF2 = (24577 - (iF + f(iArr, 3, 7, (sArr2[i5] * 8) + i2))) >> 31;
            int i6 = ~iF2;
            int i7 = (iArr[0] & i6) ^ (iArr[4] & iF2);
            int i8 = (iArr[1] & i6) ^ (iArr[5] & iF2);
            int i9 = (iArr[2] & i6) ^ (iArr[6] & iF2);
            int i10 = (i6 & iArr[3]) ^ (iArr[7] & iF2);
            sArr[i] = (short) ((i7 - i10) & 3);
            sArr[i3] = (short) ((i8 - i10) & 3);
            sArr[i4] = (short) ((i9 - i10) & 3);
            sArr[i5] = (short) (3 & ((-iF2) + (i10 * 2)));
            i++;
        } while (i < 256);
    }

    public static void rec(byte[] bArr, short[] sArr, short[] sArr2) {
        int i = 0;
        Arrays.fill(bArr, (byte) 0);
        do {
            int i2 = (sArr[i] * 8) + 196624;
            int i3 = sArr2[i] * 2;
            int i4 = i + CameraPositionConfigMaxFrameSize.DEFAULT;
            short s = sArr2[i4];
            int i5 = i2 - ((i3 + s) * MessageConstant.CommandId.COMMAND_REGISTER);
            int i6 = i + 256;
            int i7 = ((sArr[i6] * 8) + 196624) - (((sArr2[i6] * 2) + s) * MessageConstant.CommandId.COMMAND_REGISTER);
            int i8 = i + 512;
            int i9 = ((sArr[i8] * 8) + 196624) - (((sArr2[i8] * 2) + s) * MessageConstant.CommandId.COMMAND_REGISTER);
            int i10 = ((sArr[i4] * 8) + 196624) - (s * 12289);
            int i11 = i >>> 3;
            bArr[i11] = (byte) ((LDDecode(i5, i7, i9, i10) << (i & 7)) | bArr[i11]);
            i++;
        } while (i < 256);
    }
}
