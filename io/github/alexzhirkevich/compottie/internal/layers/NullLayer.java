package io.github.alexzhirkevich.compottie.internal.layers;

import X.C0EUM;
import X.C0EUN;
import X.C0EUP;
import X.C0EV2;
import X.C369130ESm;
import X.C369590EUg;
import X.InterfaceC388360F4l;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class NullLayer extends C0EUN {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJIJL = {null, new C369130ESm(), null, null, null, null, null, null, null, null, null, null, new C369130ESm(), null, new ArrayListSerializer(C0EUP.LIZ), null, new ArrayListSerializer(LayerEffect.Companion.serializer())};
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
    public List<? extends LayerEffect> LJJIJIL;

    public NullLayer() {
        throw null;
    }

    @Override // X.C0EUN
    public final void LJJIFFI(InterfaceC388360F4l drawScope, float[] parentMatrix, float f, C0EV2 state) {
        Intrinsics.checkNotNullParameter(drawScope, "drawScope");
        Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
        Intrinsics.checkNotNullParameter(state, "state");
    }

    public static final class Companion {
        public final KSerializer<NullLayer> serializer() {
            return NullLayer$$serializer.LIZ;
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
        return this.LJJIJIL;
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
        List<? extends LayerEffect> list2 = this.LJJIJIL;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((LayerEffect) it2.next()).LIZIZ());
        }
        return new NullLayer(transformLJJIJIIJI, z, num, b, f, f2, f3, str, f4, num2, matteMode, num3, bool, z2, arrayList, bool2, arrayList2);
    }

    @Override // X.C0EUM
    public final void setEffects(List<? extends LayerEffect> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LJJIJIL = list;
    }

    @Override // X.C0EUN, X.C0EUF
    public final void LJIILLIIL(InterfaceC388360F4l drawScope, float[] parentMatrix, boolean z, C0EV2 state, C369590EUg outBounds) {
        Intrinsics.checkNotNullParameter(drawScope, "drawScope");
        Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(outBounds, "outBounds");
        super.LJIILLIIL(drawScope, parentMatrix, z, state, outBounds);
        outBounds.LIZJ(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public NullLayer(Transform transform, boolean z, Integer num, byte b, Float f, Float f2, Float f3, String str, float f4, Integer num2, MatteMode matteMode, Integer num3, Boolean bool, boolean z2, List list, Boolean bool2, List effects) {
        Intrinsics.checkNotNullParameter(transform, "transform");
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
        this.LJJIJIL = effects;
    }

    public NullLayer(int i, Transform transform, boolean z, Integer num, LottieBlendMode lottieBlendMode, Float f, Float f2, Float f3, String str, float f4, Integer num2, MatteMode matteMode, Integer num3, Boolean bool, boolean z2, List list, Boolean bool2, List list2) {
        List list3 = list2;
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, NullLayer$$serializer.LIZIZ);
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
        this.LJJIII = (i & 256) == 0 ? 1.0f : f4;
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
        this.LJJIJIL = (i & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0 ? CollectionsKt__CollectionsKt.emptyList() : list3;
    }
}
