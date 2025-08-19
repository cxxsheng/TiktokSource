package com.larus.business.markdown.impl.markwon;

import X.C2305061F4j;
import X.C2305081F4l;
import X.C2328541Fyb;
import X.C2328561Fyd;
import X.InterfaceC2299871EtS;
import android.text.SpannableStringBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.larus.business.markdown.api.depend.IMarkdownLogger;
import com.larus.business.markdown.api.depend.IMarkdownLoggerKt;
import com.larus.business.markdown.api.extplugin.latex.ILatexPluginKt;
import com.larus.business.markdown.api.model.MarkdownContent;
import com.larus.business.markdown.api.view.text.JumpListener;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.CharsKt__CharJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.commonmark.ext.gfm.tables.TableBlock;
import org.commonmark.ext.gfm.tables.TableBody;
import org.commonmark.ext.gfm.tables.TableCell;
import org.commonmark.ext.gfm.tables.TableHead;
import org.commonmark.ext.gfm.tables.TableRow;
import org.commonmark.node.BlockQuote;
import org.commonmark.node.BulletList;
import org.commonmark.node.Code;
import org.commonmark.node.Emphasis;
import org.commonmark.node.FencedCodeBlock;
import org.commonmark.node.Heading;
import org.commonmark.node.HtmlBlock;
import org.commonmark.node.HtmlInline;
import org.commonmark.node.Image;
import org.commonmark.node.Link;
import org.commonmark.node.ListItem;
import org.commonmark.node.Node;
import org.commonmark.node.OrderedList;
import org.commonmark.node.Paragraph;
import org.commonmark.node.StrongEmphasis;
import org.commonmark.node.Text;
import org.commonmark.node.ThematicBreak;

/* loaded from: classes47.dex */
public final class JumpAnalyzer {
    public static final Map<Class<? extends Node>, String> LIZLLL;
    public SpannableStringBuilder LIZ;
    public Node LIZIZ;
    public String LIZJ;

