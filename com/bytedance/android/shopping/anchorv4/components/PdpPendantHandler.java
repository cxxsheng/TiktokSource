package com.bytedance.android.shopping.anchorv4.components;

import X.C327200ClP;
import X.C327270ClW;
import X.C336990D2w;
import X.C357840Dtj;
import X.C922303cI;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.toolbox.utils.ScreenCompat;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class PdpPendantHandler implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int f = 0;
    public final AnchorV4VM a;
    public final Context b;
    public final View c;
    public String d;
    public final C327270ClW e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        C327200ClP.LIZ("onDestroy clear subscriber");
        ECLiveHybridUtil.unregisterJsEventSubscriber("IESLiveKit_ecom_pendant_close_event", this.e);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause containerId=");
        sb.append(this.d);
        C327200ClP.LIZ(StringBuilderCache.release(sb));
        String str = this.d;
        if (str != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 1);
            jSONObject.put("containerID", str);
            ECLiveHybridUtil.enqueueEvent("ecom.task.banner.timing", jSONObject);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume containerId=");
        sb.append(this.d);
        C327200ClP.LIZ(StringBuilderCache.release(sb));
        String str = this.d;
        if (str != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 0);
            jSONObject.put("containerID", str);
            ECLiveHybridUtil.enqueueEvent("ecom.task.banner.timing", jSONObject);
        }
    }

    public final void LIZ(JSONObject params) throws JSONException {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Lifecycle lifecycle;
        double screenWidth2Dp;
        Intrinsics.checkNotNullParameter(params, "params");
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("frame");
        if (jSONObjectOptJSONObject != null) {
            boolean zAreEqual = Intrinsics.areEqual(jSONObjectOptJSONObject.optString("gravity", "right"), "right");
            double dOptDouble = jSONObjectOptJSONObject.optDouble("width", 86.0d);
            double dOptDouble2 = jSONObjectOptJSONObject.optDouble("height", 86.0d);
            int iLIZ = C922303cI.LIZ(Integer.valueOf(ScreenCompat.LIZIZ(this.b))) + 106;
            if (zAreEqual) {
                screenWidth2Dp = ScreenUtils.getScreenWidth2Dp() - dOptDouble;
            } else {
                screenWidth2Dp = 0.0d;
            }
            jSONObjectOptJSONObject.put("x", screenWidth2Dp);
            jSONObjectOptJSONObject.put("y", (ScreenUtils.getScreenHeight2Dp() - iLIZ) - dOptDouble2);
        }
        C336990D2w.LIZ(this.b, params, new ALambdaS944S0100000_7(this, 26));
        ECLiveHybridUtil.registerJsEventSubscriber("IESLiveKit_ecom_pendant_close_event", this.e);
        LifecycleOwner lifecycleOwner = this.a.C2;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        View view = this.c;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) == null) {
                marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
            }
            marginLayoutParams.bottomMargin = C357840Dtj.LIZIZ(196);
            marginLayoutParams.rightMargin = C357840Dtj.LIZIZ(23);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0ClW] */
    public PdpPendantHandler(AnchorV4VM anchorV4VM, FragmentActivity context, View view) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = anchorV4VM;
        this.b = context;
        this.c = view;
        this.e = new IECJsEventSubscriber() { // from class: X.0ClW
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                InterfaceC327280ClX interfaceC327280ClX;
                Intrinsics.checkNotNullParameter(params, "params");
                String strOptString = params.optString("containerID");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive close event, id=");
                sb.append(strOptString);
                sb.append(" cachedId=");
                sb.append(this.LIZ.d);
                C327200ClP.LIZ(StringBuilderCache.release(sb));
                if (Intrinsics.areEqual(strOptString, this.LIZ.d) && (interfaceC327280ClX = this.LIZ.a.l) != null) {
                    interfaceC327280ClX.closeAnchorV4(false, false);
                }
            }
        };
    }
}
