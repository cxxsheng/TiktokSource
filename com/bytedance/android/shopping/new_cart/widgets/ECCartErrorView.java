package com.bytedance.android.shopping.new_cart.widgets;

import X.C0XNL;
import X.C360400Dxr;
import X.InterfaceC360340Dxl;
import X.RunnableC360290Dxg;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.new_cart.widgets.nest.CartLinkedScrollViewV2;
import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xbridge.base.utils.StatusBarUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECCartErrorView extends ConstraintLayout implements View.OnClickListener {
    public final TransmitHandler a;
    public InterfaceC360340Dxl b;
    public View c;
    public CartLinkedScrollViewV2 d;
    public final View e;
    public final View f;

    public final void setCallback(InterfaceC360340Dxl callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.b = callback;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            D1(this, view);
        } else {
            OperateMonitor.onClick(view, ECCartErrorView.class.getName());
            D1(this, view);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.wid.ECCartErrorView", "com_bytedance_android_shopping_new_cart_widgets_ECCartErrorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECCartErrorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void D1(ECCartErrorView eCCartErrorView, View v) {
        InterfaceC360340Dxl interfaceC360340Dxl;
        eCCartErrorView.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        if (id == R.id.iv_back) {
            InterfaceC360340Dxl interfaceC360340Dxl2 = eCCartErrorView.b;
            if (interfaceC360340Dxl2 != null) {
                interfaceC360340Dxl2.onBack();
            }
        } else if (id == R.id.x73) {
            InterfaceC360340Dxl interfaceC360340Dxl3 = eCCartErrorView.b;
            if (interfaceC360340Dxl3 != null) {
                interfaceC360340Dxl3.LIZ();
            }
        } else if (id == R.id._1mr_res_0x7f0ab3c2 && (interfaceC360340Dxl = eCCartErrorView.b) != null) {
            interfaceC360340Dxl.LIZJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + eCCartErrorView.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.wid.ECCartErrorView", "com_bytedance_android_shopping_new_cart_widgets_ECCartErrorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECCartErrorView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        CartLinkedScrollViewV2 cartLinkedScrollViewV2;
        TextView textView;
        TextView textView2;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECCartErrorView_<init>_mainDispatcher");
        TransmitHandler transmitHandler2 = transmitHandler;
        this.a = transmitHandler2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2704, this, true);
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0c66, this, false);
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            cartLinkedScrollViewV2 = (CartLinkedScrollViewV2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.oxf);
        } else {
            cartLinkedScrollViewV2 = null;
        }
        this.d = cartLinkedScrollViewV2;
        if (cartLinkedScrollViewV2 != null) {
            cartLinkedScrollViewV2.setTopView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
        StatusBarUtils statusBarUtils = StatusBarUtils.INSTANCE;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int statusBarHeight = statusBarUtils.getStatusBarHeight(context2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wao) : null;
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, statusBarHeight, 0, 0);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.x73)) != null) {
            C360400Dxr c360400Dxr = C360400Dxr.LIZ;
            C360400Dxr.LJII(textView2, "button", textView2.getText().toString(), false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iv_back);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                C360400Dxr c360400Dxr2 = C360400Dxr.LIZ;
                C360400Dxr.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "button", "返回", false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hu7)) != null) {
                C360400Dxr c360400Dxr3 = C360400Dxr.LIZ;
                C360400Dxr.LJII(textView, "text", textView.getText().toString(), true);
            }
        }
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F5F6F9"));
        RunnableC360290Dxg runnableC360290Dxg = new RunnableC360290Dxg(this);
        if (ThreadUtils.isMainThread()) {
            runnableC360290Dxg.run();
        } else {
            transmitHandler2.post(runnableC360290Dxg);
        }
    }
}
