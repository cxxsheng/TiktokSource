package com.bytedance.android.monitorV2.jsworker;

import X.C1522630pcI;
import android.content.Context;
import android.view.View;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.vmsdk.jsbridge.JSMethod;
import com.bytedance.vmsdk.jsbridge.JSModule;
import com.bytedance.vmsdk.jsbridge.utils.Callback;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import com.lynx.tasm.LynxView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class JsWorkerModule extends JSModule {
    public static final C1522630pcI Companion = new Object() { // from class: X.0pcI
    };
    public final Queue<JSONObject> mPendingEvents;
    public WeakReference<View> mViewRef;

    public final synchronized void fireAllEvents() {
        while (!this.mPendingEvents.isEmpty()) {
            reportInternally(this.mPendingEvents.poll());
        }
    }

    public final void onAttachView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mViewRef = new WeakReference<>(view);
        fireAllEvents();
    }

    private final void reportInternally(JSONObject jSONObject) {
        View view;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("eventName", "");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("metrics");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("category");
            int iOptInt = jSONObject.optInt("level", -1);
            String strOptString2 = jSONObject.optString("bid", "");
            if (!Intrinsics.areEqual(strOptString, "")) {
                CustomInfo.Builder builder = new CustomInfo.Builder(strOptString);
                if (jSONObjectOptJSONObject != null) {
                    builder.setMetric(jSONObjectOptJSONObject);
                }
                if (jSONObjectOptJSONObject2 != null) {
                    builder.setMetric(jSONObjectOptJSONObject2);
                }
                if (iOptInt != -1) {
                    builder.setSample(iOptInt);
                }
                if (!Intrinsics.areEqual(strOptString2, "")) {
                    builder.setBid(strOptString2);
                }
                WeakReference<View> weakReference = this.mViewRef;
                if (weakReference != null && (view = weakReference.get()) != null) {
                    if (view instanceof LynxView) {
                        LynxViewMonitor instance = LynxViewMonitor.Companion.getINSTANCE();
                        CustomInfo customInfoBuild = builder.build();
                        Intrinsics.checkNotNullExpressionValue(customInfoBuild, "customInfo.build()");
                        instance.getClass();
                        LynxViewMonitor.LIZLLL((LynxView) view, customInfoBuild);
                        return;
                    }
                    return;
                }
                HybridMultiMonitor.getInstance().customReport(builder.build());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsWorkerModule(Context ctx, Object obj) {
        super(ctx, obj);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.mPendingEvents = new LinkedList();
    }

    private final JavaOnlyMap callbackResponse(int i, String str) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putInt("errorCode", i);
        javaOnlyMap.putString("errorMessage", str);
        return javaOnlyMap;
    }

    @JSMethod
    public final void customReport(ReadableMap readableMap, Callback callback) {
        HashMap<String, Object> hashMap;
        if (readableMap != null) {
            hashMap = readableMap.toHashMap();
        } else {
            hashMap = null;
        }
        if (hashMap != null) {
            JSONObject jSONObject = new JSONObject(hashMap);
            if (this.mViewRef != null) {
                reportInternally(jSONObject);
            } else {
                this.mPendingEvents.add(jSONObject);
            }
            if (callback != null) {
                callback.invoke(callbackResponse(0, "success"));
                return;
            }
            return;
        }
        if (callback == null) {
            return;
        }
        callback.invoke(callbackResponse(-1, "bad parameters"));
    }
}
