package com.ss.android.ugc.aweme.feed.ui;

import X.C0XNL;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import defpackage.v2;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* loaded from: classes23.dex */
public class ForwardPopupLayout extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final Pattern d;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.for61", "com_ss_android_ugc_aweme_feed_ui_ForwardPopupLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setText(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        boolean zMatches = false;
        if (TextUtils.isEmpty(charSequence)) {
            this.a.setVisibility(8);
            this.b.setVisibility(8);
            this.c.setVisibility(0);
            return;
        }
        this.a.setVisibility(0);
        this.b.setVisibility(0);
        this.c.setVisibility(8);
        this.b.setText(charSequence);
        try {
            zMatches = this.d.matcher(charSequence).matches();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.for61", "sete", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if ((EmojiViewHelper.LIZJ(this.b.getContext(), charSequence.toString()) != 1 || ((ArrayList) EmojiViewHelper.LJIIL(this.b.getContext(), charSequence.toString(), null)).size() > 3) && !zMatches) {
            this.b.setTextSize(1, 20.0f);
        } else {
            this.b.setTextSize(1, 32.0f);
            this.b.setLineSpacing(0.0f, 1.0f);
        }
        EmojiViewHelper.checkEmoji(this.b);
    }

    public ForwardPopupLayout(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^([🀀-🏿]|[🐀-\u1f7ff]|[☀-⟿]){1,3}$");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d086c, this, true);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2ao_res_0x7f0ab825);
        this.b = textView;
        textView.getPaint().setFakeBoldText(true);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2ap_res_0x7f0ab826);
        setOrientation(1);
        setBackgroundResource(R.drawable.__res_0x7f0813c9);
        textView.setMaxWidth((int) ((UIUtils.getScreenWidth(getContext()) * 0.75f) - UIUtils.dip2Px(getContext(), 110.0f)));
    }
}
