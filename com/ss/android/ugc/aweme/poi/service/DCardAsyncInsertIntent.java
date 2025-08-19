package com.ss.android.ugc.aweme.poi.service;

import X.C1010520cIJ;
import X.C1011340cJd;
import X.C1011350cJe;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DCardAsyncInsertIntent extends C1011340cJd {
    public final String LIZ;
    public final Aweme LIZIZ;
    public final int LIZJ;
    public final Aweme LIZLLL;
    public final Function1<C1010520cIJ, Boolean> LJ;
    public Function1<? super C1011350cJe, Unit> LJFF;
    public LifeServiceCardLinkType LJI;

    @Override // X.C1011340cJd
    public final String LIZ() {
        return this.LIZ;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class FallbackPolicy {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FallbackPolicy[] $VALUES;
        public static final FallbackPolicy INSERT_FALLBACK_IMMEDIATELY;

        public static EnumEntries<FallbackPolicy> getEntries() {
            return $ENTRIES;
        }

        public static FallbackPolicy[] values() {
            return (FallbackPolicy[]) $VALUES.clone();
        }

        static {
            FallbackPolicy fallbackPolicy = new FallbackPolicy();
            INSERT_FALLBACK_IMMEDIATELY = fallbackPolicy;
            FallbackPolicy[] fallbackPolicyArr = {fallbackPolicy};
            $VALUES = fallbackPolicyArr;
            $ENTRIES = EnumEntriesKt.enumEntries(fallbackPolicyArr);
        }

        public static FallbackPolicy valueOf(String str) {
            return (FallbackPolicy) Enum.valueOf(FallbackPolicy.class, str);
        }
    }

    public /* synthetic */ DCardAsyncInsertIntent(String str, Aweme aweme, int i, Aweme aweme2, Function1 function1, int i2) {
        this(str, aweme, i, (i2 & 8) != 0 ? null : aweme2, (i2 & 16) != 0 ? FallbackPolicy.INSERT_FALLBACK_IMMEDIATELY : null, (Function1<? super C1010520cIJ, Boolean>) function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DCardAsyncInsertIntent(String eventType, Aweme dcardAweme, int i, Aweme aweme, FallbackPolicy fallbackPolicy, Function1<? super C1010520cIJ, Boolean> acceptInsert) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(dcardAweme, "dcardAweme");
        Intrinsics.checkNotNullParameter(fallbackPolicy, "fallbackPolicy");
        Intrinsics.checkNotNullParameter(acceptInsert, "acceptInsert");
        this.LIZ = eventType;
        this.LIZIZ = dcardAweme;
        this.LIZJ = i;
        this.LIZLLL = aweme;
        this.LJ = acceptInsert;
        this.LJI = LifeServiceCardLinkType.FROM_FEED;
    }
}
