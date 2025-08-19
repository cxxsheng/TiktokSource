package com.ss.android.ugc.aweme.search.ai.commonbiz.markdown;

import X.AbstractC2328601Fyh;
import X.C013L;
import X.C1919870zx0;
import X.C2299811EtM;
import X.C2328431FyQ;
import X.C850710XIs;
import X.C862050Xl2;
import android.content.Context;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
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
public class AiGeneralMarkdownStyleConfig extends BaseMarkdownStyleConfig {
    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.BaseMarkdownStyleConfig
    public int LJII(Resources resources) {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.BaseMarkdownStyleConfig
    public final int LJFF() {
        return C850710XIs.LIZJ(17);
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.BaseMarkdownStyleConfig
    public final int LJI() {
        return C850710XIs.LIZJ(15);
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.BaseMarkdownStyleConfig
    public final int LJIIJ() {
        return C850710XIs.LIZJ(17);
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.BaseMarkdownStyleConfig
    public final boolean LJIILJJIL() {
        boolean z = C013L.LIZ;
        return C013L.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.BaseMarkdownStyleConfig
    public final float LJIIL() {
        return C862050Xl2.LIZ(C850710XIs.LIZIZ(14));
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.BaseMarkdownStyleConfig
    public final float LJIILIIL() {
        if (C013L.LIZ) {
            return 1.21f;
        }
        return 1.3f;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.BaseMarkdownStyleConfig
    public final int LJIIIZ() {
        if (C013L.LIZ) {
            return C850710XIs.LIZJ(8);
        }
        return C850710XIs.LIZJ(4);
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.BaseMarkdownStyleConfig
    public final int LJIIIIZZ(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        return resources.getDimensionPixelSize(R.dimen.__res_0x7f0709e9) * 2;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.BaseMarkdownStyleConfig
    public final C2299811EtM LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C2299811EtM c2299811EtM = this.LIZLLL;
        if (c2299811EtM == null) {
            float fLIZ = C862050Xl2.LIZ(C850710XIs.LIZIZ(15));
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary);
            Resources resources = context.getResources();
            Intrinsics.checkNotNull(resources);
            int iLJII = LJII(resources);
            int iMax = Math.max((resources.getDisplayMetrics().widthPixels - iLJII) - LJIIIIZZ(resources), 0);
            C2299811EtM c2299811EtM2 = new C2299811EtM(Float.valueOf(fLIZ), Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), new C1919870zx0(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061819), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06180e)), iMax, new ALambdaS985S0100000_49(this, 13));
            this.LIZLLL = c2299811EtM2;
            return c2299811EtM2;
        }
        return c2299811EtM;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.BaseMarkdownStyleConfig
    public final int LJIIJJI(Node node, Node node2) {
        HtmlInline htmlInline;
        HtmlInline htmlInline2;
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
        if (C013L.LIZ) {
            if (node instanceof C2328431FyQ) {
                return C850710XIs.LIZJ(12);
            }
            if (node2 instanceof Heading) {
                int i = ((Heading) node2).LIZLLL;
                if (i != 1 && i != 2 && i != 3) {
                    int i2 = ((Heading) node2).LIZLLL;
                    if (i2 == 4 || i2 == 5) {
                        return C850710XIs.LIZJ(12);
                    }
                } else {
                    return C850710XIs.LIZJ(20);
                }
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
                        return C850710XIs.LIZJ(8);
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
                    return C850710XIs.LIZJ(12);
                }
                if (node == null) {
                    return 0;
                }
                if (!(node instanceof TableBlock) && !(node instanceof FencedCodeBlock)) {
                    return C850710XIs.LIZJ(8);
                }
                return C850710XIs.LIZJ(12);
            }
            return C850710XIs.LIZJ(12);
        }
        if (node instanceof C2328431FyQ) {
            return C850710XIs.LIZJ(8);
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
            return C850710XIs.LIZJ(12);
        }
        return C850710XIs.LIZJ(4);
    }
}
