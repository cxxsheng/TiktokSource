package com.bytedance.android.shopping.anchorv4.productlist;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProductListFrequencyController {
    public final Lazy LIZ;
    public final SharedPreferences LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public ProductListFrequencyController(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(318));
        this.LIZIZ = KevaSpAopHook.getSharedPreferences(context, "pdp_live_switch_strategy", 0);
        this.LIZJ = -1;
        this.LIZLLL = -1;
    }

    public final void LIZIZ(long j, SharedPreferences.Editor editor) {
        boolean z;
        if (this.LIZJ + this.LIZLLL > 0 && LIZ(j, System.currentTimeMillis()) >= this.LIZJ + this.LIZLLL) {
            z = true;
        } else {
            z = false;
        }
        if (j == 0 || z) {
            editor.putLong("pdp_last_not_operate_time", System.currentTimeMillis());
        }
    }

    public static int LIZ(long j, long j2) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd:mm:ss");
        Date date = new Date(j);
        Date date2 = new Date(j2);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(simpleDateFormat.parse(simpleDateFormat.format(date)));
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(simpleDateFormat.parse(simpleDateFormat.format(date2)));
        int i = calendar.get(6);
        int i2 = calendar2.get(6);
        if (calendar.get(1) != calendar2.get(1)) {
            if (calendar.get(1) != calendar2.get(1)) {
                i2 += 365;
            } else {
                return 0;
            }
        }
        return i2 - i;
    }
}
