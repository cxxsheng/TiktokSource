package ms.bd.c;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes3.dex */
public final class p {
    public final a a;

    public interface a {
        void a(String str);
    }

    public p(a aVar) {
        this.a = aVar;
    }

    public static String a(String str) {
        if (str == null) {
            return null;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "283ae9", new byte[]{34, 52, 68, 7, 85, 39, 53, 87, 109, 34, 109, 9, 89, 6, 78, 43, 60, 41, 112, 62, 51, 63, 82, 1, 83, 43, 34}));
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "4d45d2", new byte[]{34, 99, 83}), String.class, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{str, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "eb0aa9", new byte[]{97, 110, 72, 27, 81, 57, 104})});
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean a() {
        String strA = a((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "795023", new byte[]{52, 52, 8, 70, 24, 45, 56, 28, 42, 118, 35, 41, 85, 77, 2, 42, 122, 29, 105, 117, 47}));
        return (TextUtils.isEmpty(strA) || strA.contains((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "ae1c0f", new byte[]{101, 105, 73, 25, 0, 102, 108}))) ? false : true;
    }

    public static boolean b() {
        String strA = a((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "da1949", new byte[]{103, 108, 12, 64, 2, 59, 110, 14, 117, 96, 59, 117, 71, 95, 24, 39, 104, 78, 46, 103, 116, 110, 71}));
        return (TextUtils.isEmpty(strA) || strA.contains((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "e2d22e", new byte[]{97, 62, 28, 72, 2, 101, 104}))) ? false : true;
    }

    public final void a(Context context) {
        ThreadMethodProxy.start(new TransmitThread(new o(this, context)));
    }

    public static String a(p pVar) {
        pVar.getClass();
        return Build.MANUFACTURER.toUpperCase();
    }
}
