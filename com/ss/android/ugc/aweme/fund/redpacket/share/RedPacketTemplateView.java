package com.ss.android.ugc.aweme.fund.redpacket.share;

import X.C0KK5;
import X.C0XNL;
import X.C1215620hd7;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class RedPacketTemplateView extends BulletContainerView implements JsEventSubscriber {
    public Function0<Unit> a;
    public boolean b;
    public final Lazy c;
    public Function0<Unit> d;

    public final Function0<Unit> getCloseCallBack() {
        return this.d;
    }

    public final ViewGroup getSelectView() {
        if (this.b) {
            return this;
        }
        return null;
    }

    private final C1215620hd7 getBulletLifeDelegate() {
        return (C1215620hd7) this.c.getValue();
    }

    public final void setCloseCallBack(Function0<Unit> function0) {
        this.d = function0;
    }

    public /* synthetic */ RedPacketTemplateView(Context context) {
        this(context, null, 0);
    }

    public final void LJJ(C0KK5 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        String str = params.LIZIZ;
        String strLIZLLL = JsonParseUtils.LIZLLL(params);
        LynxInitDataWrapper.Companion companion = LynxInitDataWrapper.Companion;
        strLIZLLL.toString();
        contextProviderFactory.registerHolder(LynxInitDataWrapper.class, companion.fromString(strLIZLLL));
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        loadUri(uri, null, contextProviderFactory, getBulletLifeDelegate());
        EventCenter.registerJsEventSubscriber("redPacketTemplateUpdate", this);
        EventCenter.registerJsEventSubscriber("redPacketTemplateFinish", this);
        EventCenter.registerJsEventSubscriber("redPacketTemplateClose", this);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.sha.RedPacketTemplateView", "com_ss_android_ugc_aweme_fund_redpacket_share_RedPacketTemplateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        String eventName = jsEvent.getEventName();
        int iHashCode = eventName.hashCode();
        if (iHashCode != -2068719195) {
            if (iHashCode != 377292422) {
                if (iHashCode == 812888764) {
                    eventName.equals("redPacketTemplateUpdate");
                    return;
                }
                return;
            } else {
                if (!eventName.equals("redPacketTemplateFinish")) {
                    return;
                }
                if (this.b) {
                    EventCenter.unregisterJsEventSubscriber("redPacketTemplateFinish", this);
                    return;
                }
                this.b = true;
                Function0<Unit> function02 = this.a;
                if (function02 == null) {
                    return;
                }
                function02.invoke();
                return;
            }
        }
        if (!eventName.equals("redPacketTemplateClose") || (function0 = this.d) == null) {
            return;
        }
        function0.invoke();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketTemplateView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = true;
        this.c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS857S0100000_26(this, 298));
    }
}
