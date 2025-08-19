package com.ss.android.ugc.aweme.search.videoabstractshortanswer;

import X.C0Z8X;
import X.C1181120gjT;
import X.C14HI;
import X.C2190508bM;
import X.C850710XIs;
import X.InterfaceC1214770hbk;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.net.Uri;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ReplacementSpan;
import android.text.style.StyleSpan;
import android.view.View;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.helper.uiupgrade.SearchUiQualityUpgradeHelper;
import com.ss.android.ugc.aweme.discover.widget.CenterVerticalWithMarginImageSpan;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.Prefix;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstractSections;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class ShortAnswerDescHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static ShortAnswer LIZLLL(Aweme aweme) {
        VideoAbstract videoAbstract;
        ShortAnswer.SaPrefix saPrefix = null;
        if (aweme == null || (videoAbstract = aweme.videoAbstract) == null) {
            return null;
        }
        ShortAnswer shortAnswer = videoAbstract.getShortAnswer();
        if (shortAnswer == null && videoAbstract != null && ((Number) SectionDisplayTypeExp.LIZ.getValue()).intValue() == 1) {
            String contentText = videoAbstract.getContentText();
            Prefix prefix = videoAbstract.getPrefix();
            if (prefix != null) {
                saPrefix = new ShortAnswer.SaPrefix(prefix.getDescIcon(), prefix.getDescIconDark(), prefix.getDescIconWidth(), prefix.getDescIconHeight());
            }
            return new ShortAnswer(contentText, saPrefix);
        }
        return shortAnswer;
    }

    public static CharSequence LIZJ(CharSequence charSequence, TextPaint textPaint, int i, Integer num) {
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, ((SpannableStringBuilder) charSequence).length(), textPaint, i);
        Intrinsics.checkNotNullExpressionValue(builderObtain, "obtain(...)");
        if (num != null) {
            builderObtain.setMaxLines(num.intValue());
        }
        builderObtain.setAlignment(Layout.Alignment.ALIGN_NORMAL);
        builderObtain.setEllipsize(truncateAt);
        StaticLayout staticLayoutBuild = builderObtain.build();
        Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "build(...)");
        CharSequence text = staticLayoutBuild.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    public static void LJ(final ShortAnswer shortAnswer, final MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView, final List sections, Integer num, final Function0 function0) {
        final boolean z;
        final int iLIZIZ;
        final String answerText;
        final String descIcon;
        Bitmap bitmapLIZJ;
        Intrinsics.checkNotNullParameter(shortAnswer, "shortAnswer");
        Intrinsics.checkNotNullParameter(sections, "sections");
        final Context context = maxLinesEllipsizeEndTextView.getContext();
        if (context != null) {
            if (shortAnswer.getDisplayType() == 1) {
                z = true;
            } else {
                z = false;
            }
            int iLIZIZ2 = C14HI.LIZIZ(context, null, null) - (((int) C850710XIs.LIZIZ(16)) * 2);
            if (num != null) {
                iLIZIZ = num.intValue();
            } else {
                iLIZIZ = SearchUiQualityUpgradeHelper.LIZIZ(iLIZIZ2);
            }
            maxLinesEllipsizeEndTextView.setTextViewWidth(iLIZIZ);
            maxLinesEllipsizeEndTextView.setOptLineBreak(true);
            String answerText2 = shortAnswer.getAnswerText();
            if (answerText2 != null && answerText2.length() != 0) {
                answerText = shortAnswer.getAnswerText();
            } else {
                answerText = "";
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(answerText);
            if (z) {
                LJI(sections, maxLinesEllipsizeEndTextView, iLIZIZ, context, 0, answerText, "", spannableStringBuilder);
            } else {
                LJI(sections, maxLinesEllipsizeEndTextView, iLIZIZ, context, 0, answerText, shortAnswer.getContentText(), spannableStringBuilder);
            }
            maxLinesEllipsizeEndTextView.setText(spannableStringBuilder);
            ViewExtensionsKt.LJIIIIZZ(maxLinesEllipsizeEndTextView);
            ShortAnswer.SaPrefix saPrefix = shortAnswer.getSaPrefix();
            if (saPrefix != null) {
                if (C0Z8X.LIZ(context)) {
                    descIcon = saPrefix.getDescIconDark();
                } else {
                    descIcon = saPrefix.getDescIcon();
                }
                if (descIcon != null) {
                    final Function1<Bitmap, Unit> function1 = new Function1<Bitmap, Unit>() { // from class: com.ss.android.ugc.aweme.search.videoabstractshortanswer.ShortAnswerDescHelper$videoAbstractShortAnswerBindDesc$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                            Integer descIconWidth;
                            int iIntValue;
                            int iRoundToInt;
                            Integer descIconHeight;
                            Bitmap bitmap2 = bitmap;
                            Intrinsics.checkNotNullParameter(bitmap2, "bitmap");
                            if (!z) {
                                Resources resources = context.getResources();
                                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                                ShortAnswer.SaPrefix saPrefix2 = shortAnswer.getSaPrefix();
                                if (saPrefix2 == null || (descIconWidth = saPrefix2.getDescIconWidth()) == null || descIconWidth.intValue() <= 0) {
                                    descIconWidth = null;
                                }
                                ShortAnswer.SaPrefix saPrefix3 = shortAnswer.getSaPrefix();
                                if (saPrefix3 != null && (descIconHeight = saPrefix3.getDescIconHeight()) != null && descIconHeight.intValue() > 0) {
                                    iIntValue = descIconHeight.intValue();
                                } else {
                                    iIntValue = 20;
                                }
                                int iLIZJ = C850710XIs.LIZJ(iIntValue);
                                if (descIconWidth != null) {
                                    iRoundToInt = C850710XIs.LIZJ(descIconWidth.intValue());
                                } else {
                                    iRoundToInt = MathKt__MathJVMKt.roundToInt((iLIZJ / bitmap2.getHeight()) * bitmap2.getWidth());
                                }
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap2, iRoundToInt, iLIZJ, true);
                                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                                C2190508bM c2190508bM = new C2190508bM(new BitmapDrawable(resources, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap), 2);
                                c2190508bM.a = C850710XIs.LIZJ(4);
                                c2190508bM.getDrawable().setBounds(0, 0, iRoundToInt, iLIZJ);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(answerText);
                                spannableStringBuilder2.insert(0, (CharSequence) "I");
                                spannableStringBuilder2.setSpan(c2190508bM, 0, 1, 17);
                                if (function0 != null) {
                                    final Function0<Unit> function02 = function0;
                                    spannableStringBuilder2.setSpan(new ClickableSpan() { // from class: X.0Y2L
                                        @Override // android.text.style.ClickableSpan
                                        public final void onClick(View widget) {
                                            Intrinsics.checkNotNullParameter(widget, "widget");
                                            function02.invoke();
                                        }
                                    }, 0, 1, 33);
                                }
                                ShortAnswerDescHelper.LJI(sections, maxLinesEllipsizeEndTextView, iLIZIZ, context, 1, answerText, shortAnswer.getContentText(), spannableStringBuilder2);
                                maxLinesEllipsizeEndTextView.setText(spannableStringBuilder2);
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    final Uri uri = Uri.parse(descIcon);
                    InterfaceC1214770hbk interfaceC1214770hbkLIZ = Lighten.LIZ();
                    if (interfaceC1214770hbkLIZ != null && (bitmapLIZJ = interfaceC1214770hbkLIZ.LIZJ(uri)) != null && !bitmapLIZJ.isRecycled()) {
                        Bitmap bitmapCopy = bitmapLIZJ.copy(bitmapLIZJ.getConfig(), bitmapLIZJ.isMutable());
                        Intrinsics.checkNotNullExpressionValue(bitmapCopy, "copy(...)");
                        function1.invoke(bitmapCopy);
                    } else {
                        LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(uri);
                        lightenImageRequestBuilderLIZJ.bitmapConfig(Bitmap.Config.ARGB_8888);
                        lightenImageRequestBuilderLIZJ.with(context);
                        lightenImageRequestBuilderLIZJ.loadBitmap(new DummyImageLoadListener() { // from class: X.0Y2X
                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onCompleted(Bitmap bitmap) {
                                if (bitmap != null) {
                                    Function1<Bitmap, Unit> function12 = function1;
                                    if (function12 != null) {
                                        function12.invoke(bitmap);
                                    }
                                    InterfaceC1214770hbk interfaceC1214770hbkLIZ2 = Lighten.LIZ();
                                    if (interfaceC1214770hbkLIZ2 != null) {
                                        interfaceC1214770hbkLIZ2.LJ(bitmap, uri);
                                    }
                                }
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onFailed(Throwable th) {
                                String message;
                                StackTraceElement[] stackTrace;
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("url", descIcon);
                                    if (th != null) {
                                        message = th.getMessage();
                                    } else {
                                        message = null;
                                    }
                                    jSONObject.put(PushMessageHelper.ERROR_MESSAGE, String.valueOf(message));
                                    if (th != null) {
                                        stackTrace = th.getStackTrace();
                                    } else {
                                        stackTrace = null;
                                    }
                                    Result.m1866constructorimpl(jSONObject.put("error_stack", String.valueOf(stackTrace)));
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.videoabstractshortanswer.ShortAnswerDescHelper$loadBitmap$1", "ofai", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                                }
                                C1185030gpm.LIZJ("search_short_answer_desc_icon_failed", jSONObject, null, null);
                            }
                        });
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.CharSequence r27, java.lang.CharSequence r28, java.lang.String r29, java.util.List r30, com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView r31, android.text.SpannableStringBuilder r32, int r33) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.videoabstractshortanswer.ShortAnswerDescHelper.LIZ(java.lang.CharSequence, java.lang.CharSequence, java.lang.String, java.util.List, com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView, android.text.SpannableStringBuilder, int):void");
    }

    public static final void LIZIZ(SpannableStringBuilder spannableStringBuilder, MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView, int i, CharSequence charSequence, boolean z, Integer num, boolean z2, CharSequence charSequence2) {
        CharSequence charSequenceLIZJ;
        if (z2) {
            spannableStringBuilder.append('\n');
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder2.append((CharSequence) " ·  ");
        }
        if (charSequence2 != null) {
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append(charSequence2);
            spannableStringBuilder2.append(charSequence);
            TextPaint paint = maxLinesEllipsizeEndTextView.getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
            charSequenceLIZJ = StringsKt__StringsKt.removeRange(LIZJ(spannableStringBuilder2, paint, i, num), length, ((String) charSequence2).length() + length);
        } else {
            spannableStringBuilder2.append(charSequence);
            TextPaint paint2 = maxLinesEllipsizeEndTextView.getPaint();
            Intrinsics.checkNotNullExpressionValue(paint2, "getPaint(...)");
            charSequenceLIZJ = LIZJ(spannableStringBuilder2, paint2, i, num);
        }
        spannableStringBuilder.append(charSequenceLIZJ);
        if (z) {
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            shapeDrawable.getPaint().setColor(maxLinesEllipsizeEndTextView.getCurrentTextColor());
            Rect rect = new Rect();
            rect.top = 0;
            rect.left = 0;
            rect.bottom = (int) C850710XIs.LIZIZ(4);
            rect.right = (int) C850710XIs.LIZIZ(4);
            shapeDrawable.setBounds(rect);
            spannableStringBuilder2.setSpan(new CenterVerticalWithMarginImageSpan(shapeDrawable, 4, 10), 0, 4, 33);
        }
    }

    public static final void LJI(List<VideoAbstractSections> list, MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView, int i, Context context, final int i2, String str, String str2, SpannableStringBuilder spannableStringBuilder) {
        String str3;
        if (str.length() == 0) {
            LIZ("", "", str2, list, maxLinesEllipsizeEndTextView, spannableStringBuilder, i);
            return;
        }
        int length = i2 + str.length();
        TextPaint paint = maxLinesEllipsizeEndTextView.getPaint();
        Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
        int lineEnd = new StaticLayout(spannableStringBuilder, paint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getLineEnd(0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[handleText] maxLineNumber:");
        sb.append(lineEnd);
        sb.append(" start:");
        sb.append(i2);
        sb.append(" end:");
        sb.append(length);
        sb.append(' ');
        C1181120gjT.LIZ("ShortAnswerDescHelper", StringBuilderCache.release(sb));
        if (lineEnd >= length) {
            spannableStringBuilder.setSpan(new StyleSpan(1), i2, length, 17);
            final Drawable drawable = ResourcesCompat.getDrawable(context.getResources(), R.drawable.__res_0x7f085459, context.getTheme());
            if (drawable != null) {
                spannableStringBuilder.setSpan(new ReplacementSpan(drawable, i2) { // from class: X.08eS
                    public final Drawable a;
                    public final int b;

                    {
                        Intrinsics.checkNotNullParameter(drawable, "bg");
                        this.a = drawable;
                        this.b = i2;
                    }

                    @Override // android.text.style.ReplacementSpan
                    public final int getSize(Paint paint2, CharSequence charSequence, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
                        Intrinsics.checkNotNullParameter(paint2, "paint");
                        int iRoundToInt = MathKt__MathJVMKt.roundToInt(paint2.measureText(charSequence, i3, i4));
                        Paint.FontMetricsInt fontMetricsInt2 = paint2.getFontMetricsInt();
                        if (fontMetricsInt != null) {
                            fontMetricsInt.top = fontMetricsInt2.top;
                            fontMetricsInt.ascent = fontMetricsInt2.ascent;
                            fontMetricsInt.descent = fontMetricsInt2.descent;
                            fontMetricsInt.bottom = fontMetricsInt2.descent;
                        }
                        return iRoundToInt;
                    }

                    @Override // android.text.style.ReplacementSpan
                    public final void draw(Canvas canvas, CharSequence charSequence, int i3, int i4, float f, int i5, int i6, int i7, Paint paint2) {
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        Intrinsics.checkNotNullParameter(paint2, "paint");
                        if (charSequence == null) {
                            return;
                        }
                        Intrinsics.checkNotNullExpressionValue(paint2.getFontMetricsInt(), "getFontMetricsInt(...)");
                        float fMeasureText = paint2.measureText(charSequence, this.b, i4);
                        float fDescent = paint2.descent() - paint2.ascent();
                        this.a.setBounds(0, MathKt__MathJVMKt.roundToInt(fDescent / 2), MathKt__MathJVMKt.roundToInt(fMeasureText), MathKt__MathJVMKt.roundToInt(fDescent));
                        canvas.save();
                        canvas.translate(f, r5.descent + C850710XIs.LIZIZ(1));
                        this.a.draw(canvas);
                        canvas.restore();
                        canvas.drawText(charSequence, i3, i4, f, i6, paint2);
                    }
                }, i2, length, 17);
            }
            Drawable drawable2 = ResourcesCompat.getDrawable(context.getResources(), R.drawable.__res_0x7f08545a, context.getTheme());
            if (drawable2 != null) {
                C2190508bM c2190508bM = new C2190508bM(drawable2, 0);
                c2190508bM.getDrawable().setBounds(0, 0, C850710XIs.LIZJ(1), UtilityKotlinExtentionsKt.LIZJ(28));
                spannableStringBuilder.append("I");
                spannableStringBuilder.setSpan(c2190508bM, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 17);
            }
            str3 = null;
        } else {
            spannableStringBuilder.delete(i2, length);
            str3 = str;
        }
        LIZ(str, str3, str2, list, maxLinesEllipsizeEndTextView, spannableStringBuilder, i);
    }
}
