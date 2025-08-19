package io.github.alexzhirkevich.compottie.internal.shapes;

import X.C0ETR;
import X.C0ETS;
import X.C0EUG;
import X.C0EUH;
import X.C0EUO;
import X.C0EUZ;
import X.C0EV2;
import X.C0F8Z;
import X.C0FJY;
import X.C369490ETw;
import X.InterfaceC369390ETm;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class MergePathsShape implements Shape, C0EUH, InterfaceC369390ETm {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final byte LIZLLL;
    public final C0FJY LJ;
    public final C0FJY LJFF;
    public final C0FJY LJI;
    public List<? extends InterfaceC369390ETm> LJII;

    public static final class Companion {
        public final KSerializer<MergePathsShape> serializer() {
            return MergePathsShape$$serializer.LIZ;
        }
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final boolean LIZ() {
        return this.LIZJ;
    }

    @Override // X.C0EUG
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final Shape LIZIZ() {
        return new MergePathsShape(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    @Override // X.InterfaceC369390ETm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0F8Q LIZJ(X.C0EV2 r6) {
        /*
            r5 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0FJY r0 = r5.LJ
            r0.reset()
            boolean r0 = r5.LIZJ
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            r0 = 0
            java.lang.Object r0 = X.C370240EWt.LIZ(r0, r6, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r4 = 0
            if (r0 != 0) goto L56
            byte r1 = r5.LIZLLL
            io.github.alexzhirkevich.compottie.internal.shapes.MergeMode$Companion r0 = io.github.alexzhirkevich.compottie.internal.shapes.MergeMode.Companion
            r0.getClass()
            byte r0 = io.github.alexzhirkevich.compottie.internal.shapes.MergeMode.LIZIZ
            r2 = 1
            if (r1 == r0) goto L56
            boolean r0 = r6.LIZJ()
            if (r0 == 0) goto L56
            byte r1 = r5.LIZLLL
            byte r0 = io.github.alexzhirkevich.compottie.internal.shapes.MergeMode.LIZJ
            if (r1 != r0) goto L3d
            r0 = 2
            r5.LJJ(r0, r6)
        L3a:
            X.0FJY r0 = r5.LJ
            return r0
        L3d:
            byte r0 = io.github.alexzhirkevich.compottie.internal.shapes.MergeMode.LIZLLL
            if (r1 != r0) goto L45
            r5.LJJ(r4, r6)
            goto L3a
        L45:
            byte r0 = io.github.alexzhirkevich.compottie.internal.shapes.MergeMode.LJ
            if (r1 != r0) goto L4d
            r5.LJJ(r2, r6)
            goto L3a
        L4d:
            byte r0 = io.github.alexzhirkevich.compottie.internal.shapes.MergeMode.LJFF
            if (r1 != r0) goto L3a
            r0 = 3
            r5.LJJ(r0, r6)
            goto L3a
        L56:
            java.util.List<? extends X.0ETm> r3 = r5.LJII
            int r2 = r3.size()
        L5c:
            if (r4 >= r2) goto L3a
            java.lang.Object r0 = r3.get(r4)
            X.0ETm r0 = (X.InterfaceC369390ETm) r0
            X.0FJY r1 = r5.LJ
            X.0F8Q r0 = r0.LIZJ(r6)
            X.C0ETS.LIZ(r1, r0)
            int r4 = r4 + 1
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: io.github.alexzhirkevich.compottie.internal.shapes.MergePathsShape.LIZJ(X.0EV2):X.0F8Q");
    }

    @Override // X.C0EUH
    public final void LIZLLL(List<C0EUG> contents) {
        Intrinsics.checkNotNullParameter(contents, "contents");
        Integer numValueOf = Integer.valueOf(contents.indexOf(this));
        if (numValueOf.intValue() > 0) {
            int iIntValue = numValueOf.intValue();
            List listTake = CollectionsKt___CollectionsKt.take(contents, iIntValue);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listTake) {
                if (obj instanceof InterfaceC369390ETm) {
                    arrayList.add(obj);
                }
            }
            List<? extends InterfaceC369390ETm> listReversed = CollectionsKt___CollectionsKt.reversed(arrayList);
            this.LJII = listReversed;
            if (listReversed.size() < 2) {
                contents.remove(iIntValue);
            } else {
                contents.removeAll(this.LJII);
            }
        }
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final void LJ(String str, C0EUO c0euo) {
        String str2 = this.LIZIZ;
        if (str2 != null && c0euo != null) {
            c0euo.LIZ(C0EUZ.LIZ(str, str2), Reflection.getOrCreateKotlinClass(C369490ETw.class));
        }
    }

    @Override // X.C0EUG
    public final void setContents(List<? extends C0EUG> contentsBefore, List<? extends C0EUG> contentsAfter) {
        Intrinsics.checkNotNullParameter(contentsBefore, "contentsBefore");
        Intrinsics.checkNotNullParameter(contentsAfter, "contentsAfter");
        List<? extends InterfaceC369390ETm> list = this.LJII;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            list.get(i).setContents(contentsBefore, contentsAfter);
        }
    }

    public final void LJJ(int i, C0EV2 c0ev2) {
        this.LJFF.reset();
        this.LJI.reset();
        this.LJ.reset();
        if (this.LJII.isEmpty()) {
            return;
        }
        int size = this.LJII.size();
        while (true) {
            size--;
            if (size > 0) {
                C0ETS.LIZ(this.LJFF, this.LJII.get(size).LIZJ(c0ev2));
            } else {
                C0ETR.LIZ(this.LJI, this.LJII.get(0).LIZJ(c0ev2));
                this.LJ.LJ(this.LJI, this.LJFF, i);
                return;
            }
        }
    }

    public MergePathsShape(String str, String str2, boolean z, byte b) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = b;
        this.LJ = C0F8Z.LIZ();
        this.LJFF = C0F8Z.LIZ();
        this.LJI = C0F8Z.LIZ();
        this.LJII = CollectionsKt__CollectionsKt.emptyList();
    }

    public MergePathsShape(int i, String str, String str2, boolean z, MergeMode mergeMode) {
        byte b;
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, MergePathsShape$$serializer.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = false;
        } else {
            this.LIZJ = z;
        }
        if ((i & 8) == 0) {
            MergeMode.Companion.getClass();
            b = MergeMode.LIZIZ;
        } else {
            b = mergeMode.LIZ;
        }
        this.LIZLLL = b;
        this.LJ = C0F8Z.LIZ();
        this.LJFF = C0F8Z.LIZ();
        this.LJI = C0F8Z.LIZ();
        this.LJII = CollectionsKt__CollectionsKt.emptyList();
    }
}
