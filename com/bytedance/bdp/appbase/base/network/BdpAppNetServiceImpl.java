package com.bytedance.bdp.appbase.base.network;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.log.BdpLogService;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequestOptions;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseListener;
import com.bytedance.bdp.serviceapi.defaults.network.BdpWsClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.Map;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class BdpAppNetServiceImpl implements BdpAppNetService {
    @Override // com.bytedance.bdp.appbase.base.network.BdpAppNetService
    public BdpWsClient createWsClient(BdpWsClient.OnStateChangeListener onStateChangeListener) {
        return ((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).createWsClient(onStateChangeListener);
    }

    public static String LIZIZ(String str) {
        try {
            Charset charset = Charsets.UTF_8;
            return URLEncoder.encode(URLDecoder.decode(str, charset.name()), charset.name());
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.n.bdp89", "qesc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            ((BdpLogService) BdpManager.getInst().getService(BdpLogService.class)).e("BdpAppNetServiceImpl", "encode post k,v error");
            return str;
        }
    }

    public static String LIZ(Map map) {
        if (map == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(LIZIZ((String) entry.getKey()));
            sb.append('=');
            sb.append(LIZIZ((String) entry.getValue()));
        }
        return sb.toString();
    }

    @Override // com.bytedance.bdp.appbase.base.network.BdpAppNetService
    public BdpResponse request(Context context, BdpRequest bdpRequest) {
        BdpResponse bdpResponseRequest = ((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).request(context, bdpRequest);
        BdpNetworkEventHelper.INSTANCE.mpNetMonitor(bdpRequest, bdpResponseRequest, bdpResponseRequest.getNetworkMetric());
        return bdpResponseRequest;
    }

    @Override // com.bytedance.bdp.appbase.base.network.BdpAppNetService
    public void request(final Context context, final BdpRequest bdpRequest, final BdpResponseListener bdpResponseListener) {
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onIO();
        builder.runnable(new Runnable() { // from class: com.bytedance.bdp.appbase.base.network.BdpAppNetServiceImpl.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BdpResponse bdpResponseRequest = ((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).request(context, bdpRequest);
                BdpResponseListener bdpResponseListener2 = bdpResponseListener;
                if (bdpResponseListener2 != null) {
                    bdpResponseListener2.onResponse(bdpResponseRequest);
                }
                BdpNetworkEventHelper.INSTANCE.mpNetMonitor(bdpRequest, bdpResponseRequest, bdpResponseRequest.getNetworkMetric());
            }
        });
        builder.start();
    }

    @Override // com.bytedance.bdp.appbase.base.network.BdpAppNetService
    public BdpResponse get(Context context, String str, Map<String, String> map, BdpRequest.FromSource fromSource, SchemaInfo schemaInfo) {
        BdpRequest bdpRequest = new BdpRequest();
        bdpRequest.setMethod("GET");
        bdpRequest.setUrl(str);
        bdpRequest.setHeaders(map);
        bdpRequest.setFromSource(fromSource);
        bdpRequest.setSchemaInfo(schemaInfo);
        return request(context, bdpRequest);
    }

    @Override // com.bytedance.bdp.appbase.base.network.BdpAppNetService
    public void get(Context context, String str, Map<String, String> map, BdpResponseListener bdpResponseListener, BdpRequest.FromSource fromSource, SchemaInfo schemaInfo) {
        BdpRequest bdpRequest = new BdpRequest();
        bdpRequest.setMethod("GET");
        bdpRequest.setUrl(str);
        bdpRequest.setHeaders(map);
        bdpRequest.setFromSource(fromSource);
        bdpRequest.setSchemaInfo(schemaInfo);
        request(context, bdpRequest, bdpResponseListener);
    }

    @Override // com.bytedance.bdp.appbase.base.network.BdpAppNetService
    public BdpResponse postJSON(Context context, String str, Map<String, String> map, JSONObject jSONObject, BdpRequest.FromSource fromSource, SchemaInfo schemaInfo) {
        BdpRequest bdpRequest = new BdpRequest();
        bdpRequest.setMethod("POST");
        bdpRequest.setUrl(str);
        bdpRequest.setHeaders(map);
        bdpRequest.addHeader("Content-Type", "application/json");
        if (jSONObject == null) {
            bdpRequest.setData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject()).getBytes());
        } else {
            bdpRequest.setData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes());
        }
        bdpRequest.setFromSource(fromSource);
        bdpRequest.setSchemaInfo(schemaInfo);
        return request(context, bdpRequest);
    }

    @Override // com.bytedance.bdp.appbase.base.network.BdpAppNetService
    public BdpResponse postUrlEncoded(Context context, String str, Map<String, String> map, Map<String, String> map2, BdpRequest.FromSource fromSource, SchemaInfo schemaInfo) {
        BdpRequest bdpRequest = new BdpRequest();
        bdpRequest.setMethod("POST");
        bdpRequest.setUrl(str);
        bdpRequest.setHeaders(map);
        bdpRequest.addHeader("Content-Type", "application/x-www-form-urlencoded");
        bdpRequest.setData(LIZ(map2).getBytes());
        bdpRequest.setFromSource(fromSource);
        bdpRequest.setSchemaInfo(schemaInfo);
        return request(context, bdpRequest);
    }

    @Override // com.bytedance.bdp.appbase.base.network.BdpAppNetService
    public BdpResponse get(Context context, String str, Map<String, String> map, BdpRequestOptions bdpRequestOptions, BdpRequest.FromSource fromSource, SchemaInfo schemaInfo) {
        BdpRequest bdpRequest = new BdpRequest();
        bdpRequest.setMethod("GET");
        bdpRequest.setUrl(str);
        bdpRequest.setHeaders(map);
        bdpRequest.configRequest(bdpRequestOptions);
        bdpRequest.setFromSource(fromSource);
        bdpRequest.setSchemaInfo(schemaInfo);
        return request(context, bdpRequest);
    }

    @Override // com.bytedance.bdp.appbase.base.network.BdpAppNetService
    public BdpResponse postUrlEncoded(Context context, String str, Map<String, String> map, Map<String, String> map2, BdpRequestOptions bdpRequestOptions, BdpRequest.FromSource fromSource, SchemaInfo schemaInfo) {
        BdpRequest bdpRequest = new BdpRequest();
        bdpRequest.setMethod("POST");
        bdpRequest.setUrl(str);
        bdpRequest.setHeaders(map);
        bdpRequest.addHeader("Content-Type", "application/x-www-form-urlencoded");
        bdpRequest.configRequest(bdpRequestOptions);
        bdpRequest.setData(LIZ(map2).getBytes());
        bdpRequest.setFromSource(fromSource);
        bdpRequest.setSchemaInfo(schemaInfo);
        return request(context, bdpRequest);
    }

    @Override // com.bytedance.bdp.appbase.base.network.BdpAppNetService
    public void get(Context context, String str, Map<String, String> map, BdpRequestOptions bdpRequestOptions, BdpResponseListener bdpResponseListener, BdpRequest.FromSource fromSource, SchemaInfo schemaInfo) {
        BdpRequest bdpRequest = new BdpRequest();
        bdpRequest.setMethod("GET");
        bdpRequest.setUrl(str);
        bdpRequest.setHeaders(map);
        bdpRequest.configRequest(bdpRequestOptions);
        bdpRequest.setFromSource(fromSource);
        bdpRequest.setSchemaInfo(schemaInfo);
        request(context, bdpRequest, bdpResponseListener);
    }

    @Override // com.bytedance.bdp.appbase.base.network.BdpAppNetService
    public void postJSON(Context context, String str, Map<String, String> map, JSONObject jSONObject, BdpResponseListener bdpResponseListener, BdpRequest.FromSource fromSource, SchemaInfo schemaInfo) {
        BdpRequest bdpRequest = new BdpRequest();
        bdpRequest.setMethod("POST");
        bdpRequest.setUrl(str);
        bdpRequest.setHeaders(map);
        bdpRequest.addHeader("Content-Type", "application/json");
        if (jSONObject == null) {
            bdpRequest.setData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject()).getBytes());
        } else {
            bdpRequest.setData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes());
        }
        bdpRequest.setFromSource(fromSource);
        bdpRequest.setSchemaInfo(schemaInfo);
        request(context, bdpRequest, bdpResponseListener);
    }

    @Override // com.bytedance.bdp.appbase.base.network.BdpAppNetService
    public void postUrlEncoded(Context context, String str, Map<String, String> map, Map<String, String> map2, BdpResponseListener bdpResponseListener, BdpRequest.FromSource fromSource, SchemaInfo schemaInfo) {
        BdpRequest bdpRequest = new BdpRequest();
        bdpRequest.setMethod("POST");
        bdpRequest.setUrl(str);
        bdpRequest.setHeaders(map);
        bdpRequest.addHeader("Content-Type", "application/x-www-form-urlencoded");
        bdpRequest.setData(LIZ(map2).getBytes());
        bdpRequest.setFromSource(fromSource);
        bdpRequest.setSchemaInfo(schemaInfo);
        request(context, bdpRequest, bdpResponseListener);
    }

    @Override // com.bytedance.bdp.appbase.base.network.BdpAppNetService
    public BdpResponse postJSON(Context context, String str, Map<String, String> map, JSONObject jSONObject, BdpRequestOptions bdpRequestOptions, BdpRequest.FromSource fromSource, SchemaInfo schemaInfo) {
        BdpRequest bdpRequest = new BdpRequest();
        bdpRequest.setMethod("POST");
        bdpRequest.setUrl(str);
        bdpRequest.setHeaders(map);
        bdpRequest.addHeader("Content-Type", "application/json");
        bdpRequest.configRequest(bdpRequestOptions);
        if (jSONObject == null) {
            bdpRequest.setData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject()).getBytes());
        } else {
            bdpRequest.setData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes());
        }
        bdpRequest.setFromSource(fromSource);
        bdpRequest.setSchemaInfo(schemaInfo);
        return request(context, bdpRequest);
    }

    @Override // com.bytedance.bdp.appbase.base.network.BdpAppNetService
    public void postJSON(Context context, String str, Map<String, String> map, JSONObject jSONObject, BdpRequestOptions bdpRequestOptions, BdpResponseListener bdpResponseListener, BdpRequest.FromSource fromSource, SchemaInfo schemaInfo) {
        BdpRequest bdpRequest = new BdpRequest();
        bdpRequest.setMethod("POST");
        bdpRequest.setUrl(str);
        bdpRequest.setHeaders(map);
        bdpRequest.addHeader("Content-Type", "application/json");
        bdpRequest.configRequest(bdpRequestOptions);
        if (jSONObject == null) {
            bdpRequest.setData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject()).getBytes());
        } else {
            bdpRequest.setData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes());
        }
        bdpRequest.setFromSource(fromSource);
        bdpRequest.setSchemaInfo(schemaInfo);
        request(context, bdpRequest, bdpResponseListener);
    }

    @Override // com.bytedance.bdp.appbase.base.network.BdpAppNetService
    public void postUrlEncoded(Context context, String str, Map<String, String> map, Map<String, String> map2, BdpRequestOptions bdpRequestOptions, BdpResponseListener bdpResponseListener, BdpRequest.FromSource fromSource, SchemaInfo schemaInfo) {
        BdpRequest bdpRequest = new BdpRequest();
        bdpRequest.setMethod("POST");
        bdpRequest.setUrl(str);
        bdpRequest.setHeaders(map);
        bdpRequest.addHeader("Content-Type", "application/x-www-form-urlencoded");
        bdpRequest.configRequest(bdpRequestOptions);
        bdpRequest.setData(LIZ(map2).getBytes());
        bdpRequest.setFromSource(fromSource);
        bdpRequest.setSchemaInfo(schemaInfo);
        request(context, bdpRequest, bdpResponseListener);
    }
}
