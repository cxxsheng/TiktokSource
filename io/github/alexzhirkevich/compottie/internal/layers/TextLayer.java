package io.github.alexzhirkevich.compottie.internal.layers;

import X.AbstractC390430FCk;
import X.C0EU1;
import X.C0EU2;
import X.C0EUM;
import X.C0EUN;
import X.C0EUP;
import X.C0EUW;
import X.C0EUY;
import X.C0EV2;
import X.C0EX3;
import X.C0EYM;
import X.C0F22;
import X.C0F3P;
import X.C0F47;
import X.C0FBA;
import X.C0FCH;
import X.C0FD6;
import X.C0FEF;
import X.C0FI8;
import X.C0FI9;
import X.C0FIX;
import X.C0FJN;
import X.C1990607kD;
import X.C369130ESm;
import X.C369340ETh;
import X.C369590EUg;
import X.C369700EUr;
import X.C369710EUs;
import X.C372470EcE;
import X.C386410Eyi;
import X.C387000Ezf;
import X.C389950FAo;
import X.C390400FCh;
import X.C390410FCi;
import X.C391690FHg;
import X.C391700FHh;
import X.InterfaceC371120Ea3;
import X.InterfaceC372460EcD;
import X.InterfaceC376370EiW;
import X.InterfaceC388360F4l;
import androidx.compose.ui.unit.LayoutDirection;
import io.github.alexzhirkevich.compottie.internal.Animation;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedColor;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedTextDocument;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedVector2;
import io.github.alexzhirkevich.compottie.internal.animation.TextDocumentKeyframe;
import io.github.alexzhirkevich.compottie.internal.assets.CharacterData;
import io.github.alexzhirkevich.compottie.internal.effects.LayerEffect;
import io.github.alexzhirkevich.compottie.internal.helpers.LottieBlendMode;
import io.github.alexzhirkevich.compottie.internal.helpers.Mask;
import io.github.alexzhirkevich.compottie.internal.helpers.MatteMode;
import io.github.alexzhirkevich.compottie.internal.helpers.Transform;
import io.github.alexzhirkevich.compottie.internal.helpers.text.TextAlignment;
import io.github.alexzhirkevich.compottie.internal.helpers.text.TextData;
import io.github.alexzhirkevich.compottie.internal.helpers.text.TextDocument;
import io.github.alexzhirkevich.compottie.internal.helpers.text.TextJustify;
import io.github.alexzhirkevich.compottie.internal.helpers.text.TextRange;
import io.github.alexzhirkevich.compottie.internal.helpers.text.TextStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.ULong;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class TextLayer extends C0EUN {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJJJLL = {null, null, null, null, null, null, null, null, null, new ArrayListSerializer(C0EUP.LIZ), null, new ArrayListSerializer(LayerEffect.Companion.serializer()), null, new C369130ESm(), null, null, new C369130ESm(), null};
    public final Transform LJIJI;
    public final Integer LJIJJ;
    public final Float LJIJJLI;
    public final Float LJIL;
    public final Float LJJ;
    public final String LJJI;
    public final float LJJIFFI;
    public final Integer LJJII;
    public final boolean LJJIII;
    public final List<Mask> LJJIIJ;
    public final Boolean LJJIIJZLJL;
    public List<? extends LayerEffect> LJJIIZ;
    public final TextData LJJIIZI;
    public final boolean LJJIJ;
    public final MatteMode LJJIJIIJI;
    public final Integer LJJIJIIJIL;
    public final Boolean LJJIJIL;
    public final byte LJJIJL;
    public final C369700EUr<C390410FCi> LJJIJLIJ;
    public final C0FJN LJJIL;
    public final C369700EUr<C390400FCh> LJJIZ;
    public final C0FJN LJJJ;
    public final TextRange LJJJI;
    public C0FCH LJJJIL;
    public LayoutDirection LJJJJ;
    public InterfaceC371120Ea3 LJJJJI;
    public final List<C1990607kD> LJJJJIZL;
    public C0FI8 LJJJJJ;
    public final Map<Long, String> LJJJJJL;
    public final StringBuilder LJJJJL;
    public final float[] LJJJJLI;

    public TextLayer() {
        throw null;
    }

    public static final class Companion {
        public final KSerializer<TextLayer> serializer() {
            return TextLayer$$serializer.LIZ;
        }
    }

    @Override // X.C0EUM
    public final boolean LIZ() {
        return this.LJJIII;
    }

    @Override // X.C0EUM
    public final boolean LJI() {
        return this.LJJIJ;
    }

    @Override // X.C0EUM
    public final float LJIIIIZZ() {
        return this.LJJIFFI;
    }

    @Override // X.C0EUM
    public final MatteMode LJIIIZ() {
        return this.LJJIJIIJI;
    }

    @Override // X.C0EUM
    public final Integer LJIIJ() {
        return this.LJJIJIIJIL;
    }

    @Override // X.C0EUM
    public final Float LJIIJJI() {
        return this.LJIL;
    }

    @Override // X.C0EUM
    public final Boolean LJIILIIL() {
        return this.LJJIJIL;
    }

    @Override // X.C0EUM
    public final List<Mask> LJIILL() {
        return this.LJJIIJ;
    }

    @Override // X.C0EUM
    public final Transform LJIIZILJ() {
        return this.LJIJI;
    }

    @Override // X.C0EUM
    public final Boolean LJIJI() {
        return this.LJJIIJZLJL;
    }

    @Override // X.C0EUM
    public final byte LJIJJ() {
        return this.LJJIJL;
    }

    @Override // X.C0EUM
    public final Float LJIL() {
        return this.LJIJJLI;
    }

    @Override // X.C0EUM
    public final List<LayerEffect> getEffects() {
        return this.LJJIIZ;
    }

    @Override // X.C0EUM
    public final Integer getIndex() {
        return this.LJIJJ;
    }

    @Override // X.C0EUG
    public final String getName() {
        return this.LJJI;
    }

    @Override // X.C0EUM
    public final Integer getParent() {
        return this.LJJII;
    }

    @Override // X.C0EUM
    public final Float getStartTime() {
        return this.LJJ;
    }

    @Override // X.C0EUM
    public final C0EUM LIZIZ() {
        ArrayList arrayList;
        AnimatedVector2 animatedVector2LJIIIIZZ;
        TextStyle textStyle;
        AnimatedNumber animatedNumberLJIIIIZZ;
        AnimatedColor animatedColorLJIIIIZZ;
        AnimatedNumber animatedNumberLJIIIIZZ2;
        AnimatedNumber animatedNumberLJIIIIZZ3;
        AnimatedNumber animatedNumberLJIIIIZZ4;
        AnimatedNumber animatedNumberLJIIIIZZ5;
        AnimatedColor animatedColorLJIIIIZZ2;
        AnimatedNumber animatedNumberLJIIIIZZ6;
        AnimatedNumber animatedNumberLJIIIIZZ7;
        AnimatedNumber animatedNumberLJIIIIZZ8;
        AnimatedNumber animatedNumberLJIIIIZZ9;
        AnimatedNumber animatedNumberLJIIIIZZ10;
        AnimatedNumber animatedNumberLJIIIIZZ11;
        AnimatedNumber animatedNumberLJIIIIZZ12;
        Transform transformLJJIJIIJI = this.LJIJI.LJJIJIIJI();
        Integer num = this.LJIJJ;
        Float f = this.LJIJJLI;
        Float f2 = this.LJIL;
        Float f3 = this.LJJ;
        String str = this.LJJI;
        float f4 = this.LJJIFFI;
        Integer num2 = this.LJJII;
        boolean z = this.LJJIII;
        List<Mask> list = this.LJJIIJ;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Mask) it.next()).LIZ());
            }
        } else {
            arrayList = null;
        }
        Boolean bool = this.LJJIIJZLJL;
        List<? extends LayerEffect> list2 = this.LJJIIZ;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((LayerEffect) it2.next()).LIZIZ());
        }
        TextData textData = this.LJJIIZI;
        List<TextRange> list3 = textData.LIZ;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        for (TextRange textRange : list3) {
            textRange.getClass();
            String str2 = textRange.LIZ;
            TextStyle textStyle2 = textRange.LIZIZ;
            if (textStyle2 != null) {
                AnimatedNumber animatedNumber = textStyle2.LIZ;
                if (animatedNumber != null) {
                    animatedNumberLJIIIIZZ = animatedNumber.LJIIIIZZ();
                } else {
                    animatedNumberLJIIIIZZ = null;
                }
                AnimatedColor animatedColor = textStyle2.LIZIZ;
                if (animatedColor != null) {
                    animatedColorLJIIIIZZ = animatedColor.LJIIIIZZ();
                } else {
                    animatedColorLJIIIIZZ = null;
                }
                AnimatedNumber animatedNumber2 = textStyle2.LIZJ;
                if (animatedNumber2 != null) {
                    animatedNumberLJIIIIZZ2 = animatedNumber2.LJIIIIZZ();
                } else {
                    animatedNumberLJIIIIZZ2 = null;
                }
                AnimatedNumber animatedNumber3 = textStyle2.LIZLLL;
                if (animatedNumber3 != null) {
                    animatedNumberLJIIIIZZ3 = animatedNumber3.LJIIIIZZ();
                } else {
                    animatedNumberLJIIIIZZ3 = null;
                }
                AnimatedNumber animatedNumber4 = textStyle2.LJ;
                if (animatedNumber4 != null) {
                    animatedNumberLJIIIIZZ4 = animatedNumber4.LJIIIIZZ();
                } else {
                    animatedNumberLJIIIIZZ4 = null;
                }
                AnimatedNumber animatedNumber5 = textStyle2.LJFF;
                if (animatedNumber5 != null) {
                    animatedNumberLJIIIIZZ5 = animatedNumber5.LJIIIIZZ();
                } else {
                    animatedNumberLJIIIIZZ5 = null;
                }
                AnimatedColor animatedColor2 = textStyle2.LJI;
                if (animatedColor2 != null) {
                    animatedColorLJIIIIZZ2 = animatedColor2.LJIIIIZZ();
                } else {
                    animatedColorLJIIIIZZ2 = null;
                }
                AnimatedNumber animatedNumber6 = textStyle2.LJII;
                if (animatedNumber6 != null) {
                    animatedNumberLJIIIIZZ6 = animatedNumber6.LJIIIIZZ();
                } else {
                    animatedNumberLJIIIIZZ6 = null;
                }
                AnimatedNumber animatedNumber7 = textStyle2.LJIIIIZZ;
                if (animatedNumber7 != null) {
                    animatedNumberLJIIIIZZ7 = animatedNumber7.LJIIIIZZ();
                } else {
                    animatedNumberLJIIIIZZ7 = null;
                }
                AnimatedNumber animatedNumber8 = textStyle2.LJIIIZ;
                if (animatedNumber8 != null) {
                    animatedNumberLJIIIIZZ8 = animatedNumber8.LJIIIIZZ();
                } else {
                    animatedNumberLJIIIIZZ8 = null;
                }
                AnimatedNumber animatedNumber9 = textStyle2.LJIIJ;
                if (animatedNumber9 != null) {
                    animatedNumberLJIIIIZZ9 = animatedNumber9.LJIIIIZZ();
                } else {
                    animatedNumberLJIIIIZZ9 = null;
                }
                AnimatedNumber animatedNumber10 = textStyle2.LJIIJJI;
                if (animatedNumber10 != null) {
                    animatedNumberLJIIIIZZ10 = animatedNumber10.LJIIIIZZ();
                } else {
                    animatedNumberLJIIIIZZ10 = null;
                }
                AnimatedNumber animatedNumber11 = textStyle2.LJIIL;
                if (animatedNumber11 != null) {
                    animatedNumberLJIIIIZZ11 = animatedNumber11.LJIIIIZZ();
                } else {
                    animatedNumberLJIIIIZZ11 = null;
                }
                AnimatedNumber animatedNumber12 = textStyle2.LJIILIIL;
                if (animatedNumber12 != null) {
                    animatedNumberLJIIIIZZ12 = animatedNumber12.LJIIIIZZ();
                } else {
                    animatedNumberLJIIIIZZ12 = null;
                }
                textStyle = new TextStyle(animatedNumberLJIIIIZZ, animatedColorLJIIIIZZ, animatedNumberLJIIIIZZ2, animatedNumberLJIIIIZZ3, animatedNumberLJIIIIZZ4, animatedNumberLJIIIIZZ5, animatedColorLJIIIIZZ2, animatedNumberLJIIIIZZ6, animatedNumberLJIIIIZZ7, animatedNumberLJIIIIZZ8, animatedNumberLJIIIIZZ9, animatedNumberLJIIIIZZ10, animatedNumberLJIIIIZZ11, animatedNumberLJIIIIZZ12);
            } else {
                textStyle = null;
            }
            arrayList3.add(new TextRange(str2, textStyle));
        }
        AnimatedTextDocument animatedTextDocument = textData.LIZIZ;
        List<TextDocumentKeyframe> list4 = animatedTextDocument.LIZ;
        AnimatedTextDocument animatedTextDocument2 = new AnimatedTextDocument(animatedTextDocument.LIZJ, animatedTextDocument.LIZIZ, animatedTextDocument.LIZLLL, list4);
        TextAlignment textAlignment = textData.LIZJ;
        textAlignment.getClass();
        AnimatedVector2 animatedVector2 = textAlignment.LIZ;
        if (animatedVector2 != null) {
            animatedVector2LJIIIIZZ = animatedVector2.LJIIIIZZ();
        } else {
            animatedVector2LJIIIIZZ = null;
        }
        return new TextLayer(transformLJJIJIIJI, num, f, f2, f3, str, f4, num2, z, arrayList, bool, arrayList2, new TextData(arrayList3, animatedTextDocument2, new TextAlignment(animatedVector2LJIIIIZZ, textAlignment.LIZIZ)), this.LJJIJ, this.LJJIJIIJI, this.LJJIJIIJIL, this.LJJIJIL, this.LJJIJL);
    }

    @Override // X.C0EUM
    public final void setEffects(List<? extends LayerEffect> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LJJIIZ = list;
    }

    public final C1990607kD LJJIJIIJIL(int i) {
        for (int size = ((ArrayList) this.LJJJJIZL).size(); size < i; size++) {
            ((ArrayList) this.LJJJJIZL).add(new C1990607kD(0));
        }
        return (C1990607kD) ((ArrayList) this.LJJJJIZL).get(i - 1);
    }

    public static List LJJIJIL(String str) {
        List<String> listSplit = new Regex("\r").split(new Regex("\n").replace(new Regex("\u0003").replace(new Regex("\r\n").replace(str, "\r"), "\r"), "\r"), 0);
        if (!listSplit.isEmpty()) {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    return CollectionsKt___CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                }
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C0EUN, X.C0EUM
    public final C0EU1 LJII(C0EUW c0euw, C0EV2 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        C0EU1 c0eu1LJII = super.LJII(c0euw, state);
        boolean z = c0eu1LJII instanceof C0EU2;
        this.LJJIIZI.LIZIZ.getClass();
        return c0eu1LJII;
    }

    public final C0FCH LJJIJL(InterfaceC376370EiW interfaceC376370EiW, InterfaceC371120Ea3 interfaceC371120Ea3, LayoutDirection layoutDirection) {
        C0FCH c0fch = this.LJJJIL;
        if (c0fch != null && Intrinsics.areEqual(this.LJJJJI, interfaceC371120Ea3) && this.LJJJJ == layoutDirection) {
            return c0fch;
        }
        C0FCH c0fch2 = new C0FCH(interfaceC376370EiW, interfaceC371120Ea3, layoutDirection, 8);
        this.LJJJJ = layoutDirection;
        this.LJJJJI = interfaceC371120Ea3;
        this.LJJJIL = c0fch2;
        return c0fch2;
    }

    public static void LJJIJ(C391700FHh c391700FHh, C369700EUr c369700EUr, InterfaceC388360F4l interfaceC388360F4l) {
        C390400FCh c390400FCh;
        if (!ULong.m2047equalsimpl0(c369700EUr.LIZIZ, C0FBA.LJI) && c369700EUr.LIZJ != 0.0f) {
            S s = c369700EUr.LIZ;
            Float fValueOf = null;
            if ((s instanceof C390400FCh) && (c390400FCh = (C390400FCh) s) != null) {
                fValueOf = Float.valueOf(c390400FCh.LIZ);
            }
            if (Intrinsics.areEqual(fValueOf, 0.0f)) {
                return;
            }
            long jLIZIZ = c369700EUr.LIZIZ;
            float alpha = c369700EUr.LIZJ;
            long j = C0EYM.LIZIZ;
            InterfaceC388360F4l.g4.getClass();
            int i = C0F3P.LIZIZ;
            C0FI9 c0fi9 = c391700FHh.LIZ.LIZIZ.LIZ;
            C0FD6 c0fd6 = c0fi9.LJIILIIL;
            C0FIX c0fix = c0fi9.LJIIL;
            AbstractC390430FCk abstractC390430FCk = c0fi9.LJIILJJIL;
            C389950FAo c389950FAoLJJIJ = interfaceC388360F4l.LJJIJ();
            long jLIZIZ2 = c389950FAoLJJIJ.LIZIZ();
            c389950FAoLJJIJ.getCanvas().save();
            C372470EcE c372470EcE = c389950FAoLJJIJ.LIZ;
            c372470EcE.LJFF(C0EYM.LIZLLL(j), C0EYM.LJ(j));
            if (c391700FHh.LIZ() && c391700FHh.LIZ.LJFF != 3) {
                long j2 = c391700FHh.LIZJ;
                c372470EcE.LIZIZ(0.0f, 0.0f, (int) (j2 >> 32), C0F47.LIZIZ(j2), 1);
            }
            C0F22 brush = c391700FHh.LIZ.LIZIZ.LIZ.LIZ.getBrush();
            if (brush != null && jLIZIZ == C0FBA.LJII) {
                C391690FHg c391690FHg = c391700FHh.LIZIZ;
                InterfaceC372460EcD canvas = interfaceC388360F4l.LJJIJ().getCanvas();
                if (Float.isNaN(alpha)) {
                    alpha = c391700FHh.LIZ.LIZIZ.LIZ.LIZ.getAlpha();
                }
                c391690FHg.LIZIZ(canvas, brush, alpha, c0fd6, c0fix, abstractC390430FCk, i);
            } else {
                C391690FHg c391690FHg2 = c391700FHh.LIZIZ;
                InterfaceC372460EcD canvas2 = interfaceC388360F4l.LJJIJ().getCanvas();
                if (jLIZIZ == C0FBA.LJII) {
                    jLIZIZ = c391700FHh.LIZ.LIZIZ.LIZIZ();
                }
                c391690FHg2.LIZ(canvas2, C369710EUs.LIZ(alpha, jLIZIZ), c0fd6, c0fix, abstractC390430FCk, i);
            }
            c389950FAoLJJIJ.getCanvas().restore();
            c389950FAoLJJIJ.LIZ(jLIZIZ2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0194, code lost:
    
        r12 = r12 + java.lang.Character.charCount(r14);
        r0 = (r0 * 31) + r14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJI(X.C0EV2 r32, float r33, X.InterfaceC388360F4l r34, io.github.alexzhirkevich.compottie.internal.helpers.text.TextDocument r35) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.github.alexzhirkevich.compottie.internal.layers.TextLayer.LJJIJIIJI(X.0EV2, float, X.0F4l, io.github.alexzhirkevich.compottie.internal.helpers.text.TextDocument):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0305 A[PHI: r8
      0x0305: PHI (r8v5 java.util.Map<java.lang.String, io.github.alexzhirkevich.compottie.internal.assets.CharacterData>) = 
      (r8v4 java.util.Map<java.lang.String, io.github.alexzhirkevich.compottie.internal.assets.CharacterData>)
      (r8v9 java.util.Map<java.lang.String, io.github.alexzhirkevich.compottie.internal.assets.CharacterData>)
     binds: [B:135:0x02b8, B:152:0x0303] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x044d A[PHI: r0 r8
      0x044d: PHI (r0v133 io.github.alexzhirkevich.compottie.assets.LottieFontSpec) = 
      (r0v120 io.github.alexzhirkevich.compottie.assets.LottieFontSpec)
      (r0v136 io.github.alexzhirkevich.compottie.assets.LottieFontSpec)
     binds: [B:97:0x0208, B:95:0x0204] A[DONT_GENERATE, DONT_INLINE]
      0x044d: PHI (r8v14 X.0F1h) = (r8v12 X.0F1h), (r8v15 X.0F1h) binds: [B:97:0x0208, B:95:0x0204] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0454  */
    @Override // X.C0EUN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIFFI(X.InterfaceC388360F4l r41, float[] r42, float r43, X.C0EV2 r44) {
        /*
            Method dump skipped, instructions count: 1246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.github.alexzhirkevich.compottie.internal.layers.TextLayer.LJJIFFI(X.0F4l, float[], float, X.0EV2):void");
    }

    @Override // X.C0EUN, X.C0EUF
    public final void LJIILLIIL(InterfaceC388360F4l drawScope, float[] parentMatrix, boolean z, C0EV2 state, C369590EUg outBounds) {
        Intrinsics.checkNotNullParameter(drawScope, "drawScope");
        Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(outBounds, "outBounds");
        super.LJIILLIIL(drawScope, parentMatrix, z, state, outBounds);
        Animation animation = state.LIZ.LIZ;
        outBounds.LIZJ(0.0f, 0.0f, animation.LIZIZ, animation.LIZJ);
    }

    public final List<C1990607kD> LJJIL(C0FCH c0fch, String str, float f, float f2, float f3, Map<String, CharacterData> map) {
        char c;
        float f4;
        int i;
        boolean z;
        int i2;
        boolean z2;
        float fFloatValue;
        Float f5;
        int length = str.length();
        float f6 = 0.0f;
        int i3 = 0;
        int i4 = 0;
        boolean z3 = false;
        float f7 = 0.0f;
        int i5 = 0;
        float f8 = 0.0f;
        for (int i6 = 0; i6 < length; i6++) {
            char cCharAt = str.charAt(i6);
            if (map != null) {
                CharacterData characterData = map.get(String.valueOf(str.charAt(i6)));
                if (characterData != null && (f5 = characterData.LJ) != null) {
                    fFloatValue = f5.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                f4 = (fFloatValue * f) + f3;
                c = ' ';
            } else {
                c = ' ';
                f4 = ((int) (C0FCH.LIZ(c0fch, String.valueOf(str.charAt(i6)), this.LJJJJJ, 0, 1020).LIZJ >> 32)) + f3;
            }
            if (cCharAt == c) {
                f8 = f4;
                z3 = true;
            } else if (z3) {
                f7 = f4;
                i5 = i6;
                z3 = false;
            } else {
                f7 += f4;
            }
            f6 += f4;
            if (f2 > 0.0f && f6 >= f2 && cCharAt != c) {
                i3++;
                C1990607kD c1990607kDLJJIJIIJIL = LJJIJIIJIL(i3);
                if (i5 == i4) {
                    String strSubstring = str.substring(i4, i6);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    int length2 = strSubstring.length() - 1;
                    int i7 = 0;
                    boolean z4 = false;
                    while (i7 <= length2) {
                        if (!z4) {
                            i2 = i7;
                        } else {
                            i2 = length2;
                        }
                        if (Intrinsics.compare((int) strSubstring.charAt(i2), 32) <= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z4) {
                            if (!z2) {
                                z4 = true;
                            } else {
                                i7++;
                            }
                        } else {
                            if (!z2) {
                                break;
                            }
                            length2--;
                        }
                    }
                    String string = strSubstring.subSequence(i7, length2 + 1).toString();
                    c1990607kDLJJIJIIJIL.getClass();
                    c1990607kDLJJIJIIJIL.LIZ = string;
                    c1990607kDLJJIJIIJIL.LIZIZ = (f6 - f4) - ((string.length() - strSubstring.length()) * f8);
                    f6 = f4;
                    f7 = f4;
                    i4 = i6;
                    i5 = i6;
                } else {
                    String strSubstring2 = str.substring(i4, i5 - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    int length3 = strSubstring2.length() - 1;
                    int i8 = 0;
                    boolean z5 = false;
                    while (i8 <= length3) {
                        if (!z5) {
                            i = i8;
                        } else {
                            i = length3;
                        }
                        if (Intrinsics.compare((int) strSubstring2.charAt(i), 32) <= 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z5) {
                            if (!z) {
                                z5 = true;
                            } else {
                                i8++;
                            }
                        } else {
                            if (!z) {
                                break;
                            }
                            length3--;
                        }
                    }
                    String string2 = strSubstring2.subSequence(i8, length3 + 1).toString();
                    c1990607kDLJJIJIIJIL.getClass();
                    c1990607kDLJJIJIIJIL.LIZ = string2;
                    c1990607kDLJJIJIIJIL.LIZIZ = ((f6 - f7) - ((strSubstring2.length() - string2.length()) * f8)) - f8;
                    f6 = f7;
                    i4 = i5;
                }
            }
        }
        if (f6 > 0.0f) {
            i3++;
            C1990607kD c1990607kDLJJIJIIJIL2 = LJJIJIIJIL(i3);
            String strSubstring3 = str.substring(i4);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            c1990607kDLJJIJIIJIL2.getClass();
            c1990607kDLJJIJIIJIL2.LIZ = strSubstring3;
            c1990607kDLJJIJIIJIL2.LIZIZ = f6;
        }
        return ((ArrayList) this.LJJJJIZL).subList(0, i3);
    }

    public final boolean LJJIJLIJ(C0EV2 c0ev2, InterfaceC372460EcD interfaceC372460EcD, TextDocument textDocument, int i, float f, float f2, boolean z) {
        long jLJII;
        long jLIZ;
        TextStyle textStyle;
        AnimatedNumber animatedNumber;
        List<Float> list = textDocument.LJIIIIZZ;
        float fFloatValue = 0.0f;
        if (list != null) {
            jLJII = C0EYM.LJII(C369340ETh.LIZLLL(list), C0EX3.LIZ(0.0f, (f2 / 100.0f) * textDocument.LJFF));
        } else {
            jLJII = C0EYM.LIZIZ;
        }
        List<Float> list2 = textDocument.LJII;
        if (list2 != null) {
            jLIZ = C386410Eyi.LIZ(list2.get(0).floatValue(), list2.get(1).floatValue());
        } else {
            jLIZ = C387000Ezf.LIZIZ;
        }
        TextRange textRange = this.LJJJI;
        if (textRange != null && (textStyle = textRange.LIZIZ) != null && (animatedNumber = textStyle.LJIIL) != null) {
            fFloatValue = animatedNumber.LIZIZ(c0ev2).floatValue();
        }
        float fLJ = (i * (textDocument.LJI + fFloatValue)) + C0EYM.LJ(jLJII);
        if (z) {
            fLJ -= textDocument.LJFF;
        }
        if (c0ev2.LIZ() && fLJ >= C0EYM.LJ(jLJII) + C387000Ezf.LIZIZ(jLIZ) + textDocument.LJFF) {
            return false;
        }
        byte b = textDocument.LJIIJ;
        TextJustify.Companion.getClass();
        if (b != 0 && b != TextJustify.LIZLLL) {
            if (b != TextJustify.LIZIZ && b != TextJustify.LJ) {
                if (b == TextJustify.LIZJ || b == TextJustify.LJFF) {
                    interfaceC372460EcD.LJII(C0EYM.LIZLLL(jLJII) + ((C387000Ezf.LIZLLL(jLIZ) - f) / 2.0f), fLJ);
                }
                return true;
            }
            interfaceC372460EcD.LJII((C0EYM.LIZLLL(jLJII) + C387000Ezf.LIZLLL(jLIZ)) - f, fLJ);
            return true;
        }
        interfaceC372460EcD.LJII(C0EYM.LIZLLL(jLJII), fLJ);
        return true;
    }

    public TextLayer(Transform transform, Integer num, Float f, Float f2, Float f3, String str, float f4, Integer num2, boolean z, List list, Boolean bool, List effects, TextData textData, boolean z2, MatteMode matteMode, Integer num3, Boolean bool2, byte b) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(textData, "textData");
        this.LJIJI = transform;
        this.LJIJJ = num;
        this.LJIJJLI = f;
        this.LJIL = f2;
        this.LJJ = f3;
        this.LJJI = str;
        this.LJJIFFI = f4;
        this.LJJII = num2;
        this.LJJIII = z;
        this.LJJIIJ = list;
        this.LJJIIJZLJL = bool;
        this.LJJIIZ = effects;
        this.LJJIIZI = textData;
        this.LJJIJ = z2;
        this.LJJIJIIJI = matteMode;
        this.LJJIJIIJIL = num3;
        this.LJJIJIL = bool2;
        this.LJJIJL = b;
        this.LJJIJLIJ = new C369700EUr<>(C390410FCi.LIZ);
        C0FJN c0fjnLIZ = C0FEF.LIZ();
        c0fjnLIZ.LJIIJ();
        this.LJJIL = c0fjnLIZ;
        this.LJJIZ = new C369700EUr<>(new C390400FCh(0.0f, 0.0f, 0, 0, 30));
        C0FJN c0fjnLIZ2 = C0FEF.LIZ();
        c0fjnLIZ2.LJIIJ();
        c0fjnLIZ2.LIZIZ(1);
        this.LJJJ = c0fjnLIZ2;
        this.LJJJI = (TextRange) CollectionsKt___CollectionsKt.firstOrNull((List) textData.LIZ);
        this.LJJJJIZL = new ArrayList();
        this.LJJJJJ = C0FI8.LIZLLL;
        this.LJJJJJL = new LinkedHashMap();
        this.LJJJJL = new StringBuilder(2);
        this.LJJJJLI = C0EUY.LIZ();
    }

    public TextLayer(int i, Transform transform, Integer num, Float f, Float f2, Float f3, String str, float f4, Integer num2, boolean z, List list, Boolean bool, List list2, TextData textData, boolean z2, MatteMode matteMode, Integer num3, Boolean bool2, LottieBlendMode lottieBlendMode) {
        float f5 = f4;
        List list3 = list2;
        if (4096 != (i & 4096)) {
            PluginExceptionsKt.throwMissingFieldException(i, 4096, TextLayer$$serializer.LIZIZ);
        }
        this.LJIJI = (i & 1) == 0 ? new Transform(0) : transform;
        if ((i & 2) == 0) {
            this.LJIJJ = null;
        } else {
            this.LJIJJ = num;
        }
        if ((i & 4) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = f;
        }
        if ((i & 8) == 0) {
            this.LJIL = null;
        } else {
            this.LJIL = f2;
        }
        if ((i & 16) == 0) {
            this.LJJ = null;
        } else {
            this.LJJ = f3;
        }
        if ((i & 32) == 0) {
            this.LJJI = null;
        } else {
            this.LJJI = str;
        }
        this.LJJIFFI = (i & 64) == 0 ? 1.0f : f5;
        if ((i & 128) == 0) {
            this.LJJII = null;
        } else {
            this.LJJII = num2;
        }
        if ((i & 256) == 0) {
            this.LJJIII = false;
        } else {
            this.LJJIII = z;
        }
        if ((i & 512) == 0) {
            this.LJJIIJ = null;
        } else {
            this.LJJIIJ = list;
        }
        if ((i & 1024) == 0) {
            this.LJJIIJZLJL = null;
        } else {
            this.LJJIIJZLJL = bool;
        }
        this.LJJIIZ = (i & 2048) == 0 ? CollectionsKt__CollectionsKt.emptyList() : list3;
        this.LJJIIZI = textData;
        if ((i & 8192) == 0) {
            this.LJJIJ = false;
        } else {
            this.LJJIJ = z2;
        }
        if ((i & 16384) == 0) {
            this.LJJIJIIJI = null;
        } else {
            this.LJJIJIIJI = matteMode;
        }
        if ((32768 & i) == 0) {
            this.LJJIJIIJIL = null;
        } else {
            this.LJJIJIIJIL = num3;
        }
        if ((65536 & i) == 0) {
            this.LJJIJIL = null;
        } else {
            this.LJJIJIL = bool2;
        }
        if ((i & 131072) == 0) {
            LottieBlendMode.Companion.getClass();
            this.LJJIJL = (byte) 0;
        } else {
            this.LJJIJL = lottieBlendMode.LIZ;
        }
        this.LJJIJLIJ = new C369700EUr<>(C390410FCi.LIZ);
        C0FJN c0fjnLIZ = C0FEF.LIZ();
        c0fjnLIZ.LJIIJ();
        this.LJJIL = c0fjnLIZ;
        this.LJJIZ = new C369700EUr<>(new C390400FCh(0.0f, 0.0f, 0, 0, 30));
        C0FJN c0fjnLIZ2 = C0FEF.LIZ();
        c0fjnLIZ2.LJIIJ();
        c0fjnLIZ2.LIZIZ(1);
        this.LJJJ = c0fjnLIZ2;
        this.LJJJI = (TextRange) CollectionsKt___CollectionsKt.firstOrNull((List) textData.LIZ);
        this.LJJJIL = null;
        this.LJJJJ = null;
        this.LJJJJI = null;
        this.LJJJJIZL = new ArrayList();
        this.LJJJJJ = C0FI8.LIZLLL;
        this.LJJJJJL = new LinkedHashMap();
        this.LJJJJL = new StringBuilder(2);
        this.LJJJJLI = C0EUY.LIZ();
    }
}
