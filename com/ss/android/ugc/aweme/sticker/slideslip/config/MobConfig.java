package com.ss.android.ugc.aweme.sticker.slideslip.config;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS432S0000000_19;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MobConfig {
    public final Function4<Long, Boolean, String, Boolean, Unit> LIZ;
    public final Function6<Long, String, String, String, String, String, Unit> LIZIZ;
    public final Function4<Long, Long, String, String, Unit> LIZJ;
    public final Function2<Long, Integer, Unit> LIZLLL;
    public final Function4<Long, String, Integer, String, Unit> LJ;
    public final Function4<Long, String, Integer, String, Unit> LJFF;

    public MobConfig() {
        this(null, null, null, null, null, null, 63, null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MobConfig) {
            return CheckNpe.checkEqual(((MobConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public MobConfig(Function4 mobSlideFetchData, Function6 mobFetchInsertData, Function4 mobForPanelDataReady, Function2 mobPanelOpenSuccess, Function4 mobPanelOpenFailed, Function4 mobPanelOpenCancel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        mobSlideFetchData = (i & 1) != 0 ? (AnonymousClass1) new Function4<Long, Boolean, String, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.slideslip.config.MobConfig.1
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Long l, Boolean bool, String str, Boolean bool2) {
                l.longValue();
                bool.booleanValue();
                bool2.booleanValue();
                Intrinsics.checkNotNullParameter(str, "<unused var>");
                return Unit.INSTANCE;
            }
        } : mobSlideFetchData;
        mobFetchInsertData = (i & 2) != 0 ? (AnonymousClass2) new Function6<Long, String, String, String, String, String, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.slideslip.config.MobConfig.2
            @Override // kotlin.jvm.functions.Function6
            public /* bridge */ /* synthetic */ Unit invoke(Long l, String str, String str2, String str3, String str4, String str5) {
                l.longValue();
                Intrinsics.checkNotNullParameter(str, "<unused var>");
                Intrinsics.checkNotNullParameter(str2, "<unused var>");
                Intrinsics.checkNotNullParameter(str3, "<unused var>");
                Intrinsics.checkNotNullParameter(str4, "<unused var>");
                Intrinsics.checkNotNullParameter(str5, "<unused var>");
                return Unit.INSTANCE;
            }
        } : mobFetchInsertData;
        mobForPanelDataReady = (i & 4) != 0 ? (AnonymousClass3) new Function4() { // from class: com.ss.android.ugc.aweme.sticker.slideslip.config.MobConfig.3
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                ((Number) obj).longValue();
                ((Number) obj2).longValue();
                Intrinsics.checkNotNullParameter((String) obj3, "<unused var>");
                Intrinsics.checkNotNullParameter((String) obj4, "<unused var>");
                return null;
            }
        } : mobForPanelDataReady;
        mobPanelOpenSuccess = (i & 8) != 0 ? AFLambdaS432S0000000_19.get$arr$(17) : mobPanelOpenSuccess;
        mobPanelOpenFailed = (i & 16) != 0 ? (AnonymousClass5) new Function4() { // from class: com.ss.android.ugc.aweme.sticker.slideslip.config.MobConfig.5
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                ((Number) obj).longValue();
                ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
                return null;
            }
        } : mobPanelOpenFailed;
        mobPanelOpenCancel = (i & 32) != 0 ? (AnonymousClass6) new Function4() { // from class: com.ss.android.ugc.aweme.sticker.slideslip.config.MobConfig.6
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                ((Number) obj).longValue();
                ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
                return null;
            }
        } : mobPanelOpenCancel;
        Intrinsics.checkNotNullParameter(mobSlideFetchData, "mobSlideFetchData");
        Intrinsics.checkNotNullParameter(mobFetchInsertData, "mobFetchInsertData");
        Intrinsics.checkNotNullParameter(mobForPanelDataReady, "mobForPanelDataReady");
        Intrinsics.checkNotNullParameter(mobPanelOpenSuccess, "mobPanelOpenSuccess");
        Intrinsics.checkNotNullParameter(mobPanelOpenFailed, "mobPanelOpenFailed");
        Intrinsics.checkNotNullParameter(mobPanelOpenCancel, "mobPanelOpenCancel");
        this.LIZ = mobSlideFetchData;
        this.LIZIZ = mobFetchInsertData;
        this.LIZJ = mobForPanelDataReady;
        this.LIZLLL = mobPanelOpenSuccess;
        this.LJ = mobPanelOpenFailed;
        this.LJFF = mobPanelOpenCancel;
    }
}
