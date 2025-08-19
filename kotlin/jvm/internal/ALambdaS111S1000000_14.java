package kotlin.jvm.internal;

import X.C584690Mpk;
import X.C587850Muq;
import android.content.Context;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.data.gecko.KevaGeckoDataLoader;
import com.bytedance.android.ec.hybrid.data.utils.ECHybridChunkedApiHelper;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public class ALambdaS111S1000000_14 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS111S1000000_14 aLambdaS111S1000000_14) {
        Context applicationContext = HybridAppInfoService.INSTANCE.getApplicationContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("图片独立磁盘缓存 ");
        sb.append(aLambdaS111S1000000_14.s0);
        sb.append(" 不可用");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(applicationContext, StringBuilderCache.release(sb), 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS111S1000000_14 aLambdaS111S1000000_14) {
        Context applicationContext = HybridAppInfoService.INSTANCE.getApplicationContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AB实验key ");
        sb.append(aLambdaS111S1000000_14.s0);
        sb.append(" 未添加注册注解,请务必联系 yangfeng.vickys!! 否则有劣化风险");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(applicationContext, StringBuilderCache.release(sb), 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS111S1000000_14 aLambdaS111S1000000_14) {
        boolean z;
        String str;
        if (aLambdaS111S1000000_14.s0.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        C587850Muq c587850Muq = null;
        if (z) {
            return null;
        }
        HashMap<String, C587850Muq> map = KevaGeckoDataLoader.i;
        String str2 = aLambdaS111S1000000_14.s0;
        synchronized (map) {
            C587850Muq c587850Muq2 = map.get(str2);
            if (c587850Muq2 == null) {
                String string = KevaGeckoDataLoader.d.getString(str2, "");
                if (string != null && string.length() != 0) {
                    KevaGeckoDataLoader.a.getClass();
                    c587850Muq2 = (C587850Muq) ((Gson) KevaGeckoDataLoader.f.getValue()).fromJson(string, C587850Muq.class);
                    if (c587850Muq2 != null && (str = c587850Muq2.LIZIZ) != null && str.length() != 0) {
                        map.put(str2, c587850Muq2);
                        c587850Muq = c587850Muq2;
                    }
                }
            } else {
                c587850Muq = c587850Muq2;
            }
        }
        return c587850Muq;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS111S1000000_14 aLambdaS111S1000000_14) {
        List<String> listLIZIZ;
        if (((Boolean) ECHybridChunkedApiHelper.LIZ.getValue()).booleanValue()) {
            Lazy lazy = ECHybridChunkedApiHelper.LIZIZ;
            List<String> listLIZ = ((C584690Mpk) lazy.getValue()).LIZ();
            if (listLIZ != null) {
                String str = aLambdaS111S1000000_14.s0;
                List<String> listLIZIZ2 = ((C584690Mpk) lazy.getValue()).LIZIZ();
                if (listLIZIZ2 == null || listLIZIZ2.isEmpty() || ((listLIZIZ = ((C584690Mpk) lazy.getValue()).LIZIZ()) != null && listLIZIZ.contains(str))) {
                    return listLIZ;
                }
            }
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S1000000_14(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
