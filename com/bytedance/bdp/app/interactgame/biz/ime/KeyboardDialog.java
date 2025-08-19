package com.bytedance.bdp.app.interactgame.biz.ime;

import X.C1261570ipE;
import X.C496440JSd;
import X.C818860VxZ;
import X.C840920Ws3;
import X.InterfaceC484350IsI;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.IBinder;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.interactgame.biz.ime.KeyboardDialog;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class KeyboardDialog {
    public final BdpAppContext LIZ;
    public final Application LIZIZ;
    public final AnonymousClass2 LIZJ;
    public final C840920Ws3 LIZLLL;
    public int LJ;
    public InterfaceC484350IsI LJFF;

    public final void LIZJ() throws JSONException {
        EditText editText = this.LIZLLL.getEditText();
        if (editText != null) {
            JSONObject jSONObject = new JSONObject();
            Object text = editText.getText();
            if (text == null) {
                text = "";
            }
            jSONObject.put("value", text.toString());
            ((JsRuntimeService) this.LIZ.getService(JsRuntimeService.class)).sendJsonDataToJsCore("onKeyboardComplete", jSONObject).start();
        }
    }

    public final void LIZLLL() throws JSONException {
        EditText editText = this.LIZLLL.getEditText();
        if (editText != null) {
            JSONObject jSONObject = new JSONObject();
            Object text = editText.getText();
            if (text == null) {
                text = "";
            }
            jSONObject.put("value", text.toString());
            ((JsRuntimeService) this.LIZ.getService(JsRuntimeService.class)).sendJsonDataToJsCore("onKeyboardConfirm", jSONObject).start();
        }
    }

    public final boolean LIZIZ() {
        boolean z;
        IBinder windowToken;
        boolean zHideSoftInputFromWindow = false;
        if (this.LJ <= 0 && isShowing()) {
            z = true;
        } else {
            z = false;
        }
        try {
            try {
                EditText editText = this.LIZLLL.getEditText();
                if (editText != null && (windowToken = editText.getWindowToken()) != null) {
                    InputMethodManager inputMethodManager = (InputMethodManager) this.LIZIZ.getSystemService("input_method");
                    if (inputMethodManager != null) {
                        zHideSoftInputFromWindow = inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
                    }
                    if (z) {
                        LIZJ();
                        dismiss();
                    }
                    return zHideSoftInputFromWindow;
                }
                if (z) {
                    LIZJ();
                    dismiss();
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.ime1.key5", "hisofinpfwi", "java/lang/Exception", ProfileManager.VERSION);
                if (z) {
                    LIZJ();
                    dismiss();
                }
                return zHideSoftInputFromWindow;
            }
        } catch (Throwable th) {
            if (z) {
                LIZJ();
                dismiss();
            }
            throw th;
        }
    }

    public final void LIZ(C496440JSd c496440JSd) {
        C840920Ws3 c840920Ws3 = this.LIZLLL;
        if (c840920Ws3.a != null && c840920Ws3.b != null) {
            BdpPool.runOnMain(new ALambdaS545S0200000_20(this, c496440JSd, 5));
        } else if (c496440JSd != null) {
            c496440JSd.onFailure("KeyboardInputView is invalid.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.bytedance.bdp.app.interactgame.biz.ime.KeyboardDialog$2] */
    public KeyboardDialog(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
        Application applicationContext = appContext.getApplicationContext();
        this.LIZIZ = applicationContext;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? linearLayout = new LinearLayout(applicationContext);
        linearLayout.setOrientation(1);
        objectRef.element = linearLayout;
        FrameLayout frameLayout = new FrameLayout(applicationContext);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.weight = 1.0f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(this, 1019));
        frameLayout.setBackground(new ColorDrawable(0));
        ((ViewGroup) objectRef.element).addView(frameLayout, layoutParams);
        C840920Ws3 c840920Ws3 = new C840920Ws3(applicationContext);
        ((ViewGroup) objectRef.element).addView(c840920Ws3, new LinearLayout.LayoutParams(-1, -2));
        this.LIZLLL = c840920Ws3;
        Activity currentActivity = appContext.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        this.LIZJ = new Dialog(objectRef, this, currentActivity, R.style.__res_0x7f12097f) { // from class: com.bytedance.bdp.app.interactgame.biz.ime.KeyboardDialog.2
            public final /* synthetic */ KeyboardDialog this$0;

            public void com_bytedance_bdp_app_interactgame_biz_ime_KeyboardDialog$2__hide$___twin___() {
                super.hide();
            }

            public void com_bytedance_bdp_app_interactgame_biz_ime_KeyboardDialog$2__onStart$___twin___() {
                INVOKESPECIAL_com_bytedance_bdp_app_interactgame_biz_ime_KeyboardDialog$2_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
            }

            public void com_bytedance_bdp_app_interactgame_biz_ime_KeyboardDialog$2__onStop$___twin___() {
                super.onStop();
            }

            @Override // android.app.Dialog
            public void hide() {
                com_bytedance_bdp_app_interactgame_biz_ime_KeyboardDialog$2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
            }

            @Override // android.app.Dialog
            public void onStart() {
                com_bytedance_bdp_app_interactgame_biz_ime_KeyboardDialog$2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
            }

            @Override // android.app.Dialog
            public void onStop() {
                com_bytedance_bdp_app_interactgame_biz_ime_KeyboardDialog$2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
            }

            @Override // android.app.Dialog, android.view.Window.Callback
            public void onAttachedToWindow() {
                super.onAttachedToWindow();
                EditText editText = this.this$0.LIZLLL.getEditText();
                if (editText != null) {
                    C840920Ws3 c840920Ws32 = this.this$0.LIZLLL;
                    EditText editText2 = c840920Ws32.a;
                    if (editText2 != null && !editText2.hasFocus()) {
                        c840920Ws32.a.requestFocus();
                    }
                    InputMethodManager inputMethodManager = (InputMethodManager) editText.getContext().getSystemService("input_method");
                    if (inputMethodManager != null) {
                        inputMethodManager.showSoftInput(editText, 2, null);
                    }
                }
            }

            public static void INVOKESPECIAL_com_bytedance_bdp_app_interactgame_biz_ime_KeyboardDialog$2_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
                if (EnableUIActionAddFeMsgSetting.enable) {
                    UIActionUtil.INSTANCE.callStartDialog(dialog);
                }
                super.onStart();
            }

            public static void com_bytedance_bdp_app_interactgame_biz_ime_KeyboardDialog$2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(AnonymousClass2 anonymousClass2) {
                if (C1261570ipE.LIZIZ()) {
                    C818860VxZ.LIZ.LIZ(anonymousClass2, false);
                }
                anonymousClass2.com_bytedance_bdp_app_interactgame_biz_ime_KeyboardDialog$2__hide$___twin___();
            }

            public static void com_bytedance_bdp_app_interactgame_biz_ime_KeyboardDialog$2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(AnonymousClass2 anonymousClass2) {
                if (C1261570ipE.LIZIZ()) {
                    C818860VxZ.LIZ.LIZ(anonymousClass2, true);
                }
                anonymousClass2.com_bytedance_bdp_app_interactgame_biz_ime_KeyboardDialog$2__onStart$___twin___();
            }

            public static void com_bytedance_bdp_app_interactgame_biz_ime_KeyboardDialog$2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(AnonymousClass2 anonymousClass2) {
                if (C1261570ipE.LIZIZ()) {
                    C818860VxZ.LIZ.LIZ(anonymousClass2, false);
                }
                anonymousClass2.com_bytedance_bdp_app_interactgame_biz_ime_KeyboardDialog$2__onStop$___twin___();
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
        EditText editText = c840920Ws3.getEditText();
        if (editText != null) {
            editText.addTextChangedListener(new TextWatcher() { // from class: X.0Wsi
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) throws JSONException {
                    KeyboardDialog keyboardDialog = this.a;
                    EditText editText2 = keyboardDialog.LIZLLL.getEditText();
                    if (editText2 != null) {
                        JSONObject jSONObject = new JSONObject();
                        Object text = editText2.getText();
                        if (text == null) {
                            text = "";
                        }
                        jSONObject.put("value", text.toString());
                        ((JsRuntimeService) keyboardDialog.LIZ.getService(JsRuntimeService.class)).sendJsonDataToJsCore("onKeyboardInput", jSONObject).start();
                    }
                }
            });
        }
        frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Wsh
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) throws JSONException {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                Window window = getWindow();
                if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(objectRef.element, iArr);
                    int screenHeight = UIUtils.getScreenHeight(this.a.LIZIZ) - (iArr[1] + viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight());
                    if (screenHeight <= 0) {
                        KeyboardDialog keyboardDialog = this.a;
                        if (keyboardDialog.LJ > 0) {
                            if (keyboardDialog.LIZJ.isShowing()) {
                                keyboardDialog.LIZJ();
                                keyboardDialog.LIZJ.dismiss();
                            }
                            keyboardDialog.LJ = 0;
                            InterfaceC484350IsI interfaceC484350IsI = keyboardDialog.LJFF;
                            if (interfaceC484350IsI != null) {
                                interfaceC484350IsI.LIZ();
                                return;
                            }
                            return;
                        }
                    }
                    KeyboardDialog keyboardDialog2 = this.a;
                    keyboardDialog2.LJ = screenHeight;
                    InterfaceC484350IsI interfaceC484350IsI2 = keyboardDialog2.LJFF;
                    if (interfaceC484350IsI2 == null) {
                        return;
                    }
                    interfaceC484350IsI2.LIZ();
                }
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(boolean r4, java.lang.String r5) {
        /*
            r3 = this;
            X.0Ws3 r0 = r3.LIZLLL
            android.widget.TextView r2 = r0.getConfirmTextView()
            if (r2 == 0) goto L1f
            int r0 = r5.hashCode()
            switch(r0) {
                case -906336856: goto L20;
                case 3304: goto L2c;
                case 3089282: goto L38;
                case 3377907: goto L3e;
                case 3526536: goto L4a;
                default: goto Lf;
            }
        Lf:
            r0 = 2131843471(0x7f11598f, float:1.9320307E38)
        L12:
            r2.setText(r0)
            Y.ACListenerS6S0110000_2 r1 = new Y.ACListenerS6S0110000_2
            r0 = 15
            r1.<init>(r3, r4, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L1f:
            return
        L20:
            java.lang.String r0 = "search"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto Lf
            r0 = 2131843758(0x7f115aae, float:1.932089E38)
            goto L12
        L2c:
            java.lang.String r0 = "go"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto Lf
            r0 = 2131843549(0x7f1159dd, float:1.9320466E38)
            goto L12
        L38:
            java.lang.String r0 = "done"
            r5.equals(r0)
            goto Lf
        L3e:
            java.lang.String r0 = "next"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto Lf
            r0 = 2131843550(0x7f1159de, float:1.9320468E38)
            goto L12
        L4a:
            java.lang.String r0 = "send"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto Lf
            r0 = 2131843552(0x7f1159e0, float:1.9320472E38)
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.interactgame.biz.ime.KeyboardDialog.LJ(boolean, java.lang.String):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(java.lang.String r6, int r7, final boolean r8, final boolean r9, java.lang.String r10) {
        /*
            r5 = this;
            X.0Ws3 r0 = r5.LIZLLL
            android.widget.EditText r2 = r0.getEditText()
            if (r2 != 0) goto L9
            return
        L9:
            r1 = 1
            java.lang.Object[] r3 = new java.lang.Object[r1]
            r4 = 0
            r3[r4] = r6
            java.lang.String r0 = "KeyboardDialog"
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r0, r3)
            int r0 = r10.hashCode()
            switch(r0) {
                case -906336856: goto L5a;
                case 3304: goto L64;
                case 3089282: goto L6e;
                case 3377907: goto L74;
                case 3526536: goto L7e;
                default: goto L1b;
            }
        L1b:
            r3 = 6
        L1c:
            r0 = 268435456(0x10000000, float:2.5243549E-29)
            r3 = r3 | r0
            r2.setImeOptions(r3)
            r0 = r8 ^ 1
            r2.setSingleLine(r0)
            android.text.InputFilter[] r1 = new android.text.InputFilter[r1]
            android.text.InputFilter$LengthFilter r0 = new android.text.InputFilter$LengthFilter
            r0.<init>(r7)
            r1[r4] = r0
            r2.setFilters(r1)
            r2.setText(r6)
            android.text.Editable r0 = r2.getText()
            if (r0 != 0) goto L3e
            java.lang.String r0 = ""
        L3e:
            int r0 = r0.length()
            r2.setSelection(r0)
            android.app.Application r1 = r5.LIZIZ
            r0 = 1113325568(0x425c0000, float:55.0)
            float r0 = com.bytedance.bdp.bdpbase.util.UIUtils.dip2Px(r1, r0)
            int r0 = (int) r0
            r2.setMaxHeight(r0)
            X.05b0 r0 = new X.05b0
            r0.<init>()
            r2.setOnEditorActionListener(r0)
            return
        L5a:
            java.lang.String r0 = "search"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto L1b
            r3 = 3
            goto L1c
        L64:
            java.lang.String r0 = "go"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto L1b
            r3 = 2
            goto L1c
        L6e:
            java.lang.String r0 = "done"
            r10.equals(r0)
            goto L1b
        L74:
            java.lang.String r0 = "next"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto L1b
            r3 = 5
            goto L1c
        L7e:
            java.lang.String r0 = "send"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto L1b
            r3 = 4
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.interactgame.biz.ime.KeyboardDialog.LJFF(java.lang.String, int, boolean, boolean, java.lang.String):void");
    }
}
