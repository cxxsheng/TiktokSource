package com.ss.android.ugc.aweme.fe.method;

import X.InterfaceC1215940hdd;
import android.R;
import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.fe.method.feeds.FeedsFEBridgeModel;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class LoadFeedsMethod extends BaseCommonJavaMethod implements InterfaceC1215940hdd {
    public final Lazy a;
    public String b;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        ((FeedsFEBridgeModel) this.a.getValue()).c.dispose();
        Activity activity = (Activity) getActContext();
        if (activity != null) {
            activity.findViewById(R.id.content).setTag(com.ss.android.ugc.aweme.R.id.b___res_0x7f0a1345, null);
        }
    }

    @Override // X.InterfaceC1215940hdd
    public final void LIZ(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        sendEvent("notification", params, 3);
    }

    public LoadFeedsMethod(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 250));
        this.b = "";
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final BaseCommonJavaMethod attach(WeakReference<Context> contextRef) {
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
        Object obj = (Context) contextRef.get();
        if (obj instanceof LifecycleOwner) {
            ((LifecycleOwner) obj).getLifecycle().addObserver(this);
        }
        super.attach(contextRef);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
        int i = 1;
        boolean z = false;
        if (jSONObject != null && jSONObject.has("base_url") && jSONObject.has("react_id") && jSONObject.has("page") && jSONObject.has("size") && !jSONObject.optBoolean("clear", false)) {
            String strOptString = jSONObject.optString("react_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            this.b = strOptString;
            String strOptString2 = jSONObject.optString("base_url");
            int iOptInt = jSONObject.optInt("page");
            int iOptInt2 = jSONObject.optInt("size");
            FeedsFEBridgeModel feedsFEBridgeModel = (FeedsFEBridgeModel) this.a.getValue();
            Intrinsics.checkNotNull(strOptString2);
            feedsFEBridgeModel.LJIIJJI(iOptInt, iOptInt2, strOptString2);
            z = true;
        }
        Activity activity = (Activity) getActContext();
        if (activity != null) {
            activity.findViewById(R.id.content).setTag(com.ss.android.ugc.aweme.R.id.b___res_0x7f0a1345, this.a.getValue());
        }
        if (iReturn != null) {
            JSONObject jSONObject2 = new JSONObject();
            if (!z) {
                i = -1;
            }
            jSONObject2.put("code", i);
            iReturn.onRawSuccess(jSONObject2);
        }
    }
}
