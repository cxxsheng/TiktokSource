package com.ss.android.ugc.aweme.commerce.sdk.assistant.markdown.factory;

import X.C047S;
import X.C2298431Er8;
import X.C2299981Etd;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.markdown.factory.CustomImageSpanFactory;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.RenderProps;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.image.AsyncDrawable;
import io.noties.markwon.image.AsyncDrawableSpan;
import io.noties.markwon.image.ImageProps;
import io.noties.markwon.image.ImageSize;
import io.noties.markwon.image.ImageSpanFactory;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS173S1100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class CustomImageSpanFactory extends ImageSpanFactory {
    public static final float LIZIZ = C047S.LIZ(16);
    public static final int LIZJ = C047S.LIZ(4);
    public static final int LIZLLL = C047S.LIZ(1);
    public final C2298431Er8 LIZ;

    public CustomImageSpanFactory(C2298431Er8 c2298431Er8) {
        this.LIZ = c2298431Er8;
    }

    @Override // io.noties.markwon.image.ImageSpanFactory, io.noties.markwon.SpanFactory
    public final Object getSpans(MarkwonConfiguration configuration, RenderProps props) {
        final AsyncDrawable asyncDrawable;
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(props, "props");
        String strRequire = ImageProps.DESTINATION.require(props);
        Intrinsics.checkNotNullExpressionValue(strRequire, "require(...)");
        String str = strRequire;
        ImageSize imageSize = ImageProps.IMAGE_SIZE.get(props);
        Boolean boolRequire = C2299981Etd.LIZ.require(props);
        Intrinsics.checkNotNullExpressionValue(boolRequire, "require(...)");
        final boolean zBooleanValue = boolRequire.booleanValue();
        Boolean boolRequire2 = C2299981Etd.LIZIZ.require(props);
        Intrinsics.checkNotNullExpressionValue(boolRequire2, "require(...)");
        final boolean zBooleanValue2 = boolRequire2.booleanValue();
        C2298431Er8 c2298431Er8 = this.LIZ;
        if (c2298431Er8 != null) {
            ALambdaS173S1100000_49 aLambdaS173S1100000_49 = new ALambdaS173S1100000_49(str, imageSize, 6);
            Iterator it = ((ArrayList) c2298431Er8.LIZ).iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((Boolean) aLambdaS173S1100000_49.invoke(it.next())).booleanValue()) {
                    if (i >= 0) {
                        asyncDrawable = (AsyncDrawable) ((ArrayList) c2298431Er8.LIZ).remove(i);
                    }
                } else {
                    i++;
                }
            }
            asyncDrawable = null;
        } else {
            asyncDrawable = null;
        }
        if (asyncDrawable != null) {
            final MarkwonTheme markwonThemeTheme = configuration.theme();
            Intrinsics.checkNotNullExpressionValue(markwonThemeTheme, "theme(...)");
            Boolean bool = ImageProps.REPLACEMENT_TEXT_IS_LINK.get(props, Boolean.FALSE);
            Intrinsics.checkNotNullExpressionValue(bool, "get(...)");
            final boolean zBooleanValue3 = bool.booleanValue();
            return new AsyncDrawableSpan(zBooleanValue, zBooleanValue2, markwonThemeTheme, asyncDrawable, zBooleanValue3) { // from class: X.1CVh
                public final boolean d;
                public final boolean e;
                public final int f;
                public int g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(markwonThemeTheme, asyncDrawable, 2, zBooleanValue3);
                    Intrinsics.checkNotNullParameter(markwonThemeTheme, "theme");
                    Intrinsics.checkNotNullParameter(asyncDrawable, "drawable");
                    this.d = zBooleanValue;
                    this.e = zBooleanValue2;
                    this.f = 2;
                }

                @Override // io.noties.markwon.image.AsyncDrawableSpan, android.text.style.ReplacementSpan
                public final int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
                    int i4;
                    Intrinsics.checkNotNullParameter(paint, "paint");
                    int size = super.getSize(paint, charSequence, i2, i3, fontMetricsInt);
                    int i5 = 0;
                    this.g = 0;
                    if (size != 0 && this.f == 2) {
                        if (this.d) {
                            i4 = CustomImageSpanFactory.LIZJ;
                        } else {
                            i4 = 0;
                        }
                        this.g = i4;
                        if (this.e) {
                            i5 = CustomImageSpanFactory.LIZJ;
                        }
                        return size + i4 + i5;
                    }
                    return size;
                }

                @Override // io.noties.markwon.image.AsyncDrawableSpan, android.text.style.ReplacementSpan
                public final void draw(Canvas canvas, CharSequence charSequence, int i2, int i3, float f, int i4, int i5, int i6, Paint paint) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    Intrinsics.checkNotNullParameter(paint, "paint");
                    if (this.f == 2) {
                        super.draw(canvas, charSequence, i2, i3, f + this.g, i4, i5, i6 - CustomImageSpanFactory.LIZLLL, paint);
                    } else {
                        super.draw(canvas, charSequence, i2, i3, f, i4, i5, i6, paint);
                    }
                }
            };
        }
        final MarkwonTheme markwonThemeTheme2 = configuration.theme();
        Intrinsics.checkNotNullExpressionValue(markwonThemeTheme2, "theme(...)");
        final AsyncDrawable asyncDrawable2 = new AsyncDrawable(ImageProps.DESTINATION.require(props), configuration.LIZ, configuration.LJ, new ImageSize(null, new ImageSize.Dimension(LIZIZ, "px")));
        Boolean bool2 = ImageProps.REPLACEMENT_TEXT_IS_LINK.get(props, Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(bool2, "get(...)");
        final boolean zBooleanValue4 = bool2.booleanValue();
        return new AsyncDrawableSpan(zBooleanValue, zBooleanValue2, markwonThemeTheme2, asyncDrawable2, zBooleanValue4) { // from class: X.1CVh
            public final boolean d;
            public final boolean e;
            public final int f;
            public int g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(markwonThemeTheme2, asyncDrawable2, 2, zBooleanValue4);
                Intrinsics.checkNotNullParameter(markwonThemeTheme2, "theme");
                Intrinsics.checkNotNullParameter(asyncDrawable2, "drawable");
                this.d = zBooleanValue;
                this.e = zBooleanValue2;
                this.f = 2;
            }

            @Override // io.noties.markwon.image.AsyncDrawableSpan, android.text.style.ReplacementSpan
            public final int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
                int i4;
                Intrinsics.checkNotNullParameter(paint, "paint");
                int size = super.getSize(paint, charSequence, i2, i3, fontMetricsInt);
                int i5 = 0;
                this.g = 0;
                if (size != 0 && this.f == 2) {
                    if (this.d) {
                        i4 = CustomImageSpanFactory.LIZJ;
                    } else {
                        i4 = 0;
                    }
                    this.g = i4;
                    if (this.e) {
                        i5 = CustomImageSpanFactory.LIZJ;
                    }
                    return size + i4 + i5;
                }
                return size;
            }

            @Override // io.noties.markwon.image.AsyncDrawableSpan, android.text.style.ReplacementSpan
            public final void draw(Canvas canvas, CharSequence charSequence, int i2, int i3, float f, int i4, int i5, int i6, Paint paint) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                Intrinsics.checkNotNullParameter(paint, "paint");
                if (this.f == 2) {
                    super.draw(canvas, charSequence, i2, i3, f + this.g, i4, i5, i6 - CustomImageSpanFactory.LIZLLL, paint);
                } else {
                    super.draw(canvas, charSequence, i2, i3, f, i4, i5, i6, paint);
                }
            }
        };
    }
}
