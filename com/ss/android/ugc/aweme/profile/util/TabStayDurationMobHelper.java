package com.ss.android.ugc.aweme.profile.util;

import X.C19292310Sw;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.pad_api.profile.IPadProfileMobService;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class TabStayDurationMobHelper {
    public boolean LIZ;
    public long LIZIZ = -1;
    public long LIZJ = -1;
    public String LIZLLL = "click";
    public long LJ = -1;
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(611));
    public int LJI = -1;
    public CollectionType LJII = CollectionType.UnSupport;

    public final void LIZIZ() {
        LIZLLL(-1);
        LIZJ(CollectionType.UnSupport);
        this.LIZIZ = -1L;
        this.LJ = -1L;
    }

    public final void LJ() {
        String str;
        if (this.LIZIZ != -1) {
            LIZ(this.LJI, this.LJII);
            this.LIZIZ = -1L;
        }
        if (this.LJ != -1) {
            int i = this.LJI;
            if (IPadUIService.LIZ.getInstance().LJIILJJIL()) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.LJ;
                if (jCurrentTimeMillis > 0 && i > -1) {
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    if (this.LIZ) {
                        str = "personal_homepage";
                    } else {
                        str = "others_homepage";
                    }
                    eventMapBuilder.appendParam("enter_from", str);
                    eventMapBuilder.appendParam("tab_name", C19292310Sw.LIZIZ(i));
                    eventMapBuilder.appendParam("tab_id", i);
                    String str2 = this.LIZLLL;
                    if (str2 == null) {
                        str2 = "click";
                    }
                    eventMapBuilder.appendParam("enter_method", str2);
                    eventMapBuilder.appendParam("tab_duration", jCurrentTimeMillis);
                    IPadProfileMobService companion = IPadProfileMobService.LIZ.getInstance();
                    Intrinsics.checkNotNull(eventMapBuilder);
                    companion.LIZIZ(eventMapBuilder);
                }
            }
            this.LJ = -1L;
        }
        if (this.LIZJ != -1) {
            System.currentTimeMillis();
            this.LIZJ = -1L;
        }
    }

    public TabStayDurationMobHelper(boolean z) {
        this.LIZ = z;
    }

    public final void LIZJ(CollectionType value) {
        Intrinsics.checkNotNullParameter(value, "value");
        CollectionType collectionType = this.LJII;
        if (collectionType != CollectionType.UnSupport && collectionType != value) {
            if (this.LIZIZ != -1) {
                LIZ(this.LJI, collectionType);
                this.LIZIZ = -1L;
            }
            this.LIZLLL = "click";
            this.LIZIZ = System.currentTimeMillis();
            this.LJ = System.currentTimeMillis();
        }
        this.LJII = value;
    }

    public final void LIZLLL(int i) {
        if (((Boolean) this.LJFF.getValue()).booleanValue()) {
            if (this.LJI != i) {
                LJ();
                this.LIZIZ = System.currentTimeMillis();
                this.LJ = System.currentTimeMillis();
                this.LIZJ = System.currentTimeMillis();
            }
        } else if (this.LJI != -1) {
            LJ();
            this.LIZIZ = System.currentTimeMillis();
            this.LIZJ = System.currentTimeMillis();
        }
        if (i != 16) {
            CollectionType collectionType = this.LJII;
            CollectionType collectionType2 = CollectionType.UnSupport;
            if (collectionType != collectionType2) {
                LIZJ(collectionType2);
            }
        }
        this.LJI = i;
    }

    public final void LIZ(int i, CollectionType collectionType) {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ;
        if (jCurrentTimeMillis > 0) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            if (this.LIZ) {
                str = "personal_homepage";
            } else {
                str = "others_homepage";
            }
            eventMapBuilder.appendParam("enter_from", str);
            eventMapBuilder.appendParam("tab_name", C19292310Sw.LIZIZ(i));
            eventMapBuilder.appendParam("tab_id", i);
            eventMapBuilder.appendParam("duration", jCurrentTimeMillis);
            if (CollectionType.UnSupport != collectionType) {
                eventMapBuilder.appendParam("sub_tab_name", collectionType.getTabKeyWord());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_tab_stay_duration", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.TabStayDurationMobHelper", "com.ss.android.ugc.aweme.profile.util.TabStayDurationMobHelper", "mob", "(ILcom/ss/android/ugc/aweme/profile/api/CollectionType;)V", "0");
        }
    }
}
