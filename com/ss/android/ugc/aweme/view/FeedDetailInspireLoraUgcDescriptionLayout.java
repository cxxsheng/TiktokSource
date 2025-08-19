package com.ss.android.ugc.aweme.view;

import X.C0XNL;
import X.C1396770mLI;
import X.C759160TjT;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.AigcUgcKeyWordsNewFormatExp;
import com.ss.android.ugc.aweme.property.AICreationLoraUgcRefImage;
import com.ss.android.ugc.aweme.view.FeedDetailInspireLoraUgcDescriptionLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class FeedDetailInspireLoraUgcDescriptionLayout extends LinearLayout {
    public static final int j;
    public static final int l;

    /* renamed from: m, reason: collision with root package name */
    public static final int f13674m;
    public static final int o;
    public final LinearLayout a;
    public final LinearLayout b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final View f;
    public final View g;
    public final TextView h;
    public final View i;
    public static final int k = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int n = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int p = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int q = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int r = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    static {
        float f = 21;
        j = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f2 = 4;
        l = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        f13674m = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        o = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final void setClickListenerForEditBtn(View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS16S0200000_2(this, clickListener, 1185));
    }

    private final void setKeywords(String str) {
        C759160TjT.LIZ(this.a);
        C759160TjT.LIZ(this.b);
        C759160TjT.LIZ(this.f);
        C759160TjT.LIZ(this.i);
        this.d.setText(str);
        TimonTransmit.android_view_View_post(this.d, new Runnable() { // from class: X.0mLH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedDetailInspireLoraUgcDescriptionLayout feedDetailInspireLoraUgcDescriptionLayout = this.a;
                feedDetailInspireLoraUgcDescriptionLayout.e.setMaxWidth((feedDetailInspireLoraUgcDescriptionLayout.getWidth() - FeedDetailInspireLoraUgcDescriptionLayout.n) - FeedDetailInspireLoraUgcDescriptionLayout.f13674m);
                FeedDetailInspireLoraUgcDescriptionLayout feedDetailInspireLoraUgcDescriptionLayout2 = this.a;
                C1396770mLI c1396770mLILIZJ = feedDetailInspireLoraUgcDescriptionLayout2.LIZJ((feedDetailInspireLoraUgcDescriptionLayout2.getWidth() - FeedDetailInspireLoraUgcDescriptionLayout.k) - FeedDetailInspireLoraUgcDescriptionLayout.l);
                if (c1396770mLILIZJ.LIZ) {
                    IMExtKt.LJJ(this.a.a);
                    IMExtKt.LJJ(this.a.b);
                    this.a.d.setText(c1396770mLILIZJ.LIZIZ);
                    this.a.e.setText(c1396770mLILIZJ.LIZJ);
                    return;
                }
                IMExtKt.LJJ(this.a.a);
                IMExtKt.LJJ(this.a.f);
            }
        });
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.v.FeedDetailInspireLoraUgcDescriptionLayout", "com_ss_android_ugc_aweme_view_FeedDetailInspireLoraUgcDescriptionLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static LinearLayout LIZ(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(AppCompatResources.getDrawable(context, R.drawable.__res_0x7f085217));
        float f = 12;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.gravity = 16;
        float f2 = 4;
        layoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        linearLayout.addView(imageView, layoutParams);
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        duxTextView.setGravity(16);
        duxTextView.setText(context.getString(R.string.__res_0x7f110424));
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white));
        duxTextView.setTextSize(12.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 16;
        layoutParams2.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams2.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        linearLayout.addView(duxTextView, layoutParams2);
        return linearLayout;
    }

    public final C1396770mLI LIZJ(int i) {
        C1396770mLI c1396770mLI;
        CharSequence text = this.d.getText();
        TextPaint paint = this.d.getPaint();
        float fMeasureText = paint.measureText(text.toString());
        int i2 = (i - n) - f13674m;
        float f = i;
        if (fMeasureText > f) {
            CharSequence text2 = this.d.getText();
            TextPaint paint2 = this.d.getPaint();
            int length = text2.length();
            float fMeasureText2 = 0.0f;
            float fMeasureText3 = 0.0f;
            int i3 = 0;
            boolean z = false;
            int i4 = 0;
            while (true) {
                if (i3 < length) {
                    char cCharAt = text2.charAt(i3);
                    fMeasureText3 += paint2.measureText(String.valueOf(cCharAt));
                    if (fMeasureText3 > f) {
                        z = true;
                    }
                    if (cCharAt != 65292) {
                        i4 = i3;
                    }
                    if (!z) {
                        i3++;
                    } else {
                        CharSequence charSequenceSubSequence = text2.subSequence(0, i4);
                        Intrinsics.checkNotNull(text2);
                        c1396770mLI = new C1396770mLI(charSequenceSubSequence, text2.subSequence(i4, text2.length()).toString(), true);
                        break;
                    }
                } else {
                    c1396770mLI = new C1396770mLI();
                    break;
                }
            }
            float width = (getWidth() - n) - f13674m;
            if (paint.measureText(c1396770mLI.LIZJ.toString()) > width) {
                CharSequence charSequence = c1396770mLI.LIZJ;
                TextPaint paint3 = this.e.getPaint();
                float fMeasureText4 = paint3.measureText("...");
                int length2 = charSequence.length();
                int i5 = 0;
                boolean z2 = false;
                for (int i6 = 0; i6 < length2; i6++) {
                    fMeasureText2 += paint3.measureText(String.valueOf(charSequence.charAt(i6)));
                    if (fMeasureText2 + fMeasureText4 > width) {
                        z2 = true;
                    }
                    if (i6 > 0 && charSequence.charAt(i6 - 1) != 65292) {
                        i5 = i6;
                    }
                    if (z2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append((Object) charSequence.subSequence(0, i5));
                        sb.append("...");
                        String belowText = StringBuilderCache.release(sb);
                        boolean z3 = c1396770mLI.LIZ;
                        CharSequence upperText = c1396770mLI.LIZIZ;
                        Intrinsics.checkNotNullParameter(upperText, "upperText");
                        Intrinsics.checkNotNullParameter(belowText, "belowText");
                        return new C1396770mLI(upperText, belowText, z3);
                    }
                }
                return c1396770mLI;
            }
            return c1396770mLI;
        }
        if (fMeasureText > i2) {
            Intrinsics.checkNotNull(text);
            int length3 = text.length() - 1;
            if (length3 >= 0) {
                while (true) {
                    int i7 = length3 - 1;
                    if (text.charAt(length3) != 65292) {
                        break;
                    }
                    if (i7 < 0) {
                        break;
                    }
                    length3 = i7;
                }
                length3 = text.length();
            } else {
                length3 = text.length();
            }
            return new C1396770mLI(text.subSequence(0, length3), text.subSequence(length3, text.length()), true);
        }
        return new C1396770mLI();
    }

    public final void LIZIZ(List<String> keywords, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        if (AICreationLoraUgcRefImage.LIZ()) {
            final String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(keywords, "，", null, null, 0, null, null, 62, null);
            C759160TjT.LIZ(this.c);
            boolean zBooleanValue = ((Boolean) AigcUgcKeyWordsNewFormatExp.LIZ.getValue()).booleanValue();
            if (strJoinToString$default.length() > 0 && z) {
                IMExtKt.LJJ(this.h);
                IMExtKt.LJJ(this.i);
                this.h.setText(getContext().getString(R.string.__res_0x7f110486));
                if (zBooleanValue) {
                    C759160TjT.LIZ(this.h);
                    C759160TjT.LIZ(this.i);
                }
            } else if (strJoinToString$default.length() > 0) {
                IMExtKt.LJJ(this.h);
                IMExtKt.LJJ(this.i);
                this.h.setText(getContext().getString(R.string.__res_0x7f110483));
                if (zBooleanValue) {
                    C759160TjT.LIZ(this.h);
                    C759160TjT.LIZ(this.i);
                }
            } else if (z) {
                IMExtKt.LJJ(this.h);
                C759160TjT.LIZ(this.i);
                TextView textView = this.h;
                Context context = getContext();
                if (zBooleanValue) {
                    i = R.string.__res_0x7f110488;
                } else {
                    i = R.string.__res_0x7f110485;
                }
                textView.setText(context.getString(i));
            } else {
                C759160TjT.LIZ(this.a);
                C759160TjT.LIZ(this.b);
                return;
            }
            C759160TjT.LIZ(this.a);
            C759160TjT.LIZ(this.b);
            C759160TjT.LIZ(this.f);
            this.d.setText(strJoinToString$default);
            TimonTransmit.android_view_View_post(this.d, new Runnable() { // from class: X.0mLG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iMeasureText;
                    int width;
                    FeedDetailInspireLoraUgcDescriptionLayout feedDetailInspireLoraUgcDescriptionLayout = this.a;
                    feedDetailInspireLoraUgcDescriptionLayout.e.setMaxWidth((feedDetailInspireLoraUgcDescriptionLayout.getWidth() - FeedDetailInspireLoraUgcDescriptionLayout.n) - FeedDetailInspireLoraUgcDescriptionLayout.f13674m);
                    if (this.a.h.getVisibility() == 8) {
                        iMeasureText = 0;
                    } else {
                        iMeasureText = (int) this.a.h.getPaint().measureText(this.a.h.getText().toString());
                    }
                    if (strJoinToString$default.length() > 0) {
                        width = ((this.a.getWidth() - iMeasureText) - FeedDetailInspireLoraUgcDescriptionLayout.q) - (FeedDetailInspireLoraUgcDescriptionLayout.p * 2);
                    } else {
                        width = (this.a.getWidth() - FeedDetailInspireLoraUgcDescriptionLayout.k) - FeedDetailInspireLoraUgcDescriptionLayout.l;
                    }
                    C1396770mLI c1396770mLILIZJ = this.a.LIZJ(width);
                    if (c1396770mLILIZJ.LIZ) {
                        IMExtKt.LJJ(this.a.a);
                        IMExtKt.LJJ(this.a.b);
                        this.a.d.setText(c1396770mLILIZJ.LIZIZ);
                        this.a.e.setText(c1396770mLILIZJ.LIZJ);
                        return;
                    }
                    IMExtKt.LJJ(this.a.a);
                    IMExtKt.LJJ(this.a.f);
                }
            });
            return;
        }
        setKeywords(CollectionsKt___CollectionsKt.joinToString$default(keywords, "，", null, null, 0, null, null, 62, null));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedDetailInspireLoraUgcDescriptionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setVisibility(4);
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(AppCompatResources.getDrawable(context, R.drawable.__res_0x7f085218));
        this.c = imageView;
        TextView textView = new TextView(context);
        textView.setGravity(16);
        textView.setTextSize(15.0f);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white));
        textView.setMaxLines(1);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setLineSpacing(0.0f, 1.0f);
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            textView.setLineHeight(j);
        }
        textView.setShadowLayer(2.0f, 0.0f, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060588));
        this.h = textView;
        View view = new View(context);
        view.setBackgroundColor(-1);
        view.setAlpha(0.5f);
        this.i = view;
        TextView textView2 = new TextView(context);
        textView2.setGravity(16);
        textView2.setTextSize(15.0f);
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white));
        textView2.setMaxLines(1);
        textView2.setIncludeFontPadding(false);
        textView2.setSingleLine(true);
        textView2.setLineSpacing(0.0f, 1.0f);
        if (i >= 29) {
            textView2.setLineHeight(j);
        }
        textView2.setShadowLayer(2.0f, 0.0f, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060588));
        this.d = textView2;
        View viewLIZ = LIZ(context);
        viewLIZ.setVisibility(8);
        GradientDrawable gradientDrawable = new GradientDrawable();
        float f = 4;
        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06172f));
        viewLIZ.setBackground(gradientDrawable);
        this.f = viewLIZ;
        int i2 = k;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, i2);
        layoutParams.gravity = 16;
        layoutParams.setMarginEnd(l);
        linearLayout.addView(imageView, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 16;
        linearLayout.addView(textView, layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(q, r);
        layoutParams3.gravity = 16;
        int i3 = p;
        layoutParams3.setMarginStart(i3);
        layoutParams3.setMarginEnd(i3);
        linearLayout.addView(view, layoutParams3);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 16;
        layoutParams4.weight = 1.0f;
        linearLayout.addView(textView2, layoutParams4);
        int i4 = o;
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, i4);
        layoutParams5.gravity = 16;
        int i5 = f13674m;
        layoutParams5.setMarginStart(i5);
        linearLayout.addView(viewLIZ, layoutParams5);
        this.a = linearLayout;
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(4);
        TextView textView3 = new TextView(context);
        textView3.setGravity(16);
        textView3.setTextSize(15.0f);
        textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white));
        textView3.setMaxLines(1);
        textView3.setIncludeFontPadding(false);
        textView3.setSingleLine(true);
        textView3.setLineSpacing(0.0f, 1.0f);
        if (i >= 29) {
            textView3.setLineHeight(j);
        }
        textView3.setShadowLayer(2.0f, 0.0f, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060588));
        this.e = textView3;
        LinearLayout linearLayoutLIZ = LIZ(context);
        linearLayoutLIZ.setGravity(16);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06172f));
        linearLayoutLIZ.setBackground(gradientDrawable2);
        this.g = linearLayoutLIZ;
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, -2);
        layoutParams6.gravity = 16;
        layoutParams6.weight = 1.0f;
        layoutParams6.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        linearLayout2.addView(textView3, layoutParams6);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, i4);
        layoutParams7.gravity = 16;
        layoutParams7.setMarginStart(i5);
        linearLayout2.addView(linearLayoutLIZ, layoutParams7);
        this.b = linearLayout2;
        addView(linearLayout, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams8.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 1.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        addView(linearLayout2, layoutParams8);
    }
}
