package com.bytedance.scx.engine.sc.unity.unity2021;

import X.C0XNL;
import X.C1261570ipE;
import X.C818340Vwj;
import X.C818860VxZ;
import X.InterfaceC818300Vwf;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.engine.sc.unity.unity2021.SoftInputDialog;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.heytap.mcssdk.constant.MessageConstant;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes13.dex */
public class SoftInputDialog extends Dialog implements View.OnClickListener, TextWatcher {
    public static int backgroundColor = -1;
    public static int hintColor = 1627389952;
    public int defaultTextColor;
    public boolean mConsumeOutsideTouches;
    public Context mContext;
    public boolean mIsInputFieldHidden;
    public InterfaceC818300Vwf mUnityPlayerDelegate;

    public static void android_widget_Button_fork_by_sceneContext_setId(Button button, int i) {
        button.setId(i);
        SceneContextHookUtil.setViewInvokePoint(button, "com.bytedance.scx.engine.sc.unity.unity2021.SoftInputDialog.createSoftInputView()");
    }

    public static void android_widget_EditText_fork_by_sceneContext_setId(EditText editText, int i) {
        editText.setId(i);
        SceneContextHookUtil.setViewInvokePoint(editText, "com.bytedance.scx.engine.sc.unity.unity2021.SoftInputDialog.createSoftInputView()");
    }

    public static void android_widget_RelativeLayout_fork_by_sceneContext_setId(RelativeLayout relativeLayout, int i) {
        relativeLayout.setId(i);
        SceneContextHookUtil.setViewInvokePoint(relativeLayout, "com.bytedance.scx.engine.sc.unity.unity2021.SoftInputDialog.createSoftInputView()");
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public void com_bytedance_scx_engine_sc_unity_unity2021_SoftInputDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_scx_engine_sc_unity_unity2021_SoftInputDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_scx_engine_sc_unity_unity2021_SoftInputDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_scx_engine_sc_unity_unity2021_SoftInputDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_scx_engine_sc_unity_unity2021_SoftInputDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_scx_engine_sc_unity_unity2021_SoftInputDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_scx_engine_sc_unity_unity2021_SoftInputDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_scx_engine_sc_unity_unity2021_SoftInputDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        reportStrAndHide(getSoftInputStr(), true);
    }

    public String getSoftInputStr() {
        EditText editText = (EditText) findViewById(C818340Vwj.LIZIZ);
        if (editText == null) {
            return null;
        }
        return editText.getText().toString();
    }

    public String getKeyboardLayout() {
        InputMethodSubtype currentInputMethodSubtype = ((InputMethodManager) this.mContext.getSystemService("input_method")).getCurrentInputMethodSubtype();
        if (currentInputMethodSubtype == null) {
            return null;
        }
        String locale = currentInputMethodSubtype.getLocale();
        if (locale != null && !locale.equals("")) {
            return locale;
        }
        String mode = currentInputMethodSubtype.getMode();
        String extraValue = currentInputMethodSubtype.getExtraValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(mode);
        sb.append(" ");
        sb.append(extraValue);
        return StringBuilderCache.release(sb);
    }

