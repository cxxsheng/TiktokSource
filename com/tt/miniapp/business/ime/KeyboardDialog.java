package com.tt.miniapp.business.ime;

import X.C0XNL;
import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.IBinder;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.view.KeyboardInputView;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS149S1200000_20;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class KeyboardDialog {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public final Application context;
    public final Dialog dialog;
    public int keyboardHeight;
    public final KeyboardInputView keyboardInputView;
    public OnKeyboardListener onKeyboardListener;

    public interface ActionCallback {
        void onFailure(String str);

        void onSucceed();
    }

    public static final class Companion {
    }

    /* loaded from: classes4.dex */
    public interface OnKeyboardListener {
        void onKeyboardHeightChanged(int i);
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final int getKeyboardHeight() {
        return this.keyboardHeight;
    }

    public final OnKeyboardListener getOnKeyboardListener() {
        return this.onKeyboardListener;
    }

    public final void onHideKeyboard() throws JSONException {
        if (this.dialog.isShowing()) {
            onKeyboardComplete();
            this.dialog.dismiss();
        }
        onKeyboardHeightChanged(0);
    }

    private final void onKeyboardComplete() throws JSONException {
        EditText editText = this.keyboardInputView.getEditText();
        if (editText != null) {
            JSONObject jSONObject = new JSONObject();
            Object text = editText.getText();
            if (text == null) {
                text = "";
            }
            jSONObject.put("value", text.toString());
            ((JsRuntimeService) this.appContext.getService(JsRuntimeService.class)).sendJsonDataToJsCore("onGameKeyboardComplete", jSONObject).start();
        }
    }

    public final void onKeyboardConfirm() throws JSONException {
        EditText editText = this.keyboardInputView.getEditText();
        if (editText != null) {
            JSONObject jSONObject = new JSONObject();
            Object text = editText.getText();
            if (text == null) {
                text = "";
            }
            jSONObject.put("value", text.toString());
            ((JsRuntimeService) this.appContext.getService(JsRuntimeService.class)).sendJsonDataToJsCore("onGameKeyboardConfirm", jSONObject).start();
        }
    }

    public final void onKeyboardInput() throws JSONException {
        EditText editText = this.keyboardInputView.getEditText();
        if (editText != null) {
            JSONObject jSONObject = new JSONObject();
            Object text = editText.getText();
            if (text == null) {
                text = "";
            }
            jSONObject.put("value", text.toString());
            ((JsRuntimeService) this.appContext.getService(JsRuntimeService.class)).sendJsonDataToJsCore("onGameKeyboardInput", jSONObject).start();
        }
    }

    public final boolean hideSoftInputFromWindow() throws JSONException {
        boolean z;
        IBinder windowToken;
        boolean zHideSoftInputFromWindow = false;
        if (this.keyboardHeight <= 0 && this.dialog.isShowing()) {
            z = true;
        } else {
            z = false;
        }
        try {
            try {
                EditText editText = this.keyboardInputView.getEditText();
                if (editText != null && (windowToken = editText.getWindowToken()) != null) {
                    InputMethodManager inputMethodManager = (InputMethodManager) this.context.getSystemService("input_method");
                    if (inputMethodManager != null) {
                        zHideSoftInputFromWindow = inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
                    }
                    if (z) {
                        onKeyboardComplete();
                        this.dialog.dismiss();
                    }
                    return zHideSoftInputFromWindow;
                }
                if (z) {
                    onKeyboardComplete();
                    this.dialog.dismiss();
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.bu.ime1.key5", "hisofinpfwi", "java/lang/Exception", ProfileManager.VERSION);
                if (z) {
                    onKeyboardComplete();
                    this.dialog.dismiss();
                }
                return zHideSoftInputFromWindow;
            }
        } catch (Throwable th) {
            if (z) {
                onKeyboardComplete();
                this.dialog.dismiss();
            }
            throw th;
        }
    }

    public final void setOnKeyboardListener(OnKeyboardListener onKeyboardListener) {
        this.onKeyboardListener = onKeyboardListener;
    }

    public final void onKeyboardHeightChanged(int i) {
        this.keyboardHeight = i;
        OnKeyboardListener onKeyboardListener = this.onKeyboardListener;
        if (onKeyboardListener != null) {
            onKeyboardListener.onKeyboardHeightChanged(i);
        }
    }

    public final void hideKeyboard(ActionCallback actionCallback) {
        if (!this.keyboardInputView.isValid()) {
            if (actionCallback != null) {
                actionCallback.onFailure("KeyboardInputView is invalid.");
                return;
            }
            return;
        }
        BdpPool.runOnMain(new ALambdaS545S0200000_20(this, actionCallback, 101));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0008 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int getConfirmAction(java.lang.String r3) {
        /*
            r2 = this;
            int r0 = r3.hashCode()
            r1 = 6
            switch(r0) {
                case -906336856: goto L27;
                case 3304: goto L1d;
                case 3089282: goto L31;
                case 3377907: goto L13;
                case 3526536: goto L9;
                default: goto L8;
            }
        L8:
            return r1
        L9:
            java.lang.String r0 = "send"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L8
            r1 = 4
            return r1
        L13:
            java.lang.String r0 = "next"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L8
            r1 = 5
            return r1
        L1d:
            java.lang.String r0 = "go"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L8
            r1 = 2
            return r1
        L27:
            java.lang.String r0 = "search"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L8
            r1 = 3
            return r1
        L31:
            java.lang.String r0 = "done"
            r3.equals(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.business.ime.KeyboardDialog.getConfirmAction(java.lang.String):int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int getConfirmText(java.lang.String r3) {
        /*
            r2 = this;
            int r0 = r3.hashCode()
            r1 = 2131843471(0x7f11598f, float:1.9320307E38)
            switch(r0) {
                case -906336856: goto L2f;
                case 3304: goto L23;
                case 3089282: goto L3b;
                case 3377907: goto L17;
                case 3526536: goto Lb;
                default: goto La;
            }
        La:
            return r1
        Lb:
            java.lang.String r0 = "send"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto La
            r1 = 2131843552(0x7f1159e0, float:1.9320472E38)
            return r1
        L17:
            java.lang.String r0 = "next"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto La
            r1 = 2131843550(0x7f1159de, float:1.9320468E38)
            return r1
        L23:
            java.lang.String r0 = "go"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto La
            r1 = 2131843549(0x7f1159dd, float:1.9320466E38)
            return r1
        L2f:
            java.lang.String r0 = "search"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto La
            r1 = 2131843758(0x7f115aae, float:1.932089E38)
            return r1
        L3b:
            java.lang.String r0 = "done"
            r3.equals(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.business.ime.KeyboardDialog.getConfirmText(java.lang.String):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, android.widget.LinearLayout] */
    public KeyboardDialog(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        Application applicationContext = appContext.getApplicationContext();
        this.context = applicationContext;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? linearLayout = new LinearLayout(applicationContext);
        linearLayout.setOrientation(1);
        objectRef.element = linearLayout;
        FrameLayout frameLayout = new FrameLayout(applicationContext);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.weight = 1.0f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new View.OnClickListener() { // from class: com.tt.miniapp.business.ime.KeyboardDialog$blankView$1$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_business_ime_KeyboardDialog$blankView$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_business_ime_KeyboardDialog$blankView$1$1__onClick$___twin___(View view) throws JSONException {
                this.this$0.hideSoftInputFromWindow();
            }

            public static void com_tt_miniapp_business_ime_KeyboardDialog$blankView$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(KeyboardDialog$blankView$1$1 keyboardDialog$blankView$1$1, View view) throws JSONException {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_business_ime_KeyboardDialog$blankView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(keyboardDialog$blankView$1$1, view);
                } else {
                    OperateMonitor.onClick(view, keyboardDialog$blankView$1$1.getClass().getName());
                    com_tt_miniapp_business_ime_KeyboardDialog$blankView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(keyboardDialog$blankView$1$1, view);
                }
            }

            public static void com_tt_miniapp_business_ime_KeyboardDialog$blankView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(KeyboardDialog$blankView$1$1 keyboardDialog$blankView$1$1, View view) throws JSONException {
                String simpleName;
                keyboardDialog$blankView$1$1.com_tt_miniapp_business_ime_KeyboardDialog$blankView$1$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(keyboardDialog$blankView$1$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.bu.ime1.KeyboardDialog$blankView$1$1", "com_tt_miniapp_business_ime_KeyboardDialog$blankView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        frameLayout.setBackground(new ColorDrawable(0));
        ((ViewGroup) objectRef.element).addView(frameLayout, layoutParams);
        KeyboardInputView keyboardInputView = new KeyboardInputView(applicationContext);
        ((ViewGroup) objectRef.element).addView(keyboardInputView, new LinearLayout.LayoutParams(-1, -2));
        this.keyboardInputView = keyboardInputView;
        Activity currentActivity = appContext.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        this.dialog = new Dialog(objectRef, this, currentActivity, R.style.__res_0x7f12097f) { // from class: com.tt.miniapp.business.ime.KeyboardDialog.2
            public final /* synthetic */ KeyboardDialog this$0;

            public void com_tt_miniapp_business_ime_KeyboardDialog$2__hide$___twin___() {
                super.hide();
            }

            public void com_tt_miniapp_business_ime_KeyboardDialog$2__onStart$___twin___() {
                INVOKESPECIAL_com_tt_miniapp_business_ime_KeyboardDialog$2_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
            }

            public void com_tt_miniapp_business_ime_KeyboardDialog$2__onStop$___twin___() {
                super.onStop();
            }

            @Override // android.app.Dialog
            public void hide() {
                com_tt_miniapp_business_ime_KeyboardDialog$2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
            }

            @Override // android.app.Dialog
            public void onStart() {
                com_tt_miniapp_business_ime_KeyboardDialog$2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
            }

            @Override // android.app.Dialog
            public void onStop() {
                com_tt_miniapp_business_ime_KeyboardDialog$2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
            }

            @Override // android.app.Dialog, android.view.Window.Callback
            public void onAttachedToWindow() {
                super.onAttachedToWindow();
                EditText editText = this.this$0.keyboardInputView.getEditText();
                if (editText != null) {
                    this.this$0.keyboardInputView.requestKeyboardFocus();
                    InputMethodManager inputMethodManager = (InputMethodManager) editText.getContext().getSystemService("input_method");
                    if (inputMethodManager != null) {
                        inputMethodManager.showSoftInput(editText, 2, null);
                    }
                }
            }

            public static void INVOKESPECIAL_com_tt_miniapp_business_ime_KeyboardDialog$2_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
                if (EnableUIActionAddFeMsgSetting.enable) {
                    UIActionUtil.INSTANCE.callStartDialog(dialog);
                }
                super.onStart();
            }

            public static void com_tt_miniapp_business_ime_KeyboardDialog$2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(AnonymousClass2 anonymousClass2) {
                if (C1261570ipE.LIZIZ()) {
                    C818860VxZ.LIZ.LIZ(anonymousClass2, false);
                }
                anonymousClass2.com_tt_miniapp_business_ime_KeyboardDialog$2__hide$___twin___();
            }

            public static void com_tt_miniapp_business_ime_KeyboardDialog$2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(AnonymousClass2 anonymousClass2) {
                if (C1261570ipE.LIZIZ()) {
                    C818860VxZ.LIZ.LIZ(anonymousClass2, true);
                }
                anonymousClass2.com_tt_miniapp_business_ime_KeyboardDialog$2__onStart$___twin___();
            }

            public static void com_tt_miniapp_business_ime_KeyboardDialog$2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(AnonymousClass2 anonymousClass2) {
                if (C1261570ipE.LIZIZ()) {
                    C818860VxZ.LIZ.LIZ(anonymousClass2, false);
                }
                anonymousClass2.com_tt_miniapp_business_ime_KeyboardDialog$2__onStop$___twin___();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                WindowManager.LayoutParams attributes;
                super(currentActivity, i);
                this.this$0 = this;
                setContentView(objectRef.element);
                Window window = getWindow();
                if (window != null && (attributes = window.getAttributes()) != null) {
                    attributes.width = -1;
                    attributes.height = -1;
                    attributes.gravity = 80;
                    Window window2 = getWindow();
                    if (window2 != null) {
                        window2.setAttributes(attributes);
                    }
                }
                Window window3 = getWindow();
                if (window3 != null) {
                    window3.setSoftInputMode(4);
                }
            }
        };
        EditText editText = keyboardInputView.getEditText();
        if (editText != null) {
            editText.addTextChangedListener(new TextWatcher() { // from class: com.tt.miniapp.business.ime.KeyboardDialog.3
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) throws JSONException {
                    KeyboardDialog.this.onKeyboardInput();
                }
            });
        }
        frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.tt.miniapp.business.ime.KeyboardDialog.4
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) throws JSONException {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                Window window = KeyboardDialog.this.dialog.getWindow();
                if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(objectRef.element, iArr);
                    int screenHeight = UIUtils.getScreenHeight(KeyboardDialog.this.context) - (iArr[1] + viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight());
                    if (screenHeight <= 0 && KeyboardDialog.this.getKeyboardHeight() > 0) {
                        KeyboardDialog.this.onHideKeyboard();
                    } else {
                        KeyboardDialog.this.onKeyboardHeightChanged(screenHeight);
                    }
                }
            }
        });
    }

    public final void setConfirmText(final boolean z, String str) {
        TextView confirmTextView = this.keyboardInputView.getConfirmTextView();
        if (confirmTextView != null) {
            confirmTextView.setText(getConfirmText(str));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(confirmTextView, new View.OnClickListener() { // from class: com.tt.miniapp.business.ime.KeyboardDialog$setConfirmText$1$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws JSONException {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_business_ime_KeyboardDialog$setConfirmText$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_business_ime_KeyboardDialog$setConfirmText$1$1__onClick$___twin___(View view) throws JSONException {
                    BdpLogger.i("KeyboardDialog", "Keyboard Confirmation Button Clicked");
                    this.this$0.onKeyboardConfirm();
                    if (!z) {
                        this.this$0.hideSoftInputFromWindow();
                    }
                }

                public static void com_tt_miniapp_business_ime_KeyboardDialog$setConfirmText$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(KeyboardDialog$setConfirmText$1$1 keyboardDialog$setConfirmText$1$1, View view) throws JSONException {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_business_ime_KeyboardDialog$setConfirmText$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(keyboardDialog$setConfirmText$1$1, view);
                    } else {
                        OperateMonitor.onClick(view, keyboardDialog$setConfirmText$1$1.getClass().getName());
                        com_tt_miniapp_business_ime_KeyboardDialog$setConfirmText$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(keyboardDialog$setConfirmText$1$1, view);
                    }
                }

                public static void com_tt_miniapp_business_ime_KeyboardDialog$setConfirmText$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(KeyboardDialog$setConfirmText$1$1 keyboardDialog$setConfirmText$1$1, View view) throws JSONException {
                    String simpleName;
                    keyboardDialog$setConfirmText$1$1.com_tt_miniapp_business_ime_KeyboardDialog$setConfirmText$1$1__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(keyboardDialog$setConfirmText$1$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.bu.ime1.KeyboardDialog$setConfirmText$1$1", "com_tt_miniapp_business_ime_KeyboardDialog$setConfirmText$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public final void updateKeyboardValue(String value, ActionCallback actionCallback) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!this.keyboardInputView.isValid()) {
            if (actionCallback != null) {
                actionCallback.onFailure("KeyboardInputView is invalid.");
                return;
            }
            return;
        }
        BdpPool.runOnMain(new ALambdaS149S1200000_20(this, actionCallback, value, 7));
    }

    public final void setEditText(String str, int i, final boolean z, final boolean z2, String str2) {
        EditText editText = this.keyboardInputView.getEditText();
        if (editText == null) {
            return;
        }
        BdpLogger.i("KeyboardDialog", str);
        editText.setImeOptions(getConfirmAction(str2) | 268435456);
        editText.setSingleLine(!z);
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        editText.setText(str);
        CharSequence text = editText.getText();
        if (text == null) {
            text = "";
        }
        editText.setSelection(text.length());
        editText.setMaxHeight((int) UIUtils.dip2Px(this.context, 55.0f));
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.tt.miniapp.business.ime.KeyboardDialog.setEditText.1
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) throws JSONException {
                if (!z) {
                    if (i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5 || i2 == 6) {
                        this.onKeyboardConfirm();
                    }
                    return z2;
                }
                return false;
            }
        });
    }

    public final void showKeyboard(final boolean z, final String confirmType, final String defaultValue, final int i, final boolean z2, final ActionCallback actionCallback) {
        Intrinsics.checkNotNullParameter(confirmType, "confirmType");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (!this.keyboardInputView.isValid()) {
            if (actionCallback != null) {
                actionCallback.onFailure("KeyboardInputView is invalid.");
                return;
            }
            return;
        }
        BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.business.ime.KeyboardDialog.showKeyboard.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    KeyboardDialog.this.setConfirmText(z, confirmType);
                    KeyboardDialog.this.setEditText(defaultValue, i, z2, z, confirmType);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(KeyboardDialog.this.dialog);
                    ActionCallback actionCallback2 = actionCallback;
                    if (actionCallback2 != null) {
                        actionCallback2.onSucceed();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.bu.ime1.KeyboardDialog$showKeyboard$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ActionCallback actionCallback3 = actionCallback;
                    if (actionCallback3 != null) {
                        actionCallback3.onFailure("Failed to show ime.");
                    }
                }
            }
        });
    }
}
