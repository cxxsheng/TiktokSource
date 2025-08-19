package com.ss.android.ugc.aweme.search.ai.commonbiz.markdown;

import X.AbstractC2328601Fyh;
import X.C0Z8X;
import X.C1919870zx0;
import X.C1CRM;
import X.C1CRN;
import X.C1CRO;
import X.C2298201Eql;
import X.C2299811EtM;
import X.C2328431FyQ;
import X.C331601Ah;
import X.C850710XIs;
import X.C862050Xl2;
import X.InterfaceC2298191Eqk;
import X.InterfaceC2298331Eqy;
import X.InterfaceC2299881EtT;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.larus.business.markdown.api.model.BlockQuoteConfig;
import com.larus.business.markdown.api.model.CodeBlockConfig;
import com.larus.business.markdown.api.model.CustomMarkDownInfo;
import com.larus.business.markdown.api.model.ListConfig;
import com.larus.business.markdown.api.model.ListStyle;
import com.larus.business.markdown.api.model.OrderedSymbol;
import com.larus.business.markdown.api.model.TableConfig;
import com.larus.business.markdown.api.model.ThematicBreakConfig;
import com.larus.business.markdown.api.model.TitleStyle;
import com.larus.business.markdown.api.model.UnorderedSymbol;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.noties.markwon.core.spans.ListMarginInfo;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.ALambdaS985S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.commonmark.ext.gfm.tables.TableBlock;
import org.commonmark.node.BlockQuote;
import org.commonmark.node.Document;
import org.commonmark.node.FencedCodeBlock;
import org.commonmark.node.Heading;
import org.commonmark.node.HtmlInline;
import org.commonmark.node.Node;
import org.commonmark.node.Paragraph;
import org.commonmark.node.ThematicBreak;

