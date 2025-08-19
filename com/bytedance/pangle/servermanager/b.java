package com.bytedance.pangle.servermanager;

import O.O;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.d;
import com.bytedance.pangle.e;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.service.client.ServiceManagerNative;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class b {
    public static final Object a = new Object();
    public static final Object b = new Object();
    public static final Object c = new Object();
    public static final Map<String, Boolean> d = new ConcurrentHashMap();
    public static final Map<String, e> e = new ConcurrentHashMap();
    public static d f;

    public static d a() {
        Boolean bool = d.get("main");
        if (bool == null || !bool.booleanValue()) {
            f = null;
        }
        if (f == null) {
            synchronized (c) {
                d dVar = (d) a("package", "main");
                if (dVar == null) {
                    ZeusLogger.errReport("Zeus/server_pangle", "getPackageManager failed!!!");
                    return null;
                }
                f = dVar;
            }
        }
        return f;
    }

    public static e a(String str) {
        Boolean bool = d.get(str);
        if (bool == null || !bool.booleanValue()) {
            e.remove(str);
        }
        Map<String, e> map = e;
        if (map.get(str) == null) {
            synchronized (b) {
                e eVar = (e) a("service", str);
                if (eVar == null) {
                    ZeusLogger.errReport("Zeus/server_pangle", "getServiceManager failed!!!");
                    return null;
                }
                map.put(str, eVar);
            }
        }
        return map.get(str);
    }

    public static IInterface a(String str, final String str2) throws RemoteException {
        final IBinder iBinder;
        if (Zeus.hasInit()) {
            ProviderInfo providerInfo = Zeus.getServerManagerHashMap().get(str2);
            if (providerInfo != null) {
                Bundle bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call = GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(Zeus.getAppApplication().getContentResolver(), Uri.parse(O.C("content://", providerInfo.authority)), "query_binder", str, null);
                if (bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call != null) {
                    bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.setClassLoader(AbsServerManager.class.getClassLoader());
                    a aVar = (a) bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getParcelable("binder");
                    if (aVar != null && (iBinder = aVar.a) != null && iBinder.isBinderAlive()) {
                        try {
                            iBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: com.bytedance.pangle.servermanager.b.1
                                @Override // android.os.IBinder.DeathRecipient
                                public final void binderDied() {
                                    b.d.put(str2, Boolean.FALSE);
                                    ZeusLogger.w("Zeus/server_pangle", "generateServerManager binderDied.");
                                    HashMap<ServiceConnection, HashSet<ComponentName>> map = ServiceManagerNative.getInstance().process2ConnAndService.get(iBinder);
                                    for (ServiceConnection serviceConnection : map.keySet()) {
                                        Iterator<ComponentName> it = map.get(serviceConnection).iterator();
                                        while (it.hasNext()) {
                                            serviceConnection.onServiceDisconnected(it.next());
                                        }
                                    }
                                }
                            }, 0);
                            d.put(str2, Boolean.TRUE);
                            int iHashCode = str.hashCode();
                            if (iHashCode != -807062458) {
                                if (iHashCode == 1984153269 && str.equals("service")) {
                                    return e.a.a(iBinder);
                                }
                            } else if (str.equals("package")) {
                                return d.a.a(iBinder);
                            }
                        } catch (RemoteException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.pan24.servermanager.b", "a", "android/os/RemoteException", ProfileManager.VERSION);
                            ZeusLogger.errReport("Zeus/server_pangle", "generateServerManager failed.", e2);
                        }
                    }
                }
                return null;
            }
            throw new RuntimeException("宿主中没有找对对应进程的serverManager ".concat(String.valueOf(str2)));
        }
        throw new RuntimeException("generateServerManager 请先初始化Zeus, processName:".concat(String.valueOf(str2)));
    }
}
