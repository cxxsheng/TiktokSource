package com.ss.android.ugc.aweme.ad.innovation;

import X.InterfaceC1564260qhR;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class OfflineResourceConfig implements InterfaceC1564260qhR {
    public final String LIZ = "gecko.snssdk.com";
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(154));

    @Override // X.InterfaceC1564260qhR
    public final String getGeckoHost() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1564260qhR
    public final File getOfflineRootDir() {
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        File file = new File((File) value, "offlineX");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }
}
