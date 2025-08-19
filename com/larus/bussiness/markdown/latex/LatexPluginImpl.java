package com.larus.bussiness.markdown.latex;

import X.C2298611ErQ;
import X.C2298621ErR;
import X.C2298691ErY;
import X.C2298701ErZ;
import X.C2298721Erb;
import X.C2298731Erc;
import X.C2328591Fyg;
import X.InterfaceC2220391BoY;
import X.InterfaceC2299871EtS;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.larus.business.markdown.api.depend.IMarkdownLogger;
import com.larus.business.markdown.api.depend.IMarkdownLoggerKt;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.ext.onetex.LaTexHelper;
import io.noties.markwon.ext.onetex.ReusableLatexMathPlugin2;
import io.noties.markwon.onetex.LatexMathNode;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.commonmark.node.Node;

/* loaded from: classes46.dex */
public final class LatexPluginImpl implements InterfaceC2299871EtS {
    public static final C2298731Erc Companion = new Object() { // from class: X.1Erc
    };

    @Override // X.InterfaceC2299871EtS
    public Map<Class<? extends Node>, String> getNodeReportMap() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to(C2328591Fyg.class, "math_block"), TuplesKt.to(LatexMathNode.class, "inline_math"));
    }

    @Override // X.InterfaceC2299871EtS
    public void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LaTexHelper laTexHelper = LaTexHelper.LIZLLL;
        laTexHelper.LIZLLL(context);
        InterfaceC2220391BoY interfaceC2220391BoY = new InterfaceC2220391BoY() { // from class: X.1Era
            @Override // X.InterfaceC2220391BoY
            public final void LIZIZ(long j) {
            }

            @Override // X.InterfaceC2220391BoY
            public final void LIZ(String str) {
                IMarkdownLogger markdownLoggerDelegate = IMarkdownLoggerKt.getMarkdownLoggerDelegate();
                if (markdownLoggerDelegate != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onParse==>");
                    sb.append(str);
                    markdownLoggerDelegate.d("LatexPlugin-impl", StringBuilderCache.release(sb));
                }
            }

            @Override // X.InterfaceC2220391BoY
            public final void LIZJ(String str) {
                IMarkdownLogger markdownLoggerDelegate = IMarkdownLoggerKt.getMarkdownLoggerDelegate();
                if (markdownLoggerDelegate != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRender==>");
                    sb.append(str);
                    markdownLoggerDelegate.d("LatexPlugin-impl", StringBuilderCache.release(sb));
                }
            }
        };
        laTexHelper.getClass();
        LaTexHelper.LIZIZ = interfaceC2220391BoY;
    }

    @Override // X.InterfaceC2299871EtS
    public void modifyLatexMathBlockContent(Node node, String latex) {
        C2328591Fyg c2328591Fyg;
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(latex, "latex");
        if ((node instanceof C2328591Fyg) && (c2328591Fyg = (C2328591Fyg) node) != null) {
            c2328591Fyg.LIZLLL = latex;
        }
    }

    @Override // X.InterfaceC2299871EtS
    public AbstractMarkwonPlugin getPlugin(Context context, C2298691ErY latexPluginInfo) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(latexPluginInfo, "latexPluginInfo");
        C2298721Erb c2298721Erb = new C2298721Erb(latexPluginInfo.LIZ);
        c2298721Erb.LIZIZ = latexPluginInfo.LIZIZ;
        c2298721Erb.LIZ = latexPluginInfo.LIZJ;
        C2298621ErR c2298621ErR = new C2298621ErR(new C2298701ErZ(c2298721Erb));
        c2298621ErR.LIZJ = latexPluginInfo.LIZLLL;
        Boolean bool = latexPluginInfo.LJII;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        c2298621ErR.LJ = zBooleanValue;
        List<String> listEmptyList = latexPluginInfo.LJIIIIZZ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        c2298621ErR.LJFF = listEmptyList;
        c2298621ErR.LIZ = latexPluginInfo.LJ;
        c2298621ErR.LIZIZ = latexPluginInfo.LJFF;
        c2298621ErR.LIZLLL = latexPluginInfo.LJI;
        c2298621ErR.LJI = latexPluginInfo.LJIIL;
        return new ReusableLatexMathPlugin2(context, new C2298611ErQ(c2298621ErR), latexPluginInfo.LJIIIZ, latexPluginInfo.LJIIJ, latexPluginInfo.LJIIJJI, latexPluginInfo.LJIILIIL, latexPluginInfo.LJIILJJIL, latexPluginInfo.LJIILL);
    }
}
