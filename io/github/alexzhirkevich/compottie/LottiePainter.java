package io.github.alexzhirkevich.compottie;

import X.C0EUL;
import X.C0EUV;
import X.C0EUW;
import X.C0EUY;
import X.C0EV2;
import X.C0EVA;
import X.C0FOV;
import X.C372710Ecc;
import X.C385960Exz;
import X.C386410Eyi;
import X.C387000Ezf;
import X.C388910F6o;
import X.InterfaceC376370EiW;
import X.InterfaceC388360F4l;
import Y.AObjectS490S0100000_8;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.graphics.painter.Painter;
import io.github.alexzhirkevich.compottie.internal.Animation;
import io.github.alexzhirkevich.compottie.internal.assets.LottieAsset;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes54.dex */
public final class LottiePainter extends Painter {
    public final LottieComposition f;
    public final long g;
    public final DerivedSnapshotState h;
    public final float[] i;
    public final ParcelableSnapshotMutableState j;
    public final C0EUL k;
    public final DerivedSnapshotState l;

    /* renamed from: m, reason: collision with root package name */
    public final C0EV2 f14262m;

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final long LJII() {
        return this.g;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean LIZ(float f) {
        if (0.0f > f || f > 1.0f) {
            return false;
        }
        this.j.setValue(Float.valueOf(f));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.graphics.painter.Painter
    public final void LJIIIIZZ(InterfaceC388360F4l interfaceC388360F4l) {
        Intrinsics.checkNotNullParameter(interfaceC388360F4l, "<this>");
        try {
            C0EUV.LIZ(this.i);
            C0EUV.LJ(this.i, C387000Ezf.LIZLLL(interfaceC388360F4l.LIZIZ()) / C387000Ezf.LIZLLL(this.g), C387000Ezf.LIZIZ(interfaceC388360F4l.LIZIZ()) / C387000Ezf.LIZIZ(this.g));
            C0EV2 c0ev2 = this.f14262m;
            float fFloatValue = ((Number) this.l.getValue()).floatValue();
            float f = c0ev2.LIZLLL;
            try {
                c0ev2.LIZLLL = fFloatValue;
                this.k.LJIJJLI(interfaceC388360F4l, this.i, ((Number) this.j.getValue()).floatValue(), c0ev2);
            } finally {
                c0ev2.LIZLLL = f;
            }
        } catch (Throwable th) {
            C372710Ecc c372710Ecc = C0EVA.LIZIZ;
            if (c372710Ecc != null) {
                c372710Ecc.LIZ("Lottie crashed in draw :C", th);
            }
        }
    }

    public LottiePainter(LottieComposition composition, Function0<Float> progress, List<? extends LottieAsset> assets, Map<String, ? extends C0FOV> fonts, C0EUW c0euw, InterfaceC376370EiW fontFamilyResolver, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        Intrinsics.checkNotNullParameter(composition, "composition");
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(fonts, "fonts");
        Intrinsics.checkNotNullParameter(fontFamilyResolver, "fontFamilyResolver");
        this.f = composition;
        Animation animation = composition.LIZ;
        this.g = C386410Eyi.LIZ(animation.LIZIZ, animation.LIZJ);
        this.h = C388910F6o.LIZJ(new LottiePainter$progress$2(progress));
        this.i = C0EUY.LIZ();
        Float fValueOf = Float.valueOf(1.0f);
        C388910F6o.LJIILIIL();
        this.j = C388910F6o.LJ(fValueOf, C385960Exz.LIZ);
        this.k = new C0EUL(composition);
        this.l = C388910F6o.LIZJ(new AObjectS490S0100000_8(this, 32));
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(assets, 10)), 16));
        for (Object obj : assets) {
            linkedHashMap.put(((LottieAsset) obj).getId(), obj);
        }
        C0EV2 c0ev2 = new C0EV2(composition, linkedHashMap, fonts, ((Number) this.l.getValue()).floatValue(), fontFamilyResolver, z, z4, z2, z3, z5, z6, this.k);
        this.f14262m = c0ev2;
        this.k.LJII(c0euw, c0ev2);
    }
}
