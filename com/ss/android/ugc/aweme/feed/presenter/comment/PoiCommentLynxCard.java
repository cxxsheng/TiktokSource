package com.ss.android.ugc.aweme.feed.presenter.comment;

import X.C0XNL;
import X.C161C;
import X.C161D;
import X.C161E;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateCardClientConfig;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PoiCommentLynxCard extends BulletContainerView implements JsEventSubscriber {
    public C161D a;
    public IKitViewService b;
    public final Lazy c;

    public final C161D getCardListener() {
        return this.a;
    }

    private final C161E getBulletLifeDelegate() {
        return (C161E) this.c.getValue();
    }

    public final void setCardListener(C161D c161d) {
        this.a = c161d;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre.com4.poi181", "com_ss_android_ugc_aweme_feed_presenter_comment_PoiCommentLynxCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        String string;
        C161D c161d;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        XReadableMap params = jsEvent.getParams();
        if (params != null) {
            string = params.getString("containerID");
        } else {
            string = null;
        }
        if (!Intrinsics.areEqual(string, getSessionId())) {
            return;
        }
        C161D c161d2 = this.a;
        if (c161d2 != null) {
            c161d2.onEventReceived(jsEvent.getEventName());
        }
        String eventName = jsEvent.getEventName();
        if (Intrinsics.areEqual(eventName, "comment_card_ready")) {
            C161D c161d3 = this.a;
            if (c161d3 != null) {
                c161d3.LIZJ();
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(eventName, "close_comment_card") || (c161d = this.a) == null) {
            return;
        }
        c161d.onCloseClick();
    }

    public final void LJJ(C161C data) {
        String templateUrl;
        boolean z;
        Intrinsics.checkNotNullParameter(data, "data");
        PoiTagRateCardClientConfig clientConfig = data.LIZ.getClientConfig();
        if (clientConfig != null && (templateUrl = clientConfig.getTemplateUrl()) != null) {
            if (templateUrl.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                C161D c161d = this.a;
                if (c161d != null) {
                    c161d.LIZ(null, 0, "uri is null");
                }
            } else {
                ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("origin_data", FormatExtensionKtKt.toJSONString(data.LIZ));
                    jSONObject.put("log_params", new JSONObject(data.LIZIZ));
                    Result.m1866constructorimpl(jSONObject.put("schema_extra_query", FormatExtensionKtKt.toJSONObject(data.LIZJ)));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pre.com4.poi181", "dealyind", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                LynxInitDataWrapper.Companion companion = LynxInitDataWrapper.Companion;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                contextProviderFactory.registerHolder(LynxInitDataWrapper.class, companion.fromString(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                C161D c161d2 = this.a;
                if (c161d2 != null) {
                    c161d2.LIZIZ();
                }
                Uri uri = Uri.parse(templateUrl);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                loadUri(uri, null, contextProviderFactory, getBulletLifeDelegate());
            }
        }
        EventCenter.registerJsEventSubscriber("comment_card_ready", this);
        EventCenter.registerJsEventSubscriber("close_comment_card", this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PoiCommentLynxCard(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiCommentLynxCard(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS873S0100000_42(this, 201));
    }
}
