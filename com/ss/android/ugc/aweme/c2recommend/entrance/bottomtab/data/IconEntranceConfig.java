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
public final class IconEntranceConfig extends BaseEntranceConfig {
    public final String LJI;
    public final String LJII;
    public Drawable LJIIIIZZ;
    public Drawable LJIIIZ;

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.BaseEntranceConfig
    public final void LJFF() {
        LIZJ(new ALambdaS904S0100000_20(this, 102));
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.BaseEntranceConfig
    public final boolean LJ() {
        String str;
        String str2 = this.LJI;
        if (str2 != null && str2.length() != 0 && (str = this.LJII) != null && str.length() != 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.BaseEntranceConfig
    public final void LIZLLL(Function1<? super Boolean, Unit> isReady) {
        Drawable drawableLIZ;
        Drawable drawableLIZ2;
        boolean z;
        Intrinsics.checkNotNullParameter(isReady, "isReady");
        if (!LJ()) {
            isReady.invoke(Boolean.FALSE);
            return;
        }
        if (!Intrinsics.areEqual(this.LJI, "page_star")) {
            String str = this.LJI;
            Intrinsics.checkNotNull(str);
            if (!C552760LfL.LIZIZ(str)) {
                isReady.invoke(Boolean.FALSE);
                return;
            }
        }
        if (!Intrinsics.areEqual(this.LJII, "page_star")) {
            String str2 = this.LJII;
            Intrinsics.checkNotNull(str2);
            if (!C552760LfL.LIZIZ(str2)) {
                isReady.invoke(Boolean.FALSE);
                return;
            }
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (Intrinsics.areEqual(this.LJI, "page_star")) {
            drawableLIZ = ContextCompat.getDrawable(applicationContext, R.drawable.__res_0x7f080eee);
        } else {
            String str3 = this.LJI;
            Intrinsics.checkNotNull(str3);
            drawableLIZ = C552760LfL.LIZ(str3);
        }
        this.LJIIIIZZ = drawableLIZ;
        if (Intrinsics.areEqual(this.LJII, "page_star")) {
            drawableLIZ2 = ContextCompat.getDrawable(applicationContext, R.drawable.__res_0x7f080eef);
        } else {
            String str4 = this.LJII;
            Intrinsics.checkNotNull(str4);
            drawableLIZ2 = C552760LfL.LIZ(str4);
        }
        this.LJIIIZ = drawableLIZ2;
        if (this.LJIIIIZZ != null && drawableLIZ2 != null) {
            z = true;
        } else {
            z = false;
        }
        isReady.invoke(Boolean.valueOf(z));
    }

    public IconEntranceConfig(String str, Map<String, ? extends Object> map) {
        Object obj;
        String str2;
        Object obj2;
        super(str, map);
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
        this.LJII = obj2 instanceof String ? (String) obj2 : null;
    }
}
