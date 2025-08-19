package com.tt.miniapp.component.nativeview.livepreview.view;

import X.C0XNL;
import X.C2230191CAk;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.component.Event;
import com.tt.miniapp.component.awemeuser.AwemeUserModel;
import com.tt.miniapp.component.awemeuser.LivePreviewAwemeUserCardView;
import com.tt.miniapp.component.nativeview.api.ComponentPositionEntity;
import com.tt.miniapp.component.nativeview.api.LivePreviewWrap;
import com.tt.miniapp.component.nativeview.livepreview.LivePreviewComponent;
import com.tt.miniapp.component.nativeview.livepreview.controller.LivePreviewController;
import com.tt.miniapp.component.nativeview.livepreview.delegate.LivePlayerComponentDelegate;
import com.tt.miniapp.component.nativeview.livepreview.report.LivePreviewReporter;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS221S1100000_47;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes43.dex */
public final class LivePreviewView extends RelativeLayout {
    public static final Companion Companion = new Companion();
    public LivePreviewAwemeUserCardView awemeUserCardView;
    public final LivePreviewController controller;
    public EventSubscriber eventsSubscriber;
    public View followPanelLayout;
    public boolean isDestroyed;
    public final LivePlayerComponentDelegate livePlayerComponentDelegate;
    public View livePlayerView;
    public final LivePreviewComponent livePreviewComponent;
    public final LivePreviewReporter reporter;
    public ImageView soundView;
    public final AbsoluteLayout viewParent;
    public final LivePreviewWrap wrap;

    public static final class Companion {
    }

    public interface EventSubscriber {
        void onEvent(Event event);
    }

    public boolean com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final EventSubscriber getEventsSubscriber() {
        return this.eventsSubscriber;
    }

    public final LivePlayerComponentDelegate getLivePlayerComponentDelegate() {
        return this.livePlayerComponentDelegate;
    }

    public final LivePreviewComponent getLivePreviewComponent() {
        return this.livePreviewComponent;
    }

    public final AbsoluteLayout getViewParent() {
        return this.viewParent;
    }

    public final LivePreviewWrap getWrap() {
        return this.wrap;
    }

    public final void onPageResume() {
        LivePreviewAwemeUserCardView livePreviewAwemeUserCardView = this.awemeUserCardView;
        if (livePreviewAwemeUserCardView != null) {
            livePreviewAwemeUserCardView.onPageResume();
        }
    }

    public final void onDestroy() {
        this.isDestroyed = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.viewParent, this);
        LivePreviewAwemeUserCardView livePreviewAwemeUserCardView = this.awemeUserCardView;
        if (livePreviewAwemeUserCardView != null) {
            livePreviewAwemeUserCardView.onDestroy();
        }
        this.controller.destroy();
    }

    public final AwemeUserModel makeAwemeUserModel() {
        AppbrandSinglePage currentPage;
        BdpTitleBar titleBar;
        AwemeUserModel awemeUserModel = new AwemeUserModel();
        awemeUserModel.hasFixedPosition = true;
        awemeUserModel.fixedPosition = true;
        awemeUserModel.hasFixed = true;
        awemeUserModel.fixed = true;
        awemeUserModel.hasPosition = true;
        ComponentPositionEntity componentPositionEntity = new ComponentPositionEntity();
        awemeUserModel.position = componentPositionEntity;
        componentPositionEntity.width = WindowAdapterUtil.getScreenAvailableWidth(this.viewParent.mAppContext.getCurrentActivity()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        awemeUserModel.position.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int screenHeight = UIUtils.getScreenHeight(getContext());
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) this.livePreviewComponent.getMiniAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        BdpTitleBar.Style style = null;
        if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null && (titleBar = currentPage.getTitleBar()) != null) {
            style = titleBar.getStyle();
        }
        if (style != BdpTitleBar.Style.CUSTOM) {
            screenHeight -= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        awemeUserModel.position.left = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        ComponentPositionEntity componentPositionEntity2 = awemeUserModel.position;
        componentPositionEntity2.top = (screenHeight - componentPositionEntity2.height) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 46, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return awemeUserModel;
    }

    public final void setEventsSubscriber(EventSubscriber eventSubscriber) {
        Intrinsics.checkNotNullParameter(eventSubscriber, "<set-?>");
        this.eventsSubscriber = eventSubscriber;
    }

    public final void subscribeEvents(EventSubscriber eventSubscriber) {
        Intrinsics.checkNotNullParameter(eventSubscriber, "eventSubscriber");
        this.eventsSubscriber = eventSubscriber;
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (this.isDestroyed) {
            return;
        }
        this.livePlayerView = view;
        this.controller.request(this.wrap);
    }

    public final void showFollowPanel(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showFollowPanel, uid:");
        sb.append(uid);
        BdpLogger.d("api_LivePreviewView", StringBuilderCache.release(sb));
        BdpPool.runOnMain(new ALambdaS221S1100000_47(this, uid, 17));
    }

    public final void showLivePreviewPanel(C2230191CAk data) {
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showLivePreviewPanel, previewurl = ");
        sb.append(data.LIZIZ);
        sb.append(", roomurl = ");
        sb.append(data.LIZ);
        BdpLogger.d("api_LivePreviewView", StringBuilderCache.release(sb));
        BdpPool.runOnMain(new ALambdaS572S0200000_47(this, data, 43));
    }

    public final void onSoundViewClick(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("soundView click, mute: ");
        sb.append(z);
        BdpLogger.i("api_LivePreviewView", StringBuilderCache.release(sb));
        this.livePlayerComponentDelegate.setMuteState(z);
        if (z) {
            ImageView imageView = this.soundView;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f084693);
            }
        } else {
            ImageView imageView2 = this.soundView;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.__res_0x7f084694);
            }
        }
        ImageView imageView3 = this.soundView;
        if (imageView3 != null) {
            imageView3.setTag(R.id.q4m, Boolean.valueOf(z));
        }
        this.reporter.reportLivePreviewClick("volume");
    }

    public final void dispatchKeyDown(int i, KeyEvent keyEvent) {
        if (i == 24) {
            BdpLogger.i("api_LivePreviewView", "dispatchKeyDown: KEYCODE_VOLUME_UP");
            if (this.soundView != null) {
                onSoundViewClick(false);
            }
        }
    }

    public static boolean com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LivePreviewView livePreviewView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(livePreviewView.com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, livePreviewView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.livepreview.v.liv221", "com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePreviewView(AbsoluteLayout viewParent, LivePreviewComponent livePreviewComponent, LivePreviewWrap wrap, LivePlayerComponentDelegate livePlayerComponentDelegate) {
        super(viewParent.getContext());
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(livePreviewComponent, "livePreviewComponent");
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        Intrinsics.checkNotNullParameter(livePlayerComponentDelegate, "livePlayerComponentDelegate");
        this.viewParent = viewParent;
        this.livePreviewComponent = livePreviewComponent;
        this.wrap = wrap;
        this.livePlayerComponentDelegate = livePlayerComponentDelegate;
        this.eventsSubscriber = new EventSubscriber() { // from class: com.tt.miniapp.component.nativeview.livepreview.view.LivePreviewView$eventsSubscriber$1
            @Override // com.tt.miniapp.component.nativeview.livepreview.view.LivePreviewView.EventSubscriber
            public void onEvent(Event event) {
                Intrinsics.checkNotNullParameter(event, "event");
            }
        };
        this.controller = new LivePreviewController(this);
        this.reporter = new LivePreviewReporter(livePreviewComponent.getMiniAppContext());
    }
}
