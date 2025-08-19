package com.tt.miniapp.component.nativeview.input;

import X.C0XNL;
import android.app.Activity;
import android.graphics.Rect;
import android.text.TextUtils;
import android.text.method.DigitsKeyListener;
import android.text.method.PasswordTransformationMethod;
import android.text.method.SingleLineTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.NativeDimenUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.InputMethodUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.keyboarddetect.IKeyboardObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.IKeyBoardStateChange;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.component.nativeview.CustomEditText;
import com.tt.miniapp.component.nativeview.InputComponent;
import com.tt.miniapp.keyboarddetect.KeyBoardHeightService;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.miniapp.view.webcore.BaseWebView;
import com.tt.miniapp.view.webcore.scroller.WebViewScroller;
import com.tt.miniapphost.EventHelper;
import com.tt.miniapphost.util.JsonBuilder;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class Input extends CustomEditText implements InputComponent, View.OnFocusChangeListener {
    public static final Companion Companion = new Companion();
    public boolean adjustPosition;
    public final InputNativeComponent component;
    public boolean confirmHold;
    public String dataObject;
    public boolean hasSentKeyboardShow;
    public boolean holdKeyboard;
    public String inputId;
    public final IKeyBoardStateChange keyBoardStateChange;
    public final IKeyboardObserver keyboardObserver;
    public int marginBottom;
    public final AbsoluteLayout parentView;
    public int publishedKeyboardHeight;
    public int sendKeyboardShowRetryCount;
    public Input$sendOnInputFocusRunnable$1 sendOnInputFocusRunnable;
    public boolean shouldSendConfirm;
    public final int viewId;

    public static final class Companion {
    }

    @Override // com.tt.miniapp.component.nativeview.InputComponent
    public String getType() {
        return "input";
    }

    @Override // com.tt.miniapp.component.nativeview.InputComponent
    public boolean isFixed() {
        return false;
    }

    @Override // com.tt.miniapp.component.nativeview.CustomEditText, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_component_nativeview_input_Input_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final InputNativeComponent getComponent() {
        return this.component;
    }

    public final boolean getHoldKeyboard() {
        return this.holdKeyboard;
    }

    public final int getMarginBottom() {
        return this.marginBottom;
    }

    public final AbsoluteLayout getParentView() {
        return this.parentView;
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

    public final BdpAppContext getMiniAppContext() {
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

    @Override // com.tt.miniapp.component.nativeview.InputComponent
    public String getValue() {
        return String.valueOf(getText());
    }

    private final int getRealKeyboardHeight() {
        int keyboardHeight = ((KeyBoardHeightService) getMiniAppContext().getService(KeyBoardHeightService.class)).getKeyboardHeight();
        if (keyboardHeight == 0) {
            return 0;
        }
        return keyboardHeight;
    }

    public final void adjustOffsetIfNeed() {
        if (hasFocus() && this.adjustPosition) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.tt.miniapp.component.nativeview.input.Input.adjustOffsetIfNeed.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iComputeOffsetWhenKeyboardShow;
                    WebViewManager.IRender webViewRuntime = Input.this.getComponent().getWebViewRuntime();
                    Intrinsics.checkNotNull(webViewRuntime);
                    WebViewScroller scroller = webViewRuntime.getScroller();
                    if (scroller != null && (iComputeOffsetWhenKeyboardShow = scroller.computeOffsetWhenKeyboardShow(Input.this, 1)) != 0) {
                        WebViewManager.IRender webViewRuntime2 = Input.this.getComponent().getWebViewRuntime();
                        Intrinsics.checkNotNull(webViewRuntime2);
                        webViewRuntime2.smoothOffsetTopAndBottom(iComputeOffsetWhenKeyboardShow);
                    }
                }
            });
        }
    }

    @Override // com.tt.miniapp.component.nativeview.CustomEditText
    public void onConfirmClick() throws JSONException {
        if (!this.confirmHold) {
            this.shouldSendConfirm = true;
            InputMethodUtil.hideSoftKeyboard(this, getContext().getApplicationContext());
        } else {
            publishInputConfirmEvent();
        }
    }

    private final void publishInputConfirmEvent() throws JSONException {
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("value", getValue());
        jsonBuilder.put("inputId", this.inputId);
        jsonBuilder.put("cursor", Integer.valueOf(getCursor()));
        JSONObject jSONObjectBuild = jsonBuilder.build();
        InputNativeComponent inputNativeComponent = this.component;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectBuild);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "resObject.toString()");
        inputNativeComponent.publishEventToWebView("onInputConfirm", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    @Override // com.tt.miniapp.component.nativeview.InputComponent
    public int getRangeToBottom() {
        Activity currentActivity = getMiniAppContext().getCurrentActivity();
        if (currentActivity == null) {
            return 0;
        }
        int measuredHeight = getMeasuredHeight();
        int i = this.marginBottom;
        if (i > 0) {
            measuredHeight += i;
        }
        Rect rect = new Rect();
        getGlobalVisibleRect(rect);
        int realScreenHeight = (UIUtils.getRealScreenHeight(currentActivity) - rect.top) - measuredHeight;
        if (realScreenHeight <= 0) {
            return 0;
        }
        return realScreenHeight;
    }

    @Override // com.tt.miniapp.component.nativeview.CustomEditText
    public void syncChangeToJs() throws JSONException {
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("value", getValue());
        jsonBuilder.put("inputId", this.inputId);
        jsonBuilder.put("cursor", Integer.valueOf(getCursor()));
        jsonBuilder.put("data", this.dataObject);
        JSONObject jSONObjectBuild = jsonBuilder.build();
        InputNativeComponent inputNativeComponent = this.component;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectBuild);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jsonObject.toString()");
        inputNativeComponent.publishEventToJscAndWebView("onKeyboardValueChange", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    private final void publishInputBlurEvent() throws JSONException {
        if (!this.hasSentKeyboardShow) {
            publishInputFocusEvent();
            TimonTransmit.android_view_View_removeCallbacks(this, this.sendOnInputFocusRunnable);
        }
        this.hasSentKeyboardShow = false;
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("value", getValue());
        jsonBuilder.put("inputId", this.inputId);
        jsonBuilder.put("cursor", Integer.valueOf(getCursor()));
        JSONObject jSONObjectBuild = jsonBuilder.build();
        InputNativeComponent inputNativeComponent = this.component;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectBuild);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "resObject.toString()");
        inputNativeComponent.publishEventToWebView("onInputBlur", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public final void publishInputFocusEvent() throws JSONException {
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("inputId", this.inputId);
        jsonBuilder.put("value", getValue());
        jsonBuilder.put("height", Integer.valueOf(NativeDimenUtil.convertPxToRx(((KeyBoardHeightService) this.component.getMiniAppContext().getService(KeyBoardHeightService.class)).getKeyboardHeight())));
        JSONObject jSONObjectBuild = jsonBuilder.build();
        InputNativeComponent inputNativeComponent = this.component;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectBuild);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jsonBuilder.toString()");
        inputNativeComponent.publishEventToWebView("onInputFocus", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public final void removeView() {
        EventHelper.reportInputPerformance(getMiniAppContext(), getFocusTimes(), getValueChangeTimes(), getDuration(), "input");
        ((KeyBoardHeightService) getMiniAppContext().getService(KeyBoardHeightService.class)).removeObserver(this.keyboardObserver);
        BdpLogger.i("Input", "removeView");
        WebViewManager.IRender webViewRuntime = this.component.getWebViewRuntime();
        Intrinsics.checkNotNull(webViewRuntime);
        webViewRuntime.unregisterKeyboardStateChange(this.keyBoardStateChange);
        WebViewManager.IRender webViewRuntime2 = this.component.getWebViewRuntime();
        Intrinsics.checkNotNull(webViewRuntime2);
        IBdpTTWebComponentPluginManager pluginManager = webViewRuntime2.getWebView().getPluginManager();
        if (pluginManager != null) {
            pluginManager.unbindComponent(this.inputId, this);
        }
    }

    public final void setHoldKeyboard(boolean z) {
        this.holdKeyboard = z;
    }

    public final void setMarginBottom(int i) {
        this.marginBottom = i;
    }

    @Override // com.tt.miniapp.component.nativeview.InputComponent
    public void setValue(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        CustomEditText.setInputValue$default(this, value, null, false, 4, null);
    }

    private final void updateSelectionOrCursor(InputModel inputModel) {
        if (inputModel.hasSelectionEnd) {
            setSelectionEnd(inputModel.selectionEnd);
        }
        if (inputModel.hasSelectionStart) {
            setSelectionStart(inputModel.selectionStart);
        }
        if (inputModel.hasCursor) {
            setSelection(inputModel.cursor);
        }
    }

    private final void updatePlaceholderStyle(PlaceholderStyle placeholderStyle) {
        setHintTextColor(UIUtils.parseRGBAColor(placeholderStyle.color, "#888888"));
        getHintFontStyle().setFontSize(placeholderStyle.fontSize);
        getHintFontStyle().setFontBold(TextUtils.equals(placeholderStyle.fontWeight, "bold"));
    }

    public boolean com_tt_miniapp_component_nativeview_input_Input__onTouchEvent$___twin___(MotionEvent motionEvent) {
        boolean zCheckHasConsumedMove = checkHasConsumedMove(motionEvent);
        if (motionEvent != null && motionEvent.getAction() == 1 && !zCheckHasConsumedMove) {
            postCancelEvent();
        } else {
            super.onTouchEvent(motionEvent);
            if (motionEvent == null || motionEvent.getAction() != 2) {
                return true;
            }
        }
        return false;
    }

    public final void publishInputErrorEvent(String errMsg) throws JSONException {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("inputId", this.inputId);
        jsonBuilder.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, errMsg);
        JSONObject jSONObjectBuild = jsonBuilder.build();
        InputNativeComponent inputNativeComponent = this.component;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectBuild);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jsonBuilder.toString()");
        inputNativeComponent.publishEventToJsc("onInputError", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public final void publishInputKeyboardHeightChange(boolean z) {
        boolean zHasFocus = hasFocus();
        if (z) {
            if (zHasFocus) {
                performPublishInputKeyboardHeightChange(NativeDimenUtil.convertPxToRx(getRealKeyboardHeight()));
                return;
            } else {
                performPublishInputKeyboardHeightChange(0);
                return;
            }
        }
        if (!zHasFocus) {
            return;
        }
        performPublishInputKeyboardHeightChange(NativeDimenUtil.convertPxToRx(getRealKeyboardHeight()));
    }

    private final void performPublishInputKeyboardHeightChange(int i) {
        if (i == this.publishedKeyboardHeight) {
            return;
        }
        this.publishedKeyboardHeight = i;
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("height", Integer.valueOf(i));
        jsonBuilder.put("inputId", this.inputId);
        jsonBuilder.put("duration", 0);
        InputNativeComponent inputNativeComponent = this.component;
        String string = jsonBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "jsonBuilder.toString()");
        inputNativeComponent.publishEventToWebView("onInputKeyboardHeightChange", string);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("performPublishInputKeyboardHeightChange, id = ");
        sb.append(getId());
        sb.append(", height = ");
        sb.append(i);
        BdpLogger.i("Input", StringBuilderCache.release(sb));
    }

    private final void updateInputType(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1034364087) {
            if (iHashCode != 3556653) {
                if (iHashCode == 95582509 && str.equals("digit")) {
                    setInputType(2);
                    setKeyListener(DigitsKeyListener.getInstance("0123456789."));
                    return;
                }
                return;
            }
            if (!str.equals("text")) {
                return;
            }
            setInputType(1);
            return;
        }
        if (!str.equals("number")) {
            return;
        }
        setInputType(2);
    }

    private final void updateTextStyle(Style style) {
        this.marginBottom = style.marginBottom;
        setBackgroundColor(UIUtils.parseRGBAColor(style.backgroundColor, "#00000000"));
        setTextColor(UIUtils.parseRGBAColor(style.color, "#000000"));
        getFontStyle().setFontSize(style.fontSize);
        getFontStyle().setFontBold(TextUtils.equals(style.fontWeight, "bold"));
        String str = style.textAlign;
        Intrinsics.checkNotNullExpressionValue(str, "style.textAlign");
        setGravity(setTextAline(str) | 16);
    }

    public final void addView(InputModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.dataObject = model.data;
        ((KeyBoardHeightService) getMiniAppContext().getService(KeyBoardHeightService.class)).addObserver(this.keyboardObserver);
        updateView(model, false);
        String str = model.inputId;
        Intrinsics.checkNotNullExpressionValue(str, "model.inputId");
        this.inputId = str;
        WebViewManager.IRender webViewRuntime = this.component.getWebViewRuntime();
        Intrinsics.checkNotNull(webViewRuntime);
        if (!webViewRuntime.getWebView().isEmbedModeEnabled()) {
            BdpLogger.e("Input", "embed mode is not enabled");
            publishInputErrorEvent("embed mode is not enabled");
        }
        WebViewManager.IRender webViewRuntime2 = this.component.getWebViewRuntime();
        Intrinsics.checkNotNull(webViewRuntime2);
        IBdpTTWebComponentPluginManager pluginManager = webViewRuntime2.getWebView().getPluginManager();
        if (pluginManager != null) {
            pluginManager.LJ(this.inputId, this, null);
        }
    }

    public static boolean com_tt_miniapp_component_nativeview_input_Input_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(Input input, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(input.com_tt_miniapp_component_nativeview_input_Input__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, input);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.inp.Input", "com_tt_miniapp_component_nativeview_input_Input_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View v, boolean z) throws JSONException {
        BaseWebView webView;
        Intrinsics.checkNotNullParameter(v, "v");
        if (z) {
            setFocusTimes(getFocusTimes() + 1);
            getFocusTimes();
            this.shouldSendConfirm = false;
        }
        publishInputKeyboardHeightChange(true);
        WebViewManager.IRender webViewRuntime = this.component.getWebViewRuntime();
        if (webViewRuntime != null && (webView = webViewRuntime.getWebView()) != null) {
            webView.setFocusableInTouchMode(!z);
        }
        if (z) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.tt.miniapp.component.nativeview.input.Input.onFocusChange.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Input.this.adjustOffsetIfNeed();
                    Input input = Input.this;
                    InputMethodUtil.showSoftKeyboardWeakly(input, input.getContext());
                }
            });
            TimonTransmit.android_view_View_postDelayed(this, this.sendOnInputFocusRunnable, 100L);
        } else {
            publishInputBlurEvent();
            if (!this.shouldSendConfirm) {
                return;
            }
            publishInputConfirmEvent();
        }
    }

    public final void updateView(InputModel model, boolean z) {
        final BaseWebView webView;
        int i;
        TransformationMethod singleLineTransformationMethod;
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.hasStyle) {
            Style style = model.style;
            Intrinsics.checkNotNullExpressionValue(style, "model.style");
            updateTextStyle(style);
        }
        if (model.hasPlaceholderStyle) {
            PlaceholderStyle placeholderStyle = model.placeholderStyle;
            Intrinsics.checkNotNullExpressionValue(placeholderStyle, "model.placeholderStyle");
            updatePlaceholderStyle(placeholderStyle);
        }
        if (model.hasAdjustPosition) {
            this.adjustPosition = model.adjustPosition;
        }
        if (model.hasHoldKeyboard) {
            this.holdKeyboard = model.holdKeyboard;
        }
        if (model.hasMaxlength) {
            setMaxLength(model.maxlength);
        }
        if (model.hasPlaceholder) {
            setHint(model.placeholder);
        }
        if (model.hasValue && !TextUtils.equals(getValue(), model.value)) {
            setInputValue(model.value, null, z);
        }
        if (model.hasPassword) {
            if (model.password) {
                singleLineTransformationMethod = PasswordTransformationMethod.getInstance();
            } else {
                singleLineTransformationMethod = SingleLineTransformationMethod.getInstance();
            }
            setTransformationMethod(singleLineTransformationMethod);
        }
        if (model.hasHidden) {
            if (model.hidden) {
                i = 8;
            } else {
                i = 0;
            }
            setVisibility(i);
        }
        if (model.hasDisabled) {
            setEnabled(!model.disabled);
        }
        if (model.hasType) {
            String str = model.type;
            Intrinsics.checkNotNullExpressionValue(str, "model.type");
            updateInputType(str);
        }
        if (model.hasConfirmType) {
            String str2 = model.confirmType;
            Intrinsics.checkNotNullExpressionValue(str2, "model.confirmType");
            updateImeOptions(str2);
        }
        if (model.hasConfirmHold) {
            this.confirmHold = model.confirmHold;
        }
        updateSelectionOrCursor(model);
        setFontStyle(TextUtils.isEmpty(getText()));
        WebViewManager.IRender webViewRuntime = this.component.getWebViewRuntime();
        if (webViewRuntime != null && (webView = webViewRuntime.getWebView()) != null && model.hasFocus) {
            if (model.focus) {
                TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: com.tt.miniapp.component.nativeview.input.Input.updateView.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Input.this.scrollToVisibleAreaIfNeed(webView);
                        Input.this.requestFocusWithSelection();
                        Input input = Input.this;
                        InputMethodUtil.showSoftKeyboardWeakly(input, input.getContext().getApplicationContext());
                    }
                }, 100L);
            }
            if (!model.focus && isFocused()) {
                clearFocus();
                InputMethodUtil.hideSoftKeyboard(this, getContext().getApplicationContext());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.tt.miniapp.component.nativeview.input.Input$sendOnInputFocusRunnable$1] */
    public Input(int i, AbsoluteLayout parentView, InputNativeComponent component) {
        super(parentView);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(component, "component");
        this.viewId = i;
        this.parentView = parentView;
        this.component = component;
        this.adjustPosition = true;
        this.inputId = String.valueOf(i);
        this.sendOnInputFocusRunnable = new Runnable() { // from class: com.tt.miniapp.component.nativeview.input.Input$sendOnInputFocusRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                Input input = this.this$0;
                if ((!input.hasSentKeyboardShow && ((KeyBoardHeightService) input.getMiniAppContext().getService(KeyBoardHeightService.class)).getKeyboardHeight() > 0) || this.this$0.sendKeyboardShowRetryCount > 20) {
                    Input input2 = this.this$0;
                    if (!input2.hasSentKeyboardShow) {
                        input2.publishInputFocusEvent();
                        this.this$0.hasSentKeyboardShow = true;
                    }
                }
                Input input3 = this.this$0;
                if (!input3.hasSentKeyboardShow) {
                    input3.sendKeyboardShowRetryCount++;
                    TimonTransmit.android_view_View_postDelayed(input3, this, 100L);
                }
            }
        };
        this.keyboardObserver = new IKeyboardObserver() { // from class: com.tt.miniapp.component.nativeview.input.Input$keyboardObserver$1
            @Override // com.bytedance.bdp.serviceapi.defaults.keyboarddetect.IKeyboardObserver
            public final void onKeyboardHeightChanged(int i2, int i3) {
                this.this$0.publishInputKeyboardHeightChange(false);
            }
        };
        IKeyBoardStateChange iKeyBoardStateChange = new IKeyBoardStateChange() { // from class: com.tt.miniapp.component.nativeview.input.Input$keyBoardStateChange$1
            @Override // com.tt.miniapp.IKeyBoardStateChange
            public void onKeyboardShow(int i2, int i3) {
            }

            @Override // com.tt.miniapp.IKeyBoardStateChange
            public void onKeyboardHide() {
                this.this$0.clearFocus();
            }
        };
        this.keyBoardStateChange = iKeyBoardStateChange;
        setSingleLine();
        setImeOptions(6);
        setBackgroundColor(0);
        setPadding(0, 0, 0, 0);
        setOnFocusChangeListener(this);
        WebViewManager.IRender webViewRuntime = component.getWebViewRuntime();
        Intrinsics.checkNotNull(webViewRuntime);
        webViewRuntime.registerKeyboardStateChange(iKeyBoardStateChange);
    }
}
