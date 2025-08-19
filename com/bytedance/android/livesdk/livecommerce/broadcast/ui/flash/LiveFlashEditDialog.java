package com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash;

import X.AbstractC20582015Yx;
import X.C0XNL;
import X.C15YV;
import X.C15Z1;
import X.C15Z3;
import X.C1800306uc;
import X.C20580915Ym;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.livesdk.livecommerce.dialog.ECBottomDialog;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LiveFlashEditDialog extends DialogFragment implements View.OnClickListener {
    public static final C20580915Ym Companion = new Object() { // from class: X.15Ym
    };
    public Function1<? super String, Unit> callback;
    public EditText etInput;
    public InputArgs inputArgs;
    public boolean isKeyboardShow;
    public View layoutBottom;
    public View layoutClear;
    public View layoutEditRow;
    public TextView tvAutoGenTitle;

    public final boolean isNum(char c) {
        return '0' <= c && c < ':';
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_livecommerce_broadcast_ui_flash_LiveFlashEditDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    private final void setDialogFullWidth() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
            window.setSoftInputMode(16);
        }
    }

    public final void hide() {
        Dialog dialog = getDialog();
        if (dialog != null && dialog.isShowing()) {
            try {
                dismissAllowingStateLoss();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.liv.bro.ui.fla.liv321", "hi", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009c A[PHI: r0
      0x009c: PHI (r0v26 java.lang.String) = (r0v25 java.lang.String), (r0v31 java.lang.String) binds: [B:50:0x0099, B:45:0x0080] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void clickConfirm() {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.LiveFlashEditDialog.clickConfirm():void");
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        setDialogFullWidth();
    }

    @Override // androidx.fragment.app.DialogFragment
    public ECBottomDialog onCreateDialog(Bundle bundle) {
        return new ECBottomDialog(getContext(), R.style.__res_0x7f12046e);
    }

    public final int inputTextToNum(String str) {
        InputArgs inputArgs = this.inputArgs;
        int i = 1;
        if (inputArgs != null && inputArgs.getInputType() == 1) {
            i = 100;
        }
        return C15YV.LJ(i, str);
    }

    public void com_bytedance_android_livesdk_livecommerce_broadcast_ui_flash_LiveFlashEditDialog__onClick$___twin___(View view) {
        Integer numValueOf;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.n_9_res_0x7f0a5fc9) {
                EditText editText = this.etInput;
                if (editText != null) {
                    editText.setText("");
                    return;
                }
                return;
            }
            if (numValueOf.intValue() != R.id.bgu) {
                return;
            }
            clickConfirm();
        }
    }

    public static void com_bytedance_android_livesdk_livecommerce_broadcast_ui_flash_LiveFlashEditDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(LiveFlashEditDialog liveFlashEditDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_livecommerce_broadcast_ui_flash_LiveFlashEditDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(liveFlashEditDialog, view);
        } else {
            OperateMonitor.onClick(view, liveFlashEditDialog.getClass().getName());
            com_bytedance_android_livesdk_livecommerce_broadcast_ui_flash_LiveFlashEditDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(liveFlashEditDialog, view);
        }
    }

    public final void show(Context context, Function1<? super String, Unit> listener) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.callback = listener;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            show(supportFragmentManager, "EditDialogFragment");
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            Fragment fragmentFindFragmentByTag = manager.findFragmentByTag(str);
            if (fragmentFindFragmentByTag != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
                fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                return;
            }
            super.show(manager, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.bro.ui.fla.liv321", "s", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void com_bytedance_android_livesdk_livecommerce_broadcast_ui_flash_LiveFlashEditDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(LiveFlashEditDialog liveFlashEditDialog, View view) {
        String simpleName;
        liveFlashEditDialog.com_bytedance_android_livesdk_livecommerce_broadcast_ui_flash_LiveFlashEditDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(liveFlashEditDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.bro.ui.fla.liv321", "com_bytedance_android_livesdk_livecommerce_broadcast_ui_flash_LiveFlashEditDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle bundle) {
        String autoGenTitle;
        Editable text;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 806));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bgu), this);
        this.layoutBottom = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.koh);
        this.tvAutoGenTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1ql_res_0x7f0ab45e);
        this.layoutEditRow = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.obq);
        this.layoutClear = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_9_res_0x7f0a5fc9);
        this.etInput = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fpt);
        View view2 = this.layoutClear;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, this);
        }
        View view3 = this.layoutBottom;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, this);
        }
        EditText editText = this.etInput;
        if (editText != null) {
            editText.requestFocus();
        }
        EditText editText2 = this.etInput;
        if (editText2 != null && (viewTreeObserver = editText2.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.05NG
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    ViewTreeObserver viewTreeObserver2;
                    EditText editText3 = this.a.etInput;
                    if (editText3 != null && (viewTreeObserver2 = editText3.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, this);
                    }
                    Context context = this.a.getContext();
                    EditText editText4 = this.a.etInput;
                    if (context != null) {
                        Object systemService = context.getSystemService("input_method");
                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                        ((InputMethodManager) systemService).showSoftInput(editText4, 1);
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
        }
        InputArgs inputArgs = this.inputArgs;
        Integer numValueOf = null;
        if (inputArgs != null) {
            numValueOf = Integer.valueOf(inputArgs.getInputType());
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                EditText editText3 = this.etInput;
                if (editText3 != null) {
                    editText3.setKeyListener(new AbstractC20582015Yx() { // from class: X.15Ys
                        public final char[] a = {'1', '2', '3', '4', '5', '6', '7', '8', '9', '0'};

                        @Override // android.text.method.NumberKeyListener
                        public final char[] getAcceptedChars() {
                            return this.a;
                        }

                        @Override // android.text.method.NumberKeyListener, android.text.InputFilter
                        public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                            CharSequence charSequenceFilter = super.filter(charSequence, i, i2, spanned, i3, i4);
                            if (charSequenceFilter != null && C20581415Yr.LIZ()) {
                                Context context = view.getContext();
                                Context context2 = view.getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                C0OP7.LJIILLIIL(context, PluginResourcesKt.string(context2, R.string.__res_0x7f11282b));
                            }
                            return charSequenceFilter;
                        }
                    });
                }
            } else if (numValueOf.intValue() == 1) {
                EditText editText4 = this.etInput;
                if (editText4 != null) {
                    editText4.setKeyListener(new AbstractC20582015Yx() { // from class: X.15Yv
                        public final char[] a = {'1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '.'};

                        @Override // android.text.method.NumberKeyListener
                        public final char[] getAcceptedChars() {
                            return this.a;
                        }
                    });
                }
            } else if (numValueOf.intValue() == 3) {
                final char[] cArr = new char[256];
                int i = 0;
                do {
                    cArr[i] = (char) i;
                    i++;
                } while (i < 256);
                EditText editText5 = this.etInput;
                if (editText5 != null) {
                    editText5.setKeyListener(new AbstractC20582015Yx() { // from class: X.15Yw
                        @Override // X.AbstractC20582015Yx, android.text.method.KeyListener
                        public final int getInputType() {
                            return 1;
                        }

                        @Override // android.text.method.NumberKeyListener
                        public final char[] getAcceptedChars() {
                            return cArr;
                        }
                    });
                }
            }
        }
        EditText editText6 = this.etInput;
        if (editText6 != null) {
            editText6.addTextChangedListener(new TextWatcher() { // from class: X.15Yq
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                }

                /* JADX WARN: Removed duplicated region for block: B:100:0x017a  */
                @Override // android.text.TextWatcher
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void afterTextChanged(android.text.Editable r19) {
                    /*
                        Method dump skipped, instructions count: 439
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20581315Yq.afterTextChanged(android.text.Editable):void");
                }
            });
        }
        EditText editText7 = this.etInput;
        if (editText7 != null) {
            editText7.setOnKeyListener(new View.OnKeyListener() { // from class: X.15Yt
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view4, int i2, KeyEvent keyEvent) {
                    if (keyEvent.getAction() == 0 && i2 == 66) {
                        this.a.clickConfirm();
                        return true;
                    }
                    return false;
                }
            });
        }
        InputArgs inputArgs2 = this.inputArgs;
        if (inputArgs2 != null) {
            EditText editText8 = this.etInput;
            String str = "";
            if (editText8 != null) {
                String hint = inputArgs2.getHint();
                if (hint == null) {
                    hint = "";
                }
                editText8.setHint(hint);
            }
            EditText editText9 = this.etInput;
            if (editText9 != null) {
                String content = inputArgs2.getContent();
                if (content != null) {
                    str = content;
                }
                editText9.setText(str);
            }
            EditText editText10 = this.etInput;
            if (editText10 != null && (text = editText10.getText()) != null) {
                int length = text.length();
                EditText editText11 = this.etInput;
                if (editText11 != null) {
                    editText11.requestFocus();
                }
                EditText editText12 = this.etInput;
                if (editText12 != null) {
                    editText12.setSelection(length);
                }
            }
        }
        final Dialog dialog = getDialog();
        if (dialog != null) {
            new C15Z1(dialog).LIZIZ = new C15Z3() { // from class: X.15Yu
                @Override // X.C15Z3
                public final void LIZIZ() {
                    this.LIZ.isKeyboardShow = true;
                }

                @Override // X.C15Z3
                public final void LIZ() {
                    if (this.LIZ.isKeyboardShow) {
                        dialog.hide();
                        this.LIZ.isKeyboardShow = false;
                    }
                }
            };
        }
        InputArgs inputArgs3 = this.inputArgs;
        if (inputArgs3 != null && (autoGenTitle = inputArgs3.getAutoGenTitle()) != null && autoGenTitle.length() > 0) {
            TextView textView = this.tvAutoGenTitle;
            if (textView != null) {
                textView.setText(autoGenTitle);
            }
            TextView textView2 = this.tvAutoGenTitle;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            View view4 = this.layoutEditRow;
            if (view4 != null) {
                view4.setPadding(view4.getPaddingLeft(), view4.getPaddingTop(), view4.getPaddingRight(), C1800306uc.LIZ(12.0f));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context != null) {
            return PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0dbc, viewGroup, false);
        }
        return null;
    }
}
