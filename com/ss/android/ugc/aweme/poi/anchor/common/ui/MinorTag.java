package com.ss.android.ugc.aweme.poi.anchor.common.ui;

import X.AbstractC835960Wk3;
import X.C835970Wk4;
import X.C835980Wk5;
import X.C836000Wk7;
import X.C836010Wk8;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSetting;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorContentElement;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorContentStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MinorTag {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final String LIZ;
    public final List<Pair<String, Integer>> LIZIZ;
    public final AbstractC835960Wk3 LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final List<PoiAnchorContentElement> LJFF;
    public final String LJI;
    public final boolean LJII;

    public MinorTag() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MinorTag)) {
            return false;
        }
        MinorTag minorTag = (MinorTag) obj;
        return Intrinsics.areEqual(this.LIZ, minorTag.LIZ) && Intrinsics.areEqual(this.LIZIZ, minorTag.LIZIZ) && Intrinsics.areEqual(this.LIZJ, minorTag.LIZJ) && this.LIZLLL == minorTag.LIZLLL && this.LJ == minorTag.LJ && Intrinsics.areEqual(this.LJFF, minorTag.LJFF) && Intrinsics.areEqual(this.LJI, minorTag.LJI) && this.LJII == minorTag.LJII;
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ) * 31;
        List<PoiAnchorContentElement> list = this.LJFF;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.LJI;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + (this.LJII ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MinorTag(origin=");
        sb.append(this.LIZ);
        sb.append(", sections=");
        sb.append(this.LIZIZ);
        sb.append(", style=");
        sb.append(this.LIZJ);
        sb.append(", shouldShow=");
        sb.append(this.LIZLLL);
        sb.append(", priority=");
        sb.append(this.LJ);
        sb.append(", element=");
        sb.append(this.LJFF);
        sb.append(", greyBackgroundColor=");
        sb.append(this.LJI);
        sb.append(", adapterStyle=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v4, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r5v5 */
        /* JADX WARN: Type inference failed for: r5v7, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r8v0, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Iterable] */
        /* JADX WARN: Type inference failed for: r8v4, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r8v6, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.Iterable] */
        /* JADX WARN: Type inference failed for: r8v8, types: [java.util.ArrayList] */
        public static MinorTag LIZ(PoiAnchorContentStruct struct) {
            List listEmptyList;
            List listEmptyList2;
            String strRelease;
            List listEmptyList3;
            Intrinsics.checkNotNullParameter(struct, "struct");
            PoiVideoSetting.LIZ.getClass();
            int iIntValue = -1;
            String str = "";
            if (PoiVideoSetting.LIZIZ()) {
                AbstractC835960Wk3 abstractC835960Wk3LIZ = C836000Wk7.LIZ(struct.getStyle());
                List<PoiAnchorContentElement> elements = struct.getElements();
                if (elements != null) {
                    listEmptyList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(elements, 10));
                    for (PoiAnchorContentElement poiAnchorContentElement : elements) {
                        String text = poiAnchorContentElement.getText();
                        if (text == null) {
                            text = "";
                        }
                        listEmptyList2.add(new Pair(text, Integer.valueOf(poiAnchorContentElement.getTruncateMinLength())));
                    }
                } else {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                if (abstractC835960Wk3LIZ instanceof C835980Wk5) {
                    if (struct.getElements() == null) {
                        String content = struct.getContent();
                        if (content != null) {
                            str = content;
                        }
                        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new Pair(str, -1));
                        ArrayList arrayList = new ArrayList();
                        Integer truncateMinLength = struct.getTruncateMinLength();
                        if (truncateMinLength != null) {
                            iIntValue = truncateMinLength.intValue();
                        }
                        arrayList.add(new PoiAnchorContentElement(str, iIntValue, null, "", null, null, 0));
                        return new MinorTag(str, listListOf, abstractC835960Wk3LIZ, 0, arrayList, null, 216);
                    }
                    return new MinorTag(CollectionsKt___CollectionsKt.joinToString$default(listEmptyList2, "", null, null, 0, null, (MinorTag$Companion$build$content$1) new Function1<Pair<? extends String, ? extends Integer>, CharSequence>() { // from class: com.ss.android.ugc.aweme.poi.anchor.common.ui.MinorTag$Companion$build$content$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ CharSequence invoke(Pair<? extends String, ? extends Integer> pair) {
                            Pair<? extends String, ? extends Integer> it = pair;
                            Intrinsics.checkNotNullParameter(it, "it");
                            return it.getFirst();
                        }
                    }, 30, null), listEmptyList2, abstractC835960Wk3LIZ, 0, struct.getElements(), null, 216);
                }
                if (abstractC835960Wk3LIZ instanceof C836010Wk8) {
                    if (struct.getElements() == null) {
                        ArrayList arrayList2 = new ArrayList();
                        String content2 = struct.getContent();
                        if (content2 == null) {
                            content2 = "";
                        }
                        Integer truncateMinLength2 = struct.getTruncateMinLength();
                        if (truncateMinLength2 != null) {
                            iIntValue = truncateMinLength2.intValue();
                        }
                        arrayList2.add(new PoiAnchorContentElement(content2, iIntValue, null, "", null, null, 0));
                        String content3 = struct.getContent();
                        if (content3 != null) {
                            str = content3;
                        }
                        return new MinorTag(str, listEmptyList2, abstractC835960Wk3LIZ, 0, arrayList2, struct.getGreyBackgroundColor(), 152);
                    }
                    return new MinorTag(CollectionsKt___CollectionsKt.joinToString$default(listEmptyList2, "", null, null, 0, null, (MinorTag$Companion$build$content$2) new Function1<Pair<? extends String, ? extends Integer>, CharSequence>() { // from class: com.ss.android.ugc.aweme.poi.anchor.common.ui.MinorTag$Companion$build$content$2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ CharSequence invoke(Pair<? extends String, ? extends Integer> pair) {
                            Pair<? extends String, ? extends Integer> it = pair;
                            Intrinsics.checkNotNullParameter(it, "it");
                            return it.getFirst();
                        }
                    }, 30, null), listEmptyList2, abstractC835960Wk3LIZ, 0, struct.getElements(), null, 216);
                }
                if (!(abstractC835960Wk3LIZ instanceof C835970Wk4)) {
                    return null;
                }
                List<PoiAnchorContentElement> elements2 = struct.getElements();
                if (elements2 == null) {
                    strRelease = "";
                } else {
                    strRelease = "";
                    for (PoiAnchorContentElement poiAnchorContentElement2 : elements2) {
                        Integer elementType = poiAnchorContentElement2.getElementType();
                        if (elementType == null || elementType.intValue() != 1) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strRelease);
                            sb.append(poiAnchorContentElement2.getText());
                            strRelease = StringBuilderCache.release(sb);
                        }
                    }
                }
                List<PoiAnchorContentElement> elements3 = struct.getElements();
                if (elements3 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : elements3) {
                        Integer elementType2 = ((PoiAnchorContentElement) obj).getElementType();
                        if (elementType2 != null && elementType2.intValue() == 0) {
                            arrayList3.add(obj);
                        }
                    }
                    listEmptyList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        PoiAnchorContentElement poiAnchorContentElement3 = (PoiAnchorContentElement) it.next();
                        String text2 = poiAnchorContentElement3.getText();
                        if (text2 == null) {
                            text2 = "";
                        }
                        listEmptyList3.add(new Pair(text2, Integer.valueOf(poiAnchorContentElement3.getTruncateMinLength())));
                    }
                } else {
                    listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
                }
                return new MinorTag(strRelease, listEmptyList3, abstractC835960Wk3LIZ, 0, struct.getElements(), null, 216);
            }
            AbstractC835960Wk3 abstractC835960Wk3LIZ2 = C836000Wk7.LIZ(struct.getStyle());
            if (struct.getElements() == null) {
                String content4 = struct.getContent();
                if (content4 != null) {
                    str = content4;
                }
                return new MinorTag(str, CollectionsKt__CollectionsJVMKt.listOf(new Pair(str, -1)), abstractC835960Wk3LIZ2, struct.getPriority(), null, null, 232);
            }
            List<PoiAnchorContentElement> elements4 = struct.getElements();
            if (elements4 != null) {
                listEmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(elements4, 10));
                for (PoiAnchorContentElement poiAnchorContentElement4 : elements4) {
                    String text3 = poiAnchorContentElement4.getText();
                    if (text3 == null) {
                        text3 = "";
                    }
                    listEmptyList.add(new Pair(text3, Integer.valueOf(poiAnchorContentElement4.getTruncateMinLength())));
                }
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (abstractC835960Wk3LIZ2 instanceof C835980Wk5) {
                return new MinorTag(CollectionsKt___CollectionsKt.joinToString$default(listEmptyList, "", null, null, 0, null, (MinorTag$Companion$build$content$3) new Function1<Pair<? extends String, ? extends Integer>, CharSequence>() { // from class: com.ss.android.ugc.aweme.poi.anchor.common.ui.MinorTag$Companion$build$content$3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ CharSequence invoke(Pair<? extends String, ? extends Integer> pair) {
                        Pair<? extends String, ? extends Integer> it2 = pair;
                        Intrinsics.checkNotNullParameter(it2, "it");
                        return it2.getFirst();
                    }
                }, 30, null), listEmptyList, abstractC835960Wk3LIZ2, 0, null, null, 248);
            }
            if (!(abstractC835960Wk3LIZ2 instanceof C836010Wk8)) {
                return null;
            }
            return new MinorTag(CollectionsKt___CollectionsKt.joinToString$default(listEmptyList, "", null, null, 0, null, (MinorTag$Companion$build$content$4) new Function1<Pair<? extends String, ? extends Integer>, CharSequence>() { // from class: com.ss.android.ugc.aweme.poi.anchor.common.ui.MinorTag$Companion$build$content$4
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ CharSequence invoke(Pair<? extends String, ? extends Integer> pair) {
                    Pair<? extends String, ? extends Integer> it2 = pair;
                    Intrinsics.checkNotNullParameter(it2, "it");
                    return it2.getFirst();
                }
            }, 30, null), listEmptyList, abstractC835960Wk3LIZ2, 0, null, null, 248);
        }
    }

    public MinorTag(String origin, List sections, AbstractC835960Wk3 style, int i, List list, String str, int i2) {
        boolean z;
        if ((i2 & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        i = (i2 & 16) != 0 ? 0 : i;
        list = (i2 & 32) != 0 ? null : list;
        str = (i2 & 64) != 0 ? null : str;
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(sections, "sections");
        Intrinsics.checkNotNullParameter(style, "style");
        this.LIZ = origin;
        this.LIZIZ = sections;
        this.LIZJ = style;
        this.LIZLLL = z;
        this.LJ = i;
        this.LJFF = list;
        this.LJI = str;
        this.LJII = false;
    }
}
