package com.tt.miniapp.about;

import X.C0XNL;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.titlemenu.item.MenuPage;
import com.tt.miniapp.view.SubPageTitleBarKt;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class JointAuthAppPageView extends MenuPage {
    public ViewGroup mRootView;

    public boolean com_tt_miniapp_about_JointAuthAppPageView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.titlemenu.item.MenuPage, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_about_JointAuthAppPageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final ViewGroup getMRootView() {
        return this.mRootView;
    }

    @Override // com.tt.miniapp.titlemenu.item.MenuPage
    public void onDestroy() {
        super.onDestroy();
        ViewGroup viewGroup = this.mRootView;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
    }

    public final void setMRootView(ViewGroup viewGroup) {
        this.mRootView = viewGroup;
    }

    public static boolean com_tt_miniapp_about_JointAuthAppPageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(JointAuthAppPageView jointAuthAppPageView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(jointAuthAppPageView.com_tt_miniapp_about_JointAuthAppPageView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, jointAuthAppPageView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.abo.JointAuthAppPageView", "com_tt_miniapp_about_JointAuthAppPageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JointAuthAppPageView(BdpAppContext bdpAppContext, View jointAuthAppView) {
        super(bdpAppContext);
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        Intrinsics.checkNotNullParameter(jointAuthAppView, "jointAuthAppView");
        Event.builder("mp_united_auth_page_show", bdpAppContext, null, null).flush();
        ScrollView scrollView = (ScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d24b5, this.targetView), R.id.wo);
        scrollView.addView(jointAuthAppView);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        String string = ResUtils.getString(R.string.__res_0x7f1159cf);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.micro…m_joint_auth_application)");
        addHeader(SubPageTitleBarKt.initSubPageTitleBar(context, string, new ALambdaS895S0100000_11(this, 101)).getRootView());
        this.mRootView = scrollView;
    }
}