    public final void clear() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    static {
        Map<Class<? extends Node>, String> mapEmptyMap;
        Map<Class<? extends Node>, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(ThematicBreak.class, "thematic"), TuplesKt.to(Heading.class, "heading"), TuplesKt.to(FencedCodeBlock.class, "code_block"), TuplesKt.to(C2328561Fyd.class, "code_block"), TuplesKt.to(HtmlBlock.class, "html"), TuplesKt.to(HtmlInline.class, "html"), TuplesKt.to(C2328541Fyb.class, "link_ref_def"), TuplesKt.to(Paragraph.class, "paragraph"), TuplesKt.to(TableBlock.class, "table"), TuplesKt.to(TableCell.class, "table_cell"), TuplesKt.to(TableBody.class, "table_body"), TuplesKt.to(TableRow.class, "table_row"), TuplesKt.to(TableHead.class, "table_header"), TuplesKt.to(BlockQuote.class, "block_quote"), TuplesKt.to(OrderedList.class, "list"), TuplesKt.to(BulletList.class, "list"), TuplesKt.to(ListItem.class, "list_item"), TuplesKt.to(Code.class, "inline_code"), TuplesKt.to(Emphasis.class, "emphasis"), TuplesKt.to(StrongEmphasis.class, "strong"), TuplesKt.to(Link.class, "link"), TuplesKt.to(Image.class, "image"), TuplesKt.to(Text.class, "text"));
        InterfaceC2299871EtS interfaceC2299871EtS = (InterfaceC2299871EtS) ILatexPluginKt.LIZ.getValue();
        if (interfaceC2299871EtS == null || (mapEmptyMap = interfaceC2299871EtS.getNodeReportMap()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        mapMutableMapOf.putAll(mapEmptyMap);
        LIZLLL = mapMutableMapOf;
    }

    public static String LIZIZ(char c) {
        Object objCreateFailure;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("\\u");
            CharsKt.checkRadix(16);
            String string = Integer.toString(c, 16);
            Intrinsics.checkNotNullExpressionValue(string, "java.lang.Integer.toStri…(this, checkRadix(radix))");
            sb.append(StringsKt__StringsKt.padStart(string, 4, '0'));
            objCreateFailure = StringBuilderCache.release(sb);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (String) objCreateFailure;
    }

    public final void analysisJump(MarkdownContent markdownContent, boolean z, String str, JumpListener jumpListener) {
        SpannableStringBuilder markdown;
        MarkwonContent markwonContent;
        Node node;
        if (markdownContent != null && (markdown = markdownContent.getMarkdown()) != null && (markdownContent instanceof MarkwonContent) && (markwonContent = (MarkwonContent) markdownContent) != null && (node = markwonContent.LIZLLL) != null) {
            SpannableStringBuilder spannableStringBuilder = this.LIZ;
            Node node2 = this.LIZIZ;
            if (Intrinsics.areEqual(str, this.LIZJ) && spannableStringBuilder != null && node2 != null) {
                int i = 0;
                for (int i2 = 0; spannableStringBuilder.length() > 0 && i2 < 3 && StringsKt__StringsKt.endsWith$default((CharSequence) spannableStringBuilder, (CharSequence) "⚫", false, 2, (Object) null); i2++) {
                    spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
                }
                while (spannableStringBuilder.length() > 0) {
                    char cCharAt = spannableStringBuilder.charAt(spannableStringBuilder.length() - 1);
                    if (!CharsKt__CharJVMKt.isWhitespace(cCharAt) && cCharAt != 65532) {
                        break;
                    } else {
                        spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
                    }
                }
                if (spannableStringBuilder.length() != 0) {
                    if (markdown.length() < spannableStringBuilder.length()) {
                        int length = spannableStringBuilder.length() - markdown.length();
                        IMarkdownLogger markdownLoggerDelegate = IMarkdownLoggerKt.getMarkdownLoggerDelegate();
                        if (markdownLoggerDelegate != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("==>jump, length=");
                            sb.append(length);
                            markdownLoggerDelegate.d("JumpAnalyzer", StringBuilderCache.release(sb));
                        }
                        if (length != Integer.MIN_VALUE) {
                            LIZ("", "", node2, node, length, jumpListener);
                        }
                    } else {
                        int length2 = spannableStringBuilder.length();
                        while (true) {
                            if (i >= length2) {
                                break;
                            }
                            char cCharAt2 = markdown.charAt(i);
                            char cCharAt3 = spannableStringBuilder.charAt(i);
                            if (cCharAt2 != cCharAt3) {
                                int length3 = markdown.length() - spannableStringBuilder.length();
                                IMarkdownLogger markdownLoggerDelegate2 = IMarkdownLoggerKt.getMarkdownLoggerDelegate();
                                if (markdownLoggerDelegate2 != null) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("==>jump, pre=[");
                                    sb2.append(cCharAt3);
                                    sb2.append("][");
                                    sb2.append(LIZIZ(cCharAt3));
                                    sb2.append("],curr=[");
                                    sb2.append(cCharAt2);
                                    sb2.append("][");
                                    sb2.append(LIZIZ(cCharAt2));
                                    sb2.append("],length=");
                                    sb2.append(length3);
                                    sb2.append(" \n preContent=");
                                    sb2.append((Object) spannableStringBuilder);
                                    sb2.append(" -> curContent=");
                                    sb2.append((Object) markdown);
                                    markdownLoggerDelegate2.d("JumpAnalyzer", StringBuilderCache.release(sb2));
                                }
                                int i3 = C2305081F4l.LIZ;
                                if (length3 != Integer.MIN_VALUE) {
                                    String string = spannableStringBuilder.toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "preContent.toString()");
                                    String string2 = markdown.toString();
                                    Intrinsics.checkNotNullExpressionValue(string2, "currContent.toString()");
                                    LIZ(string, string2, node2, node, length3, jumpListener);
                                    break;
                                }
                            }
                            i++;
                        }
                    }
                }
            }
            if (z) {
                this.LIZ = markdown;
                this.LIZIZ = node;
                this.LIZJ = str;
                return;
            }
            clear();
        }
    }

    public static void LIZ(String str, String str2, Node pre, Node curr, int i, JumpListener jumpListener) {
        String strLIZ;
        Node node;
        int i2 = C2305081F4l.LIZ;
        Intrinsics.checkNotNullParameter(pre, "pre");
        Intrinsics.checkNotNullParameter(curr, "curr");
        Node node2 = pre;
        while (true) {
            Node node3 = node2.lastChild;
            if (node3 == null) {
                break;
            } else {
                node2 = node3;
            }
        }
        String strLIZ2 = C2305061F4j.LIZ(node2);
        Node node4 = curr;
        while (true) {
            if (pre == null || node4 == null) {
                break;
            }
            if (!Intrinsics.areEqual(node4.getClass(), pre.getClass())) {
                strLIZ = C2305061F4j.LIZ(node4);
                break;
            }
            pre = pre.lastChild;
            node4 = node4.lastChild;
            if (pre == null && node4 != null) {
                Node node5 = node4.LIZ;
                if (node5 != null && (node = node5.firstChild) != null) {
                    strLIZ = C2305061F4j.LIZ(node);
                }
            }
        }
        if (strLIZ == null || strLIZ.length() == 0) {
            while (true) {
                if (curr.lastChild != null) {
                    curr = curr.lastChild;
                    if (curr == null) {
                        break;
                    }
                } else if (curr == null || (strLIZ = C2305061F4j.LIZ(curr)) == null) {
                    break;
                }
            }
            strLIZ = "unknown";
        }
        if (jumpListener != null) {
            jumpListener.onJump(strLIZ2, strLIZ, str, str2, i);
        }
        IMarkdownLogger markdownLoggerDelegate = IMarkdownLoggerKt.getMarkdownLoggerDelegate();
        if (markdownLoggerDelegate != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("==>analysis, pre=");
            sb.append(strLIZ2);
            sb.append(",curr=");
            sb.append(strLIZ);
            markdownLoggerDelegate.i("JumpAnalyzer", StringBuilderCache.release(sb));
        }
    }
}
