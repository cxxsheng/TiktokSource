package com.ss.android.ugc.aweme.specact.xtab.downgrade;

import X.C14YC;
import X.InterfaceC775130UMa;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class XTabPageDowngradeDetector {
    public final InterfaceC775130UMa LIZ;
    public boolean LIZIZ;
    public State LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State DOWNGRADE;
        public static final State NORMAL;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("NORMAL", 0);
            NORMAL = state;
            State state2 = new State("DOWNGRADE", 1);
            DOWNGRADE = state2;
            State[] stateArr = {state, state2};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r6 = this;
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            kotlin.Lazy r0 = r6.LJ
            java.lang.Object r1 = r0.getValue()
            if (r1 == 0) goto L14
            boolean r0 = r6.LIZIZ
            if (r0 != 0) goto L14
            r2.add(r1)
        L14:
            r0 = 0
            com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseStrategy$SceneConfig[] r0 = new com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseStrategy.SceneConfig[r0]
            java.lang.Object[] r5 = r2.toArray(r0)
            com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseStrategy$SceneConfig[] r5 = (com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseStrategy.SceneConfig[]) r5
            int r4 = r5.length
            r2 = 0
        L1f:
            if (r2 >= r4) goto L4b
            r3 = r5[r2]
            int r1 = r3.getReleaseStrategy()
            r0 = 1
            if (r1 == r0) goto L48
            r0 = 2
            if (r1 == r0) goto L36
            com.ss.android.ugc.aweme.specact.xtab.downgrade.XTabPageDowngradeDetector$State r1 = com.ss.android.ugc.aweme.specact.xtab.downgrade.XTabPageDowngradeDetector.State.NORMAL
        L2f:
            com.ss.android.ugc.aweme.specact.xtab.downgrade.XTabPageDowngradeDetector$State r0 = com.ss.android.ugc.aweme.specact.xtab.downgrade.XTabPageDowngradeDetector.State.DOWNGRADE
            if (r1 == r0) goto L4c
            int r2 = r2 + 1
            goto L1f
        L36:
            com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseMemoryMonitor r0 = com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseMemoryMonitor.LIZ
            java.lang.String r0 = r3.getMemoryLevel()
            boolean r0 = com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseMemoryMonitor.LIZLLL(r0)
            if (r0 == 0) goto L45
            com.ss.android.ugc.aweme.specact.xtab.downgrade.XTabPageDowngradeDetector$State r1 = com.ss.android.ugc.aweme.specact.xtab.downgrade.XTabPageDowngradeDetector.State.NORMAL
            goto L2f
        L45:
            com.ss.android.ugc.aweme.specact.xtab.downgrade.XTabPageDowngradeDetector$State r1 = com.ss.android.ugc.aweme.specact.xtab.downgrade.XTabPageDowngradeDetector.State.DOWNGRADE
            goto L2f
        L48:
            com.ss.android.ugc.aweme.specact.xtab.downgrade.XTabPageDowngradeDetector$State r1 = com.ss.android.ugc.aweme.specact.xtab.downgrade.XTabPageDowngradeDetector.State.DOWNGRADE
            goto L2f
        L4b:
            r3 = 0
        L4c:
            java.lang.String r4 = "XTab_Campaign_Downgrade"
            if (r3 == 0) goto L94
            com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "detectDowngradeState downgrade caused by scene:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r4, r0)
            com.ss.android.ugc.aweme.specact.xtab.downgrade.XTabPageDowngradeDetector$State r3 = com.ss.android.ugc.aweme.specact.xtab.downgrade.XTabPageDowngradeDetector.State.DOWNGRADE
            if (r3 == 0) goto L94
        L69:
            com.ss.android.ugc.aweme.specact.xtab.downgrade.XTabPageDowngradeDetector$State r0 = r6.LIZJ
            if (r3 == r0) goto L93
            com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "downgrade state changed from "
            r1.append(r0)
            com.ss.android.ugc.aweme.specact.xtab.downgrade.XTabPageDowngradeDetector$State r0 = r6.LIZJ
            r1.append(r0)
            java.lang.String r0 = " to "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r4, r0)
            r6.LIZJ = r3
            X.0UMa r0 = r6.LIZ
            r0.LIZ(r3)
        L93:
            return
        L94:
            com.ss.android.ugc.aweme.specact.xtab.downgrade.XTabPageDowngradeDetector$State r3 = com.ss.android.ugc.aweme.specact.xtab.downgrade.XTabPageDowngradeDetector.State.NORMAL
            goto L69
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.xtab.downgrade.XTabPageDowngradeDetector.LIZ():void");
    }

    public XTabPageDowngradeDetector(C14YC listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        this.LIZJ = State.NORMAL;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 210));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(674));
    }
}
