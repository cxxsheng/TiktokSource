package com.ss.android.ugc.aweme.im.sdk.searchshare.view;

import X.AbstractC1842920xwt;
import X.C0XNL;
import X.C1435805cv;
import X.InterfaceC1843230xxO;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS455S0200000_36;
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

/* loaded from: classes31.dex */
public final class SearchShareHeadView extends LinearLayout {
    public int a;
    public final View b;
    public final ImageView c;
    public final EditText d;
    public final ImageView e;
    public AbstractC1842920xwt<?> f;
    public InterfaceC1843230xxO g;

    public final EditText getEditText() {
        return this.d;
    }

    public final int getSoftInputMode() {
        return this.a;
    }

    public final void LIZ() {
        this.d.clearFocus();
        KeyboardUtils.dismissKeyboard(this.d);
        AbstractC1842920xwt<?> abstractC1842920xwt = this.f;
        if (abstractC1842920xwt != null) {
            abstractC1842920xwt.l.setValue(Boolean.FALSE);
        }
    }

    public final void setListViewModel(AbstractC1842920xwt<?> abstractC1842920xwt) {
        this.f = abstractC1842920xwt;
    }

    public final void setSoftInputMode(int i) {
        this.a = i;
    }

    public final void setOnSearchEtFocusChangeListener(InterfaceC1843230xxO listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g = listener;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sea7.v.SearchShareHeadView", "com_ss_android_ugc_aweme_im_sdk_searchshare_view_SearchShareHeadView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchShareHeadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 48;
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d1b3a, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.b = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ka__res_0x7f0a4648);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.w8m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        EditText editText = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.d = editText;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dtd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.e = imageView;
        editText.setOnKeyListener(new View.OnKeyListener() { // from class: X.0xxL
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (i == 66) {
                    this.a.LIZ();
                    return true;
                }
                return false;
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(editText, new ATListenerS455S0200000_36(this, context, 3));
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0xxH
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                InterfaceC1843230xxO interfaceC1843230xxO = this.a.g;
                if (interfaceC1843230xxO != null) {
                    Intrinsics.checkNotNull(view);
                    interfaceC1843230xxO.onFocusChange(view, z);
                }
            }
        });
        editText.addTextChangedListener(new TextWatcher() { // from class: X.0xx6
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string;
                if (editable != null) {
                    string = editable.toString();
                } else {
                    string = null;
                }
                if (string != null && string.length() != 0) {
                    AbstractC1842920xwt<?> abstractC1842920xwt = this.a.f;
                    if (abstractC1842920xwt != null) {
                        abstractC1842920xwt.nl1(1);
                    }
                    AbstractC1842920xwt<?> abstractC1842920xwt2 = this.a.f;
                    if (abstractC1842920xwt2 != null) {
                        abstractC1842920xwt2.search(string);
                        return;
                    }
                    return;
                }
                AbstractC1842920xwt<?> abstractC1842920xwt3 = this.a.f;
                if (abstractC1842920xwt3 != null) {
                    abstractC1842920xwt3.nl1(0);
                }
                AbstractC1842920xwt<?> abstractC1842920xwt4 = this.a.f;
                if (abstractC1842920xwt4 == null) {
                    return;
                }
                abstractC1842920xwt4.refresh();
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
                if (!TextUtils.isEmpty(s) && this.a.e.getVisibility() == 8) {
                    this.a.e.setVisibility(0);
                } else {
                    if (!TextUtils.isEmpty(s) || this.a.e.getVisibility() != 0) {
                        return;
                    }
                    this.a.e.setVisibility(8);
                }
            }
        });
        C1435805cv.LIZJ(imageView, "删除");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 4588));
    }
}
