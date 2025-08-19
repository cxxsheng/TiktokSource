package io.github.alexzhirkevich.compottie.internal.helpers;

import X.C01H6;
import X.C0ESD;
import X.C0ETU;
import X.C0EX3;
import X.C0EYM;
import X.C0FJY;
import X.C369340ETh;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class Bezier {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJI;
    public boolean LIZ;
    public final List<? extends List<Float>> LIZIZ;
    public final List<? extends List<Float>> LIZJ;
    public final List<List<Float>> LIZLLL;
    public final List<C0ETU> LJ;
    public long LJFF;

    public Bezier() {
        this(0);
    }

    public static final class Companion {
        public final KSerializer<Bezier> serializer() {
            return C0ESD.LIZ;
        }
    }

    static {
        FloatSerializer floatSerializer = FloatSerializer.INSTANCE;
        LJI = new KSerializer[]{null, new ArrayListSerializer(new ArrayListSerializer(floatSerializer)), new ArrayListSerializer(new ArrayListSerializer(floatSerializer)), new ArrayListSerializer(new ArrayListSerializer(floatSerializer))};
    }

    public final void LIZ() {
        List<Float> list = this.LIZLLL.get(0);
        List list2 = (List) CollectionsKt___CollectionsKt.last((List) this.LIZLLL);
        List<Float> list3 = (List) CollectionsKt___CollectionsKt.getOrNull(this.LIZJ, CollectionsKt__CollectionsKt.getLastIndex(this.LIZLLL));
        if (list3 == null) {
            list3 = C01H6.LIZ;
        }
        List<Float> list4 = (List) CollectionsKt___CollectionsKt.getOrNull(this.LIZIZ, 0);
        if (list4 == null) {
            list4 = C01H6.LIZ;
        }
        long jLIZ = C0EX3.LIZ(((Number) list2.get(0)).floatValue() + list3.get(0).floatValue(), ((Number) list2.get(1)).floatValue() + list3.get(1).floatValue());
        long jLIZ2 = C0EX3.LIZ(list.get(0).floatValue() + list4.get(0).floatValue(), list.get(1).floatValue() + list4.get(1).floatValue());
        ((ArrayList) this.LJ).add(new C0ETU(jLIZ, jLIZ2, C369340ETh.LIZLLL(list)));
    }

    public /* synthetic */ Bezier(int i) {
        this(false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public final void LIZLLL(boolean z) {
        if (this.LIZ == z) {
            return;
        }
        this.LIZ = z;
        if (z) {
            LIZ();
        } else {
            CollectionsKt__MutableCollectionsKt.removeLast(this.LJ);
        }
    }

    public final void LIZJ(C0FJY outPath) {
        Intrinsics.checkNotNullParameter(outPath, "outPath");
        outPath.reset();
        outPath.LIZIZ(C0EYM.LIZLLL(this.LJFF), C0EYM.LJ(this.LJFF));
        long j = this.LJFF;
        ArrayList arrayList = (ArrayList) this.LJ;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C0ETU c0etu = (C0ETU) arrayList.get(i);
            if (C0EYM.LIZIZ(c0etu.LIZ, j) && C0EYM.LIZIZ(c0etu.LIZIZ, c0etu.LIZJ)) {
                outPath.LJIILJJIL(C0EYM.LIZLLL(c0etu.LIZJ), C0EYM.LJ(c0etu.LIZJ));
            } else {
                outPath.LJIIL(C0EYM.LIZLLL(c0etu.LIZ), C0EYM.LJ(c0etu.LIZ), C0EYM.LIZLLL(c0etu.LIZIZ), C0EYM.LJ(c0etu.LIZIZ), C0EYM.LIZLLL(c0etu.LIZJ), C0EYM.LJ(c0etu.LIZJ));
            }
            j = c0etu.LIZJ;
        }
        if (this.LIZ) {
            outPath.close();
        }
    }

    public final void LIZIZ(Bezier a, Bezier b, float f) {
        boolean z;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (!a.LIZ && !b.LIZ) {
            z = false;
        } else {
            z = true;
        }
        this.LIZ = z;
        int iMin = Math.min(((ArrayList) a.LJ).size(), ((ArrayList) b.LJ).size());
        if (((ArrayList) this.LJ).size() < iMin) {
            int size = iMin - ((ArrayList) this.LJ).size();
            for (int i = 0; i < size; i++) {
                List<C0ETU> list = this.LJ;
                long j = C0EYM.LIZIZ;
                ((ArrayList) list).add(new C0ETU(j, j, j));
            }
        }
        if (((ArrayList) this.LJ).size() > iMin) {
            int size2 = ((ArrayList) this.LJ).size() - iMin;
            for (int i2 = 0; i2 < size2; i2++) {
                CollectionsKt__MutableCollectionsKt.removeLast(this.LJ);
            }
        }
        this.LJFF = C0EX3.LIZJ(f, a.LJFF, b.LJFF);
        ArrayList arrayList = (ArrayList) this.LJ;
        int size3 = arrayList.size();
        for (int i3 = 0; i3 < size3; i3++) {
            C0ETU c0etu = (C0ETU) arrayList.get(i3);
            C0ETU c0etu2 = (C0ETU) ((ArrayList) a.LJ).get(i3);
            C0ETU c0etu3 = (C0ETU) ((ArrayList) b.LJ).get(i3);
            c0etu.LIZ = C0EX3.LIZJ(f, c0etu2.LIZ, c0etu3.LIZ);
            c0etu.LIZIZ = C0EX3.LIZJ(f, c0etu2.LIZIZ, c0etu3.LIZIZ);
            c0etu.LIZJ = C0EX3.LIZJ(f, c0etu2.LIZJ, c0etu3.LIZJ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Bezier(boolean z, List<? extends List<Float>> inTangents, List<? extends List<Float>> outTangents, List<? extends List<Float>> vertices) {
        Intrinsics.checkNotNullParameter(inTangents, "inTangents");
        Intrinsics.checkNotNullParameter(outTangents, "outTangents");
        Intrinsics.checkNotNullParameter(vertices, "vertices");
        this.LIZ = z;
        this.LIZIZ = inTangents;
        this.LIZJ = outTangents;
        this.LIZLLL = vertices;
        this.LJ = new ArrayList(vertices.size());
        this.LJFF = C0EYM.LIZIZ;
        if (!vertices.isEmpty()) {
            this.LJFF = C369340ETh.LIZLLL((List) CollectionsKt___CollectionsKt.first((List) vertices));
            int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(vertices);
            if (1 <= lastIndex) {
                int i = 1;
                while (true) {
                    int i2 = i - 1;
                    List<Float> list = this.LIZLLL.get(i2);
                    List<Float> list2 = (List) CollectionsKt___CollectionsKt.getOrNull(this.LIZJ, i2);
                    list2 = list2 == null ? C01H6.LIZ : list2;
                    List<Float> list3 = (List) CollectionsKt___CollectionsKt.getOrNull(this.LIZIZ, i);
                    list3 = list3 == null ? C01H6.LIZ : list3;
                    List<Float> list4 = this.LIZLLL.get(i);
                    ((ArrayList) this.LJ).add(new C0ETU(C0EX3.LIZ(list.get(0).floatValue() + list2.get(0).floatValue(), list.get(1).floatValue() + list2.get(1).floatValue()), C0EX3.LIZ(list4.get(0).floatValue() + list3.get(0).floatValue(), list4.get(1).floatValue() + list3.get(1).floatValue()), C369340ETh.LIZLLL(list4)));
                    if (i == lastIndex) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            if (this.LIZ) {
                LIZ();
            }
        }
    }

    public Bezier(int i, boolean z, List list, List list2, List list3) {
        List listEmptyList = list3;
        List list4 = list2;
        List list5 = list;
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ESD.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = false;
        } else {
            this.LIZ = z;
        }
        this.LIZIZ = (i & 2) == 0 ? CollectionsKt__CollectionsKt.emptyList() : list5;
        this.LIZJ = (i & 4) == 0 ? CollectionsKt__CollectionsKt.emptyList() : list4;
        listEmptyList = (i & 8) == 0 ? CollectionsKt__CollectionsKt.emptyList() : listEmptyList;
        this.LIZLLL = listEmptyList;
        this.LJ = new ArrayList(listEmptyList.size());
        this.LJFF = C0EYM.LIZIZ;
        if (!listEmptyList.isEmpty()) {
            this.LJFF = C369340ETh.LIZLLL((List) CollectionsKt___CollectionsKt.first(listEmptyList));
            int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(listEmptyList);
            if (1 <= lastIndex) {
                int i2 = 1;
                while (true) {
                    int i3 = i2 - 1;
                    List<Float> list6 = this.LIZLLL.get(i3);
                    List<Float> list7 = (List) CollectionsKt___CollectionsKt.getOrNull(this.LIZJ, i3);
                    list7 = list7 == null ? C01H6.LIZ : list7;
                    List<Float> list8 = (List) CollectionsKt___CollectionsKt.getOrNull(this.LIZIZ, i2);
                    list8 = list8 == null ? C01H6.LIZ : list8;
                    List<Float> list9 = this.LIZLLL.get(i2);
                    ((ArrayList) this.LJ).add(new C0ETU(C0EX3.LIZ(list6.get(0).floatValue() + list7.get(0).floatValue(), list6.get(1).floatValue() + list7.get(1).floatValue()), C0EX3.LIZ(list9.get(0).floatValue() + list8.get(0).floatValue(), list9.get(1).floatValue() + list8.get(1).floatValue()), C369340ETh.LIZLLL(list9)));
                    if (i2 == lastIndex) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            if (this.LIZ) {
                LIZ();
            }
        }
    }
}
