package com.minigame.merge.miniapp.debug;

import X.C0IO2;
import X.C0JTV;
import X.C474110Ibm;
import X.C474120Ibn;
import X.C484670Iso;
import X.InterfaceC474070Ibi;
import android.os.Handler;
import android.text.TextUtils;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.debug.DebugManager;
import com.minigame.merge.miniapp.debugv2.remote.MiniGameRemoteDebugManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.AppBrandLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class DebugManager extends ContextService<C484670Iso> {
    public static Boolean isFirstConnect = Boolean.TRUE;
    public boolean isRemoteDebugEntrusted;
    public String mBaseDebugUrl;
    public Handler mDebugHandler;
    public boolean mHasComplete;
    public C474110Ibm mIdeDebugManager;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public C474110Ibm getIdeDebugManager() {
        return this.mIdeDebugManager;
    }

    public boolean isNeedOpenRemoteDebug() {
        return !TextUtils.isEmpty(this.mBaseDebugUrl);
    }

    public boolean isUiAutoTestDebug() {
        if (ProcessUtils.isMainProcess(getAppContext().a)) {
            BdpLogger.i("DebugManager", "main process not support ");
            return false;
        }
        if (!C0JTV.LIZIZ()) {
            BdpLogger.i("DebugManager", "not debug");
            return false;
        }
        if (!isNeedOpenRemoteDebug()) {
            return true;
        }
        BdpLogger.i("DebugManager", "remote debug");
        return false;
    }

    public void onAppInfoInited() {
        JSONObject inspect;
        SchemaInfo schemeInfo = getAppContext().e.getSchemeInfo();
        String strRelease = "";
        if (schemeInfo != null && (inspect = schemeInfo.getInspect()) != null) {
            String strOptString = inspect.optString("session");
            String strOptString2 = inspect.optString("gtoken");
            String strOptString3 = inspect.optString("roomid");
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ws://gate.snssdk.com/debug_room?session=");
                sb.append(strOptString);
                sb.append("&gToken=");
                sb.append(strOptString2);
                sb.append("&room_id=");
                sb.append(strOptString3);
                sb.append("&need_cache=1");
                strRelease = StringBuilderCache.release(sb);
            }
        }
        this.mBaseDebugUrl = strRelease;
    }

    public void openUiAutoTestIfNeed() {
        JsRuntime orNull = ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).loadJsRuntime().getOrNull();
        if (orNull == null) {
            AppBrandLogger.e("DebugManager", "jsRuntime is null");
            return;
        }
        AppBrandLogger.i("DebugManager", "openUiAutoTestIfNeed", orNull.getInspectId());
        getAppContext().e.getSchemeInfo();
        getAppContext().getUniqueId();
        getAppContext().e.getMetaInfo();
    }

    public void sendMessageByRemoteWs(String str) {
        this.mIdeDebugManager.getClass();
    }

    public void sendMessageToIDE(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.mIdeDebugManager.getClass();
        }
    }

    public DebugManager(C484670Iso c484670Iso) {
        super(c484670Iso);
        this.mIdeDebugManager = new C474110Ibm(getAppContext());
    }

    public void openRemoteDebugIfNeed(InterfaceC474070Ibi interfaceC474070Ibi) {
        RemoteDebugManager remoteDebugManager = (RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class);
        if (remoteDebugManager instanceof MiniGameRemoteDebugManager) {
            ((MiniGameRemoteDebugManager) remoteDebugManager).openIfNeed(interfaceC474070Ibi);
        }
        if (isUiAutoTestDebug()) {
            openUiAutoTestIfNeed();
        }
    }

    public void sendAppData(int i) {
        C0IO2 c0io2;
        SparseArray<C0IO2> sparseArray = this.mIdeDebugManager.LIZ.LIZ;
        if (sparseArray != null && (c0io2 = sparseArray.get(i)) != null) {
            this.mIdeDebugManager.LIZ.getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("params", C0IO2.LIZ(c0io2));
                jSONObject.put("method", "AppData");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.deb.app45.app46", "gen8res", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            sendMessageToIDE(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }

    public void callComplete(final boolean z, final InterfaceC474070Ibi interfaceC474070Ibi) {
        final String strRelease;
        if (TextUtils.isEmpty(this.mBaseDebugUrl)) {
            strRelease = "";
        } else {
            C474110Ibm c474110Ibm = this.mIdeDebugManager;
            SchemaInfo schemeInfo = c474110Ibm.LIZIZ.e.getSchemeInfo();
            if (schemeInfo != null) {
                c474110Ibm.LIZJ = Integer.parseInt(schemeInfo.getCustomField("ide_inspect_version"));
            } else {
                c474110Ibm.LIZJ = 0;
            }
            if (c474110Ibm.LIZJ >= 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.mBaseDebugUrl);
                sb.append(String.format("&cursor=v8_%s&role=phone", getAppContext().getUniqueId()));
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.mBaseDebugUrl);
                sb2.append("&cursor=v8&role=phone");
                strRelease = StringBuilderCache.release(sb2);
            }
        }
        BdpPool.execute(new Runnable() { // from class: X.0Ibl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DebugManager debugManager = this.d;
                if (!debugManager.mHasComplete) {
                    debugManager.mHasComplete = true;
                    AppBrandLogger.i("DebugManager", "complete", Boolean.valueOf(z), strRelease);
                    interfaceC474070Ibi.LIZ(true);
                }
            }
        });
    }

    public void addAppData(String str, int i) {
        C474120Ibn c474120Ibn = this.mIdeDebugManager.LIZ;
        getAppContext();
        c474120Ibn.getClass();
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                if (TextUtils.equals(jSONObject.optString("method"), "appDataChange")) {
                    JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "params");
                    C0IO2 c0io2 = new C0IO2();
                    c0io2.LIZIZ = i;
                    c0io2.LIZ = jSONObject2.optString("data");
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("config");
                    if (jSONObjectOptJSONObject != null) {
                        c0io2.LIZJ = jSONObjectOptJSONObject.optString("route");
                    }
                    C474120Ibn c474120Ibn2 = this.mIdeDebugManager.LIZ;
                    if (c474120Ibn2.LIZ == null) {
                        c474120Ibn2.LIZ = new SparseArray<>();
                    }
                    AppBrandLogger.d("AppDataReporter", "data: ", c0io2.LIZ, "webviewId: ", Integer.valueOf(c0io2.LIZIZ));
                    int i2 = c0io2.LIZIZ;
                    if (i2 > 0) {
                        c474120Ibn2.LIZ.put(i2, c0io2);
                    } else {
                        C0JTV.LIZLLL("AppDataReporter", "webviewId Abnormal，AppDataUpdate exception");
                    }
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.deb.app45.app46", "paappd", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
