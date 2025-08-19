package com.tt.miniapp.view;

import X.C0XNL;
import android.content.Context;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes14.dex */
public class KeyboardInputView extends RelativeLayout {
    public TextView confirmTextView;
    public EditText editText;
    public TextWatcher mTextSwitcher;

    public boolean com_tt_miniapp_view_KeyboardInputView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_KeyboardInputView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public TextView getConfirmTextView() {
        return this.confirmTextView;
    }

    public EditText getEditText() {
        return this.editText;
    }

    public void clearKeyboardFocus() {
        this.editText.clearFocus();
    }

    public boolean isValid() {
        if (this.editText != null && this.confirmTextView != null) {
            return true;
        }
        return false;
    }

    public void requestKeyboardFocus() {
        EditText editText = this.editText;
        if (editText == null || editText.hasFocus()) {
            return;
        }
        this.editText.requestFocus();
    }

    public void setTextChangedListener(TextWatcher textWatcher) {
        TextWatcher textWatcher2 = this.mTextSwitcher;
        if (textWatcher2 != null) {
            this.editText.removeTextChangedListener(textWatcher2);
        }
        this.mTextSwitcher = textWatcher;
        if (textWatcher != null) {
            this.editText.addTextChangedListener(textWatcher);
        }
    }

    public KeyboardInputView(Context context) throws InterruptedException {
        super(context);
        initView(context);
    }

    private void initView(Context context) throws InterruptedException {
        try {
            View viewInflate = RelativeLayout.inflate(context, R.layout.__res_0x7f0d24ab, this);
            this.editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q1f);
            this.confirmTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q1e);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.v.key4", "inv", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("KeyboardInputView", th);
            try {
                Thread.sleep(200L);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.key4", "inv", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("KeyboardInputView", e);
            }
        }
    }

    public KeyboardInputView(Context context, AttributeSet attributeSet) throws InterruptedException {
        super(context, attributeSet);
        initView(context);
    }

    public static boolean com_tt_miniapp_view_KeyboardInputView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(KeyboardInputView keyboardInputView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(keyboardInputView.com_tt_miniapp_view_KeyboardInputView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, keyboardInputView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.key4", "com_tt_miniapp_view_KeyboardInputView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public KeyboardInputView(Context context, AttributeSet attributeSet, int i) throws InterruptedException {
        super(context, attributeSet, i);
        initView(context);
    }

    public KeyboardInputView(Context context, AttributeSet attributeSet, int i, int i2) throws InterruptedException {
        super(context, attributeSet, i, i2);
        initView(context);
    }
}
