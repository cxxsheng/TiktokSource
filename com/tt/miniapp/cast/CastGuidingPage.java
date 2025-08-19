package com.tt.miniapp.cast;

import X.C0XNL;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.titlemenu.item.MenuPage;
import com.tt.miniapp.view.SubPageTitleBarKt;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CastGuidingPage extends MenuPage implements LifecycleOwner {
    public final LifecycleRegistry mCastGuidingLifecycle;
    public final Function0<Unit> onBackPage;
    public final ImageView vIvCastGuide;
    public final ImageView vIvWifiGuide;

    public boolean com_tt_miniapp_cast_CastGuidingPage__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.titlemenu.item.MenuPage, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_cast_CastGuidingPage_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.mCastGuidingLifecycle;
    }

    public final Function0<Unit> getOnBackPage() {
        return this.onBackPage;
    }

    @Override // com.tt.miniapp.titlemenu.item.MenuPage
    public void onDestroy() {
        Function0<Unit> function0 = this.onBackPage;
        if (function0 != null) {
            function0.invoke();
        }
        if (this.mCastGuidingLifecycle.getCurrentState().isAtLeast(Lifecycle.State.INITIALIZED)) {
            this.mCastGuidingLifecycle.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        }
    }

    public static boolean com_tt_miniapp_cast_CastGuidingPage_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(CastGuidingPage castGuidingPage, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(castGuidingPage.com_tt_miniapp_cast_CastGuidingPage__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, castGuidingPage);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.cas.CastGuidingPage", "com_tt_miniapp_cast_CastGuidingPage_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CastGuidingPage(BdpAppContext bdpContext, Function0<Unit> function0) throws Throwable {
        super(bdpContext);
        Intrinsics.checkNotNullParameter(bdpContext, "bdpContext");
        this.onBackPage = function0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d24b1, this.targetView, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._34o_res_0x7f0ac331);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.vIvCastGuide)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.vIvCastGuide = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._34r_res_0x7f0ac334);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.vIvWifiGuide)");
        ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.vIvWifiGuide = imageView2;
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), new BdpLoadImageOptions("https://p3-developer.bytemaimg.com/microapp/app/pic/icon/tma_screencast_help_connection.png~tplv-1luufz2yep-png.png", imageView2));
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), new BdpLoadImageOptions("https://p3-developer.bytemaimg.com/microapp/app/pic/icon/tma_screencast_help_location.png~tplv-1luufz2yep-png.png", imageView));
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        String string = getContext().getString(R.string.__res_0x7f115964);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.string.microapp_m_cast_help)");
        addHeader(SubPageTitleBarKt.initSubPageTitleBar(context, string, new ALambdaS895S0100000_11(this, 111)));
        this.mCastGuidingLifecycle = new LifecycleRegistry(this);
    }
}
