package com.ss.android.ugc.aweme.im.sdk.module.stranger.block;

import X.C1267104qo;
import X.C1832830xgc;
import X.InterfaceC1216840hf5;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.block.CustomWordInputBottomSheetFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class CustomWordInputBottomSheetFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C1267104qo Companion = new Object() { // from class: X.04qo
    };
    public ArrayList<String> currentWords = new ArrayList<>(0);
    public DmtEditText etWord;
    public DuxImageView ivClear;
    public Function1<? super String, Unit> onWordSubmittedListener;
    public String submittedWord;
    public DuxTextView tvCancel;
    public DuxTextView tvSubmit;
    public View viewKeyboard;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/module/stranger/block/CustomWordInputBottomSheetFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CustomWordInputBottomSheetFragment";
    }

    public final ArrayList<String> getCurrentWords() {
        return this.currentWords;
    }

    public final Function1<String, Unit> getOnWordSubmittedListener() {
        return this.onWordSubmittedListener;
    }

    public final void setOnWordSubmittedListener(Function1<? super String, Unit> function1) {
        this.onWordSubmittedListener = function1;
    }

    public final void setCurrentWords(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.currentWords = arrayList;
    }

    @JvmStatic
    public static final CustomWordInputBottomSheetFragment newInstance(ArrayList<String> currentWords) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(currentWords, "currentWords");
        CustomWordInputBottomSheetFragment customWordInputBottomSheetFragment = new CustomWordInputBottomSheetFragment();
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("current_words", currentWords);
        customWordInputBottomSheetFragment.setArguments(bundle);
        return customWordInputBottomSheetFragment;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        ArrayList<String> stringArrayList;
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f12089a);
        Bundle arguments = getArguments();
        if (arguments != null && (stringArrayList = arguments.getStringArrayList("current_words")) != null) {
            this.currentWords = stringArrayList;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Function1<? super String, Unit> function1;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        String str = this.submittedWord;
        if (str != null && (function1 = this.onWordSubmittedListener) != null) {
            function1.invoke(str);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.04qn
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.dismiss();
                    }
                    return true;
                }
                return false;
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(48);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    public final void setSubmitEnabled(boolean z) {
        DuxTextView duxTextView = null;
        if (z) {
            DuxTextView duxTextView2 = this.tvSubmit;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSubmit");
                duxTextView2 = null;
            }
            duxTextView2.setEnabled(true);
            DuxTextView duxTextView3 = this.tvSubmit;
            if (duxTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSubmit");
            } else {
                duxTextView = duxTextView3;
            }
            duxTextView.setAlpha(1.0f);
            return;
        }
        DuxTextView duxTextView4 = this.tvSubmit;
        if (duxTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSubmit");
            duxTextView4 = null;
        }
        duxTextView4.setEnabled(false);
        DuxTextView duxTextView5 = this.tvSubmit;
        if (duxTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSubmit");
        } else {
            duxTextView = duxTextView5;
        }
        duxTextView.setAlpha(0.34f);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DuxTextView duxTextView = this.tvCancel;
        DuxImageView duxImageView = null;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
            duxTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS40S0100000_2(this, 2813));
        setSubmitEnabled(false);
        DuxTextView duxTextView2 = this.tvSubmit;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSubmit");
            duxTextView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS40S0100000_2(this, 2814));
        C1832830xgc c1832830xgc = new C1832830xgc();
        FragmentActivity context = getActivity();
        Intrinsics.checkNotNull(context);
        Intrinsics.checkNotNullParameter(context, "context");
        c1832830xgc.LIZ = context;
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        Window window = activity.getWindow();
        Intrinsics.checkNotNull(window);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2);
        Window window2 = activity2.getWindow();
        Intrinsics.checkNotNull(window2);
        c1832830xgc.LIZ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, window2, new InterfaceC1216840hf5() { // from class: X.04ux
            @Override // X.InterfaceC1216840hf5
            public final void onClosed() {
            }

            @Override // X.InterfaceC1216840hf5
            public final void onOpened(int i) {
                View view2 = this.LIZ.viewKeyboard;
                View view3 = null;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewKeyboard");
                    view2 = null;
                }
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                AhaUtil.Companion.getClass();
                layoutParams.height = Math.max(i, C817760Vvn.LIZJ(R.dimen.__res_0x7f07065c));
                View view4 = this.LIZ.viewKeyboard;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewKeyboard");
                } else {
                    view3 = view4;
                }
                view3.requestLayout();
            }
        });
        DmtEditText dmtEditText = this.etWord;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etWord");
            dmtEditText = null;
        }
        dmtEditText.addTextChangedListener(new TextWatcher() { // from class: X.04qm
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string;
                boolean z;
                if (editable == null || (string = editable.toString()) == null) {
                    string = "";
                }
                CustomWordInputBottomSheetFragment customWordInputBottomSheetFragment = this.a;
                int i = 8;
                if (string.length() <= 8 && (!StringsKt__StringsKt.isBlank(string))) {
                    z = true;
                } else {
                    z = false;
                }
                customWordInputBottomSheetFragment.setSubmitEnabled(z);
                DuxImageView duxImageView2 = this.a.ivClear;
                if (duxImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivClear");
                    duxImageView2 = null;
                }
                if (string.length() != 0) {
                    i = 0;
                }
                duxImageView2.setVisibility(i);
            }
        });
        dmtEditText.setOnKeyListener(new View.OnKeyListener() { // from class: X.04qh
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                if (i == 66) {
                    DmtEditText dmtEditText2 = this.a.etWord;
                    if (dmtEditText2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etWord");
                        dmtEditText2 = null;
                    }
                    KeyboardUtils.dismissKeyboard(dmtEditText2);
                    return true;
                }
                return false;
            }
        });
        dmtEditText.requestFocus();
        TimonTransmit.android_view_View_postDelayed(dmtEditText, new Runnable() { // from class: X.04oO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DmtEditText dmtEditText2 = this.a.etWord;
                if (dmtEditText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etWord");
                    dmtEditText2 = null;
                }
                KeyboardUtils.openKeyboardImplicit(dmtEditText2);
            }
        }, 200L);
        DuxImageView duxImageView2 = this.ivClear;
        if (duxImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClear");
        } else {
            duxImageView = duxImageView2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS40S0100000_2(this, 2815));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d16b0, viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_cancel);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.tvCancel = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z5w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.tvSubmit = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hys);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.etWord = (DmtEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jg7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.ivClear = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4ox_res_0x7f0ac700);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.viewKeyboard = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
