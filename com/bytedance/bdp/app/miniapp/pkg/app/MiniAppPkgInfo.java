package com.bytedance.bdp.app.miniapp.pkg.app;

import android.text.TextUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppPkgInfo {
    public final JSONObject LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final JSONObject LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final boolean LJIILIIL;
    public final boolean isMain;
    public final String root;

    public final String getMd5() {
        return (String) this.LJI.getValue();
    }

    public final List<String> getPaths() {
        return (List) this.LJ.getValue();
    }

    public final boolean isIndependent() {
        return ((Boolean) this.LJIIIIZZ.getValue()).booleanValue();
    }

    public final boolean isSharedPlugin() {
        return ((Boolean) this.LJIIJ.getValue()).booleanValue();
    }

    public MiniAppPkgInfo(String root, String encryKey, JSONObject data, JSONObject jSONObject, String encryIV) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(encryKey, "encryKey");
        Intrinsics.checkNotNullParameter(encryIV, "encryIV");
        this.LIZ = data;
        this.root = root;
        this.LIZIZ = encryKey;
        this.LIZJ = encryIV;
        this.LIZLLL = jSONObject;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 103));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 97));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 102));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 96));
        this.isMain = TextUtils.equals(root, "__APP__");
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 100));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 98));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 101));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 104));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 99));
        this.LJIILIIL = TextUtils.equals(root, "__LYNX_INDEPENDENT__/");
    }
}
