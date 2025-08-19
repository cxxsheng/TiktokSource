package com.bytedance.android.shopping.new_cart.monitor;

import X.C0E5M;
import X.C360360Dxn;
import X.InterfaceC338530D8u;
import android.text.TextUtils;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor;
import com.bytedance.android.ec.yata.common.perf.YataPerfNode;
import com.bytedance.android.ec.yata.common.perf.YataRefreshPerfMonitor;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.IMonitorService;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECCartMonitorReporter {
    public static int LIZJ;
    public static final Lazy<ECCartMonitorReporter> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(432));
    public static final C360360Dxn LJ = new C360360Dxn();
    public static final Function1<Long, Unit> LJFF = AFLambdaS359S0000000_7.get$arr$(242);
    public final IMonitorService LIZ;
    public final ConcurrentHashMap<String, YataRefreshPerfMonitor> LIZIZ;

    public ECCartMonitorReporter() {
        IMonitorService monitorService;
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null) {
            monitorService = iEShoppingService.getMonitorService();
        } else {
            monitorService = null;
        }
        this.LIZ = monitorService;
        this.LIZIZ = new ConcurrentHashMap<>();
    }

    public static void LIZ(String str, String stamp) {
        Intrinsics.checkNotNullParameter(stamp, "stamp");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C0E5M c0e5m = C0E5M.LIZ;
        Intrinsics.checkNotNull(str);
        InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(str);
        if (interfaceC338530D8u != null) {
            interfaceC338530D8u.LIZ(stamp);
        }
    }

    public final void LIZJ(String str, YataPerfNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        YataRefreshPerfMonitor yataRefreshPerfMonitor = this.LIZIZ.get(str);
        if (yataRefreshPerfMonitor != null) {
            AbsPerfMonitor.recodeStart$default(yataRefreshPerfMonitor, node, 0L, 2, null);
        }
    }

    public static void LIZIZ(Object value, String str, String key) {
        InterfaceC338530D8u interfaceC338530D8u;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!TextUtils.isEmpty(str) && str != null && (interfaceC338530D8u = C0E5M.LIZ.get(str)) != null) {
            interfaceC338530D8u.LIZIZ(value, key);
        }
    }
}
