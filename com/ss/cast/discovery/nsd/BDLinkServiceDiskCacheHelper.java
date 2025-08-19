package com.ss.cast.discovery.nsd;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.Constants;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.MaxSizeLinkedHashMap;
import com.byted.cast.common.PreferenceUtils;
import com.byted.cast.common.SourceMonitorUtils;
import com.byted.cast.common.api.ICastSource;
import com.byted.cast.common.bean.DeviceInfo;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.cast.common.utils.GsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.cast.discovery.IDiskCacheListener;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class BDLinkServiceDiskCacheHelper {
    public static long detectIntervalMills = 15000;
    public final ICastSource bdlinkSource;
    public Context context;
    public final Handler handler;
    public boolean hasReadCache;
    public IDiskCacheListener iDiskCacheListener;
    public long lastDetectTimeMills;
    public final ContextManager.CastContext mCastContext;
    public final CastLogger mCastLogger;
    public final CastMonitor mCastMonitor;
    public boolean mEnableBDLink;
    public String mPrivateChannel = "BDLink";
    public final int[] defaultPortArray = Constants.BDLINK_DEFAULT_PORT_ARRAY;
    public final LinkedHashMap<String, ServiceInfo> serviceMap = new MaxSizeLinkedHashMap(5);

    public boolean isHasReadCache() {
        return this.hasReadCache;
    }

    public void readCache() {
        if (this.hasReadCache) {
            this.mCastLogger.w("BDLinkServiceDiskCacheHelper", "hasReadCache");
            return;
        }
        this.mCastLogger.i("BDLinkServiceDiskCacheHelper", "readCache");
        this.hasReadCache = true;
        QmiHandler.removeMessages2(this.handler, 1);
        this.handler.sendEmptyMessage(1);
    }

    public void readCacheInner() {
        String projectId;
        if (this.context == null) {
            this.mCastLogger.w("BDLinkServiceDiskCacheHelper", "readCacheInner context is null");
            return;
        }
        this.mCastLogger.i("BDLinkServiceDiskCacheHelper", "readCacheInner");
        Context context = this.context;
        ContextManager.CastContext castContext = this.mCastContext;
        if (castContext == null) {
            projectId = "";
        } else {
            projectId = castContext.getProjectId();
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) GsonUtils.fromJsonIgnoreException(PreferenceUtils.getBDLinkServiceInfo(context, projectId), new TypeToken<LinkedHashMap<String, ServiceInfo>>() { // from class: com.ss.cast.discovery.nsd.BDLinkServiceDiskCacheHelper.3
        }.getType());
        if (linkedHashMap == null) {
            this.mCastLogger.w("BDLinkServiceDiskCacheHelper", "readCacheInner diskCacheServiceMap is null");
            return;
        }
        this.serviceMap.putAll(linkedHashMap);
        CastLogger castLogger = this.mCastLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("readCacheInner serviceMap size: ");
        sb.append(this.serviceMap.size());
        castLogger.i("BDLinkServiceDiskCacheHelper", StringBuilderCache.release(sb));
    }

    public void startCheck() {
        this.mCastLogger.i("BDLinkServiceDiskCacheHelper", "startCheck");
        if (!this.mEnableBDLink) {
            this.mCastLogger.i("BDLinkServiceDiskCacheHelper", "ignore this detect, due to BDLink is been disabled.");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.lastDetectTimeMills;
        if (jCurrentTimeMillis < detectIntervalMills) {
            CastLogger castLogger = this.mCastLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ignore this detect, because detect interval is ");
            sb.append(jCurrentTimeMillis);
            sb.append(", less than ");
            sb.append(detectIntervalMills);
            castLogger.i("BDLinkServiceDiskCacheHelper", StringBuilderCache.release(sb));
            return;
        }
        this.lastDetectTimeMills = System.currentTimeMillis();
        QmiHandler.removeMessages2(this.handler, 2);
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        Bundle bundle = new Bundle();
        bundle.putLong("msg.key.start_check_time", this.lastDetectTimeMills);
        messageObtain.setData(bundle);
        this.handler.sendMessage(messageObtain);
    }

    public void setDiskCacheListener(IDiskCacheListener iDiskCacheListener) {
        this.iDiskCacheListener = iDiskCacheListener;
    }

    public void setPrivateChannel(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mPrivateChannel = str;
    }

    public void writeCache(final ServiceInfo serviceInfo) {
        this.mCastLogger.i("BDLinkServiceDiskCacheHelper", "writeCache");
        this.handler.post(new Runnable() { // from class: com.ss.cast.discovery.nsd.BDLinkServiceDiskCacheHelper.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BDLinkServiceDiskCacheHelper.this.writeCacheInner(serviceInfo);
            }
        });
    }

    public void init(Context context) {
        boolean z;
        this.context = context;
        Config initConfig = ContextManager.getConfigManager(this.mCastContext).getInitConfig();
        detectIntervalMills = initConfig.getBDLinkDiskCacheDetectIntervalMills();
        setPrivateChannel(initConfig.getPrivateChannel());
        String localProtocols = initConfig.getLocalProtocols();
        if (!TextUtils.isEmpty(localProtocols) && localProtocols.contains("BDLink")) {
            z = true;
        } else {
            z = false;
        }
        this.mEnableBDLink = z;
    }

    public void startCheckInner(long j) {
        this.mCastLogger.i("BDLinkServiceDiskCacheHelper", "startCheckInner");
        if (this.serviceMap.isEmpty()) {
            this.mCastLogger.i("BDLinkServiceDiskCacheHelper", "serviceMap is empty");
            return;
        }
        for (Map.Entry<String, ServiceInfo> entry : this.serviceMap.entrySet()) {
            if (entry != null) {
                checkService(entry.getValue(), j);
            }
        }
    }

    public void writeCacheInner(ServiceInfo serviceInfo) {
        String projectId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(serviceInfo.ip);
        sb.append("_");
        sb.append(serviceInfo.port);
        sb.append("_");
        sb.append(serviceInfo.name);
        this.serviceMap.put(StringBuilderCache.release(sb), serviceInfo);
        String jsonIgnoreException = GsonUtils.toJsonIgnoreException(this.serviceMap);
        CastLogger castLogger = this.mCastLogger;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("writeCacheInner size: ");
        sb2.append(this.serviceMap.size());
        sb2.append(", serviceMap: ");
        sb2.append(jsonIgnoreException);
        castLogger.i("BDLinkServiceDiskCacheHelper", StringBuilderCache.release(sb2));
        Context context = this.context;
        if (context != null) {
            ContextManager.CastContext castContext = this.mCastContext;
            if (castContext == null) {
                projectId = "";
            } else {
                projectId = castContext.getProjectId();
            }
            PreferenceUtils.setBDLinkServiceInfo(context, projectId, jsonIgnoreException);
        }
    }

    private void checkService(final ServiceInfo serviceInfo, final long j) {
        if (j != this.lastDetectTimeMills) {
            this.mCastLogger.i("BDLinkServiceDiskCacheHelper", "before enqueue task expired, ignore this task.");
        } else {
            Dispatcher.getInstance().enqueue(new Runnable() { // from class: com.ss.cast.discovery.nsd.BDLinkServiceDiskCacheHelper.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    ServiceInfo serviceInfo2;
                    if (BDLinkServiceDiskCacheHelper.this.bdlinkSource != null && (serviceInfo2 = serviceInfo) != null && serviceInfo2.isSupportDetect()) {
                        String privateChannel = serviceInfo.getPrivateChannel();
                        CastLogger castLogger = BDLinkServiceDiskCacheHelper.this.mCastLogger;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("type is ");
                        sb.append(privateChannel);
                        sb.append(",  mPrivateChannel is ");
                        sb.append(BDLinkServiceDiskCacheHelper.this.mPrivateChannel);
                        castLogger.i("BDLinkServiceDiskCacheHelper", StringBuilderCache.release(sb));
                        if (!TextUtils.isEmpty(privateChannel) && TextUtils.equals(privateChannel, BDLinkServiceDiskCacheHelper.this.mPrivateChannel)) {
                            int[] iArr = BDLinkServiceDiskCacheHelper.this.defaultPortArray;
                            int length = iArr.length;
                            boolean z = false;
                            final int i = 3530;
                            final DeviceInfo sinkDeviceInfo = null;
                            for (int i2 = 0; i2 < length; i2++) {
                                i = iArr[i2];
                                long j2 = j;
                                BDLinkServiceDiskCacheHelper bDLinkServiceDiskCacheHelper = BDLinkServiceDiskCacheHelper.this;
                                if (j2 != bDLinkServiceDiskCacheHelper.lastDetectTimeMills) {
                                    CastLogger castLogger2 = bDLinkServiceDiskCacheHelper.mCastLogger;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("before handle task expired, ignore this task, port is ");
                                    sb2.append(i);
                                    castLogger2.i("BDLinkServiceDiskCacheHelper", StringBuilderCache.release(sb2));
                                    return;
                                }
                                sinkDeviceInfo = bDLinkServiceDiskCacheHelper.bdlinkSource.getSinkDeviceInfo(serviceInfo.ip, i);
                                if (sinkDeviceInfo != null) {
                                    break;
                                }
                            }
                            SourceMonitorUtils sourceMonitor = BDLinkServiceDiskCacheHelper.this.mCastMonitor.getSourceMonitor();
                            if (sinkDeviceInfo != null) {
                                z = true;
                            }
                            sourceMonitor.trackBDLinkDiskCacheCheckResult(z);
                            CastLogger castLogger3 = BDLinkServiceDiskCacheHelper.this.mCastLogger;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("checkService result deviceInfo: ");
                            sb3.append(sinkDeviceInfo);
                            castLogger3.i("BDLinkServiceDiskCacheHelper", StringBuilderCache.release(sb3));
                            BDLinkServiceDiskCacheHelper.this.handler.post(new Runnable() { // from class: com.ss.cast.discovery.nsd.BDLinkServiceDiskCacheHelper.4.1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public void run() {
                                    if (sinkDeviceInfo != null) {
                                        AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                                        ServiceInfo serviceInfo3 = serviceInfo;
                                        serviceInfo3.port = i;
                                        String str = serviceInfo3.name;
                                        CastLogger castLogger4 = BDLinkServiceDiskCacheHelper.this.mCastLogger;
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("checkService name: ");
                                        sb4.append(str);
                                        castLogger4.i("BDLinkServiceDiskCacheHelper", StringBuilderCache.release(sb4));
                                        serviceInfo.data = sinkDeviceInfo.data;
                                        if (str.contains("BDLink")) {
                                            str = sinkDeviceInfo.name;
                                        }
                                        ServiceInfo serviceInfo4 = serviceInfo;
                                        serviceInfo4.name = str;
                                        serviceInfo4.deviceParams.put("source_bdlink_has_device_info", "true");
                                        AnonymousClass4 anonymousClass42 = AnonymousClass4.this;
                                        BDLinkServiceDiskCacheHelper bDLinkServiceDiskCacheHelper2 = BDLinkServiceDiskCacheHelper.this;
                                        IDiskCacheListener iDiskCacheListener = bDLinkServiceDiskCacheHelper2.iDiskCacheListener;
                                        if (iDiskCacheListener != null) {
                                            iDiskCacheListener.onDiskCacheFound(serviceInfo);
                                        } else {
                                            bDLinkServiceDiskCacheHelper2.mCastLogger.i("BDLinkServiceDiskCacheHelper", "checkService iDiskCacheListener is null ");
                                        }
                                    }
                                }
                            });
                            return;
                        }
                        BDLinkServiceDiskCacheHelper.this.mCastLogger.w("BDLinkServiceDiskCacheHelper", "checkService serviceInfo type error ");
                        return;
                    }
                    CastLogger castLogger4 = BDLinkServiceDiskCacheHelper.this.mCastLogger;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("checkService serviceInfo: ");
                    sb4.append(serviceInfo);
                    castLogger4.w("BDLinkServiceDiskCacheHelper", StringBuilderCache.release(sb4));
                }
            });
        }
    }

    public BDLinkServiceDiskCacheHelper(ContextManager.CastContext castContext, ICastSource iCastSource) {
        this.mCastContext = castContext;
        this.mCastLogger = ContextManager.getLogger(castContext);
        this.mCastMonitor = ContextManager.getMonitor(castContext);
        this.bdlinkSource = iCastSource;
        TransmitHandler transmitHandler = new TransmitHandler(Dispatcher.getInstance().getByteCastThreadLooper(), new Handler.Callback() { // from class: com.ss.cast.discovery.nsd.BDLinkServiceDiskCacheHelper.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    return com_ss_cast_discovery_nsd_BDLinkServiceDiskCacheHelper$1_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public boolean com_ss_cast_discovery_nsd_BDLinkServiceDiskCacheHelper$1_fork_by_async_handleMessage(Message message) {
                int i = message.what;
                if (i != 1) {
                    if (i == 2) {
                        Bundle data = message.getData();
                        long j = BDLinkServiceDiskCacheHelper.this.lastDetectTimeMills;
                        if (data != null) {
                            j = data.getLong("msg.key.start_check_time", j);
                        }
                        BDLinkServiceDiskCacheHelper.this.startCheckInner(j);
                    }
                    return true;
                }
                BDLinkServiceDiskCacheHelper.this.readCacheInner();
                return true;
            }
        });
        QmiHandler.setName2(transmitHandler, "BDLinkServiceDiskCacheHelper_<init>_handler");
        this.handler = transmitHandler;
    }
}
