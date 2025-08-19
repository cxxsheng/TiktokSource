package com.bytedance.minigame.merge.appbase.base.ui.titlebar;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public abstract class BdpAppTitleBar extends FrameLayout implements IAppTitleBar {
    public AppTitleBarActionListener mActionListener;
    public int mTitleBarHeight;

    public boolean com_bytedance_minigame_merge_appbase_base_ui_titlebar_BdpAppTitleBar__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_minigame_merge_appbase_base_ui_titlebar_BdpAppTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final void backToHome() {
        AppTitleBarActionListener appTitleBarActionListener = this.mActionListener;
        if (appTitleBarActionListener != null) {
            appTitleBarActionListener.onTitleBarHomeClick();
        }
    }

    public final void exitApp() {
        AppTitleBarActionListener appTitleBarActionListener = this.mActionListener;
        if (appTitleBarActionListener != null) {
            appTitleBarActionListener.onTitleBarCapsuleClose();
        }
    }

    public final void goBack() {
        AppTitleBarActionListener appTitleBarActionListener = this.mActionListener;
        if (appTitleBarActionListener != null) {
            appTitleBarActionListener.onTitleBarBackClick();
        }
    }

    public final void showMenus() {
        AppTitleBarActionListener appTitleBarActionListener = this.mActionListener;
        if (appTitleBarActionListener != null) {
            appTitleBarActionListener.onTitleBarMoreClick();
        }
    }

    public final void setTitleBarActionListener(AppTitleBarActionListener appTitleBarActionListener) {
        this.mActionListener = appTitleBarActionListener;
        if (appTitleBarActionListener != null) {
            appTitleBarActionListener.onTitleBarHeightChange(this.mTitleBarHeight);
        }
    }

    public final void updateHeight(int i) {
        if (i != this.mTitleBarHeight) {
            this.mTitleBarHeight = i;
            AppTitleBarActionListener appTitleBarActionListener = this.mActionListener;
            if (appTitleBarActionListener != null) {
                appTitleBarActionListener.onTitleBarHeightChange(i);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BdpAppTitleBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_bytedance_minigame_merge_appbase_base_ui_titlebar_BdpAppTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(BdpAppTitleBar bdpAppTitleBar, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(bdpAppTitleBar.com_bytedance_minigame_merge_appbase_base_ui_titlebar_BdpAppTitleBar__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, bdpAppTitleBar);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ui.tit.BdpAppTitleBar", "com_bytedance_minigame_merge_appbase_base_ui_titlebar_BdpAppTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
