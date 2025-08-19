package com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask;

import X.C1F8P;
import X.C389570F9c;
import X.C389590F9e;
import X.C389610F9g;
import Y.AObjectS17S0000000_8;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.CommonSubscribeManager;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;

/* loaded from: classes54.dex */
public final class CommonSubscribePanelTask {
    public final String LIZ;
    public final C389610F9g LIZIZ;
    public Status LIZJ;
    public String LIZLLL;
    public final Lazy LJ;
    public Deferred LJFF;
    public C389590F9e LJI;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Status {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Status[] $VALUES;
        public static final Status CANCELED;
        public static final Status IDLE;
        public static final Status RUNNING;
        public final int value;

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        static {
            Status status = new Status("IDLE", 0, 0);
            IDLE = status;
            Status status2 = new Status("RUNNING", 1, 10);
            RUNNING = status2;
            Status status3 = new Status("CANCELED", 2, 20);
            CANCELED = status3;
            Status[] statusArr = {status, status2, status3};
            $VALUES = statusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public Status(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final boolean LIZIZ() {
        if (this.LIZJ == Status.CANCELED) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        C389590F9e c389590F9e;
        if (!LIZIZ() || (c389590F9e = this.LJI) == null || !c389590F9e.LIZLLL) {
            return false;
        }
        return true;
    }

    public final void LJ(Function1<? super C389590F9e, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ((List) this.LJ.getValue()).add(block);
    }

    public final void LIZ(Integer num, String str) {
        CommonSubscribePanelTask commonSubscribePanelTask = CommonSubscribePanelTaskManager.LIZ;
        CommonSubscribePanelTaskManager.LIZ(this.LIZ, new C389590F9e(num, str, Integer.valueOf(hashCode()), false, null, 24));
    }

    public final void LJFF(int i, String str) {
        if (LIZIZ()) {
            return;
        }
        CommonSubscribeManager.LIZJ(this.LIZLLL);
        LIZ(Integer.valueOf(i), str);
    }

    public CommonSubscribePanelTask(String popId, C389610F9g panelConfig) {
        Intrinsics.checkNotNullParameter(popId, "popId");
        Intrinsics.checkNotNullParameter(panelConfig, "panelConfig");
        this.LIZ = popId;
        this.LIZIZ = panelConfig;
        this.LIZJ = Status.IDLE;
        this.LJ = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(11));
    }

    public static void LIZLLL(int i, int i2, String str, C389610F9g c389610F9g) {
        long jLongValue;
        Long l = c389610F9g.LJFF;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        C389570F9c.LIZIZ(i, C1F8P.LIZ().LIZIZ() - jLongValue, i2, str, c389610F9g.LIZ, c389610F9g.LIZIZ);
    }
}
