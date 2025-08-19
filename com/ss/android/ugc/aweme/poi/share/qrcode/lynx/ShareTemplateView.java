package com.ss.android.ugc.aweme.poi.share.qrcode.lynx;

import X.C0XNL;
import X.C1017430cTS;
import X.C1017620cTl;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class ShareTemplateView extends BulletContainerView implements JsEventSubscriber {
    public static final /* synthetic */ int g = 0;
    public Function0<Unit> a;
    public boolean b;
    public final String c;
    public final String d;
    public final Lazy e;
    public Function0<Unit> f;

    public final String getBgUrl() {
        return this.d;
    }

    public final Function0<Unit> getCloseCallBack() {
        return this.f;
    }

    public final String getTemplateId() {
        return this.c;
    }

    private final C1017430cTS getBulletLifeDelegate() {
        return (C1017430cTS) this.e.getValue();
    }

    public final ViewGroup getSelectView() {
        View viewRealView;
        View viewFindViewByIdSelector;
        LynxView lynxView;
        if (!this.b) {
            return null;
        }
        IKitViewService kitView = getKitView();
        if (kitView != null) {
            viewRealView = kitView.realView();
        } else {
            viewRealView = null;
        }
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
            viewFindViewByIdSelector = lynxView.findViewByIdSelector("poi-qr-code");
        } else {
            viewFindViewByIdSelector = null;
        }
        if (!(viewFindViewByIdSelector instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) viewFindViewByIdSelector;
    }

    public final void setCloseCallBack(Function0<Unit> function0) {
        this.f = function0;
    }

    public /* synthetic */ ShareTemplateView(Context context) {
        this(context, null, 0);
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        String eventName = jsEvent.getEventName();
        if (Intrinsics.areEqual(eventName, "qrcodeRenderFinish")) {
            if (this.b) {
                EventCenter.unregisterJsEventSubscriber("qrcodeRenderFinish", this);
                return;
            }
            this.b = true;
            Function0<Unit> function02 = this.a;
            if (function02 != null) {
                function02.invoke();
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(eventName, "qrcodeRenderClose") && (function0 = this.f) != null) {
            function0.invoke();
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sha.qr.ly.ShareTemplateView", "com_ss_android_ugc_aweme_poi_share_qrcode_lynx_ShareTemplateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJI(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("qrcode_url", str);
            }
            Result.m1866constructorimpl(jSONObject.put("qrcode_base64", str2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.sha.qr.ly.ShareTemplateView", "updateCode", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        IKitViewService kitView = getKitView();
        if (kitView != null) {
            kitView.sendEvent("updateQRcode", jSONObject);
        }
    }

    public final void LJJ(C1017620cTl params, String data) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(data, "data");
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        if (params.LIZJ.length() != 0) {
            String string = params.LIZJ;
            List<Pair> entries = CollectionsKt__CollectionsKt.emptyList();
            Intrinsics.checkNotNullParameter(string, "<this>");
            Intrinsics.checkNotNullParameter(entries, "entries");
            if (!entries.isEmpty()) {
                Uri.Builder builderBuildUpon = Uri.parse(string).buildUpon();
                for (Pair pair : entries) {
                    builderBuildUpon.appendQueryParameter((String) pair.getFirst(), (String) pair.getSecond());
                }
                string = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            String str = params.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str, "<get-poiInfo>(...)");
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("poi_info", str), TuplesKt.to("content_height", Integer.valueOf(params.LIZLLL)));
            LynxInitDataWrapper.Companion.getClass();
            contextProviderFactory.registerHolder(LynxInitDataWrapper.class, LynxInitDataWrapper.Companion.LIZ(mapMutableMapOf));
            Uri uri = Uri.parse(string);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            loadUri(uri, null, contextProviderFactory, getBulletLifeDelegate());
        }
        EventCenter.registerJsEventSubscriber("qrcodeRenderFinish", this);
        EventCenter.registerJsEventSubscriber("qrcodeRenderClose", this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareTemplateView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = "";
        this.d = "";
        this.e = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS854S0100000_23(this, 430));
    }
}
