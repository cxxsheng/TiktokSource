package com.ss.cast.discovery.nsd;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.api.ICastSource;
import com.byted.cast.common.source.SearchType;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.cast.common.utils.DLNAOptionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.cast.discovery.IDeviceOfflineListener;
import com.ss.cast.discovery.IGetDeviceListListener;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes43.dex */
public class BDLinkServiceDetector {
    public final ICastSource bdlinkSource;
    public final Handler handler;
    public IDeviceOfflineListener iDeviceOfflineListener;
    public IGetDeviceListListener iGetDeviceListListener;
    public volatile boolean isStart;
    public ContextManager.CastContext mCastContext;
    public CastLogger mLogger;

    public boolean isStart() {
        return this.isStart;
    }

    private void removeAllMsg() {
        QmiHandler.removeCallbacksAndMessages2(this.handler, null);
    }

    public void sendDetectMsg() {
        long bdlinkDeviceOfflineDetectInterval = DLNAOptionUtils.getBdlinkDeviceOfflineDetectInterval(this.mCastContext);
        QmiHandler.removeMessages2(this.handler, 1);
        this.handler.sendEmptyMessageDelayed(1, bdlinkDeviceOfflineDetectInterval);
    }

    public void startDetect() {
        this.mLogger.i("BDLinkServiceDetector", "startDetect");
        if (this.isStart) {
            this.mLogger.w("BDLinkServiceDetector", "has started");
        } else {
            this.isStart = true;
            sendDetectMsg();
        }
    }

    public void stopDetect() {
        this.mLogger.i("BDLinkServiceDetector", "stopDetect");
        if (!this.isStart) {
            this.mLogger.w("BDLinkServiceDetector", "has stopped");
        } else {
            this.isStart = false;
            removeAllMsg();
        }
    }

    public void handleDetectMessage() {
        IGetDeviceListListener iGetDeviceListListener;
        if (this.bdlinkSource != null && (iGetDeviceListListener = this.iGetDeviceListListener) != null) {
            List<ServiceInfo> listOnGetDeviceList = iGetDeviceListListener.onGetDeviceList(SearchType.MDNS);
            List<ServiceInfo> listOnGetDeviceList2 = this.iGetDeviceListListener.onGetDeviceList(SearchType.SSDP);
            if (listOnGetDeviceList != null && !listOnGetDeviceList.isEmpty()) {
                Iterator<ServiceInfo> it = listOnGetDeviceList.iterator();
                while (it.hasNext()) {
                    detectService(it.next());
                }
            }
            if (listOnGetDeviceList2 != null && !listOnGetDeviceList2.isEmpty()) {
                for (ServiceInfo serviceInfo : listOnGetDeviceList2) {
                    if (!hasServiceInfo(serviceInfo, listOnGetDeviceList)) {
                        detectService(serviceInfo);
                    }
                }
                return;
            }
            return;
        }
        this.mLogger.w("BDLinkServiceDetector", "handleDetectMessage bdlinkSource is null or iGetDeviceListListener is null");
    }

    public void setDeviceOfflineListener(IDeviceOfflineListener iDeviceOfflineListener) {
        this.iDeviceOfflineListener = iDeviceOfflineListener;
    }

    public void setGetDeviceListListener(IGetDeviceListListener iGetDeviceListListener) {
        this.iGetDeviceListListener = iGetDeviceListListener;
    }

