package com.minigame.merge.miniapp.business.ime;

import X.AbstractC495700JPh;
import X.ActivityC489520J1n;
import X.C0J50;
import X.C0J9U;
import X.C0JSZ;
import X.C489910J3a;
import X.InterfaceC489530J1o;
import X.RunnableC493570JHc;
import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.service.protocol.ime.ImeService;
import com.bytedance.bdp.appbase.service.protocol.ime.ResultCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.component.nativeview.NativeComponentService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.AppBrandLogger;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public class ImeServiceImpl extends ImeService {
    public TextView a;
    public RunnableC493570JHc b;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public ImeServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ime.ImeService
    public void hideGameIme(ResultCallback resultCallback) {
        resultCallback.onFailed("Not supported");
    }

    public void forceCallKeyboardHeightChanged(Activity activity) {
        if (activity instanceof ActivityC489520J1n) {
            InterfaceC489530J1o interfaceC489530J1o = ((ActivityC489520J1n) activity).c;
            if (interfaceC489530J1o instanceof C0JSZ) {
                final C0JSZ c0jsz = (C0JSZ) interfaceC489530J1o;
                C0J9U.LIZLLL(new Runnable() { // from class: X.0JSa
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c0jsz.onKeyboardHeightChanged(0, ResUtils.getResources().getConfiguration().orientation);
                    }
                }, true);
            }
        }
    }

    public final C489910J3a LIZ(Activity activity) {
        C489910J3a c489910J3a;
        View viewFindViewById = activity.findViewById(R.id.content);
        if (viewFindViewById instanceof ViewGroup) {
            c489910J3a = (C489910J3a) LIZIZ(viewFindViewById, C489910J3a.class);
            if (c489910J3a != null) {
                return c489910J3a;
            }
        } else {
            c489910J3a = null;
        }
        C0J50 miniAppContainerView = ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getMiniAppContainerView();
        if (miniAppContainerView != null) {
            return (C489910J3a) LIZIZ(miniAppContainerView, C489910J3a.class);
        }
        return c489910J3a;
    }

    public void onKeyboardConfirm(EditText editText) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("value", editText.getText().toString());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.ime1.ime4", "okeycon13", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "ImeServiceImpl", e.getStackTrace());
        }
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).sendMsgToJsCore("onKeyboardConfirm", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ime.ImeService
    public void hideIme(ResultCallback resultCallback) {
        EditText editText;
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            resultCallback.onFailed("Can't get activity.");
            return;
        }
        IAppInfo appInfo = getAppContext().getAppInfo();
        if (appInfo == null) {
            resultCallback.onFailed("Can't get app info.");
            return;
        }
        if (appInfo.isGame()) {
            C489910J3a c489910J3aLIZ = LIZ(currentActivity);
            if (c489910J3aLIZ == null) {
                editText = null;
            } else {
                editText = c489910J3aLIZ.getEditText();
                TimonTransmit.android_view_View_removeCallbacks(c489910J3aLIZ, this.b);
                c489910J3aLIZ.d = false;
            }
            if (closeKeyboard(editText, currentActivity)) {
                resultCallback.onSucceed();
                return;
            } else {
                resultCallback.onFailed("Failed to hide soft input from window.");
                return;
            }
        }
        AbstractC495700JPh focusedInputOrTextAreaComponent = ((NativeComponentService) getAppContext().getService(NativeComponentService.class)).getFocusedInputOrTextAreaComponent();
        if (focusedInputOrTextAreaComponent != null && focusedInputOrTextAreaComponent.getView() != null) {
            if (closeKeyboard(focusedInputOrTextAreaComponent.getView(), currentActivity)) {
                resultCallback.onSucceed();
                return;
            } else {
                resultCallback.onFailed("Failed to hide soft input method from window.");
                return;
            }
        }
        resultCallback.onFailed("Can't get focused input.");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ime.ImeService
    public void updateGameKeyboardValue(String str, ResultCallback resultCallback) {
        resultCallback.onFailed("Not supported");
    }

    public boolean closeKeyboard(View view, Activity activity) {
        InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
        if (view == null || inputMethodManager == null) {
            return false;
        }
        forceCallKeyboardHeightChanged(activity);
        return inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public static View LIZIZ(View view, Class cls) {
        if (view != null) {
            if (TextUtils.equals(view.getClass().getName(), cls.getName())) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View viewLIZIZ = LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i), cls);
                    if (viewLIZIZ != null) {
                        return viewLIZIZ;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public boolean openKeyboard(Activity activity, final ResultCallback resultCallback) {
        EditText editText;
        C489910J3a c489910J3aLIZ = LIZ(activity);
        if (c489910J3aLIZ != null && (editText = c489910J3aLIZ.a) != null) {
            editText.requestFocus();
            InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
            if (inputMethodManager != null) {
                return inputMethodManager.showSoftInput(c489910J3aLIZ.a, 2, new ResultReceiver() { // from class: com.minigame.merge.miniapp.business.ime.ImeServiceImpl.5
                    {
                        super(null);
                    }

                    @Override // android.os.ResultReceiver
                    public final void onReceiveResult(int i, Bundle bundle) {
                        super.onReceiveResult(i, bundle);
                        if (i != 2 && i != 0) {
                            resultCallback.onFailed("Failed to show soft input method.");
                        } else {
                            resultCallback.onSucceed();
                        }
                    }
                });
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ime.ImeService
    public void updateKeyboardValue(final String str, final ResultCallback resultCallback) {
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            resultCallback.onFailed("Can't get activity.");
            return;
        }
        C489910J3a c489910J3aLIZ = LIZ(currentActivity);
        if (c489910J3aLIZ != null && c489910J3aLIZ.getEditText() != null) {
            final EditText editText = c489910J3aLIZ.getEditText();
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0JSc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    editText.setText(str);
                    EditText editText2 = editText;
                    editText2.setSelection(editText2.getText().length());
                    resultCallback.onSucceed();
                }
            });
        } else {
            resultCallback.onFailed("Can't find keyboard input view.");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0JHc] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void initInputViewOkTextView(final android.app.Activity r10, boolean r11, java.lang.String r12) {
        /*
            r9 = this;
            r7 = r10
            r4 = r9
            X.0J3a r2 = r4.LIZ(r7)
            if (r2 == 0) goto L13
            X.0JHc r0 = r4.b
            if (r0 != 0) goto L13
            X.0JHc r0 = new X.0JHc
            r0.<init>()
            r4.b = r0
        L13:
            r1 = 1
            if (r2 == 0) goto L84
            int r0 = r2.getVisibility()
            if (r0 == 0) goto L25
            r2.d = r1
            X.0JHc r3 = r4.b
            r0 = 500(0x1f4, double:2.47E-321)
            t.TimonTransmit.android_view_View_postDelayed(r2, r3, r0)
        L25:
            android.widget.TextView r3 = r2.getConfirmTextView()
        L29:
            r4.a = r3
            if (r3 == 0) goto L53
            r12.getClass()
            int r0 = r12.hashCode()
            r1 = 0
            switch(r0) {
                case -906336856: goto L54;
                case 3304: goto L60;
                case 3377907: goto L6c;
                case 3526536: goto L78;
                default: goto L38;
            }
        L38:
            r0 = 2131843548(0x7f1159dc, float:1.9320464E38)
        L3b:
            r3.setText(r0)
            android.widget.TextView r0 = r4.a
            android.widget.EditText r5 = r2.getEditText()
            Y.ACListenerS0S0310000_2 r3 = new Y.ACListenerS0S0310000_2
            r8 = 0
            r6 = r11
            r3.<init>(r4, r5, r6, r7, r8)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r0, r3)
            android.widget.TextView r0 = r4.a
            r0.measure(r1, r1)
        L53:
            return
        L54:
            java.lang.String r0 = "search"
            boolean r0 = r12.equals(r0)
            if (r0 == 0) goto L38
            r0 = 2131843551(0x7f1159df, float:1.932047E38)
            goto L3b
        L60:
            java.lang.String r0 = "go"
            boolean r0 = r12.equals(r0)
            if (r0 == 0) goto L38
            r0 = 2131843549(0x7f1159dd, float:1.9320466E38)
            goto L3b
        L6c:
            java.lang.String r0 = "next"
            boolean r0 = r12.equals(r0)
            if (r0 == 0) goto L38
            r0 = 2131843550(0x7f1159de, float:1.9320468E38)
            goto L3b
        L78:
            java.lang.String r0 = "send"
            boolean r0 = r12.equals(r0)
            if (r0 == 0) goto L38
            r0 = 2131843552(0x7f1159e0, float:1.9320472E38)
            goto L3b
        L84:
            r3 = 0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.business.ime.ImeServiceImpl.initInputViewOkTextView(android.app.Activity, boolean, java.lang.String):void");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ime.ImeService
    public void showGameIme(boolean z, String str, String str2, int i, boolean z2, ResultCallback resultCallback) {
        resultCallback.onFailed("Not supported");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ime.ImeService
    public void showIme(final boolean z, final String str, final String str2, final int i, final boolean z2, final ResultCallback resultCallback) {
        final Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            resultCallback.onFailed("Can't get activity.");
        } else {
            C0J9U.LIZLLL(new Runnable() { // from class: X.0JSb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        this.h.initInputViewOkTextView(currentActivity, z, str);
                        this.h.initInputViewEditText(currentActivity, str2, i, z2, z, str);
                        this.h.openKeyboard(currentActivity, resultCallback);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.ime1.ImeServiceImpl$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        resultCallback.onFailed("Failed to show ime.");
                    }
                }
            }, true);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void initInputViewEditText(android.app.Activity r7, java.lang.String r8, int r9, boolean r10, final boolean r11, java.lang.String r12) {
        /*
            r6 = this;
            X.0J3a r3 = r6.LIZ(r7)
            if (r3 == 0) goto L8b
            android.widget.EditText r2 = r3.getEditText()
            if (r2 == 0) goto L8b
            r1 = 1
            java.lang.Object[] r4 = new java.lang.Object[r1]
            r5 = 0
            r4[r5] = r8
            java.lang.String r0 = "ImeServiceImpl"
            com.tt.miniapphost.AppBrandLogger.i(r0, r4)
            android.widget.EditText r4 = r3.a
            android.text.TextWatcher r0 = r3.c
            r4.removeTextChangedListener(r0)
            r12.getClass()
            int r0 = r12.hashCode()
            r4 = 3
            switch(r0) {
                case -906336856: goto L8c;
                case 3304: goto L95;
                case 3377907: goto L9f;
                case 3526536: goto La9;
                default: goto L29;
            }
        L29:
            r4 = 6
        L2a:
            r0 = 268435456(0x10000000, float:2.5243549E-29)
            r0 = r0 | r4
            r2.setImeOptions(r0)
            r4 = r10 ^ 1
            r2.setSingleLine(r4)
            android.text.InputFilter[] r1 = new android.text.InputFilter[r1]
            android.text.InputFilter$LengthFilter r0 = new android.text.InputFilter$LengthFilter
            r0.<init>(r9)
            r1[r5] = r0
            r2.setFilters(r1)
            r2.setText(r8)
            android.text.Editable r0 = r2.getText()
            int r0 = r0.length()
            r2.setSelection(r0)
            r0 = 1113325568(0x425c0000, float:55.0)
            float r0 = X.C496360JRv.LIZIZ(r0)
            int r0 = (int) r0
            r2.setMaxHeight(r0)
            X.05JU r0 = new X.05JU
            r0.<init>()
            r2.setOnEditorActionListener(r0)
            android.text.TextWatcher r1 = r3.c
            if (r1 == 0) goto L6a
            android.widget.EditText r0 = r3.a
            r0.addTextChangedListener(r1)
        L6a:
            android.widget.TextView r0 = r6.a
            if (r0 == 0) goto L8b
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            android.widget.RelativeLayout$LayoutParams r3 = (android.widget.RelativeLayout.LayoutParams) r3
            int r1 = X.C496360JRv.LJII(r7)
            android.widget.TextView r0 = r6.a
            int r0 = r0.getMeasuredWidth()
            int r1 = r1 - r0
            android.widget.TextView r0 = r6.a
            int r0 = r0.getPaddingStart()
            int r1 = r1 - r0
            r3.width = r1
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r3)
        L8b:
            return
        L8c:
            java.lang.String r0 = "search"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L2a
            goto L29
        L95:
            java.lang.String r0 = "go"
            boolean r0 = r12.equals(r0)
            if (r0 == 0) goto L29
            r4 = 2
            goto L2a
        L9f:
            java.lang.String r0 = "next"
            boolean r0 = r12.equals(r0)
            if (r0 == 0) goto L29
            r4 = 5
            goto L2a
        La9:
            java.lang.String r0 = "send"
            boolean r0 = r12.equals(r0)
            if (r0 == 0) goto L29
            r4 = 4
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.business.ime.ImeServiceImpl.initInputViewEditText(android.app.Activity, java.lang.String, int, boolean, boolean, java.lang.String):void");
    }
}
