package com.ss.android.ugc.aweme.player.dasp;

import X.C20101313eC;
import X.InterfaceC784090Uia;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DaspPlayerListeners {
    public static final ArrayList<PlayerDemandListener> LIZ = new ArrayList<>();
    public static final ArrayList<PlayerDemandListener> LIZIZ = new ArrayList<>();
    public static final ArrayList<InterfaceC784090Uia> LIZJ = new ArrayList<>();

    public interface PlayerDemandListener {
        void LIZ(DemandType demandType, int i);

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class DemandType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ DemandType[] $VALUES;
            public static final DemandType Default;
            public static final DemandType Label;
            public static final DemandType Multi;

            public static EnumEntries<DemandType> getEntries() {
                return $ENTRIES;
            }

            public static DemandType[] values() {
                return (DemandType[]) $VALUES.clone();
            }

            static {
                DemandType demandType = new DemandType("Default", 0);
                Default = demandType;
                DemandType demandType2 = new DemandType("Label", 1);
                Label = demandType2;
                DemandType demandType3 = new DemandType("Multi", 2);
                Multi = demandType3;
                DemandType[] demandTypeArr = {demandType, demandType2, demandType3};
                $VALUES = demandTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(demandTypeArr);
            }

            public static DemandType valueOf(String str) {
                return (DemandType) Enum.valueOf(DemandType.class, str);
            }

            public DemandType(String str, int i) {
            }
        }
    }

    public static void LIZ(PlayerDemandListener.DemandType type, int i) {
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("network demand change :type = ");
        sb.append(type);
        sb.append(",demand = ");
        sb.append(i);
        C20101313eC.LIZ("DaspPlayerListeners", StringBuilderCache.release(sb));
        Iterator<PlayerDemandListener> it = LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            PlayerDemandListener next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LIZ(type, i);
        }
    }
}
