package io.noties.markwon.ext.onetex;

import X.AbstractC2328191Fy2;
import X.AbstractC2329211Fzg;
import X.C2220191BoE;
import X.C2221791Bqo;
import X.C2298501ErF;
import X.C2298551ErK;
import X.C2298601ErP;
import X.C2298611ErQ;
import X.C2300011Etg;
import X.C2300021Eth;
import X.C2300031Eti;
import X.C2328171Fy0;
import X.C2328981FzJ;
import X.InterfaceC2221811Bqq;
import X.InterfaceC2299501Esr;
import X.InterfaceC2299621Et3;
import android.content.Context;
import android.text.Spanned;
import android.text.TextUtils;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.edu.onetex.latex.LaTeXParam;
import com.edu.onetex.latex.icon.LaTeXIcon;
import com.edu.onetex.latex.icon.LaTeXIconBuilder;
import com.larus.business.markdown.api.common.ReuseDrawablePoolNew;
import com.larus.business.markdown.api.depend.IMarkdownEnsureManager;
import com.larus.business.markdown.api.depend.IMarkdownEnsureManagerKt;
import com.larus.business.markdown.api.depend.IMarkdownLogger;
import com.larus.business.markdown.api.depend.IMarkdownLoggerKt;
import com.larus.business.markdown.api.depend.OnLatexUrlCallBack;
import io.noties.markwon.image.AsyncDrawableScheduler;
import io.noties.markwon.onetex.LatexMathNode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.commonmark.node.Node;

