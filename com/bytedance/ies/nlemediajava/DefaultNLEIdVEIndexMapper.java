package com.bytedance.ies.nlemediajava;

import android.util.SparseArray;
import androidx.collection.RenamedSimpleArrayMap;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.filterparam.VEBaseAudioFilterParam;
import com.ss.android.vesdk.filterparam.VEBaseFilterParam;
import com.ss.android.vesdk.filterparam.VECanvasFilterParam;
import com.ss.android.vesdk.filterparam.VEImageTransformFilterParam;
import com.ss.android.vesdk.filterparam.VEVideoTransformFilterParam;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DefaultNLEIdVEIndexMapper {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(242));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(241));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(46));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(101));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(100));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(314));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(47));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(313));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(44));
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(45));
    public final ConcurrentHashMap<Integer, Integer> LJIIJ = new ConcurrentHashMap<>();

    public final SparseArray<HashMap<String, Integer>> LJ() {
        return (SparseArray) this.LJII.getValue();
    }

    public final HashMap<String, HashMap<String, Integer>> LJI() {
        return (HashMap) this.LJIIIIZZ.getValue();
    }

    public final LinkedList<String> LJIIL() {
        return (LinkedList) this.LIZ.getValue();
    }

    public final SparseArray<HashMap<String, Integer>> LJIILJJIL() {
        return (SparseArray) this.LJFF.getValue();
    }

    public final HashMap<String, HashMap<String, Integer>> LJIILL() {
        return (HashMap) this.LJI.getValue();
    }

    public final Integer LJIIIIZZ(int i) {
        return this.LJIIJ.get(Integer.valueOf(i));
    }

    public final void LIZ(String slotUUID) {
        Intrinsics.checkNotNullParameter(slotUUID, "slotUUID");
        Integer numLJII = LJII(slotUUID);
        if (numLJII == null) {
            return;
        }
        LJ().remove(numLJII.intValue());
    }

    public final Integer LJII(String nleSlotUUID) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        return (Integer) ((RenamedSimpleArrayMap) this.LJ.getValue()).get(nleSlotUUID);
    }

    public final Integer LJIIIZ(String nleSlotUUID) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        return (Integer) ((ConcurrentHashMap) this.LJIIIZ.getValue()).get(nleSlotUUID);
    }

    public final Integer LJIIJ(String nleSlotUUID) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        return (Integer) ((ConcurrentHashMap) this.LIZJ.getValue()).get(nleSlotUUID);
    }

    public final Integer LJIILLIIL(String nleSlotUUID) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        return (Integer) ((RenamedSimpleArrayMap) this.LIZLLL.getValue()).get(nleSlotUUID);
    }

    public final Integer LJIIJJI(String nleSlotUUID) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        Integer numLJIILLIIL = LJIILLIIL(nleSlotUUID);
        if (numLJIILLIIL != null && numLJIILLIIL.intValue() == 0) {
            int iIndexOf = LJIIL().indexOf(nleSlotUUID);
            if (iIndexOf < 0) {
                return null;
            }
            return Integer.valueOf(iIndexOf);
        }
        return 0;
    }

    public final void LJIJI(Integer num, String nleSlotUUID) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        if (num == null) {
            ((RenamedSimpleArrayMap) this.LJ.getValue()).remove(nleSlotUUID);
        } else {
            ((RenamedSimpleArrayMap) this.LJ.getValue()).put(nleSlotUUID, num);
        }
    }

    public final void LJIJJ(Integer num, String nleSlotUUID) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        if (num == null) {
            ((ConcurrentHashMap) this.LJIIIZ.getValue()).remove(nleSlotUUID);
        } else {
            ((ConcurrentHashMap) this.LJIIIZ.getValue()).put(nleSlotUUID, num);
        }
    }

    public final void LJIJJLI(Integer num, String nleSlotUUID) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        if (num == null) {
            ((ConcurrentHashMap) this.LIZJ.getValue()).remove(nleSlotUUID);
        } else {
            ((ConcurrentHashMap) this.LIZJ.getValue()).put(nleSlotUUID, num);
        }
    }

    public final void LJJI(Integer num, String nleSlotUUID) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        if (num == null) {
            ((RenamedSimpleArrayMap) this.LIZLLL.getValue()).remove(nleSlotUUID);
        } else {
            ((RenamedSimpleArrayMap) this.LIZLLL.getValue()).put(nleSlotUUID, num);
        }
    }

    public final void LIZIZ(int i, NLETrackType nleTrackType) {
        Intrinsics.checkNotNullParameter(nleTrackType, "nleTrackType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(nleTrackType.name());
        sb.append('_');
        sb.append(i);
        LJI().remove(StringBuilderCache.release(sb));
    }

    public final Integer LIZLLL(VEBaseAudioFilterParam param, String nleSlotUUID) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        Intrinsics.checkNotNullParameter(param, "param");
        Integer numLJII = LJII(nleSlotUUID);
        if (numLJII == null) {
            return null;
        }
        HashMap<String, Integer> map = LJ().get(numLJII.intValue());
        if (map == null) {
            return null;
        }
        return map.get(LIZJ(param, null));
    }

    public static String LIZJ(VEBaseFilterParam vEBaseFilterParam, String str) {
        if ((vEBaseFilterParam instanceof VEVideoTransformFilterParam) || (vEBaseFilterParam instanceof VECanvasFilterParam)) {
            vEBaseFilterParam = new VEVideoTransformFilterParam();
            str = "canvas blend";
        }
        if (str == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_");
            sb.append(vEBaseFilterParam.filterType);
            sb.append('_');
            sb.append((Object) vEBaseFilterParam.filterName);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_");
        sb2.append(vEBaseFilterParam.filterType);
        sb2.append('_');
        sb2.append((Object) vEBaseFilterParam.filterName);
        sb2.append('_');
        sb2.append((Object) str);
        return StringBuilderCache.release(sb2);
    }

    public final Integer LJIILIIL(String nleSlotUUID, VEBaseFilterParam param, String type) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(type, "type");
        Integer numLJIILLIIL = LJIILLIIL(nleSlotUUID);
        if (numLJIILLIIL == null) {
            return null;
        }
        HashMap<String, Integer> map = LJIILJJIL().get(numLJIILLIIL.intValue());
        if (map == null) {
            return null;
        }
        return map.get(LIZJ(param, type));
    }

    public final void LJIIZILJ(String nleSlotUUID, VEBaseAudioFilterParam param, Integer num) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        Intrinsics.checkNotNullParameter(param, "param");
        Integer numLJII = LJII(nleSlotUUID);
        if (numLJII == null) {
            return;
        }
        int iIntValue = numLJII.intValue();
        if (num == null) {
            HashMap<String, Integer> map = LJ().get(iIntValue);
            if (map != null) {
                map.remove(LIZJ(param, null));
            }
            HashMap<String, Integer> map2 = LJ().get(iIntValue);
            if (map2 != null && map2.isEmpty()) {
                LJ().remove(iIntValue);
                return;
            }
            return;
        }
        HashMap<String, Integer> map3 = LJ().get(iIntValue);
        if (map3 == null) {
            map3 = new HashMap<>();
            LJ().put(iIntValue, map3);
        }
        map3.put(LIZJ(param, null), num);
    }

    public final void LJJ(String slotUUID, VEImageTransformFilterParam param, Integer num) {
        Intrinsics.checkNotNullParameter(slotUUID, "slotUUID");
        Intrinsics.checkNotNullParameter(param, "param");
        if (num == null) {
            HashMap<String, Integer> map = LJIILL().get(slotUUID);
            if (map != null) {
                map.remove(LIZJ(param, "ImageVideoScaleAnimation"));
            }
            HashMap<String, Integer> map2 = LJIILL().get(slotUUID);
            if (map2 != null && map2.isEmpty()) {
                LJIILL().remove(slotUUID);
                return;
            }
            return;
        }
        HashMap<String, Integer> map3 = LJIILL().get(slotUUID);
        if (map3 == null) {
            map3 = new HashMap<>();
            LJIILL().put(slotUUID, map3);
        }
        map3.put(LIZJ(param, "ImageVideoScaleAnimation"), num);
    }

    public final Integer LJFF(int i, NLETrackType nleTrackType, VEBaseFilterParam param, String nleFilterUUID) {
        Intrinsics.checkNotNullParameter(nleTrackType, "nleTrackType");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(nleFilterUUID, "nleFilterUUID");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(nleTrackType.name());
        sb.append('_');
        sb.append(i);
        HashMap<String, Integer> map = LJI().get(StringBuilderCache.release(sb));
        if (map == null) {
            return null;
        }
        return map.get(LIZJ(param, nleFilterUUID));
    }

    public final void LJIL(String nleSlotUUID, VEBaseFilterParam param, String type, Integer num) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(type, "type");
        Integer numLJIILLIIL = LJIILLIIL(nleSlotUUID);
        if (numLJIILLIIL == null) {
            return;
        }
        int iIntValue = numLJIILLIIL.intValue();
        if (num == null) {
            HashMap<String, Integer> map = LJIILJJIL().get(iIntValue);
            if (map != null) {
                map.remove(LIZJ(param, type));
            }
            HashMap<String, Integer> map2 = LJIILJJIL().get(iIntValue);
            if (map2 != null && map2.isEmpty()) {
                LJIILJJIL().remove(iIntValue);
                return;
            }
            return;
        }
        HashMap<String, Integer> map3 = LJIILJJIL().get(iIntValue);
        if (map3 == null) {
            map3 = new HashMap<>();
            LJIILJJIL().put(iIntValue, map3);
        }
        map3.put(LIZJ(param, type), num);
    }

    public final void LJIJ(int i, NLETrackType nleTrackType, VEBaseFilterParam param, String nleFilterUUID, Integer num) {
        Intrinsics.checkNotNullParameter(nleTrackType, "nleTrackType");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(nleFilterUUID, "nleFilterUUID");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(nleTrackType.name());
        sb.append('_');
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        if (num == null) {
            HashMap<String, Integer> map = LJI().get(strRelease);
            if (map != null) {
                map.remove(LIZJ(param, nleFilterUUID));
            }
            HashMap<String, Integer> map2 = LJI().get(strRelease);
            if (map2 != null && map2.isEmpty()) {
                LJI().remove(strRelease);
                return;
            }
            return;
        }
        HashMap<String, Integer> map3 = LJI().get(strRelease);
        if (map3 == null) {
            map3 = new HashMap<>();
            LJI().put(strRelease, map3);
        }
        map3.put(LIZJ(param, nleFilterUUID), num);
    }
}