/* loaded from: classes46.dex */
public abstract class BaseMarkdownStyleConfig implements InterfaceC2299881EtT {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(118));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(604));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, CameraPositionSearchWaitTime.DEFAULT));
    public C2299811EtM LIZLLL;
    public CustomMarkDownInfo LJ;

    public abstract int LJII(Resources resources);

    public float LJIILIIL() {
        return 1.24f;
    }

    public int LJFF() {
        return C850710XIs.LIZJ(18);
    }

    public int LJI() {
        return C850710XIs.LIZJ(16);
    }

    public int LJIIIZ() {
        return C850710XIs.LIZJ(6);
    }

    public int LJIIJ() {
        return C850710XIs.LIZJ(18);
    }

    public boolean LJIILJJIL() {
        boolean z = C331601Ah.LIZ;
        return C331601Ah.LIZ;
    }

    @Override // X.InterfaceC2299881EtT
    public final InterfaceC2298331Eqy LIZJ() {
        return (InterfaceC2298331Eqy) this.LIZ.getValue();
    }

    public float LJIIL() {
        return C862050Xl2.LIZ(C850710XIs.LIZIZ(14));
    }

    public int LJIIIIZZ(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        return resources.getDimensionPixelSize(R.dimen.__res_0x7f0709e9) * 2;
    }

    @Override // X.InterfaceC2299881EtT
    @Deprecated(message = "use CustomMarkDownInfo.tableConfig.tableWidth instead")
    public final int LIZIZ(Context context) {
        Integer tableWidth;
        Intrinsics.checkNotNullParameter(context, "context");
        TableConfig tableConfig = LIZ(context).LJJ;
        if (tableConfig != null && (tableWidth = tableConfig.getTableWidth()) != null) {
            return tableWidth.intValue();
        }
        return 0;
    }

    public C2299811EtM LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C2299811EtM c2299811EtM = this.LIZLLL;
        if (c2299811EtM == null) {
            float fLIZ = C862050Xl2.LIZ(C850710XIs.LIZIZ(16));
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary);
            Resources resources = context.getResources();
            Intrinsics.checkNotNull(resources);
            int iLJII = LJII(resources);
            int iMax = Math.max((resources.getDisplayMetrics().widthPixels - iLJII) - LJIIIIZZ(resources), 0);
            c2299811EtM = new C2299811EtM(Float.valueOf(fLIZ), Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), new C1919870zx0(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061819), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06180e)), iMax, new ALambdaS985S0100000_49(this, 14));
            this.LIZLLL = c2299811EtM;
        }
        c2299811EtM.LIZIZ = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
        return c2299811EtM;
    }

    @Override // X.InterfaceC2299881EtT
    public final CustomMarkDownInfo LIZ(Context context) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        ListMarginInfo listMarginInfo;
        ListStyle listStyle;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        Intrinsics.checkNotNullParameter(context, "context");
        CustomMarkDownInfo customMarkDownInfo = this.LJ;
        if (customMarkDownInfo == null) {
            int iLIZJ = C850710XIs.LIZJ(12);
            int iLIZJ2 = C850710XIs.LIZJ(2);
            if (LJIILJJIL()) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061802);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06181d);
            }
            BlockQuoteConfig blockQuoteConfig = new BlockQuoteConfig(Integer.valueOf(iLIZJ2), Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), Integer.valueOf(C850710XIs.LIZJ(2)), Integer.valueOf(iLIZJ));
            Resources resources = context.getResources();
            Intrinsics.checkNotNull(resources);
            int iLJII = LJII(resources);
            int iMax = Math.max((resources.getDisplayMetrics().widthPixels - iLJII) - LJIIIIZZ(resources), 0);
            float fLJIIL = LJIIL();
            int iLIZ = (int) C850710XIs.LIZ(0.5f);
            if (iLIZ < 2) {
                iLIZ = 2;
            }
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0600f2);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextSecondary);
            int iLIZJ3 = C850710XIs.LIZJ(6);
            int iLIZJ4 = C850710XIs.LIZJ(6);
            int iLIZJ5 = C850710XIs.LIZJ(8);
            int iLIZJ6 = C850710XIs.LIZJ(8);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor25 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06181a);
            TableConfig tableConfig = new TableConfig(false, Float.valueOf(fLJIIL), Integer.valueOf(iLIZ), Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23), Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24), Integer.valueOf(iLIZJ3), Integer.valueOf(iLIZJ4), Integer.valueOf(iMax), null, Integer.valueOf(iLIZJ5), Integer.valueOf(iLIZJ6), "", null, false, false, true, TitleStyle.LARGE, Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor25), null);
            if (LJIILJJIL()) {
                listMarginInfo = new ListMarginInfo(C850710XIs.LIZJ(5), C850710XIs.LIZJ(-1), C850710XIs.LIZJ(16));
            } else {
                listMarginInfo = new ListMarginInfo(C850710XIs.LIZJ(6), C850710XIs.LIZJ(-5), C850710XIs.LIZJ(16));
            }
            if (LJIILJJIL()) {
                listStyle = new ListStyle(new InterfaceC2298191Eqk() { // from class: X.1Eqn
                    @Override // X.InterfaceC2298191Eqk
                    public final OrderedSymbol LIZ() {
                        return OrderedSymbol.DECIMAL;
                    }

                    @Override // X.InterfaceC2298191Eqk
                    public final UnorderedSymbol LIZIZ(int i) {
                        if (i != 0) {
                            if (i != 1) {
                                return UnorderedSymbol.CIRCLE;
                            }
                            return UnorderedSymbol.DISC;
                        }
                        return UnorderedSymbol.DISC;
                    }
                }, false);
            } else {
                listStyle = new ListStyle(new C2298201Eql(), false);
            }
            if (LJIILJJIL()) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061803);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06181d);
            }
            ListConfig listConfig = new ListConfig(Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22), 1);
            int iLIZJ7 = C850710XIs.LIZJ(6);
            boolean zLIZ = C0Z8X.LIZ(null);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor26 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0617ef);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor27 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06001d);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor28 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0600f2);
            int iLIZ2 = (int) C850710XIs.LIZ(0.5f);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor29 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor210 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary);
            CodeBlockConfig codeBlockConfig = new CodeBlockConfig(Integer.valueOf(iLIZJ7), null, 0, true, "", true, TitleStyle.NORMAL, false, Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor27), Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor26), Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor210), null, false, false, null, zLIZ, Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor29), Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor28), Integer.valueOf(iLIZ2), false);
            ThematicBreakConfig thematicBreakConfig = new ThematicBreakConfig(Integer.valueOf((int) C850710XIs.LIZ(0.5f)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06181b)));
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor211 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061801);
            List list = (List) this.LIZIZ.getValue();
            List list2 = (List) this.LIZJ.getValue();
            int iLJIIIZ = LJIIIZ();
            Integer numValueOf = Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor211);
            Integer numValueOf2 = Integer.valueOf(iLJIIIZ);
            ALambdaS933S0100000_49 aLambdaS933S0100000_49 = new ALambdaS933S0100000_49(this, 227);
            Boolean bool = Boolean.TRUE;
            CustomMarkDownInfo customMarkDownInfo2 = new CustomMarkDownInfo(0, null, list, null, false, false, numValueOf, 0.0f, 0, 0, 0, null, 0.0f, null, 0, 0, null, null, numValueOf2, aLambdaS933S0100000_49, blockQuoteConfig, thematicBreakConfig, codeBlockConfig, tableConfig, listMarginInfo, list2, listConfig, null, listStyle, null, bool, bool, 671340475, null);
            this.LJ = customMarkDownInfo2;
            return customMarkDownInfo2;
        }
        return customMarkDownInfo;
    }

    public int LJIIJJI(Node node, Node node2) {
        HtmlInline htmlInline;
        HtmlInline htmlInline2;
        int i;
        int i2;
        if (node == null || node2 == null) {
            return 0;
        }
        if (node instanceof Document) {
            node = node.lastChild;
        }
        if (node2 instanceof Document) {
            node2 = node2.firstChild;
        }
        if (node instanceof ThematicBreak) {
            return 0;
        }
        while (node2 instanceof ThematicBreak) {
            node2 = node2.LIZIZ;
            if (node2 == null) {
                return 0;
            }
        }
        if (LJIILJJIL()) {
            if (node instanceof C2328431FyQ) {
                return C850710XIs.LIZJ(12);
            }
            boolean z = node2 instanceof Heading;
            if (z && ((i2 = ((Heading) node2).LIZLLL) == 1 || i2 == 2 || i2 == 3)) {
                return C850710XIs.LIZJ(24);
            }
            if (z && ((i = ((Heading) node2).LIZLLL) == 4 || i == 5)) {
                return C850710XIs.LIZJ(16);
            }
            if (!(node2 instanceof TableBlock) && !(node2 instanceof FencedCodeBlock)) {
                if (node2 == null) {
                    return 0;
                }
                if (node2 instanceof AbstractC2328601Fyh) {
                    if (!(node2.LIZ instanceof Document)) {
                        return 0;
                    }
                } else if (!(node2 instanceof BlockQuote)) {
                    if (node instanceof Heading) {
                        return C850710XIs.LIZJ(12);
                    }
                    if (!(node instanceof TableBlock) && !(node instanceof FencedCodeBlock)) {
                        if (node == null) {
                            return 0;
                        }
                        if (!(node instanceof BlockQuote) && !(node instanceof AbstractC2328601Fyh)) {
                            if (node instanceof Paragraph) {
                                Node node3 = node.firstChild;
                                if ((node3 instanceof HtmlInline) && (htmlInline2 = (HtmlInline) node3) != null) {
                                    String str = htmlInline2.LIZLLL;
                                    Intrinsics.checkNotNullExpressionValue(str, "getLiteral(...)");
                                    if (StringsKt__StringsJVMKt.startsWith$default(str, "<data-inline", false, 2, null)) {
                                        Node node4 = htmlInline2.LIZIZ;
                                        if ((node4 instanceof HtmlInline) && node4.LIZIZ == null) {
                                            return C850710XIs.LIZJ(8);
                                        }
                                    }
                                }
                            }
                            return C850710XIs.LIZJ(8);
                        }
                        return C850710XIs.LIZJ(8);
                    }
                    return C850710XIs.LIZJ(16);
                }
                if (node instanceof Heading) {
                    return C850710XIs.LIZJ(12);
                }
                if (!(node instanceof TableBlock) && !(node instanceof FencedCodeBlock)) {
                    if (node == null) {
                        return C850710XIs.LIZJ(0);
                    }
                    return C850710XIs.LIZJ(8);
                }
                return C850710XIs.LIZJ(16);
            }
            if (node instanceof Heading) {
                return C850710XIs.LIZJ(18);
            }
            return C850710XIs.LIZJ(16);
        }
        if (node instanceof C2328431FyQ) {
            return C850710XIs.LIZJ(12);
        }
        if (node instanceof Heading) {
            return C850710XIs.LIZJ(4);
        }
        if (node2 instanceof AbstractC2328601Fyh) {
            if (!(node2.LIZ instanceof Document)) {
                return 0;
            }
        } else if (!(node2 instanceof TableBlock) && !(node2 instanceof FencedCodeBlock)) {
            if (node instanceof Paragraph) {
                Node node5 = node.firstChild;
                if ((node5 instanceof HtmlInline) && (htmlInline = (HtmlInline) node5) != null) {
                    String str2 = htmlInline.LIZLLL;
                    Intrinsics.checkNotNullExpressionValue(str2, "getLiteral(...)");
                    if (StringsKt__StringsJVMKt.startsWith$default(str2, "<data-inline", false, 2, null)) {
                        Node node6 = htmlInline.LIZIZ;
                        if ((node6 instanceof HtmlInline) && node6.LIZIZ == null) {
                            return C850710XIs.LIZJ(8);
                        }
                    }
                }
            }
            return C850710XIs.LIZJ(20);
        }
        return C850710XIs.LIZJ(8);
    }

    @Override // X.InterfaceC2299881EtT
    public final C1CRM LIZLLL(Context context, Node currentNode, Node node, C2299811EtM c2299811EtM) {
        int iLJIIJJI;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentNode, "currentNode");
        if (c2299811EtM == null) {
            c2299811EtM = LJ(context);
        }
        final C1CRM c1crm = new C1CRM(context, null, 0);
        c1crm.LJIJJ(new C1CRN() { // from class: X.1CSV
            public final boolean LIZ = true;
            public final boolean LIZIZ = false;

            @Override // X.C1CRN
            public final void LJLJJL() {
            }

            @Override // X.C1CRN
            public final void onAttachedToWindow() {
            }

            @Override // X.C1CRN
            public final void LIZJ(InterfaceC1207930hQi textView, SpannableStringBuilder text) {
                Intrinsics.checkNotNullParameter(textView, "textView");
                Intrinsics.checkNotNullParameter(text, "text");
            }

            @Override // X.C1CRN
            public final void LIZ(InterfaceC1207930hQi textView, CharSequence text, Canvas canvas, Layout layout) {
                Intrinsics.checkNotNullParameter(textView, "textView");
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                if (this.LIZ && (text instanceof Spanned) && layout != null) {
                    Spanned spanned = (Spanned) text;
                    LIZLLL(textView, spanned, layout, canvas, (C1CSW[]) spanned.getSpans(0, text.length(), C1CSY.class));
                }
            }

            @Override // X.C1CRN
            public final void LIZIZ(InterfaceC1207930hQi textView, CharSequence text, Canvas canvas, Layout layout) {
                Intrinsics.checkNotNullParameter(textView, "textView");
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                if (this.LIZIZ && (text instanceof Spanned) && layout != null) {
                    Spanned spanned = (Spanned) text;
                    LIZLLL(textView, spanned, layout, canvas, (C1CSW[]) spanned.getSpans(0, text.length(), C1CSX.class));
                }
            }

            public static void LIZLLL(InterfaceC1207930hQi interfaceC1207930hQi, Spanned spanned, Layout layout, Canvas canvas, C1CSW[] c1cswArr) {
                float primaryHorizontal;
                float lineMax;
                int lineCount = layout.getLineCount();
                TextView textViewAsTextView = interfaceC1207930hQi.asTextView();
                if (c1cswArr != null) {
                    for (C1CSW c1csw : c1cswArr) {
                        Intrinsics.checkNotNull(c1cswArr);
                        int spanStart = spanned.getSpanStart(c1csw);
                        int spanEnd = spanned.getSpanEnd(c1csw);
                        int lineForOffset = layout.getLineForOffset(spanStart);
                        int lineForOffset2 = layout.getLineForOffset(spanEnd);
                        float primaryHorizontal2 = layout.getPrimaryHorizontal(spanStart);
                        float primaryHorizontal3 = layout.getPrimaryHorizontal(spanEnd);
                        for (int i = 0; i < lineCount; i++) {
                            if (i >= lineForOffset && i <= lineForOffset2) {
                                float paddingLeft = textViewAsTextView.getPaddingLeft();
                                if (i == lineForOffset) {
                                    primaryHorizontal = primaryHorizontal2;
                                } else {
                                    primaryHorizontal = layout.getPrimaryHorizontal(layout.getLineStart(i));
                                }
                                float f = paddingLeft + primaryHorizontal;
                                float paddingLeft2 = textViewAsTextView.getPaddingLeft();
                                if (i == lineForOffset2) {
                                    lineMax = primaryHorizontal3;
                                } else {
                                    lineMax = layout.getLineMax(i);
                                }
                                c1csw.LIZ(textViewAsTextView, canvas, f, paddingLeft2 + lineMax, i, layout);
                            }
                        }
                    }
                }
            }
        });
        c1crm.LJIJJ(new C1CRN() { // from class: X.1CSU
            public final boolean LIZ = false;
            public final Integer LIZIZ = null;
            public final Paint LIZJ = new Paint();

            @Override // X.C1CRN
            public final void LJLJJL() {
            }

            @Override // X.C1CRN
            public final void onAttachedToWindow() {
            }

            @Override // X.C1CRN
            public final void LIZJ(InterfaceC1207930hQi textView, SpannableStringBuilder text) {
                Intrinsics.checkNotNullParameter(textView, "textView");
                Intrinsics.checkNotNullParameter(text, "text");
            }

            @Override // X.C1CRN
            public final void LIZ(InterfaceC1207930hQi textView, CharSequence text, Canvas canvas, Layout layout) {
                Intrinsics.checkNotNullParameter(textView, "textView");
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(canvas, "canvas");
            }

            /* JADX WARN: Removed duplicated region for block: B:67:0x01f8  */
            @Override // X.C1CRN
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(X.InterfaceC1207930hQi r29, java.lang.CharSequence r30, android.graphics.Canvas r31, android.text.Layout r32) {
                /*
                    Method dump skipped, instructions count: 511
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1CSU.LIZIZ(X.0hQi, java.lang.CharSequence, android.graphics.Canvas, android.text.Layout):void");
            }
        });
        final C1919870zx0 c1919870zx0 = c2299811EtM.LIZJ;
        c1crm.LJIJJ(new C1CRO(c1crm, c1919870zx0) { // from class: X.1CTR
            public final TextView LIZ;
            public final C1919870zx0 LIZIZ;
            public C1ESU LIZJ;

            @Override // X.C1CRO
            public final C1ESU getTextSelector() {
                return this.LIZJ;
            }

            @Override // X.C1CRN
            public final void LJLJJL() {
                C1ESU c1esu = this.LIZJ;
                if (c1esu != null) {
                    c1esu.LJIJI();
                }
                this.LIZJ = null;
            }

            @Override // X.C1CRO
            public final Integer getSelectedColor() {
                C1919870zx0 c1919870zx02 = this.LIZIZ;
                if (c1919870zx02 != null) {
                    return Integer.valueOf(c1919870zx02.LIZ);
                }
                return null;
            }

            @Override // X.C1CRN
            public final void onAttachedToWindow() {
                this.LIZJ = new C1ESU(this.LIZ, this.LIZIZ);
            }

            {
                Intrinsics.checkNotNullParameter(c1crm, "textView");
                this.LIZ = c1crm;
                this.LIZIZ = c1919870zx0;
            }

            @Override // X.C1CRN
            public final void LIZJ(InterfaceC1207930hQi textView, SpannableStringBuilder text) {
                int iMax;
                int iMin;
                Intrinsics.checkNotNullParameter(textView, "textView");
                Intrinsics.checkNotNullParameter(text, "text");
                C1ESU c1esu = this.LIZJ;
                if (c1esu != null && (iMin = (int) Math.min(c1esu.LJIILIIL, text.length())) > (iMax = (int) Math.max(c1esu.LJIIL, 0.0d))) {
                    text.setSpan(c1esu.LJIILL.getValue(), iMax, iMin, 17);
                }
            }

            @Override // X.C1CRN
            public final void LIZ(InterfaceC1207930hQi textView, CharSequence text, Canvas canvas, Layout layout) {
                Intrinsics.checkNotNullParameter(textView, "textView");
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(canvas, "canvas");
            }

            @Override // X.C1CRN
            public final void LIZIZ(InterfaceC1207930hQi textView, CharSequence text, Canvas canvas, Layout layout) {
                Intrinsics.checkNotNullParameter(textView, "textView");
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(canvas, "canvas");
            }
        });
        c1crm.setMarkdownWidth(c2299811EtM.LIZLLL);
        Intrinsics.checkNotNull(c1crm, "null cannot be cast to non-null type android.widget.TextView");
        Integer num = c2299811EtM.LIZIZ;
        if (num != null) {
            c1crm.setTextColor(num.intValue());
        }
        Float f = c2299811EtM.LIZ;
        if (f != null) {
            c1crm.setTextSize(0, f.floatValue());
        }
        Function2<Node, Node, Integer> function2 = c2299811EtM.LJ;
        if (function2 != null) {
            iLJIIJJI = function2.invoke(node, currentNode).intValue();
        } else {
            iLJIIJJI = LJIIJJI(node, currentNode);
        }
        c1crm.setPaddingRelative(c1crm.getPaddingStart(), iLJIIJJI, c1crm.getPaddingEnd(), c1crm.getPaddingBottom());
        return c1crm;
    }
}
