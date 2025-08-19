package com.bytedance.ies.dmt.ui.widget;

import X.C0XNL;
import X.C840910Ws2;
import android.content.Context;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatButton;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.utils.EmojiTextViewHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes43.dex */
public class DmtButton extends AppCompatButton {
    public EmojiTextViewHelper a;

    private EmojiTextViewHelper getEmojiViewHelper() {
        if (this.a == null) {
            this.a = new EmojiTextViewHelper(this);
        }
        return this.a;
    }

    public DmtButton(Context context) {
        this(context, null);
    }

    public void setEnableParseEmoji(boolean z) {
        getEmojiViewHelper().LIZJ(z);
    }

    public void setFontType(String str) {
        synchronized (C840910Ws2.LIZJ()) {
        }
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        InputFilter[] inputFilterArrLIZIZ = getEmojiViewHelper().LIZIZ(inputFilterArr);
        if (inputFilterArrLIZIZ != null && inputFilterArrLIZIZ.length != 0) {
            super.setFilters(inputFilterArrLIZIZ);
        } else {
            super.setFilters(inputFilterArr);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.DmtButton", "com_bytedance_ies_dmt_ui_widget_DmtButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public DmtButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C840910Ws2.LIZJ().LIZIZ(this, attributeSet);
    }

    public DmtButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C840910Ws2.LIZJ().LIZIZ(this, attributeSet);
    }
}
