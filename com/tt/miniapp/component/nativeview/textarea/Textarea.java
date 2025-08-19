package com.tt.miniapp.component.nativeview.textarea;

import X.C0XNK;
import X.C0XNL;
import X.C1077710e2g;
import X.InterfaceC1796710wkM;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.NativeDimenUtil;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.InputMethodUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.keyboarddetect.IKeyboardObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.IKeyBoardStateChange;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.CustomEditText;
import com.tt.miniapp.component.nativeview.InputComponent;
import com.tt.miniapp.keyboarddetect.KeyBoardHeightService;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.miniapp.view.webcore.BaseWebView;
import com.tt.miniapp.view.webcore.ComponentConfig;
import com.tt.miniapphost.EventHelper;
import com.tt.miniapphost.util.JsonBuilder;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.Stack;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class Textarea extends CustomEditText implements InputComponent, InterfaceC1796710wkM {
    public static final Companion Companion = new Companion();
    public static WeakReference<ConfirmBarLayout> confirmBarReference;
    public static boolean confirmBarShown;
    public static Boolean shouldShowConfirmBar;
    public final AbsoluteLayout absoluteLayout;
    public boolean adjustPosition;
    public boolean autoHeight;
    public final TextAreaComponent component;
    public boolean confirmHold;
    public int curLineCount;
    public String data;
    public boolean hasSentKeyboardShow;
    public boolean holdKeyboard;
    public boolean keyBoardShow;
    public IKeyBoardStateChange keyBoardStateChange;
    public int keyboardHeight;
    public final IKeyboardObserver keyboardObserver;
    public int lastGeoHeight;
    public int lastKeyCode;
    public int marginBottom;
    public int publishedKeyboardHeight;
    public boolean showConfirmBar;
    public final Stack<Integer> stack;
    public int textAreaHeight;
    public String textareaId;
    public final int viewId;

    public static final class Companion {
    }

    /* loaded from: classes18.dex */
    public interface OnLineChangeCallback {
        void onChange();
    }

    @Override // com.tt.miniapp.component.nativeview.InputComponent
    public String getType() {
        return "textarea";
    }

    @Override // com.tt.miniapp.component.nativeview.InputComponent
    public boolean isFixed() {
        return false;
    }

    @Override // com.tt.miniapp.component.nativeview.CustomEditText, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_component_nativeview_textarea_Textarea_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final AbsoluteLayout getAbsoluteLayout() {
        return this.absoluteLayout;
    }

    public final TextAreaComponent getComponent() {
        return this.component;
    }

    public final int getKeyboardHeight() {
        return this.keyboardHeight;
    }

    public final int getTextAreaHeight() {
        return this.textAreaHeight;
    }

    public final int getViewId() {
        return this.viewId;
    }

    @Override // com.tt.miniapp.component.nativeview.InputComponent
    public boolean isAdjustPosition() {
        return this.adjustPosition;
    }

    @Override // com.tt.miniapp.component.nativeview.InputComponent
    public int getCursor() {
        return getSelectionStart();
    }

    public final MiniAppContext getMiniAppContext() {
        return this.component.getMiniAppContext();
    }

    @Override // android.view.View, com.tt.miniapp.component.nativeview.InputComponent
    public boolean hasFocus() {
        return isFocused();
    }

    @Override // com.tt.miniapp.component.nativeview.InputComponent
    public boolean isAutoBlur() {
        return !this.holdKeyboard;
    }

    private final int getTextLength() {
        Editable text = getText();
        if (text != null) {
            return text.length();
        }
        return 0;
    }

    public final int getCurrentLines() {
        return Math.max(getLineCount(), 1);
    }

    @Override // com.tt.miniapp.component.nativeview.InputComponent
    public String getValue() {
        return String.valueOf(getText());
    }

    public final void smoothOffsetTopAndBottom() {
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: com.tt.miniapp.component.nativeview.textarea.Textarea.smoothOffsetTopAndBottom.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                if (Textarea.this.getLayoutParams().height == -2 && Textarea.this.getTextAreaHeight() > Textarea.this.getMaxHeight() && Textarea.this.getMaxHeight() > 0) {
                    Textarea textarea = Textarea.this;
                    textarea.setTextAreaHeight(textarea.getMaxHeight());
                } else if (Textarea.this.getTextAreaHeight() < Textarea.this.getMinHeight()) {
                    Textarea textarea2 = Textarea.this;
                    textarea2.setTextAreaHeight(textarea2.getMinHeight());
                }
                Textarea textarea3 = Textarea.this;
                if (textarea3.autoHeight) {
                    iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = textarea3.getCursorRect().bottom;
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = textarea3.getCursorRect().bottom - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(Textarea.this);
                }
                textarea3.smoothOffset(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
            }
        }, 60L);
    }

    public final Rect getCursorRect() {
        Rect rect = new Rect();
        int selectionStart = getSelectionStart();
        if (getLayout() != null) {
            getLayout().getLineBounds(getLayout().getLineForOffset(selectionStart), rect);
        }
        return rect;
    }

    @Override // com.tt.miniapp.component.nativeview.CustomEditText
    public void onConfirmClick() throws JSONException {
        if (!this.confirmHold) {
            InputMethodUtil.hideSoftKeyboard(this, getContext().getApplicationContext());
        }
        if (getImeOptions() != 0) {
            onTextareaConfirm();
        }
    }

    private final boolean canVerticalScroll() {
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        int height = getLayout().getHeight() - ((getHeight() - getCompoundPaddingTop()) - getCompoundPaddingBottom());
        if (height == 0) {
            return false;
        }
        if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY <= 0 && iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY >= height - 1) {
            return false;
        }
        return true;
    }

    private final int getRealKeyboardHeight() {
        int keyboardHeight = ((KeyBoardHeightService) getMiniAppContext().getService(KeyBoardHeightService.class)).getKeyboardHeight();
        if (keyboardHeight == 0) {
            return 0;
        }
        if (this.showConfirmBar & shouldShowConfirmBar()) {
            return keyboardHeight + ((int) UIUtils.dip2Px(getContext(), 48.0f));
        }
        return keyboardHeight;
    }

    private final boolean shouldShowConfirmBar() {
        Boolean boolValueOf = shouldShowConfirmBar;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(SettingsDAO.getBoolean(this.component.getMiniAppContext().getApplicationContext(), false, Settings.BDP_COMPONENT_CONFIG, Settings.BdpComponentConfig.ENABLE_TEXTAREA_CONFIRM_BAR));
            shouldShowConfirmBar = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }

    public final void hideConfirmBar() {
        ConfirmBarLayout confirmBarLayout;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_Textarea", "hide confirm bar");
        }
        WeakReference<ConfirmBarLayout> weakReference = confirmBarReference;
        if (weakReference != null && (confirmBarLayout = weakReference.get()) != null) {
            if (confirmBarLayout.getParent() != null) {
                ViewParent parent = confirmBarLayout.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, confirmBarLayout);
                confirmBarShown = false;
                return;
            }
            return;
        }
        BdpLogger.e("tma_Textarea", "confirm bar is null while hiding keyboard");
    }

    public final void onTextareaConfirm() throws JSONException {
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("textAreaId", this.textareaId);
        jsonBuilder.put("value", getValue());
        JSONObject jSONObjectBuild = jsonBuilder.build();
        TextAreaComponent textAreaComponent = this.component;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectBuild);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jsonObject.toString()");
        textAreaComponent.publishEventToWebView("onTextAreaConfirm", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    private final boolean needToSmoothOffset() {
        int realKeyboardHeight = getRealKeyboardHeight();
        int measuredHeight = getCursorRect().bottom;
        if (this.autoHeight) {
            if (measuredHeight < getMinHeight()) {
                measuredHeight = getCursorRect().bottom;
            } else {
                int maxHeight = getMaxHeight();
                if (1 <= maxHeight && maxHeight < measuredHeight) {
                    measuredHeight = getMaxHeight();
                }
            }
        } else if (measuredHeight > getMeasuredHeight()) {
            measuredHeight = getMeasuredHeight();
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
        FragmentActivity currentActivity = getMiniAppContext().getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        int realScreenHeight = UIUtils.getRealScreenHeight(currentActivity);
        int i = iArr[1];
        int i2 = realScreenHeight - realKeyboardHeight;
        if (this.textAreaHeight + i <= i2 || measuredHeight + i <= i2) {
            return false;
        }
        return true;
    }

    @Override // com.tt.miniapp.component.nativeview.InputComponent
    public int getRangeToBottom() {
        FragmentActivity currentActivity = getMiniAppContext().getCurrentActivity();
        int i = 0;
        if (currentActivity == null) {
            return 0;
        }
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(getCursorRect().bottom, getMeasuredHeight());
        int i2 = this.marginBottom;
        if (i2 > 0) {
            iCoerceAtMost += i2;
        }
        Rect rect = new Rect();
        getGlobalVisibleRect(rect);
        int realScreenHeight = (UIUtils.getRealScreenHeight(currentActivity) - rect.top) - iCoerceAtMost;
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 48.0f);
        if (this.showConfirmBar & shouldShowConfirmBar()) {
            i = -iDip2Px;
            realScreenHeight -= iDip2Px;
        }
        if (realScreenHeight <= i) {
            return i;
        }
        return realScreenHeight;
    }

    public final void removeView() {
        BaseWebView webView;
        IBdpTTWebComponentPluginManager pluginManager;
        WebViewManager.IRender webViewRuntime;
        BdpLogger.i("tma_Textarea", "removeView");
        if (this.keyBoardStateChange != null && (webViewRuntime = this.component.getWebViewRuntime()) != null) {
            webViewRuntime.unregisterKeyboardStateChange(this.keyBoardStateChange);
        }
        WebViewManager.IRender webViewRuntime2 = this.component.getWebViewRuntime();
        if (webViewRuntime2 != null && (webView = webViewRuntime2.getWebView()) != null && (pluginManager = webView.getPluginManager()) != null) {
            pluginManager.unbindComponent(this.textareaId, this);
        }
        sendOnKeyboardCompleteEvent();
        EventHelper.reportInputPerformance(getMiniAppContext(), getFocusTimes(), getValueChangeTimes(), getDuration(), "textarea");
        ((KeyBoardHeightService) getMiniAppContext().getService(KeyBoardHeightService.class)).removeObserver(this.keyboardObserver);
    }

    public final void sendOnKeyboardCompleteEvent() throws JSONException {
        if (!this.hasSentKeyboardShow) {
            sendOnKeyboardShowEvent();
        }
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("value", getValue());
        jsonBuilder.put("textAreaId", this.textareaId);
        jsonBuilder.put("cursor", Integer.valueOf(getCursor()));
        JSONObject jSONObjectBuild = jsonBuilder.build();
        TextAreaComponent textAreaComponent = this.component;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectBuild);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "resObject.toString()");
        textAreaComponent.publishEventToWebView("onTextAreaBlur", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        this.hasSentKeyboardShow = false;
    }

    public final void sendOnKeyboardShowEvent() throws JSONException {
        int realKeyboardHeight = getRealKeyboardHeight();
        if (!this.hasSentKeyboardShow && realKeyboardHeight > 0 && isFocused()) {
            JsonBuilder jsonBuilder = new JsonBuilder();
            jsonBuilder.put("textAreaId", this.textareaId);
            jsonBuilder.put("value", getText());
            jsonBuilder.put("height", Integer.valueOf(NativeDimenUtil.convertPxToRx(realKeyboardHeight)));
            JSONObject jSONObjectBuild = jsonBuilder.build();
            TextAreaComponent textAreaComponent = this.component;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectBuild);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jsonObject.toString()");
            textAreaComponent.publishEventToWebView("onTextAreaFocus", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            this.hasSentKeyboardShow = true;
        }
    }

    @Override // com.tt.miniapp.component.nativeview.CustomEditText
    public void syncChangeToJs() throws JSONException {
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("value", getValue());
        jsonBuilder.put("textAreaId", this.textareaId);
        jsonBuilder.put("cursor", Integer.valueOf(getCursor()));
        jsonBuilder.put("keyCode", Integer.valueOf(this.lastKeyCode));
        jsonBuilder.put("data", this.data);
        JSONObject jSONObjectBuild = jsonBuilder.build();
        TextAreaComponent textAreaComponent = this.component;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectBuild);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jsonObject.toString()");
        textAreaComponent.publishEventToJscAndWebView("onKeyboardValueChange", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public final void syncHeightChangeToJs() throws JSONException {
        int height = getCursorRect().bottom;
        if (this.autoHeight) {
            try {
                height = getLayout().getHeight();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.textarea.Textarea", "syhechatjs", "java/lang/Exception", ProfileManager.VERSION);
                height = getHeight();
                BdpLogger.e("tma_Textarea", e.getMessage());
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Text Content Height: ");
        sb.append(height);
        BdpLogger.e("tma_Textarea", StringBuilderCache.release(sb));
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("height", Integer.valueOf(NativeDimenUtil.convertPxToRx(height) + 1));
        jsonBuilder.put("textAreaId", this.textareaId);
        jsonBuilder.put("lineCount", Integer.valueOf(getCurrentLines()));
        JSONObject jSONObjectBuild = jsonBuilder.build();
        TextAreaComponent textAreaComponent = this.component;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectBuild);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jsonObject.toString()");
        textAreaComponent.publishEventToJscAndWebView("onTextAreaLineChange", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public final void setKeyboardHeight(int i) {
        this.keyboardHeight = i;
    }

    public final void setTextAreaHeight(int i) {
        this.textAreaHeight = i;
    }

    @Override // com.tt.miniapp.component.nativeview.InputComponent
    public void setValue(String str) {
        setText(str);
    }

    private final void switchFocused(final boolean z) {
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: com.tt.miniapp.component.nativeview.textarea.Textarea.switchFocused.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BaseWebView webView;
                if (z) {
                    Textarea textarea = this;
                    WebViewManager.IRender webViewRuntime = textarea.getComponent().getWebViewRuntime();
                    if (webViewRuntime != null && (webView = webViewRuntime.getWebView()) != null) {
                        textarea.scrollToVisibleAreaIfNeed(webView);
                        final Textarea textarea2 = this;
                        TimonTransmit.android_view_View_postDelayed(textarea2, new Runnable() { // from class: com.tt.miniapp.component.nativeview.textarea.Textarea.switchFocused.1.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                textarea2.requestFocusWithSelection();
                                Textarea textarea3 = textarea2;
                                InputMethodUtil.showSoftKeyboard(textarea3, textarea3.getContext().getApplicationContext());
                            }
                        }, 100L);
                    } else {
                        return;
                    }
                }
                if (!z && this.isFocused()) {
                    this.clearFocus();
                    Textarea textarea3 = this;
                    InputMethodUtil.hideSoftKeyboard(textarea3, textarea3.getContext().getApplicationContext());
                }
            }
        }, 100L);
    }

    public final void trySyncHeight(final OnLineChangeCallback onLineChangeCallback) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: com.tt.miniapp.component.nativeview.textarea.Textarea.trySyncHeight.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                return com_tt_miniapp_component_nativeview_textarea_Textarea$trySyncHeight$1_com_ss_android_ugc_aweme_lancet_OnPreDrawLancet_onPreDraw(this);
            }

            public boolean com_tt_miniapp_component_nativeview_textarea_Textarea$trySyncHeight$1__onPreDraw$___twin___() {
                onLineChangeCallback.onChange();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.getViewTreeObserver(), this);
                return false;
            }

            public static boolean com_tt_miniapp_component_nativeview_textarea_Textarea$trySyncHeight$1_com_ss_android_ugc_aweme_lancet_OnPreDrawLancet_onPreDraw(ViewTreeObserverOnPreDrawListenerC2434731 viewTreeObserverOnPreDrawListenerC2434731) {
                boolean zCom_tt_miniapp_component_nativeview_textarea_Textarea$trySyncHeight$1__onPreDraw$___twin___ = viewTreeObserverOnPreDrawListenerC2434731.com_tt_miniapp_component_nativeview_textarea_Textarea$trySyncHeight$1__onPreDraw$___twin___();
                if (!zCom_tt_miniapp_component_nativeview_textarea_Textarea$trySyncHeight$1__onPreDraw$___twin___) {
                    String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC2434731.class.getName());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("predraw false ");
                    sb.append(strCheckClassName);
                    Trace.beginSection(StringBuilderCache.release(sb));
                    OnPreDrawLancet.cancelCount++;
                    C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("predraw false ");
                    sb2.append(strCheckClassName);
                    ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                    if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                        OnPreDrawLancet.cancelCount = 0;
                        int i = OnPreDrawLancet.reportCount;
                        OnPreDrawLancet.reportCount = i + 1;
                        if (i % ReportExperiment.MASK_REPORT == 0) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("OnPreDrawLancet ");
                            sb3.append(strCheckClassName);
                            Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                            FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                        }
                    }
                    Trace.endSection();
                    return zCom_tt_miniapp_component_nativeview_textarea_Textarea$trySyncHeight$1__onPreDraw$___twin___;
                }
                OnPreDrawLancet.cancelCount = 0;
                return zCom_tt_miniapp_component_nativeview_textarea_Textarea$trySyncHeight$1__onPreDraw$___twin___;
            }
        });
    }

    private final void updateSelectionOrCursor(TextAreaModel textAreaModel) {
        if (textAreaModel.hasSelectionEnd) {
            setSelectionEnd(textAreaModel.selectionEnd);
        }
        if (textAreaModel.hasSelectionStart) {
            setSelectionStart(textAreaModel.selectionStart);
        }
        if (textAreaModel.hasCursor) {
            setSelection(textAreaModel.cursor);
        }
    }

    public final void adjustConfirmBar(int i) {
        ConfirmBarLayout confirmBarLayout;
        WeakReference<ConfirmBarLayout> weakReference = confirmBarReference;
        if (weakReference != null && (confirmBarLayout = weakReference.get()) != null) {
            ViewGroup.LayoutParams layoutParams = confirmBarLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            ((FrameLayout.LayoutParams) layoutParams).bottomMargin = i;
            confirmBarLayout.requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection != null && editorInfo != null && getImeOptions() != 0) {
            editorInfo.imeOptions &= -1073741825;
        }
        return inputConnectionOnCreateInputConnection;
    }

    private final void publishTextareaErrorEvent(String str) throws JSONException {
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("textAreaId", this.textareaId);
        jsonBuilder.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        JSONObject jSONObjectBuild = jsonBuilder.build();
        TextAreaComponent textAreaComponent = this.component;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectBuild);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jsonBuilder.toString()");
        textAreaComponent.publishEventToJsc("onTextAreaError", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    private final void setPlaceholderStyle(TextAreaPlaceholderStyle textAreaPlaceholderStyle) {
        getHintFontStyle().setFontSize(textAreaPlaceholderStyle.fontSize);
        getHintFontStyle().setFontBold(Intrinsics.areEqual("bold", textAreaPlaceholderStyle.fontWeight));
        setHintTextColor(UIUtils.parseRGBAColor(textAreaPlaceholderStyle.color, "#cacaca"));
    }

    public boolean com_tt_miniapp_component_nativeview_textarea_Textarea__onTouchEvent$___twin___(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zCheckHasConsumedMove = checkHasConsumedMove(event);
        if (event.getAction() == 1 && !zCheckHasConsumedMove) {
            postCancelEvent();
            return false;
        }
        super.onTouchEvent(event);
        if (event.getAction() != 2) {
            return true;
        }
        return canVerticalScroll();
    }

    public final void publishTextareaKeyboardHeightChange(boolean z) {
        boolean zHasFocus = hasFocus();
        if (z) {
            if (zHasFocus) {
                performPublishTextareaKeyboardHeightChange(NativeDimenUtil.convertPxToRx(getRealKeyboardHeight()));
                return;
            } else {
                performPublishTextareaKeyboardHeightChange(0);
                return;
            }
        }
        if (!zHasFocus) {
            return;
        }
        performPublishTextareaKeyboardHeightChange(NativeDimenUtil.convertPxToRx(getRealKeyboardHeight()));
    }

    private final void performPublishTextareaKeyboardHeightChange(int i) {
        if (i == this.publishedKeyboardHeight) {
            return;
        }
        this.publishedKeyboardHeight = i;
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("height", Integer.valueOf(i));
        jsonBuilder.put("textAreaId", this.textareaId);
        jsonBuilder.put("duration", 0);
        TextAreaComponent textAreaComponent = this.component;
        String string = jsonBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "jsonBuilder.toString()");
        textAreaComponent.publishEventToWebView("onTextAreaKeyboardHeightChange", string);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("performPublishTextareaKeyboardHeightChange, id = ");
        sb.append(getId());
        sb.append(", height = ");
        sb.append(i);
        BdpLogger.i("tma_Textarea", StringBuilderCache.release(sb));
    }

    private final void setStyle(TextAreaStyle textAreaStyle) {
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textAreaStyle.backgroundColor));
        String str = textAreaStyle.textAlign;
        Intrinsics.checkNotNullExpressionValue(str, "textAreaStyle.textAlign");
        setGravity(setTextAline(str));
        setTextColor(UIUtils.parseRGBAColor(textAreaStyle.color, "#000000"));
        if (this.autoHeight) {
            int i = textAreaStyle.minHeight;
            int i2 = textAreaStyle.height;
            if (i < i2) {
                textAreaStyle.minHeight = i2;
            }
        }
        int i3 = textAreaStyle.minHeight;
        if (i3 >= 0) {
            setMinHeight(i3);
        }
        int i4 = textAreaStyle.maxHeight;
        if (i4 > 0) {
            setMaxHeight(i4);
        }
        this.marginBottom = textAreaStyle.marginBottom;
        int i5 = textAreaStyle.lineSpace;
        if (i5 > 0) {
            setLineSpacing(i5, 1.0f);
        }
        getFontStyle().setFontSize(textAreaStyle.fontSize);
        getFontStyle().setFontBold(Intrinsics.areEqual("bold", textAreaStyle.fontWeight));
    }

    public final void showConfirmBar(int i) {
        ConfirmBarLayout confirmBarLayout;
        AppbrandSinglePage currentPage;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_Textarea", "show confirm bar");
        }
        WeakReference<ConfirmBarLayout> weakReference = confirmBarReference;
        if (weakReference == null || (confirmBarLayout = weakReference.get()) == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            confirmBarLayout = new ConfirmBarLayout(context);
            confirmBarReference = new WeakReference<>(confirmBarLayout);
        }
        confirmBarLayout.setConfirmListener(new View.OnClickListener() { // from class: com.tt.miniapp.component.nativeview.textarea.Textarea.showConfirmBar.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_component_nativeview_textarea_Textarea$showConfirmBar$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_component_nativeview_textarea_Textarea$showConfirmBar$1__onClick$___twin___(View view) throws JSONException {
                Textarea textarea = Textarea.this;
                InputMethodUtil.hideSoftKeyboard(textarea, textarea.getContext().getApplicationContext());
                Textarea.this.onTextareaConfirm();
            }

            public static void com_tt_miniapp_component_nativeview_textarea_Textarea$showConfirmBar$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2434701 viewOnClickListenerC2434701, View view) throws JSONException {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_component_nativeview_textarea_Textarea$showConfirmBar$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2434701, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2434701.getClass().getName());
                    com_tt_miniapp_component_nativeview_textarea_Textarea$showConfirmBar$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2434701, view);
                }
            }

            public static void com_tt_miniapp_component_nativeview_textarea_Textarea$showConfirmBar$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2434701 viewOnClickListenerC2434701, View view) throws JSONException {
                String simpleName;
                viewOnClickListenerC2434701.com_tt_miniapp_component_nativeview_textarea_Textarea$showConfirmBar$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2434701.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.textarea.Textarea$showConfirmBar$1", "com_tt_miniapp_component_nativeview_textarea_Textarea$showConfirmBar$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (confirmBarLayout.getParent() != null) {
            BdpLogger.e("tma_Textarea", "confirm bar has been shown, and not removed!");
            return;
        }
        confirmBarShown = true;
        ViewGroup.LayoutParams layoutParams = confirmBarLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin = i;
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) getMiniAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null) {
            currentPage.addView(confirmBarLayout, layoutParams2);
        }
    }

    public final void addView(TextAreaModel model) {
        boolean z;
        BaseWebView webView;
        IBdpTTWebComponentPluginManager pluginManager;
        Intrinsics.checkNotNullParameter(model, "model");
        setInputType(1);
        setSingleLine(false);
        this.adjustPosition = model.adjustPosition;
        this.data = model.data;
        this.holdKeyboard = model.holdKeyboard;
        this.autoHeight = model.autoHeight;
        this.showConfirmBar = model.showConfirmBar & shouldShowConfirmBar();
        this.confirmHold = model.confirmHold;
        String str = model.confirmType;
        Intrinsics.checkNotNullExpressionValue(str, "model.confirmType");
        updateImeOptions(str);
        setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.tt.miniapp.component.nativeview.textarea.Textarea.addView.1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z2) throws JSONException {
                BaseWebView webView2;
                WebViewManager.IRender webViewRuntime = Textarea.this.getComponent().getWebViewRuntime();
                if (webViewRuntime != null && (webView2 = webViewRuntime.getWebView()) != null) {
                    webView2.setFocusableInTouchMode(!z2);
                }
                if (z2) {
                    final Textarea textarea = Textarea.this;
                    if (!textarea.keyBoardShow) {
                        TimonTransmit.android_view_View_postDelayed(textarea, new Runnable() { // from class: com.tt.miniapp.component.nativeview.textarea.Textarea.addView.1.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Textarea textarea2 = textarea;
                                InputMethodUtil.showSoftKeyboard(textarea2, textarea2.getContext());
                            }
                        }, 100L);
                    }
                    Textarea.this.sendOnKeyboardShowEvent();
                    Textarea textarea2 = Textarea.this;
                    if (textarea2.showConfirmBar && !Textarea.confirmBarShown && textarea2.getKeyboardHeight() > 0) {
                        Textarea textarea3 = Textarea.this;
                        textarea3.showConfirmBar(textarea3.getKeyboardHeight());
                    }
                    Textarea textarea4 = Textarea.this;
                    if (!textarea4.showConfirmBar && Textarea.confirmBarShown) {
                        textarea4.hideConfirmBar();
                    }
                } else {
                    Textarea.this.sendOnKeyboardCompleteEvent();
                    if (Textarea.confirmBarShown) {
                        Textarea.this.hideConfirmBar();
                    }
                }
                Textarea.this.publishTextareaKeyboardHeightChange(true);
            }
        });
        setMaxLength(model.maxlength);
        setHint(model.placeholder);
        CustomEditText.setInputValue$default(this, model.value, null, false, 4, null);
        updateSelectionOrCursor(model);
        TextAreaStyle textAreaStyle = model.style;
        Intrinsics.checkNotNullExpressionValue(textAreaStyle, "model.style");
        setStyle(textAreaStyle);
        TextAreaPlaceholderStyle textAreaPlaceholderStyle = model.placeholderStyle;
        Intrinsics.checkNotNullExpressionValue(textAreaPlaceholderStyle, "model.placeholderStyle");
        setPlaceholderStyle(textAreaPlaceholderStyle);
        if (getTextLength() == 0) {
            z = true;
        } else {
            z = false;
        }
        setFontStyle(z);
        WebViewManager.IRender webViewRuntime = this.component.getWebViewRuntime();
        Intrinsics.checkNotNull(webViewRuntime);
        if (!webViewRuntime.getWebView().isEmbedModeEnabled()) {
            BdpLogger.e("tma_Textarea", "embed mode is not enabled");
            publishTextareaErrorEvent("embed mode is not enabled");
        }
        String str2 = model.textAreaId;
        Intrinsics.checkNotNullExpressionValue(str2, "model.textAreaId");
        this.textareaId = str2;
        WebViewManager.IRender webViewRuntime2 = this.component.getWebViewRuntime();
        if (webViewRuntime2 != null && (webView = webViewRuntime2.getWebView()) != null && (pluginManager = webView.getPluginManager()) != null) {
            pluginManager.LJ(this.textareaId, this, this);
        }
        setEnabled(true ^ model.disabled);
        this.keyBoardStateChange = new IKeyBoardStateChange() { // from class: com.tt.miniapp.component.nativeview.textarea.Textarea.addView.2
            @Override // com.tt.miniapp.IKeyBoardStateChange
            public void onKeyboardHide() {
                Textarea.this.keyBoardShow = false;
                while (!Textarea.this.stack.empty()) {
                    Textarea.this.stack.pop();
                }
                Textarea.this.clearFocus();
            }

            @Override // com.tt.miniapp.IKeyBoardStateChange
            public void onKeyboardShow(int i, int i2) throws JSONException {
                Textarea.this.sendOnKeyboardShowEvent();
                Textarea textarea = Textarea.this;
                textarea.keyBoardShow = true;
                if (textarea.showConfirmBar && !Textarea.confirmBarShown && textarea.isFocused()) {
                    Textarea.this.showConfirmBar(i);
                } else if (Textarea.confirmBarShown && i != Textarea.this.getKeyboardHeight() && Textarea.this.isFocused()) {
                    Textarea.this.adjustConfirmBar(i);
                }
                Textarea.this.setKeyboardHeight(i);
            }
        };
        WebViewManager.IRender webViewRuntime3 = this.component.getWebViewRuntime();
        if (webViewRuntime3 != null) {
            webViewRuntime3.registerKeyboardStateChange(this.keyBoardStateChange);
        }
        switchFocused(model.focus);
        addTextChangedListener(new TextWatcher() { // from class: com.tt.miniapp.component.nativeview.textarea.Textarea.addView.3
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
                final Textarea textarea = Textarea.this;
                textarea.trySyncHeight(new OnLineChangeCallback() { // from class: com.tt.miniapp.component.nativeview.textarea.Textarea$addView$3$afterTextChanged$1
                    @Override // com.tt.miniapp.component.nativeview.textarea.Textarea.OnLineChangeCallback
                    public void onChange() throws JSONException {
                        Textarea textarea2 = textarea;
                        textarea2.setTextAreaHeight(textarea2.getCursorRect().bottom);
                        Textarea textarea3 = textarea;
                        if (!textarea3.autoHeight) {
                            textarea3.setTextAreaHeight(textarea3.getMeasuredHeight());
                        }
                        textarea.syncHeightChangeToJs();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("textAreaHeight = ");
                        sb.append(textarea.getTextAreaHeight());
                        BdpLogger.i("tma_Textarea", StringBuilderCache.release(sb));
                        Textarea textarea4 = textarea;
                        if (!textarea4.autoHeight && textarea4.getLayoutParams().height != -2) {
                            int currentLines = textarea.getCurrentLines();
                            Textarea textarea5 = textarea;
                            if (currentLines != textarea5.curLineCount) {
                                int textAreaHeight = textarea5.getCursorRect().bottom;
                                if (textAreaHeight > textarea.getTextAreaHeight()) {
                                    textAreaHeight = textarea.getTextAreaHeight();
                                }
                                textarea.smoothOffset(textAreaHeight);
                            }
                        }
                    }
                });
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
                Textarea textarea = Textarea.this;
                textarea.curLineCount = textarea.getCurrentLines();
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (charSequence != null && i3 > 0) {
                    Textarea.this.lastKeyCode = charSequence.charAt((i + i3) - 1);
                }
            }
        });
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.tt.miniapp.component.nativeview.textarea.Textarea.addView.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                Textarea.this.syncHeightChangeToJs();
            }
        });
        ((KeyBoardHeightService) getMiniAppContext().getService(KeyBoardHeightService.class)).addObserver(this.keyboardObserver);
    }

    public final void smoothOffset(int i) {
        int realKeyboardHeight = getRealKeyboardHeight();
        if (realKeyboardHeight == 0 && ComponentConfig.Companion.getIgnoreTextAreaOffsetWithoutKeyboard()) {
            return;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
        FragmentActivity currentActivity = getMiniAppContext().getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        int realScreenHeight = UIUtils.getRealScreenHeight(currentActivity);
        int iIntValue = 0;
        if (needToSmoothOffset()) {
            int i2 = iArr[1];
            int i3 = realScreenHeight - realKeyboardHeight;
            if (i + i2 > i3) {
                int i4 = (i3 - i) - i2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("offset: ");
                sb.append(i4);
                BdpLogger.i("tma_Textarea", StringBuilderCache.release(sb));
                this.stack.push(Integer.valueOf(i4));
                WebViewManager.IRender webViewRuntime = this.component.getWebViewRuntime();
                if (webViewRuntime != null) {
                    webViewRuntime.smoothOffsetTopAndBottom(i4);
                    return;
                }
                return;
            }
        }
        if (this.stack.empty() || i + iArr[1] >= realScreenHeight - realKeyboardHeight) {
            return;
        }
        Integer numPop = this.stack.pop();
        if (numPop != null) {
            iIntValue = numPop.intValue();
        }
        int i5 = -iIntValue;
        WebViewManager.IRender webViewRuntime2 = this.component.getWebViewRuntime();
        if (webViewRuntime2 == null) {
            return;
        }
        webViewRuntime2.smoothOffsetTopAndBottom(i5);
    }

    public final void updateView(TextAreaModel model) {
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.hasAdjustPosition) {
            this.adjustPosition = model.adjustPosition;
        }
        boolean z2 = true;
        if (model.hasDisabled) {
            setEnabled(!model.disabled);
        }
        if (model.hasHidden) {
            if (model.hidden) {
                i = 8;
            } else {
                i = 0;
            }
            setVisibility(i);
        }
        if (model.hasFocus) {
            switchFocused(model.focus);
        }
        if (model.hasHoldKeyboard) {
            this.holdKeyboard = model.holdKeyboard;
        }
        if (model.hasAutoHeight) {
            this.autoHeight = model.autoHeight;
        }
        if (model.hasConfirmHold) {
            this.confirmHold = model.confirmHold;
        }
        if (model.hasConfirmType) {
            String str = model.confirmType;
            Intrinsics.checkNotNullExpressionValue(str, "model.confirmType");
            updateImeOptions(str);
        }
        if (model.hasShowConfirmBar) {
            this.showConfirmBar = model.showConfirmBar & shouldShowConfirmBar();
        }
        if (model.hasPlaceholder) {
            setHint(model.placeholder);
        }
        if (model.hasStyle) {
            TextAreaStyle textAreaStyle = model.style;
            Intrinsics.checkNotNullExpressionValue(textAreaStyle, "model.style");
            setStyle(textAreaStyle);
            z = true;
        } else {
            z = false;
        }
        if (model.hasPlaceholderStyle) {
            TextAreaPlaceholderStyle textAreaPlaceholderStyle = model.placeholderStyle;
            Intrinsics.checkNotNullExpressionValue(textAreaPlaceholderStyle, "model.placeholderStyle");
            setPlaceholderStyle(textAreaPlaceholderStyle);
        }
        if (model.hasZIndex) {
            z = true;
        }
        if (model.hasMaxlength) {
            setMaxLength(model.maxlength);
        }
        if (model.hasValue && !TextUtils.equals(getValue(), model.value)) {
            setInputValue(model.value, null, false);
        }
        updateSelectionOrCursor(model);
        if (getTextLength() != 0) {
            z2 = false;
        }
        setFontStyle(z2);
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tt.miniapp.component.nativeview.textarea.Textarea.updateView.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() throws JSONException {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(Textarea.this.getViewTreeObserver(), this);
                    int currentLines = Textarea.this.getCurrentLines();
                    Textarea textarea = Textarea.this;
                    if (currentLines != textarea.curLineCount) {
                        textarea.syncHeightChangeToJs();
                        Textarea.this.curLineCount = currentLines;
                    }
                }
            });
            requestLayout();
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        this.lastKeyCode = i;
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.view.View
    public boolean requestRectangleOnScreen(Rect rectangle, boolean z) {
        Intrinsics.checkNotNullParameter(rectangle, "rectangle");
        if (Build.VERSION.SDK_INT <= 23) {
            rectangle.offset(-getScrollX(), -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
        }
        return super.requestRectangleOnScreen(rectangle, z);
    }

    public static boolean com_tt_miniapp_component_nativeview_textarea_Textarea_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(Textarea textarea, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(textarea.com_tt_miniapp_component_nativeview_textarea_Textarea__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, textarea);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.textarea.Textarea", "com_tt_miniapp_component_nativeview_textarea_Textarea_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Textarea(int i, AbsoluteLayout absoluteLayout, TextAreaComponent component) {
        super(absoluteLayout);
        Intrinsics.checkNotNullParameter(absoluteLayout, "absoluteLayout");
        Intrinsics.checkNotNullParameter(component, "component");
        this.viewId = i;
        this.absoluteLayout = absoluteLayout;
        this.component = component;
        this.textareaId = String.valueOf(i);
        this.adjustPosition = true;
        this.stack = new Stack<>();
        this.holdKeyboard = true;
        this.lastGeoHeight = -1;
        this.keyboardObserver = new IKeyboardObserver() { // from class: com.tt.miniapp.component.nativeview.textarea.Textarea$keyboardObserver$1
            @Override // com.bytedance.bdp.serviceapi.defaults.keyboarddetect.IKeyboardObserver
            public final void onKeyboardHeightChanged(int i2, int i3) {
                this.this$0.publishTextareaKeyboardHeightChange(false);
            }
        };
    }

    @Override // X.InterfaceC1796710wkM
    public void onLayoutChanged(int i, int i2, int i3, int i4) throws JSONException {
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = getCurrentLines();
        int i5 = this.lastGeoHeight;
        if (i5 != -1 && i4 != i5 && isFocused()) {
            smoothOffsetTopAndBottom();
        }
        int i6 = this.curLineCount;
        int i7 = intRef.element;
        if (i6 != i7) {
            this.curLineCount = i7;
            syncHeightChangeToJs();
        } else if (i4 != this.lastGeoHeight) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.tt.miniapp.component.nativeview.textarea.Textarea.onLayoutChanged.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    intRef.element = this.getCurrentLines();
                    Textarea textarea = this;
                    int i8 = textarea.curLineCount;
                    int i9 = intRef.element;
                    if (i8 != i9) {
                        textarea.curLineCount = i9;
                        textarea.syncHeightChangeToJs();
                    }
                }
            });
        }
        this.lastGeoHeight = i4;
    }
}
