package com.bytedance.android.window.shop.innerflow.widget;

import X.C0XNL;
import X.C2189508bC;
import X.C357840Dtj;
import X.C845900X0f;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.window.shop.innerflow.widget.ECExpandableTextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes14.dex */
public final class ECExpandableTextView extends AppCompatTextView {
    public final int a;
    public boolean b;
    public final String c;
    public final String d;
    public CharSequence e;
    public Bitmap f;
    public Function0<Unit> g;
    public final C845900X0f h;
    public final C2189508bC i;

    public final Bitmap getBitmapCache() {
        return this.f;
    }

    public final Function0<Unit> getClickCallback() {
        return this.g;
    }

    public final Bitmap getBitmapFixedHeight() {
        int iLIZIZ = C357840Dtj.LIZIZ(32);
        int iLIZIZ2 = C357840Dtj.LIZIZ(20);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f081a90, options);
        float height = bitmapDecodeResource.getHeight() / iLIZIZ2;
        if (height >= 0.9f && height <= 1.1f) {
            Intrinsics.checkNotNull(bitmapDecodeResource);
            return bitmapDecodeResource;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapDecodeResource, iLIZIZ, iLIZIZ2, false);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
    }

    public final void setBitmapCache(Bitmap bitmap) {
        this.f = bitmap;
    }

    public final void setClickCallback(Function0<Unit> function0) {
        this.g = function0;
    }

    public final void setTextInner(CharSequence charSequence) {
        super.setText(charSequence, TextView.BufferType.NORMAL);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.inn5.w.ECExpandableTextView", "com_bytedance_android_window_shop_innerflow_widget_ECExpandableTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        boolean z3;
        CharSequence charSequenceSubSequence;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (getLayout().getEllipsisCount(getLayout().getLineCount() - 1) > 0) {
            z = true;
        } else {
            z = false;
        }
        if (getLayout().getLineCount() > this.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (this.b && z3) {
            CharSequence text = getLayout().getText();
            int lineEnd = getLayout().getLineEnd(this.a - 1);
            int lineStart = getLayout().getLineStart(this.a - 1);
            Intrinsics.checkNotNull(text);
            CharSequence charSequenceSubSequence2 = text.subSequence(lineStart, lineEnd);
            TextPaint paint = getPaint();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.c);
            sb.append(this.d);
            float fMeasureText = getPaint().measureText(charSequenceSubSequence2, 0, charSequenceSubSequence2.length()) - (paint.measureText(StringBuilderCache.release(sb)) + getLayout().getSpacingAdd());
            if (fMeasureText <= 0.0f) {
                charSequenceSubSequence = text.subSequence(0, lineEnd);
            } else {
                int length = charSequenceSubSequence2.length() - 1;
                int i = 1;
                while (length > 0 && getPaint().measureText(charSequenceSubSequence2, 0, length) >= fMeasureText) {
                    i++;
                    length = charSequenceSubSequence2.length() - i;
                }
                charSequenceSubSequence = text.subSequence(0, (lineEnd - i) - 1);
            }
            SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append(StringsKt__StringsKt.trimEnd(charSequenceSubSequence)).append((CharSequence) this.c).append((CharSequence) this.d);
            spannableStringBuilderAppend.setSpan(this.i, spannableStringBuilderAppend.length() - this.d.length(), spannableStringBuilderAppend.length(), 33);
            spannableStringBuilderAppend.setSpan(this.h, spannableStringBuilderAppend.length() - this.d.length(), spannableStringBuilderAppend.length(), 33);
            setMovementMethod(LinkMovementMethod.getInstance());
            setTextInner(spannableStringBuilderAppend);
        }
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.e = charSequence;
        super.setText(charSequence, bufferType);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0X0f] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.08bC] */
    public ECExpandableTextView(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 2;
        this.b = true;
        this.c = "... ";
        this.d = "  ";
        this.h = new ClickableSpan() { // from class: X.0X0f
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                ECExpandableTextView eCExpandableTextView = this.a;
                eCExpandableTextView.b = false;
                eCExpandableTextView.setTextInner(eCExpandableTextView.e);
                Function0<Unit> clickCallback = this.a.getClickCallback();
                if (clickCallback != null) {
                    clickCallback.invoke();
                }
            }
        };
        final Bitmap bitmapFixedHeight = getBitmapFixedHeight();
        this.i = new ImageSpan(context, bitmapFixedHeight) { // from class: X.08bC
            @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
            public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
                Intrinsics.checkNotNullParameter(paint, "paint");
                int size = super.getSize(paint, charSequence, i, i2, fontMetricsInt);
                if (fontMetricsInt != null) {
                    fontMetricsInt.top = 0;
                    fontMetricsInt.bottom = 0;
                    fontMetricsInt.ascent = 0;
                    fontMetricsInt.descent = 0;
                }
                return size;
            }
        };
        setBreakStrategy(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS41S0100000_3(this, 260));
    }
}
