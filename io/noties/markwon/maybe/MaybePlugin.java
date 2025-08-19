package io.noties.markwon.maybe;

import X.AbstractC2327951Fxe;
import X.AbstractC2328191Fy2;
import X.AbstractC2328551Fyc;
import X.AbstractC2329211Fzg;
import X.C2221791Bqo;
import X.C2299521Est;
import X.C2299681Et9;
import X.C2299781EtJ;
import X.C2300011Etg;
import X.C2300021Eth;
import X.C2300031Eti;
import X.C2327861FxV;
import X.C2328151Fxy;
import X.C2328161Fxz;
import X.C2328811Fz2;
import X.C2329241Fzj;
import X.C2329251Fzk;
import X.InterfaceC2221811Bqq;
import X.InterfaceC2298631ErS;
import X.InterfaceC2299501Esr;
import X.InterfaceC2299621Et3;
import X.InterfaceC2299951Eta;
import X.InterfaceC2328771Fyy;
import android.widget.TextView;
import com.GlobalProxyLancet;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.html.jsoup.parser.ParseErrorList;
import io.noties.markwon.html.jsoup.parser.Token;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.commonmark.ext.gfm.tables.TableBlock;
import org.commonmark.ext.gfm.tables.TableCell;
import org.commonmark.ext.gfm.tables.TableHead;
import org.commonmark.ext.gfm.tables.TableRow;
import org.commonmark.node.FencedCodeBlock;
import org.commonmark.node.HtmlInline;
import org.commonmark.node.Image;
import org.commonmark.node.Link;
import org.commonmark.node.Node;
import org.commonmark.node.Text;

