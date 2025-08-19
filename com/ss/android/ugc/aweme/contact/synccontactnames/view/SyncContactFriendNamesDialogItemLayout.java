package com.ss.android.ugc.aweme.contact.synccontactnames.view;

import X.C0XNL;
import android.content.Context;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SyncContactFriendNamesDialogItemLayout extends LinearLayout {
    public DuxTextView a;
    public ImageView b;
    public DuxTextView c;

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.a = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w0m);
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jb1);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._25k_res_0x7f0abd05);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con21.syn.v.SyncContactFriendNamesDialogItemLayout", "com_ss_android_ugc_aweme_contact_synccontactnames_view_SyncContactFriendNamesDialogItemLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncContactFriendNamesDialogItemLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float measuredWidth;
        float measuredWidth2;
        float fMeasureText;
        int length;
        CharSequence text;
        TextPaint paint;
        CharSequence text2;
        CharSequence charSequenceSubSequence;
        CharSequence text3;
        TextPaint paint2;
        String string;
        CharSequence text4;
        TextPaint paint3;
        String string2;
        CharSequence text5;
        super.onMeasure(i, i2);
        DuxTextView duxTextView = this.a;
        String str = "";
        float fMeasureText2 = 0.0f;
        if (duxTextView != null && (paint3 = duxTextView.getPaint()) != null) {
            DuxTextView duxTextView2 = this.a;
            if (duxTextView2 == null || (text5 = duxTextView2.getText()) == null || (string2 = text5.toString()) == null) {
                string2 = "";
            }
            measuredWidth = paint3.measureText(string2);
        } else {
            measuredWidth = 0.0f;
        }
        ImageView imageView = this.b;
        if (imageView != null) {
            measuredWidth2 = imageView.getMeasuredWidth();
        } else {
            measuredWidth2 = 0.0f;
        }
        DuxTextView duxTextView3 = this.c;
        if (duxTextView3 != null && (paint2 = duxTextView3.getPaint()) != null) {
            DuxTextView duxTextView4 = this.c;
            if (duxTextView4 == null || (text4 = duxTextView4.getText()) == null || (string = text4.toString()) == null) {
                string = "";
            }
            fMeasureText = paint2.measureText(string);
        } else {
            fMeasureText = 0.0f;
        }
        float f = measuredWidth + measuredWidth2;
        if (f + fMeasureText > getMeasuredWidth()) {
            DuxTextView duxTextView5 = this.a;
            if (duxTextView5 != null && (text3 = duxTextView5.getText()) != null) {
                length = text3.length();
            } else {
                length = 0;
            }
            String string3 = null;
            if (length > 3) {
                StringBuilder sb = StringBuilderCache.get();
                DuxTextView duxTextView6 = this.a;
                if (duxTextView6 != null && (text2 = duxTextView6.getText()) != null && (charSequenceSubSequence = text2.subSequence(0, 3)) != null) {
                    string3 = charSequenceSubSequence.toString();
                }
                sb.append(string3);
                sb.append((char) 23383);
                string3 = StringBuilderCache.release(sb);
            } else {
                DuxTextView duxTextView7 = this.a;
                if (duxTextView7 != null && (text = duxTextView7.getText()) != null) {
                    string3 = text.toString();
                }
            }
            DuxTextView duxTextView8 = this.a;
            if (duxTextView8 != null && (paint = duxTextView8.getPaint()) != null) {
                if (string3 != null) {
                    str = string3;
                }
                fMeasureText2 = paint.measureText(str);
            }
            float fMin = Math.min((getMeasuredWidth() - measuredWidth2) - fMeasureText2, fMeasureText);
            DuxTextView duxTextView9 = this.c;
            if (duxTextView9 != null) {
                duxTextView9.measure(View.MeasureSpec.makeMeasureSpec((int) fMin, 1073741824), i2);
            }
            if (f + fMin > getMeasuredWidth()) {
                measuredWidth = (getMeasuredWidth() - measuredWidth2) - fMin;
            }
            DuxTextView duxTextView10 = this.a;
            if (duxTextView10 != null) {
                duxTextView10.measure(View.MeasureSpec.makeMeasureSpec((int) measuredWidth, 1073741824), i2);
            }
        }
    }
}
