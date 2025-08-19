package com.bytedance.ies.ugc.aweme.tempo.impl;

import X.C1528700pm5;
import X.C1528710pm6;
import com.bytedance.ies.ugc.aweme.tempo.api.IResLoaderDelegate;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ResLoaderDelegateImpl implements IResLoaderDelegate {
    public static volatile ResLoaderDelegateImpl LIZ;

    public static ResLoaderDelegateImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (ResLoaderDelegateImpl.class) {
                if (LIZ == null) {
                    LIZ = new ResLoaderDelegateImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.tempo.api.IResLoaderDelegate
    public final void LIZ(String geckoUrl, C1528700pm5 resLoaderData) {
        Intrinsics.checkNotNullParameter(geckoUrl, "geckoUrl");
        Intrinsics.checkNotNullParameter(resLoaderData, "resLoaderData");
        byte[] bArr = resLoaderData.LIZ;
        C1528710pm6 c1528710pm6 = new C1528710pm6(resLoaderData.LIZLLL, resLoaderData.LIZIZ, resLoaderData.LIZJ, resLoaderData.LJ, bArr);
        String str = resLoaderData.LJFF;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1528710pm6.LIZ = str;
        String str2 = resLoaderData.LJI;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c1528710pm6.LIZIZ = str2;
        c1528710pm6.LIZJ = resLoaderData.LJII;
        String str3 = resLoaderData.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(str3, "<set-?>");
        c1528710pm6.LIZLLL = str3;
        c1528710pm6.LJ = resLoaderData.LJIIIZ;
        PoiEvilResLoaderNew.LIZ.getClass();
        PoiEvilResLoaderNew.LIZIZ.LIZ(geckoUrl, c1528710pm6);
    }
}
