package ms.bd.c;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class m1 {
    public static m1 c;
    public Context a;
    public ArrayList b = new ArrayList();

    public m1(Context context) {
        this.a = null;
        this.a = context;
    }

    public static m1 a(Context context) {
        if (c == null) {
            synchronized (m1.class) {
                if (c == null) {
                    c = new m1(context);
                }
            }
        }
        return c;
    }

    public final int b() {
        Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.a, null, new IntentFilter((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "56e42f", new byte[]{37, 58, 18, 82, 2, 120, 50, 89, 61, 106, 48, 49, 24, 84, 67, 112, 53, 3, 61, 107, 42, 122, 52, 97, 57, 69, 19, 37, 13, 91, 7, 28, 55, 110, 42, 84, 18})));
        if (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver == null) {
            return -1;
        }
        int intExtra = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "75ba16", new byte[]{53, 35, 16, 1, 27, 50}), -1);
        return (intExtra == 2 || intExtra == 5) ? 1 : 0;
    }

    public final int c() {
        Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.a, null, new IntentFilter((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "4a0e7f", new byte[]{36, 109, 71, 3, 7, 120, 51, 14, 104, 59, 49, 102, 77, 5, 70, 112, 52, 84, 104, 58, 43, 45, 97, 48, 60, 69, 18, 114, 88, 10, 6, 75, 98, 63, 47, 84, 19})));
        if (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver == null) {
            return -1;
        }
        return intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "05949d", new byte[]{41, 50, 75, 76, 18, 123}), -1);
    }

    public final int d() {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.a, null, new IntentFilter((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b5c207", new byte[]{114, 57, 20, 84, 0, 41, 101, 90, 59, 108, 103, 50, 30, 82, 65, 33, 98, 0, 59, 109, 125, 121, 50, 103, 59, 20, 68, 38, 11, 93, 80, 31, 49, 104, 40, 5, 69}))) == null) {
            return -1;
        }
        return Math.round(((r2.getIntExtra((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "edb461", new byte[]{120, 99, 7, 69, 5}), -1) / r2.getIntExtra((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "ae5367", new byte[]{99, 100, 71, 75, 12}), -1)) * 100.0f) * 10.0f) / 10;
    }

    public final int e() {
        Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.a, null, new IntentFilter((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "5c606d", new byte[]{37, 111, 65, 86, 6, 122, 50, 12, 110, 110, 48, 100, 75, 80, 71, 114, 53, 86, 110, 111, 42, 47, 103, 101, 61, 71, 19, 112, 94, 95, 7, 73, 100, 106, 46, 86, 18})));
        if (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver == null) {
            return -1;
        }
        return intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b6b205", new byte[]{99, 56, 4, 65, 8, 39, 101}), -1);
    }

    public final synchronized int[] f() {
        int size = this.b.size();
        if (size <= 0) {
            return new int[0];
        }
        if (size == 1) {
            return new int[]{((Integer) this.b.get(0)).intValue()};
        }
        try {
            ArrayList arrayList = this.b;
            int i = size - 10;
            if (i <= 0) {
                i = 0;
            }
            List listSubList = arrayList.subList(i, size);
            int[] iArr = new int[listSubList.size()];
            for (int i2 = 0; i2 < listSubList.size(); i2++) {
                iArr[i2] = ((Integer) listSubList.get(i2)).intValue();
            }
            return iArr;
        } catch (Throwable unused) {
            return new int[0];
        }
    }

    public final void a() {
        int i;
        int iE;
        int iD;
        try {
            synchronized (this) {
                iE = e();
                iD = d();
            }
            i = (iE * 10000) + iD;
        } catch (Exception unused) {
            i = -10001;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf == null) {
            return;
        }
        this.b.add(numValueOf);
        try {
            int size = this.b.size();
            if (size > 20) {
                ArrayList arrayList = new ArrayList(this.b.subList(size - 10, size));
                this.b.clear();
                this.b = arrayList;
            }
        } catch (Throwable unused2) {
        }
    }
}
