package com.bytedance.android.shopping.abilities.pdp;

import X.C0D2Z;
import com.bytedance.android.ec.common.api.abilities.PDPOptional;
import com.bytedance.android.ec.common.api.abilities.PDPRequired;
import com.bytedance.android.ec.common.api.abilities.PDPResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PdpAbilitiesHandler {
    public final PDPRequired LIZ;
    public final PDPOptional LIZIZ;
    public final PDPResult LIZJ;
    public final C0D2Z LIZLLL;

    /* JADX WARN: Removed duplicated region for block: B:178:0x04be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r140, java.lang.String r141) {
        /*
            Method dump skipped, instructions count: 1278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.abilities.pdp.PdpAbilitiesHandler.LIZ(android.content.Context, java.lang.String):void");
    }

    public PdpAbilitiesHandler(PDPRequired pdpRequired, PDPOptional pdpOptional, PDPResult pDPResult) {
        Intrinsics.checkNotNullParameter(pdpRequired, "pdpRequired");
        Intrinsics.checkNotNullParameter(pdpOptional, "pdpOptional");
        this.LIZ = pdpRequired;
        this.LIZIZ = pdpOptional;
        this.LIZJ = pDPResult;
        this.LIZLLL = new C0D2Z(pdpRequired, pdpOptional);
    }
}
