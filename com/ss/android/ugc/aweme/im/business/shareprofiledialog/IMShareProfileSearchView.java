package com.ss.android.ugc.aweme.im.business.shareprofiledialog;

import X.C0XNL;
import X.C1435805cv;
import X.InterfaceC1266504qi;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class IMShareProfileSearchView extends LinearLayout {
    public final View a;
    public final EditText b;
    public final ImageView c;
    public InterfaceC1266504qi d;

    public final InterfaceC1266504qi getSearchListener() {
        return this.d;
    }

    public final void LIZ() {
        EditText editText = this.b;
        if (editText != null) {
            editText.clearFocus();
        }
        KeyboardUtils.dismissKeyboard(this.b);
    }

    public final void setSearchListener(InterfaceC1266504qi interfaceC1266504qi) {
        this.d = interfaceC1266504qi;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.shareprofiledialog.IMShareProfileSearchView", "com_ss_android_ugc_aweme_im_business_shareprofiledialog_IMShareProfileSearchView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMShareProfileSearchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d1c44, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.a = viewInflate;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ka__res_0x7f0a4648);
        EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.w8m);
        this.b = editText;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dtd);
        this.c = imageView;
        if (editText != null) {
            editText.setOnKeyListener(new View.OnKeyListener() { // from class: X.04qj
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                    InterfaceC1266504qi searchListener = this.a.getSearchListener();
                    if (searchListener != null) {
                        return searchListener.LIZ(i);
                    }
                    return false;
                }
            });
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.04qk
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    InterfaceC1266504qi searchListener = this.a.getSearchListener();
                    if (searchListener != null) {
                        searchListener.LJ(z);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(editText, new ACListenerS40S0100000_2(this, 2523));
            editText.addTextChangedListener(new TextWatcher() { // from class: X.04qg
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    InterfaceC1266504qi searchListener = this.a.getSearchListener();
                    if (searchListener != null) {
                        searchListener.afterTextChanged(editable);
                    }
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(s, "s");
                    InterfaceC1266504qi searchListener = this.a.getSearchListener();
                    if (searchListener != null) {
                        searchListener.LIZLLL(s);
                    }
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                    ImageView imageView2;
                    ImageView imageView3;
                    ImageView imageView4;
                    Intrinsics.checkNotNullParameter(s, "s");
                    InterfaceC1266504qi searchListener = this.a.getSearchListener();
                    if (searchListener != null) {
                        searchListener.onTextChanged(s);
                    }
                    if (!TextUtils.isEmpty(s) && (imageView4 = this.a.c) != null && imageView4.getVisibility() == 8) {
                        ImageView imageView5 = this.a.c;
                        if (imageView5 != null) {
                            imageView5.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    if (!TextUtils.isEmpty(s) || (imageView2 = this.a.c) == null || imageView2.getVisibility() != 0 || (imageView3 = this.a.c) == null) {
                        return;
                    }
                    imageView3.setVisibility(8);
                }
            });
        }
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2524));
        }
        C1435805cv.LIZJ(imageView, "删除");
    }
}
