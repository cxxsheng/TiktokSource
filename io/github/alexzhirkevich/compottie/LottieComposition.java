package io.github.alexzhirkevich.compottie;

import X.C0EUM;
import X.C0EVQ;
import X.C0FOV;
import X.C369570EUe;
import X.C385960Exz;
import X.C386670Ez8;
import X.C388910F6o;
import Y.AObjectS490S0100000_8;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import io.github.alexzhirkevich.compottie.internal.Animation;
import io.github.alexzhirkevich.compottie.internal.assets.CharacterData;
import io.github.alexzhirkevich.compottie.internal.assets.CharacterPath;
import io.github.alexzhirkevich.compottie.internal.assets.FontList;
import io.github.alexzhirkevich.compottie.internal.assets.LottieAsset;
import io.github.alexzhirkevich.compottie.internal.assets.LottieFontAsset;
import io.github.alexzhirkevich.compottie.internal.assets.PrecompositionAsset;
import io.github.alexzhirkevich.compottie.internal.helpers.Marker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes54.dex */
public final class LottieComposition {
    public static final /* synthetic */ int LJIIJ = 0;
    public final Animation LIZ;
    public final long LIZIZ;
    public final ParcelableSnapshotMutableState LIZJ;
    public final ParcelableSnapshotMutableFloatState LIZLLL;
    public final C369570EUe LJ;
    public final Map<String, Map<String, CharacterData>> LJFF;
    public final Lazy LJI;
    public final Mutex LJII;
    public final Mutex LJIIIIZZ;
    public final Map<String, C0FOV> LJIIIZ;

