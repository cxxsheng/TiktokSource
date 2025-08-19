package com.ss.android.ugc.aweme.feed.llm.assist;

import X.C056E;
import X.C0XNL;
import X.C1364705Fq;
import X.C1ETU;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.forms.DuxFormEditText;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RAChatInputView extends FrameLayout {
    public final DuxFormEditText a;
    public final DuxImageView b;
    public C056E c;
    public C1ETU d;

    public final C056E getOnInputListener() {
        return this.c;
    }

    public final C1ETU getViewModel() {
        return this.d;
    }

    public final void setOnInputListener(C056E c056e) {
        this.c = c056e;
    }

    public final void setViewModel(C1ETU c1etu) {
        this.d = c1etu;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.llm.ass36.RAChatInputView", "com_ss_android_ugc_aweme_feed_llm_assist_RAChatInputView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RAChatInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0922, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jgs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DuxFormEditText duxFormEditText = (DuxFormEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = duxFormEditText;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xrt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DuxImageView duxImageView = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = duxImageView;
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS16S0200000_2(duxImageView, this, 524));
        }
        if (duxFormEditText != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxFormEditText, new ACListenerS40S0100000_2(this, 2076));
            final String string = context.getString(R.string.__res_0x7f111ae6);
            duxFormEditText.setFilters(new C1364705Fq[]{new InputFilter(string) { // from class: X.05Fq
                public final String a;

                {
                    this.a = string;
                }

                @Override // android.text.InputFilter
                public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                    int length = 50 - (spanned.length() - (i4 - i3));
                    if (length <= 0) {
                        UIUtils.displayToast(AppContextManager.INSTANCE.getApplicationContext(), this.a);
                        return "";
                    }
                    if (length >= i2 - i) {
                        return null;
                    }
                    int i5 = length + i;
                    int i6 = i5 - 1;
                    if (Character.isHighSurrogate(charSequence.charAt(i6))) {
                        if (i6 == i) {
                            UIUtils.displayToast(AppContextManager.INSTANCE.getApplicationContext(), this.a);
                            return "";
                        }
                        i5 = i6;
                    }
                    UIUtils.displayToast(AppContextManager.INSTANCE.getApplicationContext(), this.a);
                    return charSequence.subSequence(i, i5);
                }
            }});
            duxFormEditText.addTextChangedListener(new TextWatcher() { // from class: X.056D
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    if (editable != null && editable.length() != 0) {
                        ViewExtensionsKt.LJIIIIZZ(this.a.b);
                    } else {
                        ViewExtensionsKt.makeGone(this.a.b);
                    }
                }
            });
        }
    }
}
