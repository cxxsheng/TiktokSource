package com.tt.miniapp.service.hostevent;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.tt.miniapp.process.bridge.InnerMiniAppProcessBridge;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class HostEventServiceImpl implements HostEventService {
    public final ConcurrentHashMap<String, Vector<String>> mHostEventNameMap = new ConcurrentHashMap<>();

    @Override // com.tt.miniapp.service.hostevent.HostEventService
    public void dispatchHostEvent(String str, JSONObject jSONObject) {
        dispatchHostEvent("", str, jSONObject);
    }

    @Override // com.tt.miniapp.service.hostevent.HostEventService
    public void hostProcessAddHostEventListener(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        String strCheckAndModifyEventNName = HostEventUtils.checkAndModifyEventNName(str2);
        synchronized (this.mHostEventNameMap) {
            Vector<String> vector = this.mHostEventNameMap.get(str);
            if (vector == null) {
                vector = new Vector<>();
                this.mHostEventNameMap.put(str, vector);
            }
            if (vector.contains(strCheckAndModifyEventNName)) {
                return;
            }
            vector.add(strCheckAndModifyEventNName);
        }
    }

    @Override // com.tt.miniapp.service.hostevent.HostEventService
    public void hostProcessRemoveHostEventListener(String str, String str2) {
        synchronized (this.mHostEventNameMap) {
            if (str2 == null) {
                this.mHostEventNameMap.remove(str);
                return;
            }
            String strCheckAndModifyEventNName = HostEventUtils.checkAndModifyEventNName(str2);
            Vector<String> vector = this.mHostEventNameMap.get(str);
            if (vector == null) {
                return;
            }
            vector.remove(strCheckAndModifyEventNName);
            if (vector.isEmpty()) {
                this.mHostEventNameMap.remove(str);
            }
        }
    }

    @Override // com.tt.miniapp.service.hostevent.HostEventService
    public void dispatchHostEvent(String str, String str2, JSONObject jSONObject) {
        if (!TextUtils.isEmpty(str2) && !this.mHostEventNameMap.isEmpty()) {
            String strCheckAndModifyEventNName = HostEventUtils.checkAndModifyEventNName(str2);
            ArrayList arrayList = new ArrayList();
            synchronized (this.mHostEventNameMap) {
                for (Map.Entry<String, Vector<String>> entry : this.mHostEventNameMap.entrySet()) {
                    String key = entry.getKey();
                    Iterator<String> it = entry.getValue().iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        if (TextUtils.equals(next, strCheckAndModifyEventNName)) {
                            arrayList.add(new Pair(key, next));
                        }
                    }
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Pair pair = (Pair) it2.next();
                notifyMiniAppHostEvent(str, (String) pair.first, (String) pair.second, jSONObject);
            }
        }
    }

    private boolean notifyMiniAppHostEvent(String str, String str2, String str3, JSONObject jSONObject) {
        String strCheckAndModifyEventNName = HostEventUtils.checkAndModifyEventNName(str3);
        if (!TextUtils.isEmpty(str2)) {
            LaunchInfo bindLaunchInfo = MiniAppLaunchInfoPool.getBindLaunchInfo(str2);
            if (bindLaunchInfo != null) {
                InnerMiniAppProcessBridge.dispatchHostEventToMiniApp(str, bindLaunchInfo, str2, strCheckAndModifyEventNName, jSONObject);
                return true;
            }
            if (ProcessUtil.isMainProcess(BdpBaseApp.getApplication())) {
                BdpLogger.w("host_event", "notifyMiniAppHostEvent info is null");
                HostEventMiniAppService hostEventMiniAppService = (HostEventMiniAppService) BdpManager.getInst().getService(HostEventMiniAppService.class);
                if (hostEventMiniAppService != null) {
                    if (TextUtils.isEmpty(str)) {
                        hostEventMiniAppService.onReceiveMiniAppHostEvent(str2, strCheckAndModifyEventNName, jSONObject);
                        return true;
                    }
                    hostEventMiniAppService.onReceiveMiniAppHostEvent(str, str2, strCheckAndModifyEventNName, jSONObject);
                    return true;
                }
            }
        }
        return false;
    }
}
