package com.ss.android.ugc.aweme.feed.snapshot;

import X.C1267060iy5;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SnapShotDelayUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(454));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(455));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class STAGE {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ STAGE[] $VALUES;
        public static final STAGE MAIN_FRAGMENT_CREATED;

        public static EnumEntries<STAGE> getEntries() {
            return $ENTRIES;
        }

        public static STAGE[] values() {
            return (STAGE[]) $VALUES.clone();
        }

        static {
            STAGE stage = new STAGE();
            MAIN_FRAGMENT_CREATED = stage;
            STAGE[] stageArr = {stage};
            $VALUES = stageArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stageArr);
        }

        public static STAGE valueOf(String str) {
            return (STAGE) Enum.valueOf(STAGE.class, str);
        }
    }

    public static void LIZ(STAGE stage, Function0 runnable, Function0 predicate) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        if (((Boolean) predicate.invoke()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("postAfterStage: ");
            sb.append(stage.name());
            sb.append(", predicate=true, post");
            C1267060iy5.LIZ(StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(((ConcurrentHashMap) LIZIZ.getValue()).get(stage), Boolean.TRUE)) {
                runnable.invoke();
                return;
            }
            Lazy lazy = LIZ;
            List arrayList = (List) ((ConcurrentHashMap) lazy.getValue()).get(stage);
            if (arrayList == null) {
                arrayList = new ArrayList();
                List list = (List) ((ConcurrentHashMap) lazy.getValue()).putIfAbsent(stage, arrayList);
                if (list != null) {
                    arrayList = list;
                }
            }
            arrayList.add(runnable);
            return;
        }
        runnable.invoke();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("postAfterStage: ");
        sb2.append(stage.name());
        sb2.append(", predicate=false, directly invoke");
        C1267060iy5.LIZ(StringBuilderCache.release(sb2));
    }
}
