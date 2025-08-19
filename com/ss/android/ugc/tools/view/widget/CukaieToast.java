package com.ss.android.ugc.tools.view.widget;

import X.C1257840ijD;
import X.C1773190w8Q;
import X.C1FA3;
import X.InterfaceC2313291Fa0;
import android.content.Context;
import android.widget.Toast;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

/* loaded from: classes47.dex */
public final class CukaieToast {
    public static final C1773190w8Q LJ = new C1773190w8Q();
    public static final C1257840ijD<C1FA3> LJFF = new C1257840ijD<>(AFLambdaS348S0000000_50.get$arr$(712));
    public static final C1257840ijD<InterfaceC2313291Fa0> LJI = new C1257840ijD<>(AFLambdaS348S0000000_50.get$arr$(711));
    public final Context LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final void LIZ() {
        String str;
        if (this.LIZ != null && (str = this.LIZIZ) != null && str.length() != 0) {
            C1773190w8Q c1773190w8Q = LJ;
            c1773190w8Q.getClass();
            C1FA3 value = LJFF.getValue(c1773190w8Q, C1773190w8Q.LIZ[0]);
            if (value == null) {
                value = new C1FA3() { // from class: X.1FA2
                    @Override // X.C1FA3
                    public final void LIZ(int i, Context context, int i2, String str2) {
                        if (context != null && str2 != null && str2.length() != 0) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, str2, i));
                        }
                    }
                };
            }
            value.LIZ(this.LIZJ, this.LIZ, this.LIZLLL, this.LIZIZ);
        }
    }

    public CukaieToast(Context context, String str, int i, int i2) {
        this.LIZ = context;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
