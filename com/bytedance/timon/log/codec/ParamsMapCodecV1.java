package com.bytedance.timon.log.codec;

import X.C0IVE;
import X.C1250370iXA;
import X.C2363451HWy;
import com.bytedance.timon.protobuf.model.MapMessage;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes21.dex */
public final class ParamsMapCodecV1 implements C0IVE {
    public static final ParamsMapCodecV1 INSTANCE = new ParamsMapCodecV1();

    public String encode(Map<String, String> map) {
        C2363451HWy c2363451HWyNewBuilder = MapMessage.newBuilder();
        c2363451HWyNewBuilder.putAllContent(map);
        MapMessage mapMessageBuild = c2363451HWyNewBuilder.build();
        C1250370iXA c1250370iXA = C1250370iXA.LJI;
        byte[] byteArray = mapMessageBuild.toByteArray();
        int iLIZIZ = c1250370iXA.LIZIZ(byteArray.length);
        byte[] bArrCopyOf = new byte[iLIZIZ];
        int iLIZ = c1250370iXA.LIZ(byteArray, 0, byteArray.length, bArrCopyOf);
        if (iLIZ != iLIZIZ) {
            bArrCopyOf = Arrays.copyOf(bArrCopyOf, iLIZ);
        }
        return new String(bArrCopyOf, 0, 0, bArrCopyOf.length);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0057, code lost:
    
        if (r1[r9] == 61) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b4, code lost:
    
        if (r12 != 18) goto L49;
     */
    @Override // X.C0IVE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.lang.String> decode(java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.log.codec.ParamsMapCodecV1.decode(java.lang.String):java.util.Map");
    }
}
