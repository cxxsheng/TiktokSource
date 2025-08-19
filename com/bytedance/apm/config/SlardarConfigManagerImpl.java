package com.bytedance.apm.config;

import O.O;
import X.C1283990jPO;
import X.C1284320jPv;
import X.C1284410jQ4;
import X.C439540H5h;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.core.IQueryParams;
import com.bytedance.apm.logging.Logger;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm.util.ListUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.slardar.config.IConfigListener;
import com.bytedance.services.slardar.config.IConfigManager;
import com.bytedance.services.slardar.config.IResponseConfigListener;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class SlardarConfigManagerImpl implements IConfigManager {
    public C1284410jQ4 mSlardarConfigFetcher = new C1284410jQ4();

    public JSONObject getConfig() {
        return this.mSlardarConfigFetcher.j;
    }

    @Override // com.bytedance.services.slardar.config.IConfigManager
    public boolean isConfigReady() {
        return this.mSlardarConfigFetcher.a;
    }

    @Override // com.bytedance.services.slardar.config.IConfigManager
    public String queryConfig() {
        return this.mSlardarConfigFetcher.LJI();
    }

    @Override // com.bytedance.services.slardar.config.IConfigManager
    public JSONObject retrieveSettingsParams() {
        return this.mSlardarConfigFetcher.LJIIIIZZ();
    }

    public void exitSafeMode() {
        C1284410jQ4 c1284410jQ4 = this.mSlardarConfigFetcher;
        c1284410jQ4.LIZJ();
        SharedPreferences.Editor editorEdit = c1284410jQ4.h.edit();
        editorEdit.putBoolean("monitor_is_safe_mode", false);
        editorEdit.commit();
        c1284410jQ4.LJII(true);
    }

    @Override // com.bytedance.services.slardar.config.IConfigManager
    public void fetchConfig() {
        C1284410jQ4 c1284410jQ4 = this.mSlardarConfigFetcher;
        boolean zLJIIJJI = c1284410jQ4.LJIIJJI();
        if (ApmContext.isMainProcess()) {
            if (c1284410jQ4.l > System.currentTimeMillis()) {
                zLJIIJJI = true;
            }
            c1284410jQ4.LJII(zLJIIJJI);
        }
    }

    @Override // com.bytedance.services.slardar.config.IConfigManager
    public boolean updateWithSpecificAidResult(JSONObject jSONObject) {
        return this.mSlardarConfigFetcher.LJIIL(jSONObject);
    }

    @Override // com.bytedance.services.slardar.config.IConfigManager
    public void unregisterResponseConfigListener(IResponseConfigListener iResponseConfigListener) {
        List<IResponseConfigListener> list;
        if (iResponseConfigListener != null && (list = C1283990jPO.LIZ) != null) {
            ((CopyOnWriteArrayList) list).remove(iResponseConfigListener);
        }
    }

    @Override // com.bytedance.services.slardar.config.IConfigManager
    public JSONObject getConfigJSON(String str) {
        JSONObject jSONObject;
        C1284410jQ4 c1284410jQ4 = this.mSlardarConfigFetcher;
        c1284410jQ4.getClass();
        if (!TextUtils.isEmpty(str) && (jSONObject = c1284410jQ4.j) != null) {
            return jSONObject.optJSONObject(str);
        }
        return new JSONObject();
    }

    @Override // com.bytedance.services.slardar.config.IConfigManager
    public boolean getMetricTypeSwitch(String str) {
        C1284410jQ4 c1284410jQ4 = this.mSlardarConfigFetcher;
        if (c1284410jQ4.d != null && !TextUtils.isEmpty(str) && c1284410jQ4.d.optInt(str) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.services.slardar.config.IConfigManager
    public boolean getServiceSwitch(String str) {
        C1284410jQ4 c1284410jQ4 = this.mSlardarConfigFetcher;
        if (c1284410jQ4.e != null && !TextUtils.isEmpty(str) && c1284410jQ4.e.optInt(str) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.services.slardar.config.IConfigManager
    public boolean getSwitch(String str) {
        JSONObject jSONObject;
        C1284410jQ4 c1284410jQ4 = this.mSlardarConfigFetcher;
        c1284410jQ4.getClass();
        if (!TextUtils.isEmpty(str) && (jSONObject = c1284410jQ4.j) != null) {
            return jSONObject.optBoolean(str);
        }
        return false;
    }

    @Override // com.bytedance.services.slardar.config.IConfigManager
    public void registerResponseConfigListener(IResponseConfigListener iResponseConfigListener) {
        if (iResponseConfigListener != null) {
            if (C1283990jPO.LIZ == null) {
                C1283990jPO.LIZ = new CopyOnWriteArrayList();
            }
            if (!((CopyOnWriteArrayList) C1283990jPO.LIZ).contains(iResponseConfigListener)) {
                ((CopyOnWriteArrayList) C1283990jPO.LIZ).add(iResponseConfigListener);
            }
        }
    }

    @Override // com.bytedance.services.slardar.config.IConfigManager
    public void unregisterConfigListener(IConfigListener iConfigListener) {
        C1284410jQ4 c1284410jQ4 = this.mSlardarConfigFetcher;
        if (iConfigListener == null) {
            c1284410jQ4.getClass();
            return;
        }
        List<IConfigListener> list = c1284410jQ4.f3122t;
        if (list == null) {
            return;
        }
        ((CopyOnWriteArrayList) list).remove(iConfigListener);
    }

    @Override // com.bytedance.services.slardar.config.IConfigManager
    public boolean getLogTypeSwitch(String str) {
        C1284410jQ4 c1284410jQ4 = this.mSlardarConfigFetcher;
        c1284410jQ4.getClass();
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (TextUtils.equals(str, "block_monitor")) {
            str = "caton_monitor";
        }
        if (TextUtils.equals(str, "core_exception_monitor")) {
            return c1284410jQ4.b;
        }
        if (c1284410jQ4.c == null || c1284410jQ4.c.optInt(str) != 1) {
            return false;
        }
        return true;
    }

    public boolean enterSafeMode(long j) {
        C1284410jQ4 c1284410jQ4 = this.mSlardarConfigFetcher;
        c1284410jQ4.getClass();
        try {
            c1284410jQ4.LIZJ();
            long j2 = c1284410jQ4.h.getLong("monitor_configure_backup_time", 0L);
            String string = c1284410jQ4.h.getString("monitor_net_config_backup", "");
            if (j >= j2) {
                if (TextUtils.isEmpty(string)) {
                    string = "{}";
                }
                C1284410jQ4.LJIIIZ(new JSONObject(string));
                SharedPreferences.Editor editorEdit = c1284410jQ4.h.edit();
                editorEdit.putString("monitor_net_config", string);
                editorEdit.putString("monitor_net_config_backup", "");
                editorEdit.putLong("monitor_configure_backup_time", 0L);
                editorEdit.putBoolean("monitor_is_safe_mode", true);
                editorEdit.commit();
                c1284410jQ4.LJIIJJI();
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.con1.SlardarConfigFetcher", "enterSafeMode", "java/lang/Exception", ProfileManager.VERSION);
            C1284320jPv.LIZJ("SlardarConfigFetcher", "saveToLocal", e);
            return false;
        }
    }

    @Override // com.bytedance.services.slardar.config.IConfigManager
    public void registerConfigListener(IConfigListener iConfigListener) {
        C1284410jQ4 c1284410jQ4 = this.mSlardarConfigFetcher;
        if (iConfigListener == null) {
            c1284410jQ4.getClass();
            return;
        }
        if (c1284410jQ4.f3122t == null) {
            c1284410jQ4.f3122t = new CopyOnWriteArrayList();
        }
        if (!((CopyOnWriteArrayList) c1284410jQ4.f3122t).contains(iConfigListener)) {
            ((CopyOnWriteArrayList) c1284410jQ4.f3122t).add(iConfigListener);
        }
        if (ApmContext.isDebugMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addConfigListener, mReady=");
            sb.append(c1284410jQ4.a);
            Logger.i("apm_initializing", StringBuilderCache.release(sb));
        }
        if (!c1284410jQ4.a) {
            return;
        }
        iConfigListener.onRefresh(c1284410jQ4.j, c1284410jQ4.k);
        iConfigListener.onReady();
    }

    public void forceUpdateFromRemote(IQueryParams iQueryParams, List<String> list) {
        C1284410jQ4 c1284410jQ4 = this.mSlardarConfigFetcher;
        c1284410jQ4.LJIIJJI();
        if (iQueryParams != null) {
            c1284410jQ4.i = iQueryParams;
        }
        if (!ListUtils.isEmpty(list)) {
            c1284410jQ4.f = new ArrayList(list);
        }
        c1284410jQ4.LJII(true);
    }

    @Override // com.bytedance.services.slardar.config.IConfigManager
    public int getConfigInt(String str, int i) {
        JSONObject jSONObject;
        C1284410jQ4 c1284410jQ4 = this.mSlardarConfigFetcher;
        c1284410jQ4.getClass();
        if (!TextUtils.isEmpty(str) && (jSONObject = c1284410jQ4.j) != null) {
            return jSONObject.optInt(str, i);
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.ArrayList] */
    public void initParams(boolean z, IQueryParams iQueryParams, List<String> list) {
        ?? EmptyList;
        C1284410jQ4 c1284410jQ4 = this.mSlardarConfigFetcher;
        c1284410jQ4.p = z;
        c1284410jQ4.q = ApmContext.isMainProcess();
        c1284410jQ4.LIZJ();
        c1284410jQ4.i = iQueryParams;
        if (!ListUtils.isEmpty(list)) {
            try {
            } catch (MalformedURLException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.con1.SlardarConfigFetcher", "convertHost", "java/net/MalformedURLException", ProfileManager.VERSION);
            }
            if (!ListUtils.isEmpty(list)) {
                EmptyList = new ArrayList(2);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    String host = new URL(list.get(i)).getHost();
                    if (!TextUtils.isEmpty(host) && host.indexOf(46) > 0) {
                        new StringBuilder();
                        EmptyList.add(O.C("https://", host, "/monitor/appmonitor/v5/batch_settings"));
                    }
                }
            } else {
                EmptyList = Collections.emptyList();
            }
            c1284410jQ4.f = EmptyList;
        }
        if (!c1284410jQ4.o) {
            c1284410jQ4.o = true;
            if (c1284410jQ4.q || c1284410jQ4.p) {
                AsyncEventManager.getInstance().addTimeTask(c1284410jQ4);
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.apm.setting.update.action");
            C439540H5h c439540H5h = new C439540H5h(c1284410jQ4);
            if (ApmContext.getContext() != null) {
                try {
                    if (Build.VERSION.SDK_INT > 33) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(ApmContext.getContext(), c439540H5h, intentFilter, 2);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(ApmContext.getContext(), c439540H5h, intentFilter);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.apm.con1.SlardarConfigFetcher", "registerBroadUpdateSetting", "java/lang/Throwable", ProfileManager.VERSION);
                    C1284320jPv.LIZJ("SlardarConfigFetcher", "registerBroadUpdateSetting", th);
                }
            }
        }
    }
}
