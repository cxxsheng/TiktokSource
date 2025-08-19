package com.tt.miniapp.debug.remote;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.storage.Storage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class RemoteDebugStorage {
    public final String TAG;
    public final BdpAppContext appContext;
    public final String appId;
    public final Looper looper;
    public final Handler mHandler;
    public final Lazy storageId$delegate;

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final Looper getLooper() {
        return this.looper;
    }

    public void clearStorage() {
        Storage.getStorage(this.appId).clear();
    }

    public final JSONObject getStorageId() {
        return (JSONObject) this.storageId$delegate.getValue();
    }

    public JSONArray getStorageKeys() {
        return Storage.getStorage(this.appId).getKeys();
    }

    public String getStorageValue(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return Storage.getStorage(this.appId).getValue(key);
    }

    public final void notifyClearStorageToIde(boolean z) {
        if (!z) {
            return;
        }
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugStorage.notifyClearStorageToIde.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                RemoteDebugStorage remoteDebugStorage = RemoteDebugStorage.this;
                jSONObject.put("method", "DOMStorage.domStorageItemsCleared");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("storageId", remoteDebugStorage.getStorageId());
                jSONObject.put("params", jSONObject2);
                ((RemoteDebugManager) RemoteDebugStorage.this.getAppContext().getService(RemoteDebugManager.class)).sendToWebViewDevTool(jSONObject);
            }
        });
    }

    public void removeStorageItem(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Storage.getStorage(this.appId).remove(key);
    }

    public final void clearDOMStorage(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        final int iOptInt = data.optInt("id");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugStorage.clearDOMStorage.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                RemoteDebugStorage.this.clearStorage();
                RemoteDebugStorage.sendCommonResult$default(RemoteDebugStorage.this, iOptInt, null, 2, null);
            }
        });
    }

    public final void disable(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        final int iOptInt = data.optInt("id");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugStorage.disable.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                RemoteDebugStorage.sendCommonResult$default(RemoteDebugStorage.this, iOptInt, null, 2, null);
            }
        });
    }

    public final void enable(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        final int iOptInt = data.optInt("id");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugStorage.enable.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                RemoteDebugStorage.sendCommonResult$default(RemoteDebugStorage.this, iOptInt, null, 2, null);
            }
        });
    }

    public final void getDomStorageItem(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        final int iOptInt = data.optInt("id");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugStorage.getDomStorageItem.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONArray jSONArray = new JSONArray();
                JSONArray storageKeys = RemoteDebugStorage.this.getStorageKeys();
                if (storageKeys != null) {
                    RemoteDebugStorage remoteDebugStorage = RemoteDebugStorage.this;
                    int length = storageKeys.length();
                    for (int i = 0; i < length; i++) {
                        String key = JSONArrayProtectorUtils.getString(storageKeys, i);
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(key);
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        jSONArray2.put(remoteDebugStorage.getStorageValue(key));
                        jSONArray.put(jSONArray2);
                    }
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("entries", jSONArray);
                RemoteDebugStorage.this.sendCommonResult(iOptInt, jSONObject);
            }
        });
    }

    public final void removeDomStorageItem(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        final int iOptInt = data.optInt("id");
        final JSONObject jSONObjectOptJSONObject = data.optJSONObject("params");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugStorage.removeDomStorageItem.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String strOptString;
                JSONObject jSONObject = jSONObjectOptJSONObject;
                if (jSONObject != null && (strOptString = jSONObject.optString("key")) != null) {
                    this.removeStorageItem(strOptString);
                    RemoteDebugStorage.sendCommonResult$default(this, iOptInt, null, 2, null);
                }
            }
        });
    }

    public final void setDOMStorageItem(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        final int iOptInt = data.optInt("id");
        final JSONObject jSONObjectOptJSONObject = data.optJSONObject("params");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugStorage.setDOMStorageItem.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String strOptString;
                String strOptString2;
                JSONObject jSONObject = jSONObjectOptJSONObject;
                if (jSONObject == null || (strOptString = jSONObject.optString("key")) == null || (strOptString2 = jSONObjectOptJSONObject.optString("value")) == null) {
                    return;
                }
                this.setStorageItem(strOptString, strOptString2, "String");
                RemoteDebugStorage.sendCommonResult$default(this, iOptInt, null, 2, null);
            }
        });
    }

    public final void notifyRemoveStorageToIde(final String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!z) {
            return;
        }
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugStorage.notifyRemoveStorageToIde.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                String str = key;
                RemoteDebugStorage remoteDebugStorage = RemoteDebugStorage.this;
                jSONObject.put("method", "DOMStorage.domStorageItemRemoved");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("key", str);
                jSONObject2.put("storageId", remoteDebugStorage.getStorageId());
                jSONObject.put("params", jSONObject2);
                ((RemoteDebugManager) RemoteDebugStorage.this.getAppContext().getService(RemoteDebugManager.class)).sendToWebViewDevTool(jSONObject);
            }
        });
    }

    public final void sendCommonResult(int i, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("id", i);
        jSONObject2.put("result", jSONObject);
        ((RemoteDebugManager) this.appContext.getService(RemoteDebugManager.class)).sendToWebViewDevTool(jSONObject2);
    }

    public RemoteDebugStorage(BdpAppContext appContext, Looper looper) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.appContext = appContext;
        this.looper = looper;
        this.TAG = "RemoteDebugStorage";
        TransmitHandler transmitHandler = new TransmitHandler(looper);
        QmiHandler.setName2(transmitHandler, "RemoteDebugStorage_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.appId = appContext.getAppInfo().getAppId();
        this.storageId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 560));
    }

    public void setStorageItem(String key, String value, String dataType) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Storage.getStorage(this.appId).setValue(key, value, dataType);
    }

    public final void notifyUpdateStorageToIde(final String key, final String str, final String value, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!z) {
            return;
        }
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugStorage.notifyUpdateStorageToIde.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObject;
                if (str == null) {
                    jSONObject = new JSONObject();
                    String str2 = key;
                    RemoteDebugStorage remoteDebugStorage = this;
                    String str3 = value;
                    jSONObject.put("method", "DOMStorage.domStorageItemAdded");
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("key", str2);
                    jSONObject2.put("storageId", remoteDebugStorage.getStorageId());
                    jSONObject2.put("newValue", str3);
                    jSONObject.put("params", jSONObject2);
                } else {
                    jSONObject = new JSONObject();
                    String str4 = key;
                    RemoteDebugStorage remoteDebugStorage2 = this;
                    String str5 = str;
                    String str6 = value;
                    jSONObject.put("method", "DOMStorage.domStorageItemUpdated");
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("key", str4);
                    jSONObject3.put("storageId", remoteDebugStorage2.getStorageId());
                    jSONObject3.put("oldValue", str5);
                    jSONObject3.put("newValue", str6);
                    jSONObject.put("params", jSONObject3);
                }
                ((RemoteDebugManager) this.getAppContext().getService(RemoteDebugManager.class)).sendToWebViewDevTool(jSONObject);
            }
        });
    }

    public static /* synthetic */ void sendCommonResult$default(RemoteDebugStorage remoteDebugStorage, int i, JSONObject jSONObject, int i2, Object obj) throws JSONException {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                jSONObject = new JSONObject();
            }
            remoteDebugStorage.sendCommonResult(i, jSONObject);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendCommonResult");
    }
}