/* loaded from: classes46.dex */
public final class ReusableLatexMathPlugin2 extends C2298601ErP {
    public static final C2220191BoE LJIILJJIL = new C2220191BoE();
    public final Context LJFF;
    public final C2298611ErQ LJI;
    public final int LJII;
    public final ReuseDrawablePoolNew LJIIIIZZ;
    public final C2298551ErK LJIIIZ;
    public final Function2<String, OnLatexUrlCallBack, Unit> LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final C2298501ErF LJIILIIL;

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void afterSetText(TextView textView) {
        Object objCreateFailure;
        IMarkdownEnsureManager iMarkdownEnsureManagerLIZ;
        Intrinsics.checkNotNullParameter(textView, "textView");
        try {
            AsyncDrawableScheduler.schedule(textView);
            if (!this.LJIIL) {
                LJIILJJIL.LIZ.clear();
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null && (iMarkdownEnsureManagerLIZ = IMarkdownEnsureManagerKt.LIZ()) != null) {
            iMarkdownEnsureManagerLIZ.ensureNotReachHere(thM1869exceptionOrNullimpl, "ReusableLatexMathPlugin2 afterSetText");
        }
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void configureParser(C2300031Eti builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (this.LJI.LIZIZ) {
            int i = this.LJII;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        builder.LIZ(new C2328981FzJ() { // from class: X.1FzK
                            @Override // X.C2328981FzJ, X.InterfaceC2329181Fzd
                            public final AbstractC2329221Fzh LIZ(InterfaceC2328661Fyn state, InterfaceC2329231Fzi interfaceC2329231Fzi) {
                                int i2;
                                Intrinsics.checkNotNullParameter(state, "state");
                                AbstractC2329221Fzh abstractC2329221FzhLIZ = super.LIZ(state, interfaceC2329231Fzi);
                                if (!(abstractC2329221FzhLIZ instanceof C2329111FzW)) {
                                    return abstractC2329221FzhLIZ;
                                }
                                int i3 = ((C2328811Fz2) state).LJ;
                                CharSequence charSequence = ((C2328811Fz2) state).LIZ;
                                int length = charSequence.length();
                                int i4 = i3;
                                while (true) {
                                    if (i4 < length) {
                                        if ('$' != charSequence.charAt(i4)) {
                                            i2 = i4 - i3;
                                            break;
                                        }
                                        i4++;
                                    } else {
                                        i2 = length - i3;
                                        break;
                                    }
                                }
                                C2329111FzW c2329111FzW = new C2329111FzW(new C2328721Fyt(i2) { // from class: X.1Fyu
                                    @Override // X.C2328721Fyt, X.InterfaceC2329071FzS
                                    public final C2329171Fzc LIZ(InterfaceC2328661Fyn parserState) {
                                        Intrinsics.checkNotNullParameter(parserState, "parserState");
                                        CharSequence charSequence2 = ((C2328811Fz2) parserState).LIZ;
                                        if (charSequence2 != null && !StringsKt__StringsKt.isBlank(charSequence2)) {
                                            C2329171Fzc c2329171FzcLIZ = super.LIZ(parserState);
                                            Intrinsics.checkNotNullExpressionValue(c2329171FzcLIZ, "super.tryContinue(parserState)");
                                            return c2329171FzcLIZ;
                                        }
                                        C2329161Fzb c2329161FzbLIZIZ = C2329171Fzc.LIZIZ();
                                        Intrinsics.checkNotNullExpressionValue(c2329161FzbLIZIZ, "finished()");
                                        return c2329161FzbLIZIZ;
                                    }
                                });
                                C2329111FzW c2329111FzW2 = (C2329111FzW) abstractC2329221FzhLIZ;
                                c2329111FzW.LIZJ = c2329111FzW2.LIZJ;
                                c2329111FzW.LIZIZ = c2329111FzW2.LIZIZ;
                                if (c2329111FzW2.LIZLLL) {
                                    c2329111FzW.LIZLLL = true;
                                }
                                return c2329111FzW;
                            }
                        });
                        builder.LIZ(new AbstractC2329211Fzg() { // from class: X.1FzE
                            @Override // X.InterfaceC2329181Fzd
                            public final AbstractC2329221Fzh LIZ(InterfaceC2328661Fyn interfaceC2328661Fyn, InterfaceC2329231Fzi interfaceC2329231Fzi) {
                                if (((C2328811Fz2) interfaceC2328661Fyn).LJI >= 4) {
                                    return null;
                                }
                                C2328811Fz2 c2328811Fz2 = (C2328811Fz2) interfaceC2328661Fyn;
                                int i2 = c2328811Fz2.LJ;
                                CharSequence charSequence = c2328811Fz2.LIZ;
                                int length = charSequence.length();
                                String string = charSequence.subSequence(i2, length).toString();
                                String str = "\\[";
                                if (!string.startsWith("\\[")) {
                                    str = "\\(";
                                    if (!string.startsWith("\\(")) {
                                        str = "";
                                    }
                                }
                                if (TextUtils.isEmpty(str) || C2328491FyW.LIZIZ(' ', i2 + 2, length, charSequence) != length) {
                                    return null;
                                }
                                C2329111FzW c2329111FzW = new C2329111FzW(new AbstractC2328741Fyv(str) { // from class: X.1Fys
                                    public final C2328591Fyg LIZ = new C2328591Fyg();
                                    public final StringBuilder LIZIZ = new StringBuilder();
                                    public final String LIZJ;

                                    @Override // X.InterfaceC2329071FzS
                                    public final AbstractC2328551Fyc LJ() {
                                        return this.LIZ;
                                    }

                                    @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
                                    public final void LJI() {
                                        this.LIZ.LIZLLL = this.LIZIZ.toString();
                                    }

                                    @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
                                    public final void LJFF(CharSequence charSequence2) {
                                        this.LIZIZ.append(charSequence2);
                                        this.LIZIZ.append('\n');
                                    }

                                    {
                                        this.LIZJ = str;
                                    }

                                    @Override // X.InterfaceC2329071FzS
                                    public final C2329171Fzc LIZ(InterfaceC2328661Fyn interfaceC2328661Fyn2) {
                                        C2328811Fz2 c2328811Fz22 = (C2328811Fz2) interfaceC2328661Fyn2;
                                        CharSequence charSequence2 = c2328811Fz22.LIZ;
                                        if (TextUtils.isEmpty(charSequence2)) {
                                            return C2329171Fzc.LIZIZ();
                                        }
                                        int i3 = c2328811Fz22.LJ;
                                        int length2 = charSequence2.length();
                                        if (c2328811Fz22.LJI < 4) {
                                            String string2 = charSequence2.subSequence(i3, length2).toString();
                                            if ((TextUtils.isEmpty(string2) || (("\\(".equals(this.LIZJ) && string2.startsWith("\\)")) || ("\\[".equals(this.LIZJ) && string2.startsWith("\\]")))) && C2328491FyW.LIZIZ(' ', i3 + 2, length2, charSequence2) == length2) {
                                                return C2329171Fzc.LIZIZ();
                                            }
                                        }
                                        return C2329171Fzc.LIZ(c2328811Fz22.LIZIZ);
                                    }
                                });
                                c2329111FzW.LIZIZ = length + 1;
                                return c2329111FzW;
                            }
                        });
                        return;
                    }
                    return;
                }
                builder.LIZ(new AbstractC2329211Fzg() { // from class: X.1FzE
                    @Override // X.InterfaceC2329181Fzd
                    public final AbstractC2329221Fzh LIZ(InterfaceC2328661Fyn interfaceC2328661Fyn, InterfaceC2329231Fzi interfaceC2329231Fzi) {
                        if (((C2328811Fz2) interfaceC2328661Fyn).LJI >= 4) {
                            return null;
                        }
                        C2328811Fz2 c2328811Fz2 = (C2328811Fz2) interfaceC2328661Fyn;
                        int i2 = c2328811Fz2.LJ;
                        CharSequence charSequence = c2328811Fz2.LIZ;
                        int length = charSequence.length();
                        String string = charSequence.subSequence(i2, length).toString();
                        String str = "\\[";
                        if (!string.startsWith("\\[")) {
                            str = "\\(";
                            if (!string.startsWith("\\(")) {
                                str = "";
                            }
                        }
                        if (TextUtils.isEmpty(str) || C2328491FyW.LIZIZ(' ', i2 + 2, length, charSequence) != length) {
                            return null;
                        }
                        C2329111FzW c2329111FzW = new C2329111FzW(new AbstractC2328741Fyv(str) { // from class: X.1Fys
                            public final C2328591Fyg LIZ = new C2328591Fyg();
                            public final StringBuilder LIZIZ = new StringBuilder();
                            public final String LIZJ;

                            @Override // X.InterfaceC2329071FzS
                            public final AbstractC2328551Fyc LJ() {
                                return this.LIZ;
                            }

                            @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
                            public final void LJI() {
                                this.LIZ.LIZLLL = this.LIZIZ.toString();
                            }

                            @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
                            public final void LJFF(CharSequence charSequence2) {
                                this.LIZIZ.append(charSequence2);
                                this.LIZIZ.append('\n');
                            }

                            {
                                this.LIZJ = str;
                            }

                            @Override // X.InterfaceC2329071FzS
                            public final C2329171Fzc LIZ(InterfaceC2328661Fyn interfaceC2328661Fyn2) {
                                C2328811Fz2 c2328811Fz22 = (C2328811Fz2) interfaceC2328661Fyn2;
                                CharSequence charSequence2 = c2328811Fz22.LIZ;
                                if (TextUtils.isEmpty(charSequence2)) {
                                    return C2329171Fzc.LIZIZ();
                                }
                                int i3 = c2328811Fz22.LJ;
                                int length2 = charSequence2.length();
                                if (c2328811Fz22.LJI < 4) {
                                    String string2 = charSequence2.subSequence(i3, length2).toString();
                                    if ((TextUtils.isEmpty(string2) || (("\\(".equals(this.LIZJ) && string2.startsWith("\\)")) || ("\\[".equals(this.LIZJ) && string2.startsWith("\\]")))) && C2328491FyW.LIZIZ(' ', i3 + 2, length2, charSequence2) == length2) {
                                        return C2329171Fzc.LIZIZ();
                                    }
                                }
                                return C2329171Fzc.LIZ(c2328811Fz22.LIZIZ);
                            }
                        });
                        c2329111FzW.LIZIZ = length + 1;
                        return c2329111FzW;
                    }
                });
                return;
            }
            builder.LIZ(new C2328981FzJ() { // from class: X.1FzK
                @Override // X.C2328981FzJ, X.InterfaceC2329181Fzd
                public final AbstractC2329221Fzh LIZ(InterfaceC2328661Fyn state, InterfaceC2329231Fzi interfaceC2329231Fzi) {
                    int i2;
                    Intrinsics.checkNotNullParameter(state, "state");
                    AbstractC2329221Fzh abstractC2329221FzhLIZ = super.LIZ(state, interfaceC2329231Fzi);
                    if (!(abstractC2329221FzhLIZ instanceof C2329111FzW)) {
                        return abstractC2329221FzhLIZ;
                    }
                    int i3 = ((C2328811Fz2) state).LJ;
                    CharSequence charSequence = ((C2328811Fz2) state).LIZ;
                    int length = charSequence.length();
                    int i4 = i3;
                    while (true) {
                        if (i4 < length) {
                            if ('$' != charSequence.charAt(i4)) {
                                i2 = i4 - i3;
                                break;
                            }
                            i4++;
                        } else {
                            i2 = length - i3;
                            break;
                        }
                    }
                    C2329111FzW c2329111FzW = new C2329111FzW(new C2328721Fyt(i2) { // from class: X.1Fyu
                        @Override // X.C2328721Fyt, X.InterfaceC2329071FzS
                        public final C2329171Fzc LIZ(InterfaceC2328661Fyn parserState) {
                            Intrinsics.checkNotNullParameter(parserState, "parserState");
                            CharSequence charSequence2 = ((C2328811Fz2) parserState).LIZ;
                            if (charSequence2 != null && !StringsKt__StringsKt.isBlank(charSequence2)) {
                                C2329171Fzc c2329171FzcLIZ = super.LIZ(parserState);
                                Intrinsics.checkNotNullExpressionValue(c2329171FzcLIZ, "super.tryContinue(parserState)");
                                return c2329171FzcLIZ;
                            }
                            C2329161Fzb c2329161FzbLIZIZ = C2329171Fzc.LIZIZ();
                            Intrinsics.checkNotNullExpressionValue(c2329161FzbLIZIZ, "finished()");
                            return c2329161FzbLIZIZ;
                        }
                    });
                    C2329111FzW c2329111FzW2 = (C2329111FzW) abstractC2329221FzhLIZ;
                    c2329111FzW.LIZJ = c2329111FzW2.LIZJ;
                    c2329111FzW.LIZIZ = c2329111FzW2.LIZIZ;
                    if (c2329111FzW2.LIZLLL) {
                        c2329111FzW.LIZLLL = true;
                    }
                    return c2329111FzW;
                }
            });
        }
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void configure(InterfaceC2221811Bqq registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        LaTexHelper.LIZLLL.LIZLLL(this.LJFF);
        if (this.LJI.LIZJ) {
            InterfaceC2299501Esr interfaceC2299501Esr = ((C2300021Eth) ((C2221791Bqo) registry).LIZJ(C2300021Eth.class)).LIZ;
            int i = this.LJII;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        C2298611ErQ c2298611ErQ = this.LJI;
                        final boolean z = c2298611ErQ.LIZLLL;
                        final String str = c2298611ErQ.LJIIIIZZ;
                        C2300011Etg c2300011Etg = (C2300011Etg) interfaceC2299501Esr;
                        c2300011Etg.LIZ(new AbstractC2328191Fy2(z, str) { // from class: X.1Fxw
                            public final boolean LJ;
                            public final Pattern LJFF;

                            @Override // X.AbstractC2328191Fy2
                            public final char LIZLLL() {
                                return '$';
                            }

                            @Override // X.AbstractC2328191Fy2
                            public final Node LIZIZ() {
                                int length;
                                int i2 = this.LIZLLL;
                                String strLIZ = LIZ(this.LJFF);
                                if (strLIZ == null) {
                                    IMarkdownLogger markdownLoggerDelegate = IMarkdownLoggerKt.getMarkdownLoggerDelegate();
                                    if (markdownLoggerDelegate != null) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("error parse latex: raw: ");
                                        sb.append(this.LIZJ);
                                        sb.append("; context: ");
                                        sb.append(this.LIZ);
                                        sb.append("; index: ");
                                        sb.append(this.LIZLLL);
                                        sb.append("; oldIndex: ");
                                        sb.append(i2);
                                        markdownLoggerDelegate.e("md_parse", StringBuilderCache.release(sb));
                                    }
                                    return null;
                                }
                                LatexMathNode latexMathNode = new LatexMathNode();
                                int i3 = 2;
                                if (this.LJ) {
                                    if (StringsKt__StringsJVMKt.startsWith$default(strLIZ, "$$", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(strLIZ, "$$", false, 2, null)) {
                                        length = strLIZ.length();
                                    } else {
                                        length = strLIZ.length();
                                        i3 = 1;
                                    }
                                } else {
                                    length = strLIZ.length();
                                }
                                String strSubstring = strLIZ.substring(i3, length - i3);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                IMarkdownLogger markdownLoggerDelegate2 = IMarkdownLoggerKt.getMarkdownLoggerDelegate();
                                if (markdownLoggerDelegate2 != null) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("latex: ");
                                    sb2.append(strSubstring);
                                    sb2.append("; index: ");
                                    sb2.append(this.LIZLLL);
                                    sb2.append("; oldIndex: ");
                                    sb2.append(i2);
                                    markdownLoggerDelegate2.i("md_parse", StringBuilderCache.release(sb2));
                                }
                                latexMathNode.latex(strSubstring);
                                return latexMathNode;
                            }

                            {
                                Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
                                this.LJ = z;
                                if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
                                    patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str);
                                    Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "{\n            Pattern.co…edLatexPattern)\n        }");
                                } else {
                                    if (z) {
                                        patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(\\${1,2})[^\\s\\$](([^\\r\\n\\$]*?)[^\\s\\$])?\\1(?!\\d)");
                                    } else {
                                        patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(\\${2})[^\\s\\$](([^\\r\\n\\$]*?)[^\\s\\$])?\\1(?!\\d)");
                                    }
                                    Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "{\n            if (suppor…)\n            }\n        }");
                                }
                                this.LJFF = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
                            }
                        });
                        c2300011Etg.LIZIZ(C2328171Fy0.class);
                        c2300011Etg.LIZ(new AbstractC2328191Fy2() { // from class: X.1Fxx
                            public final Pattern LJ;

                            @Override // X.AbstractC2328191Fy2
                            public final char LIZLLL() {
                                return '\\';
                            }

                            {
                                Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^\\\\\\(([\\s\\S]*?)\\\\\\)|\\\\\\[([\\s\\S]*?)\\\\\\]");
                                Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(\"^\\\\\\\\\\\\(([\\\\s\\\\…\\\\\\[([\\\\s\\\\S]*?)\\\\\\\\\\\\]\")");
                                this.LJ = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
                            }

                            @Override // X.AbstractC2328191Fy2
                            public final Node LIZIZ() {
                                boolean z2 = true;
                                if (this.LIZLLL + 1 >= this.LIZJ.length() || (this.LIZJ.charAt(this.LIZLLL + 1) != '(' && this.LIZJ.charAt(this.LIZLLL + 1) != '[')) {
                                    z2 = false;
                                }
                                if (!z2) {
                                    return null;
                                }
                                int i2 = this.LIZLLL;
                                String strLIZ = LIZ(this.LJ);
                                if (strLIZ == null) {
                                    IMarkdownLogger markdownLoggerDelegate = IMarkdownLoggerKt.getMarkdownLoggerDelegate();
                                    if (markdownLoggerDelegate != null) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("NewLatexMathInlineProcessor error parse latex: raw: ");
                                        sb.append(this.LIZJ);
                                        sb.append("; context: ");
                                        sb.append(this.LIZ);
                                        sb.append("; index: ");
                                        sb.append(this.LIZLLL);
                                        sb.append("; oldIndex: ");
                                        sb.append(i2);
                                        markdownLoggerDelegate.e("md_parse", StringBuilderCache.release(sb));
                                    }
                                    return null;
                                }
                                LatexMathNode latexMathNode = new LatexMathNode();
                                IMarkdownLogger markdownLoggerDelegate2 = IMarkdownLoggerKt.getMarkdownLoggerDelegate();
                                if (markdownLoggerDelegate2 != null) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("NewLatexMathInlineProcessor latex: ");
                                    sb2.append(strLIZ);
                                    sb2.append("; index: ");
                                    sb2.append(this.LIZLLL);
                                    sb2.append("; oldIndex: ");
                                    sb2.append(i2);
                                    markdownLoggerDelegate2.i("md_parse", StringBuilderCache.release(sb2));
                                }
                                String strSubstring = strLIZ.substring(2, strLIZ.length() - 2);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                latexMathNode.latex(strSubstring);
                                return latexMathNode;
                            }
                        });
                        c2300011Etg.LIZ(new C2328171Fy0());
                        return;
                    }
                    return;
                }
                Intrinsics.checkNotNullExpressionValue(interfaceC2299501Esr, "this");
                C2300011Etg c2300011Etg2 = (C2300011Etg) interfaceC2299501Esr;
                c2300011Etg2.LIZIZ(C2328171Fy0.class);
                c2300011Etg2.LIZ(new AbstractC2328191Fy2() { // from class: X.1Fxx
                    public final Pattern LJ;

                    @Override // X.AbstractC2328191Fy2
                    public final char LIZLLL() {
                        return '\\';
                    }

                    {
                        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^\\\\\\(([\\s\\S]*?)\\\\\\)|\\\\\\[([\\s\\S]*?)\\\\\\]");
                        Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(\"^\\\\\\\\\\\\(([\\\\s\\\\…\\\\\\[([\\\\s\\\\S]*?)\\\\\\\\\\\\]\")");
                        this.LJ = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
                    }

                    @Override // X.AbstractC2328191Fy2
                    public final Node LIZIZ() {
                        boolean z2 = true;
                        if (this.LIZLLL + 1 >= this.LIZJ.length() || (this.LIZJ.charAt(this.LIZLLL + 1) != '(' && this.LIZJ.charAt(this.LIZLLL + 1) != '[')) {
                            z2 = false;
                        }
                        if (!z2) {
                            return null;
                        }
                        int i2 = this.LIZLLL;
                        String strLIZ = LIZ(this.LJ);
                        if (strLIZ == null) {
                            IMarkdownLogger markdownLoggerDelegate = IMarkdownLoggerKt.getMarkdownLoggerDelegate();
                            if (markdownLoggerDelegate != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("NewLatexMathInlineProcessor error parse latex: raw: ");
                                sb.append(this.LIZJ);
                                sb.append("; context: ");
                                sb.append(this.LIZ);
                                sb.append("; index: ");
                                sb.append(this.LIZLLL);
                                sb.append("; oldIndex: ");
                                sb.append(i2);
                                markdownLoggerDelegate.e("md_parse", StringBuilderCache.release(sb));
                            }
                            return null;
                        }
                        LatexMathNode latexMathNode = new LatexMathNode();
                        IMarkdownLogger markdownLoggerDelegate2 = IMarkdownLoggerKt.getMarkdownLoggerDelegate();
                        if (markdownLoggerDelegate2 != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("NewLatexMathInlineProcessor latex: ");
                            sb2.append(strLIZ);
                            sb2.append("; index: ");
                            sb2.append(this.LIZLLL);
                            sb2.append("; oldIndex: ");
                            sb2.append(i2);
                            markdownLoggerDelegate2.i("md_parse", StringBuilderCache.release(sb2));
                        }
                        String strSubstring = strLIZ.substring(2, strLIZ.length() - 2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        latexMathNode.latex(strSubstring);
                        return latexMathNode;
                    }
                });
                c2300011Etg2.LIZ(new C2328171Fy0());
                return;
            }
            C2298611ErQ c2298611ErQ2 = this.LJI;
            final boolean z2 = c2298611ErQ2.LIZLLL;
            final String str2 = c2298611ErQ2.LJIIIIZZ;
            ((C2300011Etg) interfaceC2299501Esr).LIZ(new AbstractC2328191Fy2(z2, str2) { // from class: X.1Fxw
                public final boolean LJ;
                public final Pattern LJFF;

                @Override // X.AbstractC2328191Fy2
                public final char LIZLLL() {
                    return '$';
                }

                @Override // X.AbstractC2328191Fy2
                public final Node LIZIZ() {
                    int length;
                    int i2 = this.LIZLLL;
                    String strLIZ = LIZ(this.LJFF);
                    if (strLIZ == null) {
                        IMarkdownLogger markdownLoggerDelegate = IMarkdownLoggerKt.getMarkdownLoggerDelegate();
                        if (markdownLoggerDelegate != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("error parse latex: raw: ");
                            sb.append(this.LIZJ);
                            sb.append("; context: ");
                            sb.append(this.LIZ);
                            sb.append("; index: ");
                            sb.append(this.LIZLLL);
                            sb.append("; oldIndex: ");
                            sb.append(i2);
                            markdownLoggerDelegate.e("md_parse", StringBuilderCache.release(sb));
                        }
                        return null;
                    }
                    LatexMathNode latexMathNode = new LatexMathNode();
                    int i3 = 2;
                    if (this.LJ) {
                        if (StringsKt__StringsJVMKt.startsWith$default(strLIZ, "$$", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(strLIZ, "$$", false, 2, null)) {
                            length = strLIZ.length();
                        } else {
                            length = strLIZ.length();
                            i3 = 1;
                        }
                    } else {
                        length = strLIZ.length();
                    }
                    String strSubstring = strLIZ.substring(i3, length - i3);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    IMarkdownLogger markdownLoggerDelegate2 = IMarkdownLoggerKt.getMarkdownLoggerDelegate();
                    if (markdownLoggerDelegate2 != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("latex: ");
                        sb2.append(strSubstring);
                        sb2.append("; index: ");
                        sb2.append(this.LIZLLL);
                        sb2.append("; oldIndex: ");
                        sb2.append(i2);
                        markdownLoggerDelegate2.i("md_parse", StringBuilderCache.release(sb2));
                    }
                    latexMathNode.latex(strSubstring);
                    return latexMathNode;
                }

                {
                    Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
                    this.LJ = z2;
                    if (str2 != null && (!StringsKt__StringsKt.isBlank(str2))) {
                        patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str2);
                        Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "{\n            Pattern.co…edLatexPattern)\n        }");
                    } else {
                        if (z2) {
                            patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(\\${1,2})[^\\s\\$](([^\\r\\n\\$]*?)[^\\s\\$])?\\1(?!\\d)");
                        } else {
                            patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(\\${2})[^\\s\\$](([^\\r\\n\\$]*?)[^\\s\\$])?\\1(?!\\d)");
                        }
                        Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "{\n            if (suppor…)\n            }\n        }");
                    }
                    this.LJFF = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
                }
            });
        }
    }

    public static void LJFF(CharSequence charSequence) {
        Object objCreateFailure;
        IMarkdownLogger markdownLoggerDelegate;
        Spanned spanned;
        ConcurrentHashMap<Integer, LaTeXIcon> concurrentHashMapPutIfAbsent;
        try {
            objCreateFailure = null;
            if ((charSequence instanceof Spanned) && (spanned = (Spanned) charSequence) != null) {
                int length = ((Spanned) charSequence).length();
                LatexAsyncDrawableSpan[] latexAsyncDrawableSpanArr = (LatexAsyncDrawableSpan[]) spanned.getSpans(0, length, LatexAsyncDrawableSpan.class);
                if (latexAsyncDrawableSpanArr != null) {
                    for (LatexAsyncDrawableSpan latexAsyncDrawableSpan : latexAsyncDrawableSpanArr) {
                        LatexAsyncDrawable latexAsyncDrawableDrawable = latexAsyncDrawableSpan.drawable();
                        Intrinsics.checkNotNullExpressionValue(latexAsyncDrawableDrawable, "span.drawable()");
                        C2220191BoE c2220191BoE = LJIILJJIL;
                        String destination = latexAsyncDrawableDrawable.getDestination();
                        Integer num = latexAsyncDrawableDrawable.order;
                        LaTeXIcon laTeXIcon = latexAsyncDrawableDrawable.LJII;
                        c2220191BoE.getClass();
                        if (destination != null && num != null && laTeXIcon != null) {
                            ConcurrentHashMap<String, ConcurrentHashMap<Integer, LaTeXIcon>> concurrentHashMap = c2220191BoE.LIZ;
                            ConcurrentHashMap<Integer, LaTeXIcon> concurrentHashMap2 = concurrentHashMap.get(destination);
                            if (concurrentHashMap2 == null && (concurrentHashMapPutIfAbsent = concurrentHashMap.putIfAbsent(destination, (concurrentHashMap2 = new ConcurrentHashMap<>()))) != null) {
                                concurrentHashMap2 = concurrentHashMapPutIfAbsent;
                            }
                            ConcurrentHashMap<Integer, LaTeXIcon> map = concurrentHashMap2;
                            Intrinsics.checkNotNullExpressionValue(map, "map");
                            map.put(num, laTeXIcon);
                        }
                    }
                    objCreateFailure = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null && (markdownLoggerDelegate = IMarkdownLoggerKt.getMarkdownLoggerDelegate()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("crash, throwable:");
            sb.append(thM1869exceptionOrNullimpl.getCause());
            sb.append(" message:");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            markdownLoggerDelegate.e("ReusableLatexMathPlugin2", StringBuilderCache.release(sb));
        }
    }

    @Override // X.C2298601ErP
    public final List<LaTeXIcon> LIZLLL(LaTeXParam latexParam) {
        ArrayList arrayList;
        boolean z;
        ConcurrentHashMap<Integer, LaTeXIcon> concurrentHashMap;
        Set<Map.Entry<Integer, LaTeXIcon>> setEntrySet;
        List listSortedWith;
        Intrinsics.checkNotNullParameter(latexParam, "latexParam");
        if (!this.LJIIJJI) {
            LaTeXIcon laTeXIconBuild = new LaTeXIconBuilder(latexParam).build();
            if (laTeXIconBuild == null) {
                return null;
            }
            return laTeXIconBuild.split();
        }
        C2220191BoE c2220191BoE = LJIILJJIL;
        Context context = this.LJFF;
        String latex = latexParam.getContent();
        c2220191BoE.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(latex, "latex");
        boolean z2 = true;
        try {
            if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
                z = true;
            } else {
                z = false;
            }
            if (!Intrinsics.areEqual(Boolean.valueOf(z), c2220191BoE.LIZIZ)) {
                c2220191BoE.LIZ.clear();
                c2220191BoE.LIZIZ = Boolean.valueOf(z);
            }
            concurrentHashMap = c2220191BoE.LIZ.get(latex);
        } catch (Exception e) {
            IMarkdownEnsureManager iMarkdownEnsureManagerLIZ = IMarkdownEnsureManagerKt.LIZ();
            if (iMarkdownEnsureManagerLIZ != null) {
                iMarkdownEnsureManagerLIZ.ensureNotReachHere(e, "ReuseDrawablePoolNew obtain exception");
            }
        }
        if (concurrentHashMap != null && (setEntrySet = concurrentHashMap.entrySet()) != null && (listSortedWith = CollectionsKt___CollectionsKt.sortedWith(setEntrySet, new Comparator<T>() { // from class: X.02DH
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues((Integer) ((Map.Entry) t2).getKey(), (Integer) ((Map.Entry) t3).getKey());
            }
        })) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
            Iterator it = listSortedWith.iterator();
            while (it.hasNext()) {
                arrayList.add((LaTeXIcon) ((Map.Entry) it.next()).getValue());
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            z2 = false;
        }
        if (z2) {
            LaTeXIcon laTeXIconBuild2 = new LaTeXIconBuilder(latexParam).build();
            if (laTeXIconBuild2 == null) {
                return null;
            }
            return laTeXIconBuild2.split();
        }
        return arrayList;
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void beforeRender(CharSequence charSequence, Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        LJFF(charSequence);
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void beforeRender(TextView textView, Node node) {
        CharSequence text;
        Intrinsics.checkNotNullParameter(node, "node");
        if (textView != null) {
            text = textView.getText();
        } else {
            text = null;
        }
        LJFF(text);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // X.C2298601ErP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.noties.markwon.image.AsyncDrawableSpan LIZIZ(final io.noties.markwon.core.MarkwonTheme r5, final java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "theme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "latex"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.larus.business.markdown.api.common.ReuseDrawablePoolNew r3 = r4.LJIIIIZZ
            r2 = 0
            if (r3 == 0) goto L1b
            android.content.Context r2 = r4.LJFF
            kotlin.jvm.internal.ALambdaS98S1000000_49 r1 = new kotlin.jvm.internal.ALambdaS98S1000000_49
            r0 = 6
            r1.<init>(r6, r0)
            io.noties.markwon.image.AsyncDrawable r2 = r3.LIZ(r2, r1)
        L1b:
            boolean r0 = r2 instanceof X.C2297731Eq0
            if (r0 == 0) goto L23
            X.1Eq0 r2 = (X.C2297731Eq0) r2
            if (r2 != 0) goto L2c
        L23:
            X.1Eq0 r2 = new X.1Eq0
            X.1ErF r1 = r4.LJIILIIL
            X.1Epz r0 = r4.LIZJ
            r2.<init>(r6, r1, r0)
        L2c:
            X.1CVE r0 = new X.1CVE
            r0.<init>(r5, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.noties.markwon.ext.onetex.ReusableLatexMathPlugin2.LIZIZ(io.noties.markwon.core.MarkwonTheme, java.lang.String):io.noties.markwon.image.AsyncDrawableSpan");
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin
    public final void afterRender(Node node, InterfaceC2299621Et3 visitor) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        if (this.LJIIL) {
            LJIILJJIL.LIZ.clear();
        }
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void beforeSetText(TextView textView, Spanned markdown) {
        Object objCreateFailure;
        IMarkdownEnsureManager iMarkdownEnsureManagerLIZ;
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        try {
            AsyncDrawableScheduler.unschedule(textView);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null && (iMarkdownEnsureManagerLIZ = IMarkdownEnsureManagerKt.LIZ()) != null) {
            iMarkdownEnsureManagerLIZ.ensureNotReachHere(thM1869exceptionOrNullimpl, "ReusableLatexMathPlugin2 beforeSetText");
        }
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void afterRender(CharSequence charSequence, Node node, InterfaceC2299621Et3 visitor) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        if (this.LJIIL) {
            LJIILJJIL.LIZ.clear();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0116  */
    @Override // X.C2298601ErP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.noties.markwon.image.AsyncDrawableSpan LIZJ(io.noties.markwon.core.MarkwonTheme r12, final java.lang.String r13, final boolean r14, com.edu.onetex.latex.icon.LaTeXIcon r15, final java.lang.Integer r16, final java.lang.Integer r17, final java.lang.Float r18) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.noties.markwon.ext.onetex.ReusableLatexMathPlugin2.LIZJ(io.noties.markwon.core.MarkwonTheme, java.lang.String, boolean, com.edu.onetex.latex.icon.LaTeXIcon, java.lang.Integer, java.lang.Integer, java.lang.Float):io.noties.markwon.image.AsyncDrawableSpan");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ReusableLatexMathPlugin2(Context context, C2298611ErQ config, int i, ReuseDrawablePoolNew reuseDrawablePoolNew, C2298551ErK c2298551ErK, Function2<? super String, ? super OnLatexUrlCallBack, Unit> function2, boolean z, boolean z2) {
        super(context, config);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJFF = context;
        this.LJI = config;
        this.LJII = i;
        this.LJIIIIZZ = reuseDrawablePoolNew;
        this.LJIIIZ = c2298551ErK;
        this.LJIIJ = function2;
        this.LJIIJJI = z;
        this.LJIIL = z2;
        C2298501ErF c2298501ErF = new C2298501ErF(context);
        c2298501ErF.LIZ = function2;
        this.LJIILIIL = c2298501ErF;
    }
}
