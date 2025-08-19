package com.ss.android.ugc.aweme.bullet.bridge.framework;

import X.AbstractC1506330pC0;
import X.InterfaceC1215940hdd;
import X.InterfaceC537170KvI;
import android.R;
import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.fe.method.feeds.FeedsFEBridgeModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class LoadFeedsMethod extends AbstractC1506330pC0 implements InterfaceC1215940hdd {
    public final String a;
    public String b;
    public final Lazy c;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        Activity activity;
        super.release();
        ((FeedsFEBridgeModel) this.c.getValue()).c.dispose();
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            activity.findViewById(R.id.content).setTag(com.ss.android.ugc.aweme.R.id.b___res_0x7f0a1345, null);
        }
    }

    @Override // X.InterfaceC1215940hdd
    public final void LIZ(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        sendEvent("notification", params);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadFeedsMethod(ContextProviderFactory contextProviderFactory) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "loadFeeds";
        this.b = "";
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 24));
        Object context = getContext();
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        boolean z;
        Activity activity;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        int i = 1;
        boolean z2 = false;
        if (params.has("base_url") && params.has("react_id") && params.has("page") && params.has("size") && !params.optBoolean("clear", false)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String strOptString = params.optString("react_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            this.b = strOptString;
            String strOptString2 = params.optString("base_url");
            int iOptInt = params.optInt("page");
            int iOptInt2 = params.optInt("size");
            FeedsFEBridgeModel feedsFEBridgeModel = (FeedsFEBridgeModel) this.c.getValue();
            Intrinsics.checkNotNull(strOptString2);
            feedsFEBridgeModel.LJIIJJI(iOptInt, iOptInt2, strOptString2);
            z2 = true;
        }
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            activity.findViewById(R.id.content).setTag(com.ss.android.ugc.aweme.R.id.b___res_0x7f0a1345, this.c.getValue());
        }
        JSONObject jSONObject = new JSONObject();
        if (!z2) {
            i = -1;
        }
        jSONObject.put("code", i);
        iReturn.onRawSuccess(jSONObject);
    }
}
