package com.larus.business.markdown.impl.widget;

import X.C2328181Fy1;
import X.C2328541Fyb;
import X.C2328561Fyd;
import X.C2328591Fyg;
import io.noties.markwon.ext.tables.TableTitle;
import io.noties.markwon.ext.tasklist.TaskListItem;
import io.noties.markwon.onetex.LatexMathNode;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.commonmark.ext.gfm.strikethrough.Strikethrough;
import org.commonmark.ext.gfm.tables.TableBlock;
import org.commonmark.ext.gfm.tables.TableBody;
import org.commonmark.ext.gfm.tables.TableCell;
import org.commonmark.ext.gfm.tables.TableHead;
import org.commonmark.ext.gfm.tables.TableRow;
import org.commonmark.node.BlockQuote;
import org.commonmark.node.BulletList;
import org.commonmark.node.Code;
import org.commonmark.node.Document;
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
import org.commonmark.node.SoftLineBreak;
import org.commonmark.node.StrongEmphasis;
import org.commonmark.node.Text;
import org.commonmark.node.ThematicBreak;

/* loaded from: classes47.dex */
public final class WidgetUtils {
    public static final WidgetUtils INSTANCE = new WidgetUtils();

    public final void resetTree(Node node) {
        if (node == null) {
            return;
        }
        for (Node node2 = node.firstChild; node2 != null; node2 = node2.LIZIZ) {
            resetTree(node2);
            if (node instanceof OrderedList) {
                OrderedList orderedList = (OrderedList) node;
                orderedList.setStartNumber(orderedList.LJFF);
            }
        }
    }

    public static void LJFF(Node node) {
        Node node2;
        Node node3;
        Node node4;
        Node node5;
        Intrinsics.checkNotNullParameter(node, "<this>");
        Node node6 = node.prev;
        if (node6 != null) {
            node6.LIZIZ = node.LIZIZ;
        }
        Node node7 = node.LIZIZ;
        if (node7 != null) {
            node7.prev = node6;
        }
        Node node8 = node.LIZ;
        if (node8 != null) {
            node2 = node8.firstChild;
        } else {
            node2 = null;
        }
        if (Intrinsics.areEqual(node2, node) && (node5 = node.LIZ) != null) {
            node5.firstChild = node.LIZIZ;
        }
        Node node9 = node.LIZ;
        if (node9 != null) {
            node3 = node9.lastChild;
        } else {
            node3 = null;
        }
        if (Intrinsics.areEqual(node3, node) && (node4 = node.LIZ) != null) {
            node4.lastChild = node.prev;
        }
        node.LIZ = null;
        node.LIZIZ = null;
        node.prev = null;
    }

