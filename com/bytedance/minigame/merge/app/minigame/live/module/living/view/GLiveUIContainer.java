package com.bytedance.minigame.merge.app.minigame.live.module.living.view;

import X.C0XNL;
import X.C496360JRv;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.module.bi.GLiveEventUtil;
import com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLivePanelLayout;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS11S0110100_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GLiveUIContainer implements View.OnLongClickListener, GLivePanelLayout.OnInterceptTouchListener, GLivePanelLayout.OnTouchEventListener, Runnable {
    public static final Companion Companion = new Companion();
    public CallbackRunnable _d_p;
    public final Context context;
    public boolean isPanelFold;
    public final int mBarFoldWidth;
    public final LinearLayout mBarLayout;
    public final int mBarUnfoldWidth;
    public float mDragStartX;
    public float mDragStartY;
    public boolean mDraggable;
    public FrameLayout.LayoutParams mLayoutParams;
    public int mMaxTop;
    public int mMinLeft;
    public int mMinTop;
    public final int mPanelHeight;
    public final FrameLayout mPanelLayout;
    public final int mPanelWidth;
    public final GLivePanelLayout mRootLayout;
    public final int mRootMaxHeight;
    public final int mRootMinVirtualHeight;
    public final int mRootWidth;
    public final GLiveUIBar mUIBar;
    public GLiveUIPanel mUIPanel;
    public final int mVBottomLandscape;
    public final int mVBottomPortrait;
    public final GameLiveServiceImpl service;

    public static final class Companion {
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        return com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveUIContainer_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onLongClick(this, view);
    }

    public final int getMBarFoldWidth$minigame_ext_live_stream_release() {
        return this.mBarFoldWidth;
    }

    public final int getMBarUnfoldWidth$minigame_ext_live_stream_release() {
        return this.mBarUnfoldWidth;
    }

    public final int getMPanelHeight$minigame_ext_live_stream_release() {
        return this.mPanelHeight;
    }

    public final int getMPanelWidth$minigame_ext_live_stream_release() {
        return this.mPanelWidth;
    }

    public final int getMRootMaxHeight$minigame_ext_live_stream_release() {
        return this.mRootMaxHeight;
    }

    public final int getMRootMinVirtualHeight$minigame_ext_live_stream_release() {
        return this.mRootMinVirtualHeight;
    }

    public final int getMRootWidth$minigame_ext_live_stream_release() {
        return this.mRootWidth;
    }

    public final GLiveUIBar getMUIBar$minigame_ext_live_stream_release() {
        return this.mUIBar;
    }

    public final GLiveUIPanel getMUIPanel$minigame_ext_live_stream_release() {
        return this.mUIPanel;
    }

    public final GameLiveServiceImpl getService() {
        return this.service;
    }

    public final boolean isPanelFold$minigame_ext_live_stream_release() {
        return this.isPanelFold;
    }

    @Override // java.lang.Runnable
    public void run() {
        measureAndUpdatePanelMaxTop();
    }

    public final void notifyInteractMsgUpdated() {
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 329));
    }

    public final void updatePanelFoldState() {
        boolean z = !this.isPanelFold;
        this.isPanelFold = z;
        updatePanelFoldState(z, true);
        GLiveEventUtil.INSTANCE.mpClickFloatWindow(this.service.getAppContext(), this.isPanelFold);
    }

    private final void measureAndUpdatePanelMaxTop() {
        int i;
        boolean zIsLandScape = this.service.getAppContext().getAppInfo().isLandScape();
        this.mRootLayout.measure(View.MeasureSpec.makeMeasureSpec(this.mRootWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE));
        int iMax = Math.max(this.mRootLayout.getMeasuredHeight(), this.mRootMinVirtualHeight);
        if (zIsLandScape) {
            i = this.mVBottomLandscape;
        } else {
            i = this.mVBottomPortrait;
        }
        this.mMaxTop = (this.service.getMLayout$minigame_ext_live_stream_release().getHeight() - i) - iMax;
        ViewGroup.LayoutParams layoutParams = this.mRootLayout.getLayoutParams();
        if (layoutParams != null && (layoutParams instanceof FrameLayout.LayoutParams)) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            int i2 = layoutParams2.topMargin;
            int i3 = this.mMinTop;
            if (i2 < i3 || i2 > (i3 = this.mMaxTop)) {
                i2 = i3;
            }
            layoutParams2.topMargin = i2;
            this.mRootLayout.requestLayout();
        }
    }

    public final void setPanelFold$minigame_ext_live_stream_release(boolean z) {
        this.isPanelFold = z;
    }

    public final void setMUIPanel$minigame_ext_live_stream_release(GLiveUIPanel gLiveUIPanel) {
        Intrinsics.checkNotNullParameter(gLiveUIPanel, "<set-?>");
        this.mUIPanel = gLiveUIPanel;
    }

    public final void removeFromParent(FrameLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(parent, this.mRootLayout);
    }

    public boolean com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveUIContainer__onLongClick$___twin___(View view) {
        this.mDraggable = true;
        ((DeviceService) this.service.getAppContext().getService(DeviceService.class)).getVibrateManager().vibrate(100L);
        return true;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLivePanelLayout.OnInterceptTouchListener
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0) {
            this.mDragStartX = motionEvent.getX();
            this.mDragStartY = motionEvent.getY();
        }
        return this.mDraggable;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLivePanelLayout.OnTouchEventListener
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0) {
            this.mDragStartX = motionEvent.getX();
            this.mDragStartY = motionEvent.getY();
        }
        if (!this.mDraggable) {
            return false;
        }
        if (motionEvent != null && motionEvent.getAction() == 2) {
            FrameLayout.LayoutParams layoutParams = this.mLayoutParams;
            FrameLayout.LayoutParams layoutParams2 = null;
            if (layoutParams == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayoutParams");
                layoutParams = null;
            }
            float y = layoutParams.topMargin + (motionEvent.getY() - this.mDragStartY);
            FrameLayout.LayoutParams layoutParams3 = this.mLayoutParams;
            if (layoutParams3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayoutParams");
            } else {
                layoutParams2 = layoutParams3;
            }
            layoutParams2.topMargin = Math.max(Math.min((int) y, this.mMaxTop), this.mMinTop);
            this.mRootLayout.requestLayout();
            return true;
        }
        this.mDraggable = false;
        return false;
    }

    public GLiveUIContainer(GameLiveServiceImpl service) throws Throwable {
        int iLIZLLL;
        Intrinsics.checkNotNullParameter(service, "service");
        this.service = service;
        this.context = service.getMLayout$minigame_ext_live_stream_release().getContext();
        int iLIZIZ = (int) C496360JRv.LIZIZ(228.0f);
        this.mRootWidth = iLIZIZ;
        int iLIZIZ2 = (int) C496360JRv.LIZIZ(178.0f);
        this.mRootMaxHeight = iLIZIZ2;
        int iLIZIZ3 = (int) C496360JRv.LIZIZ(106.0f);
        this.mRootMinVirtualHeight = iLIZIZ3;
        this.mBarFoldWidth = (int) C496360JRv.LIZIZ(144.0f);
        this.mBarUnfoldWidth = iLIZIZ;
        this.mPanelWidth = iLIZIZ;
        this.mPanelHeight = (int) C496360JRv.LIZIZ(146.0f);
        this.mMaxTop = service.getMLayout$minigame_ext_live_stream_release().getHeight() - iLIZIZ3;
        this.mMinLeft = (int) C496360JRv.LIZIZ(12.0f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(service.getMActivity$minigame_ext_live_stream_release()), R.layout.__res_0x7f0d256f, service.getMLayout$minigame_ext_live_stream_release(), false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLivePanelLayout");
        GLivePanelLayout gLivePanelLayout = (GLivePanelLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        gLivePanelLayout.setMaxHeight(iLIZIZ2);
        this.mRootLayout = gLivePanelLayout;
        LinearLayout mBarLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(gLivePanelLayout, R.id.q03);
        this.mBarLayout = mBarLayout;
        FrameLayout mPanelLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(gLivePanelLayout, R.id.q0_);
        this.mPanelLayout = mPanelLayout;
        Intrinsics.checkNotNullExpressionValue(mBarLayout, "mBarLayout");
        GLiveUIBar gLiveUIBar = new GLiveUIBar(service, this, mBarLayout);
        gLiveUIBar.updateAudienceNum(service.getMDataHelper$minigame_ext_live_stream_release().getMAudienceCnt$minigame_ext_live_stream_release());
        gLiveUIBar.updatePraiseNum(service.getMDataHelper$minigame_ext_live_stream_release().getMPraiseCnt$minigame_ext_live_stream_release());
        this.mUIBar = gLiveUIBar;
        Intrinsics.checkNotNullExpressionValue(mPanelLayout, "mPanelLayout");
        this.mUIPanel = new GLiveUIPanel(service, this, mPanelLayout);
        this.isPanelFold = true;
        FragmentActivity mActivity$minigame_ext_live_stream_release = service.getMActivity$minigame_ext_live_stream_release();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(ResUtils.getResources(), "navigation_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
            iLIZLLL = ResUtils.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            iLIZLLL = C496360JRv.LIZLLL(mActivity$minigame_ext_live_stream_release);
        }
        this.mVBottomPortrait = iLIZLLL == 0 ? (int) C496360JRv.LIZIZ(34.0f) : iLIZLLL;
        this.mVBottomLandscape = (int) C496360JRv.LIZIZ(22.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(mBarLayout, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(mPanelLayout, this);
        gLivePanelLayout.setOnInterceptTouchListener(this);
        gLivePanelLayout.setOnTouchEventListener(this);
        updatePanelFoldState(this.isPanelFold, false);
    }

    public final void onPanelWidthChanged(boolean z, int i) {
        this.mUIBar.onPanelWidthChanged(z, i);
    }

    public final void notifyNormalMsgUpdated(long j, boolean z) {
        BdpPool.runOnMain(new ALambdaS11S0110100_11(this, j, z, 0));
    }

    public static boolean com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveUIContainer_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onLongClick(GLiveUIContainer gLiveUIContainer, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveUIContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick(gLiveUIContainer, view);
        }
        OperateMonitor.onLongClick(view, gLiveUIContainer.getClass().getName());
        return com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveUIContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick(gLiveUIContainer, view);
    }

    private final void updatePanelFoldState(boolean z, boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePanelFoldState isFold=");
        sb.append(z);
        BdpLogger.d("GLive.client.m.living.ui.root", StringBuilderCache.release(sb));
        BdpPool.postMain(Math.max(this.mUIBar.updateFoldState(z, z2), this.mUIPanel.updateFoldState(z, z2)), this);
    }

    public static boolean com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveUIContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick(GLiveUIContainer gLiveUIContainer, View view) {
        String simpleName;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",3,");
                sb.append(gLiveUIContainer.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.mod.liv114.v.GLiveUIContainer", "com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveUIContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
        }
        Boolean boolValueOf = Boolean.valueOf(gLiveUIContainer.com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveUIContainer__onLongClick$___twin___(view));
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void add2Parent(FrameLayout parent, Rect menuRect) {
        int statusBarHeight;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(menuRect, "menuRect");
        this.mMinTop = (int) C496360JRv.LIZIZ(menuRect.top);
        if (this.service.getAppContext().getAppInfo().isLandScape()) {
            statusBarHeight = DevicesUtil.getStatusBarHeight(this.context) + ((int) C496360JRv.LIZIZ(2.0f));
        } else {
            statusBarHeight = this.mMinLeft;
        }
        this.mMinLeft = statusBarHeight;
        run();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int iLIZIZ = this.mMinTop + ((int) C496360JRv.LIZIZ((float) this.service.getMGameConfigHelper$minigame_ext_live_stream_release().getFloatComponentPosY()));
        layoutParams.topMargin = iLIZIZ;
        int i = this.mMinTop;
        if (iLIZIZ < i || iLIZIZ > (i = this.mMaxTop)) {
            iLIZIZ = i;
        }
        layoutParams.topMargin = iLIZIZ;
        layoutParams.leftMargin = this.mMinLeft;
        parent.addView(this.mRootLayout, layoutParams);
        this.mLayoutParams = layoutParams;
    }
}
