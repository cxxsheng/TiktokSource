package com.ss.android.ugc.aweme.activitytab.config.adapter;

import X.AbstractC2309361FKx;
import com.ss.android.ugc.aweme.activitytab.IActivityTabResourceAdapterBuilder;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabConfig;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabInfo;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ActivityTabResourceAdapterBuilder implements IActivityTabResourceAdapterBuilder {
    public static volatile ActivityTabResourceAdapterBuilder LIZ;

    public static ActivityTabResourceAdapterBuilder LIZIZ() {
        if (LIZ == null) {
            synchronized (ActivityTabResourceAdapterBuilder.class) {
                if (LIZ == null) {
                    LIZ = new ActivityTabResourceAdapterBuilder();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTabResourceAdapterBuilder
    public final AbstractC2309361FKx LIZ(final String tabId, final String tabType, final ActivityTopicTabInfo activityInfo) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(activityInfo, "activityInfo");
        if (Intrinsics.areEqual(tabType, "real_time_activity")) {
            return new RealTimeActivityTabResourceAdapter(tabId, tabType, activityInfo);
        }
        return new AbstractC2309361FKx(tabId, tabType, activityInfo) { // from class: X.1FL5
            public final C1FL3 LJ;

            @Override // X.AbstractC2309361FKx
            public final String LJIIIZ() {
                return "NormalActivityTabResourceAdapter";
            }

            @Override // X.C1FL6
            public final C1FLI LIZJ() {
                this.LJ.getClass();
                return null;
            }

            @Override // X.C1FL6
            public final Pair<Boolean, Long> LIZLLL() {
                return this.LJ.LIZLLL();
            }

            @Override // X.C1FL6
            public final void LJ() {
                this.LJ.getClass();
            }

            @Override // X.C1FL6
            public final boolean LJFF() {
                this.LJ.getClass();
                return false;
            }

            @Override // X.C1FL6
            public final void LJI() {
                this.LJ.LJI();
            }

            @Override // X.C1FL6
            public final void LJII() {
                this.LJ.getClass();
            }

            @Override // X.C1FL6
            public final ActivityTopicTabConfig LJIIIIZZ() {
                return this.LJ.LIZJ;
            }

            @Override // X.C1FL6
            public final ActivityTopicTabInfo getActivityInfo() {
                return this.LJ.LIZ;
            }

            @Override // X.C1FL6
            public final String getTabId() {
                return this.LJ.LIZIZ;
            }

            @Override // X.C1FL6
            public final boolean s2() {
                this.LJ.getClass();
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(tabId, tabType, activityInfo);
                Intrinsics.checkNotNullParameter(tabId, "activityTabId");
                Intrinsics.checkNotNullParameter(tabType, "tabType");
                Intrinsics.checkNotNullParameter(activityInfo, "config");
                this.LJ = new C1FL3(activityInfo, tabId);
            }
        };
    }
}
