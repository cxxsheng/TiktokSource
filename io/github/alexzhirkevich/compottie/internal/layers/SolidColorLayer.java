package io.github.alexzhirkevich.compottie.internal.layers;

import X.C0EU7;
import X.C0EUM;
import X.C0EUN;
import X.C0EUP;
import X.C0EUY;
import X.C0EV2;
import X.C0EX3;
import X.C0EYM;
import X.C0F8Z;
import X.C0FB9;
import X.C0FBA;
import X.C0FEF;
import X.C0FJN;
import X.C0FJY;
import X.C369130ESm;
import X.C369590EUg;
import X.InterfaceC388360F4l;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.effects.LayerEffect;
import io.github.alexzhirkevich.compottie.internal.helpers.LottieBlendMode;
import io.github.alexzhirkevich.compottie.internal.helpers.Mask;
import io.github.alexzhirkevich.compottie.internal.helpers.MatteMode;
import io.github.alexzhirkevich.compottie.internal.helpers.Transform;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SolidColorLayer extends C0EUN {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJJIL = {null, new C369130ESm(), null, null, null, null, null, null, null, null, null, null, new C369130ESm(), null, new ArrayListSerializer(C0EUP.LIZ), null, null, null, null, new ArrayListSerializer(LayerEffect.Companion.serializer())};
    public final Transform LJIJI;
    public final boolean LJIJJ;
    public final Integer LJIJJLI;
    public final byte LJIL;
    public final Float LJJ;
    public final Float LJJI;
    public final Float LJJIFFI;
    public final String LJJII;
    public final float LJJIII;
    public final Integer LJJIIJ;
    public final MatteMode LJJIIJZLJL;
    public final Integer LJJIIZ;
    public final Boolean LJJIIZI;
    public final boolean LJJIJ;
    public final List<Mask> LJJIJIIJI;
    public final Boolean LJJIJIIJIL;
    public final float LJJIJIL;
    public final float LJJIJL;
    public final String LJJIJLIJ;
    public List<? extends LayerEffect> LJJIL;
    public final C369590EUg LJJIZ;
    public final C0FJN LJJJ;
    public final C0FJY LJJJI;

    public SolidColorLayer() {
        throw null;
    }

    public static final class Companion {
        public final KSerializer<SolidColorLayer> serializer() {
            return SolidColorLayer$$serializer.LIZ;
        }
    }

    @Override // X.C0EUM
    public final boolean LIZ() {
        return this.LJJIJ;
    }

    @Override // X.C0EUM
    public final boolean LJI() {
        return this.LJIJJ;
    }

    @Override // X.C0EUM
    public final float LJIIIIZZ() {
        return this.LJJIII;
    }

    @Override // X.C0EUM
    public final MatteMode LJIIIZ() {
        return this.LJJIIJZLJL;
    }

    @Override // X.C0EUM
    public final Integer LJIIJ() {
        return this.LJJIIZ;
    }

    @Override // X.C0EUM
    public final Float LJIIJJI() {
        return this.LJJI;
    }

    @Override // X.C0EUM
    public final Boolean LJIILIIL() {
        return this.LJJIIZI;
    }

    @Override // X.C0EUM
    public final List<Mask> LJIILL() {
        return this.LJJIJIIJI;
    }

    @Override // X.C0EUM
    public final Transform LJIIZILJ() {
        return this.LJIJI;
    }

    @Override // X.C0EUM
    public final Boolean LJIJI() {
        return this.LJJIJIIJIL;
    }

    @Override // X.C0EUM
    public final byte LJIJJ() {
        return this.LJIL;
    }

    @Override // X.C0EUM
    public final Float LJIL() {
        return this.LJJ;
    }

    @Override // X.C0EUM
    public final List<LayerEffect> getEffects() {
        return this.LJJIL;
    }

    @Override // X.C0EUM
    public final Integer getIndex() {
        return this.LJIJJLI;
    }

    @Override // X.C0EUG
    public final String getName() {
        return this.LJJII;
    }

    @Override // X.C0EUM
    public final Integer getParent() {
        return this.LJJIIJ;
    }

    @Override // X.C0EUM
    public final Float getStartTime() {
        return this.LJJIFFI;
    }

    @Override // X.C0EUM
    public final C0EUM LIZIZ() {
        ArrayList arrayList;
        Transform transformLJJIJIIJI = this.LJIJI.LJJIJIIJI();
        boolean z = this.LJIJJ;
        Integer num = this.LJIJJLI;
        byte b = this.LJIL;
        Float f = this.LJJ;
        Float f2 = this.LJJI;
        Float f3 = this.LJJIFFI;
        String str = this.LJJII;
        float f4 = this.LJJIII;
        Integer num2 = this.LJJIIJ;
        MatteMode matteMode = this.LJJIIJZLJL;
        Integer num3 = this.LJJIIZ;
        Boolean bool = this.LJJIIZI;
        boolean z2 = this.LJJIJ;
        List<Mask> list = this.LJJIJIIJI;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Mask) it.next()).LIZ());
            }
        } else {
            arrayList = null;
        }
        Boolean bool2 = this.LJJIJIIJIL;
        float f5 = this.LJJIJIL;
        float f6 = this.LJJIJL;
        String str2 = this.LJJIJLIJ;
        List<? extends LayerEffect> list2 = this.LJJIL;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((LayerEffect) it2.next()).LIZIZ());
        }
        return new SolidColorLayer(transformLJJIJIIJI, z, num, b, f, f2, f3, str, f4, num2, matteMode, num3, bool, z2, arrayList, bool2, f5, f6, str2, arrayList2);
    }

    @Override // X.C0EUM
    public final void setEffects(List<? extends LayerEffect> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LJJIL = list;
    }

    @Override // X.C0EUN
    public final void LJJIFFI(InterfaceC388360F4l drawScope, float[] parentMatrix, float f, C0EV2 state) {
        float fLJI;
        Intrinsics.checkNotNullParameter(drawScope, "drawScope");
        Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.LJJIJ) {
            return;
        }
        C0FJN c0fjn = this.LJJJ;
        AnimatedNumber animatedNumber = this.LJIJI.LJIIL;
        if (animatedNumber != null) {
            fLJI = C0EU7.LJI(animatedNumber, state);
        } else {
            fLJI = 1.0f;
        }
        c0fjn.setAlpha(RangesKt___RangesKt.coerceIn(f * fLJI, 0.0f, 1.0f));
        if (this.LJJJ.getAlpha() == 0.0f) {
            return;
        }
        this.LJJJI.reset();
        long jLIZJ = C0EUY.LIZJ(C0EYM.LIZIZ, parentMatrix);
        this.LJJJI.LIZIZ(C0EYM.LIZLLL(jLIZJ), C0EYM.LJ(jLIZJ));
        long jLIZJ2 = C0EUY.LIZJ(C0EX3.LIZ(this.LJJIJIL, 0.0f), parentMatrix);
        this.LJJJI.LJIILJJIL(C0EYM.LIZLLL(jLIZJ2), C0EYM.LJ(jLIZJ2));
        long jLIZJ3 = C0EUY.LIZJ(C0EX3.LIZ(this.LJJIJIL, this.LJJIJL), parentMatrix);
        this.LJJJI.LJIILJJIL(C0EYM.LIZLLL(jLIZJ3), C0EYM.LJ(jLIZJ3));
        long jLIZJ4 = C0EUY.LIZJ(C0EX3.LIZ(0.0f, this.LJJIJL), parentMatrix);
        this.LJJJI.LJIILJJIL(C0EYM.LIZLLL(jLIZJ4), C0EYM.LJ(jLIZJ4));
        this.LJJJI.close();
        drawScope.LJJIJ().getCanvas().LJIILLIIL(this.LJJJI, this.LJJJ);
    }

    @Override // X.C0EUN, X.C0EUF
    public final void LJIILLIIL(InterfaceC388360F4l drawScope, float[] parentMatrix, boolean z, C0EV2 state, C369590EUg outBounds) {
        Intrinsics.checkNotNullParameter(drawScope, "drawScope");
        Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(outBounds, "outBounds");
        super.LJIILLIIL(drawScope, parentMatrix, z, state, outBounds);
        this.LJJIZ.LIZJ(0.0f, 0.0f, this.LJJIJIL, this.LJJIJL);
        C0EUY.LIZLLL(this.LIZIZ, this.LJJIZ);
        C369590EUg other = this.LJJIZ;
        Intrinsics.checkNotNullParameter(other, "other");
        outBounds.LIZJ(other.LIZ, other.LIZIZ, other.LIZJ, other.LIZLLL);
    }

    public SolidColorLayer(Transform transform, boolean z, Integer num, byte b, Float f, Float f2, Float f3, String str, float f4, Integer num2, MatteMode matteMode, Integer num3, Boolean bool, boolean z2, List list, Boolean bool2, float f5, float f6, String colorHex, List effects) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(transform, "transform");
        Intrinsics.checkNotNullParameter(colorHex, "colorHex");
        Intrinsics.checkNotNullParameter(effects, "effects");
        this.LJIJI = transform;
        this.LJIJJ = z;
        this.LJIJJLI = num;
        this.LJIL = b;
        this.LJJ = f;
        this.LJJI = f2;
        this.LJJIFFI = f3;
        this.LJJII = str;
        this.LJJIII = f4;
        this.LJJIIJ = num2;
        this.LJJIIJZLJL = matteMode;
        this.LJJIIZ = num3;
        this.LJJIIZI = bool;
        this.LJJIJ = z2;
        this.LJJIJIIJI = list;
        this.LJJIJIIJIL = bool2;
        this.LJJIJIL = f5;
        this.LJJIJL = f6;
        this.LJJIJLIJ = colorHex;
        this.LJJIL = effects;
        this.LJJIZ = new C369590EUg();
        C0FJN c0fjnLIZ = C0FEF.LIZ();
        c0fjnLIZ.LJIIJ();
        try {
            List listChunked = StringsKt___StringsKt.chunked(StringsKt__StringsKt.substringAfter$default(colorHex, "#", (String) null, 2, (Object) null), 2);
            ArrayList arrayList = new ArrayList(listChunked.size());
            int size = listChunked.size();
            for (int i = 0; i < size; i++) {
                String str2 = (String) listChunked.get(i);
                CharsKt.checkRadix(16);
                arrayList.add(Integer.valueOf(Integer.parseInt(str2, 16)));
            }
            int iIntValue2 = ((Number) arrayList.get(0)).intValue();
            int iIntValue3 = ((Number) arrayList.get(1)).intValue();
            int iIntValue4 = ((Number) arrayList.get(2)).intValue();
            if (arrayList.size() == 4) {
                iIntValue = ((Number) CollectionsKt___CollectionsKt.last((List) arrayList)).intValue();
            } else {
                iIntValue = 255;
            }
            c0fjnLIZ.LJII(C0FB9.LIZJ(iIntValue2, iIntValue3, iIntValue4, iIntValue));
        } catch (Throwable unused) {
            c0fjnLIZ.LJII(C0FBA.LJI);
        }
        this.LJJJ = c0fjnLIZ;
        this.LJJJI = C0F8Z.LIZ();
    }

    public SolidColorLayer(int i, Transform transform, boolean z, Integer num, LottieBlendMode lottieBlendMode, Float f, Float f2, Float f3, String str, float f4, Integer num2, MatteMode matteMode, Integer num3, Boolean bool, boolean z2, List list, Boolean bool2, float f5, float f6, String str2, List list2) {
        int iIntValue;
        List list3 = list2;
        float f7 = f4;
        if (458752 != (i & 458752)) {
            PluginExceptionsKt.throwMissingFieldException(i, 458752, SolidColorLayer$$serializer.LIZIZ);
        }
        this.LJIJI = (i & 1) == 0 ? new Transform(0) : transform;
        if ((i & 2) == 0) {
            this.LJIJJ = false;
        } else {
            this.LJIJJ = z;
        }
        if ((i & 4) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = num;
        }
        if ((i & 8) == 0) {
            LottieBlendMode.Companion.getClass();
            this.LJIL = (byte) 0;
        } else {
            this.LJIL = lottieBlendMode.LIZ;
        }
        if ((i & 16) == 0) {
            this.LJJ = null;
        } else {
            this.LJJ = f;
        }
        if ((i & 32) == 0) {
            this.LJJI = null;
        } else {
            this.LJJI = f2;
        }
        if ((i & 64) == 0) {
            this.LJJIFFI = null;
        } else {
            this.LJJIFFI = f3;
        }
        if ((i & 128) == 0) {
            this.LJJII = null;
        } else {
            this.LJJII = str;
        }
        this.LJJIII = (i & 256) == 0 ? 1.0f : f7;
        if ((i & 512) == 0) {
            this.LJJIIJ = null;
        } else {
            this.LJJIIJ = num2;
        }
        if ((i & 1024) == 0) {
            this.LJJIIJZLJL = null;
        } else {
            this.LJJIIJZLJL = matteMode;
        }
        if ((i & 2048) == 0) {
            this.LJJIIZ = null;
        } else {
            this.LJJIIZ = num3;
        }
        if ((i & 4096) == 0) {
            this.LJJIIZI = null;
        } else {
            this.LJJIIZI = bool;
        }
        if ((i & 8192) == 0) {
            this.LJJIJ = false;
        } else {
            this.LJJIJ = z2;
        }
        if ((i & 16384) == 0) {
            this.LJJIJIIJI = null;
        } else {
            this.LJJIJIIJI = list;
        }
        if ((32768 & i) == 0) {
            this.LJJIJIIJIL = null;
        } else {
            this.LJJIJIIJIL = bool2;
        }
        this.LJJIJIL = f5;
        this.LJJIJL = f6;
        this.LJJIJLIJ = str2;
        this.LJJIL = (i & 524288) == 0 ? CollectionsKt__CollectionsKt.emptyList() : list3;
        this.LJJIZ = new C369590EUg();
        C0FJN c0fjnLIZ = C0FEF.LIZ();
        c0fjnLIZ.LJIIJ();
        try {
            List listChunked = StringsKt___StringsKt.chunked(StringsKt__StringsKt.substringAfter$default(str2, "#", (String) null, 2, (Object) null), 2);
            ArrayList arrayList = new ArrayList(listChunked.size());
            int size = listChunked.size();
            for (int i2 = 0; i2 < size; i2++) {
                String str3 = (String) listChunked.get(i2);
                CharsKt.checkRadix(16);
                arrayList.add(Integer.valueOf(Integer.parseInt(str3, 16)));
            }
            int iIntValue2 = ((Number) arrayList.get(0)).intValue();
            int iIntValue3 = ((Number) arrayList.get(1)).intValue();
            int iIntValue4 = ((Number) arrayList.get(2)).intValue();
            if (arrayList.size() == 4) {
                iIntValue = ((Number) CollectionsKt___CollectionsKt.last((List) arrayList)).intValue();
            } else {
                iIntValue = 255;
            }
            c0fjnLIZ.LJII(C0FB9.LIZJ(iIntValue2, iIntValue3, iIntValue4, iIntValue));
        } catch (Throwable unused) {
            c0fjnLIZ.LJII(C0FBA.LJI);
        }
        this.LJJJ = c0fjnLIZ;
        this.LJJJI = C0F8Z.LIZ();
    }
}
