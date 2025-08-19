package com.ss.android.ugc.aweme.ad.lynx.card.mixcard.presenter;

import X.C1566190qkY;
import X.C1566250qke;
import X.C1566260qkf;
import X.C1572910qvO;
import X.C1673740tY1;
import X.C19818112Zc;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class FullScreenCardPresenter {
    public final View LIZ;
    public final Fragment LIZIZ;
    public final C1566260qkf LIZJ;
    public C1572910qvO LIZLLL;
    public C1673740tY1 LJ;
    public boolean LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    public final void LIZ(String reason) {
        String str;
        C1566190qkY c1566190qkY;
        C1566250qke c1566250qke;
        C1566190qkY c1566190qkY2;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.LJFF) {
            return;
        }
        this.LJFF = true;
        C1566260qkf c1566260qkf = this.LIZJ;
        if (c1566260qkf == null || (c1566190qkY2 = c1566260qkf.g) == null || (str = c1566190qkY2.LIZIZ) == null) {
            str = "";
        }
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "card"));
        mapMutableMapOf.put("fail_reason", reason);
        C1566260qkf c1566260qkf2 = this.LIZJ;
        if (c1566260qkf2 != null && (c1566190qkY = c1566260qkf2.g) != null && (c1566250qke = c1566190qkY.LIZ) != null) {
            C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ("draw_ad", "othershow_fail", c1566250qke.LIZJ, c1566250qke.LIZLLL, c1566250qke.LJ, null);
            c19818112ZcLIZ.LIZLLL(str, "refer");
            c19818112ZcLIZ.LIZ(mapMutableMapOf);
            c19818112ZcLIZ.LJIIIZ();
        }
    }

    public FullScreenCardPresenter(View view, Fragment fragment, C1566260qkf c1566260qkf) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = fragment;
        this.LIZJ = c1566260qkf;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 287));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 286));
    }
}
