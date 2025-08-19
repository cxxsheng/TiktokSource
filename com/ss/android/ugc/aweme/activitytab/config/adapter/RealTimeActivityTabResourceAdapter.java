package com.ss.android.ugc.aweme.activitytab.config.adapter;

import X.AbstractC2309361FKx;
import X.C1FLD;
import X.C1FLI;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabConfig;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabInfo;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS99S1000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class RealTimeActivityTabResourceAdapter extends AbstractC2309361FKx {
    public final C1FLD LJ;

    @Override // X.AbstractC2309361FKx
    public final String LJIIIZ() {
        return "RealTimeActivityTabResourceAdapter";
    }

    @Override // X.C1FL6
    public final C1FLI LIZJ() {
        return this.LJ.LJII;
    }

    @Override // X.C1FL6
    public final Pair<Boolean, Long> LIZLLL() {
        return this.LJ.LIZLLL();
    }

    @Override // X.C1FL6
    public final void LJ() {
        this.LJ.LJ();
    }

    @Override // X.C1FL6
    public final boolean LJFF() {
        this.LJ.getClass();
        return true;
    }

    @Override // X.C1FL6
    public final void LJI() {
        this.LJ.LJI();
    }

    @Override // X.C1FL6
    public final void LJII() {
        this.LJ.LJII();
    }

    @Override // X.C1FL6
    public final ActivityTopicTabConfig LJIIIIZZ() {
        return this.LJ.LJIIIIZZ();
    }

    @Override // X.C1FL6
    public final ActivityTopicTabInfo getActivityInfo() {
        return this.LJ.LJFF;
    }

    @Override // X.C1FL6
    public final String getTabId() {
        return this.LJ.LIZ;
    }

    @Override // X.C1FL6
    public final boolean s2() {
        return this.LJ.s2();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealTimeActivityTabResourceAdapter(String activityTabId, String tabType, ActivityTopicTabInfo config) {
        super(activityTabId, tabType, config);
        Intrinsics.checkNotNullParameter(activityTabId, "activityTabId");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJ = new C1FLD(config, activityTabId, new ALambdaS99S1000000_50(activityTabId, 4));
    }
}
