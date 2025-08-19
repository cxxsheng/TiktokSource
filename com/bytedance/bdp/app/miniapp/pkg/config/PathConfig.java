package com.bytedance.bdp.app.miniapp.pkg.config;

import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PathConfig {
    public final String LIZ;
    public final AppConfig LIZIZ;
    public final MiniAppMetaInfo LIZJ;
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
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;

    public final List<String> LIZ() {
        Object value = this.LJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-usingPluginComponents>(...)");
        return (List) value;
    }

    public final String getExtend() {
        Object value = this.LJFF.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-extend>(...)");
        return (String) value;
    }

    public final Window getWindow() {
        return (Window) this.LJIIL.getValue();
    }

    public PathConfig(String hostAppName, AppConfig appConfig, MiniAppMetaInfo miniAppMetaInfo, JSONObject json) {
        Intrinsics.checkNotNullParameter(hostAppName, "hostAppName");
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ = hostAppName;
        this.LIZIZ = appConfig;
        this.LIZJ = miniAppMetaInfo;
        this.LIZLLL = json;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 146));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 145));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 155));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 153));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 61));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 154));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 157));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 152));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 156));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 151));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 150));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 144));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 148));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 149));
    }
}