    public View createSoftInputView() {
        RelativeLayout relativeLayout = new RelativeLayout(this.mContext);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new ViewGroup.LayoutParams(-1, -1));
        relativeLayout.setBackgroundColor(backgroundColor);
        android_widget_RelativeLayout_fork_by_sceneContext_setId(relativeLayout, C818340Vwj.LIZJ);
        final Context context = this.mContext;
        EditText editText = new EditText(context) { // from class: X.0Vwg
            @Override // android.widget.TextView, android.view.View
            public final void onWindowFocusChanged(boolean z) {
                super.onWindowFocusChanged(z);
                if (z) {
                    ((InputMethodManager) this.a.mContext.getSystemService("input_method")).showSoftInput(this, 0);
                }
            }

            @Override // android.widget.TextView, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.scx.eng.sc.unity.unity2021.SoftInputDialog$3", "com_bytedance_scx_engine_sc_unity_unity2021_SoftInputDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.widget.TextView
            public final void onSelectionChanged(int i, int i2) {
                super.onSelectionChanged(i, i2);
                this.a.mUnityPlayerDelegate.reportSoftInputSelection(i, i2 - i);
            }

            @Override // android.widget.TextView, android.view.View
            public final boolean onKeyPreIme(int i, KeyEvent keyEvent) {
                if (i == 4) {
                    SoftInputDialog softInputDialog = this.a;
                    softInputDialog.reportStrAndHide(softInputDialog.getSoftInputStr(), true);
                    return true;
                }
                if (i == 84) {
                    return true;
                }
                return super.onKeyPreIme(i, keyEvent);
            }
        };
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(15);
        int i = C818340Vwj.LIZ;
        layoutParams.addRule(0, i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(editText, layoutParams);
        int i2 = C818340Vwj.LIZIZ;
        android_widget_EditText_fork_by_sceneContext_setId(editText, i2);
        relativeLayout.addView(editText);
        Button button = new Button(this.mContext);
        button.setText(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.mContext.getResources(), "ok", "string", "android"));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(15);
        layoutParams2.addRule(11);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button, layoutParams2);
        android_widget_Button_fork_by_sceneContext_setId(button, i);
        button.setBackgroundColor(0);
        relativeLayout.addView(button);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout, i2)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0Vwi
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                if (i3 == 6) {
                    SoftInputDialog softInputDialog = this.a;
                    softInputDialog.reportStrAndHide(softInputDialog.getSoftInputStr(), false);
                }
                return false;
            }
        });
        relativeLayout.setPadding(16, 16, 16, 16);
        return relativeLayout;
    }

    public static void INVOKESPECIAL_com_bytedance_scx_engine_sc_unity_unity2021_SoftInputDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_scx_engine_sc_unity_unity2021_SoftInputDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(SoftInputDialog softInputDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(softInputDialog, false);
        }
        softInputDialog.com_bytedance_scx_engine_sc_unity_unity2021_SoftInputDialog__hide$___twin___();
    }

    public static void com_bytedance_scx_engine_sc_unity_unity2021_SoftInputDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(SoftInputDialog softInputDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(softInputDialog, true);
        }
        softInputDialog.com_bytedance_scx_engine_sc_unity_unity2021_SoftInputDialog__onStart$___twin___();
    }

    public static void com_bytedance_scx_engine_sc_unity_unity2021_SoftInputDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(SoftInputDialog softInputDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(softInputDialog, false);
        }
        softInputDialog.com_bytedance_scx_engine_sc_unity_unity2021_SoftInputDialog__onStop$___twin___();
    }

    public void com_bytedance_scx_engine_sc_unity_unity2021_SoftInputDialog__onClick$___twin___(View view) {
        reportStrAndHide(getSoftInputStr(), false);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.mConsumeOutsideTouches && (motionEvent.getAction() == 4 || this.mIsInputFieldHidden)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setSoftInputStr(String str) {
        EditText editText = (EditText) findViewById(C818340Vwj.LIZIZ);
        if (editText != null) {
            editText.setText(str);
            editText.setSelection(str.length());
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        this.mUnityPlayerDelegate.reportSoftInputStr(editable.toString(), 0, false);
        TextView textView = (TextView) findViewById(C818340Vwj.LIZIZ);
        int selectionStart = textView.getSelectionStart();
        this.mUnityPlayerDelegate.reportSoftInputSelection(selectionStart, textView.getSelectionEnd() - selectionStart);
    }

    public void setCharacterLimit(int i) {
        TextView textView = (TextView) findViewById(C818340Vwj.LIZIZ);
        if (textView != null) {
            if (i > 0) {
                textView.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
            } else {
                textView.setFilters(new InputFilter[0]);
            }
        }
    }

    public void setHideInputField(boolean z) {
        this.mIsInputFieldHidden = z;
        TextView textView = (TextView) findViewById(C818340Vwj.LIZIZ);
        TextView textView2 = (TextView) findViewById(C818340Vwj.LIZ);
        View viewFindViewById = findViewById(C818340Vwj.LIZJ);
        if (z) {
            textView.setBackgroundColor(0);
            textView.setTextColor(0);
            textView.setCursorVisible(false);
            textView.setHighlightColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
            textView.setLongClickable(false);
            textView2.setTextColor(0);
            viewFindViewById.setBackgroundColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, this);
            return;
        }
        textView.setBackgroundColor(backgroundColor);
        textView.setTextColor(this.defaultTextColor);
        textView.setCursorVisible(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, null);
        textView.setLongClickable(true);
        textView2.setClickable(true);
        textView2.setTextColor(this.defaultTextColor);
        viewFindViewById.setBackgroundColor(backgroundColor);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, null);
    }

    public static void com_bytedance_scx_engine_sc_unity_unity2021_SoftInputDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(SoftInputDialog softInputDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_scx_engine_sc_unity_unity2021_SoftInputDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(softInputDialog, view);
        } else {
            OperateMonitor.onClick(view, softInputDialog.getClass().getName());
            com_bytedance_scx_engine_sc_unity_unity2021_SoftInputDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(softInputDialog, view);
        }
    }

    public void reportStrAndHide(String str, boolean z) {
        ((EditText) findViewById(C818340Vwj.LIZIZ)).setSelection(0, 0);
        this.mUnityPlayerDelegate.reportSoftInputStr(str, 1, z);
    }

    public void setSelection(int i, int i2) {
        int i3;
        EditText editText = (EditText) findViewById(C818340Vwj.LIZIZ);
        if (editText != null && editText.getText().length() >= (i3 = i2 + i)) {
            editText.setSelection(i, i3);
        }
    }

    public static void com_bytedance_scx_engine_sc_unity_unity2021_SoftInputDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(SoftInputDialog softInputDialog, View view) {
        String simpleName;
        softInputDialog.com_bytedance_scx_engine_sc_unity_unity2021_SoftInputDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(softInputDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.scx.eng.sc.unity.unity2021.SoftInputDialog", "com_bytedance_scx_engine_sc_unity_unity2021_SoftInputDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private int convertInputType(int i, boolean z, boolean z2, boolean z3) {
        int i2;
        int i3;
        if (z) {
            i2 = 32768;
        } else {
            i2 = 524288;
        }
        int i4 = 0;
        if (z2) {
            i3 = 131072;
        } else {
            i3 = 0;
        }
        int i5 = i2 | i3;
        if (z3) {
            i4 = 128;
        }
        int i6 = i5 | i4;
        if (i >= 0 && i <= 11) {
            int i7 = new int[]{1, 16385, MessageConstant.CommandId.COMMAND_UNREGISTER, 17, 2, 3, 8289, 33, 1, 16417, 17, 8194}[i];
            if ((i7 & 2) != 0) {
                return i7;
            }
            return i7 | i6;
        }
        return i6;
    }

    private void setupTextInput(EditText editText, String str, int i, boolean z, boolean z2, boolean z3, boolean z4, String str2, int i2) {
        editText.setImeOptions(6);
        editText.setText(str);
        editText.setHint(str2);
        editText.setHintTextColor(hintColor);
        editText.setInputType(convertInputType(i, z, z2, z3));
        editText.setImeOptions(a.PARSE_IS_REMOVABLE_PREINSTALLED_APK);
        if (i2 > 0) {
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i2)});
        }
        editText.addTextChangedListener(this);
        editText.setSelection(editText.getText().length());
        editText.setClickable(true);
    }

    public SoftInputDialog(Context context, InterfaceC818300Vwf interfaceC818300Vwf, String str, int i, boolean z, boolean z2, boolean z3, boolean z4, String str2, int i2, boolean z5, boolean z6) {
        super(context);
        this.mContext = context;
        this.mUnityPlayerDelegate = interfaceC818300Vwf;
        Window window = getWindow();
        this.mConsumeOutsideTouches = z6;
        window.requestFeature(1);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 80;
        attributes.x = 0;
        attributes.y = 0;
        window.setAttributes(attributes);
        window.setBackgroundDrawable(new ColorDrawable(0));
        final View viewCreateSoftInputView = createSoftInputView();
        setContentView(viewCreateSoftInputView);
        window.setLayout(-1, -2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 134217728);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
        if (!this.mConsumeOutsideTouches) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 32);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 262144);
        }
        EditText editText = (EditText) findViewById(C818340Vwj.LIZIZ);
        View viewFindViewById = findViewById(C818340Vwj.LIZ);
        setupTextInput(editText, str, i, z, z2, z3, z4, str2, i2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, this);
        this.defaultTextColor = editText.getCurrentTextColor();
        setHideInputField(z5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.mUnityPlayerDelegate.getView().getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Vxk
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (viewCreateSoftInputView.isShown()) {
                    Rect rect = new Rect();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(this.b.mUnityPlayerDelegate.getView(), rect);
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.b.mUnityPlayerDelegate.getView(), iArr);
                    Point point = new Point(rect.left - iArr[0], rect.height() - viewCreateSoftInputView.getHeight());
                    Point point2 = new Point();
                    this.b.getWindow().getWindowManager().getDefaultDisplay().getSize(point2);
                    int height = this.b.mUnityPlayerDelegate.getView().getHeight() - point2.y;
                    int height2 = this.b.mUnityPlayerDelegate.getView().getHeight() - point.y;
                    if (height2 != height + viewCreateSoftInputView.getHeight()) {
                        this.b.mUnityPlayerDelegate.reportSoftInputIsVisible(true);
                    } else {
                        this.b.mUnityPlayerDelegate.reportSoftInputIsVisible(false);
                    }
                    this.b.mUnityPlayerDelegate.reportSoftInputArea(new Rect(point.x, point.y, viewCreateSoftInputView.getWidth(), height2));
                }
            }
        });
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0Vwh
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z7) {
                if (z7) {
                    this.a.getWindow().setSoftInputMode(5);
                }
            }
        });
        editText.requestFocus();
    }
}
