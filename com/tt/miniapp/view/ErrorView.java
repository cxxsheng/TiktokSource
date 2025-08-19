package com.tt.miniapp.view;

import X.C0XNL;
import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes23.dex */
public class ErrorView extends FrameLayout {
    public String mErrorReason;
    public ImageView mIVIcon;
    public OnRetrySpanClickListener mOnRetryClickListener;
    public SpannableString mRetrySpannable;
    public TextView mTVTitle;

    public interface OnRetrySpanClickListener {
        void onClick();
    }

    public boolean com_tt_miniapp_view_ErrorView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_ErrorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    private SpannableString createRetrySpan() {
        SpannableString spannableString = new SpannableString(getResources().getString(R.string.__res_0x7f11597e));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) this.mTVTitle.getTextSize()), 0, spannableString.length(), 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: com.tt.miniapp.view.ErrorView.1
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                OnRetrySpanClickListener onRetrySpanClickListener = ErrorView.this.mOnRetryClickListener;
                if (onRetrySpanClickListener != null) {
                    onRetrySpanClickListener.onClick();
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.setColor(ResUtils.getColor(R.color.__res_0x7f06133f));
                textPaint.setUnderlineText(true);
            }
        }, 0, spannableString.length(), 17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(0), 0, spannableString.length(), 33);
        return spannableString;
    }

    public void setOnRetrySpanClickListener(OnRetrySpanClickListener onRetrySpanClickListener) {
        this.mOnRetryClickListener = onRetrySpanClickListener;
    }

    public ErrorView(Context context) {
        super(context);
        FrameLayout.inflate(context, R.layout.__res_0x7f0d24da, this);
        setBackgroundColor(-1);
        setErrorCode(1);
    }

    public void setErrorCode(int i) {
        if (this.mIVIcon == null) {
            this.mIVIcon = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nmf);
        }
        if (this.mTVTitle == null) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nrc);
            this.mTVTitle = textView;
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        if (i != 0) {
            this.mIVIcon.setImageResource(R.drawable.__res_0x7f08469e);
            this.mErrorReason = getResources().getString(R.string.__res_0x7f115a12);
        } else {
            this.mIVIcon.setImageResource(R.drawable.__res_0x7f0846b2);
            this.mErrorReason = getResources().getString(R.string.__res_0x7f115a2e);
        }
        if (this.mRetrySpannable == null) {
            this.mRetrySpannable = createRetrySpan();
        }
        this.mTVTitle.setText(new SpannableStringBuilder(this.mErrorReason).append((CharSequence) " ").append((CharSequence) this.mRetrySpannable));
    }

    public static boolean com_tt_miniapp_view_ErrorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ErrorView errorView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(errorView.com_tt_miniapp_view_ErrorView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, errorView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.ErrorView", "com_tt_miniapp_view_ErrorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
