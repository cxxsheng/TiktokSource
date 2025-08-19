package com.ss.android.badger;

import X.C0VMA;
import X.C0VRX;
import X.C0VTC;
import X.C0VTD;
import X.C0VTY;
import X.C0VXH;
import X.C0VYC;
import X.C803780VYf;
import X.C810020VjJ;
import X.InterfaceC2353431Gxe;
import X.InterfaceC465250I6e;
import X.InterfaceC802610VTs;
import android.content.Context;
import com.bytedance.badger.Badger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.TTAccountConfig;
import com.ss.android.account.TTAccountInit;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class AccountBadger implements C0VTY {
    public static C810020VjJ a;
    public static final AccountBadger e = new AccountBadger();
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static volatile String d = "";

    public static final class AccountBadgerInitParams implements InterfaceC2353431Gxe {
        public static final AccountBadgerInitParams LIZ = new AccountBadgerInitParams();

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0VXH] */
        @Override // X.InterfaceC2353431Gxe
        public final C0VXH getLogger() {
            return new InterfaceC465250I6e() { // from class: X.0VXH
                @Override // X.InterfaceC465250I6e
                public final void LIZ(JSONObject jSONObject) {
                    C804750Vao.LIZ("badger_detector_report", jSONObject);
                }

                @Override // X.InterfaceC465250I6e
                public final void d(String str) {
                    C0VYC.LIZ("Soter", str);
                }

                @Override // X.InterfaceC465250I6e
                public final void i(String str, String str2) {
                    C0VYC.LIZLLL(str, str2);
                }

                @Override // X.InterfaceC465250I6e
                public final void w(String str, String str2) {
                    C0VYC.LJ(str, str2);
                }

                @Override // X.InterfaceC465250I6e
                public final void e(String str, String str2) {
                    C0VYC.LIZIZ(str, str2);
                }

                @Override // X.InterfaceC465250I6e
                public final void e(String str, String str2, Throwable th) {
                    C0VYC.LIZJ(str, str2, th);
                }
            };
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0VTC] */
        @Override // X.InterfaceC2353431Gxe
        public final C0VTC getNetRequestInterface() {
            return new C0VTD() { // from class: X.0VTC
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
                @Override // X.C0VTD
                public final C034N LIZ(C403920Flr c403920Flr) {
                    ?? EmptyList;
                    String str = c403920Flr.LIZ;
                    Map<String, String> map = c403920Flr.LIZJ;
                    List<Pair<String, String>> list = c403920Flr.LIZIZ;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        arrayList.add(new C0VTE((String) pair.getFirst(), (String) pair.getSecond()));
                    }
                    boolean z = false;
                    C0VRU ret = C0VRV.LIZ(str, 0, arrayList, map);
                    Intrinsics.checkExpressionValueIsNotNull(ret, "ret");
                    int i = ret.LIZ;
                    if (i >= 200 && i < 300) {
                        z = true;
                    }
                    List<C0VTE> list2 = ret.LIZIZ;
                    if (list2 != null) {
                        EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                        for (C0VTE it2 : list2) {
                            Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                            EmptyList.add(TuplesKt.to(it2.LIZ, it2.LIZIZ));
                        }
                    } else {
                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    String str2 = ret.LIZJ;
                    Intrinsics.checkExpressionValueIsNotNull(str2, "ret.body");
                    return new C034N(z, i, EmptyList, str2);
                }
            };
        }

        @Override // X.InterfaceC2353431Gxe
        public final Function0<String> LIZ() {
            return AFLambdaS317S0000000_19.get$arr$(155);
        }

        @Override // X.InterfaceC2353431Gxe
        public final Context getContext() {
            Context contextLIZIZ = TTAccountInit.LIZIZ();
            Intrinsics.checkExpressionValueIsNotNull(contextLIZIZ, "TTAccountInit.getApplicationContext()");
            return contextLIZIZ;
        }
    }

    public static void LIZIZ() {
        C0VYC.LIZ("AccountBadger", "onSdkInit");
        Context applicationContext = TTAccountInit.getConfig().getApplicationContext();
        if (applicationContext == null) {
            C0VYC.LIZIZ("AccountBadger", "onSdkInitReal, context is null");
            return;
        }
        C810020VjJ c810020VjJLJIILJJIL = C810020VjJ.LJIILJJIL(applicationContext);
        if (c810020VjJLJIILJJIL != null) {
            c810020VjJLJIILJJIL.LJIIJ(e);
            a = c810020VjJLJIILJJIL;
        }
        LIZ();
        C0VYC.LIZ("AccountBadger", "init badger start");
        Badger.INSTANCE.init(AccountBadgerInitParams.LIZ);
    }

    @JvmStatic
    public static final void LIZ() {
        Context applicationContext;
        C0VRX.LIZ();
        if (!C0VRX.LJJII) {
            return;
        }
        synchronized (e) {
            TTAccountConfig tTAccountConfig = TTAccountInit.LIZIZ;
            if (tTAccountConfig != null && (applicationContext = tTAccountConfig.getApplicationContext()) != null) {
                InterfaceC802610VTs interfaceC802610VTsLJIIIIZZ = C803780VYf.LJIIIIZZ(applicationContext);
                Intrinsics.checkExpressionValueIsNotNull(interfaceC802610VTsLJIIIIZZ, "BDAccountDelegateInner.getSettingsInstance(it)");
                JSONObject jSONObjectLJFF = ((C803780VYf) interfaceC802610VTsLJIIIIZZ).LJFF();
                if (jSONObjectLJFF != null) {
                    JSONObject jSONObjectOptJSONObject = jSONObjectLJFF.optJSONObject("badger_config");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onAccountSettingsUpdate, settings changed: ");
                    sb.append(jSONObjectOptJSONObject);
                    C0VYC.LIZLLL("AccountBadger", StringBuilderCache.release(sb));
                    Badger.INSTANCE.updateConfig(jSONObjectOptJSONObject);
                }
            }
        }
    }

    @Override // X.C0VTY
    public void onReceiveAccountEvent(C0VMA c0vma) {
        C810020VjJ c810020VjJ;
        C0VRX.LIZ();
        if (C0VRX.LJJII && c0vma.LIZ == 1 && (c810020VjJ = a) != null && !c810020VjJ.isLogin()) {
            C0VYC.LIZLLL("AccountBadger", "onLogout");
            Badger.INSTANCE.invalidateRecord();
        }
    }
}
