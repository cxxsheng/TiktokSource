package com.ss.cast.discovery.ssdp;

import android.text.TextUtils;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.cast.common.utils.DLNAOptionUtils;
import com.byted.cast.linkcommon.cybergarage.cast.CastSSDPPacket;
import com.byted.cast.linkcommon.cybergarage.util.ListenerList;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class CastControlPoint {
    public static final String TAG = "CastControlPoint";
    public ContextManager.CastContext mCastContext;
    public boolean mIsStart;
    public CastLogger mLogger;
    public CastMonitor mMonitor;
    public String mProtocol;
    public String mSearchTarget;
    public String mSourceVersion;
    public CastSSDPNotifySocketList mSsdpNotifySocketList;
    public CastSSDPSearchResponseSocketList mSsdpSearchResponseSocketList;
    public ListenerList deviceChangeListenerList = new ListenerList();
    public final ReentrantReadWriteLock devLock = new ReentrantReadWriteLock();
    public final ConcurrentHashMap<String, CastDevice> mDeviceMap = new ConcurrentHashMap<>();
    public int searchCount = 0;

    private CastSSDPNotifySocketList getSSDPNotifySocketList() {
        return this.mSsdpNotifySocketList;
    }

    private CastSSDPSearchResponseSocketList getSSDPSearchResponseSocketList() {
        return this.mSsdpSearchResponseSocketList;
    }

    public String getProtocol() {
        return this.mProtocol;
    }

    public String getSearchTarget() {
        return this.mSearchTarget;
    }

    public String getSourceVersion() {
        return this.mSourceVersion;
    }

    public boolean isStart() {
        return this.mIsStart;
    }

    public void clearDeviceList() {
        this.mDeviceMap.clear();
    }

    public boolean stop() throws IOException {
        CastLogger castLogger = this.mLogger;
        String str = TAG;
        castLogger.i(str, " stop begin");
        CastSSDPNotifySocketList sSDPNotifySocketList = getSSDPNotifySocketList();
        sSDPNotifySocketList.stop();
        sSDPNotifySocketList.close();
        sSDPNotifySocketList.clear();
        CastSSDPSearchResponseSocketList sSDPSearchResponseSocketList = getSSDPSearchResponseSocketList();
        sSDPSearchResponseSocketList.stop();
        sSDPSearchResponseSocketList.close();
        sSDPSearchResponseSocketList.clear();
        this.mIsStart = false;
        this.mLogger.i(str, " stop end");
        return true;
    }

    public void search() {
        final CastSSDPSearchRequest castSSDPSearchRequest = new CastSSDPSearchRequest(this.mCastContext);
        castSSDPSearchRequest.setProtocol(getProtocol());
        castSSDPSearchRequest.setSearchTarget(getSearchTarget());
        castSSDPSearchRequest.setSourceVersion(getSourceVersion());
        castSSDPSearchRequest.setProtocolVersion(ProfileManager.VERSION);
        final CastSSDPSearchResponseSocketList sSDPSearchResponseSocketList = getSSDPSearchResponseSocketList();
        if (DLNAOptionUtils.isEnableSsdpCycleSearch(this.mCastContext)) {
            this.searchCount = 0;
            Dispatcher.getInstance().shutdownScheduleService("bdlink_browse");
            Dispatcher.getInstance().schedule("bdlink_browse", new Runnable() { // from class: com.ss.cast.discovery.ssdp.CastControlPoint.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    CastSSDPSearchResponseSocketList castSSDPSearchResponseSocketList = sSDPSearchResponseSocketList;
                    if (castSSDPSearchResponseSocketList != null && !castSSDPSearchResponseSocketList.isEmpty()) {
                        sSDPSearchResponseSocketList.post(castSSDPSearchRequest, DLNAOptionUtils.isEnableSourceBDLinkSSDPBroadcast(CastControlPoint.this.mCastContext));
                        CastControlPoint castControlPoint = CastControlPoint.this;
                        castControlPoint.searchCount++;
                        CastLogger castLogger = castControlPoint.mLogger;
                        String str = CastControlPoint.TAG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("searchCount is ");
                        sb.append(CastControlPoint.this.searchCount);
                        castLogger.d(str, StringBuilderCache.release(sb));
                        int i = CastControlPoint.this.searchCount;
                        if (i == 15) {
                            Dispatcher.getInstance().shutdownScheduleService("bdlink_browse");
                            Dispatcher.getInstance().schedule("bdlink_browse", this, 3, 3);
                            CastControlPoint.this.mLogger.d(str, "change to slow search");
                            return;
                        } else {
                            if (i < 30) {
                                return;
                            }
                            Dispatcher.getInstance().shutdownScheduleService("bdlink_browse");
                            CastControlPoint.this.mLogger.d(str, "reach max search count, stop cyclic search");
                            return;
                        }
                    }
                    Dispatcher.getInstance().shutdownScheduleService("bdlink_browse");
                    CastControlPoint.this.mLogger.d(CastControlPoint.TAG, "no available socket, stop cyclic search");
                }
            }, 1, 0);
            return;
        }
        sSDPSearchResponseSocketList.post(castSSDPSearchRequest, DLNAOptionUtils.isEnableSourceBDLinkSSDPBroadcast(this.mCastContext));
    }

    public boolean start() throws JSONException, IOException {
        CastLogger castLogger = this.mLogger;
        String str = TAG;
        castLogger.d(str, " start begin");
        stop();
        CastSSDPNotifySocketList sSDPNotifySocketList = getSSDPNotifySocketList();
        if (!sSDPNotifySocketList.open(DLNAOptionUtils.isEnableSourceBDLinkSSDPBroadcast(this.mCastContext))) {
            this.mLogger.w(str, " ssdp notify socket open failed");
            this.mMonitor.getSourceMonitor().trackSsdpErrorEvent("ssdp_start_browse_failed", 1001, "ssdp notify socket open failed");
            return false;
        }
        sSDPNotifySocketList.setControlPoint(this);
        sSDPNotifySocketList.start();
        CastSSDPSearchResponseSocketList sSDPSearchResponseSocketList = getSSDPSearchResponseSocketList();
        if (!sSDPSearchResponseSocketList.open(0)) {
            this.mLogger.i(str, " ssdp search response socket open failed");
            this.mMonitor.getSourceMonitor().trackSsdpErrorEvent("ssdp_start_browse_failed", 1002, "ssdp search response socket open failed");
            return false;
        }
        sSDPSearchResponseSocketList.setControlPoint(this);
        sSDPSearchResponseSocketList.start();
        search();
        this.mIsStart = true;
        this.mLogger.i(str, " start end");
        return true;
    }

    public void searchResponseReceived(CastSSDPPacket castSSDPPacket) {
        addDevice(castSSDPPacket);
    }

    public void setProtocol(String str) {
        this.mProtocol = str;
    }

    public void setSearchTarget(String str) {
        this.mSearchTarget = str;
    }

    public void setSourceVersion(String str) {
        this.mSourceVersion = str;
    }

    public void addDeviceChangeListener(CastDeviceChangeListener castDeviceChangeListener) {
        this.deviceChangeListenerList.add(castDeviceChangeListener);
    }

    public void removeDeviceChangeListener(CastDeviceChangeListener castDeviceChangeListener) {
        this.deviceChangeListenerList.remove(castDeviceChangeListener);
    }

    public void notifyReceived(CastSSDPPacket castSSDPPacket) {
        if (castSSDPPacket.isAlive()) {
            addDevice(castSSDPPacket);
        } else {
            if (!castSSDPPacket.isByeBye()) {
                return;
            }
            removeDevice(castSSDPPacket);
        }
    }

    public void performAddDeviceListener(CastDevice castDevice) {
        int size = this.deviceChangeListenerList.size();
        for (int i = 0; i < size; i++) {
            ((CastDeviceChangeListener) this.deviceChangeListenerList.get(i)).deviceAdded(castDevice);
        }
    }

    public void performRemoveDeviceListener(CastDevice castDevice) {
        int size = this.deviceChangeListenerList.size();
        for (int i = 0; i < size; i++) {
            ((CastDeviceChangeListener) this.deviceChangeListenerList.get(i)).deviceRemoved(castDevice);
        }
    }

    public CastControlPoint(ContextManager.CastContext castContext) {
        this.mCastContext = castContext;
        this.mLogger = ContextManager.getLogger(castContext);
        this.mMonitor = ContextManager.getMonitor(castContext);
        this.mSsdpNotifySocketList = new CastSSDPNotifySocketList(castContext, null);
        this.mSsdpSearchResponseSocketList = new CastSSDPSearchResponseSocketList(castContext, null);
    }

    private void addDevice(CastDevice castDevice) {
        if (castDevice == null) {
            return;
        }
        this.devLock.writeLock().lock();
        try {
            performAddDeviceListener(castDevice);
            this.mDeviceMap.put(castDevice.getDeviceId(), castDevice);
        } finally {
            this.devLock.writeLock().unlock();
        }
    }

    private void removeDevice(CastDevice castDevice) {
        this.devLock.writeLock().lock();
        try {
            performRemoveDeviceListener(castDevice);
            this.mDeviceMap.remove(castDevice.getDeviceId());
        } finally {
            this.devLock.writeLock().unlock();
        }
    }

    public void onDeviceOffline(ServiceInfo serviceInfo) {
        if (serviceInfo == null) {
            return;
        }
        Iterator<Map.Entry<String, CastDevice>> it = this.mDeviceMap.entrySet().iterator();
        while (it.hasNext()) {
            CastDevice value = it.next().getValue();
            if (serviceInfo.ip.equals(value.getIp()) && serviceInfo.port == value.getPort()) {
                removeDevice(value);
            }
        }
    }

    private void addDevice(CastSSDPPacket castSSDPPacket) throws JSONException {
        CastLogger castLogger = this.mLogger;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" addDevice ssdpPacket is ");
        sb.append(castSSDPPacket);
        castLogger.d(str, StringBuilderCache.release(sb));
        if (castSSDPPacket == null) {
            this.mLogger.d(str, " addDevice ssdpPacket is null");
            return;
        }
        String protocol = castSSDPPacket.getProtocol();
        if (!TextUtils.isEmpty(protocol) && protocol.equals(getProtocol())) {
            String service = castSSDPPacket.getService();
            if (!TextUtils.isEmpty(service) && service.equals(getSearchTarget())) {
                HashMap map = new HashMap();
                map.put("ssdp_packet", castSSDPPacket.toString());
                map.put("ssdp_type", "alive");
                this.mMonitor.getSourceMonitor().trackSsdpBrowseEvent("ssdp_receive_success", map);
                CastDevice castDevice = new CastDevice(this.mCastContext);
                castDevice.setDeviceId(castSSDPPacket.getDeviceId());
                castDevice.setServiceType(castSSDPPacket.getService());
                castDevice.setProtocol(castSSDPPacket.getProtocol());
                castDevice.setIp(castSSDPPacket.getIp());
                castDevice.setPort(Integer.parseInt(castSSDPPacket.getPort()));
                castDevice.setMyName(castSSDPPacket.getMyName());
                castDevice.setSinkVersion(castSSDPPacket.getSinkVersion());
                addDevice(castDevice);
                return;
            }
            this.mLogger.d(str, " addDevice service error");
            return;
        }
        this.mLogger.d(str, " addDevice protocol error");
    }

    private void removeDevice(CastSSDPPacket castSSDPPacket) throws JSONException {
        CastLogger castLogger = this.mLogger;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" removeDevice ssdpPacket is ");
        sb.append(castSSDPPacket);
        castLogger.d(str, StringBuilderCache.release(sb));
        if (castSSDPPacket == null) {
            this.mLogger.d(str, " removeDevice ssdpPacket is null");
            return;
        }
        String protocol = castSSDPPacket.getProtocol();
        if (!TextUtils.isEmpty(protocol) && protocol.equals(getProtocol())) {
            String service = castSSDPPacket.getService();
            if (!TextUtils.isEmpty(service) && service.equals(getSearchTarget())) {
                HashMap map = new HashMap();
                map.put("ssdp_packet", castSSDPPacket.toString());
                map.put("ssdp_type", "byebye");
                this.mMonitor.getSourceMonitor().trackSsdpBrowseEvent("ssdp_receive_success", map);
                String deviceId = castSSDPPacket.getDeviceId();
                this.devLock.writeLock().lock();
                try {
                    if (this.mDeviceMap.containsKey(deviceId)) {
                        performRemoveDeviceListener(this.mDeviceMap.get(deviceId));
                        this.mDeviceMap.remove(deviceId);
                    }
                    return;
                } finally {
                    this.devLock.writeLock().unlock();
                }
            }
            this.mLogger.d(str, " removeDevice service error");
            return;
        }
        this.mLogger.d(str, " removeDevice protocol error");
    }
}
