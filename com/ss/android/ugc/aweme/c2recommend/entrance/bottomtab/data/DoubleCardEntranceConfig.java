package com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data;

import X.C552760LfL;
import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DoubleCardEntranceConfig extends BaseEntranceConfig {
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final Integer LJIIJ;
    public Drawable LJIIJJI;
    public Drawable LJIIL;
    public Drawable LJIILIIL;
    public Drawable LJIILJJIL;

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.BaseEntranceConfig
    public final void LJFF() {
        LIZLLL(new ALambdaS904S0100000_20(this, 100));
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.BaseEntranceConfig
    public final boolean LJ() {
        String str;
        String str2;
        String str3;
        String str4 = this.LJI;
        if (str4 != null && str4.length() != 0 && (str = this.LJII) != null && str.length() != 0 && (str2 = this.LJIIIIZZ) != null && str2.length() != 0 && (str3 = this.LJIIIZ) != null && str3.length() != 0 && this.LJIIJ != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.BaseEntranceConfig
    public final void LIZLLL(Function1<? super Boolean, Unit> isReady) {
        Drawable drawableLIZ;
        Drawable drawableLIZ2;
        Drawable drawableLIZ3;
        boolean z;
        Intrinsics.checkNotNullParameter(isReady, "isReady");
        if (!LJ()) {
            isReady.invoke(Boolean.FALSE);
            return;
        }
        if (!Intrinsics.areEqual(this.LJI, "default")) {
            String str = this.LJI;
            Intrinsics.checkNotNull(str);
            if (!C552760LfL.LIZIZ(str)) {
                isReady.invoke(Boolean.FALSE);
                return;
            }
        }
        if (!Intrinsics.areEqual(this.LJII, "default")) {
            String str2 = this.LJII;
            Intrinsics.checkNotNull(str2);
            if (!C552760LfL.LIZIZ(str2)) {
                isReady.invoke(Boolean.FALSE);
                return;
            }
        }
        if (!Intrinsics.areEqual(this.LJIIIIZZ, "default")) {
            String str3 = this.LJIIIIZZ;
            Intrinsics.checkNotNull(str3);
            if (!C552760LfL.LIZIZ(str3)) {
                isReady.invoke(Boolean.FALSE);
                return;
            }
        }
        if (!Intrinsics.areEqual(this.LJIIIZ, "default")) {
            String str4 = this.LJIIIZ;
            Intrinsics.checkNotNull(str4);
            if (!C552760LfL.LIZIZ(str4)) {
                isReady.invoke(Boolean.FALSE);
                return;
            }
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Drawable drawableLIZ4 = null;
        if (Intrinsics.areEqual(this.LJI, "default")) {
            if (Intrinsics.areEqual(this.LIZJ, "homepage_hot")) {
                drawableLIZ = ContextCompat.getDrawable(applicationContext, R.drawable.__res_0x7f080ee8);
            } else if (Intrinsics.areEqual(this.LIZJ, "homepage_square")) {
                drawableLIZ = ContextCompat.getDrawable(applicationContext, R.drawable.__res_0x7f080ee6);
            } else {
                drawableLIZ = null;
            }
        } else {
            String str5 = this.LJI;
            Intrinsics.checkNotNull(str5);
            drawableLIZ = C552760LfL.LIZ(str5);
        }
        this.LJIIJJI = drawableLIZ;
        if (Intrinsics.areEqual(this.LJII, "default")) {
            if (Intrinsics.areEqual(this.LIZJ, "homepage_hot")) {
                drawableLIZ2 = ContextCompat.getDrawable(applicationContext, R.drawable.__res_0x7f080ee9);
            } else if (Intrinsics.areEqual(this.LIZJ, "homepage_square")) {
                drawableLIZ2 = ContextCompat.getDrawable(applicationContext, R.drawable.__res_0x7f080ee7);
            } else {
                drawableLIZ2 = null;
            }
        } else {
            String str6 = this.LJII;
            Intrinsics.checkNotNull(str6);
            drawableLIZ2 = C552760LfL.LIZ(str6);
        }
        this.LJIIL = drawableLIZ2;
        if (Intrinsics.areEqual(this.LJIIIIZZ, "default")) {
            if (Intrinsics.areEqual(this.LIZJ, "homepage_hot")) {
                drawableLIZ3 = ContextCompat.getDrawable(applicationContext, R.drawable.__res_0x7f080ee6);
            } else if (Intrinsics.areEqual(this.LIZJ, "homepage_square")) {
                drawableLIZ3 = ContextCompat.getDrawable(applicationContext, R.drawable.__res_0x7f080ee8);
            } else {
                drawableLIZ3 = null;
            }
        } else {
            String str7 = this.LJIIIIZZ;
            Intrinsics.checkNotNull(str7);
            drawableLIZ3 = C552760LfL.LIZ(str7);
        }
        this.LJIILIIL = drawableLIZ3;
        if (Intrinsics.areEqual(this.LJIIIZ, "default")) {
            if (Intrinsics.areEqual(this.LIZJ, "homepage_hot")) {
                drawableLIZ4 = ContextCompat.getDrawable(applicationContext, R.drawable.__res_0x7f080ee7);
            } else if (Intrinsics.areEqual(this.LIZJ, "homepage_square")) {
                drawableLIZ4 = ContextCompat.getDrawable(applicationContext, R.drawable.__res_0x7f080ee9);
            }
        } else {
            String str8 = this.LJIIIZ;
            Intrinsics.checkNotNull(str8);
            drawableLIZ4 = C552760LfL.LIZ(str8);
        }
        this.LJIILJJIL = drawableLIZ4;
        if (this.LJIIJJI != null && this.LJIIL != null && this.LJIILIIL != null && drawableLIZ4 != null) {
            z = true;
        } else {
            z = false;
        }
        isReady.invoke(Boolean.valueOf(z));
    }

    public DoubleCardEntranceConfig(String str, Map<String, ? extends Object> map) {
        Object obj;
        String str2;
        Object obj2;
        String str3;
        Object obj3;
        String str4;
        Object obj4;
        String str5;
        Object obj5;
        Number number;
        super(str, map);
        Integer numValueOf = null;
        if (map != null) {
            obj = map.get("front_dark_image");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str2 = (String) obj;
        } else {
            str2 = null;
        }
        this.LJI = str2;
        if (map != null) {
            obj2 = map.get("front_light_image");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof String) {
            str3 = (String) obj2;
        } else {
            str3 = null;
        }
        this.LJII = str3;
        if (map != null) {
            obj3 = map.get("back_dark_image");
        } else {
            obj3 = null;
        }
        if (obj3 instanceof String) {
            str4 = (String) obj3;
        } else {
            str4 = null;
        }
        this.LJIIIIZZ = str4;
        if (map != null) {
            obj4 = map.get("back_light_image");
        } else {
            obj4 = null;
        }
        if (obj4 instanceof String) {
            str5 = (String) obj4;
        } else {
            str5 = null;
        }
        this.LJIIIZ = str5;
        if (map != null) {
            obj5 = map.get("need_animate");
        } else {
            obj5 = null;
        }
        if ((obj5 instanceof Number) && (number = (Number) obj5) != null) {
            numValueOf = Integer.valueOf(number.intValue());
        }
        this.LJIIJ = numValueOf;
    }
}
