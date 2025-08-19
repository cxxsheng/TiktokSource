package com.tt.miniapp.service.hostevent;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.service.protocol.host.method.IHostEventCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.process.ServiceBindManager;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class HostEventMiniAppServiceImpl implements HostEventMiniAppService, ServiceBindManager.HostProcessLifeListener {
    public final HashMap<String, HashMap<String, IHostEventCallback>> mEventCallbackInMiniApp = new HashMap<>();

    @Override // com.tt.miniapp.process.ServiceBindManager.HostProcessLifeListener
    public void onDied() {
    }

    @Override // com.tt.miniapp.process.ServiceBindManager.HostProcessLifeListener
    public void onAlive(boolean z) {
        if (!z || this.mEventCallbackInMiniApp.size() <= 0) {
            return;
        }
        BdpPool.runOnAsyncIfMain(BdpTask.TaskType.CPU, new Runnable() { // from class: com.tt.miniapp.service.hostevent.HostEventMiniAppServiceImpl.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                synchronized (HostEventMiniAppServiceImpl.this.mEventCallbackInMiniApp) {
                    if (HostEventMiniAppServiceImpl.this.mEventCallbackInMiniApp.size() <= 0) {
                        return;
                    }
                    ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).bindHostIpcService();
                    ArrayList arrayList = new ArrayList();
                    Iterator<Map.Entry<String, HashMap<String, IHostEventCallback>>> it = HostEventMiniAppServiceImpl.this.mEventCallbackInMiniApp.entrySet().iterator();
                    while (it.hasNext()) {
                        for (Map.Entry<String, IHostEventCallback> entry : it.next().getValue().entrySet()) {
                            arrayList.add(new Pair(entry.getKey(), HostEventUtils.checkAndModifyEventNName(entry.getValue().getEventName())));
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Pair pair = (Pair) it2.next();
                        InnerHostProcessBridge.addHostListener((String) pair.first, (String) pair.second);
                    }
                }
            }
        });
    }

    @Override // com.tt.miniapp.service.hostevent.HostEventMiniAppService
    public IHostEventCallback getHostEventListener(String str, String str2) {
        HashMap<String, IHostEventCallback> map = this.mEventCallbackInMiniApp.get(str);
        if (map != null) {
            return map.get(str2);
        }
        return null;
    }

    @Override // com.tt.miniapp.service.hostevent.HostEventMiniAppService
    public boolean addHostEventListener(String str, IHostEventCallback iHostEventCallback) {
        ServiceBindManager.getInstance().registerHostProcessLifeListener(this);
        String strCheckAndModifyEventNName = HostEventUtils.checkAndModifyEventNName(iHostEventCallback.getEventName());
        synchronized (this.mEventCallbackInMiniApp) {
            HashMap<String, IHostEventCallback> map = this.mEventCallbackInMiniApp.get(str);
            if (map == null) {
                map = new HashMap<>();
                this.mEventCallbackInMiniApp.put(str, map);
            }
            if (map.containsKey(strCheckAndModifyEventNName)) {
                return false;
            }
            map.put(strCheckAndModifyEventNName, iHostEventCallback);
            InnerHostProcessBridge.addHostListener(str, strCheckAndModifyEventNName);
            return true;
        }
    }

    @Override // com.tt.miniapp.service.hostevent.HostEventMiniAppService
    public void removeHostEventListener(String str, String str2) {
        synchronized (this.mEventCallbackInMiniApp) {
            if (str2 != null) {
                str2 = HostEventUtils.checkAndModifyEventNName(str2);
                HashMap<String, IHostEventCallback> map = this.mEventCallbackInMiniApp.get(str);
                if (map != null && map.containsKey(str2)) {
                    map.remove(str2);
                    if (map.isEmpty()) {
                        this.mEventCallbackInMiniApp.remove(str);
                    }
                } else {
                    return;
                }
            } else {
                this.mEventCallbackInMiniApp.remove(str);
            }
            InnerHostProcessBridge.removeHostListener(str, str2);
            if (this.mEventCallbackInMiniApp.isEmpty()) {
                ServiceBindManager.getInstance().unregisterHostProcessLifeListener(this);
            }
        }
    }

    @Override // com.tt.miniapp.service.hostevent.HostEventMiniAppService
    public void onReceiveMiniAppHostEvent(String str, String str2, JSONObject jSONObject) {
        onReceiveMiniAppHostEvent("", str, str2, jSONObject);
    }

    @Override // com.tt.miniapp.service.hostevent.HostEventMiniAppService
    public void onReceiveMiniAppHostEvent(String str, String str2, String str3, JSONObject jSONObject) {
        String strCheckAndModifyEventNName = HostEventUtils.checkAndModifyEventNName(str3);
        synchronized (this.mEventCallbackInMiniApp) {
            HashMap<String, IHostEventCallback> map = this.mEventCallbackInMiniApp.get(str2);
            if (!ProcessUtil.isMainProcess(BdpBaseApp.getApplication()) && !TextUtils.isEmpty(str) && !str.equals(str2)) {
                return;
            }
            if (map != null && !map.isEmpty()) {
                IHostEventCallback iHostEventCallback = map.get(strCheckAndModifyEventNName);
                if (iHostEventCallback == null) {
                    return;
                }
                iHostEventCallback.onEventCallback(jSONObject);
            }
        }
    }
}
