package com.ss.android.ugc.aweme.commercialize.depend.dependprovider;

import X.C1566670qlK;
import X.InterfaceC1553390qPu;
import android.content.Context;
import com.ss.android.ugc.aweme.ad.bridge.api.IAdBridgeDependProvider;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AdBridgeDependProviderImpl implements IAdBridgeDependProvider {
    public static volatile AdBridgeDependProviderImpl LIZ;

    public static AdBridgeDependProviderImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (AdBridgeDependProviderImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdBridgeDependProviderImpl();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0qlK] */
    @Override // com.ss.android.ugc.aweme.ad.bridge.api.IAdBridgeDependProvider
    public final C1566670qlK LIZ() {
        return new InterfaceC1553390qPu() { // from class: X.0qlK
            @Override // X.InterfaceC1553390qPu
            public final int LIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                int i = C14HE.LJIIL;
                if (C920003bv.LIZ.LJIIIIZZ) {
                    return C14HE.LJFF(context);
                }
                return 0;
            }
        };
    }
}
