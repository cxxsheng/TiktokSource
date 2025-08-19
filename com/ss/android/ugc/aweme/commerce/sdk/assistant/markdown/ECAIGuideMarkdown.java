package com.ss.android.ugc.aweme.commerce.sdk.assistant.markdown;

import X.C047S;
import X.C2297471Epa;
import X.C2297521Epf;
import X.C2298431Er8;
import X.C2299211EsO;
import X.C2299481Esp;
import X.C2299491Esq;
import X.C2299581Esz;
import X.C2299801EtL;
import X.C2300011Etg;
import X.C2300021Eth;
import X.C2327591Fx4;
import X.C2328221Fy5;
import X.C500470JdC;
import X.InterfaceC498060JYj;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.LineBackgroundSpan;
import android.text.style.MetricAffectingSpan;
import android.text.style.ReplacementSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.markdown.factory.CustomImageSpanFactory;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.MarkwonSpansFactory;
import io.noties.markwon.Prop;
import io.noties.markwon.RenderProps;
import io.noties.markwon.SpanFactory;
import io.noties.markwon.core.CoreProps;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.core.spans.BulletListItemSpan;
import io.noties.markwon.image.AsyncDrawable;
import io.noties.markwon.image.AsyncDrawableScheduler;
import io.noties.markwon.image.AsyncDrawableSpan;
import io.noties.markwon.image.ImageProps;
import io.noties.markwon.image.ImageSize;
import io.noties.markwon.maybe.MaybePlugin;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.commonmark.ext.gfm.tables.TableBlock;
import org.commonmark.ext.gfm.tables.TableBody;
import org.commonmark.ext.gfm.tables.TableCell;
import org.commonmark.ext.gfm.tables.TableHead;
import org.commonmark.ext.gfm.tables.TableRow;
import org.commonmark.node.Heading;
import org.commonmark.node.Image;
import org.commonmark.node.Link;
import org.commonmark.node.ListItem;
import org.commonmark.node.Node;
import org.commonmark.node.OrderedList;
import org.commonmark.node.Paragraph;
import org.commonmark.node.SoftLineBreak;

