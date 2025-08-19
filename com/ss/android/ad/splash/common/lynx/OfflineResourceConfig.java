package com.ss.android.ad.splash.common.lynx;

import X.InterfaceC1564260qhR;
import android.content.Context;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class OfflineResourceConfig implements InterfaceC1564260qhR {
    public final Context LIZ;
    public final Lazy LIZIZ;

    @Override // X.InterfaceC1564260qhR
    public final String getGeckoHost() {
        return "gecko.snssdk.com";
    }

    @Override // X.InterfaceC1564260qhR
    public final File getOfflineRootDir() {
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-rootDir>(...)");
        File file = new File((File) value, "offlineX");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public OfflineResourceConfig(Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        this.LIZ = applicationContext;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 43));
    }
}
