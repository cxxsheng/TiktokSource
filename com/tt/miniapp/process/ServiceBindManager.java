package com.tt.miniapp.process;

import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import com.tt.miniapphost.process.callback.IpcCallbackManagerProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class ServiceBindManager {
    public Set<HostProcessLifeListener> mHostProcessLifeListenerList;

    public static class Holder {
        public static ServiceBindManager mInstance = new ServiceBindManager();
    }

    public interface HostProcessLifeListener {
        void onAlive(boolean z);

        void onDied();
    }

    public static ServiceBindManager getInstance() {
        return Holder.mInstance;
    }

    public ServiceBindManager() {
        this.mHostProcessLifeListenerList = new CopyOnWriteArraySet();
    }

    public void notifyHostBinderDied() throws JSONException {
        DebugUtil.outputError("ServiceBindManager", "Host process has been killed.");
        IpcCallbackManagerProxy.getInstance().onCallProcessDead("hostProcess");
        onHostProcessDied();
    }

    private void onHostProcessDied() throws JSONException {
        ArrayList arrayList;
        BdpAppContext bdpAppContext;
        synchronized (this) {
            arrayList = new ArrayList(this.mHostProcessLifeListenerList);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((HostProcessLifeListener) it.next()).onDied();
        }
        List<BdpAppContext> allAppContext = AppContextManager.getAllAppContext();
        Iterator<BdpAppContext> it2 = allAppContext.iterator();
        while (it2.hasNext()) {
            if (it2.next().getCurrentActivity() != null) {
                if (allAppContext.size() > 0) {
                    bdpAppContext = allAppContext.get(0);
                } else {
                    bdpAppContext = null;
                }
                AppBrandMonitor.reportError(bdpAppContext, null, null, "mp_special_error", "host process died", null);
                return;
            }
        }
        ProcessUtils.killCurrentMiniAppProcess();
    }

    public void onBindService(boolean z) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.mHostProcessLifeListenerList);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((HostProcessLifeListener) it.next()).onAlive(z);
        }
    }

    public void registerHostProcessLifeListener(HostProcessLifeListener hostProcessLifeListener) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ServiceBindManager", "registerHostProcessLifeListener:", hostProcessLifeListener);
        }
        if (hostProcessLifeListener == null) {
            return;
        }
        synchronized (this) {
            this.mHostProcessLifeListenerList.add(hostProcessLifeListener);
        }
    }

    public void unregisterHostProcessLifeListener(HostProcessLifeListener hostProcessLifeListener) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ServiceBindManager", "unregisterHostProcessLifeListener:", hostProcessLifeListener);
        }
        if (hostProcessLifeListener == null) {
            return;
        }
        synchronized (this) {
            this.mHostProcessLifeListenerList.remove(hostProcessLifeListener);
        }
    }
}
