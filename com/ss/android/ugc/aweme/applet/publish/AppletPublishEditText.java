package com.ss.android.ugc.aweme.applet.publish;

import X.C0XNL;
import X.C757580Tgv;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.applet.publish.AppletPublishToast;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AppletPublishEditText extends LinearLayout {
    public final View a;
    public final EditText b;
    public final DmtTextView c;
    public final DmtTextView d;
    public boolean e;

    public final int getLayoutID() {
        return R.layout.__res_0x7f0d0263;
    }

    public final void setEdit(boolean z) {
    }

    public final EditText getMEditText() {
        return this.b;
    }

    public final DmtTextView getMMentionText() {
        return this.c;
    }

    public final DmtTextView getMNumberText() {
        return this.d;
    }

    public final View getMRootView() {
        return this.a;
    }

    public final void setOutLimit(boolean z) {
        this.e = z;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.app23.pu.AppletPublishEditText", "com_ss_android_ugc_aweme_applet_publish_AppletPublishEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppletPublishEditText(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(getLayoutID(), this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.a = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.edit_text);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        EditText editText = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = editText;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qqm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fgs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ss.android.ugc.aweme.applet.publish.AppletPublishEditText.1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                if (!z && (view instanceof EditText) && ((TextView) view).length() < 5) {
                    CreativeMonitorExperiment.LJII("micro_app_move_focus_title_toast", AFLambdaS375S0000000_18.get$arr$(3));
                }
            }
        });
        editText.addTextChangedListener(new TextWatcher() { // from class: com.ss.android.ugc.aweme.applet.publish.AppletPublishEditText.2
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                Integer numValueOf;
                if (editable != null && (numValueOf = Integer.valueOf(editable.length())) != null) {
                    if (numValueOf.intValue() > 0 && editable.charAt(numValueOf.intValue() - 1) == '\n') {
                        editable.delete(numValueOf.intValue() - 1, numValueOf.intValue());
                    }
                    if (numValueOf.intValue() <= 30) {
                        AppletPublishEditText.this.getMNumberText().setText(String.valueOf(numValueOf));
                        AppletPublishEditText appletPublishEditText = AppletPublishEditText.this;
                        if (!appletPublishEditText.e) {
                            appletPublishEditText.getMNumberText().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#42000000"));
                        }
                        if (numValueOf.intValue() < 5 && numValueOf.intValue() != 0) {
                            AppletPublishEditText.this.getMMentionText().setVisibility(0);
                            return;
                        } else {
                            AppletPublishEditText.this.getMMentionText().setVisibility(8);
                            return;
                        }
                    }
                    AppletPublishEditText.this.getMEditText().setSelection(30);
                }
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) throws Resources.NotFoundException {
                boolean z;
                AppletPublishEditText.this.setEdit(true);
                if (charSequence != null) {
                    if (charSequence.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        if (charSequence.length() > 30) {
                            AppletPublishEditText.this.setOutLimit(true);
                            AppletPublishEditText.this.getMNumberText().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF3333"));
                            C757580Tgv c757580Tgv = new C757580Tgv(context);
                            c757580Tgv.LIZJ(AppletPublishToast.STYLE.ICON_TITLE_TOAST);
                            Drawable drawable = AppletPublishEditText.this.getResources().getDrawable(R.drawable.__res_0x7f080490);
                            Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
                            c757580Tgv.LIZ.LIZJ.setImageDrawable(drawable);
                            String string = AppletPublishEditText.this.getContext().getString(R.string.__res_0x7f11b95a);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            c757580Tgv.LIZ.LIZLLL.setText(string);
                            c757580Tgv.LIZ();
                            c757580Tgv.LIZ.LIZ();
                            CreativeMonitorExperiment.LJII("micro_app_title_limit_toast", AFLambdaS375S0000000_18.get$arr$(4));
                            Intrinsics.checkNotNull(charSequence, "null cannot be cast to non-null type android.text.Editable");
                            Editable editable = (Editable) charSequence;
                            editable.delete(30, editable.length());
                            return;
                        }
                    } else if (charSequence == null) {
                        return;
                    }
                    if (charSequence.length() == 0 || charSequence.length() >= 30) {
                        return;
                    }
                    AppletPublishEditText.this.setOutLimit(false);
                }
            }
        });
    }
}
