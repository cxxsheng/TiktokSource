package com.ss.android.ugc.aweme.poi.dcard;

import X.C1011150cJK;
import android.app.Activity;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS436S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DCardFactory {
    public static final Function2<C1011150cJK, C1011150cJK, Boolean> LIZ = AFLambdaS436S0000000_23.get$arr$(39);
    public static final Function2<C1011150cJK, C1011150cJK, Boolean> LIZIZ = AFLambdaS436S0000000_23.get$arr$(38);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ReuseBy {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ReuseBy[] $VALUES;
        public static final ReuseBy REUSE_FROM_RECYCLE_POOL_WITH_SAME_TEMPLATE_AND_SAME_DATA;
        public static final ReuseBy REUSE_WITH_SAME_TEMPLATE_AND_SAME_DATA;
        public static final ReuseBy TAKE_FROM_PRELOAD;

        public static EnumEntries<ReuseBy> getEntries() {
            return $ENTRIES;
        }

        public static ReuseBy[] values() {
            return (ReuseBy[]) $VALUES.clone();
        }

        static {
            ReuseBy reuseBy = new ReuseBy("REUSE_WITH_SAME_TEMPLATE_AND_SAME_DATA", 0);
            REUSE_WITH_SAME_TEMPLATE_AND_SAME_DATA = reuseBy;
            ReuseBy reuseBy2 = new ReuseBy("TAKE_FROM_PRELOAD", 1);
            TAKE_FROM_PRELOAD = reuseBy2;
            ReuseBy reuseBy3 = new ReuseBy("REUSE_FROM_RECYCLE_POOL_WITH_SAME_TEMPLATE_AND_SAME_DATA", 2);
            REUSE_FROM_RECYCLE_POOL_WITH_SAME_TEMPLATE_AND_SAME_DATA = reuseBy3;
            ReuseBy[] reuseByArr = {reuseBy, reuseBy2, reuseBy3};
            $VALUES = reuseByArr;
            $ENTRIES = EnumEntriesKt.enumEntries(reuseByArr);
        }

        public static ReuseBy valueOf(String str) {
            return (ReuseBy) Enum.valueOf(ReuseBy.class, str);
        }

        public ReuseBy(String str, int i) {
        }
    }

    public static DCard LIZ(Activity context, C1011150cJK config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        return new DCard(context, config);
    }
}
