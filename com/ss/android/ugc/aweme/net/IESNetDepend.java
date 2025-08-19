package com.ss.android.ugc.aweme.net;

import X.AbstractC443550HKs;
import X.C0HC7;
import X.C0HC8;
import X.C443560HKt;
import Y.AObjectS105S0000000_10;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.ttnet.ITTNetDepend;
import com.bytedance.ttnet.TTNetInit;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.common.util.MultiProcessSharedProvider;
import com.ss.android.constants.CommonConstants;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class IESNetDepend extends AbstractC443550HKs implements ITTNetDepend {
    public static final Map<String, String> LIZJ = new HashMap();
    public volatile IESNetDependApi LIZ;
    public Map<String, String> LIZIZ;

    public interface IESNetDependApi {
        @GET
        ListenableFuture<String> doGet(@Url String str);
    }

    @Override // com.bytedance.ttnet.ITTNetDepend
    public final String getApiIHostPrefix() {
        return "ib";
    }

    @Override // com.bytedance.ttnet.ITTNetDepend
    public final String getCdnHostSuffix() {
        return null;
    }

    @Override // com.bytedance.ttnet.ITTNetDepend
    public final ArrayList<String> getCookieFlushPathList() {
        return null;
    }

    @Override // com.bytedance.ttnet.ITTNetDepend
    public final String getHostSuffix() {
        return ".snssdk.com";
    }

    @Override // com.bytedance.ttnet.ITTNetDepend
    public final String getShareCookieMainDomain() {
        return "";
    }

    @Override // com.bytedance.ttnet.ITTNetDepend
    public final boolean isCronetPluginInstalled() {
        return true;
    }

    @Override // com.bytedance.ttnet.ITTNetDepend
    public final void mobOnEvent(Context context, String str, String str2, JSONObject jSONObject) {
    }

    @Override // com.bytedance.ttnet.ITTNetDepend
    public final void onAppConfigUpdated(Context context, JSONObject jSONObject) {
    }

    @Override // com.bytedance.ttnet.ITTNetDepend
    public final void onColdStartFinish() {
    }

    @Override // com.bytedance.ttnet.ITTNetDepend
    public final String[] getConfigServers() {
        return C443560HKt.LIZIZ;
    }

    @Override // com.bytedance.ttnet.ITTNetDepend
    public final Map<String, String> getHostReverseMap() {
        return LIZJ;
    }

    @Override // com.bytedance.ttnet.ITTNetDepend
    public final int getAppId() {
        return AppContextManager.INSTANCE.getAppId();
    }

    @Override // com.bytedance.ttnet.ITTNetDepend
    public final Context getContext() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // X.AbstractC443550HKs, com.bytedance.retrofit2.AppLaunchTimeStampProvider
    public final long getAppStartCPUTimeStamp() {
        return Keva.getRepo("ab_repo_cold_boot").getLong("start_nano_key", 0L);
    }

    @Override // X.AbstractC443550HKs, com.bytedance.retrofit2.AppLaunchTimeStampProvider
    public final long getAppStartWallClockTimeStamp() {
        return Keva.getRepo("ab_repo_cold_boot").getLong("start_wc_key", 0L);
    }

    @Override // com.bytedance.ttnet.ITTNetDepend
    public final Map<String, String> getTTNetServiceDomainMap() {
        HashMap map = new HashMap();
        map.put("httpdns", "dig.bdurl.net");
        map.put(TTNetInit.DOMAIN_NETLOG_KEY, "crash.snssdk.com");
        map.put("boe", ".boe-gateway.byted.org");
        return map;
    }

    @Override // com.bytedance.ttnet.ITTNetDepend
    public final boolean isPrivateApiAccessEnabled() {
        return ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS105S0000000_10(1))).booleanValue();
    }

    @Override // X.AbstractC443550HKs
    public final Map<String, String> LIZ() {
        if (((Boolean) NetworkPerfReverseExperiment.LIZ.getValue()).booleanValue()) {
            return null;
        }
        if (this.LIZIZ == null) {
            this.LIZIZ = Collections.singletonMap("sub_aid", NetworkPerfReverseExperiment.LIZIZ.getValue());
        }
        return this.LIZIZ;
    }

    @Override // com.bytedance.ttnet.ITTNetDepend
    public final void onShareCookieConfigUpdated(String str) {
        if (!TextUtils.isEmpty(str)) {
            ArrayList arrayList = new ArrayList();
            String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            if (strArrSplit.length > 0) {
                for (String strSubstring : strArrSplit) {
                    if (!TextUtils.isEmpty(strSubstring)) {
                        if (strSubstring.length() > 1 && strSubstring.startsWith(".")) {
                            strSubstring = strSubstring.substring(1);
                        }
                        arrayList.add(strSubstring);
                    }
                }
            }
            TTTokenManager.LIZ(arrayList);
        }
    }

    @Override // com.bytedance.ttnet.ITTNetDepend
    public final void monitorLogSend(String str, JSONObject jSONObject) {
        TerminalMonitor.monitorCommonLog(str, jSONObject);
    }

    @Override // com.bytedance.ttnet.ITTNetDepend
    public final void onNetConfigUpdate(JSONObject jSONObject, boolean z) {
        AppLog.onNetConfigUpdate(jSONObject, z);
    }

    @Override // com.bytedance.ttnet.ITTNetDepend
    public final int checkHttpRequestException(Throwable th, String[] strArr) {
        return NetUtil.checkHttpRequestException(th, strArr);
    }

    @Override // com.bytedance.ttnet.ITTNetDepend
    public final String executeGet(int i, String str) throws Throwable {
        try {
            if (this.LIZ == null) {
                this.LIZ = (IESNetDependApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(IESNetDependApi.class);
            }
            return this.LIZ.doGet(str).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.ies5", "exeg", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e.getCause();
        }
    }

    @Override // com.bytedance.ttnet.ITTNetDepend
    public final void saveMapToProvider(Context context, Map<String, ?> map) {
        try {
            C0HC8 c0hc8Edit = MultiProcessSharedProvider.edit(context);
            if (map != null) {
                for (Map.Entry<String, ?> entry : map.entrySet()) {
                    Object value = entry.getValue();
                    if (value instanceof Integer) {
                        c0hc8Edit.LIZIZ.put(entry.getKey(), Integer.valueOf(((Integer) value).intValue()));
                    } else if (value instanceof Long) {
                        c0hc8Edit.LIZIZ.put(entry.getKey(), Long.valueOf(((Long) value).longValue()));
                    } else if (value instanceof Float) {
                        c0hc8Edit.LIZIZ.put(entry.getKey(), Float.valueOf(((Float) value).floatValue()));
                    } else if (value instanceof Boolean) {
                        c0hc8Edit.LIZIZ.put(entry.getKey(), Boolean.valueOf(((Boolean) value).booleanValue()));
                    } else if (value instanceof String) {
                        c0hc8Edit.LIZIZ.put(entry.getKey(), (String) value);
                    }
                }
                synchronized (c0hc8Edit) {
                    c0hc8Edit.LIZ();
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ne.ies5", "samatpro8", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ttnet.ITTNetDepend
    public final String getProviderString(Context context, String str, String str2) {
        return MultiProcessSharedProvider.getMultiprocessShared(context).LIZ(str, str2);
    }

    @Override // com.bytedance.ttnet.ITTNetDepend
    public final int getProviderInt(Context context, String str, int i) {
        C0HC7 multiprocessShared = MultiProcessSharedProvider.getMultiprocessShared(context);
        multiprocessShared.getClass();
        try {
            i = MultiProcessSharedProvider.getIntValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(multiprocessShared.LIZ.getContentResolver(), MultiProcessSharedProvider.getContentUri(multiprocessShared.LIZ, str, "integer"), null, null, null, null), i);
            return i;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.uti.MultiProcessSharedProvider$MultiProcessShared", "gint3", "java/lang/Throwable", ProfileManager.VERSION);
            return i;
        }
    }
}
