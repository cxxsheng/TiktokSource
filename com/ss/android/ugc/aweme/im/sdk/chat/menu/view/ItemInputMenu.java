package com.ss.android.ugc.aweme.im.sdk.chat.menu.view;

import X.C0XNL;
import X.C1740710vI2;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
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
import defpackage.v2;

/* loaded from: classes45.dex */
public final class ItemInputMenu extends LinearLayout {
    public static final /* synthetic */ int c = 0;
    public int a;
    public int b;

    public final void setJustShow(boolean z) {
    }

    public final int getPosition() {
        return this.a;
    }

    public final int getSize() {
        return this.b;
    }

    public final TextView getTextView() {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nhx);
    }

    public final void setPosition(int i) {
        this.a = i;
    }

    public final void setSize(int i) {
        this.b = i;
    }

    public final void setLeftVisible(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qrs);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
    }

    public final void setTextColor(int i) {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nhx);
        if (textView == null) {
            return;
        }
        textView.setTextColor(i);
    }

    public final void setText(String str) {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nhx);
        if (textView == null) {
            return;
        }
        if (str == null) {
            str = "";
        }
        textView.setText(str);
    }

    public final void setTextSize(float f) {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nhx);
        if (textView == null) {
            return;
        }
        textView.setTextSize(1, f);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.men.v.ItemInputMenu", "com_ss_android_ugc_aweme_im_sdk_chat_menu_view_ItemInputMenu_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ItemInputMenu(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        new Paint();
        new RectF();
        UIUtils.dip2Px(C1740710vI2.LIZJ(), 8.0f);
        this.a = -1;
    }
}
