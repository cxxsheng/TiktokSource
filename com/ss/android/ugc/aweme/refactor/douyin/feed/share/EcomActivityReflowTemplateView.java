package com.ss.android.ugc.aweme.refactor.douyin.feed.share;

import X.C0XNL;
import X.C1322180kOz;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class EcomActivityReflowTemplateView extends BulletContainerView implements JsEventSubscriber {
    public Function1<? super String, Unit> a;
    public Function1<? super String, Unit> b;
    public Function1<? super Boolean, Unit> c;
    public Function1<? super String, Unit> d;
    public final Lazy e;

    public final Function1<String, Unit> getDialogCloseCallBack() {
        return this.a;
    }

    public final Function1<String, Unit> getDialogJumpToTargetCallBack() {
        return this.b;
    }

    public final Function1<String, Unit> getGoToReportCallBack() {
        return this.d;
    }

    public final Function1<Boolean, Unit> getLynxUrlLoadCallBack() {
        return this.c;
    }

    private final C1322180kOz getBulletLifeDelegate() {
        return (C1322180kOz) this.e.getValue();
    }

    public final void setDialogCloseCallBack(Function1<? super String, Unit> function1) {
        this.a = function1;
    }

    public final void setDialogJumpToTargetCallBack(Function1<? super String, Unit> function1) {
        this.b = function1;
    }

    public final void setGoToReportCallBack(Function1<? super String, Unit> function1) {
        this.d = function1;
    }

    public final void setLynxUrlLoadCallBack(Function1<? super Boolean, Unit> function1) {
        this.c = function1;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.dou.f.sha.EcomActivityReflowTemplateView", "com_ss_android_ugc_aweme_refactor_douyin_feed_share_EcomActivityReflowTemplateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        Function1<? super String, Unit> function1;
        String strOptStringOrNull;
        Function1<? super String, Unit> function12;
        String strOptStringOrNull2;
        Function1<? super String, Unit> function13;
        String strOptStringOrNull3;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        String eventName = jsEvent.getEventName();
        int iHashCode = eventName.hashCode();
        if (iHashCode != -1606762520) {
            if (iHashCode != -1129869138) {
                if (iHashCode == 417404420 && eventName.equals("ecomActivityReflowDialogClose") && (function13 = this.a) != null) {
                    XReadableMap params = jsEvent.getParams();
                    String str = "close_button";
                    if (params != null && (strOptStringOrNull3 = XCollectionsKt.optStringOrNull(params, "click_from", "close_button")) != null) {
                        str = strOptStringOrNull3;
                    }
                    function13.invoke(str);
                    return;
                }
                return;
            }
            if (!eventName.equals("ecomActivityReflowDialogJumpToTarget") || (function12 = this.b) == null) {
                return;
            }
            XReadableMap params2 = jsEvent.getParams();
            String str2 = "go_to_button";
            if (params2 != null && (strOptStringOrNull2 = XCollectionsKt.optStringOrNull(params2, "click_from", "go_to_button")) != null) {
                str2 = strOptStringOrNull2;
            }
            function12.invoke(str2);
            return;
        }
        if (!eventName.equals("ecomActivityReflowDialogClickReport") || (function1 = this.d) == null) {
            return;
        }
        XReadableMap params3 = jsEvent.getParams();
        String str3 = "report";
        if (params3 != null && (strOptStringOrNull = XCollectionsKt.optStringOrNull(params3, "click_from", "report")) != null) {
            str3 = strOptStringOrNull;
        }
        function1.invoke(str3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EcomActivityReflowTemplateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJJ(String lynxUrl, String dialogJsonStr) {
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        Intrinsics.checkNotNullParameter(dialogJsonStr, "dialogJsonStr");
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.registerHolder(LynxInitDataWrapper.class, LynxInitDataWrapper.Companion.fromString(dialogJsonStr));
        Uri uri = Uri.parse(lynxUrl);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        loadUri(uri, null, contextProviderFactory, getBulletLifeDelegate());
        EventCenter.registerJsEventSubscriber("ecomActivityReflowDialogClickReport", this);
        EventCenter.registerJsEventSubscriber("ecomActivityReflowDialogJumpToTarget", this);
        EventCenter.registerJsEventSubscriber("ecomActivityReflowDialogClose", this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcomActivityReflowTemplateView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 613));
    }
}
