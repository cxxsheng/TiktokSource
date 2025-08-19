package com.tt.miniapphost.ad.flow.ui;

import X.C0XNL;
import X.C2227061BzJ;
import X.C2227071BzK;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.bdp.appbase.json.JsonFieldConstraintException;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.tt.miniapp.ad.model.AbsFlowAdResult;
import com.tt.miniapp.ad.model.AdResultModel;
import com.tt.miniapp.ad.model.AdType;
import com.tt.miniapp.ad.model.FlowAdState;
import com.tt.miniapp.ad.model.FlowAdViewState;
import com.tt.miniapp.ad.service.AdEventService;
import com.tt.miniapp.ad.service.FlowAdInsertData;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.miniapp.view.webcore.NativeNestWebView;
import com.tt.miniapphost.ad.flow.domain.model.FlowAdResult;
import com.tt.miniapphost.ad.flow.domain.model.FlowAdViewModel;
import com.tt.miniapphost.ad.flow.domain.model.OnFlowAdResult;
import com.tt.miniapphost.ad.flow.host.FlowAdComponent;
import com.tt.miniapphost.ad.flow.host.FlowAdService;
import com.tt.miniapphost.ad.flow.util.EventHelper;
import com.tt.miniapphost.ad.flow.util.FlowAdSettingsHelper;
import com.tt.option.ext.WebEventCallback;
import defpackage.v2;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS157S0110000_47;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class FlowAdContainer extends FrameLayout {
    public static final Companion Companion = new Companion();
    public FlowAdResult adView;
    public final MiniAppContext appContext;
    public final FlowAdComponent component;
    public final AbsoluteLayout container;
    public final String flowAdId;
    public boolean forceStayTriggered;
    public ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener;
    public Integer lastCenterX;
    public Integer lastCenterY;
    public int lastDirection;
    public FlowAdViewState lastFlowAdState;
    public FlowAdViewModel mFlowAdViewModel;
    public NativeNestWebView pageRender;
    public String scrollContainerType;
    public boolean shouldSendRebound;

    public static final class Companion {
    }

    public boolean com_tt_miniapphost_ad_flow_ui_FlowAdContainer__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapphost_ad_flow_ui_FlowAdContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final MiniAppContext getAppContext() {
        return this.appContext;
    }

    public final FlowAdComponent getComponent() {
        return this.component;
    }

    public final AbsoluteLayout getContainer() {
        return this.container;
    }

    public final String getFlowAdId() {
        return this.flowAdId;
    }

    public final String getScrollContainerType() {
        return this.scrollContainerType;
    }

    public final void onPause() {
        unregisterPositionObserver();
        leaveScreen();
    }

    private final void unregisterPositionObserver() {
        if (this.globalLayoutListener != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(getViewTreeObserver(), this.globalLayoutListener);
            this.globalLayoutListener = null;
        }
    }

    public final void onDestroy() {
        unregisterPositionObserver();
        this.lastFlowAdState = null;
        this.forceStayTriggered = false;
        this.pageRender = null;
        FlowAdResult flowAdResult = this.adView;
        if (flowAdResult != null) {
            flowAdResult.onDismiss();
            FlowAdResult flowAdResult2 = this.adView;
            if (flowAdResult2 != null) {
                flowAdResult2.release();
            }
            this.adView = null;
        }
    }

    public final void onResume() {
        if (this.lastFlowAdState == FlowAdViewState.ViewDisappear) {
            if (isViewFullyVisible()) {
                viewFullyAppear();
            }
            reachMidLine(false);
        }
        if (this.adView != null) {
            registerPositionObserver();
        }
    }

    public final void leaveScreen() {
        AbsFlowAdResult.Source source;
        boolean z;
        FlowAdResult flowAdResult = this.adView;
        if (flowAdResult != null) {
            flowAdResult.onDismiss();
        }
        if (this.lastFlowAdState == FlowAdViewState.ViewAppear) {
            FlowAdViewState flowAdViewState = FlowAdViewState.ViewDisappear;
            FlowAdResult flowAdResult2 = this.adView;
            if (flowAdResult2 != null) {
                source = flowAdResult2.getSource();
            } else {
                source = null;
            }
            if (source == AbsFlowAdResult.Source.PRELOAD) {
                z = true;
            } else {
                z = false;
            }
            onFlowAdViewChange(flowAdViewState, z);
            this.lastFlowAdState = flowAdViewState;
        }
    }

    public final void viewFullyAppear() {
        AbsFlowAdResult.Source source;
        boolean z;
        if (FlowAdSettingsHelper.INSTANCE.getEnablePlayWhenDisplay()) {
            FlowAdViewState flowAdViewState = this.lastFlowAdState;
            FlowAdViewState flowAdViewState2 = FlowAdViewState.ViewAppear;
            if (flowAdViewState != flowAdViewState2) {
                FlowAdResult flowAdResult = this.adView;
                if (flowAdResult != null) {
                    flowAdResult.onShow();
                }
                FlowAdResult flowAdResult2 = this.adView;
                if (flowAdResult2 != null) {
                    source = flowAdResult2.getSource();
                } else {
                    source = null;
                }
                if (source == AbsFlowAdResult.Source.PRELOAD) {
                    z = true;
                } else {
                    z = false;
                }
                onFlowAdViewChange(flowAdViewState2, z);
                this.lastFlowAdState = flowAdViewState2;
            }
        }
    }

    private final boolean isViewFullyVisible() {
        RealtimeDeviceInfo.ScreenInfo screenInfo = ((DeviceInfoService) this.appContext.getService(DeviceInfoService.class)).getRealtimeDeviceInfo().getScreenInfo();
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), screenInfo.getScreenWidth());
        int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), screenInfo.getScreenHeight());
        if (getTop() >= 0 && getBottom() <= iDip2Px2 && getLeft() >= 0 && getRight() <= iDip2Px) {
            return true;
        }
        return false;
    }

    public final void registerPositionObserver() {
        if (this.pageRender == null) {
            BdpLogger.e("FlowAdContainer", "pageRender is null, no position observer registered");
            return;
        }
        final RealtimeDeviceInfo.ScreenInfo screenInfo = ((DeviceInfoService) this.appContext.getService(DeviceInfoService.class)).getRealtimeDeviceInfo().getScreenInfo();
        final int iDip2Px = (int) UIUtils.dip2Px(getContext(), screenInfo.getScreenWidth());
        final int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), screenInfo.getScreenHeight());
        final int iDip2Px3 = (int) UIUtils.dip2Px(getContext(), screenInfo.getSafeArea().getWidth() / 2);
        final int iDip2Px4 = (int) UIUtils.dip2Px(getContext(), (screenInfo.getSafeArea().getTop() + screenInfo.getSafeArea().getBottom()) / 2.0f);
        final IntRange intRangeUntil = RangesKt___RangesKt.until(iDip2Px3 - 8, iDip2Px3 + 8);
        final IntRange intRangeUntil2 = RangesKt___RangesKt.until(iDip2Px4 - 8, iDip2Px4 + 8);
        if (this.globalLayoutListener != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(getViewTreeObserver(), this.globalLayoutListener);
            this.globalLayoutListener = null;
        }
        this.globalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tt.miniapphost.ad.flow.ui.FlowAdContainer.registerPositionObserver.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                FlowAdContainer flowAdContainer = FlowAdContainer.this;
                if (flowAdContainer.adView != null) {
                    if (flowAdContainer.getBottom() >= 0 && FlowAdContainer.this.getTop() <= iDip2Px2 && FlowAdContainer.this.getLeft() <= iDip2Px && FlowAdContainer.this.getRight() >= 0) {
                        if (FlowAdContainer.this.getBottom() < iDip2Px2 && FlowAdContainer.this.getTop() > 0 && FlowAdContainer.this.getLeft() < iDip2Px && FlowAdContainer.this.getRight() > 0) {
                            FlowAdContainer.this.viewFullyAppear();
                        }
                    } else {
                        FlowAdContainer.this.leaveScreen();
                    }
                }
                if (FlowAdContainer.this.pageRender != null) {
                    Rect rect = new Rect();
                    FlowAdContainer.this.getGlobalVisibleRect(rect);
                    BdpLogger.d("FlowAdComponent", "screen=[" + iDip2Px + ',' + iDip2Px2 + "], viewPosition=[" + FlowAdContainer.this.getLeft() + ',' + FlowAdContainer.this.getTop() + ',' + FlowAdContainer.this.getRight() + ',' + FlowAdContainer.this.getBottom() + "], viewHeight=" + FlowAdContainer.this.getHeight() + ", rectPosition=[" + rect.left + ',' + rect.top + ',' + rect.right + ',' + rect.bottom + "], rectWidth=" + rect.width() + ", rectHeight=" + rect.height());
                    if (FlowAdContainer.this.getTop() < iDip2Px2 && FlowAdContainer.this.getBottom() > 0 && FlowAdContainer.this.getLeft() < iDip2Px && FlowAdContainer.this.getRight() > 0) {
                        int left = (FlowAdContainer.this.getLeft() + FlowAdContainer.this.getRight()) / 2;
                        int top = ((FlowAdContainer.this.getTop() + FlowAdContainer.this.getBottom()) / 2) + ((int) UIUtils.dip2Px(FlowAdContainer.this.getContext(), screenInfo.getStatusBarHeight()));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("lastCenterY=");
                        sb.append(FlowAdContainer.this.lastCenterY);
                        sb.append(", currentCenterY=");
                        sb.append(top);
                        sb.append(", midLineY=");
                        sb.append(iDip2Px4);
                        sb.append(", midYRange=");
                        sb.append(intRangeUntil2);
                        sb.append(", lastCenterX=");
                        sb.append(FlowAdContainer.this.lastCenterX);
                        sb.append(", currentCenterX=");
                        sb.append(left);
                        sb.append(", midLineX=");
                        sb.append(iDip2Px3);
                        sb.append(", midXRange=");
                        sb.append(intRangeUntil);
                        BdpLogger.d("FlowAdComponent", StringBuilderCache.release(sb));
                        Integer num = FlowAdContainer.this.lastCenterY;
                        if (num != null) {
                            Intrinsics.checkNotNull(num);
                            if (num.intValue() < top) {
                                Integer num2 = FlowAdContainer.this.lastCenterY;
                                Intrinsics.checkNotNull(num2);
                                int iIntValue = num2.intValue();
                                int i = iDip2Px4;
                                if (iIntValue <= i && top > i) {
                                    Integer num3 = FlowAdContainer.this.lastCenterY;
                                    Intrinsics.checkNotNull(num3);
                                    if (Math.abs(num3.intValue() - top) > 12) {
                                        BdpLogger.d("FlowAdComponent", "move down reach midLine");
                                        FlowAdContainer.this.reachMidLine(true);
                                    }
                                }
                            } else {
                                Integer num4 = FlowAdContainer.this.lastCenterY;
                                Intrinsics.checkNotNull(num4);
                                if (num4.intValue() > top) {
                                    Integer num5 = FlowAdContainer.this.lastCenterY;
                                    Intrinsics.checkNotNull(num5);
                                    int iIntValue2 = num5.intValue();
                                    int i2 = iDip2Px4;
                                    if (iIntValue2 >= i2 && top < i2) {
                                        Integer num6 = FlowAdContainer.this.lastCenterY;
                                        Intrinsics.checkNotNull(num6);
                                        if (Math.abs(num6.intValue() - top) > 12) {
                                            BdpLogger.d("FlowAdComponent", "move up reach midLine");
                                            FlowAdContainer.this.reachMidLine(true);
                                        }
                                    }
                                }
                            }
                        }
                        Integer num7 = FlowAdContainer.this.lastCenterX;
                        if (num7 != null) {
                            Intrinsics.checkNotNull(num7);
                            if (num7.intValue() < left) {
                                Integer num8 = FlowAdContainer.this.lastCenterX;
                                Intrinsics.checkNotNull(num8);
                                int iIntValue3 = num8.intValue();
                                int i3 = iDip2Px3;
                                if (iIntValue3 <= i3 && left > i3) {
                                    Integer num9 = FlowAdContainer.this.lastCenterX;
                                    Intrinsics.checkNotNull(num9);
                                    if (Math.abs(num9.intValue() - left) > 12) {
                                        BdpLogger.d("FlowAdComponent", "move right reach midLine");
                                        FlowAdContainer.this.reachMidLine(true);
                                    }
                                }
                            } else {
                                Integer num10 = FlowAdContainer.this.lastCenterX;
                                Intrinsics.checkNotNull(num10);
                                if (num10.intValue() > left) {
                                    Integer num11 = FlowAdContainer.this.lastCenterX;
                                    Intrinsics.checkNotNull(num11);
                                    int iIntValue4 = num11.intValue();
                                    int i4 = iDip2Px3;
                                    if (iIntValue4 >= i4 && left < i4) {
                                        Integer num12 = FlowAdContainer.this.lastCenterX;
                                        Intrinsics.checkNotNull(num12);
                                        if (Math.abs(num12.intValue() - left) > 12) {
                                            BdpLogger.d("FlowAdComponent", "move left reach midLine");
                                            FlowAdContainer.this.reachMidLine(true);
                                        }
                                    }
                                }
                            }
                        }
                        int first = intRangeUntil2.getFirst();
                        if (top <= intRangeUntil2.getLast() && first <= top) {
                            int first2 = intRangeUntil.getFirst();
                            if (left <= intRangeUntil.getLast() && first2 <= left) {
                                BdpLogger.d("FlowAdComponent", "meet midline");
                                FlowAdContainer.this.reachMidLine(false);
                            }
                        }
                        FlowAdContainer.this.lastCenterY = Integer.valueOf(top);
                        FlowAdContainer.this.lastCenterX = Integer.valueOf(left);
                    }
                }
            }
        };
        BdpLogger.d("FlowAdComponent", "registerPositionObserver");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), this.globalLayoutListener);
    }

    public final void setScrollContainerType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scrollContainerType = str;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 2) {
            return false;
        }
        return super.dispatchTouchEvent(ev);
    }

    public final void reachMidLine(boolean z) {
        AbsFlowAdResult.Source source;
        boolean z2;
        AdType type = null;
        if (!FlowAdSettingsHelper.INSTANCE.getEnablePlayWhenDisplay()) {
            FlowAdResult flowAdResult = this.adView;
            if (flowAdResult != null) {
                flowAdResult.onShow();
            }
            FlowAdViewState flowAdViewState = this.lastFlowAdState;
            FlowAdViewState flowAdViewState2 = FlowAdViewState.ViewAppear;
            if (flowAdViewState != flowAdViewState2) {
                FlowAdResult flowAdResult2 = this.adView;
                if (flowAdResult2 != null) {
                    source = flowAdResult2.getSource();
                } else {
                    source = null;
                }
                if (source == AbsFlowAdResult.Source.PRELOAD) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                onFlowAdViewChange(flowAdViewState2, z2);
                this.lastFlowAdState = flowAdViewState2;
            }
        }
        FlowAdResult flowAdResult3 = this.adView;
        if (flowAdResult3 != null) {
            type = flowAdResult3.getType();
        }
        if (type == AdType.APP_FLOW_AD_FORCE && !this.forceStayTriggered) {
            disableScroll(z);
        }
    }

    private final void disableScroll(boolean z) {
        AbsFlowAdResult.Source source;
        boolean z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disableScroll, sendBlockEvent=");
        sb.append(z);
        sb.append(", containerType=");
        sb.append(this.scrollContainerType);
        BdpLogger.i("FlowAdComponent", StringBuilderCache.release(sb));
        this.forceStayTriggered = true;
        FlowAdViewState flowAdViewState = FlowAdViewState.Block;
        FlowAdResult flowAdResult = this.adView;
        if (flowAdResult != null) {
            source = flowAdResult.getSource();
        } else {
            source = null;
        }
        if (source == AbsFlowAdResult.Source.PRELOAD) {
            z2 = true;
        } else {
            z2 = false;
        }
        onFlowAdViewChange(flowAdViewState, z2);
        NativeNestWebView nativeNestWebView = this.pageRender;
        if (nativeNestWebView != null) {
            Intrinsics.checkNotNull(nativeNestWebView);
            nativeNestWebView.forceStayForMills(FlowAdSettingsHelper.INSTANCE.getFlowAdMaxForceStayMills(), z, new ALambdaS157S0110000_47(z, this, 1));
            if (z && !this.shouldSendRebound) {
                BdpPool.postMain(200L, new ALambdaS878S0100000_47(this, 325));
                return;
            }
            return;
        }
        BdpLogger.e("FlowAdComponent", "page render is null, disableScroll failed");
    }

    public static boolean com_tt_miniapphost_ad_flow_ui_FlowAdContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(FlowAdContainer flowAdContainer, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(flowAdContainer.com_tt_miniapphost_ad_flow_ui_FlowAdContainer__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, flowAdContainer);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.min1.ad.flo.ui.FlowAdContainer", "com_tt_miniapphost_ad_flow_ui_FlowAdContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void onFlowAdViewChange(FlowAdViewState flowAdViewState, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFlowAdViewChange, state=");
        sb.append(flowAdViewState);
        sb.append(", isPreload=");
        sb.append(z);
        BdpLogger.i("FlowAdContainer", StringBuilderCache.release(sb));
        C2227071BzK c2227071BzK = new C2227071BzK();
        c2227071BzK.LIZ.put("componentId", this.flowAdId);
        c2227071BzK.LIZ.put("state", flowAdViewState.getValue());
        c2227071BzK.LIZ.put("isPreload", Boolean.valueOf(z));
        JSONObject json = new BdpCpApiInvokeParam(c2227071BzK.LIZ).toJson().toJson();
        FlowAdComponent flowAdComponent = this.component;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "msg.toString()");
        flowAdComponent.publishEventToJscAndWebView("onFlowAdViewChange", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public final void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
        String str = "";
        String strOptString = updateProperties.optString("scrollContainerType", "");
        if (strOptString != null) {
            str = strOptString;
        }
        this.scrollContainerType = str;
        if (CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"scrollView", "swiper"}).contains(this.scrollContainerType)) {
            this.shouldSendRebound = true;
        }
        FlowAdViewModel flowAdViewModel = this.mFlowAdViewModel;
        if (flowAdViewModel == null) {
            EventHelper.INSTANCE.callbackFailure(webEventCallback, 1003, 10402, "internal error", 91, "F");
            return;
        }
        if (flowAdViewModel.update(updateProperties)) {
            FlowAdViewModel flowAdViewModel2 = this.mFlowAdViewModel;
            if (flowAdViewModel2 == null) {
                EventHelper.INSTANCE.callbackFailure(webEventCallback, 1001, 10402, "update failed", 1, "F");
                return;
            }
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
            try {
                String str2 = flowAdViewModel2.backgroundColor;
                if (str2 != null) {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.min1.ad.flo.ui.FlowAdContainer", "ouv", "java/lang/Exception", ProfileManager.VERSION);
            }
            setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            requestLayout();
            EventHelper.INSTANCE.callbackSuccess(webEventCallback, this.component.getComponentId(), flowAdViewModel2.width, flowAdViewModel2.height);
            return;
        }
        EventHelper.INSTANCE.callbackFailure(webEventCallback, 1001, 20000, "update failed", 1, "D");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Class, java.lang.Class<com.tt.miniapp.ad.service.AdEventService>] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.tt.option.ext.WebEventCallback] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.tt.option.ext.WebEventCallback] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public final void onCreateView(ParamsProvider paramsProvider, WebEventCallback webEventCallback) {
        final WebEventCallback webEventCallback2;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        AbsoluteLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(paramsProvider, "paramsProvider");
        this.container.addView(this, new FrameLayout.LayoutParams(-1, -1));
        ?? r1 = AdEventService.class;
        final AdEventService adEventService = (AdEventService) BdpManager.getInst().getService(r1);
        try {
            try {
                r1 = webEventCallback;
                FlowAdViewModel flowAdViewModel = new FlowAdViewModel(paramsProvider);
                this.mFlowAdViewModel = flowAdViewModel;
                ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
                AbsoluteLayout.LayoutParams layoutParams3 = null;
                if ((layoutParams2 instanceof AbsoluteLayout.LayoutParams) && (layoutParams = (AbsoluteLayout.LayoutParams) layoutParams2) != null) {
                    if (flowAdViewModel.hasPosition) {
                        ((ViewGroup.LayoutParams) layoutParams).width = flowAdViewModel.width;
                        ((ViewGroup.LayoutParams) layoutParams).height = flowAdViewModel.height;
                        int webScrollX = flowAdViewModel.left;
                        int webScrollY = flowAdViewModel.top;
                        if (!flowAdViewModel.isInScrollView && !flowAdViewModel.isFixed) {
                            webScrollX -= this.container.getWebScrollX();
                            webScrollY -= this.container.getWebScrollY();
                        }
                        layoutParams.x = webScrollX;
                        layoutParams.y = webScrollY;
                        if (flowAdViewModel.hasZIndex) {
                            layoutParams.zIndex = flowAdViewModel.zIndex;
                        }
                        if (flowAdViewModel.hasFixed) {
                            layoutParams.isFixed = flowAdViewModel.isFixed;
                        }
                    }
                    layoutParams3 = layoutParams;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams3);
                try {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(flowAdViewModel.backgroundColor);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.min1.ad.flo.ui.FlowAdContainer", "ocv", "java/lang/Exception", ProfileManager.VERSION);
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
                }
                setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                requestLayout();
                webEventCallback2 = r1;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.min1.ad.flo.ui.FlowAdContainer", "ocv", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("FlowAdComponent", th);
                webEventCallback2 = r1;
                if (r1 != 0) {
                    r1.invokeHandler(CallbackDataHelper.buildInternalError("insertFlowAd", "unknown error").toString());
                    webEventCallback2 = r1;
                }
            }
        } catch (JsonFieldConstraintException e2) {
            CatcherTrace.reportThrowable(e2, "c.tt.min1.ad.flo.ui.FlowAdContainer", "ocv", "com/bytedance/bdp/appbase/json/JsonFieldConstraintException", ProfileManager.VERSION);
            BdpLogger.e("FlowAdComponent", e2);
            webEventCallback2 = r1;
            if (r1 != 0) {
                r1.invokeHandler(CallbackDataHelper.buildInternalError("insertFlowAd", "flowAd model parse fail").toString());
                webEventCallback2 = r1;
            }
        }
        String str = "";
        final String strOptString = paramsProvider.optString("unitId", "");
        if (!FlowAdSettingsHelper.INSTANCE.getOpen()) {
            BdpLogger.e("FlowAdComponent", "flow ad is disabled");
            if (webEventCallback2 != null) {
                webEventCallback2.invokeHandler(ApiCallbackData.Builder.Companion.createFail("insertFlowAd", "flow ad is disabled", 21101, 5, "F").build().toString());
            }
            adEventService.flowAdInsert(new FlowAdInsertData(this.appContext, "no_request", strOptString, this.flowAdId, false, 5, "flow ad is disabled"));
            return;
        }
        FlowAdService flowAdService = (FlowAdService) this.appContext.getService(FlowAdService.class);
        if (strOptString != null) {
            str = strOptString;
        }
        Pair<AdType, AdResultModel> pairCheckAdUnitId = flowAdService.checkAdUnitId(str);
        if (!pairCheckAdUnitId.getSecond().isValid) {
            MiniAppContext miniAppContext = this.appContext;
            String str2 = this.flowAdId;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("adUnitId is invalid: ");
            sb.append(pairCheckAdUnitId.getSecond().message);
            adEventService.flowAdInsert(new FlowAdInsertData(miniAppContext, "no_request", strOptString, str2, false, 2, StringBuilderCache.release(sb)));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("adUnitId is invalid: ");
            sb2.append(pairCheckAdUnitId.getSecond().message);
            BdpLogger.e("FlowAdComponent", StringBuilderCache.release(sb2));
            if (webEventCallback2 != null) {
                ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
                String str3 = pairCheckAdUnitId.getSecond().message;
                Intrinsics.checkNotNullExpressionValue(str3, "adUnitIdCheckRes.second.message");
                int i = pairCheckAdUnitId.getSecond().code;
                String str4 = pairCheckAdUnitId.getSecond().errType;
                Intrinsics.checkNotNullExpressionValue(str4, "adUnitIdCheckRes.second.errType");
                webEventCallback2.invokeHandler(companion.createFail("insertFlowAd", str3, i, 2, str4).build().toString());
                return;
            }
            return;
        }
        if (strOptString == null) {
            BdpLogger.e("FlowAdComponent", "adUnitId is null");
        } else {
            ((FlowAdService) this.appContext.getService(FlowAdService.class)).getAd(this.appContext.getCurrentActivity(), strOptString, MapsKt__MapsKt.emptyMap(), LiveAudienceAvatarConfig.DEFAULT, new OnFlowAdResult() { // from class: com.tt.miniapphost.ad.flow.ui.FlowAdContainer.onCreateView.1
                @Override // com.tt.miniapphost.ad.flow.domain.model.OnFlowAdResult
                public void onSuccess(FlowAdResult res) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(res, "res");
                    boolean z2 = true;
                    BdpLogger.d("FlowAdContainer", "get ad success");
                    FlowAdContainer flowAdContainer = FlowAdContainer.this;
                    flowAdContainer.adView = res;
                    flowAdContainer.registerPositionObserver();
                    FlowAdContainer flowAdContainer2 = FlowAdContainer.this;
                    FlowAdResult flowAdResult = flowAdContainer2.adView;
                    Intrinsics.checkNotNull(flowAdResult);
                    flowAdContainer2.addView(flowAdResult.getView());
                    adEventService.flowAdInsert(new FlowAdInsertData(FlowAdContainer.this.getAppContext(), res.getSource().getValue(), strOptString, FlowAdContainer.this.getFlowAdId(), true, 0, "success"));
                    FlowAdContainer flowAdContainer3 = FlowAdContainer.this;
                    FlowAdViewState flowAdViewState = FlowAdViewState.Load;
                    if (res.getSource() == AbsFlowAdResult.Source.PRELOAD) {
                        z = true;
                    } else {
                        z = false;
                    }
                    flowAdContainer3.onFlowAdViewChange(flowAdViewState, z);
                    WebEventCallback webEventCallback3 = webEventCallback2;
                    if (webEventCallback3 != null) {
                        ApiCallbackData.Builder.Companion companion2 = ApiCallbackData.Builder.Companion;
                        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                        if (res.getType() != AdType.APP_FLOW_AD_FORCE) {
                            z2 = false;
                        }
                        sandboxJsonObject.put("forceBlock", Boolean.valueOf(z2));
                        webEventCallback3.invokeHandler(companion2.createOk("insertFlowAd", sandboxJsonObject).toString());
                    }
                }

                @Override // com.bytedance.android.ad.rewarded.api.OnJsEventListener
                public void onEvent(String event, JSONObject jSONObject) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    boolean z = true;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("receive flowAd event=");
                    sb3.append(event);
                    BdpLogger.i("FlowAdContainer", StringBuilderCache.release(sb3));
                    if (Intrinsics.areEqual(event, "on_force_watch_finish")) {
                        FlowAdContainer flowAdContainer = FlowAdContainer.this;
                        flowAdContainer.forceStayTriggered = true;
                        NativeNestWebView nativeNestWebView = flowAdContainer.pageRender;
                        if (nativeNestWebView != null) {
                            nativeNestWebView.clearForceStay();
                        }
                        FlowAdContainer flowAdContainer2 = FlowAdContainer.this;
                        FlowAdResult flowAdResult = flowAdContainer2.adView;
                        if (flowAdResult != null) {
                            FlowAdViewState flowAdViewState = FlowAdViewState.Resume;
                            if (flowAdResult.getSource() != AbsFlowAdResult.Source.PRELOAD) {
                                z = false;
                            }
                            flowAdContainer2.onFlowAdViewChange(flowAdViewState, z);
                            FlowAdContainer flowAdContainer3 = FlowAdContainer.this;
                            FlowAdResult flowAdResult2 = flowAdContainer3.adView;
                            Intrinsics.checkNotNull(flowAdResult2);
                            FlowAdContainer.onFlowAdStateChange$default(flowAdContainer3, flowAdResult2.getSource(), FlowAdState.CountDownEnd, null, null, null, 28, null);
                        }
                    }
                }

                @Override // com.tt.miniapphost.ad.flow.domain.model.OnFlowAdResult
                public void onFail(AbsFlowAdResult.Source source, Integer num, String str5) {
                    int iIntValue;
                    String str6;
                    Intrinsics.checkNotNullParameter(source, "source");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("get ad fail, errorCode: ");
                    sb3.append(num);
                    sb3.append(", errorMsg: ");
                    sb3.append(str5);
                    BdpLogger.e("FlowAdContainer", StringBuilderCache.release(sb3));
                    AdEventService adEventService2 = adEventService;
                    MiniAppContext appContext = FlowAdContainer.this.getAppContext();
                    String value = source.getValue();
                    String str7 = strOptString;
                    String flowAdId = FlowAdContainer.this.getFlowAdId();
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 8;
                    }
                    if (str5 == null) {
                        str6 = "get flow ad fail";
                    } else {
                        str6 = str5;
                    }
                    adEventService2.flowAdInsert(new FlowAdInsertData(appContext, value, str7, flowAdId, false, iIntValue, str6));
                    WebEventCallback webEventCallback3 = webEventCallback2;
                    if (webEventCallback3 != null) {
                        ApiCallbackData.Builder.Companion companion2 = ApiCallbackData.Builder.Companion;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("request ad data fail:");
                        sb4.append(str5);
                        sb4.append(",server code=");
                        sb4.append(num);
                        webEventCallback3.invokeHandler(companion2.createFail("insertFlowAd", StringBuilderCache.release(sb4), 21101, 3, "F").build().toString());
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowAdContainer(MiniAppContext appContext, AbsoluteLayout container, FlowAdComponent component, String flowAdId) {
        NativeNestWebView nativeNestWebView;
        super(appContext.getApplicationContext());
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(flowAdId, "flowAdId");
        this.appContext = appContext;
        this.container = container;
        this.component = component;
        this.flowAdId = flowAdId;
        this.scrollContainerType = "";
        BaseRenderView currentPageRenderer = ((MiniAppViewService) appContext.getService(MiniAppViewService.class)).getMiniAppView().getViewWindowRoot().getCurrentPageRenderer();
        if (currentPageRenderer instanceof NativeNestWebView) {
            nativeNestWebView = (NativeNestWebView) currentPageRenderer;
        } else {
            nativeNestWebView = null;
        }
        this.pageRender = nativeNestWebView;
    }

    private final void onFlowAdStateChange(AbsFlowAdResult.Source source, FlowAdState flowAdState, String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFlowAdStateChange, source=");
        sb.append(source);
        sb.append(", state=");
        sb.append(flowAdState);
        BdpLogger.i("FlowAdContainer", StringBuilderCache.release(sb));
        C2227061BzJ c2227061BzJ = new C2227061BzJ();
        c2227061BzJ.LIZ.put("componentId", this.flowAdId);
        c2227061BzJ.LIZ.put("source", source.getValue());
        c2227061BzJ.LIZ.put("state", flowAdState.getValue());
        if (str != null) {
            c2227061BzJ.LIZ.put("errorCode", str);
        }
        if (str2 != null) {
            c2227061BzJ.LIZ.put("errorType", str2);
        }
        if (str3 != null) {
            c2227061BzJ.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str3);
        }
        JSONObject json = new BdpCpApiInvokeParam(c2227061BzJ.LIZ).toJson().toJson();
        FlowAdComponent flowAdComponent = this.component;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "msg.toString()");
        flowAdComponent.publishEventToJscAndWebView("onFlowAdStateChange", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public static /* synthetic */ void onFlowAdStateChange$default(FlowAdContainer flowAdContainer, AbsFlowAdResult.Source source, FlowAdState flowAdState, String str, String str2, String str3, int i, Object obj) {
        String str4 = str2;
        String str5 = str;
        String str6 = null;
        if ((i & 4) != 0) {
            str5 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) == 0) {
            str6 = str3;
        }
        flowAdContainer.onFlowAdStateChange(source, flowAdState, str5, str4, str6);
    }
}
