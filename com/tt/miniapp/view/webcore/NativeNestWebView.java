package com.tt.miniapp.view.webcore;

import X.C0JCP;
import X.C0XNL;
import X.C478130IiG;
import X.InterfaceC478180IiL;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.byted.cast.linkcommon.cybergarage.http.HTTP;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.container.IMiniAppContainer;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICertainCall;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.media.MediaService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.IKeyBoardStateChange;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.InputComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.debug.console.ConsoleLayout;
import com.tt.miniapp.debug.remote.RemoteDebugElements;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.monitor.DomReadyInfo;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.PerfCollector;
import com.tt.miniapp.util.ToolUtils;
import com.tt.miniapp.util.VideoFullScreenHelper;
import com.tt.miniapp.view.lift.LiftLayout;
import com.tt.miniapp.view.refresh.SwipeToLoadLayout;
import com.tt.miniapp.view.webcore.BaseWebView;
import com.tt.miniapp.view.webcore.scroller.WebViewScroller;
import com.tt.miniapphost.EventHelper;
import com.tt.miniapphost.util.JsonBuilder;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes4.dex */
public class NativeNestWebView extends NativeNestWebViewLoadBase implements WebViewManager.IRender {
    public Flow forceStayChain;
    public boolean hasOtherChildConsumedDownEvent;
    public boolean hasRequestDisallowInterceptTouchEvent;
    public final InputKeyboardHelper inputKeyboardHelper;
    public boolean interceptedToDispatchToWebView;
    public final List<WeakReference<IKeyBoardStateChange>> keyboardStateList;
    public AbsoluteLayout mAbsoluteLayout;
    public AbsoluteLayout mBackAbsoluteLayout;
    public ConsoleLayout mConsoleLayout;
    public int mDeterminedScrollOrientation;
    public MotionEvent mDownEvent;
    public RemoteDebugElements mElementsLayout;
    public View mEventConsumedView;
    public NativeComponentService mNativeComponentService;
    public SwipeRefreshTargetDelegate mOffsetTargetView;
    public WebViewScroller mScroller;
    public AppbrandSinglePage mSinglePage;
    public AbsoluteLayout mTopLayout;
    public final float mTouchSlop;
    public boolean mUpdatePageLiftLayoutAttachOffset;
    public boolean setCancelToWebViewNextUpTouchEvent;