    public void detectService(final ServiceInfo serviceInfo) {
        Dispatcher.getInstance().enqueue(new Runnable() { // from class: com.ss.cast.discovery.nsd.BDLinkServiceDetector.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ServiceInfo serviceInfo2;
                if (BDLinkServiceDetector.this.bdlinkSource != null && (serviceInfo2 = serviceInfo) != null && serviceInfo2.isSupportDetect() && BDLinkServiceDetector.this.isStart) {
                    ServiceInfo currentPlayServiceInfo = BDLinkServiceDetector.this.bdlinkSource.getCurrentPlayServiceInfo();
                    if (currentPlayServiceInfo != null && TextUtils.equals(serviceInfo.name, currentPlayServiceInfo.name) && TextUtils.equals(serviceInfo.ip, currentPlayServiceInfo.ip) && serviceInfo.port == currentPlayServiceInfo.port) {
                        CastLogger castLogger = BDLinkServiceDetector.this.mLogger;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("currentService same with nsdService, currentService: ");
                        sb.append(currentPlayServiceInfo);
                        sb.append(", serviceInfo: ");
                        sb.append(serviceInfo);
                        castLogger.i("BDLinkServiceDetector", StringBuilderCache.release(sb));
                        return;
                    }
                    if (serviceInfo.isSupportPing()) {
                        BDLinkServiceDetector.this.mLogger.i("BDLinkServiceDetector", "use ping detect");
                        ICastSource iCastSource = BDLinkServiceDetector.this.bdlinkSource;
                        ServiceInfo serviceInfo3 = serviceInfo;
                        if (iCastSource.ping(serviceInfo3.ip, serviceInfo3.port)) {
                            CastLogger castLogger2 = BDLinkServiceDetector.this.mLogger;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("detect success, name:");
                            sb2.append(serviceInfo.name);
                            sb2.append(", ip:");
                            sb2.append(serviceInfo.ip);
                            castLogger2.i("BDLinkServiceDetector", StringBuilderCache.release(sb2));
                            serviceInfo.setDetectFailCount(0);
                            return;
                        }
                    } else {
                        BDLinkServiceDetector.this.mLogger.i("BDLinkServiceDetector", "use getDeviceInfo detect");
                        ICastSource iCastSource2 = BDLinkServiceDetector.this.bdlinkSource;
                        ServiceInfo serviceInfo4 = serviceInfo;
                        if (iCastSource2.getSinkDeviceInfo(serviceInfo4.ip, serviceInfo4.port) != null) {
                            CastLogger castLogger3 = BDLinkServiceDetector.this.mLogger;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("detect success, name:");
                            sb3.append(serviceInfo.name);
                            sb3.append(", ip:");
                            sb3.append(serviceInfo.ip);
                            castLogger3.i("BDLinkServiceDetector", StringBuilderCache.release(sb3));
                            serviceInfo.setDetectFailCount(0);
                            return;
                        }
                    }
                    ServiceInfo serviceInfo5 = serviceInfo;
                    serviceInfo5.setDetectFailCount(serviceInfo5.getDetectFailCount() + 1);
                    BDLinkServiceDetector.this.mLogger.i("BDLinkServiceDetector", "detect fail, name:" + serviceInfo.name + ", ip:" + serviceInfo + ", detectFailCount:" + serviceInfo.getDetectFailCount());
                    if (serviceInfo.getDetectFailCount() < 3) {
                        BDLinkServiceDetector.this.handler.postDelayed(new Runnable() { // from class: com.ss.cast.discovery.nsd.BDLinkServiceDetector.2.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                BDLinkServiceDetector.this.detectService(serviceInfo);
                            }
                        }, 1000L);
                        return;
                    } else {
                        BDLinkServiceDetector.this.iDeviceOfflineListener.onServiceOffline(serviceInfo);
                        return;
                    }
                }
                CastLogger castLogger4 = BDLinkServiceDetector.this.mLogger;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("detectService isStart: ");
                sb4.append(BDLinkServiceDetector.this.isStart);
                sb4.append(", nsdService: ");
                sb4.append(serviceInfo);
                castLogger4.w("BDLinkServiceDetector", StringBuilderCache.release(sb4));
            }
        });
    }

    public BDLinkServiceDetector(ContextManager.CastContext castContext, ICastSource iCastSource) {
        this.bdlinkSource = iCastSource;
        this.mCastContext = castContext;
        this.mLogger = ContextManager.getLogger(castContext);
        TransmitHandler transmitHandler = new TransmitHandler(Dispatcher.getInstance().getByteCastThreadLooper(), new Handler.Callback() { // from class: com.ss.cast.discovery.nsd.BDLinkServiceDetector.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    return com_ss_cast_discovery_nsd_BDLinkServiceDetector$1_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public boolean com_ss_cast_discovery_nsd_BDLinkServiceDetector$1_fork_by_async_handleMessage(Message message) {
                if (message.what == 1) {
                    BDLinkServiceDetector.this.handleDetectMessage();
                    if (BDLinkServiceDetector.this.isStart) {
                        BDLinkServiceDetector.this.sendDetectMsg();
                    }
                }
                return true;
            }
        });
        QmiHandler.setName2(transmitHandler, "BDLinkServiceDetector_<init>_handler");
        this.handler = transmitHandler;
    }

    private boolean hasServiceInfo(ServiceInfo serviceInfo, List<ServiceInfo> list) {
        if (serviceInfo != null && list != null && !list.isEmpty()) {
            for (ServiceInfo serviceInfo2 : list) {
                if (serviceInfo2.ip.equals(serviceInfo.ip) && serviceInfo2.port == serviceInfo.port) {
                    return true;
                }
            }
            return false;
        }
        this.mLogger.d("BDLinkServiceDetector", " hasServiceInfo return !");
        return false;
    }
}