    public final LottieComposition LIZ() {
        FontList fontList;
        CharacterPath characterPathCopy;
        Animation animation = this.LIZ;
        float f = animation.LIZ;
        float f2 = animation.LIZIZ;
        float f3 = animation.LIZJ;
        float f4 = animation.LIZLLL;
        float f5 = animation.LJ;
        String str = animation.LJFF;
        List<C0EUM> list = animation.LJI;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C0EUM) it.next()).LIZIZ());
        }
        List<LottieAsset> list2 = animation.LJII;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((LottieAsset) it2.next()).copy());
        }
        FontList fontList2 = animation.LJIIIIZZ;
        if (fontList2 != null) {
            List<LottieFontAsset> list3 = fontList2.LIZ;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            for (LottieFontAsset lottieFontAsset : list3) {
                lottieFontAsset.getClass();
                arrayList3.add(new LottieFontAsset(lottieFontAsset.LIZ, lottieFontAsset.LIZIZ, lottieFontAsset.LIZJ, lottieFontAsset.LIZLLL, lottieFontAsset.LJ, lottieFontAsset.LJFF));
            }
            fontList = new FontList(arrayList3);
        } else {
            fontList = null;
        }
        List<CharacterData> list4 = animation.LJIIIZ;
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
        for (CharacterData characterData : list4) {
            characterData.getClass();
            String str2 = characterData.LIZ;
            String str3 = characterData.LIZIZ;
            float f6 = characterData.LIZJ;
            String str4 = characterData.LIZLLL;
            Float f7 = characterData.LJ;
            CharacterPath characterPath = characterData.LJFF;
            if (characterPath != null) {
                characterPathCopy = characterPath.copy();
            } else {
                characterPathCopy = null;
            }
            arrayList4.add(new CharacterData(str2, str3, f6, str4, f7, characterPathCopy));
        }
        return new LottieComposition(new Animation(f, f2, f3, f4, f5, str, arrayList, arrayList2, fontList, arrayList4, animation.LJIIJ, animation.LJIIJJI));
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0EUe] */
    public LottieComposition(Animation animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.LIZ = animation;
        Duration.Companion companion = Duration.Companion;
        this.LIZIZ = DurationKt.toDuration((int) (((animation.LJ - animation.LIZLLL) / animation.LIZ) * 1000000), DurationUnit.MICROSECONDS);
        C388910F6o.LJIILIIL();
        this.LIZJ = C388910F6o.LJ(1, C385960Exz.LIZ);
        this.LIZLLL = C386670Ez8.LIZ(1.0f);
        this.LJ = new C0EVQ() { // from class: X.0EUe
            public final Lazy LIZ;
            public final Lazy LIZIZ;

            @Override // X.C0EVQ
            public final float getHeight() {
                return this.LIZJ.LIZ.LIZJ;
            }

            @Override // X.C0EVQ
            public final String getName() {
                return this.LIZJ.LIZ.LJFF;
            }

            @Override // X.C0EVQ
            public final float getWidth() {
                return this.LIZJ.LIZ.LIZIZ;
            }

            @Override // X.C0EVQ
            public final int LIZIZ() {
                return this.LIZJ.LIZ.LJI.size();
            }

            @Override // X.C0EVQ
            public final Map<String, C0EUM> LIZJ() {
                return (Map) this.LIZ.getValue();
            }

            @Override // X.C0EVQ
            public final Map<Integer, C0EUM> LIZLLL() {
                return (Map) this.LIZIZ.getValue();
            }

            @Override // X.C0EVQ
            public final float getStartTime() {
                Animation animation2 = this.LIZJ.LIZ;
                return animation2.LIZLLL / animation2.LIZ;
            }

            @Override // X.C0EVQ
            public final float[] LIZ(C0EV2 state) {
                Intrinsics.checkNotNullParameter(state, "state");
                return C0EUV.LIZJ;
            }

            {
                this.LIZ = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this.LIZJ, 38));
                this.LIZIZ = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this.LIZJ, 39));
            }
        };
        List<CharacterData> list = animation.LJIIIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            String str = ((CharacterData) obj).LIZIZ;
            Object arrayList = linkedHashMap.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(str, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Iterable iterable = (Iterable) entry.getValue();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10)), 16));
            for (Object obj2 : iterable) {
                linkedHashMap3.put(((CharacterData) obj2).LIZ, obj2);
            }
            linkedHashMap2.put(key, linkedHashMap3);
        }
        this.LJFF = linkedHashMap2;
        this.LJI = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.0EUm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List<LottieAsset> list2 = this.a.LIZ.LJII;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : list2) {
                    if (obj3 instanceof PrecompositionAsset) {
                        arrayList2.add(obj3);
                    }
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10)), 16));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    String str2 = ((PrecompositionAsset) next).LIZIZ;
                    if (str2 == null) {
                        str2 = "";
                    }
                    linkedHashMap4.put(str2, next);
                }
                LinkedHashMap linkedHashMap5 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap4.size()));
                for (Map.Entry entry2 : linkedHashMap4.entrySet()) {
                    linkedHashMap5.put(entry2.getKey(), new C0EVQ((PrecompositionAsset) entry2.getValue()) { // from class: X.0EUJ
                        public final PrecompositionAsset LIZ;
                        public final Map<String, C0EUM> LIZIZ;
                        public final Map<Integer, C0EUM> LIZJ;

                        @Override // X.C0EVQ
                        public final Map<String, C0EUM> LIZJ() {
                            return this.LIZIZ;
                        }

                        @Override // X.C0EVQ
                        public final Map<Integer, C0EUM> LIZLLL() {
                            return this.LIZJ;
                        }

                        @Override // X.C0EVQ
                        public final String getName() {
                            return this.LIZ.LIZIZ;
                        }

                        @Override // X.C0EVQ
                        public final int LIZIZ() {
                            return this.LIZ.LIZJ.size();
                        }

                        @Override // X.C0EVQ
                        public final float getHeight() {
                            "'height' property is available only for the main composition and thisComp".toString();
                            throw new IllegalStateException("'height' property is available only for the main composition and thisComp");
                        }

                        @Override // X.C0EVQ
                        public final float getStartTime() {
                            "'startTime' property is available only for the main composition and thisComp".toString();
                            throw new IllegalStateException("'startTime' property is available only for the main composition and thisComp");
                        }

                        @Override // X.C0EVQ
                        public final float getWidth() {
                            "'width' property is available only for the main composition and thisComp".toString();
                            throw new IllegalStateException("'width' property is available only for the main composition and thisComp");
                        }

                        @Override // X.C0EVQ
                        public final float[] LIZ(C0EV2 state) {
                            Intrinsics.checkNotNullParameter(state, "state");
                            return C0EUV.LIZJ;
                        }

                        {
                            int iIntValue;
                            Intrinsics.checkNotNullParameter(asset, "asset");
                            this.LIZ = asset;
                            List<C0EUM> list3 = asset.LIZJ;
                            LinkedHashMap linkedHashMap6 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10)), 16));
                            for (Object obj4 : list3) {
                                String name = ((C0EUG) obj4).getName();
                                if (name == null) {
                                    name = "";
                                }
                                linkedHashMap6.put(name, obj4);
                            }
                            this.LIZIZ = linkedHashMap6;
                            List<C0EUM> list4 = this.LIZ.LIZJ;
                            LinkedHashMap linkedHashMap7 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10)), 16));
                            for (Object obj5 : list4) {
                                Integer index = ((C0EUM) obj5).getIndex();
                                if (index != null) {
                                    iIntValue = index.intValue();
                                } else {
                                    iIntValue = Integer.MIN_VALUE;
                                }
                                linkedHashMap7.put(Integer.valueOf(iIntValue), obj5);
                            }
                            this.LIZJ = linkedHashMap7;
                        }
                    });
                }
                return linkedHashMap5;
            }
        });
        this.LJII = MutexKt.Mutex$default(false, 1, null);
        this.LJIIIIZZ = MutexKt.Mutex$default(false, 1, null);
        this.LJIIIZ = new LinkedHashMap();
        List<Marker> list2 = this.LIZ.LJIIJ;
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10)), 16));
        for (Object obj3 : list2) {
            linkedHashMap4.put(((Marker) obj3).LIZ, obj3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0066  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List<io.github.alexzhirkevich.compottie.internal.assets.LottieAsset>] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.C0EV8 r7, boolean r8, kotlin.coroutines.Continuation<? super java.util.List<? extends io.github.alexzhirkevich.compottie.internal.assets.LottieAsset>> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof io.github.alexzhirkevich.compottie.LottieComposition$loadAssets$1
            if (r0 == 0) goto L66
            r4 = r9
            io.github.alexzhirkevich.compottie.LottieComposition$loadAssets$1 r4 = (io.github.alexzhirkevich.compottie.LottieComposition$loadAssets$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L66
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 1
            if (r0 == 0) goto L25
            if (r0 != r5) goto L6c
            java.lang.Object r2 = r4.L$0
            kotlin.ResultKt.throwOnFailure(r1)
        L24:
            return r2
        L25:
            kotlin.ResultKt.throwOnFailure(r1)
            if (r8 == 0) goto L51
            io.github.alexzhirkevich.compottie.internal.Animation r0 = r6.LIZ
            java.util.List<io.github.alexzhirkevich.compottie.internal.assets.LottieAsset> r1 = r0.LJII
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L3d:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L55
            java.lang.Object r0 = r1.next()
            io.github.alexzhirkevich.compottie.internal.assets.LottieAsset r0 = (io.github.alexzhirkevich.compottie.internal.assets.LottieAsset) r0
            io.github.alexzhirkevich.compottie.internal.assets.LottieAsset r0 = r0.copy()
            r2.add(r0)
            goto L3d
        L51:
            io.github.alexzhirkevich.compottie.internal.Animation r0 = r6.LIZ
            java.util.List<io.github.alexzhirkevich.compottie.internal.assets.LottieAsset> r2 = r0.LJII
        L55:
            io.github.alexzhirkevich.compottie.LottieComposition$loadAssets$2 r1 = new io.github.alexzhirkevich.compottie.LottieComposition$loadAssets$2
            r0 = 0
            r1.<init>(r2, r7, r0)
            r4.L$0 = r2
            r4.label = r5
            java.lang.Object r0 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r1, r4)
            if (r0 != r3) goto L24
            return r3
        L66:
            io.github.alexzhirkevich.compottie.LottieComposition$loadAssets$1 r4 = new io.github.alexzhirkevich.compottie.LottieComposition$loadAssets$1
            r4.<init>(r6, r9)
            goto L12
        L6c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.github.alexzhirkevich.compottie.LottieComposition.LIZIZ(X.0EV8, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
