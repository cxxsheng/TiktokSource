package com.tt.miniapp.event.remedy;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.process.manager.base.ProcessStatusListener;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class InnerMiniProcessLogHelper {
    public static final Map<String, InnerEventHandler> sEventLogHandlerMap = new ConcurrentHashMap();

    static {
        MiniAppLaunchInfoPool.getAppXProcessMonitor().addStatusListener(new ProcessStatusListener() { // from class: com.tt.miniapp.event.remedy.InnerMiniProcessLogHelper.1
            @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
            public void onAlive(ProcessMonitor processMonitor) {
            }

            @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
            public void onDied(List<String> list, ProcessMonitor processMonitor) {
                InnerMiniProcessLogHelper.onMiniAppProcessDied(list);
            }
        });
    }

    public static void onMiniAppProcessDied(List<String> list) {
        InnerEventHandler innerEventHandler;
        if (list.size() > 0) {
            for (String str : list) {
                if (!TextUtils.isEmpty(str) && (innerEventHandler = sEventLogHandlerMap.get(str)) != null) {
                    innerEventHandler.onDied();
                }
            }
        }
        ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        Iterator<Map.Entry<String, InnerEventHandler>> it = sEventLogHandlerMap.entrySet().iterator();
        while (it.hasNext()) {
            InnerEventHandler value = it.next().getValue();
            if (value != null && MiniAppLaunchInfoPool.getBindLaunchInfo(value.mMiniAppId) == null) {
                value.onDied();
                it.remove();
            }
        }
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMiniAppProcessDied: {event:");
            sb.append(sEventLogHandlerMap.size());
            sb.append("}");
            BdpLogger.d("tma_InnerMiniProcessLogHelper", StringBuilderCache.release(sb));
        }
    }

    public static boolean innerHandleEventLog(String str, JSONObject jSONObject) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("innerHandleEventLog: ");
            sb.append(str);
            sb.append(", ");
            sb.append(jSONObject);
            BdpLogger.d("tma_InnerMiniProcessLogHelper", StringBuilderCache.release(sb));
        }
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return false;
        }
        String strOptString = jSONObject.optString("mp_id");
        if (TextUtils.isEmpty(strOptString)) {
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("49411_innerHandleEventLog: empty appId: ");
                sb2.append(strOptString);
                BdpLogger.d("tma_InnerMiniProcessLogHelper", StringBuilderCache.release(sb2));
            }
            return jSONObject.optBoolean("__inner_handled", false);
        }
        Map<String, InnerEventHandler> map = sEventLogHandlerMap;
        if (map.get(strOptString) == null) {
            synchronized (map) {
                if (map.get(strOptString) == null) {
                    InnerEventHandler innerEventHandler = new InnerEventHandler(strOptString);
                    map.put(strOptString, innerEventHandler);
                    LaunchInfo bindLaunchInfo = ProcessManager.getBindLaunchInfo(strOptString);
                    if (bindLaunchInfo != null) {
                        String str2 = bindLaunchInfo.getProcessMonitor().processName;
                        if (bindLaunchInfo.getProcessMonitor().getBdpIpc().isConnected()) {
                            innerEventHandler.onAlive(str2);
                        }
                    }
                }
            }
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("49411_mem_event_handler_add: ");
                sb3.append(strOptString);
                sb3.append(" : ");
                sb3.append(map.size());
                BdpLogger.d("tma_InnerMiniProcessLogHelper", StringBuilderCache.release(sb3));
            }
        }
        InnerEventHandler innerEventHandler2 = map.get(strOptString);
        boolean zOptBoolean = jSONObject.optBoolean("__inner_handled", false);
        if (innerEventHandler2 != null) {
            return innerEventHandler2.handle(new EventEntity(str, jSONObject, zOptBoolean));
        }
        return zOptBoolean;
    }
}
