package com.bytedance.minigame.merge.appbase.service.protocol.menutoast;

import X.C0J50;
import X.C0XNL;
import X.C496360JRv;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.service.protocol.menutoast.MiniGameMenuToastService;
import com.bytedance.minigame.merge.appbase.service.protocol.ui.TitleBarService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS78S1300000_6;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class MenuToastView extends FrameLayout {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public final String content;
    public final Integer duration;
    public final MiniGameMenuToastService.MenuToastType type;

    public boolean com_bytedance_minigame_merge_appbase_service_protocol_menutoast_MenuToastView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_minigame_merge_appbase_service_protocol_menutoast_MenuToastView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iIntValue;
        super.onAttachedToWindow();
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qr0)).setText(this.content);
        Rect menuButtonBoundingClientRect = ((TitleBarService) this.appContext.getService(TitleBarService.class)).getMenuButtonBoundingClientRect();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        getContext();
        layoutParams.topMargin = (int) C496360JRv.LIZIZ(menuButtonBoundingClientRect.bottom + 12.0f);
        layoutParams.gravity = 8388661;
        if (this.type == MiniGameMenuToastService.MenuToastType.GAME_CENTER) {
            getContext();
            layoutParams.rightMargin = (int) C496360JRv.LIZIZ(44.0f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        Runnable runnable = new Runnable() { // from class: com.bytedance.minigame.merge.appbase.service.protocol.menutoast.MenuToastView.onAttachedToWindow.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0J50 miniAppContainerView = ((MiniAppStatusService) MenuToastView.this.appContext.getService(MiniAppStatusService.class)).getMiniAppContainerView();
                if (miniAppContainerView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(miniAppContainerView, MenuToastView.this);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeMenuToast at ");
                sb.append(System.currentTimeMillis());
                BdpLogger.i("MenuToastView", StringBuilderCache.release(sb));
            }
        };
        Integer num = this.duration;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 5;
        }
        TimonTransmit.android_view_View_postDelayed(this, runnable, iIntValue * 1000);
    }

    public static boolean com_bytedance_minigame_merge_appbase_service_protocol_menutoast_MenuToastView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(MenuToastView menuToastView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(menuToastView.com_bytedance_minigame_merge_appbase_service_protocol_menutoast_MenuToastView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, menuToastView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.pro12.menutoast.MenuToastView", "com_bytedance_minigame_merge_appbase_service_protocol_menutoast_MenuToastView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static final class Companion {
        public final void showMenuToast(String content, Integer num, BdpAppContext appContext, MiniGameMenuToastService.MenuToastType type) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(type, "type");
            BdpPool.runOnMain(new ALambdaS78S1300000_6(appContext, content, num, type, 1));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuToastView(Context context, BdpAppContext appContext, String content, Integer num, MiniGameMenuToastService.MenuToastType type) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(type, "type");
        this.appContext = appContext;
        this.content = content;
        this.duration = num;
        this.type = type;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d248a, this);
    }
}
