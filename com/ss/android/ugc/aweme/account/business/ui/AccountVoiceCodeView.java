package com.ss.android.ugc.aweme.account.business.ui;

import X.C0VJQ;
import X.C0XNL;
import X.C802940VUz;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.Spannable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AccountVoiceCodeView extends LinearLayout {
    public Map<Integer, View> a;
    public Function0<Unit> b;
    public Function0<Unit> c;

    public final View LIZ() {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id._4zr_res_0x7f0ac8b6));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4zr_res_0x7f0ac8b6);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(R.id._4zr_res_0x7f0ac8b6), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountVoiceCodeView", "com_ss_android_ugc_aweme_account_business_ui_AccountVoiceCodeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LIZIZ(AccountVoiceCodeView accountVoiceCodeView, Function0 function0) {
        accountVoiceCodeView.b = function0;
        accountVoiceCodeView.c = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountVoiceCodeView(Context context, AttributeSet attributeSet) {
        Spannable spannableLIZJ;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.a = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d03d5, this);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06174f);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06093c);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040617});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(0);
        if (string != null && string.length() != 0) {
            C802940VUz c802940VUz = new C802940VUz();
            c802940VUz.LIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22, string, "", new ALambdaS903S0100000_19(this, 373), true);
            spannableLIZJ = c802940VUz.LIZJ();
        } else {
            C802940VUz c802940VUz2 = new C802940VUz();
            c802940VUz2.LIZIZ(context.getString(R.string.__res_0x7f110fd0), Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), false);
            c802940VUz2.LIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22, context.getString(R.string.__res_0x7f113608), "", new ALambdaS903S0100000_19(this, 372), true);
            spannableLIZJ = c802940VUz2.LIZJ();
        }
        typedArrayObtainStyledAttributes.recycle();
        C0VJQ.LIZ(spannableLIZJ, (TextView) LIZ());
        View viewLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) ((DmtTextView) LIZ()).getText());
        sb.append(", 链接");
        viewLIZ.setContentDescription(StringBuilderCache.release(sb));
    }
}
