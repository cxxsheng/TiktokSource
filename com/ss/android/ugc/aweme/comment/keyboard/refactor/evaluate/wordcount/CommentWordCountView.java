package com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.wordcount;

import X.C0XNL;
import X.C1044620dBJ;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.wordcount.CommentWordCountView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CommentWordCountView extends FrameLayout {
    public static final /* synthetic */ int k = 0;
    public int a;
    public int b;
    public final int c;
    public boolean d;
    public final float e;
    public TextView f;
    public final DuxTextView g;
    public final LinearLayout h;
    public final DuxTextView i;
    public final DuxTextView j;

    public final int getCountLimit() {
        return this.a;
    }

    public final int getStyle() {
        return this.b;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        LIZ(null);
    }

    public final void setAlwaysShow(boolean z) {
        this.d = z;
    }

    public final void setCountLimit(int i) {
        this.a = i;
    }

    public final void setStyle(int i) {
        this.b = i;
    }

    public final void LIZIZ(boolean z) {
        if (z) {
            int i = this.b;
            if (i == 0) {
                DuxTextView duxTextView = this.g;
                if (duxTextView != null) {
                    duxTextView.setVisibility(0);
                }
                LinearLayout linearLayout = this.h;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                    return;
                }
                return;
            }
            if (i != 1) {
                return;
            }
            DuxTextView duxTextView2 = this.g;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(8);
            }
            LinearLayout linearLayout2 = this.h;
            if (linearLayout2 == null) {
                return;
            }
            linearLayout2.setVisibility(0);
            return;
        }
        DuxTextView duxTextView3 = this.g;
        if (duxTextView3 != null) {
            duxTextView3.setVisibility(8);
        }
        LinearLayout linearLayout3 = this.h;
        if (linearLayout3 == null) {
            return;
        }
        linearLayout3.setVisibility(8);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ke.re.eva.wordcount.CommentWordCountView", "com_ss_android_ugc_aweme_comment_keyboard_refactor_evaluate_wordcount_CommentWordCountView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(TextView textView) {
        CharSequence text;
        View view;
        if (textView == null) {
            Object parent = getParent();
            textView = null;
            if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, this.c);
            }
        }
        this.f = textView;
        int length = 0;
        if (this.d) {
            LIZIZ(true);
        } else {
            LIZIZ(false);
        }
        DuxTextView duxTextView = this.i;
        if (duxTextView != null) {
            TextView textView2 = this.f;
            if (textView2 != null && (text = textView2.getText()) != null) {
                length = text.length();
            }
            duxTextView.setText(String.valueOf(length));
        }
        DuxTextView duxTextView2 = this.j;
        if (duxTextView2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('/');
            sb.append(this.a);
            duxTextView2.setText(StringBuilderCache.release(sb));
        }
        C1044620dBJ.LJJJLL(this.g, (int) this.e);
        C1044620dBJ.LJJJLL(this.h, (int) this.e);
        TextView textView3 = this.f;
        if (textView3 != null) {
            textView3.addTextChangedListener(new TextWatcher() { // from class: X.0VrR
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    int length2;
                    if (editable != null) {
                        length2 = editable.length();
                    } else {
                        length2 = 0;
                    }
                    CommentWordCountView commentWordCountView = this.a;
                    DuxTextView duxTextView3 = commentWordCountView.g;
                    if (duxTextView3 != null) {
                        duxTextView3.setText(String.valueOf(commentWordCountView.getCountLimit() - length2));
                    }
                    DuxTextView duxTextView4 = this.a.i;
                    if (duxTextView4 != null) {
                        duxTextView4.setText(String.valueOf(length2));
                    }
                    CommentWordCountView commentWordCountView2 = this.a;
                    if (!commentWordCountView2.d) {
                        if (length2 > commentWordCountView2.getCountLimit()) {
                            this.a.LIZIZ(true);
                        } else {
                            this.a.LIZIZ(false);
                        }
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentWordCountView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 100;
        this.c = -1;
        this.e = 24.0f;
        View.inflate(context, R.layout.__res_0x7f0d04c3, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04044d, R.attr.__res_0x7f04044e, R.attr.__res_0x7f04077a, R.attr.__res_0x7f040acc, R.attr.__res_0x7f040ef7}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.a = typedArrayObtainStyledAttributes.getInt(0, 100);
        this.c = typedArrayObtainStyledAttributes.getResourceId(3, -1);
        this.b = typedArrayObtainStyledAttributes.getInt(1, 0);
        this.d = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.e = typedArrayObtainStyledAttributes.getDimension(4, 24.0f);
        typedArrayObtainStyledAttributes.recycle();
        this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ee5);
        this.h = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ee2);
        this.i = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ee3);
        this.j = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ee4);
    }
}
