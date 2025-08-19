package com.tt.miniapp.debug.remote;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS62S1000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* loaded from: classes40.dex */
public class RemoteDebugAppData {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public final Looper looper;
    public final Lazy mAppDataMap$delegate;
    public final Handler mHandler;

    public static final class Companion {
    }

    public static final class AppData {
        public final JSONObject data;
        public final String route;
        public final int webViewId;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.webViewId), this.data, this.route};
        }

        public final AppData copy(int i, JSONObject data, String route) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(route, "route");
            return new AppData(i, data, route);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof AppData) {
                return CheckNpe.checkEqual(((AppData) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("RemoteDebugAppData$AppData:%s,%s,%s", getObjects());
        }

        public final JSONObject getData() {
            return this.data;
        }

        public final String getRoute() {
            return this.route;
        }

        public final int getWebViewId() {
            return this.webViewId;
        }

        public AppData(int i, JSONObject data, String route) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(route, "route");
            this.webViewId = i;
            this.data = data;
            this.route = route;
        }
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final Looper getLooper() {
        return this.looper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SparseArray<AppData> getMAppDataMap() {
        return (SparseArray) this.mAppDataMap$delegate.getValue();
    }

    public final void sendRenderViewDataToIde(final int i) {
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugAppData.sendRenderViewDataToIde.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                AppData appData = (AppData) RemoteDebugAppData.this.getMAppDataMap().get(i);
                if (appData == null) {
                    return;
                }
                BdpLogger.i("RemoteDebugAppData", "sendRenderViewDataToIde", appData);
                RemoteDebugManager remoteDebugManager = (RemoteDebugManager) RemoteDebugAppData.this.getAppContext().getService(RemoteDebugManager.class);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("method", "app_data");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("webview_id", appData.getWebViewId());
                jSONObject2.put("route", appData.getRoute());
                jSONObject2.put("data", appData.getData());
                jSONObject.put("params", jSONObject2);
                remoteDebugManager.sendToIde(jSONObject);
            }
        });
    }

    public final void receiveIdeAppDataChange(final JSONObject jSONObject) {
        BdpLogger.i("RemoteDebugAppData", jSONObject);
        if (jSONObject == null) {
            return;
        }
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugAppData.receiveIdeAppDataChange.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strOptString = jSONObject.optString("data");
                if (strOptString == null) {
                    return;
                }
                BdpLogger.i("RemoteDebugAppData", "receiveIdeAppDataChange", strOptString);
                ((JsRuntimeService) this.getAppContext().getService(JsRuntimeService.class)).postOnJsc("receiveIdeAppDataChange", new ALambdaS62S1000000_11(strOptString, 7));
            }
        });
    }

    public RemoteDebugAppData(BdpAppContext appContext, Looper looper) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.appContext = appContext;
        this.looper = looper;
        TransmitHandler transmitHandler = new TransmitHandler(looper);
        QmiHandler.setName2(transmitHandler, "RemoteDebugAppData_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mAppDataMap$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(924));
    }

    private final void parseAppRouteAppDataInDoubleTreeMode(final int i, final String str) {
        BdpLogger.i("RemoteDebugAppData", "parseAppRouteAppDataInDoubleTreeMode", str);
        if (str != null && str.length() != 0) {
            this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugAppData.parseAppRouteAppDataInDoubleTreeMode.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    JSONObject jSONObjectOptJSONObject;
                    JSONObject jSONObjectOptJSONObject2;
                    JSONObject jSONObjectOptJSONObject3;
                    JSONObject jSONObjectOptJSONObject4;
                    JSONObject jSONObjectOptJSONObject5;
                    try {
                        String pagePathByWebViewId = ((RemoteDebugManager) RemoteDebugAppData.this.getAppContext().getService(RemoteDebugManager.class)).getPagePathByWebViewId(i);
                        JSONObject jSONObject = new JSONObject(str);
                        JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("data");
                        if ((jSONObjectOptJSONObject6 == null || (jSONObjectOptJSONObject5 = jSONObjectOptJSONObject6.optJSONObject("nodeIdDataMap")) == null || (jSONObjectOptJSONObject4 = jSONObjectOptJSONObject5.optJSONObject("0")) == null) && ((jSONObjectOptJSONObject = jSONObject.optJSONObject("params")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("data")) == null || (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("nodeIdDataMap")) == null || (jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("0")) == null)) {
                            return;
                        }
                        SparseArray mAppDataMap = RemoteDebugAppData.this.getMAppDataMap();
                        int i2 = i;
                        mAppDataMap.put(i2, new AppData(i2, jSONObjectOptJSONObject4, pagePathByWebViewId));
                        RemoteDebugAppData.this.sendRenderViewDataToIde(i);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.deb.rem.RemoteDebugAppData$parseAppRouteAppDataInDoubleTreeMode$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("RemoteDebugAppData", "parseAppRouteAppDataInDoubleTreeMode", e);
                    }
                }
            });
        }
    }

    private final void parseAppRouteAppDataInNormalMode(final int i, final String str) {
        BdpLogger.i("RemoteDebugAppData", "parseAppRouteAppDataInNormalMode", str);
        if (str != null && str.length() != 0) {
            this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugAppData.parseAppRouteAppDataInNormalMode.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        String pagePathByWebViewId = ((RemoteDebugManager) RemoteDebugAppData.this.getAppContext().getService(RemoteDebugManager.class)).getPagePathByWebViewId(i);
                        JSONObject jSONObject = new JSONObject(str);
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
                        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
                        if (jSONObjectOptJSONObject2 == null && (jSONObjectOptJSONObject == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("data")) == null)) {
                            return;
                        }
                        SparseArray mAppDataMap = RemoteDebugAppData.this.getMAppDataMap();
                        int i2 = i;
                        mAppDataMap.put(i2, new AppData(i2, jSONObjectOptJSONObject2, pagePathByWebViewId));
                        RemoteDebugAppData.this.sendRenderViewDataToIde(i);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.deb.rem.RemoteDebugAppData$parseAppRouteAppDataInNormalMode$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("RemoteDebugAppData", "parseAppRouteAppDataInNormalMode", e);
                    }
                }
            });
        }
    }

    private final void parseWebviewAppDataChangeInDoubleTreeMode(final int i, final String str) {
        BdpLogger.i("RemoteDebugAppData", "parseWebviewAppDataChangeInDoubleTreeMode", str);
        final String pagePathByWebViewId = ((RemoteDebugManager) this.appContext.getService(RemoteDebugManager.class)).getPagePathByWebViewId(i);
        if (str != null && str.length() != 0) {
            this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugAppData.parseWebviewAppDataChangeInDoubleTreeMode.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    JSONObject jSONObjectOptJSONObject;
                    JSONObject jSONObjectOptJSONObject2;
                    JSONObject jSONObjectOptJSONObject3;
                    JSONObject jSONObjectOptJSONObject4;
                    JSONObject jSONObjectOptJSONObject5;
                    JSONObject jSONObjectOptJSONObject6;
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        String strOptString = jSONObject.optString("method");
                        if (strOptString == null && ((jSONObjectOptJSONObject6 = jSONObject.optJSONObject("params")) == null || (strOptString = jSONObjectOptJSONObject6.optString("method")) == null)) {
                            return;
                        }
                        JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("params");
                        if (((jSONObjectOptJSONObject7 != null && (jSONObjectOptJSONObject5 = jSONObjectOptJSONObject7.optJSONObject("nodeIdDataMap")) != null && (jSONObjectOptJSONObject4 = jSONObjectOptJSONObject5.optJSONObject("0")) != null) || ((jSONObjectOptJSONObject = jSONObject.optJSONObject("params")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("params")) != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("nodeIdDataMap")) != null && (jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("0")) != null)) && Intrinsics.areEqual(strOptString, "dataChange")) {
                            BdpLogger.i("RemoteDebugAppData", "parseWebviewAppDataChangeInDoubleTreeMode", jSONObjectOptJSONObject4, pagePathByWebViewId);
                            SparseArray mAppDataMap = this.getMAppDataMap();
                            int i2 = i;
                            mAppDataMap.put(i2, new AppData(i2, jSONObjectOptJSONObject4, pagePathByWebViewId));
                            this.sendRenderViewDataToIde(i);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.deb.rem.RemoteDebugAppData$parseWebviewAppDataChangeInDoubleTreeMode$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("RemoteDebugAppData", "parseWebviewAppDataChangeInDoubleTreeMode", e);
                    }
                }
            });
        }
    }

    private final void parseWebviewAppDataChangeInNormalMode(final int i, final String str) {
        BdpLogger.i("RemoteDebugAppData", "parseWebviewAppDataChangeInNormalMode", str);
        final String pagePathByWebViewId = ((RemoteDebugManager) this.appContext.getService(RemoteDebugManager.class)).getPagePathByWebViewId(i);
        if (str != null && str.length() != 0) {
            this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugAppData.parseWebviewAppDataChangeInNormalMode.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    JSONArray jSONArray;
                    JSONObject jSONObjectOptJSONObject;
                    char c = 1;
                    char c2 = 0;
                    try {
                        if (new JSONTokener(str).nextValue() instanceof JSONObject) {
                            jSONArray = new JSONObject(str).optJSONArray("params");
                            if (jSONArray == null) {
                                return;
                            }
                        } else {
                            jSONArray = new JSONArray(str);
                        }
                        int length = jSONArray.length();
                        for (int i2 = 0; i2 < length; i2++) {
                            JSONArray jSONArrayOptJSONArray = jSONArray.optJSONArray(i2);
                            if (jSONArrayOptJSONArray != null) {
                                int length2 = jSONArrayOptJSONArray.length();
                                int i3 = 0;
                                while (i3 < length2) {
                                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i3);
                                    if (jSONObjectOptJSONObject2 != null) {
                                        String strOptString = jSONObjectOptJSONObject2.optString("method");
                                        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("params");
                                        if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("data")) != null && Intrinsics.areEqual(strOptString, "appDataChange")) {
                                            Object[] objArr = new Object[3];
                                            objArr[c2] = "parseWebviewAppDataChangeInNormalMode";
                                            objArr[c] = jSONObjectOptJSONObject;
                                            objArr[2] = pagePathByWebViewId;
                                            BdpLogger.i("RemoteDebugAppData", objArr);
                                            SparseArray mAppDataMap = this.getMAppDataMap();
                                            int i4 = i;
                                            mAppDataMap.put(i4, new AppData(i4, jSONObjectOptJSONObject, pagePathByWebViewId));
                                            this.sendRenderViewDataToIde(i);
                                        }
                                    }
                                    i3++;
                                    c = 1;
                                    c2 = 0;
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.deb.rem.RemoteDebugAppData$parseWebviewAppDataChangeInNormalMode$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("RemoteDebugAppData", "parseWebviewAppDataChangeInNormalMode", e);
                    }
                }
            });
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public void interceptWebviewPublishData(int i, String str, String str2) {
        if (str == null) {
            return;
        }
        switch (str.hashCode()) {
            case -930405355:
                if (str.equals("__batch_event__")) {
                    parseWebviewAppDataChangeInNormalMode(i, str2);
                    break;
                }
                break;
            case -778629697:
                if (str.equals("custom_event_INIT_DATA_READY_VTREE")) {
                    parseAppRouteAppDataInDoubleTreeMode(i, str2);
                    break;
                }
                break;
            case -466091985:
                if (str.equals("custom_event_invokeWebviewMethod")) {
                    parseWebviewAppDataChangeInDoubleTreeMode(i, str2);
                    break;
                }
                break;
            case 1583937866:
                if (str.equals("custom_event_INIT_DATA_READY")) {
                    parseAppRouteAppDataInNormalMode(i, str2);
                    break;
                }
                break;
        }
    }
}
