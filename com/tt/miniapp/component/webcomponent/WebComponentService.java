package com.tt.miniapp.component.webcomponent;

import X.C0XNL;
import android.app.Application;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.NativeDimenUtil;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.InputMethodUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.keyboarddetect.IKeyboardObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.textarea.ConfirmBarLayout;
import com.tt.miniapp.keyboarddetect.KeyBoardHeightService;
import com.tt.miniapphost.util.JsonBuilder;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS104S0201000_11;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes4.dex */
public final class WebComponentService extends ContextService<MiniAppContext> {
    public static final Companion Companion = new Companion();
    public boolean adjustPosition;
    public int bottom;
    public WeakReference<ConfirmBarLayout> confirmBarReference;
    public boolean confirmBarShown;
    public String confirmType;
    public boolean holdKeyboard;
    public final KeyBoardHeightService keyBoardHeightService;
    public final IKeyboardObserver keyboardObserver;
    public boolean showConfirmBar;

    public static final class Companion {
    }

    private final int parseLegalBottom(int i) {
        if (i >= 0 || i == -1) {
            return i;
        }
        return 0;
    }

    public final boolean getAdjustPosition() {
        return this.adjustPosition;
    }

    public final int getBottom() {
        return this.bottom;
    }

    public final String getConfirmType() {
        return this.confirmType;
    }

    public final boolean getHoldKeyboard() {
        return this.holdKeyboard;
    }

    public final boolean getShowConfirmBar() {
        return this.showConfirmBar;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        this.keyBoardHeightService.removeObserver(this.keyboardObserver);
    }

    private final void updateBottom() {
        int i = this.bottom;
        if (i != -1 && this.adjustPosition) {
            BdpPool.runOnMain(new ALambdaS104S0201000_11(parseLegalBottom(i), this, getCurrentRender(), 6));
        }
    }

