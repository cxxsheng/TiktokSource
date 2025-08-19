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
public final class IconTextEntranceConfig extends BaseEntranceConfig {
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final Integer LJIIIZ;
    public final Boolean LJIIJ;
    public final Integer LJIIJJI;
    public Drawable LJIIL;
    public Drawable LJIILIIL;

    public IconTextEntranceConfig() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.BaseEntranceConfig
    public final void LJFF() {
        LIZJ(new ALambdaS904S0100000_20(this, 103));
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.BaseEntranceConfig
    public final boolean LJ() {
        String str;
        String str2;
        Integer num;
        Integer num2;
        String str3 = this.LJI;
        if (str3 != null && str3.length() != 0 && (str = this.LJII) != null && str.length() != 0 && (str2 = this.LJIIIIZZ) != null && str2.length() != 0 && (num = this.LJIIIZ) != null && ((num.intValue() == 0 || ((num2 = this.LJIIIZ) != null && num2.intValue() == 1)) && this.LJIIJ != null)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.BaseEntranceConfig
    public final void LIZLLL(Function1<? super Boolean, Unit> isReady) {
        Drawable drawableLIZ;
        Intrinsics.checkNotNullParameter(isReady, "isReady");
        if (!LJ()) {
            isReady.invoke(Boolean.FALSE);
            return;
        }
        String str = this.LJI;
        boolean z = false;
        if (!Intrinsics.areEqual(str, "default") && !Intrinsics.areEqual(str, "page_star")) {
            String str2 = this.LJI;
            Intrinsics.checkNotNull(str2);
            if (!C552760LfL.LIZIZ(str2)) {
                isReady.invoke(Boolean.FALSE);
                return;
            }
        }
        String str3 = this.LJII;
        if (!Intrinsics.areEqual(str3, "default") && !Intrinsics.areEqual(str3, "page_star")) {
            String str4 = this.LJII;
            Intrinsics.checkNotNull(str4);
            if (!C552760LfL.LIZIZ(str4)) {
                isReady.invoke(Boolean.FALSE);
                return;
            }
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Drawable drawableLIZ2 = null;
        if (Intrinsics.areEqual(this.LJI, "default")) {
            Integer num = this.LJIIIZ;
            if (num != null && num.intValue() == 0) {
                drawableLIZ = ContextCompat.getDrawable(applicationContext, R.drawable.__res_0x7f0829f7);
            } else {
                Integer num2 = this.LJIIIZ;
                if (num2 != null && num2.intValue() == 1) {
                    drawableLIZ = ContextCompat.getDrawable(applicationContext, R.drawable.__res_0x7f08247f);
                } else {
                    drawableLIZ = null;
                }
            }
        } else if (Intrinsics.areEqual(this.LJI, "page_star")) {
            drawableLIZ = ContextCompat.getDrawable(applicationContext, R.drawable.__res_0x7f080eee);
        } else {
            String str5 = this.LJI;
            Intrinsics.checkNotNull(str5);
            drawableLIZ = C552760LfL.LIZ(str5);
        }
        this.LJIIL = drawableLIZ;
        if (Intrinsics.areEqual(this.LJII, "default")) {
            Integer num3 = this.LJIIIZ;
            if (num3 != null && num3.intValue() == 0) {
                drawableLIZ2 = ContextCompat.getDrawable(applicationContext, R.drawable.__res_0x7f0829f7);
            } else {
                Integer num4 = this.LJIIIZ;
                if (num4 != null && num4.intValue() == 1) {
                    drawableLIZ2 = ContextCompat.getDrawable(applicationContext, R.drawable.__res_0x7f082480);
                }
            }
        } else if (Intrinsics.areEqual(this.LJII, "page_star")) {
            drawableLIZ2 = ContextCompat.getDrawable(applicationContext, R.drawable.__res_0x7f080eef);
        } else {
            String str6 = this.LJII;
            Intrinsics.checkNotNull(str6);
            drawableLIZ2 = C552760LfL.LIZ(str6);
        }
        this.LJIILIIL = drawableLIZ2;
        if (this.LJIIL != null && drawableLIZ2 != null) {
            z = true;
        }
        isReady.invoke(Boolean.valueOf(z));
    }

    public IconTextEntranceConfig(String str, Map map) {
        Object obj;
        String str2;
        Object obj2;
        String str3;
        Object obj3;
        String str4;
        Object obj4;
        Integer numValueOf;
        Object obj5;
        Boolean bool;
        Object obj6;
        Number number;
        Number number2;
        super(str, map);
        Integer numValueOf2 = null;
        if (map != null) {
            obj = map.get("dark_icon");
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
            obj2 = map.get("light_icon");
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
            obj3 = map.get("text");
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
            obj4 = map.get("icon_position");
        } else {
            obj4 = null;
        }
        if ((obj4 instanceof Number) && (number2 = (Number) obj4) != null) {
            numValueOf = Integer.valueOf(number2.intValue());
        } else {
            numValueOf = null;
        }
        this.LJIIIZ = numValueOf;
        if (map != null) {
            obj5 = map.get("has_bg");
        } else {
            obj5 = null;
        }
        if (obj5 instanceof Boolean) {
            bool = (Boolean) obj5;
        } else {
            bool = null;
        }
        this.LJIIJ = bool;
        if (map != null) {
            obj6 = map.get("icon_size");
        } else {
            obj6 = null;
        }
        if ((obj6 instanceof Number) && (number = (Number) obj6) != null) {
            numValueOf2 = Integer.valueOf(number.intValue());
        }
        this.LJIIJJI = numValueOf2;
    }
}
