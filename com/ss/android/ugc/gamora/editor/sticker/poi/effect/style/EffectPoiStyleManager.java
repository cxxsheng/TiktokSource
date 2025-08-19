package com.ss.android.ugc.gamora.editor.sticker.poi.effect.style;

import X.C0GU1;
import X.C742270SxK;
import X.C742280SxL;
import X.C742290SxM;
import X.C742330SxQ;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;

@Deprecated(message = "use PoiStickerStyleComposeComponent instead", replaceWith = @ReplaceWith(expression = "PoiStickerStyleComposeComponent", imports = {}))
/* loaded from: classes10.dex */
public final class EffectPoiStyleManager {
    public static volatile boolean LIZJ;
    public static final String LJ;
    public static final String LJFF;
    public static final String LJI;
    public static Effect LJII;
    public static final String LJIIIIZZ;
    public static final String LJIIIZ;
    public static final Map<String, Set<Pair<EFFECT_TYPE, String>>> LJIIJ;
    public static final Set<String> LJIIJJI;
    public static C0GU1 LJIIL;
    public static final Lazy LJIILIIL;
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"1231970", "1231969"});
    public static final float LIZIZ = 0.005f;
    public static final Map<String, C742270SxK> LIZLLL = new LinkedHashMap();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EFFECT_TYPE {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EFFECT_TYPE[] $VALUES;
        public static final EFFECT_TYPE SHAPE;
        public static final EFFECT_TYPE WORD;

        public static EnumEntries<EFFECT_TYPE> getEntries() {
            return $ENTRIES;
        }

        public static EFFECT_TYPE[] values() {
            return (EFFECT_TYPE[]) $VALUES.clone();
        }

        static {
            EFFECT_TYPE effect_type = new EFFECT_TYPE("SHAPE", 0);
            SHAPE = effect_type;
            EFFECT_TYPE effect_type2 = new EFFECT_TYPE("WORD", 1);
            WORD = effect_type2;
            EFFECT_TYPE[] effect_typeArr = {effect_type, effect_type2};
            $VALUES = effect_typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(effect_typeArr);
        }

        public static EFFECT_TYPE valueOf(String str) {
            return (EFFECT_TYPE) Enum.valueOf(EFFECT_TYPE.class, str);
        }

        public EFFECT_TYPE(String str, int i) {
        }
    }

    static {
        C742280SxL c742280SxL = C742330SxQ.LIZ;
        String strLIZ = c742280SxL.LIZ();
        if (strLIZ == null) {
            strLIZ = "943416";
        }
        LJ = strLIZ;
        String strLIZIZ = c742280SxL.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "1014300";
        }
        LJFF = strLIZIZ;
        String strLIZJ = c742280SxL.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "1193304";
        }
        LJI = strLIZJ;
        LJIIIIZZ = "943416";
        LJIIIZ = "1231970";
        EFFECT_TYPE effect_type = EFFECT_TYPE.SHAPE;
        Pair[] pairArr = {new Pair(effect_type, "943416")};
        EFFECT_TYPE effect_type2 = EFFECT_TYPE.WORD;
        Map<String, Set<Pair<EFFECT_TYPE, String>>> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("1014300", SetsKt__SetsKt.mutableSetOf(pairArr)), TuplesKt.to("1193304", SetsKt__SetsKt.mutableSetOf(new Pair(effect_type2, "943416"))), TuplesKt.to("1231968", SetsKt__SetsKt.mutableSetOf(new Pair(effect_type, "1231970"))), TuplesKt.to("1231966", SetsKt__SetsKt.mutableSetOf(new Pair(effect_type2, "1231970"))));
        LJIIJ = mapMutableMapOf;
        Set<Pair<EFFECT_TYPE, String>> linkedHashSet = mapMutableMapOf.get(strLIZIZ);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet<>();
        }
        linkedHashSet.add(new Pair<>(effect_type, strLIZ));
        mapMutableMapOf.put(strLIZIZ, linkedHashSet);
        Set<Pair<EFFECT_TYPE, String>> linkedHashSet2 = mapMutableMapOf.get(strLIZJ);
        if (linkedHashSet2 == null) {
            linkedHashSet2 = new LinkedHashSet<>();
        }
        linkedHashSet2.add(new Pair<>(effect_type2, strLIZ));
        mapMutableMapOf.put(strLIZJ, linkedHashSet2);
        LJIIJJI = SetsKt__SetsKt.setOf((Object[]) new String[]{strLIZJ, strLIZIZ, strLIZ, "1193304", "1014300", "943416", "1231966", "1231968", "1231970"});
        LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(377));
    }

    public static boolean LIZIZ(Effect effect) {
        if (((LinkedHashMap) LIZLLL).get(effect.getEffectId()) != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001b A[PHI: r3
      0x001b: PHI (r3v1 com.ss.android.ugc.effectmanager.effect.model.Effect) = 
      (r3v0 com.ss.android.ugc.effectmanager.effect.model.Effect)
      (r3v2 com.ss.android.ugc.effectmanager.effect.model.Effect)
     binds: [B:3:0x0005, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(com.ss.android.ugc.effectmanager.effect.model.Effect r3) {
        /*
            boolean r0 = LIZIZ(r3)
            r2 = 0
            if (r0 == 0) goto L1b
            java.util.Map<java.lang.String, X.0SxK> r1 = com.ss.android.ugc.gamora.editor.sticker.poi.effect.style.EffectPoiStyleManager.LIZLLL
            java.lang.String r0 = r3.getEffectId()
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            X.0SxK r0 = (X.C742270SxK) r0
            if (r0 == 0) goto L28
            com.ss.android.ugc.effectmanager.effect.model.Effect r3 = r0.LIZ
            if (r3 == 0) goto L28
        L1b:
            java.lang.String r1 = r3.getUnzipPath()
            if (r1 == 0) goto L28
            int r0 = r1.length()
            if (r0 == 0) goto L28
            return r1
        L28:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.sticker.poi.effect.style.EffectPoiStyleManager.LIZ(com.ss.android.ugc.effectmanager.effect.model.Effect):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(Effect effect) {
        Set<Pair<EFFECT_TYPE, String>> set = LJIIJ.get(effect.getEffectId());
        if (set != null) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                Map<String, C742270SxK> map = LIZLLL;
                C742270SxK c742270SxK = (C742270SxK) ((LinkedHashMap) map).get(pair.getSecond());
                if (c742270SxK == null) {
                    c742270SxK = new C742270SxK(null, null);
                }
                int i = C742290SxM.LIZ[((EFFECT_TYPE) pair.getFirst()).ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        map.put(pair.getSecond(), new C742270SxK(c742270SxK.LIZ, effect));
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    map.put(pair.getSecond(), new C742270SxK(effect, c742270SxK.LIZIZ));
                }
            }
        }
    }
}
