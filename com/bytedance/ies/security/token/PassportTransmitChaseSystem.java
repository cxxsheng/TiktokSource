package com.bytedance.ies.security.token;

import X.C1242520iKV;
import X.C1242550iKY;
import X.C962710b3C;
import X.InterfaceC1242780iKv;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.timon_monitor_api.IMonitorBusinessService;
import com.bytedance.timon_monitor_impl.MonitorBusinessServiceImpl;
import com.bytedance.timonbase.v2.kit.Domain;
import com.bytedance.timonbase.v2.kit.HookType;
import com.bytedance.timonbase.v2.kit.ITimonSystem;
import com.bytedance.timonbase.v2.kit.Stage;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes21.dex */
public final class PassportTransmitChaseSystem implements ITimonSystem {
    public static final C1242520iKV LIZIZ = new C1242520iKV(null, 3);
    public static final IMonitorBusinessService LIZJ = MonitorBusinessServiceImpl.LIZ();
    public static volatile PassportTransmitChaseSystem LIZLLL;
    public final SecureRandom LIZ = new SecureRandom();

    public static PassportTransmitChaseSystem LJFF() {
        if (LIZLLL == null) {
            synchronized (PassportTransmitChaseSystem.class) {
                if (LIZLLL == null) {
                    LIZLLL = new PassportTransmitChaseSystem();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final void LIZJ() {
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final boolean LIZLLL() {
        return true;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final String name() {
        return "user_token_chaser";
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final HookType LIZ() {
        return HookType.NETWORK;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final Domain domain() {
        return Domain.Security;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final Stage stage() {
        return Stage.NETWORK_BL_REQUEST;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final boolean LJ(C1242550iKY<InterfaceC1242780iKv<?>> session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return C962710b3C.LIZ().LIZ();
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final ITimonSystem.ExecuteResult LIZIZ(C1242550iKY<InterfaceC1242780iKv<?>> session) {
        Object extra;
        Intrinsics.checkNotNullParameter(session, "session");
        InterfaceC1242780iKv<?> interfaceC1242780iKv = session.LIZ;
        if (!StringsKt__StringsJVMKt.startsWith$default(interfaceC1242780iKv.getPath(), "/passport/", false, 2, null)) {
            return LIZIZ;
        }
        Iterator<Map.Entry<String, List<String>>> it = interfaceC1242780iKv.getQueries().entrySet().iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (StringsKt__StringsJVMKt.equals(it.next().getKey(), "Passport-Sdk-Version", true)) {
                z = true;
            }
        }
        if (z) {
            return LIZIZ;
        }
        if (this.LIZ.nextInt(C962710b3C.LIZ().LIZJ()) != 0) {
            return LIZIZ;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(interfaceC1242780iKv.getPath());
        if (StringsKt__StringsJVMKt.startsWith(interfaceC1242780iKv.source(), "webview", true) && (extra = interfaceC1242780iKv.getExtra("webview_url")) != null && (extra instanceof String)) {
            arrayList.add(extra);
        } else {
            arrayList.add("");
        }
        new HeliosApiHook().preInvoke(8510001, "UserTokenFetcher", "fetch", Reflection.getOrCreateKotlinClass(String.class), arrayList.toArray(new Object[0]), "Void", null);
        return LIZIZ;
    }
}