/* loaded from: classes46.dex */
public final class MaybePlugin extends AbstractMarkwonPlugin {
    public final AtomicReference<String> LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public MaybePlugin() {
        this(0);
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void afterSetText(TextView textView) {
        super.afterSetText(textView);
        this.LIZ.set("");
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void configureTheme(C2299521Est c2299521Est) {
        boolean z;
        if ((this.LIZIZ & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        c2299521Est.LJJIFFI = z;
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final String processMarkdown(String str) {
        this.LIZ.set(str);
        super.processMarkdown(str);
        Intrinsics.checkExpressionValueIsNotNull(str, "super.processMarkdown(markdown)");
        return str;
    }

    public MaybePlugin(int i) {
        this.LIZIZ = 29;
        this.LIZJ = 2;
        this.LIZ = new AtomicReference<>();
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void configureVisitor(InterfaceC2298631ErS interfaceC2298631ErS) {
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        ((C2299781EtJ) interfaceC2298631ErS).LIZ(C2327861FxV.class, new InterfaceC2299951Eta() { // from class: X.1Etk
            @Override // X.InterfaceC2299951Eta
            public final /* synthetic */ void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                Intrinsics.checkExpressionValueIsNotNull(anonymousClass1.invoke(interfaceC2299621Et3, node), "invoke(...)");
            }
        });
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void configureParser(C2300031Eti c2300031Eti) {
        if (this.LIZIZ != 0) {
            ((ArrayList) c2300031Eti.LIZJ).add(new InterfaceC2328771Fyy() { // from class: X.1Etj
                @Override // X.InterfaceC2328771Fyy
                public final Node LIZ(Node node) {
                    Node node2;
                    Node node3 = node;
                    while (true) {
                        Node node4 = node3.lastChild;
                        if (node4 == null) {
                            break;
                        }
                        node3 = node4;
                    }
                    if (!(node3 instanceof C2327861FxV) && (node2 = node3.LIZ) != null) {
                        node3 = node2;
                    }
                    LIZIZ(node, node3);
                    return node;
                }

                public static void LIZIZ(Node node, Node node2) {
                    Node node3 = node.firstChild;
                    while (node3 != null) {
                        Node node4 = node3.LIZIZ;
                        if ((node3 instanceof C2327861FxV) && node3 != node2) {
                            node3.LIZJ(node3.firstChild);
                            node3.LJFF();
                        } else {
                            LIZIZ(node3, node2);
                        }
                        node3 = node4;
                    }
                }
            });
        }
        if ((this.LIZIZ & 16) != 0) {
            Set<Class<? extends AbstractC2328551Fyc>> set = C2328811Fz2.LJIILLIIL;
            Intrinsics.checkExpressionValueIsNotNull(set, "DocumentParser.getDefaultBlockParserTypes()");
            Set<Class<? extends AbstractC2328551Fyc>> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(set);
            mutableSet.remove(FencedCodeBlock.class);
            c2300031Eti.LIZLLL = mutableSet;
            c2300031Eti.LIZ(new AbstractC2329211Fzg() { // from class: X.1FzF
                /* JADX WARN: Code restructure failed: missing block: B:22:0x0044, code lost:
                
                    if (r3 != (-1)) goto L23;
                 */
                /* JADX WARN: Removed duplicated region for block: B:31:0x0067  */
                /* JADX WARN: Removed duplicated region for block: B:33:0x006d  */
                @Override // X.InterfaceC2329181Fzd
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final X.AbstractC2329221Fzh LIZ(X.InterfaceC2328661Fyn r13, X.InterfaceC2329231Fzi r14) {
                    /*
                        r12 = this;
                        X.1Fz2 r13 = (X.C2328811Fz2) r13
                        int r8 = r13.LJI
                        r0 = 4
                        r6 = 0
                        if (r8 < r0) goto L9
                        return r6
                    L9:
                        int r5 = r13.LJ
                        java.lang.CharSequence r10 = r13.LIZ
                        java.lang.String r0 = "state.line"
                        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r10, r0)
                        int r11 = r10.length()
                        r9 = 0
                        r1 = r5
                        r7 = 0
                        r3 = 0
                    L1a:
                        r4 = 96
                        r2 = 126(0x7e, float:1.77E-43)
                        if (r1 >= r11) goto L30
                        char r0 = r10.charAt(r1)
                        if (r0 == r4) goto L2d
                        if (r0 != r2) goto L30
                        int r3 = r3 + 1
                    L2a:
                        int r1 = r1 + 1
                        goto L1a
                    L2d:
                        int r7 = r7 + 1
                        goto L2a
                    L30:
                        r0 = 3
                        if (r7 < r0) goto L4a
                        if (r3 != 0) goto L4a
                        int r3 = r5 + r7
                        int r2 = r10.length()
                    L3b:
                        r1 = -1
                        if (r3 >= r2) goto L54
                        char r0 = r10.charAt(r3)
                        if (r0 != r4) goto L47
                        if (r3 == r1) goto L54
                    L46:
                        return r6
                    L47:
                        int r3 = r3 + 1
                        goto L3b
                    L4a:
                        if (r3 < r0) goto L46
                        if (r7 != 0) goto L46
                        X.1Fyq r1 = new X.1Fyq
                        r1.<init>(r2, r3, r8)
                        goto L59
                    L54:
                        X.1Fyq r1 = new X.1Fyq
                        r1.<init>(r4, r7, r8)
                    L59:
                        r0 = 1
                        X.1FzS[] r0 = new X.InterfaceC2329071FzS[r0]
                        r0[r9] = r1
                        X.1FzW r6 = new X.1FzW
                        r6.<init>(r0)
                        org.commonmark.node.FencedCodeBlock r0 = r1.LIZ
                        if (r0 == 0) goto L6d
                        int r0 = r0.LJ
                        int r5 = r5 + r0
                        r6.LIZIZ = r5
                        return r6
                    L6d:
                        kotlin.TypeCastException r1 = new kotlin.TypeCastException
                        java.lang.String r0 = "null cannot be cast to non-null type org.commonmark.node.FencedCodeBlock"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2328941FzF.LIZ(X.1Fyn, X.1Fzi):X.1Fzh");
                }
            });
        }
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void configure(InterfaceC2221811Bqq interfaceC2221811Bqq) {
        if ((this.LIZIZ & 1) != 0 || (this.LIZJ & 1) != 0) {
            ((C2300011Etg) ((C2300021Eth) ((C2221791Bqo) interfaceC2221811Bqq).LIZJ(C2300021Eth.class)).LIZ).LIZ(new AbstractC2328191Fy2() { // from class: X.1FxX
                public static final Set<String> LJ = SetsKt__SetsKt.setOf((Object[]) new String[]{"img", "a", "blockquote", "sub", "sup", "b", "strong", "s", "del", "u", "ins", "ol", "ul", "i", "em", "cite", "dfn", "h1", "h2", "h3", "h4", "h5", "h6", "p", "div", "span"});
                public static final Pattern LJFF;
                public static final Pattern LJI;
                public static final Pattern LJII;
                public static final Pattern LJIIIIZZ;

                @Override // X.AbstractC2328191Fy2
                public final char LIZLLL() {
                    return '<';
                }

                public final C2327861FxV LJI() {
                    HtmlInline htmlInline = new HtmlInline();
                    htmlInline.setLiteral("");
                    C2327861FxV c2327861FxV = new C2327861FxV(htmlInline);
                    c2327861FxV.appendChild(LJFF(""));
                    return c2327861FxV;
                }

                static {
                    Intrinsics.checkExpressionValueIsNotNull(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(^<![-\\w][^>]*$)|(^<[A-Za-z][-_/\\w\\d]*(\\s+[^>]*)?(?!>)$)"), "Pattern.compile(\"($maybe…tOrDeclare)|($maybeTag)\")");
                    Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^<$", 0);
                    Intrinsics.checkExpressionValueIsNotNull(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "java.util.regex.Pattern.compile(this, flags)");
                    LJFF = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
                    LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^<[A-Za-z0-9]*$");
                    LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^<[A-Za-z0-9]+ [^>\\n]*$");
                    Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^</[A-Za-z0-9]*$", 0);
                    Intrinsics.checkExpressionValueIsNotNull(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2, "java.util.regex.Pattern.compile(this, flags)");
                    LJIIIIZZ = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2;
                }

                @Override // X.AbstractC2328191Fy2
                public final Node LIZIZ() {
                    if (LIZ(LJFF) != null) {
                        Intrinsics.checkExpressionValueIsNotNull(((C2328221Fy5) this.LIZ).LJII, "context.input()");
                        return LJI();
                    }
                    String strLIZ = LIZ(LJI);
                    if (strLIZ != null) {
                        String strSubstring = strLIZ.substring(1);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                        for (Object obj : LJ) {
                            if (StringsKt__StringsJVMKt.startsWith$default((String) obj, strSubstring, false, 2, null)) {
                                if (obj == null) {
                                    return null;
                                }
                                Intrinsics.checkExpressionValueIsNotNull(((C2328221Fy5) this.LIZ).LJII, "context.input()");
                                return LJI();
                            }
                        }
                        return null;
                    }
                    String strLIZ2 = LIZ(LJII);
                    if (strLIZ2 != null) {
                        String strSubstring2 = strLIZ2.substring(1, StringsKt__StringsKt.indexOf$default((CharSequence) strLIZ2, " ", 0, false, 6, (Object) null));
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        if (!LJ.contains(strSubstring2)) {
                            return null;
                        }
                        Intrinsics.checkExpressionValueIsNotNull(((C2328221Fy5) this.LIZ).LJII, "context.input()");
                        return LJI();
                    }
                    String strLIZ3 = LIZ(LJIIIIZZ);
                    if (strLIZ3 == null) {
                        return null;
                    }
                    String strSubstring3 = strLIZ3.substring(2);
                    Intrinsics.checkExpressionValueIsNotNull(strSubstring3, "(this as java.lang.String).substring(startIndex)");
                    for (Object obj2 : LJ) {
                        if (StringsKt__StringsJVMKt.startsWith$default((String) obj2, strSubstring3, false, 2, null)) {
                            if (obj2 == null) {
                                return null;
                            }
                            Intrinsics.checkExpressionValueIsNotNull(((C2328221Fy5) this.LIZ).LJII, "context.input()");
                            return LJI();
                        }
                    }
                    return null;
                }
            });
        }
        if ((this.LIZIZ & 2) != 0 || (this.LIZJ & 2) != 0) {
            C2300011Etg c2300011Etg = (C2300011Etg) ((C2300021Eth) ((C2221791Bqo) interfaceC2221811Bqq).LIZJ(C2300021Eth.class)).LIZ;
            c2300011Etg.LIZIZ(C2328161Fxz.class);
            final AtomicReference<String> atomicReference = this.LIZ;
            c2300011Etg.LIZ(new C2328161Fxz(atomicReference) { // from class: X.1Fxf
                public static final Pattern LJFF;
                public static final Pattern LJI;
                public final AtomicReference<String> LJ;

                static {
                    Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^!\\[[^\\)\\[]*$");
                    Intrinsics.checkExpressionValueIsNotNull(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "Pattern.compile(\"^!\\\\[[^\\\\)\\\\[]*$\")");
                    LJFF = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
                    Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(?![!\\[])([^\\]])*");
                    Intrinsics.checkExpressionValueIsNotNull(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2, "Pattern.compile(\"(?![!\\\\[])([^\\\\]])*\")");
                    LJI = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2;
                }

                @Override // X.C2328161Fxz, X.AbstractC2328191Fy2
                public final Node LIZIZ() {
                    String strLIZ;
                    String strGroup;
                    String str = this.LJ.get();
                    Intrinsics.checkExpressionValueIsNotNull(str, "origin.get()");
                    String str2 = ((C2328221Fy5) this.LIZ).LJII;
                    Intrinsics.checkExpressionValueIsNotNull(str2, "context.input()");
                    if (StringsKt__StringsJVMKt.endsWith$default(str, str2, false, 2, null) && (strLIZ = LIZ(LJFF)) != null) {
                        Matcher matcher = LJI.matcher(strLIZ);
                        if (!matcher.find()) {
                            strGroup = "";
                        } else {
                            strGroup = matcher.group();
                        }
                        C2327861FxV c2327861FxV = new C2327861FxV(new Image("", strGroup));
                        c2327861FxV.appendChild(LJFF(strLIZ));
                        return c2327861FxV;
                    }
                    return super.LIZIZ();
                }

                {
                    this.LJ = atomicReference;
                }
            });
        }
        if ((this.LIZIZ & 4) != 0 || (this.LIZJ & 4) != 0) {
            C2300011Etg c2300011Etg2 = (C2300011Etg) ((C2300021Eth) ((C2221791Bqo) interfaceC2221811Bqq).LIZJ(C2300021Eth.class)).LIZ;
            c2300011Etg2.LIZIZ(C2328151Fxy.class);
            final AtomicReference<String> atomicReference2 = this.LIZ;
            c2300011Etg2.LIZ(new C2328151Fxy(atomicReference2) { // from class: X.1Fxh
                public static final Pattern LJFF;
                public static final Pattern LJI;
                public final AtomicReference<String> LJ;

                static {
                    Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^\\[.+\\]\\([^\\[\\)]*$");
                    Intrinsics.checkExpressionValueIsNotNull(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "Pattern.compile(\"^\\\\[.+\\\\]\\\\([^\\\\[\\\\)]*$\")");
                    LJFF = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
                    Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(?!\\[)([^\\]])*");
                    Intrinsics.checkExpressionValueIsNotNull(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2, "Pattern.compile(\"(?!\\\\[)([^\\\\]])*\")");
                    LJI = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2;
                }

                @Override // X.C2328151Fxy, X.AbstractC2328191Fy2
                public final Node LIZIZ() {
                    String strLIZ;
                    String strGroup;
                    String str = this.LJ.get();
                    Intrinsics.checkExpressionValueIsNotNull(str, "origin.get()");
                    String str2 = ((C2328221Fy5) this.LIZ).LJII;
                    Intrinsics.checkExpressionValueIsNotNull(str2, "context.input()");
                    if (StringsKt__StringsJVMKt.endsWith$default(str, str2, false, 2, null) && (strLIZ = LIZ(LJFF)) != null) {
                        Matcher matcher = LJI.matcher(strLIZ);
                        if (!matcher.find()) {
                            strGroup = "";
                        } else {
                            strGroup = matcher.group();
                        }
                        C2327861FxV c2327861FxV = new C2327861FxV(new Link("", strGroup));
                        c2327861FxV.appendChild(LJFF(strLIZ));
                        return c2327861FxV;
                    }
                    return super.LIZIZ();
                }

                {
                    this.LJ = atomicReference2;
                }
            });
        }
        if ((this.LIZIZ & 8) != 0 || (this.LIZJ & 8) != 0) {
            InterfaceC2299501Esr interfaceC2299501Esr = ((C2300021Eth) ((C2221791Bqo) interfaceC2221811Bqq).LIZJ(C2300021Eth.class)).LIZ;
            final AtomicReference<String> atomicReference3 = this.LIZ;
            ((C2300011Etg) interfaceC2299501Esr).LIZ(new AbstractC2328191Fy2(atomicReference3) { // from class: X.1Fxj
                public static final Pattern LJFF;
                public final AtomicReference<String> LJ;

                @Override // X.AbstractC2328191Fy2
                public final char LIZLLL() {
                    return '|';
                }

                static {
                    Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^\\|.*\\|.*$|^\\|([^\\|\\n]*\\|)+ ?\\n *\\|?[- :\\|]*$");
                    Intrinsics.checkExpressionValueIsNotNull(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "Pattern.compile(\"$oneLine|$twoLine\")");
                    LJFF = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
                }

                @Override // X.AbstractC2328191Fy2
                public final Node LIZIZ() {
                    String strLIZ;
                    String strSubstring;
                    String str = this.LJ.get();
                    Intrinsics.checkExpressionValueIsNotNull(str, "origin.get()");
                    String strRemoveSuffix = StringsKt__StringsKt.removeSuffix(str, (CharSequence) "\n");
                    String str2 = ((C2328221Fy5) this.LIZ).LJII;
                    Intrinsics.checkExpressionValueIsNotNull(str2, "context.input()");
                    if (!StringsKt__StringsJVMKt.endsWith$default(strRemoveSuffix, str2, false, 2, null) || (strLIZ = LIZ(LJFF)) == null) {
                        return null;
                    }
                    TableBlock tableBlock = new TableBlock();
                    Node tableHead = new TableHead();
                    Node tableRow = new TableRow();
                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strLIZ, '\n', 0, false, 6, (Object) null);
                    if (iIndexOf$default > 0) {
                        strSubstring = strLIZ.substring(0, iIndexOf$default);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    } else {
                        strSubstring = strLIZ;
                    }
                    List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strSubstring, new char[]{'|'}, false, 0, 6, (Object) null);
                    ArrayList arrayList = new ArrayList();
                    for (String str3 : listSplit$default) {
                        if (str3 != null) {
                            arrayList.add(StringsKt__StringsKt.trim((CharSequence) str3).toString());
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                        }
                    }
                    if ((!arrayList.isEmpty()) && StringsKt__StringsKt.isBlank((CharSequence) CollectionsKt___CollectionsKt.last((List) arrayList))) {
                        arrayList.remove(CollectionsKt__CollectionsKt.getLastIndex(arrayList));
                    }
                    if ((!arrayList.isEmpty()) && StringsKt__StringsKt.isBlank((CharSequence) CollectionsKt___CollectionsKt.first((List) arrayList))) {
                        arrayList.remove(0);
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str4 = (String) it.next();
                        TableCell tableCell = new TableCell();
                        tableCell.LIZLLL = true;
                        tableCell.setAlignment(TableCell.Alignment.LEFT);
                        tableCell.appendChild(LJFF(str4));
                        tableRow.appendChild(tableCell);
                    }
                    tableBlock.appendChild(tableHead);
                    tableHead.appendChild(tableRow);
                    C2327861FxV c2327861FxV = new C2327861FxV(tableBlock);
                    c2327861FxV.appendChild(LJFF(strLIZ));
                    return c2327861FxV;
                }

                {
                    this.LJ = atomicReference3;
                }
            });
        }
    }

    /* renamed from: io.noties.markwon.maybe.MaybePlugin$configureVisitor$1, reason: invalid class name */
    /* loaded from: classes47.dex */
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReference implements Function2<InterfaceC2299621Et3, C2327861FxV<?>, Unit> {
        public AnonymousClass1(MaybePlugin maybePlugin) {
            super(2, maybePlugin);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "visitMaybe";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(MaybePlugin.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "visitMaybe(Lio/noties/markwon/MarkwonVisitor;Lio/noties/markwon/maybe/MaybeNode;)V";
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2299621Et3 interfaceC2299621Et3, C2327861FxV<?> c2327861FxV) {
            invoke2(interfaceC2299621Et3, c2327861FxV);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final InterfaceC2299621Et3 interfaceC2299621Et3, C2327861FxV<?> c2327861FxV) {
            Node node;
            InterfaceC2299951Eta<Node> interfaceC2299951EtaLJIIIZ;
            Node node2;
            InterfaceC2299951Eta<Node> interfaceC2299951EtaLJIIIZ2;
            MaybePlugin maybePlugin = (MaybePlugin) this.receiver;
            if ((maybePlugin.LIZIZ & 1) != 0) {
                Target target = c2327861FxV.LIZLLL;
                if (target instanceof HtmlInline) {
                    HtmlInline htmlInline = (HtmlInline) target;
                    ALambdaS934S0100000_50 aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(interfaceC2299621Et3, 277);
                    C2329241Fzj c2329241Fzj = new C2329241Fzj(new C2329251Fzk(htmlInline.LIZLLL), ParseErrorList.noTracking());
                    if (c2329241Fzj.LJIILJJIL().LIZ == Token.TokenType.EOF) {
                        AbstractC2327951Fxe abstractC2327951Fxe = c2329241Fzj.LJIIIIZZ;
                        if (abstractC2327951Fxe != null) {
                            HtmlInline htmlInline2 = new HtmlInline();
                            htmlInline2.setLiteral(abstractC2327951Fxe.toString());
                            aLambdaS934S0100000_50.invoke$1(htmlInline2);
                        }
                    } else {
                        aLambdaS934S0100000_50.invoke$1(htmlInline);
                        return;
                    }
                }
            }
            if ((maybePlugin.LIZIZ & 2) != 0) {
                Target target2 = c2327861FxV.LIZLLL;
                if ((target2 instanceof Image) && (interfaceC2299951EtaLJIIIZ2 = interfaceC2299621Et3.LJIIIZ((node2 = (Node) target2))) != null) {
                    interfaceC2299951EtaLJIIIZ2.LIZ(node2, interfaceC2299621Et3);
                    return;
                }
            }
            int i = maybePlugin.LIZIZ;
            if ((i & 4) != 0) {
                Target target3 = c2327861FxV.LIZLLL;
                if (target3 instanceof Link) {
                    interfaceC2299621Et3.builder().LIZJ(((Link) target3).LJ);
                    return;
                }
            }
            if ((i & 8) != 0) {
                Target target4 = c2327861FxV.LIZLLL;
                if ((target4 instanceof TableBlock) && (interfaceC2299951EtaLJIIIZ = interfaceC2299621Et3.LJIIIZ((node = (Node) target4))) != null) {
                    interfaceC2299951EtaLJIIIZ.LIZ(node, interfaceC2299621Et3);
                    return;
                }
            }
            new C2299681Et9(interfaceC2299621Et3) { // from class: X.1Eto
                @Override // X.C2299681Et9, X.InterfaceC2328501FyX
                public final void LJFF(Text text) {
                }
            }.LJIILJJIL(c2327861FxV);
        }
    }
}