    public boolean com_tt_miniapp_view_webcore_NativeNestWebView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_webcore_NativeNestWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return true;
    }

    @Override // com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase, com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_webcore_NativeNestWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public AbsoluteLayout getAbsoluteLayout() {
        return this.mAbsoluteLayout;
    }

    @Override // com.tt.miniapp.WebViewManager.IRender
    public MiniAppContext getAppContext() {
        return this.miniAppContext;
    }

    public AbsoluteLayout getBackAbsoluteLayout() {
        return this.mBackAbsoluteLayout;
    }

    public ConsoleLayout getConsoleLayout() {
        return this.mConsoleLayout;
    }

    public RemoteDebugElements getElementsLayout() {
        return this.mElementsLayout;
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public AppbrandSinglePage getPage() {
        return this.mSinglePage;
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public RenderType getRenderType() {
        return RenderType.WEB;
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public PageRouteParams getRouteParams() {
        return this.routeParams;
    }

    @Override // com.tt.miniapp.WebViewManager.IRender
    public WebViewScroller getScroller() {
        return this.mScroller;
    }

    public AbsoluteLayout getTopLayout() {
        return this.mTopLayout;
    }

    @Override // com.tt.miniapp.WebViewManager.IRender
    public NestWebView getWebView() {
        return this.mWebView;
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public View targetRenderView() {
        return this.mWebView;
    }

    @Override // com.tt.miniapp.WebViewManager.IRender
    public String getPageUrl() {
        return getMPageUrl();
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public int getRenderHeight() {
        return getMeasuredHeight();
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public int getRenderViewId() {
        return getWebViewId();
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public int getRenderWidth() {
        return getMeasuredWidth();
    }

    @Override // com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase
    public boolean isDomReady() {
        return super.isDomReady();
    }

    public void clearForceStay() {
        this.mWebView.clearForceStay();
        Flow flow = this.forceStayChain;
        if (flow != null) {
            flow.cancel();
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public String getRouteId() {
        return getWebView().getRouteId();
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public boolean isPageDomReady() {
        DomReadyInfo domReadyInfo = getDomReadyInfo();
        if (domReadyInfo != null) {
            return domReadyInfo.isDomReady;
        }
        return false;
    }

    private boolean isFullScreenState() {
        IMiniAppContainer miniAppContainer = getMiniAppContainer();
        if (miniAppContainer != null && miniAppContainer.getDisplayState() == IMiniAppContainer.DisplayState.FULL_SCREEN) {
            return true;
        }
        return false;
    }

    private boolean needOptimizeGesture() {
        return ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().getOptimizeGesture();
    }

    public int getCurrentInputComponentId() {
        View view;
        BaseAppComponent focusedInputOrTextAreaComponent = this.mNativeComponentService.getFocusedInputOrTextAreaComponent();
        if (focusedInputOrTextAreaComponent != null) {
            view = focusedInputOrTextAreaComponent.getView();
        } else {
            view = null;
        }
        if (view instanceof InputComponent) {
            return focusedInputOrTextAreaComponent.getComponentId();
        }
        return -1;
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public List<View> getShotViews() {
        ArrayList arrayList = new ArrayList();
        AbsoluteLayout absoluteLayout = this.mBackAbsoluteLayout;
        if (absoluteLayout != null) {
            arrayList.add(absoluteLayout);
        }
        NestWebView nestWebView = this.mWebView;
        if (nestWebView != null) {
            arrayList.add(nestWebView);
        }
        AbsoluteLayout absoluteLayout2 = this.mAbsoluteLayout;
        if (absoluteLayout2 != null) {
            arrayList.add(absoluteLayout2);
        }
        return arrayList;
    }

    @Override // com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase, com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public void onDestroy() {
        super.onDestroy();
        Flow flow = this.forceStayChain;
        if (flow != null) {
            flow.cancel();
            this.forceStayChain = null;
        }
        ToolUtils.clearWebView(this.mWebView);
        this.mNativeComponentService.destroyComponentsOfWebView(getWebViewId());
    }

    private void initTargetView() {
        if (this.mOffsetTargetView == null) {
            View view = this;
            while (true) {
                Object parent = view.getParent();
                if (parent != null) {
                    if (parent instanceof SwipeRefreshTargetDelegate) {
                        this.mOffsetTargetView = (SwipeRefreshTargetDelegate) parent;
                        break;
                    } else if (!(parent instanceof View)) {
                        break;
                    } else {
                        view = (View) parent;
                    }
                } else {
                    break;
                }
            }
        }
        if (this.mOffsetTargetView == null) {
            DebugUtil.logOrThrow("tma_NativeNestWebView", "can't found swipe refresh target delegate!");
        }
    }

    public AbsoluteLayout getAvailableLayout() {
        boolean zIsRenderInBrowserEnabled = this.mWebView.isRenderInBrowserEnabled();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttRenderInBrowserEnabled=");
        sb.append(zIsRenderInBrowserEnabled);
        BdpLogger.i("tma_NativeNestWebView", StringBuilderCache.release(sb));
        if (zIsRenderInBrowserEnabled) {
            return this.mBackAbsoluteLayout;
        }
        return this.mAbsoluteLayout;
    }

    @Override // com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase, com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public void onViewPause() {
        super.onViewPause();
        this.mWebView.onPause();
        ((PageTimeline) this.miniAppContext.getService(PageTimeline.class)).pagePause(getRouteId());
        ((PerfCollector) this.miniAppContext.getService(PerfCollector.class)).onPagePause(getRouteId());
    }

    @Override // com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase, com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public void onViewResume() {
        super.onViewResume();
        this.mWebView.onResume();
        ((PageTimeline) this.miniAppContext.getService(PageTimeline.class)).pageResume(getRouteId());
        ((PerfCollector) this.miniAppContext.getService(PerfCollector.class)).onPageResume(getRouteId());
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public boolean onBackPressed() {
        VideoFullScreenHelper videoFullScreenHelper = this.mWebView.getVideoFullScreenHelper();
        if ((videoFullScreenHelper != null && videoFullScreenHelper.exitFullScreenManual()) || this.mNativeComponentService.onBackPressed(getWebViewId())) {
            return true;
        }
        if (((MediaService) this.miniAppContext.getService(MediaService.class)).isGlobalFullScreen()) {
            BdpLogger.i("tma_NativeNestWebView", "onBackPressed MediaService exitFullScreen");
            View usableLayout = this.mNativeComponentService.getUsableLayout(getRenderViewId(), UGCMonitor.TYPE_VIDEO);
            if (usableLayout != null || (this.miniAppContext.getCurrentActivity() != null && (usableLayout = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.miniAppContext.getCurrentActivity().getWindow())) != null)) {
                ((MediaService) this.miniAppContext.getService(MediaService.class)).exitFullScreen(usableLayout);
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public void onKeyBoardHide() {
        if (this.mUpdatePageLiftLayoutAttachOffset) {
            this.mUpdatePageLiftLayoutAttachOffset = false;
            IMiniAppContainer miniAppContainer = getMiniAppContainer();
            if (miniAppContainer != null) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("tma_NativeNestWebView", "onKeyBoardHide mPageLiftDelegate resetLayoutAttachOffset");
                }
                miniAppContainer.offsetContainerView(0.0f);
            }
        }
        initTargetView();
        if (this.mOffsetTargetView != null) {
            updateOffset(false);
            offsetTargetView(-this.mScroller.getAndReset());
        }
        Iterator<WeakReference<IKeyBoardStateChange>> it = this.keyboardStateList.iterator();
        while (it.hasNext()) {
            IKeyBoardStateChange iKeyBoardStateChange = it.next().get();
            if (iKeyBoardStateChange != null) {
                iKeyBoardStateChange.onKeyboardHide();
            }
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public void setDisableScroll(boolean z) {
        super.setDisableScroll(z);
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public void setPageRender(AppbrandSinglePage appbrandSinglePage) {
        this.mSinglePage = appbrandSinglePage;
    }

    private void offsetTargetView(int i) {
        initTargetView();
        SwipeRefreshTargetDelegate swipeRefreshTargetDelegate = this.mOffsetTargetView;
        if (swipeRefreshTargetDelegate == null) {
            return;
        }
        swipeRefreshTargetDelegate.offsetTopAndBottom(i);
    }

    @Override // com.tt.miniapp.WebViewManager.IRender
    public void registerKeyboardStateChange(IKeyBoardStateChange iKeyBoardStateChange) {
        if (iKeyBoardStateChange != null) {
            this.keyboardStateList.add(new WeakReference<>(iKeyBoardStateChange));
        }
    }

    private void updateOffset(boolean z) {
        int top;
        initTargetView();
        SwipeRefreshTargetDelegate swipeRefreshTargetDelegate = this.mOffsetTargetView;
        if (swipeRefreshTargetDelegate == null) {
            return;
        }
        ViewParent parent = swipeRefreshTargetDelegate.getParent();
        if (parent instanceof SwipeToLoadLayout) {
            if (z) {
                top = this.mOffsetTargetView.getTop();
            } else {
                top = 0;
            }
            ((SwipeToLoadLayout) parent).updateOffset(top);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (z && !this.hasRequestDisallowInterceptTouchEvent) {
            this.hasRequestDisallowInterceptTouchEvent = true;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_NativeNestWebView", "dispatchTouchEvent, child request webContainer disallow intercept, is disallow:", Boolean.valueOf(z));
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // com.tt.miniapp.WebViewManager.IRender
    public void unregisterKeyboardStateChange(IKeyBoardStateChange iKeyBoardStateChange) {
        if (iKeyBoardStateChange != null) {
            for (WeakReference<IKeyBoardStateChange> weakReference : this.keyboardStateList) {
                if (weakReference != null && weakReference.get() != null && iKeyBoardStateChange.equals(weakReference.get())) {
                    this.keyboardStateList.remove(weakReference);
                    return;
                }
            }
        }
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        boolean z;
        if (i >= 0 && LiftLayout.disableNewXscreenGesture) {
            z = true;
        } else {
            z = false;
        }
        if (needOptimizeGesture()) {
            if (i < 0 && isFullScreenState()) {
                return true;
            }
        } else if (!z) {
            if (!this.mWebView.getCanScroll() || !this.mAbsoluteLayout.canScroll || !this.mBackAbsoluteLayout.canScroll) {
                return false;
            }
            return true;
        }
        AbsoluteLayout absoluteLayout = this.mAbsoluteLayout;
        if (!absoluteLayout.hasChild || !absoluteLayout.canScroll) {
            AbsoluteLayout absoluteLayout2 = this.mBackAbsoluteLayout;
            if (!absoluteLayout2.hasChild || !absoluteLayout2.canScroll) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
    
        if (r1 == 1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            com.tt.miniapp.view.webcore.InputKeyboardHelper r0 = r7.inputKeyboardHelper
            r0.onScreenTouch(r8)
            boolean r6 = super.dispatchTouchEvent(r8)
            boolean r0 = com.bytedance.bdp.appbase.debug.DebugUtil.DEBUGLOG
            r4 = 3
            r3 = 0
            r2 = 1
            if (r0 == 0) goto L31
            r0 = 4
            java.lang.Object[] r5 = new java.lang.Object[r0]
            java.lang.String r0 = "dispatchTouchEvent: consumed = "
            r5[r3] = r0
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            r5[r2] = r0
            r1 = 2
            java.lang.String r0 = " event action = "
            r5[r1] = r0
            int r0 = r8.getAction()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5[r4] = r0
            java.lang.String r0 = "tma_NativeNestWebView"
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r0, r5)
        L31:
            int r1 = r8.getAction()
            if (r1 != 0) goto L42
            com.tt.miniapp.view.webcore.NestWebView r0 = r7.mWebView
            boolean r0 = r0.mConsumedDownEvent
            if (r0 != 0) goto L76
            if (r6 == 0) goto L76
            r0 = 1
        L40:
            r7.hasOtherChildConsumedDownEvent = r0
        L42:
            boolean r0 = r7.interceptedToDispatchToWebView
            if (r0 == 0) goto L4a
            boolean r0 = r7.hasRequestDisallowInterceptTouchEvent
            if (r0 == 0) goto L73
        L4a:
            boolean r0 = r7.setCancelToWebViewNextUpTouchEvent
            if (r0 == 0) goto L56
            com.tt.miniapp.view.webcore.NestWebView r0 = r7.mWebView
            boolean r0 = r0.getRequestedNotInterceptTouch()
            if (r0 == 0) goto L73
        L56:
            if (r1 == r4) goto L62
            if (r1 != r2) goto L72
        L5a:
            if (r6 == 0) goto L62
            boolean r0 = r7.hasOtherChildConsumedDownEvent
            if (r0 == 0) goto L62
            r7.setCancelToWebViewNextUpTouchEvent = r2
        L62:
            boolean r0 = r7.setCancelToWebViewNextUpTouchEvent
            if (r0 == 0) goto L6b
            r8.setAction(r4)
            r7.setCancelToWebViewNextUpTouchEvent = r3
        L6b:
            com.tt.miniapp.view.webcore.NestWebView r1 = r7.mWebView
            android.view.MotionEvent r0 = r7.mDownEvent
            r1.dispatchTouchEventWithDownCheck(r0, r8)
        L72:
            return r2
        L73:
            if (r1 != r2) goto L62
            goto L5a
        L76:
            r0 = 0
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.view.webcore.NativeNestWebView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // com.tt.miniapp.WebViewManager.IRender
    public void smoothOffsetTopAndBottom(int i) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_NativeNestWebView", "smoothOffsetTopAndBottom:", Integer.valueOf(i));
        }
        IMiniAppContainer miniAppContainer = getMiniAppContainer();
        if (miniAppContainer != null) {
            MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
            if (miniAppContainer.getDisplayState() != IMiniAppContainer.DisplayState.FULL_SCREEN && miniAppLaunchConfig.isOffsetViewWhenKeyboardShow()) {
                this.mUpdatePageLiftLayoutAttachOffset = true;
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("tma_NativeNestWebView", "miniAppContainer offsetContainerView:", Integer.valueOf(i));
                }
                miniAppContainer.offsetContainerView(i);
                return;
            }
        }
        this.mScroller.updateOffset(i);
        offsetTargetView(i);
        updateOffset(true);
    }

    public boolean com_tt_miniapp_view_webcore_NativeNestWebView__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
        int i;
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.mDownEvent = MotionEvent.obtain(motionEvent);
            this.hasRequestDisallowInterceptTouchEvent = false;
            this.interceptedToDispatchToWebView = false;
            this.setCancelToWebViewNextUpTouchEvent = false;
            this.hasOtherChildConsumedDownEvent = false;
            this.mDeterminedScrollOrientation = 0;
        }
        MotionEvent motionEvent2 = this.mWebView.mDownEvent;
        if (motionEvent2 != null && motionEvent2.getDownTime() == this.mDownEvent.getDownTime() && this.mWebView.mConsumedDownEvent) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("tma_NativeNestWebView", "dispatchTouchEvent, no need to intercept, cause webView already consumed.");
            }
            return zOnInterceptTouchEvent;
        }
        if (this.mNativeComponentService.getFirstComponentOfWebView("webHtml", getRenderViewId()) != null) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("tma_NativeNestWebView", "dispatchTouchEvent, no need to intercept, cause has webViewComponent.");
            }
            return zOnInterceptTouchEvent;
        }
        if (action == 2) {
            float fAbs = Math.abs(motionEvent.getX() - this.mDownEvent.getX());
            float fAbs2 = Math.abs(motionEvent.getY() - this.mDownEvent.getY());
            if (Math.max(fAbs, fAbs2) >= this.mTouchSlop) {
                if (this.mDeterminedScrollOrientation == 0) {
                    if (fAbs2 >= fAbs) {
                        i = 2;
                    } else {
                        i = 1;
                    }
                    this.mDeterminedScrollOrientation = i;
                }
                int nestedScrollAxes = getNestedScrollAxes();
                int i2 = this.mDeterminedScrollOrientation;
                if (i2 != 2 ? !(i2 != 1 || (nestedScrollAxes & 1) != 0) : (nestedScrollAxes & 2) == 0) {
                    this.interceptedToDispatchToWebView = true;
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("tma_NativeNestWebView", "dispatchTouchEvent, webContainer intercepted, nestScrollAxes:", Integer.valueOf(getNestedScrollAxes()));
                        return true;
                    }
                    return true;
                }
            }
        }
        return zOnInterceptTouchEvent;
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public void onKeyBoardShow(int i) {
        int currentInputComponentId = getCurrentInputComponentId();
        if (currentInputComponentId != -1) {
            if (DebugUtil.debug()) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("tma_NativeNestWebView", "currentFocusId ", Integer.valueOf(currentInputComponentId));
                }
                JsonBuilder jsonBuilder = new JsonBuilder();
                jsonBuilder.put("inputId", Integer.valueOf(currentInputComponentId));
                ((WebViewManager) this.mApp.getService(WebViewManager.class)).publish(getWebViewId(), "syncNativeScroll", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonBuilder.build()));
            }
            BdpLogger.i("tma_NativeNestWebView", "onKeyboardShow keyboardHeight ", Integer.valueOf(i), " inputId ", Integer.valueOf(currentInputComponentId));
            initTargetView();
            if (this.mOffsetTargetView != null) {
                KeyEvent.Callback componentView = this.mNativeComponentService.getComponentView(currentInputComponentId);
                if (this.mScroller != null && (componentView instanceof InputComponent)) {
                    InputComponent inputComponent = (InputComponent) componentView;
                    if (inputComponent.isAdjustPosition()) {
                        smoothOffsetTopAndBottom(this.mScroller.computeOffset(inputComponent, i));
                    }
                }
            }
        }
        Iterator<WeakReference<IKeyBoardStateChange>> it = this.keyboardStateList.iterator();
        while (it.hasNext()) {
            IKeyBoardStateChange iKeyBoardStateChange = it.next().get();
            if (iKeyBoardStateChange != null) {
                iKeyBoardStateChange.onKeyboardShow(i, currentInputComponentId);
            }
        }
    }

    @Override // com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase
    public void initView(Context context) {
        super.initView(context);
        this.mWebView.onResume();
        this.mWebView.getSettings().setMediaPlaybackRequiresUserGesture(false);
        this.mWebView.setWebChromeClient(new WebChromeClient() { // from class: com.tt.miniapp.view.webcore.NativeNestWebView.2
            @Override // android.webkit.WebChromeClient
            public Bitmap getDefaultVideoPoster() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(10, 10, Bitmap.Config.RGB_565);
            }

            @Override // android.webkit.WebChromeClient
            public void onHideCustomView() {
                VideoFullScreenHelper videoFullScreenHelper;
                super.onHideCustomView();
                BdpAppContext bdpAppContext = NativeNestWebView.this.mApp;
                if (bdpAppContext == null || bdpAppContext.getCurrentActivity() == null || (videoFullScreenHelper = NativeNestWebView.this.mWebView.getVideoFullScreenHelper()) == null) {
                    return;
                }
                videoFullScreenHelper.exitFullScreen(NativeNestWebView.this.mApp.getCurrentActivity(), NativeNestWebView.this.getWebViewId());
            }

            @Override // android.webkit.WebChromeClient
            public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                super.onShowCustomView(view, customViewCallback);
                if (NativeNestWebView.this.mApp.getCurrentActivity() == null) {
                    return;
                }
                VideoFullScreenHelper videoFullScreenHelper = NativeNestWebView.this.mWebView.getVideoFullScreenHelper();
                if (videoFullScreenHelper == null) {
                    videoFullScreenHelper = new VideoFullScreenHelper(NativeNestWebView.this.mApp);
                    NativeNestWebView.this.mWebView.setVideoFullScreenHelper(videoFullScreenHelper);
                }
                videoFullScreenHelper.enterFullScreen(NativeNestWebView.this.mApp.getCurrentActivity(), view, customViewCallback, NativeNestWebView.this.getWebViewId());
            }
        });
        this.mWebView.setScrollListener(new BaseWebView.OnScrollListener() { // from class: com.tt.miniapp.view.webcore.NativeNestWebView.3
            @Override // com.tt.miniapp.view.webcore.BaseWebView.OnScrollListener
            public void onNativeViewScrollChanged(int i, int i2, int i3) {
                NativeNestWebView.this.mBackAbsoluteLayout.onNativeViewScrolled(i, i2, i3);
            }

            @Override // com.tt.miniapp.view.webcore.BaseWebView.OnScrollListener
            public void onWebScrollChanged(int i, int i2, int i3, int i4) {
                NativeNestWebView.this.mAbsoluteLayout.onWebScrollChanged(i, i2, i3, i4);
                NativeNestWebView.this.mBackAbsoluteLayout.onWebScrollChanged(i, i2, i3, i4);
                AppbrandSinglePage page = NativeNestWebView.this.getPage();
                if (page != null) {
                    page.getTitleBar().setAutoTransparentModeOffset(i2);
                }
                RemoteDebugElements remoteDebugElements = NativeNestWebView.this.mElementsLayout;
                if (remoteDebugElements != null) {
                    remoteDebugElements.hideHighlight();
                }
            }

            @Override // com.tt.miniapp.view.webcore.BaseWebView.OnScrollListener
            public void onNativeViewBoundsChanged(int i, int i2, int i3, int i4, int i5) {
                NativeNestWebView.this.mBackAbsoluteLayout.onBoundsChanged(false, i, i2, i3, i4, i5);
            }
        });
        if (this.mAbsoluteLayout == null) {
            ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            AbsoluteLayout absoluteLayout = new AbsoluteLayout(this.miniAppContext, this.mWebView, 0);
            this.mAbsoluteLayout = absoluteLayout;
            addView(absoluteLayout, layoutParams);
        }
        if (this.mTopLayout == null) {
            ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            AbsoluteLayout absoluteLayout2 = new AbsoluteLayout(this.miniAppContext, this.mWebView, 2);
            this.mTopLayout = absoluteLayout2;
            addView(absoluteLayout2, layoutParams2);
        }
        if (this.mConsoleLayout == null) {
            ViewGroup.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
            ConsoleLayout consoleLayout = new ConsoleLayout(this.miniAppContext.getApplicationContext());
            this.mConsoleLayout = consoleLayout;
            addView(consoleLayout, layoutParams3);
        }
        if (((RemoteDebugManager) this.miniAppContext.getService(RemoteDebugManager.class)).getMIsRemoteDebug() && this.mElementsLayout == null) {
            ViewGroup.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -1);
            RemoteDebugElements remoteDebugElements = new RemoteDebugElements(getContext());
            this.mElementsLayout = remoteDebugElements;
            addView(remoteDebugElements, layoutParams4);
        }
        if (this.mBackAbsoluteLayout == null) {
            ViewGroup.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, -1);
            AbsoluteLayout absoluteLayout3 = new AbsoluteLayout(this.miniAppContext, this.mWebView, 1);
            this.mBackAbsoluteLayout = absoluteLayout3;
            addView(absoluteLayout3, 0, layoutParams5);
            String appId = this.miniAppContext.getAppInfo().getAppId();
            if (appId != null && HTTP.VERSION.equals(ComponentConfig.Companion.getDigTypeByAppIdAndInitSandwich(appId, this.mWebView))) {
                InterfaceC478180IiL digPluginManager = this.mWebView.getDigPluginManager();
                if (digPluginManager != null) {
                    digPluginManager.LIZ(this.mBackAbsoluteLayout);
                } else {
                    EventHelper.reportComponentError(null, "pluginManager is null", "");
                }
            }
        }
        if (this.mEventConsumedView == null) {
            this.mEventConsumedView = new View(getContext());
            addView(this.mEventConsumedView, 0, new FrameLayout.LayoutParams(-1, -1));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.mEventConsumedView, new View.OnTouchListener() { // from class: com.tt.miniapp.view.webcore.NativeNestWebView.4
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    BdpAppContextLogger log = NativeNestWebView.this.mApp.getLog();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mEventConsumedView#onTouch event=");
                    sb.append(motionEvent);
                    log.i("tma_NativeNestWebView", StringBuilderCache.release(sb));
                    return true;
                }
            });
        }
        if (this.mScroller == null) {
            this.mScroller = new WebViewScroller();
        }
    }

    public void animateScrollBy(int i, int i2) {
        this.mWebView.animateScrollBy(i, i2);
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public void dispatchKeyDown(int i, KeyEvent keyEvent) {
        this.mNativeComponentService.dispatchKeyDown(getWebViewId(), i, keyEvent);
    }

    public static boolean com_tt_miniapp_view_webcore_NativeNestWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(NativeNestWebView nativeNestWebView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(nativeNestWebView.com_tt_miniapp_view_webcore_NativeNestWebView__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, nativeNestWebView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.web8.NativeNestWebView", "com_tt_miniapp_view_webcore_NativeNestWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_tt_miniapp_view_webcore_NativeNestWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(NativeNestWebView nativeNestWebView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(nativeNestWebView.com_tt_miniapp_view_webcore_NativeNestWebView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, nativeNestWebView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.web8.NativeNestWebView", "com_tt_miniapp_view_webcore_NativeNestWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void forceStayForMills(long j, final boolean z, final Function0<Unit> function0) {
        clearForceStay();
        Chain<Object> chainCreate = Chain.create();
        chainCreate.runOnMain();
        Chain<N> map = chainCreate.map((ICnCall<Object, N>) new ICnCall<Object, Object>() { // from class: com.tt.miniapp.view.webcore.NativeNestWebView.6
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public Object call(Object obj, Flow flow) {
                NativeNestWebView.this.mWebView.setForceStay(z, function0);
                return null;
            }
        });
        map.LJIIJJI().LJIIJ(C478130IiG.LIZ);
        map.LJIIJJI().LJIIIIZZ = j;
        map.LJIIJJI().LJIIIIZZ().onMain();
        this.forceStayChain = map.certain((ICertainCall<N, N>) new ICertainCall() { // from class: com.tt.miniapp.view.webcore.NativeNestWebView.5
            @Override // com.bytedance.bdp.appbase.chain.ICertainCall
            public Object call(Object obj, Throwable th, Flow flow) {
                NativeNestWebView.this.mWebView.clearForceStay();
                return null;
            }
        }).start();
    }

    public NativeNestWebView(MiniAppContext miniAppContext, C0JCP c0jcp, NestWebView nestWebView, PageRouteParams pageRouteParams, AppbrandViewWindowBase.LoadingViewDelegate loadingViewDelegate) throws Exception {
        super(miniAppContext, c0jcp, nestWebView, pageRouteParams, loadingViewDelegate);
        this.keyboardStateList = new CopyOnWriteArrayList();
        this.mDownEvent = null;
        this.mTouchSlop = ViewConfiguration.getTouchSlop();
        this.mUpdatePageLiftLayoutAttachOffset = false;
        this.mWebView.bindIRender(this);
        c0jcp.LIZLLL = getRenderViewId();
        c0jcp.LJFF = this;
        initBase(getContext());
        this.mNativeComponentService = (NativeComponentService) miniAppContext.getService(NativeComponentService.class);
        ((WebViewManager) this.mApp.getService(WebViewManager.class)).addRender(this);
        this.inputKeyboardHelper = new InputKeyboardHelper(miniAppContext, nestWebView, nestWebView.isRenderInBrowserEnabled());
        BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.view.webcore.NativeNestWebView.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                NativeNestWebView nativeNestWebView = NativeNestWebView.this;
                nativeNestWebView.initView(nativeNestWebView.getContext());
                NativeNestWebView.this.logInfo("#initView(finish)");
            }
        });
    }
}
