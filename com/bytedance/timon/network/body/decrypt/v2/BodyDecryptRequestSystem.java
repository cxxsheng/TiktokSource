package com.bytedance.timon.network.body.decrypt.v2;

import X.C1242550iKY;
import X.C1243010iLI;
import X.C1243250iLg;
import X.C1243260iLh;
import X.C1243270iLi;
import X.C812780Vnl;
import X.C813370Voi;
import X.InterfaceC1242780iKv;
import X.InterfaceC1242790iKw;
import android.util.Base64;
import com.bytedance.android.sdk.bdticketguard.TicketGuardManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.network.api.v2.service.IWebViewModuleFilterServiceV2;
import com.bytedance.timon.network.body.decrypt.config.DownLinkEncryptionConfigManager;
import com.bytedance.timon.network.body.decrypt.utils.ALogCache;
import com.bytedance.timon.network.body.decrypt.zdp.ZdpSdkManager;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.bytedance.timonbase.v2.kit.Domain;
import com.bytedance.timonbase.v2.kit.HookType;
import com.bytedance.timonbase.v2.kit.ITimonSystem;
import com.bytedance.timonbase.v2.kit.Stage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes21.dex */
public final class BodyDecryptRequestSystem implements ITimonSystem {
    public static volatile BodyDecryptRequestSystem LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(303));

    public static BodyDecryptRequestSystem LJFF() {
        if (LIZIZ == null) {
            synchronized (BodyDecryptRequestSystem.class) {
                if (LIZIZ == null) {
                    LIZIZ = new BodyDecryptRequestSystem();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final boolean LIZLLL() {
        return false;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final String name() {
        return "body_decrypt_request";
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final HookType LIZ() {
        return HookType.NETWORK;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final void LIZJ() {
        C1243250iLg.LIZ();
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
    public final boolean LJ(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) {
        C1243260iLh c1243260iLh = DownLinkEncryptionConfigManager.LIZIZ;
        if (c1243260iLh == null || !c1243260iLh.LIZJ() || ZdpSdkManager.LIZJ() || ((IWebViewModuleFilterServiceV2) this.LIZ.getValue()).LIZ(c1242550iKY.LIZ, "body_decrypt_request") || !Intrinsics.areEqual(c1242550iKY.LIZ.source(), "TTNet")) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final ITimonSystem.ExecuteResult LIZIZ(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) {
        String strLIZLLL;
        String strLIZLLL2;
        C1243010iLI c1243010iLI;
        C813370Voi c813370VoiLJIIIIZZ;
        String str;
        long j;
        String str2;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        InterfaceC1242780iKv<?> interfaceC1242780iKv = c1242550iKY.LIZ;
        Lazy lazy = DownLinkEncryptionConfigManager.LIZ;
        if (DownLinkEncryptionConfigManager.LIZIZ(interfaceC1242780iKv.getPath(), interfaceC1242780iKv.getHost()) != null) {
            ALogCache aLogCache = new ALogCache();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("bd-timon-version", "4.0.28");
            linkedHashMap.put("bd-timon-ts", String.valueOf(System.currentTimeMillis()));
            String str3 = "";
            if (!ZdpSdkManager.LJFF()) {
                ZdpSdkManager.LIZLLL();
                c1243010iLI = new C1243010iLI(null, linkedHashMap, null, null, false, false, 61);
            } else {
                linkedHashMap.put("bd-timon-client-crt", ZdpSdkManager.LIZ());
                byte[] bytes = ZdpSdkManager.LIZIZ().getBytes(Charsets.UTF_8);
                Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                String strEncodeToString = Base64.encodeToString(bytes, 0);
                Intrinsics.checkExpressionValueIsNotNull(strEncodeToString, "Base64.encodeToString(to…eArray(), Base64.DEFAULT)");
                linkedHashMap.put("bd-timon-client-pk", StringsKt__StringsJVMKt.replace$default(strEncodeToString, "\n", "", false, 4, (Object) null));
                String strLIZIZ = ZdpSdkManager.LIZIZ();
                String path = interfaceC1242780iKv.getPath();
                if (path == null) {
                    path = "";
                }
                TicketGuardManager ticketGuardManager = C812780Vnl.LIZ;
                if (ticketGuardManager == null || (strLIZLLL = ticketGuardManager.LIZLLL(strLIZIZ, path)) == null) {
                    strLIZLLL = "";
                }
                linkedHashMap.put("bd-timon-req-sign", strLIZLLL);
                TicketGuardManager ticketGuardManager2 = C812780Vnl.LIZ;
                if (ticketGuardManager2 == null || (c813370VoiLJIIIIZZ = ticketGuardManager2.LJIIIIZZ()) == null || (strLIZLLL2 = c813370VoiLJIIIIZZ.LIZLLL()) == null) {
                    strLIZLLL2 = "";
                }
                linkedHashMap.put("bd-timon-local-server-crt-sn", strLIZLLL2);
                Map<String, List<String>> queries = interfaceC1242780iKv.getQueries();
                if (!queries.isEmpty()) {
                    Iterator<Map.Entry<String, List<String>>> it = queries.entrySet().iterator();
                    while (it.hasNext()) {
                        if (StringsKt__StringsJVMKt.equals(it.next().getKey(), "device_platform", true)) {
                            c1243010iLI = new C1243010iLI(null, linkedHashMap, null, null, false, false, 61);
                            break;
                        }
                    }
                    c1243010iLI = new C1243010iLI(MapsKt__MapsJVMKt.mapOf(new Pair("device_platform", "android")), linkedHashMap, null, null, false, false, 60);
                } else {
                    c1243010iLI = new C1243010iLI(MapsKt__MapsJVMKt.mapOf(new Pair("device_platform", "android")), linkedHashMap, null, null, false, false, 60);
                }
            }
            Map<String, String> map = c1243010iLI.LIZIZ;
            if (map.get("bd-timon-client-pk") == null) {
                str = "Zdp not ready or cert is empty";
                ALogCache.LIZ(aLogCache, "BodyDecryptRequest", "Zdp not ready or cert is empty");
            } else {
                String str4 = map.get("bd-timon-client-pk");
                if (str4 != null && str4.length() == 0) {
                    str = "Zdp public key is empty";
                } else {
                    String str5 = map.get("bd-timon-req-sign");
                    if (str5 != null && str5.length() == 0) {
                        str = "Zdp path sign failed";
                    } else {
                        String str6 = map.get("bd-timon-local-server-crt-sn");
                        if (str6 != null && str6.length() == 0) {
                            str = "Zdp local server version is empty";
                        } else {
                            str = null;
                        }
                    }
                }
            }
            if (aLogCache.LIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[length] Client cert: ");
                String str7 = map.get("bd-timon-client-crt");
                if (str7 != null) {
                    numValueOf = Integer.valueOf(str7.length());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", public key: ");
                String str8 = map.get("bd-timon-client-pk");
                if (str8 != null) {
                    numValueOf2 = Integer.valueOf(str8.length());
                } else {
                    numValueOf2 = null;
                }
                sb.append(numValueOf2);
                sb.append(", ");
                sb.append("local server version: ");
                String str9 = map.get("bd-timon-local-server-crt-sn");
                if (str9 != null) {
                    numValueOf3 = Integer.valueOf(str9.length());
                } else {
                    numValueOf3 = null;
                }
                sb.append(numValueOf3);
                sb.append(", sign: ");
                String str10 = map.get("bd-timon-req-sign");
                if (str10 != null) {
                    numValueOf4 = Integer.valueOf(str10.length());
                } else {
                    numValueOf4 = null;
                }
                sb.append(numValueOf4);
                ALogCache.LIZ(aLogCache, "BodyDecryptRequest", StringBuilderCache.release(sb));
            }
            if (DownLinkEncryptionConfigManager.LIZJ()) {
                String path2 = interfaceC1242780iKv.getPath();
                if (path2 == null) {
                    path2 = "";
                }
                String host = interfaceC1242780iKv.getHost();
                if (host == null) {
                    host = "";
                }
                if (str == null) {
                    j = 1;
                } else {
                    j = 0;
                    str3 = str;
                }
                if (str == null) {
                    str2 = "2001";
                } else {
                    str2 = "3001";
                }
                C1243270iLi c1243270iLi = new C1243270iLi(path2, host, "uplink", j, str3, "", "", 0L, str2, "");
                Lazy lazy2 = TMThreadUtils.LIZ;
                TMThreadUtils.LIZ(new ALambdaS858S0100000_27(c1243270iLi, 100));
            }
            aLogCache.LIZIZ();
            InterfaceC1242790iKw interfaceC1242790iKwLIZIZ = interfaceC1242780iKv.LIZIZ();
            boolean z = false;
            for (Map.Entry<String, String> entry : c1243010iLI.LIZIZ.entrySet()) {
                interfaceC1242790iKwLIZIZ.LJI(entry.getKey(), entry.getValue());
                z = true;
            }
            for (Map.Entry<String, String> entry2 : c1243010iLI.LIZ.entrySet()) {
                interfaceC1242790iKwLIZIZ.LJ(entry2.getKey(), entry2.getValue());
                z = true;
            }
            Iterator<T> it2 = c1243010iLI.LIZJ.iterator();
            while (it2.hasNext()) {
                interfaceC1242790iKwLIZIZ.LJFF((String) it2.next());
                z = true;
            }
            String str11 = c1243010iLI.LIZLLL;
            if (str11 != null) {
                interfaceC1242790iKwLIZIZ.LIZIZ(str11);
                z = true;
            }
            if (c1243010iLI.LJ) {
                interfaceC1242790iKwLIZIZ.LIZ();
                z = true;
            }
            if (c1243010iLI.LJFF) {
                interfaceC1242790iKwLIZIZ.LIZLLL();
            } else if (!z) {
                return new ITimonSystem.ExecuteResult(0, (Function0) null, 6);
            }
            return new ITimonSystem.ExecuteResult(1, (Function0) null, 6);
        }
        return new ITimonSystem.ExecuteResult(100, (Function0) null, 6);
    }
}
