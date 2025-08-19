package com.bytedance.bdp.app.miniapp.pkg.app;

import com.bytedance.unisus.proto.plugin.PackageInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class XPluginPkgInfo {
    public final JSONObject LIZ;
    public final PackageInfo.Type LIZIZ;
    public final long LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public Long LJII;
    public String LJIIIIZZ;

    public final PackageInfo LIZ() {
        return (PackageInfo) this.LIZLLL.getValue();
    }

    public XPluginPkgInfo(JSONObject pkgJson, PackageInfo.Type pkgType, long j) {
        Intrinsics.checkNotNullParameter(pkgJson, "pkgJson");
        Intrinsics.checkNotNullParameter(pkgType, "pkgType");
        this.LIZ = pkgJson;
        this.LIZIZ = pkgType;
        this.LIZJ = j;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 109));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 110));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 107));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 108));
    }
}
