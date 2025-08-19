package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C713930Rsi;
import X.C766910Tvy;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLERichText;
import com.bytedance.ies.nle.editor_jni.NLERichTextSolidRender;
import com.bytedance.ies.nle.editor_jni.NLERichTextStroke;
import com.bytedance.ies.nle.editor_jni.NLERichTextStyle;
import com.bytedance.ies.nle.editor_jni.NLESegmentNewTextTemplate;
import com.bytedance.ies.nle.editor_jni.NLEStyNewText;
import com.bytedance.ies.nle.editor_jni.NLETextClip;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes10.dex */
public final class TextTemplateTextGetOperation extends BaseOperation {
    public final TextTemplateParams LIZLLL;

    public TextTemplateTextGetOperation(TextTemplateParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        NLESegmentNewTextTemplate nLESegmentNewTextTemplateLIZ;
        ArrayList<NLERichTextStyle> arrayListLIZJ;
        Integer numValueOf;
        Integer numValueOf2;
        String strLJ;
        Integer numValueOf3;
        boolean z;
        ArrayList<NLERichTextStroke> arrayListLJIIIIZZ;
        NLERichTextStroke nLERichTextStroke;
        long jLIZIZ;
        NLEResourceNode nLEResourceNodeLJI;
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = it.next().LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it2.hasNext()) {
                NLETrackSlot next = it2.next();
                if (Intrinsics.areEqual(next.getUUID(), this.LIZLLL.getUuid()) && (nLESegmentNewTextTemplateLIZ = NLESegmentNewTextTemplate.LIZ(next.LJJLIIIJILLIZJL())) != null) {
                    TextTemplateParams textTemplateParams = this.LIZLLL;
                    ArrayList<NLETextClip> arrayListLJ = nLESegmentNewTextTemplateLIZ.LJ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJ, "getTextClips(...)");
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLJ, 10));
                    Iterator<NLETextClip> it3 = arrayListLJ.iterator();
                    int i = 0;
                    while (it3.hasNext()) {
                        NLETextClip next2 = it3.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        Integer numValueOf4 = Integer.valueOf(i);
                        NLERichText nLERichTextLJ = next2.LJ();
                        if (nLERichTextLJ == null || (strLIZLLL = nLERichTextLJ.LIZLLL()) == null) {
                            strLIZLLL = "";
                        }
                        arrayList.add(TuplesKt.to(numValueOf4, strLIZLLL));
                        i = i2;
                    }
                    textTemplateParams.LIZ(MapsKt__MapsKt.toMutableMap(MapsKt__MapsKt.toMap(arrayList)));
                    boolean z2 = true;
                    if (this.LIZLLL.b.size() > 1) {
                        TextTemplateParams textTemplateParams2 = this.LIZLLL;
                        ArrayList<NLETextClip> arrayListLJ2 = nLESegmentNewTextTemplateLIZ.LJ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJ2, "getTextClips(...)");
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLJ2, 10));
                        Iterator<NLETextClip> it4 = arrayListLJ2.iterator();
                        int i3 = 0;
                        while (it4.hasNext()) {
                            NLETextClip next3 = it4.next();
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            arrayList2.add(TuplesKt.to(Integer.valueOf(i3), next3.LIZIZ()));
                            i3 = i4;
                        }
                        Map<Integer, String> mutableMap = MapsKt__MapsKt.toMutableMap(MapsKt__MapsKt.toMap(arrayList2));
                        textTemplateParams2.getClass();
                        Intrinsics.checkNotNullParameter(mutableMap, "<set-?>");
                        textTemplateParams2.d = mutableMap;
                    }
                    ArrayList<NLETextClip> arrayListLJ3 = nLESegmentNewTextTemplateLIZ.LJ();
                    if (arrayListLJ3 != null) {
                        Iterator<NLETextClip> it5 = arrayListLJ3.iterator();
                        int i5 = 0;
                        while (it5.hasNext()) {
                            NLETextClip next4 = it5.next();
                            int i6 = i5 + 1;
                            if (i5 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            NLETextClip nLETextClip = next4;
                            ArrayList arrayList3 = new ArrayList();
                            this.LIZLLL.n.put(Integer.valueOf(i5), arrayList3);
                            this.LIZLLL.c.put(Integer.valueOf(i5), Boolean.valueOf(nLETextClip.LIZ()));
                            NLERichText nLERichTextLJ2 = nLETextClip.LJ();
                            if (nLERichTextLJ2 != null && (arrayListLIZJ = nLERichTextLJ2.LIZJ()) != null) {
                                this.LIZLLL.q = new ArrayList();
                                Iterator<NLERichTextStyle> it6 = arrayListLIZJ.iterator();
                                int i7 = 0;
                                while (it6.hasNext()) {
                                    NLERichTextStyle next5 = it6.next();
                                    int i8 = i7 + 1;
                                    if (i7 < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    NLERichTextStyle nLERichTextStyle = next5;
                                    C713930Rsi c713930Rsi = new C713930Rsi();
                                    NLEStyNewText nLEStyNewTextLIZLLL = nLETextClip.LIZLLL();
                                    if (nLEStyNewTextLIZLLL != null) {
                                        c713930Rsi.LJIIIZ = Boolean.valueOf(nLEStyNewTextLIZLLL.LIZIZ());
                                        c713930Rsi.LJIIJ = Long.valueOf(nLEStyNewTextLIZLLL.LIZJ());
                                        c713930Rsi.LJIIJJI = nLEStyNewTextLIZLLL.LIZLLL();
                                        c713930Rsi.LJIIL = Float.valueOf(nLEStyNewTextLIZLLL.LJ());
                                        c713930Rsi.LJIILIIL = Float.valueOf(nLEStyNewTextLIZLLL.LJFF());
                                    }
                                    if (nLERichTextStyle != null) {
                                        numValueOf = Integer.valueOf((int) nLERichTextStyle.LJII());
                                    } else {
                                        numValueOf = null;
                                    }
                                    c713930Rsi.LIZLLL = numValueOf;
                                    if (nLERichTextStyle != null) {
                                        numValueOf2 = Integer.valueOf((int) nLERichTextStyle.LJFF());
                                    } else {
                                        numValueOf2 = null;
                                    }
                                    c713930Rsi.LJFF = numValueOf2;
                                    if (nLERichTextStyle != null && (nLEResourceNodeLJI = nLERichTextStyle.LJI()) != null) {
                                        strLJ = nLEResourceNodeLJI.LJ();
                                    } else {
                                        strLJ = null;
                                    }
                                    c713930Rsi.LIZ = strLJ;
                                    String extra = nLERichTextStyle.getExtra("text_model");
                                    if (extra != null) {
                                        numValueOf3 = Integer.valueOf(C766910Tvy.LIZLLL(extra));
                                    } else {
                                        numValueOf3 = null;
                                    }
                                    c713930Rsi.LJIILJJIL = numValueOf3;
                                    if (nLERichTextStyle.LJIIIIZZ() != null && (!r0.isEmpty()) == z2) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    c713930Rsi.LJI = z;
                                    if (z && (arrayListLJIIIIZZ = nLERichTextStyle.LJIIIIZZ()) != null && (nLERichTextStroke = (NLERichTextStroke) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJIIIIZZ)) != null) {
                                        NLERichTextSolidRender nLERichTextSolidRenderLIZIZ = nLERichTextStroke.LIZIZ();
                                        if (nLERichTextSolidRenderLIZIZ != null) {
                                            jLIZIZ = nLERichTextSolidRenderLIZIZ.LIZIZ();
                                        } else {
                                            jLIZIZ = 0;
                                        }
                                        c713930Rsi.LJIIIIZZ = Long.valueOf(jLIZIZ);
                                        c713930Rsi.LJII = Float.valueOf(nLERichTextStroke.LJ());
                                    }
                                    if (i7 != 0) {
                                        List<Pair<Integer, Integer>> list = this.LIZLLL.q;
                                        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Pair<kotlin.Int, kotlin.Int>>");
                                        TypeIntrinsics.asMutableList(list).add(new Pair(Integer.valueOf((int) nLERichTextStyle.LJII()), Integer.valueOf((int) nLERichTextStyle.LJFF())));
                                    }
                                    arrayList3.add(c713930Rsi);
                                    i7 = i8;
                                    z2 = true;
                                }
                            }
                            i5 = i6;
                        }
                    }
                }
            }
        }
    }
}
