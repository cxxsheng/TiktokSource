package com.ss.android.ugc.aweme.sticker.prop.view;

import X.C0XNL;
import X.C1CSH;
import X.C1CSI;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.sticker.prop.view.StickerHeaderLoraUgcDescriptionLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public final class StickerHeaderLoraUgcDescriptionLayout extends LinearLayout {
    public static final int i = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int j = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int k = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int l = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 21, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final LinearLayout a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final AppCompatImageView e;
    public C1CSI f;
    public String g;
    public C1CSH h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StickerHeaderLoraUgcDescriptionLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setTruncatedListener(C1CSI truncatedListener) {
        Intrinsics.checkNotNullParameter(truncatedListener, "truncatedListener");
        this.f = truncatedListener;
    }

    public final void setClickListenerForEditBtn(View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS16S0200000_2(this, clickListener, 1097));
    }

    public final void setUpperUgcLoraEditDrawable(Drawable drawable) {
        AppCompatImageView appCompatImageView = this.e;
        if ((appCompatImageView instanceof AppCompatImageView) && appCompatImageView != null) {
            appCompatImageView.setImageDrawable(drawable);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.v.StickerHeaderLoraUgcDescriptionLayout", "com_ss_android_ugc_aweme_sticker_prop_view_StickerHeaderLoraUgcDescriptionLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(List<String> keywords, boolean z) {
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(keywords, "，", null, null, 0, null, null, 62, null);
        IMExtKt.LJII(this.a);
        IMExtKt.LJII(this.b);
        IMExtKt.LJI(this.e);
        if (Intrinsics.areEqual(this.g, strJoinToString$default)) {
            C1CSH c1csh = this.h;
            if (z) {
                IMExtKt.LJI(this.b);
                C1CSI c1csi = this.f;
                if (c1csi != null) {
                    c1csi.LIZ(c1csh.LIZ);
                }
                IMExtKt.LJJ(this.a);
                IMExtKt.LJJ(this.e);
                this.c.setText(c1csh.LIZIZ);
                return;
            }
            this.d.setMaxWidth((getWidth() - k) - j);
            C1CSI c1csi2 = this.f;
            if (c1csi2 != null) {
                c1csi2.LIZ(c1csh.LIZ);
            }
            if (c1csh.LIZ) {
                IMExtKt.LJJ(this.a);
                IMExtKt.LJJ(this.b);
                this.c.setText(c1csh.LIZIZ);
                this.d.setText(c1csh.LIZJ);
                return;
            }
            IMExtKt.LJJ(this.a);
            IMExtKt.LJJ(this.e);
            return;
        }
        this.g = strJoinToString$default;
        this.c.setText(strJoinToString$default);
        if (z) {
            IMExtKt.LJI(this.b);
            TimonTransmit.android_view_View_post(this.c, new Runnable() { // from class: X.1CSG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1CSH c1csh2;
                    StickerHeaderLoraUgcDescriptionLayout stickerHeaderLoraUgcDescriptionLayout = this.a;
                    int width = (stickerHeaderLoraUgcDescriptionLayout.getWidth() - StickerHeaderLoraUgcDescriptionLayout.k) - StickerHeaderLoraUgcDescriptionLayout.j;
                    CharSequence text = stickerHeaderLoraUgcDescriptionLayout.c.getText();
                    TextPaint paint = stickerHeaderLoraUgcDescriptionLayout.c.getPaint();
                    float fMeasureText = paint.measureText("...");
                    int length = text.length();
                    float fMeasureText2 = 0.0f;
                    int i2 = 0;
                    boolean z2 = false;
                    for (int i3 = 0; i3 < length; i3++) {
                        fMeasureText2 += paint.measureText(String.valueOf(text.charAt(i3)));
                        if (fMeasureText2 + fMeasureText > width) {
                            z2 = true;
                        }
                        if (i3 > 0 && text.charAt(i3 - 1) != 65292) {
                            i2 = i3;
                        }
                        if (z2) {
                            break;
                        }
                    }
                    if (!z2) {
                        Intrinsics.checkNotNull(text);
                        c1csh2 = new C1CSH(text, 4);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append((Object) text.subSequence(0, i2));
                        sb.append("...");
                        c1csh2 = new C1CSH(StringBuilderCache.release(sb), 4);
                    }
                    C1CSI c1csi3 = this.a.f;
                    if (c1csi3 != null) {
                        c1csi3.LIZ(c1csh2.LIZ);
                    }
                    IMExtKt.LJJ(this.a.a);
                    IMExtKt.LJJ(this.a.e);
                    this.a.c.setText(c1csh2.LIZIZ);
                    this.a.h = c1csh2;
                }
            });
        } else {
            TimonTransmit.android_view_View_post(this.c, new Runnable() { // from class: X.1CSF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1CSH c1csh2;
                    StickerHeaderLoraUgcDescriptionLayout stickerHeaderLoraUgcDescriptionLayout = this.a;
                    TextView textView = stickerHeaderLoraUgcDescriptionLayout.d;
                    int width = stickerHeaderLoraUgcDescriptionLayout.getWidth();
                    int i2 = StickerHeaderLoraUgcDescriptionLayout.k;
                    int i3 = StickerHeaderLoraUgcDescriptionLayout.j;
                    textView.setMaxWidth((width - i2) - i3);
                    StickerHeaderLoraUgcDescriptionLayout stickerHeaderLoraUgcDescriptionLayout2 = this.a;
                    CharSequence text = stickerHeaderLoraUgcDescriptionLayout2.c.getText();
                    TextPaint paint = stickerHeaderLoraUgcDescriptionLayout2.c.getPaint();
                    float fMeasureText = paint.measureText(text.toString());
                    int width2 = stickerHeaderLoraUgcDescriptionLayout2.getWidth();
                    int i4 = (width2 - i2) - i3;
                    float f = width2;
                    if (fMeasureText > f) {
                        CharSequence text2 = stickerHeaderLoraUgcDescriptionLayout2.c.getText();
                        TextPaint paint2 = stickerHeaderLoraUgcDescriptionLayout2.c.getPaint();
                        int length = text2.length();
                        int i5 = 0;
                        boolean z2 = false;
                        int i6 = 0;
                        float fMeasureText2 = 0.0f;
                        while (true) {
                            if (i5 < length) {
                                char cCharAt = text2.charAt(i5);
                                fMeasureText2 += paint2.measureText(String.valueOf(cCharAt));
                                if (fMeasureText2 > f) {
                                    z2 = true;
                                }
                                if (cCharAt != 65292) {
                                    i6 = i5;
                                }
                                if (!z2) {
                                    i5++;
                                } else {
                                    CharSequence charSequenceSubSequence = text2.subSequence(0, i6);
                                    Intrinsics.checkNotNull(text2);
                                    c1csh2 = new C1CSH(charSequenceSubSequence, text2.subSequence(i6, text2.length()).toString(), true);
                                    break;
                                }
                            } else {
                                c1csh2 = new C1CSH(null, 6);
                                break;
                            }
                        }
                        float width3 = (stickerHeaderLoraUgcDescriptionLayout2.getWidth() - StickerHeaderLoraUgcDescriptionLayout.k) - StickerHeaderLoraUgcDescriptionLayout.j;
                        if (paint.measureText(c1csh2.LIZJ.toString()) > width3) {
                            CharSequence charSequence = c1csh2.LIZJ;
                            TextPaint paint3 = stickerHeaderLoraUgcDescriptionLayout2.d.getPaint();
                            float fMeasureText3 = paint3.measureText("...");
                            int length2 = charSequence.length();
                            boolean z3 = false;
                            int i7 = 0;
                            int i8 = 0;
                            float fMeasureText4 = 0.0f;
                            while (true) {
                                if (i7 >= length2) {
                                    break;
                                }
                                fMeasureText4 += paint3.measureText(String.valueOf(charSequence.charAt(i7)));
                                if (fMeasureText4 + fMeasureText3 > width3) {
                                    z3 = true;
                                }
                                if (i7 > 0 && charSequence.charAt(i7 - 1) != 65292) {
                                    i8 = i7;
                                }
                                if (!z3) {
                                    i7++;
                                } else {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append((Object) charSequence.subSequence(0, i8));
                                    sb.append("...");
                                    String belowText = StringBuilderCache.release(sb);
                                    boolean z4 = c1csh2.LIZ;
                                    CharSequence upperText = c1csh2.LIZIZ;
                                    Intrinsics.checkNotNullParameter(upperText, "upperText");
                                    Intrinsics.checkNotNullParameter(belowText, "belowText");
                                    c1csh2 = new C1CSH(upperText, belowText, z4);
                                    break;
                                }
                            }
                        }
                    } else if (fMeasureText > i4) {
                        Intrinsics.checkNotNull(text);
                        int length3 = text.length() - 1;
                        if (length3 >= 0) {
                            while (true) {
                                int i9 = length3 - 1;
                                if (text.charAt(length3) == 65292) {
                                    if (i9 < 0) {
                                        break;
                                    } else {
                                        length3 = i9;
                                    }
                                } else {
                                    break;
                                }
                            }
                            length3 = text.length();
                            c1csh2 = new C1CSH(text.subSequence(0, length3), text.subSequence(length3, text.length()), true);
                        } else {
                            length3 = text.length();
                            c1csh2 = new C1CSH(text.subSequence(0, length3), text.subSequence(length3, text.length()), true);
                        }
                    } else {
                        c1csh2 = new C1CSH(null, 6);
                    }
                    C1CSI c1csi3 = this.a.f;
                    if (c1csi3 != null) {
                        c1csi3.LIZ(c1csh2.LIZ);
                    }
                    if (c1csh2.LIZ) {
                        IMExtKt.LJJ(this.a.a);
                        IMExtKt.LJJ(this.a.b);
                        this.a.c.setText(c1csh2.LIZIZ);
                        this.a.d.setText(c1csh2.LIZJ);
                    } else {
                        IMExtKt.LJJ(this.a.a);
                        IMExtKt.LJJ(this.a.e);
                    }
                    this.a.h = c1csh2;
                }
            });
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public StickerHeaderLoraUgcDescriptionLayout(Context context, AttributeSet attributeSet, int i2) {
        float f;
        int i3;
        int i4;
        AttributeSet attributeSet2 = (i2 & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet2, 0);
        setOrientation(1);
        if (!TiktokSkinHelper.isNightMode()) {
            f = 0.6f;
        } else {
            f = 0.5f;
        }
        setAlpha(f);
        if (!TiktokSkinHelper.isNightMode()) {
            i3 = R.color.__res_0x7f06126c;
        } else {
            i3 = R.color.__res_0x7f06126d;
        }
        if (!TiktokSkinHelper.isNightMode()) {
            i4 = R.drawable.__res_0x7f085c8d;
        } else {
            i4 = R.drawable.__res_0x7f085c8e;
        }
        Drawable drawable = ContextCompat.getDrawable(context, i4);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setVisibility(4);
        TextView textView = new TextView(context);
        textView.setGravity(16);
        textView.setTextSize(13.0f);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i3));
        textView.setMaxLines(1);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setLineSpacing(0.0f, 1.0f);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 29) {
            textView.setLineHeight(i);
        }
        textView.setShadowLayer(2.0f, 0.0f, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060588));
        this.c = textView;
        AppCompatImageView appCompatImageView = new AppCompatImageView(context);
        appCompatImageView.setImageDrawable(drawable);
        this.e = appCompatImageView;
        int i6 = l;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, i6);
        layoutParams.gravity = 16;
        layoutParams.weight = 1.0f;
        linearLayout.addView(textView, layoutParams);
        int i7 = k;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i7, i7);
        layoutParams2.gravity = 16;
        int i8 = j;
        layoutParams2.setMarginStart(i8);
        linearLayout.addView(appCompatImageView, layoutParams2);
        this.a = linearLayout;
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(4);
        TextView textView2 = new TextView(context);
        textView2.setGravity(16);
        textView2.setTextSize(13.0f);
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i3));
        textView2.setMaxLines(1);
        textView2.setIncludeFontPadding(false);
        textView2.setSingleLine(true);
        textView2.setLineSpacing(0.0f, 1.0f);
        if (i5 >= 29) {
            textView2.setLineHeight(i);
        }
        textView2.setShadowLayer(2.0f, 0.0f, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060588));
        this.d = textView2;
        AppCompatImageView appCompatImageView2 = new AppCompatImageView(context);
        appCompatImageView2.setImageDrawable(drawable);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, i6);
        layoutParams3.gravity = 16;
        layoutParams3.weight = 1.0f;
        linearLayout2.addView(textView2, layoutParams3);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(i7, i7);
        layoutParams4.gravity = 16;
        layoutParams4.setMarginStart(i8);
        linearLayout2.addView(appCompatImageView2, layoutParams4);
        this.b = linearLayout2;
        addView(linearLayout, new LinearLayout.LayoutParams(-2, -2));
        addView(linearLayout2, new LinearLayout.LayoutParams(-2, -2));
        this.g = "";
        this.h = new C1CSH(null, 6);
    }
}