    public static Node LIZIZ(Node node) {
        Node tableRow;
        Intrinsics.checkNotNullParameter(node, "<this>");
        if (node instanceof BlockQuote) {
            tableRow = new BlockQuote();
        } else if (node instanceof BulletList) {
            BulletList bulletList = new BulletList();
            BulletList bulletList2 = (BulletList) node;
            bulletList.LJ = bulletList2.LJ;
            bulletList.LIZLLL = bulletList2.LIZLLL;
            tableRow = bulletList;
        } else if (node instanceof Code) {
            Code code = new Code();
            code.setLiteral(((Code) node).LIZLLL);
            tableRow = code;
        } else if (node instanceof Document) {
            tableRow = new Document();
        } else if (node instanceof Emphasis) {
            Emphasis emphasis = new Emphasis();
            emphasis.LIZLLL = ((Emphasis) node).LIZLLL;
            tableRow = emphasis;
        } else if (node instanceof FencedCodeBlock) {
            FencedCodeBlock fencedCodeBlock = new FencedCodeBlock();
            FencedCodeBlock fencedCodeBlock2 = (FencedCodeBlock) node;
            fencedCodeBlock.LIZLLL = fencedCodeBlock2.LIZLLL;
            fencedCodeBlock.LJ = fencedCodeBlock2.LJ;
            fencedCodeBlock.LJFF = fencedCodeBlock2.LJFF;
            fencedCodeBlock.setInfo(fencedCodeBlock2.LJI);
            fencedCodeBlock.setLiteral(fencedCodeBlock2.LJII);
            tableRow = fencedCodeBlock;
        } else if (node instanceof C2328181Fy1) {
            tableRow = new C2328181Fy1();
        } else if (node instanceof Heading) {
            Heading heading = new Heading();
            heading.setLevel(((Heading) node).LIZLLL);
            tableRow = heading;
        } else if (node instanceof ThematicBreak) {
            tableRow = new ThematicBreak();
        } else if (node instanceof HtmlInline) {
            HtmlInline htmlInline = new HtmlInline();
            htmlInline.setLiteral(((HtmlInline) node).LIZLLL);
            tableRow = htmlInline;
        } else if (node instanceof HtmlBlock) {
            HtmlBlock htmlBlock = new HtmlBlock();
            htmlBlock.setLiteral(((HtmlBlock) node).getLiteral());
            tableRow = htmlBlock;
        } else if (node instanceof Image) {
            Image image = new Image();
            Image image2 = (Image) node;
            image.setDestination(image2.LIZLLL);
            image.setTitle(image2.LJ);
            tableRow = image;
        } else if (node instanceof C2328561Fyd) {
            C2328561Fyd c2328561Fyd = new C2328561Fyd();
            c2328561Fyd.LIZLLL = ((C2328561Fyd) node).LIZLLL;
            tableRow = c2328561Fyd;
        } else if (node instanceof Link) {
            Link link = new Link();
            Link link2 = (Link) node;
            link.setDestination(link2.LIZLLL);
            link.setTitle(link2.LJ);
            tableRow = link;
        } else if (node instanceof ListItem) {
            tableRow = new ListItem();
        } else if (node instanceof OrderedList) {
            OrderedList orderedList = new OrderedList();
            OrderedList orderedList2 = (OrderedList) node;
            orderedList.setStartNumber(orderedList2.getStartNumber());
            orderedList.LJI = orderedList2.LJI;
            tableRow = orderedList;
        } else if (node instanceof Paragraph) {
            tableRow = new Paragraph();
        } else if (node instanceof SoftLineBreak) {
            tableRow = new SoftLineBreak();
        } else if (node instanceof StrongEmphasis) {
            StrongEmphasis strongEmphasis = new StrongEmphasis();
            strongEmphasis.LIZLLL = ((StrongEmphasis) node).LIZLLL;
            tableRow = strongEmphasis;
        } else if (node instanceof Text) {
            Text text = new Text();
            text.setLiteral(((Text) node).LIZLLL);
            tableRow = text;
        } else if (node instanceof C2328541Fyb) {
            C2328541Fyb c2328541Fyb = new C2328541Fyb();
            C2328541Fyb c2328541Fyb2 = (C2328541Fyb) node;
            c2328541Fyb.LIZLLL = c2328541Fyb2.LIZLLL;
            c2328541Fyb.LJ = c2328541Fyb2.LJ;
            c2328541Fyb.LJFF = c2328541Fyb2.LJFF;
            tableRow = c2328541Fyb;
        } else if (node instanceof C2328591Fyg) {
            C2328591Fyg c2328591Fyg = new C2328591Fyg();
            c2328591Fyg.LIZLLL = ((C2328591Fyg) node).LIZLLL;
            tableRow = c2328591Fyg;
        } else if (node instanceof TaskListItem) {
            tableRow = new TaskListItem(((TaskListItem) node).LIZLLL);
        } else if (node instanceof TableBlock) {
            tableRow = new TableBlock();
        } else if (node instanceof LatexMathNode) {
            LatexMathNode latexMathNode = new LatexMathNode();
            latexMathNode.latex(((LatexMathNode) node).LIZLLL);
            tableRow = latexMathNode;
        } else if (node instanceof TableTitle) {
            TableTitle tableTitle = new TableTitle();
            TableTitle tableTitle2 = (TableTitle) node;
            tableTitle.setInfo(tableTitle2.LIZLLL);
            tableTitle.setLiteral(tableTitle2.LJ);
            tableRow = tableTitle;
        } else if (node instanceof Strikethrough) {
            tableRow = new Strikethrough();
        } else if (node instanceof TableBody) {
            tableRow = new TableBody();
        } else if (node instanceof TableCell) {
            TableCell tableCell = new TableCell();
            TableCell tableCell2 = (TableCell) node;
            tableCell.LIZLLL = tableCell2.LIZLLL;
            tableCell.setAlignment(tableCell2.LJ);
            tableRow = tableCell;
        } else if (node instanceof TableHead) {
            tableRow = new TableHead();
        } else if (node instanceof TableRow) {
            tableRow = new TableRow();
        } else {
            return null;
        }
        Map<String, Object> map = tableRow.LIZJ;
        if (map != null) {
            Map<String, Object> map2 = node.LIZJ;
            Intrinsics.checkNotNullExpressionValue(map2, "this.extraInfoMap");
            ((HashMap) map).putAll(map2);
        }
        return tableRow;
    }

