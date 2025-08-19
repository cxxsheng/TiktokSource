package com.bytedance.bdp.app.miniapp.pkg.config;

import com.bytedance.vcloud.vctrace.BuildConfig;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class Window {
    public final String LIZ;
    public final JSONObject LIZIZ;
    public final Window LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;
    public final Lazy LJIJJLI;
    public final Lazy LJIL;
    public final Lazy LJJ;
    public final Lazy LJJI;

    public final Window LIZIZ() {
        return (Window) this.LIZLLL.getValue();
    }

    public final String LIZ() {
        String str = (String) this.LJIL.getValue();
        if (str == null) {
            Window window = this.LIZJ;
            if (window != null) {
                return (String) window.LJIL.getValue();
            }
            return null;
        }
        return str;
    }

    public final boolean LIZJ() {
        Window window;
        Boolean bool = (Boolean) this.LJ.getValue();
        if (bool != null || ((window = this.LIZJ) != null && (bool = (Boolean) window.LJ.getValue()) != null)) {
            return bool.booleanValue();
        }
        return false;
    }

    public final JSONObject LIZLLL() {
        JSONObject jSONObject = (JSONObject) this.LJFF.getValue();
        if (jSONObject == null) {
            Window window = this.LIZJ;
            if (window != null) {
                return (JSONObject) window.LJFF.getValue();
            }
            return null;
        }
        return jSONObject;
    }

    public final HashMap<String, String> LJ() {
        HashMap<String, String> map = (HashMap) this.LJIILL.getValue();
        if (map == null) {
            Window window = this.LIZJ;
            if (window != null) {
                return (HashMap) window.LJIILL.getValue();
            }
            return null;
        }
        return map;
    }

    public final String backgroundColor() {
        String str = (String) this.LJIIL.getValue();
        if (str == null) {
            Window window = this.LIZJ;
            if (window != null) {
                return (String) window.LJIIL.getValue();
            }
            return null;
        }
        return str;
    }

    public final String backgroundTextStyle() {
        String str = (String) this.LJIILIIL.getValue();
        if (str == null) {
            Window window = this.LIZJ;
            if (window != null) {
                return (String) window.LJIILIIL.getValue();
            }
            return null;
        }
        return str;
    }

    public final Boolean disableScroll() {
        Boolean bool = (Boolean) this.LJIIZILJ.getValue();
        if (bool == null) {
            Window window = this.LIZJ;
            if (window != null) {
                return (Boolean) window.LJIIZILJ.getValue();
            }
            return null;
        }
        return bool;
    }

    public final boolean disableSwipeBack() {
        Window window;
        Boolean bool = (Boolean) this.LJIJ.getValue();
        if (bool != null || ((window = this.LIZJ) != null && (bool = (Boolean) window.LJIJ.getValue()) != null)) {
            return bool.booleanValue();
        }
        return false;
    }

    public final Boolean enablePullDownRefresh() {
        Boolean bool = (Boolean) this.LJIIJJI.getValue();
        if (bool == null) {
            Window window = this.LIZJ;
            if (window != null) {
                return (Boolean) window.LJIIJJI.getValue();
            }
            return null;
        }
        return bool;
    }

    public final String navigationBarBackgroundColor() {
        String str = (String) this.LJII.getValue();
        if (str == null) {
            Window window = this.LIZJ;
            if (window != null) {
                return (String) window.LJII.getValue();
            }
            return null;
        }
        return str;
    }

    public final String navigationBarTextStyle() {
        String str = (String) this.LJIIIIZZ.getValue();
        if (str == null) {
            Window window = this.LIZJ;
            if (window != null) {
                return (String) window.LJIIIIZZ.getValue();
            }
            return null;
        }
        return str;
    }

    public final String navigationBarTitleText() {
        String str = (String) this.LJIIIZ.getValue();
        if (str == null) {
            Window window = this.LIZJ;
            if (window != null) {
                return (String) window.LJIIIZ.getValue();
            }
            return null;
        }
        return str;
    }

    public final String navigationStyle() {
        String str = (String) this.LJIILJJIL.getValue();
        if (str == null) {
            Window window = this.LIZJ;
            if (window != null) {
                return (String) window.LJIILJJIL.getValue();
            }
            return null;
        }
        return str;
    }

    public final boolean showFavoriteIcon() {
        Window window;
        Boolean bool = (Boolean) this.LJIJI.getValue();
        if (bool != null || ((window = this.LIZJ) != null && (bool = (Boolean) window.LJIJI.getValue()) != null)) {
            return bool.booleanValue();
        }
        return true;
    }

    public final String transparentTitle() {
        String str = (String) this.LJIJJ.getValue();
        if (str == null) {
            Window window = this.LIZJ;
            if (window != null) {
                return (String) window.LJIJJ.getValue();
            }
            return null;
        }
        return str;
    }

    public Window(String hostAppName, JSONObject json, Window window) {
        Intrinsics.checkNotNullParameter(hostAppName, "hostAppName");
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ = hostAppName;
        this.LIZIZ = json;
        this.LIZJ = window;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 178));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 179));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 180));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 182));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 183));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 186));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 187));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 185));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 177));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 170));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 171));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 188));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 184));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 181));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 173));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 174));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, BuildConfig.VERSION_CODE));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 191));
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 189));
        this.LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 175));
        this.LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 172));
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 176));
    }
}
