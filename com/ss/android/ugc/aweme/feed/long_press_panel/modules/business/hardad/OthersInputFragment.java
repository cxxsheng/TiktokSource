package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad;

import X.InterfaceC2227908hO;
import X.InterfaceC840870Wry;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.util.KeyboardUtil;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.OthersInputFragment;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class OthersInputFragment extends BottomSheetDialogFragment implements SceneInterface {
    public DuxTextView countIndicator;
    public DmtEditText inputEditView;
    public String inputText;
    public boolean isOpenedKeyboard;
    public InterfaceC2227908hO resultListener;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/long_press_panel/modules/business/hardad/OthersInputFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "OthersInputFragment";
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        Editable text;
        CharSequence text2;
        super.dismiss();
        InterfaceC2227908hO interfaceC2227908hO = this.resultListener;
        Window window = null;
        if (interfaceC2227908hO != null) {
            DmtEditText dmtEditText = this.inputEditView;
            if (dmtEditText != null) {
                text = dmtEditText.getText();
            } else {
                text = null;
            }
            String strValueOf = String.valueOf(text);
            DuxTextView duxTextView = this.countIndicator;
            if (duxTextView != null) {
                text2 = duxTextView.getText();
            } else {
                text2 = null;
            }
            interfaceC2227908hO.LIZ(strValueOf, String.valueOf(text2));
        }
        KeyboardUtil keyboardUtil = KeyboardUtil.INSTANCE;
        Dialog dialog = getDialog();
        if (dialog != null) {
            window = dialog.getWindow();
        }
        keyboardUtil.getClass();
        KeyboardUtil.LJ(window);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        Object systemService;
        super.onResume();
        DmtEditText dmtEditText = this.inputEditView;
        if (dmtEditText != null) {
            dmtEditText.requestFocus();
        }
        Context context = getContext();
        if (context != null) {
            systemService = context.getSystemService("input_method");
        } else {
            systemService = null;
        }
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(this.inputEditView, 0);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Editable text;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        InterfaceC2227908hO interfaceC2227908hO = this.resultListener;
        if (interfaceC2227908hO != null) {
            DmtEditText dmtEditText = this.inputEditView;
            CharSequence text2 = null;
            if (dmtEditText != null) {
                text = dmtEditText.getText();
            } else {
                text = null;
            }
            String strValueOf = String.valueOf(text);
            DuxTextView duxTextView = this.countIndicator;
            if (duxTextView != null) {
                text2 = duxTextView.getText();
            }
            interfaceC2227908hO.LIZ(strValueOf, String.valueOf(text2));
        }
    }

    public final void initFirst(String str, InterfaceC2227908hO listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.inputText = str;
        this.resultListener = listener;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Window window2;
        DmtEditText dmtEditText;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.inputEditView = (DmtEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sr6);
        this.countIndicator = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0a__res_0x7f0aab96);
        DmtEditText dmtEditText2 = this.inputEditView;
        if (dmtEditText2 != null) {
            dmtEditText2.addTextChangedListener(new TextWatcher() { // from class: X.0WsY
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    int length;
                    DmtEditText dmtEditText3 = this.a.inputEditView;
                    if (dmtEditText3 != null) {
                        if (editable != null) {
                            length = editable.length();
                        } else {
                            length = 0;
                        }
                        dmtEditText3.setSelection(length);
                    }
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    Integer numValueOf;
                    StringBuilder sb = StringBuilderCache.get();
                    if (charSequence != null) {
                        numValueOf = Integer.valueOf(charSequence.length());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append("/20");
                    String strRelease = StringBuilderCache.release(sb);
                    DuxTextView duxTextView = this.a.countIndicator;
                    if (duxTextView != null) {
                        duxTextView.setText(strRelease);
                    }
                }
            });
        }
        String str = this.inputText;
        if (str != null && (dmtEditText = this.inputEditView) != null) {
            dmtEditText.setText(str);
        }
        DmtEditText dmtEditText3 = this.inputEditView;
        if (dmtEditText3 != null) {
            dmtEditText3.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0WsZ
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    if (i == 6) {
                        this.a.dismiss();
                        return true;
                    }
                    return true;
                }
            });
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.05T2
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    View viewFindViewById;
                    Resources resources;
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    Context context = this.a.getContext();
                    if (context != null && (resources = context.getResources()) != null) {
                        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.BGPrimary));
                        float fDip2Px = UIUtils.dip2Px(20.0f);
                        gradientDrawable.setCornerRadii(new float[]{fDip2Px, fDip2Px, fDip2Px, fDip2Px, 0.0f, 0.0f, 0.0f, 0.0f});
                    }
                    Dialog dialog2 = this.a.getDialog();
                    if (dialog2 != null && (viewFindViewById = dialog2.findViewById(R.id.ehu)) != null) {
                        viewFindViewById.setBackground(gradientDrawable);
                        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
                        bottomSheetBehaviorFrom.setHideable(false);
                        bottomSheetBehaviorFrom.setState(3);
                    }
                }
            });
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
            window2.setSoftInputMode(16);
        }
        KeyboardUtil keyboardUtil = KeyboardUtil.INSTANCE;
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            window = dialog3.getWindow();
        } else {
            window = null;
        }
        InterfaceC840870Wry interfaceC840870Wry = new InterfaceC840870Wry() { // from class: X.0Wsa
            @Override // X.InterfaceC840870Wry
            public final void LIZ(int i) {
                if (i == 0) {
                    OthersInputFragment othersInputFragment = this.LIZ;
                    if (othersInputFragment.isOpenedKeyboard) {
                        othersInputFragment.dismiss();
                        return;
                    }
                }
                this.LIZ.isOpenedKeyboard = true;
            }
        };
        keyboardUtil.getClass();
        KeyboardUtil.LIZJ(window, interfaceC840870Wry);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d07ca, viewGroup, false);
    }
}
