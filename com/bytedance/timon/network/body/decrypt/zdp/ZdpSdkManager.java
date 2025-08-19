package com.bytedance.timon.network.body.decrypt.zdp;

import X.C0JY0;
import X.C1243260iLh;
import X.C1243720iMR;
import X.C812780Vnl;
import X.InterfaceC812560VnP;
import X.InterfaceC812570VnQ;
import X.InterfaceC812920Vnz;
import X.InterfaceC812960Vo3;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.util.Pair;
import com.bytedance.android.sdk.bdticketguard.TicketGuardManager;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.timon.network.body.decrypt.config.DownLinkEncryptionConfigManager;
import com.bytedance.timon.network.body.decrypt.zdp.ZdpSdkManager;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.bytedance.ttnet.INetworkApi;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class ZdpSdkManager {
    public static int LIZ;
    public static int LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;

    /* loaded from: classes13.dex */
    public static final class TicketGuardInitParamImpl implements InterfaceC812920Vnz {
        @Override // X.InterfaceC812920Vnz
        public final InterfaceC812560VnP LIZ() {
            return new InterfaceC812560VnP() { // from class: X.0VVY
                @Override // X.InterfaceC812560VnP
                public final C805850Vca LIZ(String str, List list, Map map) {
                    boolean z;
                    SsResponse<String> ssResponseExecute;
                    this.LIZ.getClass();
                    if (str.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        return null;
                    }
                    Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                    builderBuildUpon.appendQueryParameter("aid", String.valueOf(TMEnv.LJFF));
                    builderBuildUpon.appendQueryParameter("did", TMEnv.LJIIJ.invoke());
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Pair<String, String> url = UrlUtils.parseUrl(builderBuildUpon.build().toString(), linkedHashMap);
                    String str2 = (String) url.first;
                    String str3 = (String) url.second;
                    INetworkApi iNetworkApi = (INetworkApi) RetrofitUtils.createSsService(str2, INetworkApi.class);
                    LinkedList linkedList = new LinkedList();
                    if (list != null && (!list.isEmpty())) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            C0VVH c0vvh = (C0VVH) it.next();
                            linkedList.add(new Header(c0vvh.LIZ, c0vvh.LIZIZ));
                        }
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    if (!((HashMap) map).isEmpty()) {
                        linkedHashMap2.putAll(map);
                    }
                    if (iNetworkApi == null || (ssResponseExecute = iNetworkApi.doPost(UserPublishActiveness.INVALID_VALUE, str3, linkedHashMap, linkedHashMap2, linkedList, null).execute()) == null) {
                        return null;
                    }
                    Response responseRaw = ssResponseExecute.raw();
                    Intrinsics.checkExpressionValueIsNotNull(responseRaw, "ssResponse.raw()");
                    responseRaw.getUrl();
                    Response responseRaw2 = ssResponseExecute.raw();
                    Intrinsics.checkExpressionValueIsNotNull(responseRaw2, "ssResponse.raw()");
                    int status = responseRaw2.getStatus();
                    ArrayList arrayList = new ArrayList();
                    for (Header header : ssResponseExecute.headers()) {
                        if (header != null) {
                            arrayList.add(new C0VVH(header.getName(), header.getValue()));
                        }
                    }
                    return new C805850Vca(status, ssResponseExecute.body(), arrayList);
                }
            };
        }

        @Override // X.InterfaceC812920Vnz
        public final C0JY0 getLogger() {
            return new C0JY0() { // from class: X.0Vo2
                @Override // X.C0JY0
                public final void log(String str, String str2) {
                    C1243720iMR.LIZ(str, str2);
                }
            };
        }

        @Override // X.InterfaceC812920Vnz
        public final InterfaceC812960Vo3 getMonitor() {
            return new InterfaceC812960Vo3() { // from class: X.0iKa
                @Override // X.InterfaceC812960Vo3
                public void onEvent(String str, JSONObject jSONObject) {
                    C1243490iM4.LIZ().log(str, jSONObject);
                }
            };
        }

        @Override // X.InterfaceC812920Vnz
        public final Context getApplicationContext() {
            boolean z = TMEnv.LIZ;
            Application application = TMEnv.LJ;
            if (application == null) {
                Intrinsics.throwNpe();
            }
            return application;
        }
    }

    public static String LIZ() {
        String strLJIIJ;
        TicketGuardManager ticketGuardManager = C812780Vnl.LIZ;
        if (ticketGuardManager != null && (strLJIIJ = ticketGuardManager.LJIIJ()) != null) {
            return strLJIIJ;
        }
        return "";
    }

    public static String LIZIZ() {
        String strLJI;
        TicketGuardManager ticketGuardManager = C812780Vnl.LIZ;
        if (ticketGuardManager != null && (strLJI = ticketGuardManager.LJI()) != null) {
            return strLJI;
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0014 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ() {
        /*
            int r2 = com.bytedance.timon.network.body.decrypt.zdp.ZdpSdkManager.LIZLLL
            X.0iLh r0 = com.bytedance.timon.network.body.decrypt.config.DownLinkEncryptionConfigManager.LIZIZ
            r1 = 3
            if (r0 == 0) goto L11
            int r0 = r0.LIZIZ()
            if (r0 >= 0) goto L12
        Ld:
            if (r2 < r1) goto L14
            r0 = 1
            return r0
        L11:
            r0 = 3
        L12:
            r1 = r0
            goto Ld
        L14:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.network.body.decrypt.zdp.ZdpSdkManager.LIZJ():boolean");
    }

    public static boolean LJ() {
        String strLJIIJ;
        TicketGuardManager ticketGuardManager = C812780Vnl.LIZ;
        if (ticketGuardManager == null) {
            return false;
        }
        Boolean boolLJIIZILJ = ticketGuardManager.LJIIZILJ("ree");
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolLJIIZILJ, bool) || !Intrinsics.areEqual(ticketGuardManager.LJIIZILJ("tee"), bool) || !Intrinsics.areEqual(ticketGuardManager.LJIIZILJ("encryption"), bool) || (strLJIIJ = ticketGuardManager.LJIIJ()) == null || strLJIIJ.length() <= 0) {
            return false;
        }
        return true;
    }

    public static boolean LJFF() {
        if (LIZ != 4 && LJ()) {
            LIZ = 4;
            Lazy lazy = TMThreadUtils.LIZ;
            TMThreadUtils.LIZ(AFLambdaS325S0000000_27.get$arr$(305));
        }
        if (LIZ != 4 || LIZ().length() <= 0) {
            return false;
        }
        return true;
    }

    public static void LJI() {
        if (LIZ == 1) {
            return;
        }
        LIZ = 3;
        TicketGuardManager ticketGuardManager = C812780Vnl.LIZ;
        if (ticketGuardManager != null) {
            ticketGuardManager.LIZIZ();
        }
        LIZ = 1;
        TicketGuardManager ticketGuardManager2 = C812780Vnl.LIZ;
        if (ticketGuardManager2 != null) {
            ticketGuardManager2.LJJIIZI(new InterfaceC812570VnQ() { // from class: X.0iLj
                @Override // X.InterfaceC812570VnQ
                public final void onCallback(String str, String str2) {
                    int i;
                    if (str != null) {
                        i = 4;
                    } else {
                        i = 3;
                    }
                    ZdpSdkManager.LIZ = i;
                    Lazy lazy = TMThreadUtils.LIZ;
                    TMThreadUtils.LIZ(AFLambdaS325S0000000_27.get$arr$(305));
                }
            }, "network");
        }
    }

    public static void LIZLLL() {
        int iLIZLLL;
        if (LJ()) {
            LIZ = 4;
            Lazy lazy = TMThreadUtils.LIZ;
            TMThreadUtils.LIZ(AFLambdaS325S0000000_27.get$arr$(305));
            return;
        }
        int i = LIZ;
        if (i != 1 && i != 4 && i != 3) {
            int i2 = LIZIZ;
            C1243260iLh c1243260iLh = DownLinkEncryptionConfigManager.LIZIZ;
            if (c1243260iLh != null) {
                iLIZLLL = c1243260iLh.LIZLLL();
            } else {
                iLIZLLL = 5;
            }
            if (i2 > iLIZLLL) {
                C1243720iMR.LIZJ("ZdpSdkManager", "zdp init failed");
                return;
            }
            LIZIZ++;
            LIZ = 1;
            C812780Vnl.LIZIZ(new TicketGuardInitParamImpl(), AFLambdaS385S0000000_27.get$arr$(16));
        }
    }
}
