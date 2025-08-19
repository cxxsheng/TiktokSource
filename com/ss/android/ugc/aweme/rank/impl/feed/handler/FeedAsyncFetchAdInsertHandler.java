package com.ss.android.ugc.aweme.rank.impl.feed.handler;

import X.C13GW;
import X.C13GX;
import X.C13GY;
import X.C20021813Fl;
import bolts.Task;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedAsyncFetchAdInsertHandler extends C13GX<C20021813Fl> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(807));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CheckStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CheckStatus[] $VALUES;
        public static final CheckStatus CAN_INSERT;
        public static final CheckStatus DATA_INVALID;
        public static final CheckStatus DUPLICATION_AD;
        public static final CheckStatus INDEX_CHANGED;

        public static EnumEntries<CheckStatus> getEntries() {
            return $ENTRIES;
        }

        public static CheckStatus[] values() {
            return (CheckStatus[]) $VALUES.clone();
        }

        static {
            CheckStatus checkStatus = new CheckStatus("CAN_INSERT", 0);
            CAN_INSERT = checkStatus;
            CheckStatus checkStatus2 = new CheckStatus("DATA_INVALID", 1);
            DATA_INVALID = checkStatus2;
            CheckStatus checkStatus3 = new CheckStatus("INDEX_CHANGED", 2);
            INDEX_CHANGED = checkStatus3;
            CheckStatus checkStatus4 = new CheckStatus("DUPLICATION_AD", 3);
            DUPLICATION_AD = checkStatus4;
            CheckStatus[] checkStatusArr = {checkStatus, checkStatus2, checkStatus3, checkStatus4};
            $VALUES = checkStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(checkStatusArr);
        }

        public static CheckStatus valueOf(String str) {
            return (CheckStatus) Enum.valueOf(CheckStatus.class, str);
        }

        public CheckStatus(String str, int i) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C13GX
    public final void LIZ(final C13GY c13gy, final C13GW chain) {
        final List mutableList;
        Intrinsics.checkNotNullParameter(chain, "chain");
        final C20021813Fl c20021813Fl = (C20021813Fl) chain.LIZ;
        List<? extends Aweme> list = c20021813Fl.LJIIJ;
        if (list != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) != null && !mutableList.isEmpty()) {
            Task.call(new Callable() { // from class: X.13Fj
                /* JADX WARN: Removed duplicated region for block: B:49:0x016a  */
                @Override // java.util.concurrent.Callable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object call() throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 970
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC20021613Fj.call():java.lang.Object");
                }
            }, Task.UI_THREAD_EXECUTOR);
        } else if (c13gy != null) {
            c13gy.LIZ(chain, new Exception("finalList is null or empty"));
        }
    }
}
