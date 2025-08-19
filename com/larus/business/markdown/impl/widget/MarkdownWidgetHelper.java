package com.larus.business.markdown.impl.widget;

import X.C2299111EsE;
import X.C2299641Et5;
import Y.AComparatorS91S0000000_41;
import Y.ARunnableS98S0300000_50;
import android.content.Context;
import android.os.Looper;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.larus.business.markdown.api.depend.IMarkdownLogger;
import com.larus.business.markdown.api.depend.IMarkdownLoggerKt;
import com.larus.business.markdown.api.model.CustomMarkDownInfo;
import com.larus.business.markdown.api.model.IMarkwonStruct;
import com.larus.business.markdown.api.widget.IMarkdownWidgetCallback;
import com.larus.business.markdown.api.widget.IMarkdownWidgetHandler;
import com.larus.business.markdown.impl.common.MarkdownConfigManager;
import com.xiaomi.camera.sdk.BuildConfig;
import io.noties.markwon.Markwon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.commonmark.node.Document;
import org.commonmark.node.HtmlBlock;
import org.commonmark.node.Node;

/* loaded from: classes46.dex */
public final class MarkdownWidgetHelper {
    public static final CoroutineScope LIZ = CoroutineScopeKt.MainScope();

    public static Document LIZIZ(List list) {
        Document document = new Document();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            document.appendChild((Node) it.next());
        }
        return document;
    }

    public static boolean LIZ(Node node, Node node2) {
        if ((node instanceof HtmlBlock) && (node2 instanceof HtmlBlock) && !Intrinsics.areEqual(((HtmlBlock) node).getLiteral(), ((HtmlBlock) node2).getLiteral())) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(List list, List list2, Markwon markwon) {
        Node node;
        Node node2;
        Node node3;
        Node node4;
        Integer numValueOf;
        Integer numValueOf2;
        IMarkdownLogger markdownLoggerDelegate = IMarkdownLoggerKt.getMarkdownLoggerDelegate();
        if (markdownLoggerDelegate != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentNodeListContainsAllLastNodeList \n lastNodeList size ");
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", currentNodeList size ");
            if (list2 != null) {
                numValueOf2 = Integer.valueOf(list2.size());
            } else {
                numValueOf2 = null;
            }
            sb.append(numValueOf2);
            markdownLoggerDelegate.d("MarkdownWidgetHelper", StringBuilderCache.release(sb));
        }
        if (list == null || list2 == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIndexOf = list.indexOf(it.next());
            C2299111EsE c2299111EsELIZIZ = markwon.LIZIZ((Node) list.get(iIndexOf));
            Intrinsics.checkNotNull(c2299111EsELIZIZ, "null cannot be cast to non-null type android.text.SpannableStringBuilder");
            C2299111EsE c2299111EsELIZIZ2 = markwon.LIZIZ((Node) list2.get(iIndexOf));
            Intrinsics.checkNotNull(c2299111EsELIZIZ2, "null cannot be cast to non-null type android.text.SpannableStringBuilder");
            if (Intrinsics.areEqual(list.get(iIndexOf).getClass(), list2.get(iIndexOf).getClass()) && Intrinsics.areEqual(c2299111EsELIZIZ.toString(), c2299111EsELIZIZ2.toString())) {
                Object[] spans = c2299111EsELIZIZ.getSpans(0, c2299111EsELIZIZ.length(), Object.class);
                Intrinsics.checkExpressionValueIsNotNull(spans, "getSpans(start, end, T::class.java)");
                Object[] spans2 = c2299111EsELIZIZ2.getSpans(0, c2299111EsELIZIZ2.length(), Object.class);
                Intrinsics.checkExpressionValueIsNotNull(spans2, "getSpans(start, end, T::class.java)");
                IMarkdownLogger markdownLoggerDelegate2 = IMarkdownLoggerKt.getMarkdownLoggerDelegate();
                if (markdownLoggerDelegate2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("lastSpanCount = ");
                    sb2.append(spans.length);
                    sb2.append(" , currentSpanCount = ");
                    sb2.append(spans2.length);
                    markdownLoggerDelegate2.d("MarkdownWidgetHelper", StringBuilderCache.release(sb2));
                }
                if (spans.length == spans2.length) {
                    int length = spans.length;
                    for (int i = 0; i < length; i++) {
                        if (c2299111EsELIZIZ.getSpanStart(spans[i]) == c2299111EsELIZIZ2.getSpanStart(spans2[i]) && c2299111EsELIZIZ.getSpanEnd(spans[i]) == c2299111EsELIZIZ2.getSpanEnd(spans2[i]) && c2299111EsELIZIZ.getSpanFlags(spans[i]) == c2299111EsELIZIZ2.getSpanFlags(spans2[i])) {
                        }
                    }
                    if (!LIZ((Node) list.get(iIndexOf), (Node) list2.get(iIndexOf))) {
                        return false;
                    }
                    Node node5 = (Node) list.get(iIndexOf);
                    if (node5 != null && (node4 = node5.firstChild) != null) {
                        node = node4.firstChild;
                    } else {
                        node = null;
                    }
                    Node node6 = (Node) list2.get(iIndexOf);
                    if (node6 != null && (node3 = node6.firstChild) != null) {
                        node2 = node3.firstChild;
                    } else {
                        node2 = null;
                    }
                    if (!LIZ(node, node2)) {
                        return false;
                    }
                }
            }
            IMarkdownLogger markdownLoggerDelegate3 = IMarkdownLoggerKt.getMarkdownLoggerDelegate();
            if (markdownLoggerDelegate3 != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("not equal node with : lastNodeList[index].javaClass = ");
                sb3.append(list.get(iIndexOf).getClass());
                sb3.append(" , currentNodeList[index].javaClass = ");
                sb3.append(list2.get(iIndexOf).getClass());
                sb3.append(" \n lastSpannableString = ");
                sb3.append((Object) c2299111EsELIZIZ);
                sb3.append(" , currentSpannableString = ");
                sb3.append((Object) c2299111EsELIZIZ2);
                markdownLoggerDelegate3.d("MarkdownWidgetHelper", StringBuilderCache.release(sb3));
            }
            return false;
        }
        IMarkdownLogger markdownLoggerDelegate4 = IMarkdownLoggerKt.getMarkdownLoggerDelegate();
        if (markdownLoggerDelegate4 != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("size =  ");
            sb4.append(list.size());
            sb4.append(" contains all node list");
            markdownLoggerDelegate4.d("MarkdownWidgetHelper", StringBuilderCache.release(sb4));
        }
        return true;
    }

    public static void LJ(Context context, int i, List list, Node node, List list2, ViewGroup viewGroup, IMarkwonStruct iMarkwonStruct, Function0 function0) {
        List listSortedWith;
        List listReversed;
        Object next;
        Node node2 = node;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        int i2 = 0;
        while (true) {
            IMarkdownWidgetCallback iMarkdownWidgetCallbackGenerateMarkdownWidget = null;
            if (!it.hasNext()) {
                break;
            }
            Object next2 = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Node node3 = (Node) next2;
            boolean z = true;
            if (list.indexOf(node3) != list.size() - 1) {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            if (list2 != null && (listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list2, new AComparatorS91S0000000_41(8))) != null && (listReversed = CollectionsKt___CollectionsKt.reversed(listSortedWith)) != null) {
                Iterator it2 = listReversed.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (((IMarkdownWidgetHandler) next).canHandle(node3)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                IMarkdownWidgetHandler iMarkdownWidgetHandler = (IMarkdownWidgetHandler) next;
                if (iMarkdownWidgetHandler != null) {
                    iMarkdownWidgetCallbackGenerateMarkdownWidget = iMarkdownWidgetHandler.generateMarkdownWidget(context, i, node2, node3, boolValueOf, iMarkwonStruct);
                }
            }
            arrayList.add(iMarkdownWidgetCallbackGenerateMarkdownWidget);
            i2 = i3;
            node2 = node3;
        }
        ARunnableS98S0300000_50 aRunnableS98S0300000_50 = new ARunnableS98S0300000_50(function0, CollectionsKt___CollectionsKt.filterNotNull(arrayList), viewGroup, 1);
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            BuildersKt__Builders_commonKt.launch$default(LIZ, null, null, new MarkdownWidgetHelper$generateWidgetFromNodeList$1(aRunnableS98S0300000_50, null), 3, null);
        } else {
            aRunnableS98S0300000_50.run();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0053 A[Catch: all -> 0x006e, TryCatch #0 {all -> 0x006e, blocks: (B:4:0x0007, B:6:0x0013, B:8:0x0019, B:9:0x001d, B:11:0x0024, B:13:0x0031, B:18:0x003b, B:19:0x0045, B:21:0x0053, B:22:0x0062, B:24:0x0068), top: B:33:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(android.content.Context r12, int r13, org.commonmark.node.Node r14, java.util.List r15, android.view.ViewGroup r16, int r17, java.lang.Boolean r18, com.larus.business.markdown.api.model.IMarkwonStruct r19) {
        /*
            r3 = 0
            r8 = r16
            r7 = r17
            if (r15 == 0) goto L39
            Y.AComparatorS91S0000000_41 r1 = new Y.AComparatorS91S0000000_41     // Catch: java.lang.Throwable -> L6e
            r0 = 5
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L6e
            java.util.List r0 = kotlin.collections.CollectionsKt.sortedWith(r15, r1)     // Catch: java.lang.Throwable -> L6e
            if (r0 == 0) goto L39
            java.util.List r0 = kotlin.collections.CollectionsKt.reversed(r0)     // Catch: java.lang.Throwable -> L6e
            if (r0 == 0) goto L39
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L6e
        L1d:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L6e
            r9 = r14
            if (r0 == 0) goto L34
            java.lang.Object r4 = r1.next()     // Catch: java.lang.Throwable -> L6e
            r0 = r4
            com.larus.business.markdown.api.widget.IMarkdownWidgetHandler r0 = (com.larus.business.markdown.api.widget.IMarkdownWidgetHandler) r0     // Catch: java.lang.Throwable -> L6e
            boolean r0 = r0.canHandle(r9)     // Catch: java.lang.Throwable -> L6e
            if (r0 == 0) goto L1d
        L31:
            com.larus.business.markdown.api.widget.IMarkdownWidgetHandler r4 = (com.larus.business.markdown.api.widget.IMarkdownWidgetHandler) r4     // Catch: java.lang.Throwable -> L6e
            goto L36
        L34:
            r4 = r3
            goto L31
        L36:
            if (r4 == 0) goto L39
            goto L3b
        L39:
            r2 = r3
            goto L45
        L3b:
            r11 = r19
            r10 = r18
            r6 = r13
            r5 = r12
            com.larus.business.markdown.api.widget.IMarkdownWidgetCallback r2 = r4.updateMarkdownWidget(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L6e
        L45:
            android.os.Looper r1 = android.os.Looper.myLooper()     // Catch: java.lang.Throwable -> L6e
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()     // Catch: java.lang.Throwable -> L6e
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L6e
            if (r0 != 0) goto L66
            kotlinx.coroutines.CoroutineScope r9 = com.larus.business.markdown.impl.widget.MarkdownWidgetHelper.LIZ     // Catch: java.lang.Throwable -> L6e
            r10 = 0
            com.larus.business.markdown.impl.widget.MarkdownWidgetHelper$updateWidgetFromNode$1$1 r12 = new com.larus.business.markdown.impl.widget.MarkdownWidgetHelper$updateWidgetFromNode$1$1     // Catch: java.lang.Throwable -> L6e
            r12.<init>(r2, r7, r8, r3)     // Catch: java.lang.Throwable -> L6e
            r13 = 3
            r11 = r10
            r14 = r10
            kotlinx.coroutines.Job r3 = kotlinx.coroutines.BuildersKt.launch$default(r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> L6e
        L62:
            kotlin.Result.m1866constructorimpl(r3)     // Catch: java.lang.Throwable -> L6e
            goto L76
        L66:
            if (r2 == 0) goto L62
            r2.updateHandle(r7, r8)     // Catch: java.lang.Throwable -> L6e
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L6e
            goto L62
        L6e:
            r0 = move-exception
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r3)
        L76:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r3)
            if (r0 == 0) goto L8b
            com.larus.business.markdown.api.depend.IMarkdownLogger r2 = com.larus.business.markdown.api.depend.IMarkdownLoggerKt.getMarkdownLoggerDelegate()
            if (r2 == 0) goto L8b
            java.lang.String r1 = "MarkdownWidgetHelper"
            java.lang.String r0 = r0.toString()
            r2.i(r1, r0)
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.larus.business.markdown.impl.widget.MarkdownWidgetHelper.LJFF(android.content.Context, int, org.commonmark.node.Node, java.util.List, android.view.ViewGroup, int, java.lang.Boolean, com.larus.business.markdown.api.model.IMarkwonStruct):void");
    }

    public static void LIZLLL(MarkdownConfigManager markdownConfigManager, Context context, int i, List currentNodeList, List list, boolean z, boolean z2, CustomMarkDownInfo customMarkDownInfo, ViewGroup currentParentViewGroup, List list2, boolean z3, IMarkwonStruct iMarkwonStruct) {
        IMarkwonStruct iMarkwonStructLIZIZ;
        ArrayList arrayList;
        boolean z4;
        Intrinsics.checkNotNullParameter(markdownConfigManager, "markdownConfigManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentNodeList, "currentNodeList");
        Intrinsics.checkNotNullParameter(customMarkDownInfo, "customMarkDownInfo");
        Intrinsics.checkNotNullParameter(currentParentViewGroup, "currentParentViewGroup");
        Node node = null;
        if (iMarkwonStruct == null) {
            if (z) {
                iMarkwonStructLIZIZ = C2299641Et5.LIZ(context, markdownConfigManager, null, customMarkDownInfo, null);
            } else {
                iMarkwonStructLIZIZ = C2299641Et5.LIZIZ(context, markdownConfigManager, null, customMarkDownInfo, null);
            }
        } else {
            iMarkwonStructLIZIZ = iMarkwonStruct;
        }
        if (list != null) {
            arrayList = new ArrayList(list);
        } else {
            arrayList = null;
        }
        ArrayList arrayList2 = new ArrayList(currentNodeList);
        if (arrayList != null && !arrayList.isEmpty()) {
            if (z3) {
                Iterator it = arrayList2.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Node node2 = (Node) next;
                    if (i2 < currentParentViewGroup.getChildCount()) {
                        if (i2 == arrayList2.size() - 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        LJFF(context, i, node2, list2, currentParentViewGroup, i2, Boolean.valueOf(z4), iMarkwonStruct);
                    }
                    i2 = i3;
                }
                return;
            }
            if (arrayList2.size() == arrayList.size() && z && z2 && (!arrayList2.isEmpty()) && (!arrayList.isEmpty()) && LIZJ(arrayList.subList(0, RangesKt___RangesKt.coerceAtLeast(arrayList.size(), 0)), arrayList2.subList(0, RangesKt___RangesKt.coerceAtLeast(arrayList2.size(), 0)), iMarkwonStructLIZIZ.getMarkwon())) {
                return;
            }
            if (arrayList2.size() == arrayList.size() && (!arrayList2.isEmpty()) && (!arrayList.isEmpty()) && LIZJ(arrayList.subList(0, RangesKt___RangesKt.coerceAtLeast(arrayList.size() - 1, 0)), arrayList2.subList(0, RangesKt___RangesKt.coerceAtLeast(arrayList2.size() - 1, 0)), iMarkwonStructLIZIZ.getMarkwon())) {
                LJFF(context, i, (Node) CollectionsKt___CollectionsKt.last((List) arrayList2), list2, currentParentViewGroup, arrayList2.size() - 1, Boolean.TRUE, iMarkwonStruct);
                return;
            } else {
                if (arrayList2.size() > arrayList.size() && LIZJ(arrayList.subList(0, RangesKt___RangesKt.coerceAtLeast(arrayList.size() - 1, 0)), arrayList2, iMarkwonStructLIZIZ.getMarkwon())) {
                    List listSubList = arrayList2.subList(arrayList.size() - 1, arrayList2.size());
                    Intrinsics.checkNotNullExpressionValue(listSubList, "nodeList.subList(lastNod…size - 1 , nodeList.size)");
                    if (arrayList.size() > 1) {
                        node = (Node) arrayList2.get(arrayList.size() - 2);
                    }
                    LJ(context, i, listSubList, node, list2, currentParentViewGroup, iMarkwonStruct, new ALambdaS551S0200000_26(currentParentViewGroup, (ViewGroup) arrayList, (ArrayList<Node>) 1));
                    return;
                }
                LJ(context, i, arrayList2, null, list2, currentParentViewGroup, iMarkwonStruct, new ALambdaS878S0100000_47(currentParentViewGroup, BuildConfig.VERSION_CODE));
                return;
            }
        }
        LJ(context, i, arrayList2, null, list2, currentParentViewGroup, iMarkwonStruct, new ALambdaS878S0100000_47(currentParentViewGroup, 120));
        IMarkdownLogger markdownLoggerDelegate = IMarkdownLoggerKt.getMarkdownLoggerDelegate();
        if (markdownLoggerDelegate != null) {
            markdownLoggerDelegate.d("MarkdownWidgetHelper", "lastNodeList == null , generateAllWidgets!!");
        }
    }
}
