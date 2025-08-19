package org.bouncycastle.pqc.crypto.newhope;

import com.heytap.mcssdk.constant.MessageConstant;

/* loaded from: classes41.dex */
public class Reduce {
    public static short barrett(short s) {
        int i = s & 65535;
        return (short) (i - (((i * 5) >>> 16) * MessageConstant.CommandId.COMMAND_REGISTER));
    }

    public static short montgomery(int i) {
        return (short) (((((i * MessageConstant.CommandId.COMMAND_ERROR) & 262143) * MessageConstant.CommandId.COMMAND_REGISTER) + i) >>> 18);
    }
}
