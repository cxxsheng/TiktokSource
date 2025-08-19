package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.strategy.config;

import X.C083D;
import X.C1316930kGW;
import X.C1317440kHL;
import X.C1317540kHV;
import X.C1317600kHb;
import X.C1317660kHh;
import X.C1317670kHi;
import X.C1317760kHr;
import X.C1318070kIM;
import X.C1318080kIN;
import X.C1318090kIO;
import X.C1318310kIk;
import X.C214500lQ;
import X.C903410ZPk;
import X.InterfaceC1317430kHK;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS203S0101000_28;
import kotlin.jvm.internal.ALambdaS77S0001000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes22.dex */
public final class ServerConfigProvider implements InterfaceC1317430kHK {
    public final C1317600kHb LIZ;

    @Override // X.InterfaceC1317430kHK
    public final Sequence<C1318310kIk> LIZ() {
        List<C1318090kIO> listLIZJ;
        C1317600kHb c1317600kHb = this.LIZ;
        c1317600kHb.LIZ();
        C1317660kHh c1317660kHh = c1317600kHb.LJJIIZI;
        if (c1317660kHh != null && (listLIZJ = c1317660kHh.LIZJ()) != null) {
            return SequencesKt___SequencesKt.mapIndexedNotNull(CollectionsKt___CollectionsKt.asSequence(listLIZJ), new ALambdaS203S0101000_28(this, 10, 2));
        }
        return SequencesKt__SequencesKt.emptySequence();
    }

    @Override // X.InterfaceC1317430kHK
    public final Sequence<C1318310kIk> LIZLLL() {
        List<C1318090kIO> listLJIILIIL;
        C1317600kHb c1317600kHb = this.LIZ;
        c1317600kHb.LIZ();
        C1317660kHh c1317660kHh = c1317600kHb.LJJIIZI;
        if (c1317660kHh != null && (listLJIILIIL = c1317660kHh.LJIILIIL()) != null) {
            return SequencesKt___SequencesKt.mapIndexedNotNull(CollectionsKt___CollectionsKt.asSequence(listLJIILIIL), new ALambdaS203S0101000_28(this, 1, 1));
        }
        return SequencesKt__SequencesKt.emptySequence();
    }

    @Override // X.InterfaceC1317430kHK
    public final Sequence<C1318310kIk> LJI() {
        List<C1318090kIO> listLJIIL;
        C1317600kHb c1317600kHb = this.LIZ;
        c1317600kHb.LIZ();
        C1317660kHh c1317660kHh = c1317600kHb.LJJIIZI;
        if (c1317660kHh != null && (listLJIIL = c1317660kHh.LJIIL()) != null) {
            return SequencesKt___SequencesKt.mapIndexedNotNull(CollectionsKt___CollectionsKt.asSequence(listLJIIL), new ALambdaS203S0101000_28(this, 2, 0));
        }
        return SequencesKt__SequencesKt.emptySequence();
    }

    @Override // X.InterfaceC1317430kHK
    public final Sequence<C1318310kIk> LIZIZ() {
        List<C1318080kIN> listLJIIJJI;
        boolean z = C214500lQ.LIZ;
        if (C214500lQ.LIZ) {
            C1317600kHb c1317600kHb = this.LIZ;
            c1317600kHb.LIZ();
            List<C1318070kIM> list = c1317600kHb.LJJIJIIJI;
            if (list == null) {
                return SequencesKt__SequencesKt.emptySequence();
            }
            return SequencesKt___SequencesKt.mapIndexedNotNull(CollectionsKt___CollectionsKt.asSequence(list), new ALambdaS77S0001000_28(3, 1));
        }
        C1317600kHb c1317600kHb2 = this.LIZ;
        c1317600kHb2.LIZ();
        C1317660kHh c1317660kHh = c1317600kHb2.LJJIIZI;
        if (c1317660kHh != null && (listLJIIJJI = c1317660kHh.LJIIJJI()) != null) {
            return SequencesKt___SequencesKt.mapIndexedNotNull(CollectionsKt___CollectionsKt.asSequence(listLJIIJJI), new ALambdaS77S0001000_28(3, 0));
        }
        return SequencesKt__SequencesKt.emptySequence();
    }

