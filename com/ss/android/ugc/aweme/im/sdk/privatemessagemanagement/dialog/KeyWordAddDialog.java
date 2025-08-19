package com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.dialog;

import X.C1266104qe;
import X.InterfaceC1251804oL;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class KeyWordAddDialog extends BaseBottomShareDialog {
    public static final C1266104qe Companion = new Object() { // from class: X.04qe
    };
    public ImageView clearBtn;
    public ImageView close;
    public DmtTextView complete;
    public DmtEditText editText;
    public InterfaceC1251804oL listener;
    public DmtTextView tips;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d1a67;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void updateClearBtn() {
        Editable text;
        DmtEditText dmtEditText = this.editText;
        if (dmtEditText != null && (text = dmtEditText.getText()) != null && text.length() > 0) {
            ImageView imageView = this.clearBtn;
            if (imageView != null) {
                imageView.setVisibility(0);
                return;
            }
            return;
        }
        ImageView imageView2 = this.clearBtn;
        if (imageView2 == null) {
            return;
        }
        imageView2.setVisibility(8);
    }

    public final void updateCompleteBtn() {
        Editable text;
        DmtEditText dmtEditText = this.editText;
        if (dmtEditText != null && (text = dmtEditText.getText()) != null && text.length() > 0) {
            DmtTextView dmtTextView = this.complete;
            if (dmtTextView != null) {
                dmtTextView.setEnabled(true);
            }
            DmtTextView dmtTextView2 = this.complete;
            if (dmtTextView2 != null) {
                dmtTextView2.setAlpha(1.0f);
                return;
            }
            return;
        }
        DmtTextView dmtTextView3 = this.complete;
        if (dmtTextView3 != null) {
            dmtTextView3.setAlpha(0.34f);
        }
        DmtTextView dmtTextView4 = this.complete;
        if (dmtTextView4 == null) {
            return;
        }
        dmtTextView4.setEnabled(false);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        BottomSheetBehavior bottomSheetBehaviorFrom;
        super.initView();
        View viewFindViewById = getDelegate().findViewById(R.id.ehu);
        if ((viewFindViewById instanceof FrameLayout) && viewFindViewById != null && (bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById)) != null) {
            bottomSheetBehaviorFrom.setState(3);
        }
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
        }
        this.close = (ImageView) findViewById(R.id.close);
        this.editText = (DmtEditText) findViewById(R.id.edit_text);
        this.clearBtn = (ImageView) findViewById(R.id.dtd);
        this.tips = (DmtTextView) findViewById(R.id.zot);
        this.complete = (DmtTextView) findViewById(R.id.euy);
        DmtEditText dmtEditText = this.editText;
        if (dmtEditText != null) {
            final ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(this, 267);
            dmtEditText.setFilters(new InputFilter[]{new InputFilter(aLambdaS886S0100000_2) { // from class: X.05Fp
                public final int a;
                public final Function1<Boolean, Unit> b;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS886S0100000_2, "l");
                    this.a = 10;
                    this.b = aLambdaS886S0100000_2;
                }

                @Override // android.text.InputFilter
                public final CharSequence filter(CharSequence source, int i, int i2, Spanned spanned, int i3, int i4) {
                    int length;
                    Intrinsics.checkNotNullParameter(source, "source");
                    int i5 = this.a;
                    if (spanned != null) {
                        length = spanned.length();
                    } else {
                        length = 0;
                    }
                    int i6 = i5 - (length - (i4 - i3));
                    if (i6 <= 0) {
                        this.b.invoke(Boolean.TRUE);
                        return "";
                    }
                    if (i6 >= i2 - i) {
                        this.b.invoke(Boolean.FALSE);
                        return null;
                    }
                    int i7 = i6 + i;
                    this.b.invoke(Boolean.TRUE);
                    if (Character.isHighSurrogate(source.charAt(i7 - 1)) && i7 - 1 == i) {
                        return "";
                    }
                    return source.subSequence(i, i7);
                }
            }});
        }
        DmtEditText dmtEditText2 = this.editText;
        if (dmtEditText2 != null) {
            dmtEditText2.addTextChangedListener(new TextWatcher() { // from class: X.04qc
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    this.a.updateClearBtn();
                    this.a.updateCompleteBtn();
                }
            });
        }
        ImageView imageView = this.close;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2855));
        }
        ImageView imageView2 = this.clearBtn;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 2856));
        }
        DmtTextView dmtTextView = this.complete;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 2857));
        }
        View viewFindViewById2 = findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 2858));
        }
        updateTips(false);
        updateCompleteBtn();
        DmtEditText dmtEditText3 = this.editText;
        if (dmtEditText3 != null) {
            dmtEditText3.requestFocus();
        }
    }

    public final void setListener(InterfaceC1251804oL l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.listener = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyWordAddDialog(Context context) {
        super(context, R.style.__res_0x7f1208c9);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void updateTips(boolean z) {
        Editable text;
        DmtEditText dmtEditText = this.editText;
        if (dmtEditText != null && (text = dmtEditText.getText()) != null) {
            text.length();
        }
        if (z) {
            DmtTextView dmtTextView = this.tips;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
                return;
            }
            return;
        }
        DmtTextView dmtTextView2 = this.tips;
        if (dmtTextView2 == null) {
            return;
        }
        dmtTextView2.setVisibility(8);
    }
}
