package com.bytedance.sdk.account.ticketguard;

import X.C0JY0;
import X.C0VVG;
import X.C0VYC;
import X.C0VYY;
import X.C802970VVc;
import X.C802980VVd;
import X.C812780Vnl;
import X.InterfaceC802990VVe;
import X.InterfaceC812560VnP;
import X.InterfaceC812920Vnz;
import X.InterfaceC812960Vo3;
import Y.AObjectS28S0000000_19;
import android.content.Context;
import android.util.Log;
import com.bytedance.android.sdk.bdticketguard.TicketGuardEventHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.ticketguard.AccountTicketGuardHelper;
import com.ss.android.account.TTAccountInit;
import com.ss.android.token.TTTokenMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class AccountTicketGuardHelper {
    public static TicketGuardInitParamImpl LIZ;

    public static class TicketGuardInitParamImpl implements InterfaceC812920Vnz {
        public final C0VVG LIZ = new InterfaceC812560VnP() { // from class: X.0VVG
            @Override // X.InterfaceC812560VnP
            public final C805850Vca LIZ(String str, List list, Map map) {
                ArrayList arrayList;
                ArrayList arrayList2 = null;
                if (list != null && !list.isEmpty()) {
                    arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C0VVH c0vvh = (C0VVH) it.next();
                        arrayList.add(new C0VTE(c0vvh.LIZ, c0vvh.LIZIZ));
                    }
                } else {
                    arrayList = new ArrayList();
                }
                C0VRU c0vruLIZ = C0VRV.LIZ(str, 0, arrayList, map);
                if (c0vruLIZ == null) {
                    return null;
                }
                List<C0VTE> list2 = c0vruLIZ.LIZIZ;
                if (list2 != null && !list2.isEmpty()) {
                    arrayList2 = new ArrayList();
                    for (C0VTE c0vte : list2) {
                        arrayList2.add(new C0VVH(c0vte.LIZ, c0vte.LIZIZ));
                    }
                }
                return new C805850Vca(c0vruLIZ.LIZ, c0vruLIZ.LIZJ, arrayList2);
            }
        };
        public final C802980VVd LIZIZ = new InterfaceC812960Vo3() { // from class: X.0VVd
            @Override // X.InterfaceC812960Vo3
            public final void onEvent(String str, JSONObject jSONObject) throws JSONException {
                AccountTicketGuardHelper.addCommonParams(jSONObject);
                TTTokenMonitor.onEvent(str, jSONObject);
            }
        };
        public final C802970VVc LIZJ = new InterfaceC802990VVe() { // from class: X.0VVc
            @Override // X.C0JY0
            public final void log(String str, String str2) {
                log(3, str, str2, null);
            }

            @Override // X.InterfaceC802990VVe
            public final void log(int i, String str, String str2, Throwable th) {
                String strRelease = "";
                if (i != 4) {
                    if (i != 5) {
                        if (i != 6) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str2);
                            if (th != null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("\n");
                                sb2.append(Log.getStackTraceString(th));
                                strRelease = StringBuilderCache.release(sb2);
                            }
                            sb.append(strRelease);
                            C0VYC.LIZ(str, StringBuilderCache.release(sb));
                            return;
                        }
                        C0VYC.LIZJ(str, str2, th);
                        return;
                    }
                    C0VYC.LIZ.LIZ(5, str, str2, th);
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(str2);
                if (th != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("\n");
                    sb4.append(Log.getStackTraceString(th));
                    strRelease = StringBuilderCache.release(sb4);
                }
                sb3.append(strRelease);
                C0VYC.LIZLLL(str, StringBuilderCache.release(sb3));
            }
        };

        @Override // X.InterfaceC812920Vnz
        public final InterfaceC812560VnP LIZ() {
            return this.LIZ;
        }

        @Override // X.InterfaceC812920Vnz
        public final C0JY0 getLogger() {
            return this.LIZJ;
        }

        @Override // X.InterfaceC812920Vnz
        public final InterfaceC812960Vo3 getMonitor() {
            return this.LIZIZ;
        }

        @Override // X.InterfaceC812920Vnz
        public final Context getApplicationContext() {
            return TTAccountInit.getConfig().getApplicationContext();
        }
    }

    public static void onAccountSettingsUpdate() {
        TicketGuardSettingsInit.LIZIZ.LIZIZ();
    }

    public static void initTicketInstance() {
        TicketGuardSettingsInit ticketGuardSettingsInit = TicketGuardSettingsInit.LIZIZ;
        if (TicketGuardSettingsInit.LIZ) {
            ticketGuardSettingsInit.getClass();
        } else {
            synchronized (ticketGuardSettingsInit) {
                if (!TicketGuardSettingsInit.LIZ) {
                    ticketGuardSettingsInit.LIZ();
                    TicketGuardSettingsInit.LIZ = true;
                }
            }
        }
        TicketGuardInitParamImpl ticketGuardInitParamImpl = LIZ;
        if (ticketGuardInitParamImpl == null) {
            ticketGuardInitParamImpl = new TicketGuardInitParamImpl();
            LIZ = ticketGuardInitParamImpl;
        }
        C812780Vnl.LIZ(ticketGuardInitParamImpl);
    }

    public static void addCommonParams(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("token_config_version", C0VYY.LIZIZ);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.ticketguard.AccountTicketGuardHelper", "acomp", "org/json/JSONException", ProfileManager.VERSION);
            C0VYC.LIZJ("TicketGuardHelper", "addCommonParams error", e);
        }
    }

    public static void initTicketGuard(Context context, Function1<Boolean, Unit> function1) {
        TicketGuardSettingsInit ticketGuardSettingsInit = TicketGuardSettingsInit.LIZIZ;
        if (TicketGuardSettingsInit.LIZ) {
            ticketGuardSettingsInit.getClass();
        } else {
            synchronized (ticketGuardSettingsInit) {
                if (!TicketGuardSettingsInit.LIZ) {
                    ticketGuardSettingsInit.LIZ();
                    TicketGuardSettingsInit.LIZ = true;
                }
            }
        }
        TicketGuardInitParamImpl ticketGuardInitParamImpl = LIZ;
        if (ticketGuardInitParamImpl == null) {
            ticketGuardInitParamImpl = new TicketGuardInitParamImpl();
            LIZ = ticketGuardInitParamImpl;
        }
        C812780Vnl.LIZIZ(ticketGuardInitParamImpl, function1);
        TicketGuardEventHelper ticketGuardEventHelper = TicketGuardEventHelper.LJ;
        C0VYY.LIZ();
        boolean z = C0VYY.LJ;
        ticketGuardEventHelper.getClass();
        TicketGuardEventHelper.LIZJ = z;
        TicketGuardEventHelper.LIZIZ = new AObjectS28S0000000_19(0);
    }
}