/* loaded from: classes46.dex */
public final class ECAIGuideMarkdown {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(79));

    public static C2299801EtL LIZ(final InterfaceC498060JYj depend) {
        Intrinsics.checkNotNullParameter(depend, "depend");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        final C2298431Er8 c2298431Er8 = new C2298431Er8();
        C2299491Esq c2299491Esq = new C2299491Esq(applicationContext.getResources().getDisplayMetrics().density);
        C2297471Epa c2297471Epa = new C2297471Epa();
        c2297471Epa.LIZ = c2299491Esq.LIZ(4);
        c2297471Epa.LIZJ = c2299491Esq.LIZ(1);
        c2297471Epa.LIZ = C047S.LIZ(8);
        c2297471Epa.LIZJ = 2;
        c2297471Epa.LIZIZ = -2104858;
        c2297471Epa.LIZLLL = -1;
        c2297471Epa.LJ = -1;
        c2297471Epa.LJFF = 219551779;
        final C2297521Epf c2297521Epf = new C2297521Epf(c2297471Epa, depend.LIZ());
        C2299581Esz c2299581Esz = new C2299581Esz(applicationContext);
        c2299581Esz.LJ = true;
        c2299581Esz.LIZIZ(new C2299211EsO() { // from class: X.1EsR
            @Override // X.C2299211EsO, io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void afterRender(TextView textView, Node node, InterfaceC2299621Et3 visitor) {
                Intrinsics.checkNotNullParameter(node, "node");
                Intrinsics.checkNotNullParameter(visitor, "visitor");
                MarkwonTheme markwonThemeTheme = visitor.LJJIIZI().theme();
                Intrinsics.checkNotNullExpressionValue(markwonThemeTheme, "theme(...)");
                float f = markwonThemeTheme.LJIIIIZZ;
                if (f != 1.0f || markwonThemeTheme.LJIIIZ != 1.0f) {
                    visitor.LJI(0, new C0XJF(f, markwonThemeTheme.LJIIIZ) { // from class: X.0XJE
                        public final float c;
                        public final float d;
                        public final TextPaint e;

                        {
                            super(f, f);
                            this.e = new TextPaint();
                            this.c = f;
                            this.d = f;
                        }

                        @Override // X.C0XJF, android.text.style.LineHeightSpan.WithDensity
                        public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt, TextPaint textPaint) {
                            float f2;
                            if (textPaint == null) {
                                return;
                            }
                            this.e.set(textPaint);
                            Paint.FontMetricsInt fontMetricsInt2 = this.e.getFontMetricsInt();
                            int iMin = fontMetricsInt2.top;
                            int iMin2 = fontMetricsInt2.ascent;
                            int iMax = fontMetricsInt2.descent;
                            int iMax2 = fontMetricsInt2.bottom;
                            if (charSequence instanceof Spanned) {
                                Spanned spanned = (Spanned) charSequence;
                                ReplacementSpan[] replacementSpanArr = (ReplacementSpan[]) spanned.getSpans(i, i2, ReplacementSpan.class);
                                if (replacementSpanArr != null && replacementSpanArr.length > 0) {
                                    return;
                                }
                                MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spanned.getSpans(i, i2, MetricAffectingSpan.class);
                                if (metricAffectingSpanArr != null) {
                                    for (MetricAffectingSpan metricAffectingSpan : metricAffectingSpanArr) {
                                        metricAffectingSpan.updateMeasureState(this.e);
                                        Paint.FontMetricsInt fontMetricsInt3 = this.e.getFontMetricsInt();
                                        iMin = Math.min(fontMetricsInt3.top, iMin);
                                        iMin2 = Math.min(fontMetricsInt3.ascent, iMin2);
                                        iMax = Math.max(fontMetricsInt3.descent, iMax);
                                        iMax2 = Math.max(fontMetricsInt3.bottom, iMax2);
                                    }
                                }
                            }
                            if (iMax - iMin2 <= 0) {
                                return;
                            }
                            if (C0XJF.LIZ(charSequence.subSequence(i, i2))) {
                                f2 = this.c;
                            } else {
                                f2 = this.d;
                            }
                            fontMetricsInt.ascent = Math.round(iMin2 * f2);
                            fontMetricsInt.descent = Math.round(iMax * f2);
                            fontMetricsInt.top = Math.round(iMin * f2);
                            fontMetricsInt.bottom = Math.round(iMax2 * f2);
                        }
                    });
                }
                afterRender(node, visitor);
            }
        });
        c2299581Esz.LIZIZ(new AbstractMarkwonPlugin(c2298431Er8) { // from class: X.1Er6
            public final C2298431Er8 LIZ;

            {
                this.LIZ = c2298431Er8;
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void afterSetText(TextView textView) {
                ((ArrayList) this.LIZ.LIZ).clear();
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void beforeRender(CharSequence charSequence, Node node) {
                AsyncDrawableSpan[] asyncDrawableSpanArrLIZ;
                if (charSequence != null && (asyncDrawableSpanArrLIZ = C2298421Er7.LIZ(charSequence)) != null) {
                    for (AsyncDrawableSpan asyncDrawableSpan : asyncDrawableSpanArrLIZ) {
                        C2298431Er8 c2298431Er82 = this.LIZ;
                        AsyncDrawable drawable = asyncDrawableSpan.getDrawable();
                        Intrinsics.checkExpressionValueIsNotNull(drawable, "it.drawable");
                        ((ArrayList) c2298431Er82.LIZ).add(drawable);
                    }
                }
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void beforeRender(TextView textView, Node node) {
                if (textView != null) {
                    CharSequence text = textView.getText();
                    Intrinsics.checkExpressionValueIsNotNull(text, "textView.text");
                    AsyncDrawableSpan[] asyncDrawableSpanArrLIZ = C2298421Er7.LIZ(text);
                    if (asyncDrawableSpanArrLIZ != null) {
                        for (AsyncDrawableSpan asyncDrawableSpan : asyncDrawableSpanArrLIZ) {
                            C2298431Er8 c2298431Er82 = this.LIZ;
                            AsyncDrawable drawable = asyncDrawableSpan.getDrawable();
                            Intrinsics.checkExpressionValueIsNotNull(drawable, "it.drawable");
                            ((ArrayList) c2298431Er82.LIZ).add(drawable);
                        }
                    }
                }
            }
        });
        C2299481Esp<B> c2299481Esp = C2299481Esp.LIZ;
        C2300011Etg c2300011EtgLIZJ = C2328221Fy5.LIZJ();
        c2299481Esp.LIZ(c2300011EtgLIZJ);
        c2299581Esz.LIZIZ(new C2300021Eth(c2300011EtgLIZJ));
        c2299581Esz.LIZIZ(new AbstractMarkwonPlugin(c2297521Epf) { // from class: X.1Err
            public final C2298891Ers LIZ;

            {
                this.LIZ = new C2298891Ers(c2297521Epf, c2297521Epf.LJI);
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configureParser(C2300031Eti c2300031Eti) {
                c2300031Eti.LIZIZ(Collections.singleton(new C2300081Etn()));
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void afterSetText(final TextView textView) {
                AbstractC2297431EpW[] abstractC2297431EpWArrLIZ = AbstractC2297941EqL.LIZ(textView);
                if (abstractC2297431EpWArrLIZ != null && abstractC2297431EpWArrLIZ.length > 0) {
                    if (textView.getTag(R.id.qiz) == null) {
                        View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: X.1EqM
                            @Override // android.view.View.OnAttachStateChangeListener
                            public final void onViewAttachedToWindow(View view) {
                            }

                            @Override // android.view.View.OnAttachStateChangeListener
                            public final void onViewDetachedFromWindow(View view) {
                                AbstractC2297431EpW[] abstractC2297431EpWArrLIZ2 = AbstractC2297941EqL.LIZ(textView);
                                if (abstractC2297431EpWArrLIZ2 != null && abstractC2297431EpWArrLIZ2.length > 0) {
                                    for (AbstractC2297431EpW abstractC2297431EpW : abstractC2297431EpWArrLIZ2) {
                                        abstractC2297431EpW.a = null;
                                    }
                                }
                                textView.removeOnAttachStateChangeListener(this);
                                textView.setTag(R.id.qiz, null);
                            }
                        };
                        textView.addOnAttachStateChangeListener(onAttachStateChangeListener);
                        textView.setTag(R.id.qiz, onAttachStateChangeListener);
                    }
                    C2298971Es0 c2298971Es0 = new C2298971Es0(textView);
                    for (AbstractC2297431EpW abstractC2297431EpW : abstractC2297431EpWArrLIZ) {
                        abstractC2297431EpW.a = c2298971Es0;
                    }
                }
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configureVisitor(InterfaceC2298631ErS interfaceC2298631ErS) {
                final C2298891Ers c2298891Ers = this.LIZ;
                c2298891Ers.getClass();
                C2299781EtJ c2299781EtJ = (C2299781EtJ) interfaceC2298631ErS;
                c2299781EtJ.LIZ(TableBlock.class, new InterfaceC2299951Eta<TableBlock>() { // from class: X.1Ert
                    @Override // X.InterfaceC2299951Eta
                    public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                        c2298891Ers.LIZLLL = 0;
                        interfaceC2299621Et3.LJJIIZ(node);
                        int length = interfaceC2299621Et3.length();
                        interfaceC2299621Et3.LJIILJJIL(node);
                        interfaceC2299621Et3.LJI(length, new C2299011Es4());
                        interfaceC2299621Et3.LJIL(node);
                        c2298891Ers.LIZLLL = 0;
                    }
                });
                c2299781EtJ.LIZ(TableBody.class, new InterfaceC2299951Eta<TableBody>() { // from class: X.1Erz
                    @Override // X.InterfaceC2299951Eta
                    public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                        interfaceC2299621Et3.LJIILJJIL(node);
                    }
                });
                c2299781EtJ.LIZ(TableRow.class, new InterfaceC2299951Eta<TableRow>() { // from class: X.1Ery
                    @Override // X.InterfaceC2299951Eta
                    public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                        c2298891Ers.LIZ(node, interfaceC2299621Et3);
                    }
                });
                c2299781EtJ.LIZ(TableHead.class, new InterfaceC2299951Eta<TableHead>() { // from class: X.1Erx
                    @Override // X.InterfaceC2299951Eta
                    public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                        c2298891Ers.LIZ(node, interfaceC2299621Et3);
                    }
                });
                c2299781EtJ.LIZ(TableCell.class, new InterfaceC2299951Eta<TableCell>() { // from class: X.1Erq
                    /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
                    @Override // X.InterfaceC2299951Eta
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(org.commonmark.node.Node r7, X.InterfaceC2299621Et3 r8) {
                        /*
                            r6 = this;
                            org.commonmark.ext.gfm.tables.TableCell r7 = (org.commonmark.ext.gfm.tables.TableCell) r7
                            int r5 = r8.length()
                            r8.LJIILJJIL(r7)
                            X.1Ers r1 = r1
                            java.util.List<X.1Epd> r0 = r1.LIZIZ
                            r4 = 2
                            if (r0 != 0) goto L17
                            java.util.ArrayList r0 = new java.util.ArrayList
                            r0.<init>(r4)
                            r1.LIZIZ = r0
                        L17:
                            X.1Ers r0 = r1
                            java.util.List<X.1Epd> r3 = r0.LIZIZ
                            X.1Epd r2 = new X.1Epd
                            org.commonmark.ext.gfm.tables.TableCell$Alignment r0 = r7.LJ
                            if (r0 == 0) goto L2e
                            int[] r1 = X.C2328641Fyl.LIZ
                            int r0 = r0.ordinal()
                            r1 = r1[r0]
                            r0 = 1
                            if (r1 == r0) goto L46
                            if (r1 == r4) goto L2f
                        L2e:
                            r4 = 0
                        L2f:
                            X.1EsB r0 = r8.builder()
                            X.1EsE r0 = r0.LJ(r5)
                            r2.<init>(r4, r0)
                            java.util.ArrayList r3 = (java.util.ArrayList) r3
                            r3.add(r2)
                            X.1Ers r1 = r1
                            boolean r0 = r7.LIZLLL
                            r1.LIZJ = r0
                            return
                        L46:
                            r4 = 1
                            goto L2f
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2298871Erq.LIZ(org.commonmark.node.Node, X.1Et3):void");
                    }
                });
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void beforeRender(TextView textView, Node node) {
                C2298891Ers c2298891Ers = this.LIZ;
                c2298891Ers.LIZIZ = null;
                c2298891Ers.LIZJ = false;
                c2298891Ers.LIZLLL = 0;
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void beforeSetText(TextView textView, Spanned spanned) {
                AbstractC2297431EpW[] abstractC2297431EpWArrLIZ = AbstractC2297941EqL.LIZ(textView);
                if (abstractC2297431EpWArrLIZ != null && abstractC2297431EpWArrLIZ.length > 0) {
                    for (AbstractC2297431EpW abstractC2297431EpW : abstractC2297431EpWArrLIZ) {
                        abstractC2297431EpW.a = null;
                    }
                }
            }
        });
        c2299581Esz.LIZIZ(new C2327591Fx4(depend) { // from class: X.1FwQ
            {
                Intrinsics.checkNotNullParameter(depend, "depend");
                this.LIZIZ.LIZJ.addAll(SetsKt__SetsKt.mutableSetOf("search", "text"));
                this.LIZIZ.LIZIZ.addAll(SetsKt__SetsKt.mutableSetOf(MiPushMessage.KEY_TITLE));
                LIZ(new C2327451Fwq());
                LIZ(new AbstractC2327581Fx3() { // from class: X.1FwO
                    @Override // X.AbstractC2327651FxA
                    public final Collection<String> LIZJ() {
                        return SetsKt__SetsKt.mutableSetOf(MiPushMessage.KEY_TITLE);
                    }

                    @Override // X.AbstractC2327581Fx3
                    public final Object LJ(MarkwonConfiguration configuration, RenderProps renderProps, InterfaceC2327701FxF tag) {
                        Intrinsics.checkNotNullParameter(configuration, "configuration");
                        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        MarkwonTheme markwonThemeTheme = configuration.theme();
                        Intrinsics.checkNotNullExpressionValue(markwonThemeTheme, "theme(...)");
                        return new C2297781Eq5(markwonThemeTheme, 1);
                    }
                });
                LIZ(new AbstractC2327581Fx3(depend) { // from class: X.1FwL
                    public final InterfaceC498060JYj LIZ;

                    @Override // X.AbstractC2327651FxA
                    public final Collection<String> LIZJ() {
                        return SetsKt__SetsKt.mutableSetOf("text");
                    }

                    {
                        Intrinsics.checkNotNullParameter(depend, "depend");
                        this.LIZ = depend;
                    }

                    @Override // X.AbstractC2327581Fx3
                    public final Object LJ(MarkwonConfiguration configuration, RenderProps renderProps, InterfaceC2327701FxF tag) {
                        Integer intOrNull;
                        Boolean boolValueOf;
                        Float floatOrNull;
                        Intrinsics.checkNotNullParameter(configuration, "configuration");
                        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        ArrayList arrayList = new ArrayList();
                        Map<String, String> mapLIZLLL = tag.LIZLLL();
                        Intrinsics.checkNotNullExpressionValue(mapLIZLLL, "attributes(...)");
                        String str = mapLIZLLL.get("font-size");
                        Float floatOrNull2 = null;
                        if (str != null) {
                            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
                        } else {
                            intOrNull = null;
                        }
                        String str2 = mapLIZLLL.get("font-color");
                        String str3 = mapLIZLLL.get("bold");
                        if (str3 != null) {
                            boolValueOf = Boolean.valueOf(Boolean.parseBoolean(str3));
                        } else {
                            boolValueOf = null;
                        }
                        if (intOrNull != null && intOrNull.intValue() > 0) {
                            arrayList.add(new AbsoluteSizeSpan(C047S.LIZ(intOrNull)));
                        }
                        if (str2 != null && str2.length() != 0) {
                            arrayList.add(new ForegroundColorSpan(C2325861FuH.LIZ(str2)));
                        }
                        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                            arrayList.add(new StyleSpan(1));
                        }
                        String str4 = mapLIZLLL.get("ul-height-rate");
                        if (str4 != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str4)) != null) {
                            float fFloatValue = floatOrNull.floatValue();
                            if (fFloatValue > 0.0f && fFloatValue <= 1.0f) {
                                String str5 = mapLIZLLL.get("ul-color");
                                if (str5 == null) {
                                    str5 = "#FFE7E5";
                                }
                                float f = 1 - fFloatValue;
                                String str6 = mapLIZLLL.get("ul-radius");
                                if (str6 != null) {
                                    floatOrNull2 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str6);
                                }
                                arrayList.add(new LineBackgroundSpan(this.LIZ, str5, f, floatOrNull2) { // from class: X.0XJa
                                    public final InterfaceC498060JYj a;
                                    public final String b;
                                    public final float c;
                                    public final Float d;
                                    public final TextPaint e;
                                    public final RectF f;

                                    {
                                        Intrinsics.checkNotNullParameter(depend, "depend");
                                        Intrinsics.checkNotNullParameter(str5, "underlineColor");
                                        this.a = depend;
                                        this.b = str5;
                                        this.c = f;
                                        this.d = floatOrNull2;
                                        this.e = new TextPaint();
                                        this.f = new RectF();
                                    }

                                    @Override // android.text.style.LineBackgroundSpan
                                    public final void drawBackground(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence text, int i6, int i7, int i8) {
                                        Spanned spanned;
                                        float primaryHorizontal;
                                        float primaryHorizontal2;
                                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                                        Intrinsics.checkNotNullParameter(paint, "paint");
                                        Intrinsics.checkNotNullParameter(text, "text");
                                        TextView textView = this.a.getTextView();
                                        if (textView != null && (text instanceof Spanned) && (spanned = (Spanned) text) != null) {
                                            int iMax = Math.max(spanned.getSpanStart(this), i6);
                                            int iMin = Math.min(spanned.getSpanEnd(this), i7);
                                            int i9 = i5 - i3;
                                            if (textView.getLayout().getLineEnd(i8) == iMax) {
                                                primaryHorizontal = textView.getLayout().getLineWidth(i8);
                                            } else {
                                                primaryHorizontal = textView.getLayout().getPrimaryHorizontal(iMax);
                                            }
                                            if (textView.getLayout().getLineEnd(i8) == iMin) {
                                                primaryHorizontal2 = textView.getLayout().getLineWidth(i8);
                                            } else {
                                                primaryHorizontal2 = textView.getLayout().getPrimaryHorizontal(iMin);
                                            }
                                            float f2 = i3 + (i9 * this.c);
                                            float fLIZ = i4 + C047S.LIZ(3);
                                            this.f.set(primaryHorizontal, f2, primaryHorizontal2, fLIZ);
                                            float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(fLIZ - f2, 0.0f) / 2;
                                            Float f3 = this.d;
                                            if (f3 != null) {
                                                fCoerceAtLeast = C047S.LIZ(Float.valueOf(f3.floatValue()));
                                            }
                                            this.e.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.b));
                                            this.e.setStyle(Paint.Style.FILL);
                                            canvas.drawRoundRect(this.f, fCoerceAtLeast, fCoerceAtLeast, this.e);
                                        }
                                    }
                                });
                            }
                        }
                        return arrayList.toArray(new Object[0]);
                    }
                });
            }
        });
        c2299581Esz.LIZIZ(new AbstractMarkwonPlugin() { // from class: X.1Ess
            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configureParser(C2300031Eti builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                super.configureParser(builder);
                builder.LJFF = new InterfaceC2328781Fyz() { // from class: X.1Esu
                    @Override // X.InterfaceC2328781Fyz
                    public final void enable() {
                    }
                };
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configureSpansFactory(MarkwonSpansFactory.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                super.configureSpansFactory(builder);
                builder.setFactory(Heading.class, new C2297891EqG());
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configureVisitor(InterfaceC2298631ErS builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                super.configureVisitor(builder);
                ((C2299781EtJ) builder).LIZ(Paragraph.class, new InterfaceC2299951Eta() { // from class: X.1EsG
                    @Override // X.InterfaceC2299951Eta
                    public final void LIZ(Node paragraph, InterfaceC2299621Et3 visitor) {
                        Intrinsics.checkNotNullParameter(visitor, "visitor");
                        Intrinsics.checkNotNullParameter(paragraph, "paragraph");
                        boolean z = paragraph.LIZ instanceof AbstractC2328601Fyh;
                        if (!z) {
                            visitor.LJJIIZ(paragraph);
                        }
                        int length = visitor.length();
                        visitor.LJIILJJIL(paragraph);
                        visitor.LJJI().LIZJ(CoreProps.LJIIIIZZ, Boolean.valueOf(z));
                        visitor.LJIIZILJ(paragraph, length);
                        if (!z) {
                            visitor.LJIL(paragraph);
                        }
                    }
                });
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configureTheme(C2299521Est builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                builder.LJFF = -15329245;
                builder.LJIIIIZZ = 0.5f;
                builder.LJIIIZ = 1.2f;
                builder.LJIIJJI = C047S.LIZ(4);
                builder.LIZJ = C047S.LIZ(18);
                builder.LIZ = -16496243;
                builder.LJIJI = 0;
                builder.LIZIZ = false;
                builder.LJJ = 739645475;
                builder.LJJI = C047S.LIZ(Float.valueOf(0.5f));
            }
        });
        c2299581Esz.LIZIZ(new AbstractMarkwonPlugin() { // from class: X.1Eri
            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configureSpansFactory(MarkwonSpansFactory.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                builder.setFactory(ListItem.class, new C2298161Eqh() { // from class: X.1Eqg
                    @Override // X.C2298161Eqh, io.noties.markwon.SpanFactory
                    public final Object getSpans(MarkwonConfiguration configuration, RenderProps props) {
                        Intrinsics.checkNotNullParameter(configuration, "configuration");
                        Intrinsics.checkNotNullParameter(props, "props");
                        if (CoreProps.LIZ.require(props) == CoreProps.ListItemType.ORDERED) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(CoreProps.LIZLLL.require(props).intValue());
                            sb.append('.');
                            return new LeadingMarginSpan(configuration.theme(), StringBuilderCache.release(sb)) { // from class: X.1Epq
                                public final MarkwonTheme a;
                                public final String b;
                                public final Paint c = new Paint(1);
                                public int d;

                                @Override // android.text.style.LeadingMarginSpan
                                public final int getLeadingMargin(boolean z) {
                                    return Math.max(this.d, this.a.LIZJ);
                                }

                                {
                                    this.a = markwonTheme;
                                    this.b = str;
                                }

                                @Override // android.text.style.LeadingMarginSpan
                                public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
                                    int i8;
                                    if (z && AbstractC2297511Epe.LIZ(charSequence, this, i6)) {
                                        this.c.set(paint);
                                        MarkwonTheme markwonTheme = this.a;
                                        Paint paint2 = this.c;
                                        int color = markwonTheme.LJFF;
                                        if (color == 0) {
                                            color = paint2.getColor();
                                        }
                                        paint2.setColor(color);
                                        int i9 = markwonTheme.LJIIJ;
                                        if (i9 != 0) {
                                            paint2.setStrokeWidth(i9);
                                        }
                                        this.c.setFakeBoldText(true);
                                        int iMeasureText = (int) (this.c.measureText(this.b) + 0.5f);
                                        int i10 = this.a.LIZJ;
                                        if (iMeasureText > i10) {
                                            this.d = iMeasureText;
                                            i10 = iMeasureText;
                                        } else {
                                            this.d = 0;
                                        }
                                        if (i2 > 0) {
                                            i8 = ((i10 * i2) - iMeasureText) / 2;
                                        } else {
                                            i += i2 * i10;
                                            i8 = i10 - iMeasureText;
                                        }
                                        canvas.drawText(this.b, i + i8, i4, this.c);
                                    }
                                }
                            };
                        }
                        MarkwonTheme markwonThemeTheme = configuration.theme();
                        Intrinsics.checkNotNullExpressionValue(markwonThemeTheme, "theme(...)");
                        Integer numRequire = CoreProps.LIZIZ.require(props);
                        Intrinsics.checkNotNullExpressionValue(numRequire, "require(...)");
                        return new BulletListItemSpan(markwonThemeTheme, numRequire.intValue()) { // from class: X.1Eq3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(markwonThemeTheme, i);
                                Intrinsics.checkNotNullParameter(markwonThemeTheme, "theme");
                                new Paint();
                                new RectF();
                                new Rect();
                            }

                            @Override // io.noties.markwon.core.spans.BulletListItemSpan, android.text.style.LeadingMarginSpan
                            public final void drawLeadingMargin(Canvas c, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
                                Intrinsics.checkNotNullParameter(c, "c");
                                Intrinsics.checkNotNullParameter(layout, "layout");
                                super.drawLeadingMargin(c, paint, i, i2, i3, i4, i5, charSequence, i6, i7, z, layout);
                            }
                        };
                    }
                });
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configureVisitor(InterfaceC2298631ErS builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                ((C2299781EtJ) builder).LIZ(ListItem.class, new InterfaceC2299951Eta() { // from class: X.1EsF
                    @Override // X.InterfaceC2299951Eta
                    public final void LIZ(Node listItem, InterfaceC2299621Et3 visitor) {
                        Intrinsics.checkNotNullParameter(visitor, "visitor");
                        Intrinsics.checkNotNullParameter(listItem, "listItem");
                        int length = visitor.length();
                        visitor.LJIILJJIL(listItem);
                        int i = 0;
                        for (Node node = listItem.LIZ; node != null; node = node.LIZ) {
                            if (node instanceof ListItem) {
                                i++;
                            }
                        }
                        Node parent = listItem.LIZ;
                        Intrinsics.checkNotNullExpressionValue(parent, "parent");
                        if (parent instanceof OrderedList) {
                            OrderedList orderedList = (OrderedList) parent;
                            int startNumber = orderedList.getStartNumber();
                            visitor.LJJI().LIZJ(CoreProps.LIZ, CoreProps.ListItemType.ORDERED);
                            visitor.LJJI().LIZJ(CoreProps.LIZLLL, Integer.valueOf(startNumber));
                            orderedList.setStartNumber(orderedList.getStartNumber() + 1);
                        } else {
                            visitor.LJJI().LIZJ(CoreProps.LIZ, CoreProps.ListItemType.BULLET);
                            visitor.LJJI().LIZJ(CoreProps.LIZIZ, Integer.valueOf(i));
                        }
                        visitor.LJIIZILJ(listItem, length);
                        if (visitor.LJIJI(listItem)) {
                            visitor.LJIJ();
                            if (i == 0 && (listItem.LIZIZ instanceof ListItem)) {
                                visitor.LJIILIIL();
                            }
                        }
                    }
                });
            }
        });
        c2299581Esz.LIZIZ(new C500470JdC(depend.LIZIZ()));
        c2299581Esz.LIZIZ(new AbstractMarkwonPlugin(c2298431Er8) { // from class: X.1Eso
            public final C2298431Er8 LIZ;

            {
                this.LIZ = c2298431Er8;
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void afterSetText(TextView textView) {
                Intrinsics.checkNotNullParameter(textView, "textView");
                super.afterSetText(textView);
                AsyncDrawableScheduler.schedule(textView);
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configureConfiguration(MarkwonConfiguration.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                super.configureConfiguration(builder);
                builder.asyncDrawableLoader(new C1899320zPr());
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configureSpansFactory(MarkwonSpansFactory.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                super.configureSpansFactory(builder);
                builder.setFactory(Image.class, new CustomImageSpanFactory(this.LIZ));
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configureVisitor(InterfaceC2298631ErS builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                super.configureVisitor(builder);
                ((C2299781EtJ) builder).LIZ(Image.class, new InterfaceC2299951Eta<Image>() { // from class: X.1Et7
                    @Override // X.InterfaceC2299951Eta
                    public final void LIZ(Node node, InterfaceC2299621Et3 visitor) {
                        boolean z;
                        Image image = (Image) node;
                        Intrinsics.checkNotNullParameter(visitor, "visitor");
                        Intrinsics.checkNotNullParameter(image, "image");
                        SpanFactory spanFactoryLIZ = ((C2299831EtO) visitor.LJJIIZI().LJFF).LIZ(Image.class);
                        if (spanFactoryLIZ == null) {
                            visitor.LJIILJJIL(image);
                            return;
                        }
                        int length = visitor.length();
                        visitor.LJIILJJIL(image);
                        if (length == visitor.length()) {
                            visitor.builder().LIZ((char) 65532);
                        }
                        MarkwonConfiguration markwonConfigurationLJJIIZI = visitor.LJJIIZI();
                        Intrinsics.checkNotNullExpressionValue(markwonConfigurationLJJIIZI, "configuration(...)");
                        Node parent = image.LIZ;
                        Intrinsics.checkNotNullExpressionValue(parent, "parent");
                        boolean z2 = parent instanceof Link;
                        C1GA6 c1ga6 = markwonConfigurationLJJIIZI.LIZLLL;
                        String str = image.LIZLLL;
                        c1ga6.getClass();
                        Intrinsics.checkNotNullExpressionValue(str, "process(...)");
                        RenderProps renderPropsLJJI = visitor.LJJI();
                        Intrinsics.checkNotNullExpressionValue(renderPropsLJJI, "renderProps(...)");
                        Prop<String> prop = ImageProps.DESTINATION;
                        prop.getClass();
                        renderPropsLJJI.LIZJ(prop, str);
                        Prop<Boolean> prop2 = ImageProps.REPLACEMENT_TEXT_IS_LINK;
                        Boolean boolValueOf = Boolean.valueOf(z2);
                        prop2.getClass();
                        renderPropsLJJI.LIZJ(prop2, boolValueOf);
                        Prop<ImageSize> prop3 = ImageProps.IMAGE_SIZE;
                        prop3.getClass();
                        renderPropsLJJI.LIZJ(prop3, null);
                        Node previous = image.getPrevious();
                        Node node2 = image.LIZIZ;
                        boolean z3 = true;
                        if (previous != null && !(previous instanceof SoftLineBreak)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (node2 == null || (node2 instanceof SoftLineBreak)) {
                            z3 = false;
                        }
                        Prop<Boolean> prop4 = C2299981Etd.LIZ;
                        Boolean boolValueOf2 = Boolean.valueOf(z);
                        prop4.getClass();
                        renderPropsLJJI.LIZJ(prop4, boolValueOf2);
                        Prop<Boolean> prop5 = C2299981Etd.LIZIZ;
                        Boolean boolValueOf3 = Boolean.valueOf(z3);
                        prop5.getClass();
                        renderPropsLJJI.LIZJ(prop5, boolValueOf3);
                        visitor.LJI(length, spanFactoryLIZ.getSpans(markwonConfigurationLJJIIZI, renderPropsLJJI));
                    }
                });
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void beforeSetText(TextView textView, Spanned markdown) {
                Intrinsics.checkNotNullParameter(textView, "textView");
                Intrinsics.checkNotNullParameter(markdown, "markdown");
                super.beforeSetText(textView, markdown);
                AsyncDrawableScheduler.unschedule(textView);
            }
        });
        c2299581Esz.LIZIZ(new AbstractMarkwonPlugin() { // from class: X.1Esn
            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configureVisitor(InterfaceC2298631ErS interfaceC2298631ErS) {
                ((C2299781EtJ) interfaceC2298631ErS).LIZ(SoftLineBreak.class, new InterfaceC2299951Eta<SoftLineBreak>() { // from class: X.1Esl
                    @Override // X.InterfaceC2299951Eta
                    public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                        Node node2 = node.LIZ;
                        interfaceC2299621Et3.LJIJ();
                        if (node2 instanceof Paragraph) {
                            interfaceC2299621Et3.LJIILIIL();
                        }
                    }
                });
            }
        });
        c2299581Esz.LIZIZ(new MaybePlugin(0));
        C2299801EtL c2299801EtLLIZ = c2299581Esz.LIZ();
        Intrinsics.checkNotNullExpressionValue(c2299801EtLLIZ, "build(...)");
        return c2299801EtLLIZ;
    }
}