    @Override // X.InterfaceC1317430kHK
    public final C1317540kHV LIZJ() {
        C1317670kHi c1317670kHiLJIIJ;
        Integer numLIZ;
        C1317600kHb c1317600kHb = this.LIZ;
        c1317600kHb.LIZ();
        C1317660kHh c1317660kHh = c1317600kHb.LJJIIZI;
        if (c1317660kHh == null || (c1317670kHiLJIIJ = c1317660kHh.LJIIJ()) == null || (numLIZ = c1317670kHiLJIIJ.LIZ()) == null) {
            return null;
        }
        int iIntValue = numLIZ.intValue();
        Integer numLIZIZ = c1317670kHiLJIIJ.LIZIZ();
        if (numLIZIZ == null) {
            return null;
        }
        int iIntValue2 = numLIZIZ.intValue();
        int i = (iIntValue / 100) % 100;
        int i2 = iIntValue % 100;
        int i3 = (iIntValue2 / 100) % 100;
        int i4 = iIntValue2 % 100;
        if (i >= 0 && i < 24 && i2 >= 0 && i2 < 60 && i3 >= 0 && i3 < 24 && i4 >= 0 && i4 < 60) {
            return new C1317540kHV(iIntValue, iIntValue2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【整点报时提醒】配置有误: beginTime=");
        sb.append(iIntValue);
        sb.append(", endTime=");
        sb.append(iIntValue2);
        C1316930kGW.LJ(StringBuilderCache.release(sb));
        return null;
    }

    @Override // X.InterfaceC1317430kHK
    public final C903410ZPk LJ() {
        C083D c083dLJ;
        int iIntValue;
        int iIntValue2;
        Integer num;
        Integer num2;
        C1317600kHb c1317600kHb = this.LIZ;
        c1317600kHb.LIZ();
        C1317660kHh c1317660kHh = c1317600kHb.LJJIIZI;
        if (c1317660kHh == null || (c083dLJ = c1317660kHh.LJ()) == null || c083dLJ.LIZJ()) {
            return null;
        }
        Double dLIZ = c083dLJ.LIZ();
        Intrinsics.checkNotNull(dLIZ);
        double dDoubleValue = dLIZ.doubleValue();
        List<Integer> listLIZIZ = c083dLJ.LIZIZ();
        if (listLIZIZ != null && (num2 = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ)) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 30;
        }
        List<Integer> listLIZIZ2 = c083dLJ.LIZIZ();
        if (listLIZIZ2 != null && (num = (Integer) CollectionsKt___CollectionsKt.lastOrNull((List) listLIZIZ2)) != null) {
            iIntValue2 = num.intValue();
        } else {
            iIntValue2 = 90;
        }
        return new C903410ZPk(dDoubleValue, new IntRange(iIntValue, iIntValue2));
    }

    @Override // X.InterfaceC1317430kHK
    public final C1317440kHL LJFF() {
        C1317760kHr c1317760kHrLJI;
        C1317600kHb c1317600kHb = this.LIZ;
        c1317600kHb.LIZ();
        C1317660kHh c1317660kHh = c1317600kHb.LJJIIZI;
        if (c1317660kHh == null || (c1317760kHrLJI = c1317660kHh.LJI()) == null || c1317760kHrLJI.LIZLLL()) {
            return null;
        }
        Long lLIZJ = c1317760kHrLJI.LIZJ();
        Intrinsics.checkNotNull(lLIZJ);
        int iLongValue = (int) lLIZJ.longValue();
        Long lLIZIZ = c1317760kHrLJI.LIZIZ();
        Intrinsics.checkNotNull(lLIZIZ);
        int iLongValue2 = (int) lLIZIZ.longValue();
        Long lLIZ = c1317760kHrLJI.LIZ();
        Intrinsics.checkNotNull(lLIZ);
        return new C1317440kHL(iLongValue, iLongValue2, (int) lLIZ.longValue());
    }

    public ServerConfigProvider(C1317600kHb persistence) {
        Intrinsics.checkNotNullParameter(persistence, "persistence");
        this.LIZ = persistence;
    }
}
