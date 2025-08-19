package com.bytedance.bdp.app.miniapp.pkg.app;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PkgFileData {
    public final String LIZ;
    public final String LIZIZ;
    public final byte[] LIZJ;
    public final String LIZLLL;
    public final Lazy LJ;
    public boolean LJFF;
    public final boolean LJI;

    public /* synthetic */ PkgFileData(String str, String str2, byte[] bArr) {
        this(str, str2, "", bArr);
    }

    public PkgFileData(String relativePath, String fileName, String xPluginId, byte[] data) {
        boolean z;
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(xPluginId, "xPluginId");
        this.LIZ = relativePath;
        this.LIZIZ = fileName;
        this.LIZJ = data;
        this.LIZLLL = xPluginId;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 106));
        if (xPluginId.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.LJI = z;
    }
}
