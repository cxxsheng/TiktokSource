package com.tt.miniapp.page;

import X.C0XNL;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.bdpservice.anchor.BdpAnchorService;
import com.bytedance.bdp.app.miniapp.bdpservice.anchor.IBdpAnchorView;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.base.MiniAppContext;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppAnchorViewContainer extends ConstraintLayout {
    public final MiniAppContext mAppContext;
    public IBdpAnchorView miniAppAnchorView;

    public static void com_tt_miniapp_page_MiniAppAnchorViewContainer_fork_by_sceneContext_setId(MiniAppAnchorViewContainer miniAppAnchorViewContainer, int i) {
        miniAppAnchorViewContainer.setId(i);
        SceneContextHookUtil.setViewInvokePoint(miniAppAnchorViewContainer, "com.tt.miniapp.page.MiniAppAnchorViewContainer.<init>()");
    }

    public boolean com_tt_miniapp_page_MiniAppAnchorViewContainer__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_page_MiniAppAnchorViewContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final MiniAppContext getMAppContext() {
        return this.mAppContext;
    }

    public final void update() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        IBdpAnchorView bdpAnchorView = ((BdpAnchorService) BdpManager.getInst().getService(BdpAnchorService.class)).getBdpAnchorView(this, this.mAppContext);
        this.miniAppAnchorView = bdpAnchorView;
        if (bdpAnchorView == null) {
            setVisibility(8);
        } else {
            bdpAnchorView.update();
        }
    }

    public final void dismissBeforeExit(int i) {
        IBdpAnchorView iBdpAnchorView = this.miniAppAnchorView;
        if (iBdpAnchorView != null) {
            iBdpAnchorView.dismissBeforeExit(i);
        }
    }

    public final boolean beforeCloseCheck(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        IBdpAnchorView iBdpAnchorView = this.miniAppAnchorView;
        if (iBdpAnchorView != null) {
            return iBdpAnchorView.beforeCloseCheck(runnable);
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppAnchorViewContainer(MiniAppContext mAppContext) {
        super(mAppContext.getApplicationContext());
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        this.mAppContext = mAppContext;
        com_tt_miniapp_page_MiniAppAnchorViewContainer_fork_by_sceneContext_setId(this, R.id.q14);
        setElevation(UIUtils.dip2Px(getContext(), 1.0f));
        setVisibility(8);
    }

    public static boolean com_tt_miniapp_page_MiniAppAnchorViewContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(MiniAppAnchorViewContainer miniAppAnchorViewContainer, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(miniAppAnchorViewContainer.com_tt_miniapp_page_MiniAppAnchorViewContainer__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, miniAppAnchorViewContainer);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pag.MiniAppAnchorViewContainer", "com_tt_miniapp_page_MiniAppAnchorViewContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
