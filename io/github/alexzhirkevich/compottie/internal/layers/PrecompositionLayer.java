package io.github.alexzhirkevich.compottie.internal.layers;

import X.C0EUI;
import X.C0EUK;
import X.C0EUM;
import X.C0EUP;
import X.C0EV2;
import X.C0EVQ;
import X.C369130ESm;
import X.InterfaceC388360F4l;
import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.assets.LottieAsset;
import io.github.alexzhirkevich.compottie.internal.assets.PrecompositionAsset;
import io.github.alexzhirkevich.compottie.internal.effects.LayerEffect;
import io.github.alexzhirkevich.compottie.internal.helpers.LottieBlendMode;
import io.github.alexzhirkevich.compottie.internal.helpers.Mask;
import io.github.alexzhirkevich.compottie.internal.helpers.MatteMode;
import io.github.alexzhirkevich.compottie.internal.helpers.Transform;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PrecompositionLayer extends C0EUK {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJJJIZL = {null, null, null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(C0EUP.LIZ), null, new ArrayListSerializer(LayerEffect.Companion.serializer()), null, new C369130ESm(), null, null, new C369130ESm(), null, new PolymorphicSerializer(Reflection.getOrCreateKotlinClass(C0EVQ.class), new Annotation[0])};
    public final String LJJ;
    public final float LJJI;
    public final float LJJIFFI;
    public final AnimatedNumber LJJII;
    public final Integer LJJIII;
    public final Float LJJIIJ;
    public final Float LJJIIJZLJL;
    public final Float LJJIIZ;
    public final String LJJIIZI;
    public final float LJJIJ;
    public final Integer LJJIJIIJI;
    public final boolean LJJIJIIJIL;
    public final List<Mask> LJJIJIL;
    public final Boolean LJJIJL;
    public List<? extends LayerEffect> LJJIJLIJ;
    public final Transform LJJIL;
    public final boolean LJJIZ;
    public final MatteMode LJJJ;
    public final Integer LJJJI;
    public final Boolean LJJJIL;
    public final byte LJJJJ;
    public final C0EVQ LJJJJI;

    public PrecompositionLayer() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrecompositionLayer)) {
            return false;
        }
        PrecompositionLayer precompositionLayer = (PrecompositionLayer) obj;
        return Intrinsics.areEqual(this.LJJ, precompositionLayer.LJJ) && Float.compare(this.LJJI, precompositionLayer.LJJI) == 0 && Float.compare(this.LJJIFFI, precompositionLayer.LJJIFFI) == 0 && Intrinsics.areEqual(this.LJJII, precompositionLayer.LJJII) && Intrinsics.areEqual(this.LJJIII, precompositionLayer.LJJIII) && Intrinsics.areEqual((Object) this.LJJIIJ, (Object) precompositionLayer.LJJIIJ) && Intrinsics.areEqual((Object) this.LJJIIJZLJL, (Object) precompositionLayer.LJJIIJZLJL) && Intrinsics.areEqual((Object) this.LJJIIZ, (Object) precompositionLayer.LJJIIZ) && Intrinsics.areEqual(this.LJJIIZI, precompositionLayer.LJJIIZI) && Float.compare(this.LJJIJ, precompositionLayer.LJJIJ) == 0 && Intrinsics.areEqual(this.LJJIJIIJI, precompositionLayer.LJJIJIIJI) && this.LJJIJIIJIL == precompositionLayer.LJJIJIIJIL && Intrinsics.areEqual(this.LJJIJIL, precompositionLayer.LJJIJIL) && Intrinsics.areEqual(this.LJJIJL, precompositionLayer.LJJIJL) && Intrinsics.areEqual(this.LJJIJLIJ, precompositionLayer.LJJIJLIJ) && Intrinsics.areEqual(this.LJJIL, precompositionLayer.LJJIL) && this.LJJIZ == precompositionLayer.LJJIZ && Intrinsics.areEqual(this.LJJJ, precompositionLayer.LJJJ) && Intrinsics.areEqual(this.LJJJI, precompositionLayer.LJJJI) && Intrinsics.areEqual(this.LJJJIL, precompositionLayer.LJJJIL) && this.LJJJJ == precompositionLayer.LJJJJ;
    }

    public static final class Companion {
        public final KSerializer<PrecompositionLayer> serializer() {
            return PrecompositionLayer$$serializer.LIZ;
        }
    }

    @Override // X.C0EUM
    public final boolean LIZ() {
        return this.LJJIJIIJIL;
    }

    @Override // X.C0EUM
    public final boolean LJI() {
        return this.LJJIZ;
    }

    @Override // X.C0EUM
    public final float LJIIIIZZ() {
        return this.LJJIJ;
    }

    @Override // X.C0EUM
    public final MatteMode LJIIIZ() {
        return this.LJJJ;
    }

    @Override // X.C0EUM
    public final Integer LJIIJ() {
        return this.LJJJI;
    }

    @Override // X.C0EUM
    public final Float LJIIJJI() {
        return this.LJJIIJZLJL;
    }

    @Override // X.C0EUM
    public final Boolean LJIILIIL() {
        return this.LJJJIL;
    }

    @Override // X.C0EUM
    public final List<Mask> LJIILL() {
        return this.LJJIJIL;
    }

    @Override // X.C0EUM
    public final Transform LJIIZILJ() {
        return this.LJJIL;
    }

    @Override // X.C0EUM
    public final Boolean LJIJI() {
        return this.LJJIJL;
    }

    @Override // X.C0EUM
    public final byte LJIJJ() {
        return this.LJJJJ;
    }

    @Override // X.C0EUM
    public final Float LJIL() {
        return this.LJJIIJ;
    }

    @Override // X.C0EUK
    public final float LJJIJIIJI() {
        return this.LJJIFFI;
    }

    @Override // X.C0EUK
    public final AnimatedNumber LJJIJIL() {
        return this.LJJII;
    }

    @Override // X.C0EUK
    public final float LJJIJL() {
        return this.LJJI;
    }

    @Override // X.C0EUM
    public final List<LayerEffect> getEffects() {
        return this.LJJIJLIJ;
    }

    @Override // X.C0EUM
    public final Integer getIndex() {
        return this.LJJIII;
    }

    @Override // X.C0EUG
    public final String getName() {
        return this.LJJIIZI;
    }

    @Override // X.C0EUM
    public final Integer getParent() {
        return this.LJJIJIIJI;
    }

    @Override // X.C0EUM
    public final Float getStartTime() {
        return this.LJJIIZ;
    }

    @Override // X.C0EUM
    public final C0EUM LIZIZ() {
        ArrayList arrayList;
        String str = this.LJJ;
        float f = this.LJJI;
        float f2 = this.LJJIFFI;
        AnimatedNumber animatedNumber = this.LJJII;
        Integer num = this.LJJIII;
        Float f3 = this.LJJIIJ;
        Float f4 = this.LJJIIJZLJL;
        Float f5 = this.LJJIIZ;
        String str2 = this.LJJIIZI;
        float f6 = this.LJJIJ;
        Integer num2 = this.LJJIJIIJI;
        boolean z = this.LJJIJIIJIL;
        List<Mask> list = this.LJJIJIL;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Mask) it.next()).LIZ());
            }
        } else {
            arrayList = null;
        }
        Boolean bool = this.LJJIJL;
        List<? extends LayerEffect> list2 = this.LJJIJLIJ;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((LayerEffect) it2.next()).LIZIZ());
        }
        return new PrecompositionLayer(str, f, f2, animatedNumber, num, f3, f4, f5, str2, f6, num2, z, arrayList, bool, arrayList2, this.LJJIL.LJJIJIIJI(), this.LJJIZ, this.LJJJ, this.LJJJI, this.LJJJIL, this.LJJJJ);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int i;
        int iHashCode8;
        int iHashCode9;
        byte b;
        int iHashCode10;
        int iHashCode11 = ((((this.LJJ.hashCode() * 31) + Float.floatToIntBits(this.LJJI)) * 31) + Float.floatToIntBits(this.LJJIFFI)) * 31;
        AnimatedNumber animatedNumber = this.LJJII;
        int iHashCode12 = 0;
        if (animatedNumber == null) {
            iHashCode = 0;
        } else {
            iHashCode = animatedNumber.hashCode();
        }
        int i2 = (iHashCode11 + iHashCode) * 31;
        Integer num = this.LJJIII;
        if (num == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = num.hashCode();
        }
        int i3 = (i2 + iHashCode2) * 31;
        Float f = this.LJJIIJ;
        if (f == null) {
            iHashCode3 = 0;
        } else {
            iHashCode3 = f.hashCode();
        }
        int i4 = (i3 + iHashCode3) * 31;
        Float f2 = this.LJJIIJZLJL;
        if (f2 == null) {
            iHashCode4 = 0;
        } else {
            iHashCode4 = f2.hashCode();
        }
        int i5 = (i4 + iHashCode4) * 31;
        Float f3 = this.LJJIIZ;
        if (f3 == null) {
            iHashCode5 = 0;
        } else {
            iHashCode5 = f3.hashCode();
        }
        int i6 = (i5 + iHashCode5) * 31;
        String str = this.LJJIIZI;
        if (str == null) {
            iHashCode6 = 0;
        } else {
            iHashCode6 = str.hashCode();
        }
        int iFloatToIntBits = (((i6 + iHashCode6) * 31) + Float.floatToIntBits(this.LJJIJ)) * 31;
        Integer num2 = this.LJJIJIIJI;
        if (num2 == null) {
            iHashCode7 = 0;
        } else {
            iHashCode7 = num2.hashCode();
        }
        int i7 = (iFloatToIntBits + iHashCode7) * 31;
        int i8 = 1231;
        if (this.LJJIJIIJIL) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i9 = (i7 + i) * 31;
        List<Mask> list = this.LJJIJIL;
        if (list == null) {
            iHashCode8 = 0;
        } else {
            iHashCode8 = list.hashCode();
        }
        int i10 = (i9 + iHashCode8) * 31;
        Boolean bool = this.LJJIJL;
        if (bool == null) {
            iHashCode9 = 0;
        } else {
            iHashCode9 = bool.hashCode();
        }
        int iHashCode13 = (((((i10 + iHashCode9) * 31) + this.LJJIJLIJ.hashCode()) * 31) + this.LJJIL.hashCode()) * 31;
        if (!this.LJJIZ) {
            i8 = 1237;
        }
        int i11 = (iHashCode13 + i8) * 31;
        MatteMode matteMode = this.LJJJ;
        if (matteMode == null) {
            b = 0;
        } else {
            b = matteMode.LIZ;
        }
        int i12 = (i11 + b) * 31;
        Integer num3 = this.LJJJI;
        if (num3 == null) {
            iHashCode10 = 0;
        } else {
            iHashCode10 = num3.hashCode();
        }
        int i13 = (i12 + iHashCode10) * 31;
        Boolean bool2 = this.LJJJIL;
        if (bool2 != null) {
            iHashCode12 = bool2.hashCode();
        }
        return ((i13 + iHashCode12) * 31) + this.LJJJJ;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PrecompositionLayer(refId=");
        sb.append(this.LJJ);
        sb.append(", width=");
        sb.append(this.LJJI);
        sb.append(", height=");
        sb.append(this.LJJIFFI);
        sb.append(", timeRemapping=");
        sb.append(this.LJJII);
        sb.append(", index=");
        sb.append(this.LJJIII);
        sb.append(", inPoint=");
        sb.append(this.LJJIIJ);
        sb.append(", outPoint=");
        sb.append(this.LJJIIJZLJL);
        sb.append(", startTime=");
        sb.append(this.LJJIIZ);
        sb.append(", name=");
        sb.append(this.LJJIIZI);
        sb.append(", timeStretch=");
        sb.append(this.LJJIJ);
        sb.append(", parent=");
        sb.append(this.LJJIJIIJI);
        sb.append(", hidden=");
        sb.append(this.LJJIJIIJIL);
        sb.append(", masks=");
        sb.append(this.LJJIJIL);
        sb.append(", hasMask=");
        sb.append(this.LJJIJL);
        sb.append(", effects=");
        sb.append(this.LJJIJLIJ);
        sb.append(", transform=");
        sb.append(this.LJJIL);
        sb.append(", autoOrient=");
        sb.append(this.LJJIZ);
        sb.append(", matteMode=");
        sb.append(this.LJJJ);
        sb.append(", matteParent=");
        sb.append(this.LJJJI);
        sb.append(", matteTarget=");
        sb.append(this.LJJJIL);
        sb.append(", blendMode=");
        byte b = this.LJJJJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("LottieBlendMode(type=");
        sb2.append((int) b);
        sb2.append(')');
        sb.append((Object) StringBuilderCache.release(sb2));
        sb.append(')');
        return sb.toString();
    }

    @Override // X.C0EUM
    public final void setEffects(List<? extends LayerEffect> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LJJIJLIJ = list;
    }

    @Override // X.C0EUK
    public final List<C0EUM> LJJIJ(C0EV2 state) {
        PrecompositionAsset precompositionAsset;
        List<C0EUM> list;
        Intrinsics.checkNotNullParameter(state, "state");
        LottieAsset lottieAsset = state.LIZIZ.get(this.LJJ);
        if ((lottieAsset instanceof PrecompositionAsset) && (precompositionAsset = (PrecompositionAsset) lottieAsset) != null && (list = precompositionAsset.LIZJ) != null) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(list.get(i).LIZIZ());
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C0EUK, X.C0EUN
    public final void LJJIFFI(InterfaceC388360F4l drawScope, float[] parentMatrix, float f, C0EV2 state) {
        Intrinsics.checkNotNullParameter(drawScope, "drawScope");
        Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
        Intrinsics.checkNotNullParameter(state, "state");
        C0EVQ c0evq = this.LJJJJI;
        C0EVQ c0evq2 = state.LJIILIIL;
        try {
            state.LJIILIIL = c0evq;
            super.LJJIFFI(drawScope, parentMatrix, f, state);
        } finally {
            state.LJIILIIL = c0evq2;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PrecompositionLayer(String str, Float f, Float f2, float f3, Transform transform) {
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        LottieBlendMode.Companion.getClass();
        this(str, 0.0f, 0.0f, null, null, f, f2, null, null, f3, null, false, null, null, listEmptyList, transform, false, null, null, null, (byte) 0);
    }

    public PrecompositionLayer(String refId, float f, float f2, AnimatedNumber animatedNumber, Integer num, Float f3, Float f4, Float f5, String str, float f6, Integer num2, boolean z, List list, Boolean bool, List effects, Transform transform, boolean z2, MatteMode matteMode, Integer num3, Boolean bool2, byte b) {
        Intrinsics.checkNotNullParameter(refId, "refId");
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(transform, "transform");
        this.LJJ = refId;
        this.LJJI = f;
        this.LJJIFFI = f2;
        this.LJJII = animatedNumber;
        this.LJJIII = num;
        this.LJJIIJ = f3;
        this.LJJIIJZLJL = f4;
        this.LJJIIZ = f5;
        this.LJJIIZI = str;
        this.LJJIJ = f6;
        this.LJJIJIIJI = num2;
        this.LJJIJIIJIL = z;
        this.LJJIJIL = list;
        this.LJJIJL = bool;
        this.LJJIJLIJ = effects;
        this.LJJIL = transform;
        this.LJJIZ = z2;
        this.LJJJ = matteMode;
        this.LJJJI = num3;
        this.LJJJIL = bool2;
        this.LJJJJ = b;
        this.LJJJJI = new C0EUI(this);
    }

    public PrecompositionLayer(int i, String str, float f, float f2, AnimatedNumber animatedNumber, Integer num, Float f3, Float f4, Float f5, String str2, float f6, Integer num2, boolean z, List list, Boolean bool, List list2, Transform transform, boolean z2, MatteMode matteMode, Integer num3, Boolean bool2, LottieBlendMode lottieBlendMode, C0EVQ c0evq) {
        float f7 = f6;
        C0EVQ c0evq2 = c0evq;
        Transform transform2 = transform;
        List list3 = list2;
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, PrecompositionLayer$$serializer.LIZIZ);
        }
        this.LJJ = str;
        this.LJJI = f;
        this.LJJIFFI = f2;
        if ((i & 8) == 0) {
            this.LJJII = null;
        } else {
            this.LJJII = animatedNumber;
        }
        if ((i & 16) == 0) {
            this.LJJIII = null;
        } else {
            this.LJJIII = num;
        }
        if ((i & 32) == 0) {
            this.LJJIIJ = null;
        } else {
            this.LJJIIJ = f3;
        }
        if ((i & 64) == 0) {
            this.LJJIIJZLJL = null;
        } else {
            this.LJJIIJZLJL = f4;
        }
        if ((i & 128) == 0) {
            this.LJJIIZ = null;
        } else {
            this.LJJIIZ = f5;
        }
        if ((i & 256) == 0) {
            this.LJJIIZI = null;
        } else {
            this.LJJIIZI = str2;
        }
        this.LJJIJ = (i & 512) == 0 ? 1.0f : f7;
        if ((i & 1024) == 0) {
            this.LJJIJIIJI = null;
        } else {
            this.LJJIJIIJI = num2;
        }
        if ((i & 2048) == 0) {
            this.LJJIJIIJIL = false;
        } else {
            this.LJJIJIIJIL = z;
        }
        if ((i & 4096) == 0) {
            this.LJJIJIL = null;
        } else {
            this.LJJIJIL = list;
        }
        if ((i & 8192) == 0) {
            this.LJJIJL = null;
        } else {
            this.LJJIJL = bool;
        }
        this.LJJIJLIJ = (i & 16384) == 0 ? CollectionsKt__CollectionsKt.emptyList() : list3;
        this.LJJIL = (32768 & i) == 0 ? new Transform(0) : transform2;
        if ((65536 & i) == 0) {
            this.LJJIZ = false;
        } else {
            this.LJJIZ = z2;
        }
        if ((131072 & i) == 0) {
            this.LJJJ = null;
        } else {
            this.LJJJ = matteMode;
        }
        if ((262144 & i) == 0) {
            this.LJJJI = null;
        } else {
            this.LJJJI = num3;
        }
        if ((524288 & i) == 0) {
            this.LJJJIL = null;
        } else {
            this.LJJJIL = bool2;
        }
        if ((1048576 & i) == 0) {
            LottieBlendMode.Companion.getClass();
            this.LJJJJ = (byte) 0;
        } else {
            this.LJJJJ = lottieBlendMode.LIZ;
        }
        this.LJJJJI = (i & 2097152) == 0 ? new C0EUI(this) : c0evq2;
    }
}