    private final WebViewManager.IRender getCurrentRender() {
        return ((WebViewManager) getAppContext().getService(WebViewManager.class)).getRender(((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getCurrentWebViewId());
    }

    public final void hideConfirmBar() {
        ConfirmBarLayout confirmBarLayout;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("WebComponentService", "hide confirm bar");
        }
        WeakReference<ConfirmBarLayout> weakReference = this.confirmBarReference;
        if (weakReference != null && (confirmBarLayout = weakReference.get()) != null) {
            if (confirmBarLayout.getParent() != null && this.confirmBarShown) {
                BdpPool.runOnMain(new ALambdaS832S0100000_1(confirmBarLayout, 557));
            }
            this.confirmBarShown = false;
            return;
        }
        BdpLogger.e("WebComponentService", "confirm bar is null while hiding keyboard");
    }

    public final void publishOnConfirm() {
        ((WebViewManager) getAppContext().getService(WebViewManager.class)).publish(((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getCurrentWebViewId(), "onWebTextAreaConfirm", (String) null);
    }

    public final int getRealKeyboardHeight(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.showConfirmBar) {
            return i + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebComponentService(MiniAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.confirmType = "done";
        this.bottom = -1;
        KeyBoardHeightService keyBoardHeightService = (KeyBoardHeightService) getAppContext().getService(KeyBoardHeightService.class);
        this.keyBoardHeightService = keyBoardHeightService;
        IKeyboardObserver iKeyboardObserver = new IKeyboardObserver() { // from class: com.tt.miniapp.component.webcomponent.WebComponentService$keyboardObserver$1
            @Override // com.bytedance.bdp.serviceapi.defaults.keyboarddetect.IKeyboardObserver
            public final void onKeyboardHeightChanged(int i, int i2) {
                if (!UIUtils.isKeyboardActive(i)) {
                    this.this$0.hideConfirmBar();
                }
                this.this$0.publishOnKeyboardShowToWebview(i);
            }
        };
        this.keyboardObserver = iKeyboardObserver;
        keyBoardHeightService.addObserver(iKeyboardObserver);
    }

    private final void onKeyboardHeightChange(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onKeyboardHeightChange, height: ");
        sb.append(i);
        BdpLogger.d("WebComponentService", StringBuilderCache.release(sb));
        if (this.showConfirmBar) {
            showConfirmBar(i);
        }
        updateBottom();
    }

    private final void updateConfirmBar(Boolean bool) {
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            this.showConfirmBar = bool.booleanValue();
            if (zBooleanValue) {
                Integer numValueOf = Integer.valueOf(this.keyBoardHeightService.getKeyboardHeight());
                if (UIUtils.isKeyboardActive(numValueOf.intValue())) {
                    showConfirmBar(numValueOf.intValue());
                    return;
                }
                return;
            }
            hideConfirmBar();
        }
    }

    public final void recursivelyGetKeyboardHeight(final int i) {
        if (i > 8) {
            return;
        }
        int keyboardHeight = this.keyBoardHeightService.getKeyboardHeight();
        if (UIUtils.isKeyboardActive(keyboardHeight)) {
            onKeyboardHeightChange(keyboardHeight);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("keyboard is not shown, height: ");
        sb.append(keyboardHeight);
        BdpLogger.d("WebComponentService", StringBuilderCache.release(sb));
        BdpPool.postLogic(60L, new Runnable() { // from class: com.tt.miniapp.component.webcomponent.WebComponentService.recursivelyGetKeyboardHeight.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                WebComponentService.this.recursivelyGetKeyboardHeight(i + 1);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, com.tt.miniapp.component.nativeview.textarea.ConfirmBarLayout] */
    private final void showConfirmBar(int i) {
        T t2;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("WebComponentService", "show confirm bar");
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        WeakReference<ConfirmBarLayout> weakReference = this.confirmBarReference;
        if (weakReference != null) {
            t2 = weakReference.get();
        } else {
            t2 = 0;
        }
        objectRef.element = t2;
        if (t2 == 0) {
            Application applicationContext = getAppContext().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "appContext.applicationContext");
            objectRef.element = new ConfirmBarLayout(applicationContext);
            this.confirmBarReference = new WeakReference<>(objectRef.element);
        }
        ((ConfirmBarLayout) objectRef.element).setConfirmListener(new View.OnClickListener() { // from class: com.tt.miniapp.component.webcomponent.WebComponentService.showConfirmBar.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_component_webcomponent_WebComponentService$showConfirmBar$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_component_webcomponent_WebComponentService$showConfirmBar$1__onClick$___twin___(View view) {
                InputMethodUtil.hideSoftKeyboard(WebComponentService.this.getAppContext().getCurrentActivity());
                WebComponentService.this.publishOnConfirm();
            }

            public static void com_tt_miniapp_component_webcomponent_WebComponentService$showConfirmBar$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2434801 viewOnClickListenerC2434801, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_component_webcomponent_WebComponentService$showConfirmBar$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2434801, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2434801.getClass().getName());
                    com_tt_miniapp_component_webcomponent_WebComponentService$showConfirmBar$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2434801, view);
                }
            }

            public static void com_tt_miniapp_component_webcomponent_WebComponentService$showConfirmBar$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2434801 viewOnClickListenerC2434801, View view) {
                String simpleName;
                viewOnClickListenerC2434801.com_tt_miniapp_component_webcomponent_WebComponentService$showConfirmBar$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2434801.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.webcomponent.WebComponentService$showConfirmBar$1", "com_tt_miniapp_component_webcomponent_WebComponentService$showConfirmBar$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.confirmBarShown = true;
        ViewGroup.LayoutParams layoutParams = ((View) objectRef.element).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin = i;
        BdpPool.runOnMain(new ALambdaS285S0300000_11(objectRef, (Ref.ObjectRef<ConfirmBarLayout>) this, (WebComponentService) layoutParams2, (FrameLayout.LayoutParams) 49));
    }

    public final void publishOnKeyboardShowToWebview(int i) {
        int currentWebViewId = ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getCurrentWebViewId();
        int iConvertPxToRx = NativeDimenUtil.convertPxToRx(i);
        WebViewManager webViewManager = (WebViewManager) getAppContext().getService(WebViewManager.class);
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("height", Integer.valueOf(iConvertPxToRx));
        jsonBuilder.put("duration", 0);
        webViewManager.publish(currentWebViewId, "onKeyboardShow", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonBuilder.build()));
    }

    public final void updateWebComponentConfig(Boolean bool, Boolean bool2, String str, Boolean bool3, Integer num) {
        boolean zBooleanValue;
        int iIntValue;
        boolean zBooleanValue2;
        WebViewManager.IRender currentRender = getCurrentRender();
        if (currentRender != null) {
            BdpPool.postMain(new ALambdaS536S0200000_11(currentRender, this, 112));
        }
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update config: adjustPosition: ");
            sb.append(bool3);
            sb.append(", bottom: ");
            sb.append(num);
            BdpLogger.d("WebComponentService", StringBuilderCache.release(sb));
        }
        updateConfirmBar(bool);
        if (bool2 != null) {
            zBooleanValue = bool2.booleanValue();
        } else {
            zBooleanValue = this.holdKeyboard;
        }
        this.holdKeyboard = zBooleanValue;
        if (str == null) {
            str = this.confirmType;
        }
        this.confirmType = str;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = this.bottom;
        }
        this.bottom = iIntValue;
        if (bool3 != null) {
            zBooleanValue2 = bool3.booleanValue();
        } else {
            zBooleanValue2 = this.adjustPosition;
        }
        this.adjustPosition = zBooleanValue2;
        recursivelyGetKeyboardHeight(0);
    }
}
