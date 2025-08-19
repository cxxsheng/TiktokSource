package com.ss.android.downloadlib;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.config.DownloadNetworkFactory;
import com.ss.android.download.api.config.IHttpCallback;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.download.DownloadStatusChangeListenerForInstall;
import com.ss.android.download.api.model.AppInfo;
import com.ss.android.download.api.runtime.IAdHostUIProvider;
import com.ss.android.download.api.runtime.IAdNetworkProvider;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.download.api.runtime.IAdUserInfoProvider;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import com.ss.android.downloadlib.addownload.CommonDownloadHandler;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.DownloadTaskKeyManager;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.addownload.model.OrderConvertInfo;
import com.ss.android.downloadlib.addownload.model.OrderDownloadItem;
import com.ss.android.downloadlib.addownload.model.OrderItem;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class OrderDownloader {
    public final Map<String, String> apiList;
    public final Map<String, OrderItem> orderItemMap;
    public final AtomicInteger requestCount;
    public final List<OrderDownloadItem> shelvedItems;

    public static class SingleTonHolder {
        public static OrderDownloader INSTANCE = new OrderDownloader(null);
    }

    public static OrderDownloader getInstance() {
        return SingleTonHolder.INSTANCE;
    }

    public void start() {
        start(0L);
    }

    /* renamed from: com.ss.android.downloadlib.OrderDownloader$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ IAdNetworkProvider val$adNetworkProvider;
        public final /* synthetic */ OrderConvertInfo val$orderConvertInfo;
        public final /* synthetic */ String val$orderUrl;

        @Override // java.lang.Runnable
        public void run() {
            this.val$adNetworkProvider.postBody("https://apps.bytesfield.com/booking/create", OrderDownloader.this.getOrderAddedRequestBody(this.val$orderUrl, this.val$orderConvertInfo), "application/json; charset=utf-8", 0, new IHttpCallback() { // from class: com.ss.android.downloadlib.OrderDownloader.1.1
                @Override // com.ss.android.download.api.config.IHttpCallback
                public void onError(Throwable th) {
                    OrderDownloader.this.showOrderFailedToast();
                }

                @Override // com.ss.android.download.api.config.IHttpCallback
                public void onResponse(String str) throws JSONException {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.optInt("code") == 0 && !jSONObject.isNull("data")) {
                            final OrderDownloadItem orderDownloadItemFromJson = OrderDownloadItem.fromJson("ad", jSONObject.optJSONObject("data"));
                            if (orderDownloadItemFromJson != null) {
                                int i = orderDownloadItemFromJson.orderStatus;
                                if (i == 0) {
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    OrderItem orderItemGenerateAdOrderItem = OrderDownloader.this.generateAdOrderItem(orderDownloadItemFromJson.orderId, anonymousClass1.val$orderConvertInfo.getCid());
                                    if (orderItemGenerateAdOrderItem != null) {
                                        OrderDownloader.this.addOrder(orderItemGenerateAdOrderItem);
                                        TTDelegateActivity.showWifiChooseDialog(orderDownloadItemFromJson.orderId);
                                        OrderDownloader.this.submitWifiChoose(orderItemGenerateAdOrderItem.orderId, 1);
                                        return;
                                    }
                                    OrderDownloader.this.showOrderFailedToast();
                                    return;
                                }
                                if (i == 1) {
                                    orderDownloadItemFromJson.downloadModel.setIsOrderAndShelved(true);
                                    orderDownloadItemFromJson.downloadModel.setIsOrderDownload(1);
                                    orderDownloadItemFromJson.downloadModel.setOrderId(orderDownloadItemFromJson.orderId);
                                    orderDownloadItemFromJson.downloadModel.setCallScene(1001);
                                    DownloadDispatcher.getInstance().getMainHandler().post(new Runnable() { // from class: com.ss.android.downloadlib.OrderDownloader.1.1.1
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public void run() {
                                            AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                                            OrderDownloader.this.addOrderShelvedDownloadStatusChangeListener(anonymousClass12.val$orderUrl, orderDownloadItemFromJson.downloadModel);
                                            if (orderDownloadItemFromJson.downloadModel != null) {
                                                TTDownloader.inst(GlobalInfo.getContext()).action(orderDownloadItemFromJson.downloadModel.getDownloadUrl(), orderDownloadItemFromJson.downloadModel.getId(), 2, orderDownloadItemFromJson.eventConfig, new AdDownloadController.Builder().build());
                                            }
                                        }
                                    });
                                    return;
                                }
                                OrderDownloader.this.showOrderFailedToast();
                                return;
                            }
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.dow1.OrderDownloader$1$1", "ores1", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalInfo.getTTMonitor().monitorException(e, "OrderDownloader submitOrderAddedEvent handleResponse");
                    }
                    OrderDownloader.this.showOrderFailedToast();
                }
            });
        }

        public AnonymousClass1(IAdNetworkProvider iAdNetworkProvider, String str, OrderConvertInfo orderConvertInfo) {
            this.val$adNetworkProvider = iAdNetworkProvider;
            this.val$orderUrl = str;
            this.val$orderConvertInfo = orderConvertInfo;
        }
    }

    public void showOrderFailedToast() {
        final IAdHostUIProvider iAdHostUIProvider = (IAdHostUIProvider) DownloadAdRuntimeProvider.getInnerService(IAdHostUIProvider.class);
        DownloadDispatcher.getInstance().getMainHandler().post(new Runnable() { // from class: com.ss.android.downloadlib.OrderDownloader.8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                IAdHostUIProvider iAdHostUIProvider2 = iAdHostUIProvider;
                if (iAdHostUIProvider2 != null) {
                    iAdHostUIProvider2.showToast(9, GlobalInfo.getContext(), null, "预约失败，请重试", null, 0);
                }
            }
        });
    }

    public void checkRequestCount() {
        if (this.requestCount.decrementAndGet() == 0) {
            try {
                doDownload();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.dow1.OrderDownloader", "checkRequestCount", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalInfo.getTTMonitor().monitorException(th, "OrderDownloader checkRequestCount");
            }
        }
    }

    public OrderDownloader() {
        String strOptString;
        this.requestCount = new AtomicInteger();
        this.shelvedItems = new ArrayList();
        this.orderItemMap = new ConcurrentHashMap();
        HashMap map = new HashMap();
        this.apiList = map;
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (iAdSDKSettingsProvider == null) {
            strOptString = "https://apps.bytesfield.com/booking/detail";
        } else {
            strOptString = iAdSDKSettingsProvider.getTTDownloaderAdSettings().optString("ad_order_api", "https://apps.bytesfield.com/booking/detail");
        }
        map.put("ad", strOptString);
        map.put("scomponent", iAdSDKSettingsProvider != null ? iAdSDKSettingsProvider.getTTDownloaderAdSettings().optString("ad_order_api", "https://apps.bytesfield.com/booking/detail") : "https://apps.bytesfield.com/booking/detail");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    private void doDownload() throws JSONException {
        int i;
        final AdDownloadController adDownloadControllerBuild;
        String downloadTaskKey;
        int i2;
        TTDownloaderLogger.INSTANCE.innerLogD("OrderDownloader", "doDownload", "尝试对预约下载的应用正式进行下载");
        final Context context = GlobalInfo.getContext();
        if (context == null) {
            return;
        }
        int i3 = 0;
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "sp_order_download", 0).edit();
        ?? r2 = 1;
        int size = this.shelvedItems.size() - 1;
        while (size >= 0) {
            final String packageName = this.shelvedItems.get(size).downloadModel.getPackageName();
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("遍历上架应用，当前准备要下载的包名为: ");
            sb.append(packageName);
            tTDownloaderLogger.innerLogD("OrderDownloader", "doDownload", StringBuilderCache.release(sb));
            if (!TextUtils.isEmpty(packageName)) {
                int i4 = size;
                for (int i5 = size - 1; i5 >= 0; i5--) {
                    String packageName2 = this.shelvedItems.get(i5).downloadModel.getPackageName();
                    if (!TextUtils.isEmpty(packageName2) && packageName2.equals(packageName) && getOrderTime(this.shelvedItems.get(i5)) != 0 && getOrderTime(this.shelvedItems.get(i4)) != 0) {
                        if (getOrderTime(this.shelvedItems.get(i5)) < getOrderTime(this.shelvedItems.get(i4))) {
                            i2 = i5;
                        } else {
                            i2 = i4 - 1;
                            i4 = i5;
                        }
                        OrderDownloadItem orderDownloadItem = this.shelvedItems.get(i4);
                        sendOrderDownloadCheckEvent(orderDownloadItem, 5);
                        editorEdit.remove(orderDownloadItem.getKey());
                        this.orderItemMap.remove(orderDownloadItem.getKey());
                        this.shelvedItems.remove(i4);
                        size--;
                        i4 = i2;
                    }
                }
                i = size;
                size = i4;
            } else {
                i = size;
            }
            final OrderDownloadItem orderDownloadItem2 = this.shelvedItems.get(size);
            editorEdit.remove(orderDownloadItem2.getKey());
            this.orderItemMap.remove(orderDownloadItem2.getKey());
            this.shelvedItems.remove(size);
            int iDoOrderDownloadCheck = doOrderDownloadCheck(orderDownloadItem2);
            TTDownloaderLogger tTDownloaderLogger2 = TTDownloaderLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("预约下载的任务状态为:");
            sb2.append(iDoOrderDownloadCheck);
            tTDownloaderLogger2.innerLogD("OrderDownloader", "doDownload", StringBuilderCache.release(sb2));
            if (iDoOrderDownloadCheck == r2) {
                orderDownloadItem2.downloadModel.setIsOrderAndShelved(r2);
                orderDownloadItem2.downloadModel.setIsOrderDownload(r2);
                orderDownloadItem2.downloadModel.setOrderId(orderDownloadItem2.orderId);
                if (DownloadSettingUtils.getAdSettingJson() != null && DownloadSettingUtils.getAdSettingJson().optInt("order_download_enable_taskkey", i3) == r2) {
                    tTDownloaderLogger2.innerLogD("OrderDownloader", "doDownload", "预约下载场景开启了taskKey能力,需要以taskKey作为下载任务的唯一标识");
                    JSONObject jSONObject = new JSONObject();
                    String filteredDownloadUrl = ToolUtils.getFilteredDownloadUrl(orderDownloadItem2.downloadModel.getDownloadUrl());
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("获取到的过滤后的下载链接为:");
                    sb3.append(filteredDownloadUrl);
                    tTDownloaderLogger2.innerLogD("OrderDownloader", "doDownload", StringBuilderCache.release(sb3));
                    ToolUtils.safePut(jSONObject, "filtered_download_url", filteredDownloadUrl);
                    orderDownloadItem2.downloadModel.setTaskKeyCallScene(1000);
                    orderDownloadItem2.downloadModel.setTaskKeyObject(jSONObject);
                    AdDownloadController.Builder builder = new AdDownloadController.Builder();
                    builder.setEnableDownloadHandlerTaskKey(r2);
                    builder.setIsOrderDownload(r2);
                    adDownloadControllerBuild = builder.build();
                    downloadTaskKey = DownloadTaskKeyManager.getInstance().getDownloadTaskKey(orderDownloadItem2.downloadModel);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("预约下载场景获取的最终的taskKey为:");
                    sb4.append(downloadTaskKey);
                    tTDownloaderLogger2.innerLogD("OrderDownloader", "doDownload", StringBuilderCache.release(sb4));
                } else {
                    adDownloadControllerBuild = null;
                    downloadTaskKey = "";
                }
                iDoOrderDownloadCheck = 1;
                final String str = downloadTaskKey;
                DownloadDispatcher.getInstance().getMainHandler().post(new Runnable() { // from class: com.ss.android.downloadlib.OrderDownloader.7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        String downloadUrl;
                        TTDownloaderLogger tTDownloaderLogger3 = TTDownloaderLogger.INSTANCE;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("正式进行下载，下载的包名为:");
                        sb5.append(packageName);
                        tTDownloaderLogger3.innerLogD("OrderDownloader", "doDownload", StringBuilderCache.release(sb5));
                        TTDownloader.inst(context).bind(1, (DownloadStatusChangeListenerForInstall) null, (DownloadModel) orderDownloadItem2.downloadModel);
                        TTDownloader tTDownloaderInst = TTDownloader.inst(context);
                        if (TextUtils.isEmpty(str)) {
                            downloadUrl = orderDownloadItem2.downloadModel.getDownloadUrl();
                        } else {
                            downloadUrl = str;
                        }
                        long id = orderDownloadItem2.downloadModel.getId();
                        AdDownloadEventConfig adDownloadEventConfig = orderDownloadItem2.eventConfig;
                        AdDownloadController adDownloadControllerBuild2 = adDownloadControllerBuild;
                        if (adDownloadControllerBuild2 == null) {
                            AdDownloadController.Builder builder2 = new AdDownloadController.Builder();
                            builder2.setIsOrderDownload(true);
                            adDownloadControllerBuild2 = builder2.build();
                        }
                        tTDownloaderInst.action(downloadUrl, id, 2, adDownloadEventConfig, adDownloadControllerBuild2);
                    }
                });
            }
            sendOrderDownloadCheckEvent(orderDownloadItem2, iDoOrderDownloadCheck);
            size = i - 1;
            i3 = 0;
            r2 = 1;
        }
        editorEdit.apply();
    }

    public /* synthetic */ OrderDownloader(AnonymousClass1 anonymousClass1) {
        this();
    }

    private long getOrderTime(OrderDownloadItem orderDownloadItem) {
        OrderItem orderItem = getOrderItem(orderDownloadItem.bizType, orderDownloadItem.orderId);
        if (orderItem != null) {
            return orderItem.orderTime;
        }
        return 0L;
    }

    private int doOrderDownloadCheck(OrderDownloadItem orderDownloadItem) {
        if (!orderDownloadItem.enableDownload) {
            return 4;
        }
        if (TTDownloader.inst(GlobalInfo.getContext()).isStarted(orderDownloadItem.downloadModel.getDownloadUrl())) {
            return 3;
        }
        if (ToolUtils.isInstalledApp(orderDownloadItem.downloadModel)) {
            return 2;
        }
        return 1;
    }

    private void sendAddOrderDownloadEvent(OrderItem orderItem) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("order_url", orderItem.orderUrl);
            if (TextUtils.isEmpty(orderItem.orderUrl)) {
                jSONObject.putOpt("is_order_utl_empty", 1);
            }
            jSONObject.putOpt("order_id", orderItem.orderId);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.OrderDownloader", "sendAddOrderDownloadEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        sendOrderDownloadEvent(orderItem, "add_order_download", jSONObject);
    }

    private void sendCancelOrderDownloadEvent(OrderItem orderItem) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("order_url", orderItem.orderUrl);
            jSONObject.putOpt("order_id", orderItem.orderId);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.OrderDownloader", "sendCancelOrderDownloadEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        sendOrderDownloadEvent(orderItem, "cancel_order_download", jSONObject);
    }

    public void start(long j) {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        TTDownloaderLogger.INSTANCE.innerLogD("OrderDownloader", "start", "端上触发预约下载的方法");
        if (iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("disable_order_download") != 1) {
            DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.OrderDownloader.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    Map<String, ?> all = KevaSpAopHook.getSharedPreferences(GlobalInfo.getContext(), "sp_order_download", 0).getAll();
                    if (all == null) {
                        TTDownloaderLogger.INSTANCE.innerLogD("OrderDownloader", "start", "没有本地缓存的预约下载记录，不进行处理");
                        return;
                    }
                    OrderDownloader.this.orderItemMap.clear();
                    Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
                    while (it.hasNext()) {
                        OrderItem orderItemFromString = OrderItem.fromString(String.valueOf(it.next().getValue()));
                        OrderDownloader.this.orderItemMap.put(orderItemFromString.getKey(), orderItemFromString);
                    }
                    OrderDownloader orderDownloader = OrderDownloader.this;
                    List<Request> listCreateAdRequest = orderDownloader.createAdRequest(orderDownloader.orderItemMap);
                    OrderDownloader orderDownloader2 = OrderDownloader.this;
                    List<Request> listCreateGameRequest = orderDownloader2.createGameRequest(orderDownloader2.orderItemMap);
                    OrderDownloader orderDownloader3 = OrderDownloader.this;
                    List<Request> listCreateSComponentRequest = orderDownloader3.createSComponentRequest(orderDownloader3.orderItemMap);
                    OrderDownloader.this.requestCount.set(listCreateAdRequest.size() + listCreateGameRequest.size() + listCreateSComponentRequest.size());
                    Iterator<Request> it2 = listCreateAdRequest.iterator();
                    while (it2.hasNext()) {
                        OrderDownloader.this.requestAdApi(it2.next());
                    }
                    Iterator<Request> it3 = listCreateGameRequest.iterator();
                    while (it3.hasNext()) {
                        OrderDownloader.this.requestGameApi(it3.next());
                    }
                    Iterator<Request> it4 = listCreateSComponentRequest.iterator();
                    while (it4.hasNext()) {
                        OrderDownloader.this.requestSComponentApi(it4.next());
                    }
                }
            }, j);
        }
    }

    private NativeDownloadModel generateDownloadModel(DownloadModel downloadModel) {
        if (downloadModel == null) {
            return null;
        }
        DownloadController downloadController = ModelManager.getInstance().getDownloadController(downloadModel.getId());
        if (downloadController == null) {
            downloadController = new AdDownloadController.Builder().build();
        }
        DownloadEventConfig downloadEventConfig = ModelManager.getInstance().getDownloadEventConfig(downloadModel.getId());
        if (downloadEventConfig == null) {
            AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
            builder.setClickButtonTag("order_download");
            builder.setClickItemTag("order_download");
            builder.setIsEnableV3Event(true);
            builder.setIsEnableClickEvent(false);
            downloadEventConfig = builder.build();
        }
        return new NativeDownloadModel(downloadModel, downloadEventConfig, downloadController);
    }

    public boolean addOrder(OrderItem orderItem) {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        tTDownloaderLogger.innerLogD("OrderDownloader", "addOrder", "走jsb预约的入口");
        if (iAdSDKSettingsProvider == null || iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("disable_order") == 1 || orderItem == null) {
            return false;
        }
        this.orderItemMap.put(orderItem.getKey(), orderItem);
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(GlobalInfo.getContext(), "sp_order_download", 0);
        Map<String, ?> all = sharedPreferences.getAll();
        if (all != null && all.containsKey(orderItem.getKey())) {
            return false;
        }
        orderItem.orderTime = System.currentTimeMillis();
        tTDownloaderLogger.innerLogD("OrderDownloader", "addOrder", "jsb预约逻辑:本地保存预约记录");
        sharedPreferences.edit().putString(orderItem.getKey(), orderItem.toString()).apply();
        sendAddOrderDownloadEvent(orderItem);
        return true;
    }

    public boolean cancelOrder(OrderItem orderItem) throws JSONException {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (iAdSDKSettingsProvider == null || iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("disable_order") == 1 || orderItem == null) {
            return false;
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(GlobalInfo.getContext(), "sp_order_download", 0);
        Map<String, ?> all = sharedPreferences.getAll();
        if (all != null && !all.containsKey(orderItem.getKey())) {
            return false;
        }
        sharedPreferences.edit().remove(orderItem.getKey()).apply();
        this.orderItemMap.remove(orderItem.getKey());
        sendCancelOrderDownloadEvent(orderItem);
        return true;
    }

    public List<Request> createGameRequest(Map<String, OrderItem> map) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        for (OrderItem orderItem : map.values()) {
            if ("game".equals(orderItem.bizType) && orderItem.lastRequestTime + orderItem.nextRequestInterval <= jCurrentTimeMillis) {
                HashMap map2 = new HashMap();
                map2.put("order_ids", orderItem.orderId);
                AdDownloadModel adDownloadModel = orderItem.downloadModel;
                if (adDownloadModel != null && adDownloadModel.getExtra() != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(orderItem.downloadModel.getExtra());
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                map2.put(MiPushMessage.KEY_EXTRA, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                arrayList.add(new Request(orderItem.orderId, "game", orderItem.orderUrl, map2));
            }
        }
        return arrayList;
    }

    public void requestAdApi(final Request request) throws JSONException {
        TTDownloaderLogger.INSTANCE.innerLogD("OrderDownloader", "requestAdApi", "尝试构造ad场景下的请求");
        Map<String, OrderItem> map = this.orderItemMap;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(request.bizType);
        sb.append(request.orderIds);
        final OrderItem orderItem = map.get(StringBuilderCache.release(sb));
        sendOrderDownloadEvent(orderItem, "order_download_query", (JSONObject) null);
        DownloadNetworkFactory downloadNetworkFactory = (DownloadNetworkFactory) DownloadAdRuntimeProvider.getInnerService(IAdNetworkProvider.class);
        if (downloadNetworkFactory == null) {
            TTDownloaderMonitor.inst().monitorDataError("未获取到网络能力");
        } else {
            downloadNetworkFactory.execute("POST", request.baseUrl, request.params, new IHttpCallback() { // from class: com.ss.android.downloadlib.OrderDownloader.4
                @Override // com.ss.android.download.api.config.IHttpCallback
                public void onError(Throwable th) {
                    if (th != null) {
                        OrderDownloader.this.sendOrderDownloadQueryResultEvent(orderItem, -1, th.getMessage());
                    } else {
                        OrderDownloader.this.sendOrderDownloadQueryResultEvent(orderItem, -1, "");
                    }
                    OrderDownloader.this.checkRequestCount();
                }

                @Override // com.ss.android.download.api.config.IHttpCallback
                public void onResponse(String str) {
                    try {
                        OrderDownloader.this.handleResponse(request.bizType, new JSONObject(str), null);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.dow1.OrderDownloader$4", "ores1", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalInfo.getTTMonitor().monitorException(e, "OrderDownloader requestAdApi handleResponse");
                    }
                    OrderDownloader.this.checkRequestCount();
                }
            });
        }
    }

    public void requestGameApi(final Request request) throws JSONException {
        TTDownloaderLogger.INSTANCE.innerLogD("OrderDownloader", "requestGameApi", "尝试构造game场景下的请求");
        Map<String, OrderItem> map = this.orderItemMap;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(request.bizType);
        sb.append(request.orderIds);
        final OrderItem orderItem = map.get(StringBuilderCache.release(sb));
        sendOrderDownloadEvent(orderItem, "order_download_query", (JSONObject) null);
        DownloadNetworkFactory downloadNetworkFactory = (DownloadNetworkFactory) DownloadAdRuntimeProvider.getInnerService(IAdNetworkProvider.class);
        if (downloadNetworkFactory == null) {
            TTDownloaderMonitor.inst().monitorDataError("未获取到网络能力");
        } else {
            downloadNetworkFactory.execute("GET", request.baseUrl, request.params, new IHttpCallback() { // from class: com.ss.android.downloadlib.OrderDownloader.5
                @Override // com.ss.android.download.api.config.IHttpCallback
                public void onError(Throwable th) {
                    if (th != null) {
                        OrderDownloader.this.sendOrderDownloadQueryResultEvent(orderItem, -1, th.getMessage());
                    } else {
                        OrderDownloader.this.sendOrderDownloadQueryResultEvent(orderItem, -1, "");
                    }
                    OrderDownloader.this.checkRequestCount();
                }

                @Override // com.ss.android.download.api.config.IHttpCallback
                public void onResponse(String str) {
                    try {
                        OrderDownloader.this.handleResponse(request.bizType, new JSONObject(str), orderItem);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.dow1.OrderDownloader$5", "ores1", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalInfo.getTTMonitor().monitorException(e, "OrderDownloader requestGameApi handleResponse");
                    }
                    OrderDownloader.this.checkRequestCount();
                }
            });
        }
    }

    public void requestSComponentApi(final Request request) throws JSONException {
        TTDownloaderLogger.INSTANCE.innerLogD("OrderDownloader", "requestSComponentApi", "尝试构造SComponent场景下的请求");
        Map<String, OrderItem> map = this.orderItemMap;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(request.bizType);
        sb.append(request.orderIds);
        final OrderItem orderItem = map.get(StringBuilderCache.release(sb));
        sendOrderDownloadEvent(orderItem, "order_download_query", (JSONObject) null);
        DownloadNetworkFactory downloadNetworkFactory = (DownloadNetworkFactory) DownloadAdRuntimeProvider.getInnerService(IAdNetworkProvider.class);
        if (downloadNetworkFactory == null) {
            TTDownloaderMonitor.inst().monitorDataError("未获取到网络能力");
        } else {
            downloadNetworkFactory.execute("POST", request.baseUrl, request.params, new IHttpCallback() { // from class: com.ss.android.downloadlib.OrderDownloader.6
                @Override // com.ss.android.download.api.config.IHttpCallback
                public void onError(Throwable th) {
                    if (th != null) {
                        OrderDownloader.this.sendOrderDownloadQueryResultEvent(orderItem, -1, th.getMessage());
                    } else {
                        OrderDownloader.this.sendOrderDownloadQueryResultEvent(orderItem, -1, "");
                    }
                    OrderDownloader.this.checkRequestCount();
                }

                @Override // com.ss.android.download.api.config.IHttpCallback
                public void onResponse(String str) {
                    try {
                        OrderDownloader.this.handleResponse(request.bizType, new JSONObject(str), null);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.dow1.OrderDownloader$6", "ores1", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalInfo.getTTMonitor().monitorException(e, "OrderDownloader requestAdApi handleResponse");
                    }
                    OrderDownloader.this.checkRequestCount();
                }
            });
        }
    }

    public List<Request> createAdRequest(Map<String, OrderItem> map) {
        String deviceId;
        AppInfo appUserInfo;
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        for (OrderItem orderItem : map.values()) {
            if ("ad".equals(orderItem.bizType) && orderItem.lastRequestTime + orderItem.nextRequestInterval <= jCurrentTimeMillis) {
                sb.insert(0, orderItem.orderId);
                sb.insert(0, ',');
            }
        }
        ArrayList arrayList = new ArrayList();
        if (sb.length() <= 1) {
            return arrayList;
        }
        HashMap map2 = new HashMap();
        IAdUserInfoProvider iAdUserInfoProvider = (IAdUserInfoProvider) DownloadAdRuntimeProvider.getInnerService(IAdUserInfoProvider.class);
        if (iAdUserInfoProvider != null && (appUserInfo = iAdUserInfoProvider.getAppUserInfo()) != null) {
            deviceId = appUserInfo.getDeviceId();
        } else {
            deviceId = "";
        }
        map2.put("did", deviceId);
        String strSubstring = sb.toString().substring(1);
        map2.put("order_ids", strSubstring);
        arrayList.add(new Request(strSubstring, "ad", this.apiList.get("ad"), map2));
        return arrayList;
    }

    public List<Request> createSComponentRequest(Map<String, OrderItem> map) {
        String deviceId;
        AppInfo appUserInfo;
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        for (OrderItem orderItem : map.values()) {
            if ("scomponent".equals(orderItem.bizType) && orderItem.lastRequestTime + orderItem.nextRequestInterval <= jCurrentTimeMillis) {
                sb.insert(0, orderItem.orderId);
                sb.insert(0, ',');
            }
        }
        ArrayList arrayList = new ArrayList();
        if (sb.length() <= 1) {
            return arrayList;
        }
        HashMap map2 = new HashMap();
        IAdUserInfoProvider iAdUserInfoProvider = (IAdUserInfoProvider) DownloadAdRuntimeProvider.getInnerService(IAdUserInfoProvider.class);
        if (iAdUserInfoProvider != null && (appUserInfo = iAdUserInfoProvider.getAppUserInfo()) != null) {
            deviceId = appUserInfo.getDeviceId();
        } else {
            deviceId = "";
        }
        map2.put("did", deviceId);
        String strSubstring = sb.toString().substring(1);
        map2.put("order_ids", strSubstring);
        arrayList.add(new Request(strSubstring, "scomponent", this.apiList.get("ad"), map2));
        return arrayList;
    }

    public void orderDownloadInSdk(DownloadModel downloadModel) {
        String versionCode;
        String userId;
        String deviceId;
        String appId;
        String appVersion;
        AppInfo appUserInfo;
        TTDownloaderLogger.INSTANCE.innerLogD("OrderDownloader", "orderDownloadInSdk", "进入SDK预约的入口");
        if (downloadModel == null) {
            return;
        }
        String logExtra = downloadModel.getLogExtra();
        IAdUserInfoProvider iAdUserInfoProvider = (IAdUserInfoProvider) DownloadAdRuntimeProvider.getInnerService(IAdUserInfoProvider.class);
        String strOptString = "";
        if (iAdUserInfoProvider == null || (appUserInfo = iAdUserInfoProvider.getAppUserInfo()) == null) {
            versionCode = "";
            userId = "";
            deviceId = "";
            appId = "";
            appVersion = "";
        } else {
            userId = appUserInfo.getUserId();
            deviceId = appUserInfo.getDeviceId();
            appId = appUserInfo.getAppId();
            appVersion = appUserInfo.getAppVersion();
            versionCode = appUserInfo.getVersionCode();
        }
        try {
            strOptString = new JSONObject(logExtra).optString("req_id");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.OrderDownloader", "orderDownloadInSdk", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        OrderConvertInfo.Builder builder = new OrderConvertInfo.Builder();
        builder.setCid(downloadModel.getId());
        builder.setValue(downloadModel.getId());
        builder.setReqId(strOptString);
        builder.setLogExtra(logExtra);
        builder.setAppId(appId);
        builder.setAppVersion(appVersion);
        builder.setVersionCode(versionCode);
        builder.setOs("android");
        builder.setDeviceId(deviceId);
        builder.setUserId(userId);
        submitOrderAdded(downloadModel.getDownloadUrl(), builder.build());
    }

    public static OrderItem getOrderItem(String str, String str2) {
        Map<String, ?> all = KevaSpAopHook.getSharedPreferences(GlobalInfo.getContext(), "sp_order_download", 0).getAll();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        if (all != null && all.containsKey(strRelease)) {
            return OrderItem.fromString(String.valueOf(all.get(strRelease)));
        }
        return null;
    }

    private List<OrderDownloadItem> getOrdersFromJson(String str, JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                arrayList.add(OrderDownloadItem.fromJson(str, JSONArrayProtectorUtils.getJSONObject(jSONArray, i)));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.OrderDownloader", "getOrdersFromJson", "java/lang/Exception", ProfileManager.VERSION);
                GlobalInfo.getTTMonitor().monitorException(e, "OrderDownloader getOrdersFromJson");
            }
        }
        return arrayList;
    }

    private void sendOrderDownloadCheckEvent(OrderDownloadItem orderDownloadItem, int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("download_status", Integer.valueOf(i));
            sendOrderDownloadEvent(orderDownloadItem, "order_download_check", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.OrderDownloader", "senorddowche", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    private void sendOrderDownloadWifiChooseEvent(OrderItem orderItem, int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (orderItem != null) {
            try {
                jSONObject.putOpt("order_url", orderItem.orderUrl);
                jSONObject.putOpt("order_id", orderItem.orderId);
                jSONObject.putOpt("order_wifi_status", Integer.valueOf(i));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.dow1.OrderDownloader", "sendOrderDownloadWifiChooseEvent", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        sendOrderDownloadEvent(orderItem, "order_download_wifi_choose", jSONObject);
    }

    public OrderItem generateAdOrderItem(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        DownloadModel downloadModel = ModelManager.getInstance().getDownloadModel(j);
        OrderItem orderItem = new OrderItem();
        orderItem.orderId = str;
        orderItem.bizType = "ad";
        orderItem.orderTime = System.currentTimeMillis();
        if (downloadModel == null) {
            return orderItem;
        }
        orderItem.orderUrl = downloadModel.getDownloadUrl();
        if (downloadModel instanceof AdDownloadModel) {
            orderItem.downloadModel = (AdDownloadModel) downloadModel;
        }
        return orderItem;
    }

    public byte[] getOrderAddedRequestBody(String str, OrderConvertInfo orderConvertInfo) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("convert_info", orderConvertInfo.toString());
            jSONObject.put("order_url", str);
            jSONObject.put("booking_scene", 2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.OrderDownloader", "getOrderAddedRequestBody", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes();
    }

    public byte[] getWifiChooseRequestBody(String str, int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("order_id", str);
            jSONObject.put("need_wifi", i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.OrderDownloader", "getWifiChooseRequestBody", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes();
    }

    public void submitOrderAdded(String str, OrderConvertInfo orderConvertInfo) throws JSONException {
        IAdNetworkProvider iAdNetworkProvider = (IAdNetworkProvider) DownloadAdRuntimeProvider.getInnerService(IAdNetworkProvider.class);
        TTDownloaderLogger.INSTANCE.innerLogD("OrderDownloader", "submitOrderAdded", "SDK预约逻辑，访问添加预约事件的接口");
        sendBookButtonEvent(str, orderConvertInfo);
        if (iAdNetworkProvider == null) {
            TTDownloaderMonitor.inst().monitorDataError("未获取到网络能力");
        } else {
            DownloadComponentManager.getInstance().submitCPUTask(new AnonymousClass1(iAdNetworkProvider, str, orderConvertInfo));
        }
    }

    public void submitWifiChoose(final String str, final int i) throws JSONException {
        final IAdNetworkProvider iAdNetworkProvider = (IAdNetworkProvider) DownloadAdRuntimeProvider.getInnerService(IAdNetworkProvider.class);
        Map<String, OrderItem> map = this.orderItemMap;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ad");
        sb.append(str);
        sendOrderDownloadWifiChooseEvent(map.get(StringBuilderCache.release(sb)), i);
        if (iAdNetworkProvider == null) {
            TTDownloaderMonitor.inst().monitorDataError("未获取到网络能力");
        } else {
            DownloadComponentManager.getInstance().submitCPUTask(new Runnable() { // from class: com.ss.android.downloadlib.OrderDownloader.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    iAdNetworkProvider.postBody("https://apps.bytesfield.com/booking/upd", OrderDownloader.this.getWifiChooseRequestBody(str, i), "application/json; charset=utf-8", 0, new IHttpCallback() { // from class: com.ss.android.downloadlib.OrderDownloader.2.1
                        @Override // com.ss.android.download.api.config.IHttpCallback
                        public void onError(Throwable th) {
                        }

                        @Override // com.ss.android.download.api.config.IHttpCallback
                        public void onResponse(String str2) {
                        }
                    });
                }
            });
        }
    }

    private void sendBookButtonEvent(String str, OrderConvertInfo orderConvertInfo) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (orderConvertInfo != null) {
            jSONObject = orderConvertInfo.toJson();
        }
        try {
            jSONObject.put("order_url", str);
            jSONObject.putOpt("is_order_download", 1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.OrderDownloader", "sendBookButtonEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        NativeDownloadModel nativeDownloadModelGenerateDownloadModel = generateDownloadModel(ModelManager.getInstance().getDownloadModel(orderConvertInfo.getCid()));
        if (nativeDownloadModelGenerateDownloadModel.getModel() != null) {
            nativeDownloadModelGenerateDownloadModel.getModel().setIsOrderDownload(1);
        }
        nativeDownloadModelGenerateDownloadModel.getEvent().setRefer("button");
        AdEventHandler.getInstance().sendEvent("video_end_ad", "book_button", jSONObject, nativeDownloadModelGenerateDownloadModel);
    }

    private void sendOrderDownloadQueryResultEvent(OrderDownloadItem orderDownloadItem, int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("order_status", Integer.valueOf(i));
            sendOrderDownloadEvent(orderDownloadItem, "order_download_query_result", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.OrderDownloader", "senorddowqrese", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public boolean addOrder(String str, String str2) {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (iAdSDKSettingsProvider == null || iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("disable_order") == 1 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        OrderItem orderItem = new OrderItem();
        orderItem.orderId = str2;
        orderItem.bizType = str;
        orderItem.orderTime = System.currentTimeMillis();
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(GlobalInfo.getContext(), "sp_order_download", 0);
        Map<String, ?> all = sharedPreferences.getAll();
        if (all != null && all.containsKey(orderItem.getKey())) {
            return false;
        }
        sharedPreferences.edit().putString(orderItem.getKey(), orderItem.toString()).apply();
        return true;
    }

    public void addOrderShelvedDownloadStatusChangeListener(String str, DownloadModel downloadModel) {
        CommonDownloadHandler commonDownloadHandler = DownloadDispatcher.getInstance().getCommonDownloadHandler(str);
        if (commonDownloadHandler != null) {
            Map<Integer, Object> statusChangeListenerMap = commonDownloadHandler.getStatusChangeListenerMap();
            if (statusChangeListenerMap == null || statusChangeListenerMap.isEmpty()) {
                TTDownloader.inst(GlobalInfo.getContext()).bind(1, (DownloadStatusChangeListenerForInstall) null, downloadModel);
            }
            for (Map.Entry<Integer, Object> entry : statusChangeListenerMap.entrySet()) {
                Integer key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof DownloadStatusChangeListener) {
                    TTDownloader.inst(GlobalInfo.getContext()).bind(key.intValue(), (DownloadStatusChangeListener) value, downloadModel);
                } else if (value instanceof SoftReference) {
                    SoftReference softReference = (SoftReference) value;
                    if (softReference.get() instanceof DownloadStatusChangeListener) {
                        TTDownloader.inst(GlobalInfo.getContext()).bind(key.intValue(), (DownloadStatusChangeListener) softReference.get(), downloadModel);
                    }
                }
            }
            return;
        }
        TTDownloader.inst(GlobalInfo.getContext()).bind(1, (DownloadStatusChangeListenerForInstall) null, downloadModel);
    }

    private void sendOrderDownloadEvent(OrderItem orderItem, String str, JSONObject jSONObject) throws JSONException {
        AdDownloadModel adDownloadModel;
        if (orderItem != null && (adDownloadModel = orderItem.downloadModel) != null) {
            adDownloadModel.setIsOrderDownload(1);
            orderItem.downloadModel.setOrderId(orderItem.orderId);
            AdEventHandler.getInstance().sendEvent("order_download", str, jSONObject, generateDownloadModel(orderItem.downloadModel));
        }
    }

    public void sendOrderDownloadQueryResultEvent(OrderItem orderItem, int i, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("order_status", Integer.valueOf(i));
            jSONObject.putOpt("fail_msg", str);
            sendOrderDownloadEvent(orderItem, "order_download_query_result", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.OrderDownloader", "senorddowqrese", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    private void sendOrderDownloadEvent(OrderDownloadItem orderDownloadItem, String str, JSONObject jSONObject) throws JSONException {
        if (orderDownloadItem != null && orderDownloadItem.downloadModel != null) {
            ToolUtils.safePut(jSONObject, "is_order_download", 1);
            ToolUtils.safePut(jSONObject, "order_id", orderDownloadItem.orderId);
            AdEventHandler.getInstance().sendEvent("order_download", str, jSONObject, orderDownloadItem.downloadModel, orderDownloadItem.eventConfig, new AdDownloadController.Builder().build());
        }
    }

    public void handleResponse(String str, JSONObject jSONObject, OrderItem orderItem) {
        if (jSONObject.optInt("code") == 0 && !jSONObject.isNull("data")) {
            List<OrderDownloadItem> ordersFromJson = getOrdersFromJson(str, jSONObject.optJSONArray("data"));
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(GlobalInfo.getContext(), "sp_order_download", 0).edit();
            for (OrderDownloadItem orderDownloadItem : ordersFromJson) {
                if (orderDownloadItem == null) {
                    TTDownloaderLogger.INSTANCE.innerLogD("OrderDownloader", "handleResponse", "接口未返回任何预约下载相关数据，退出");
                } else {
                    OrderItem orderItem2 = this.orderItemMap.get(orderDownloadItem.getKey());
                    if (orderDownloadItem.downloadModel == null && orderItem2 != null) {
                        orderDownloadItem.downloadModel = orderItem2.downloadModel;
                    }
                    sendOrderDownloadQueryResultEvent(orderDownloadItem, orderDownloadItem.orderStatus);
                    int i = orderDownloadItem.orderStatus;
                    if (i != 0) {
                        if (i != 1) {
                            TTDownloaderLogger.INSTANCE.innerLogD("OrderDownloader", "handleResponse", "状态无效，不处理");
                            editorEdit.remove(orderDownloadItem.getKey());
                            this.orderItemMap.remove(orderDownloadItem.getKey());
                        } else {
                            TTDownloaderLogger.INSTANCE.innerLogD("OrderDownloader", "handleResponse", "当前预约的应用已上架");
                            this.shelvedItems.add(orderDownloadItem);
                        }
                    } else if (orderItem2 != null) {
                        TTDownloaderLogger.INSTANCE.innerLogD("OrderDownloader", "handleResponse", "当前预约的应用仍在预约中的状态");
                        orderItem2.nextRequestInterval = orderDownloadItem.nextRequestInterval;
                        orderItem2.lastRequestTime = System.currentTimeMillis();
                        editorEdit.putString(orderDownloadItem.getKey(), orderItem2.toString());
                    }
                }
            }
            editorEdit.apply();
            return;
        }
        sendOrderDownloadQueryResultEvent(orderItem, -2, "");
    }

    public static class Request {
        public String baseUrl;
        public String bizType;
        public String orderIds;
        public Map<String, Object> params;

        public Request(String str, String str2, String str3, Map<String, Object> map) {
            this.orderIds = str;
            this.bizType = str2;
            this.baseUrl = str3;
            this.params = map;
        }
    }
}
