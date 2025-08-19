package com.bytedance.bdlocation.traceroute.service;

import O.O;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.monitor.LocationMonitor;
import com.bytedance.bdlocation.traceroute.BDTraceRouterHelper;
import com.bytedance.bdlocation.traceroute.TraceRoute;
import com.bytedance.bdlocation.traceroute.TraceRouteCallback;
import com.bytedance.bdlocation.traceroute.TraceRouteResult;
import com.bytedance.bdlocation.traceroute.cache.TraceRouterCache;
import com.bytedance.bdlocation.traceroute.data.HopData;
import com.bytedance.bdlocation.traceroute.data.HopInfo;
import com.bytedance.bdlocation.traceroute.data.TraceEntity;
import com.bytedance.bdlocation.traceroute.data.TracerouteInfo;
import com.bytedance.bdlocation.traceroute.internet.TraceServerApi;
import com.bytedance.bdlocation.traceroute.model.TraceRouterEntity;
import com.bytedance.bdlocation.traceroute.utils.RandomStringUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class TraceRouteService {
    public static Object object = new Object();
    public List<HopData> hopDataList = new ArrayList();
    public List<HopInfo> hopInfoList;
    public Context mContext;
    public TracerouteInfo tracerouteInfo;
    public List<TracerouteInfo> tracerouteInfoList;

    public void executeTraceRoute() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor().execute(new Runnable() { // from class: com.bytedance.bdlocation.traceroute.service.TraceRouteService.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        TraceRouteService.this.mContext = BDTraceRouterHelper.getInstance().getContext();
                        String strFetchConfig = TraceServerApi.fetchConfig();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("traceroute params");
                        sb.append(strFetchConfig);
                        Logger.d("traceroute", StringBuilderCache.release(sb));
                        JSONObject jSONObject = new JSONObject(strFetchConfig);
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                        LocationMonitor.fetchTracerouteConfig(SystemClock.elapsedRealtime() - jElapsedRealtime, jSONObject.optInt("status"), jSONObject.optString("message"));
                        TraceRouterEntity traceRouterEntity = (TraceRouterEntity) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject.optJSONObject("traceroute")), TraceRouterEntity.class);
                        if (traceRouterEntity.enable) {
                            TraceRouteService.this.executeTraceRouteInterval(traceRouterEntity);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bdl.traceroute.se.TraceRouteService$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        LocationMonitor.fetchTracerouteConfig(SystemClock.elapsedRealtime() - jElapsedRealtime, -1, e.getMessage());
                        Logger.e("GnssSettingManager:parse gnss setting response error", e.toString());
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.traceroute.se.TraceRouteService", "executeTraceRoute", "java/lang/Exception", ProfileManager.VERSION);
            Logger.d(O.C("executeTraceRoute exception", e.getMessage()));
        }
    }

    public void resetHopDataList() {
        List<HopData> list = this.hopDataList;
        if (list != null && list.size() > 1) {
            for (int i = 0; i < this.hopDataList.size() - 1; i++) {
                for (int size = this.hopDataList.size() - 1; size > i; size--) {
                    if (this.hopDataList.get(size).getIp().equals(this.hopDataList.get(i).getIp())) {
                        this.hopDataList.get(i).getCost().add(this.hopDataList.get(size).getCost().get(0));
                        this.hopDataList.remove(size);
                    }
                }
            }
        }
    }

    private void startTraceRoute(TraceRouterEntity traceRouterEntity) {
        execute(this.mContext, traceRouterEntity.domains, traceRouterEntity.maxTtl, traceRouterEntity.queryCount);
    }

    public void executeTraceRouteInterval(TraceRouterEntity traceRouterEntity) {
        try {
            if (traceRouterEntity == null) {
                Logger.d("traceroute TracerouteEntity is null");
                return;
            }
            boolean z = traceRouterEntity.enable;
            Logger.d("traceroute server enable is:" + z);
            if (!z) {
                return;
            }
            int i = traceRouterEntity.interval;
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            long longValue = TraceRouterCache.getInstance(this.mContext).getLongValue("trace_router_interval");
            Logger.d("traceroute check upload timecurrentTime：" + jCurrentTimeMillis + "--cacheTime：" + longValue + "--interval：" + i);
            if (jCurrentTimeMillis - longValue < i) {
                Logger.d("traceroute Reporting time is not up");
                return;
            }
            double d = traceRouterEntity.percentage;
            if (d >= 1.0d) {
                startTraceRoute(traceRouterEntity);
                return;
            }
            double d2 = d * 100000;
            int iNextInt = RandomStringUtils.nextInt(1, 100000);
            Logger.d("traceroute target---:" + d2 + "---value---:" + iNextInt);
            if (iNextInt <= d2) {
                startTraceRoute(traceRouterEntity);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.traceroute.se.TraceRouteService", "executeTraceRouteInterval", "java/lang/Exception", ProfileManager.VERSION);
            Logger.d("error:" + e.toString());
        }
    }

    private void execute(final Context context, final ArrayList<String> arrayList, final int i, final int i2) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor().execute(new Runnable() { // from class: com.bytedance.bdlocation.traceroute.service.TraceRouteService.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (i != 0 && i2 != 0) {
                    ArrayList arrayList2 = arrayList;
                    if (arrayList2 != null && arrayList2.size() >= 1) {
                        try {
                            TraceEntity traceEntity = new TraceEntity();
                            TraceRouteService.this.tracerouteInfoList = new ArrayList();
                            traceEntity.setTracerouteInfo(TraceRouteService.this.tracerouteInfoList);
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                TraceRouteService.this.doTraceRoute(context, (String) it.next(), i, i2);
                            }
                            TraceServerApi.uploadTraceRouterInfo(TraceRouteService.this.mContext, new Gson().toJson(traceEntity));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.bdl.traceroute.se.TraceRouteService$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("TraceRouteService:execute exception");
                            sb.append(e.toString());
                            Logger.d(StringBuilderCache.release(sb));
                        }
                        Logger.d("TraceRouteService:execute over!!!");
                        return;
                    }
                    Logger.d("TraceRouteService：domains size==0");
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("TraceRouteService：maxTtl or queryCount ==0");
                sb2.append(i);
                sb2.append(Constants.COLON_SEPARATOR);
                sb2.append(i2);
                Logger.d(StringBuilderCache.release(sb2));
            }
        });
    }

    public void doTraceRoute(final Context context, String str, int i, final int i2) {
        synchronized (object) {
            Logger.d("traceroute synch");
            TraceRoute traceRoute = TraceRoute.getInstance();
            traceRoute.setMaxTtl(i);
            traceRoute.setQueryCount(i2);
            traceRoute.setCallback(new TraceRouteCallback() { // from class: com.bytedance.bdlocation.traceroute.service.TraceRouteService.3
                @Override // com.bytedance.bdlocation.traceroute.TraceRouteCallback
                public void onSuccess(TraceRouteResult traceRouteResult) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("traceroute finish:");
                    sb.append(traceRouteResult.getMessage());
                    Logger.d(StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.bdlocation.traceroute.TraceRouteCallback
                public void onUpdate(String str2) throws NumberFormatException {
                    double d;
                    Logger.d(O.C("traceroute update:", str2));
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    try {
                        String[] strArrSplit = str2.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        if (strArrSplit != null && strArrSplit.length > 0) {
                            if (strArrSplit[0].equals("header")) {
                                TraceRouteService.this.hopInfoList = new ArrayList();
                                String str3 = strArrSplit[1];
                                String strC = O.C("traceroute to ", str3, "(", strArrSplit[2], "),", strArrSplit[3], " hops max,", strArrSplit[4], " byte packets");
                                TraceRouteService.this.tracerouteInfo = new TracerouteInfo();
                                TraceRouteService.this.tracerouteInfo.setDomain(str3);
                                TraceRouteService.this.tracerouteInfo.setTimestamp(System.currentTimeMillis());
                                TraceRouteService.this.tracerouteInfo.setNetworkType(NetworkUtils.getNetworkAccessType(NetworkUtils.getNetworkType(context)));
                                TraceRouteService.this.tracerouteInfo.setExecInfo(strC);
                                TraceRouteService traceRouteService = TraceRouteService.this;
                                traceRouteService.tracerouteInfo.setHopInfo(traceRouteService.hopInfoList);
                                TraceRouteService traceRouteService2 = TraceRouteService.this;
                                traceRouteService2.tracerouteInfoList.add(traceRouteService2.tracerouteInfo);
                            }
                            if (strArrSplit[0].equals("hop")) {
                                int i3 = Integer.parseInt(strArrSplit[1]);
                                String str4 = strArrSplit[2];
                                String str5 = strArrSplit[3];
                                if (strArrSplit[4].contains("null")) {
                                    d = -1.0d;
                                } else {
                                    d = Double.parseDouble(strArrSplit[4]);
                                }
                                HopData hopData = new HopData();
                                hopData.setIp(str5);
                                hopData.setHost(str4);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(Double.valueOf(d));
                                hopData.setCost(arrayList);
                                TraceRouteService.this.hopDataList.add(hopData);
                                if (TraceRouteService.this.hopDataList.size() == i2) {
                                    TraceRouteService.this.resetHopDataList();
                                    HopInfo hopInfo = new HopInfo();
                                    hopInfo.setHop(i3);
                                    hopInfo.setHopData(TraceRouteService.this.hopDataList);
                                    TraceRouteService.this.hopDataList = new ArrayList();
                                    TraceRouteService.this.hopInfoList.add(hopInfo);
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bdl.traceroute.se.TraceRouteService$3", "ou", "java/lang/Exception", ProfileManager.VERSION);
                        Logger.d("TraceRouteService：exception:");
                    }
                }

                @Override // com.bytedance.bdlocation.traceroute.TraceRouteCallback
                public void onFailed(int i3, String str2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("traceroute error:code=");
                    sb.append(i3);
                    sb.append("---reason=");
                    sb.append(str2);
                    Logger.d(StringBuilderCache.release(sb));
                }
            });
            traceRoute.traceRoute(str);
        }
    }
}