    public static void LIZ(Node node, Node child) {
        Intrinsics.checkNotNullParameter(node, "<this>");
        Intrinsics.checkNotNullParameter(child, "child");
        LJFF(child);
        child.LIZ = node;
        Node node2 = node.lastChild;
        if (node2 != null) {
            node2.LIZIZ = child;
            child.prev = node2;
            node.lastChild = child;
        } else {
            node.firstChild = child;
            node.lastChild = child;
        }
    }

    public static void LIZJ(Node node, Node sibling) {
        Intrinsics.checkNotNullParameter(node, "<this>");
        Intrinsics.checkNotNullParameter(sibling, "sibling");
        LJFF(sibling);
        Node node2 = node.LIZIZ;
        sibling.LIZIZ = node2;
        if (node2 != null) {
            node2.prev = sibling;
        }
        sibling.prev = node;
        node.LIZIZ = sibling;
        Node node3 = node.LIZ;
        sibling.LIZ = node3;
        if (sibling.LIZIZ == null && node3 != null) {
            node3.lastChild = sibling;
        }
    }

    public static void LIZLLL(Node node, Node sibling) {
        Intrinsics.checkNotNullParameter(node, "<this>");
        Intrinsics.checkNotNullParameter(sibling, "sibling");
        LJFF(sibling);
        Node node2 = node.prev;
        sibling.prev = node2;
        if (node2 != null) {
            node2.LIZIZ = sibling;
        }
        sibling.LIZIZ = node;
        node.prev = sibling;
        Node node3 = node.LIZ;
        sibling.LIZ = node3;
        if (sibling.prev == null && node3 != null) {
            node3.firstChild = sibling;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x001e, code lost:
    
        if (kotlin.text.StringsKt__StringsJVMKt.startsWith$default(r0, "<data-block", false, 2, null) != false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0113, code lost:
    
        if (r2 != null) goto L6;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.commonmark.node.Node LJ(org.commonmark.node.Node r9, java.util.Set r10) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.larus.business.markdown.impl.widget.WidgetUtils.LJ(org.commonmark.node.Node, java.util.Set):org.commonmark.node.Node");
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x0159, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r3.LJ, r2.LJ) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x019d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r3.LJ, r2.LJ) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x01c1, code lost:
    
        if (r3.LJI == r2.LJI) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0233, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r3.LJFF, r2.LJFF) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0269, code lost:
    
        if (r1.LIZLLL == r0.LIZLLL) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0042, code lost:
    
        if (r3.LIZLLL == r2.LIZLLL) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00d3, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r3.LJII, r2.LJII) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00f1, code lost:
    
        if (r1.LIZLLL == r0.LIZLLL) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean checkTreeSame(org.commonmark.node.Node r8, org.commonmark.node.Node r9) {
        /*
            Method dump skipped, instructions count: 745
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.larus.business.markdown.impl.widget.WidgetUtils.checkTreeSame(org.commonmark.node.Node, org.commonmark.node.Node):boolean");
    }
}
