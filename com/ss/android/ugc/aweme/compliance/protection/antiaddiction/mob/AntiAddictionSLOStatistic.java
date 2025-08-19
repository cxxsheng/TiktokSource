package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.mob;

import X.C083D;
import X.C1022360cbP;
import X.C1316910kGU;
import X.C1317660kHh;
import X.C1317750kHq;
import X.C1317760kHr;
import X.C1318080kIN;
import X.C1318090kIO;
import X.C777390UUs;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.AntiAddictionSettingsResponse;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;

/* loaded from: classes22.dex */
public final class AntiAddictionSLOStatistic extends C1022360cbP {
    public static final AntiAddictionSLOStatistic LIZLLL = new AntiAddictionSLOStatistic();

    public AntiAddictionSLOStatistic() {
        super("anti_addict_slo");
    }

    public static Pair LJIILJJIL(AntiAddictionSettingsResponse antiAddictionSettingsResponse) {
        C777390UUs c777390UUsLIZIZ;
        C1316910kGU c1316910kGULJLI = antiAddictionSettingsResponse.LJLI();
        if (c1316910kGULJLI != null) {
            if (c1316910kGULJLI.LIZLLL() < 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invalid remind_to_rest=");
                sb.append(c1316910kGULJLI.LIZLLL());
                return TuplesKt.to(-1, StringBuilderCache.release(sb));
            }
            if (c1316910kGULJLI.LJ() < 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("invalid remind_to_sleep_time=");
                sb2.append(c1316910kGULJLI.LJ());
                return TuplesKt.to(-2, StringBuilderCache.release(sb2));
            }
        }
        if (c1316910kGULJLI != null && !SetsKt__SetsKt.setOf((Object[]) new Integer[]{0, 1}).contains(Integer.valueOf(c1316910kGULJLI.LIZ()))) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("invalid addict_remind_state=");
            sb3.append(c1316910kGULJLI.LIZ());
            return TuplesKt.to(-3, StringBuilderCache.release(sb3));
        }
        C1317660kHh c1317660kHhLJJLIIIJLLLLLLLZ = antiAddictionSettingsResponse.LJJLIIIJLLLLLLLZ();
        if (c1317660kHhLJJLIIIJLLLLLLLZ != null) {
            List<C1318090kIO> listLJIILIIL = c1317660kHhLJJLIIIJLLLLLLLZ.LJIILIIL();
            if (listLJIILIIL != null && (!(listLJIILIIL instanceof Collection) || !listLJIILIIL.isEmpty())) {
                Iterator<T> it = listLJIILIIL.iterator();
                while (it.hasNext()) {
                    if (((C1318090kIO) it.next()).LJI()) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("invalid threshold_toast=");
                        sb4.append(CollectionsKt___CollectionsKt.joinToString$default(c1317660kHhLJJLIIIJLLLLLLLZ.LJIILIIL(), null, null, null, 0, null, AFLambdaS386S0000000_28.get$arr$(30), 31, null));
                        return TuplesKt.to(-4, StringBuilderCache.release(sb4));
                    }
                }
            }
            C1317760kHr c1317760kHrLJI = c1317660kHhLJJLIIIJLLLLLLLZ.LJI();
            if (c1317760kHrLJI != null && c1317760kHrLJI.LIZLLL()) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("invalid night_toast=");
                sb5.append(c1317660kHhLJJLIIIJLLLLLLLZ.LJI());
                return TuplesKt.to(-5, StringBuilderCache.release(sb5));
            }
            C083D c083dLJ = c1317660kHhLJJLIIIJLLLLLLLZ.LJ();
            if (c083dLJ != null && c083dLJ.LIZJ()) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("invalid dynamic_toast=");
                sb6.append(c1317660kHhLJJLIIIJLLLLLLLZ.LJ());
                return TuplesKt.to(-6, StringBuilderCache.release(sb6));
            }
            List<C1318090kIO> listLJIIL = c1317660kHhLJJLIIIJLLLLLLLZ.LJIIL();
            if (listLJIIL != null && (!(listLJIIL instanceof Collection) || !listLJIIL.isEmpty())) {
                Iterator<T> it2 = listLJIIL.iterator();
                while (it2.hasNext()) {
                    if (((C1318090kIO) it2.next()).LJI()) {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("invalid system_rest_mask=");
                        sb7.append(CollectionsKt___CollectionsKt.joinToString$default(c1317660kHhLJJLIIIJLLLLLLLZ.LJIIL(), null, null, null, 0, null, AFLambdaS386S0000000_28.get$arr$(31), 31, null));
                        return TuplesKt.to(-7, StringBuilderCache.release(sb7));
                    }
                }
            }
            List<C1318080kIN> listLJIIJJI = c1317660kHhLJJLIIIJLLLLLLLZ.LJIIJJI();
            if (listLJIIJJI != null && (!(listLJIIJJI instanceof Collection) || !listLJIIJJI.isEmpty())) {
                Iterator<T> it3 = listLJIIJJI.iterator();
                while (it3.hasNext()) {
                    if (((C1318080kIN) it3.next()).LJIIIIZZ()) {
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("invalid system_block_mask=");
                        sb8.append(CollectionsKt___CollectionsKt.joinToString$default(c1317660kHhLJJLIIIJLLLLLLLZ.LJIIJJI(), null, null, null, 0, null, AFLambdaS386S0000000_28.get$arr$(32), 31, null));
                        return TuplesKt.to(-8, StringBuilderCache.release(sb8));
                    }
                }
            }
            List<C1318090kIO> listLIZJ = c1317660kHhLJJLIIIJLLLLLLLZ.LIZJ();
            if (listLIZJ != null && (!(listLIZJ instanceof Collection) || !listLIZJ.isEmpty())) {
                Iterator<T> it4 = listLIZJ.iterator();
                while (it4.hasNext()) {
                    if (((C1318090kIO) it4.next()).LJI()) {
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("invalid day_half_popup=");
                        sb9.append(CollectionsKt___CollectionsKt.joinToString$default(c1317660kHhLJJLIIIJLLLLLLLZ.LIZJ(), null, null, null, 0, null, AFLambdaS386S0000000_28.get$arr$(33), 31, null));
                        return TuplesKt.to(-9, StringBuilderCache.release(sb9));
                    }
                }
            }
            C1317750kHq c1317750kHqLJFF = c1317660kHhLJJLIIIJLLLLLLLZ.LJFF();
            if (c1317750kHqLJFF != null && (c777390UUsLIZIZ = c1317750kHqLJFF.LIZIZ()) != null && c777390UUsLIZIZ.LIZJ()) {
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("invalid frequency config, frequency_control=");
                sb10.append(c1317660kHhLJJLIIIJLLLLLLLZ.LJFF().LIZIZ());
                return TuplesKt.to(-12, StringBuilderCache.release(sb10));
            }
        }
        return TuplesKt.to(0, "okok");
    }
}
