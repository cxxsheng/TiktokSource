package com.ss.android.ugc.aweme.poi.couponshare;

import X.C0XNL;
import X.C0Z1Z;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class LifeServiceShareTemplateView extends BulletContainerView implements JsEventSubscriber {
    public SharePackage a;
    public final Lazy b;

    private final C0Z1Z getBulletLifeDelegate() {
        return (C0Z1Z) this.b.getValue();
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.cou10.lif8", "com_ss_android_ugc_aweme_poi_couponshare_LifeServiceShareTemplateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        SharePackage sharePackage;
        Map<String, Object> mapEmptyMap;
        Map map;
        Object jSONString;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        if (Intrinsics.areEqual(jsEvent.getEventName(), "update_share_panel_log_params")) {
            XReadableMap params = jsEvent.getParams();
            String string = null;
            if (params != null) {
                string = params.getString("containerID");
            }
            if (Intrinsics.areEqual(string, getSessionId()) && (sharePackage = this.a) != null) {
                XReadableMap params2 = jsEvent.getParams();
                if (params2 == null || (mapEmptyMap = params2.toMap()) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                try {
                    String string2 = sharePackage.getExtras().getString("extra_data");
                    if (string2 == null) {
                        string2 = "{}";
                    }
                    JSONObject jSONObject = new JSONObject(string2);
                    JSONObject jSONObject2 = new JSONObject(jSONObject.optString("log_params", "{}"));
                    Object obj = mapEmptyMap.get("log_params");
                    if ((obj instanceof Map) && (map = (Map) obj) != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            if (entry.getValue() instanceof String) {
                                jSONString = entry.getValue();
                            } else {
                                jSONString = FormatExtensionKtKt.toJSONString(entry.getValue());
                            }
                            jSONObject2.put((String) entry.getKey(), jSONString);
                        }
                    }
                    jSONObject.put("log_params", jSONObject2);
                    sharePackage.getExtras().putString("extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.cou10.lif8", "merlp", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }

    public final void LJJ(SharePackage sharePackage, String params) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.a = sharePackage;
        JSONObject jSONObject = new JSONObject(params);
        String strOptString = jSONObject.optString("template_url");
        String strOptString2 = jSONObject.optString("raw_data");
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        Intrinsics.checkNotNull(strOptString);
        if (strOptString.length() != 0) {
            List<Pair> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            if (!listEmptyList.isEmpty()) {
                Uri.Builder builderBuildUpon = Uri.parse(strOptString).buildUpon();
                for (Pair pair : listEmptyList) {
                    builderBuildUpon.appendQueryParameter((String) pair.getFirst(), (String) pair.getSecond());
                }
                strOptString = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(strOptString, "toString(...)");
            }
            Intrinsics.checkNotNull(strOptString2);
            try {
                String string = sharePackage.getExtras().getString("extra_data");
                if (string == null) {
                    string = "{}";
                }
                objCreateFailure = new JSONObject(string);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.cou10.lif8", "gexd", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = new JSONObject();
            }
            JSONObject jSONObject2 = (JSONObject) objCreateFailure;
            try {
                Result.m1866constructorimpl(jSONObject2.put("raw_data", strOptString2));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.cou10.lif8", "dealyind", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
            LynxInitDataWrapper.Companion companion = LynxInitDataWrapper.Companion;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            contextProviderFactory.registerHolder(LynxInitDataWrapper.class, companion.fromString(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
            Uri uri = Uri.parse(strOptString);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            loadUri(uri, null, contextProviderFactory, getBulletLifeDelegate());
        }
        EventCenter.registerJsEventSubscriber("update_share_panel_log_params", this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeServiceShareTemplateView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS852S0100000_21(this, 806));
    }
}
