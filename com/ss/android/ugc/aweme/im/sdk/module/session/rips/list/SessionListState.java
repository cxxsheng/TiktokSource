package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list;

import X.C0FTY;
import X.C1859870yOE;
import X.C503710JiQ;
import X.InterfaceC1857730yKm;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import java.util.ArrayList;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SessionListState implements State {
    public final List<InterfaceC1857730yKm> a;
    public final LoadMoreStatus b;
    public final InterfaceC1857730yKm c;
    public final boolean d;
    public final C1859870yOE e;
    public final List<C0FTY> f;
    public final C503710JiQ g;
    public final TraceLog h;

    public SessionListState() {
        this(null, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionListState)) {
            return false;
        }
        SessionListState sessionListState = (SessionListState) obj;
        return Intrinsics.areEqual(this.a, sessionListState.a) && this.b == sessionListState.b && Intrinsics.areEqual(this.c, sessionListState.c) && this.d == sessionListState.d && Intrinsics.areEqual(this.e, sessionListState.e) && Intrinsics.areEqual(this.f, sessionListState.f) && Intrinsics.areEqual(this.g, sessionListState.g) && Intrinsics.areEqual(this.h, sessionListState.h);
    }

    public final int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        InterfaceC1857730yKm interfaceC1857730yKm = this.c;
        int iHashCode2 = (((iHashCode + (interfaceC1857730yKm == null ? 0 : interfaceC1857730yKm.hashCode())) * 31) + (this.d ? 1231 : 1237)) * 31;
        C1859870yOE c1859870yOE = this.e;
        int iHashCode3 = (iHashCode2 + (c1859870yOE == null ? 0 : c1859870yOE.hashCode())) * 31;
        List<C0FTY> list = this.f;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        C503710JiQ c503710JiQ = this.g;
        int iHashCode5 = (iHashCode4 + (c503710JiQ == null ? 0 : c503710JiQ.hashCode())) * 31;
        TraceLog traceLog = this.h;
        return iHashCode5 + (traceLog != null ? traceLog.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SessionListState(items=");
        sb.append(this.a);
        sb.append(", loadMoreStatus=");
        sb.append(this.b);
        sb.append(", changeOneItem=");
        sb.append(this.c);
        sb.append(", fullRefresh=");
        sb.append(this.d);
        sb.append(", foldLabelData=");
        sb.append(this.e);
        sb.append(", recommendData=");
        sb.append(this.f);
        sb.append(", loadMoreData=");
        sb.append(this.g);
        sb.append(", traceLog=");
        sb.append(this.h);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LoadMoreStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadMoreStatus[] $VALUES;
        public static final LoadMoreStatus Empty;
        public static final LoadMoreStatus EmptyError;
        public static final LoadMoreStatus HIDE;
        public static final LoadMoreStatus Loading;
        public static final LoadMoreStatus NOSDKDATA_LOADING;

        public static EnumEntries<LoadMoreStatus> getEntries() {
            return $ENTRIES;
        }

        public static LoadMoreStatus[] values() {
            return (LoadMoreStatus[]) $VALUES.clone();
        }

        static {
            LoadMoreStatus loadMoreStatus = new LoadMoreStatus("Loading", 0);
            Loading = loadMoreStatus;
            LoadMoreStatus loadMoreStatus2 = new LoadMoreStatus("Empty", 1);
            Empty = loadMoreStatus2;
            LoadMoreStatus loadMoreStatus3 = new LoadMoreStatus("HIDE", 2);
            HIDE = loadMoreStatus3;
            LoadMoreStatus loadMoreStatus4 = new LoadMoreStatus("EmptyError", 3);
            EmptyError = loadMoreStatus4;
            LoadMoreStatus loadMoreStatus5 = new LoadMoreStatus("NOSDKDATA_LOADING", 4);
            NOSDKDATA_LOADING = loadMoreStatus5;
            LoadMoreStatus[] loadMoreStatusArr = {loadMoreStatus, loadMoreStatus2, loadMoreStatus3, loadMoreStatus4, loadMoreStatus5};
            $VALUES = loadMoreStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadMoreStatusArr);
        }

        public static LoadMoreStatus valueOf(String str) {
            return (LoadMoreStatus) Enum.valueOf(LoadMoreStatus.class, str);
        }

        public LoadMoreStatus(String str, int i) {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SessionListState(List list, int i) {
        LoadMoreStatus loadMoreStatus;
        List arrayList = (i & 1) != 0 ? new ArrayList() : list;
        if ((i & 2) != 0) {
            loadMoreStatus = LoadMoreStatus.Empty;
        } else {
            loadMoreStatus = null;
        }
        this(arrayList, loadMoreStatus, null, false, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SessionListState(List<? extends InterfaceC1857730yKm> items, LoadMoreStatus loadMoreStatus, InterfaceC1857730yKm interfaceC1857730yKm, boolean z, C1859870yOE c1859870yOE, List<C0FTY> list, C503710JiQ c503710JiQ, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(loadMoreStatus, "loadMoreStatus");
        this.a = items;
        this.b = loadMoreStatus;
        this.c = interfaceC1857730yKm;
        this.d = z;
        this.e = c1859870yOE;
        this.f = list;
        this.g = c503710JiQ;
        this.h = traceLog;
    }

    public static SessionListState LIZ(SessionListState sessionListState, List list, LoadMoreStatus loadMoreStatus, InterfaceC1857730yKm interfaceC1857730yKm, boolean z, C1859870yOE c1859870yOE, List list2, C503710JiQ c503710JiQ, TraceLog traceLog, int i) {
        TraceLog traceLog2 = traceLog;
        C503710JiQ c503710JiQ2 = c503710JiQ;
        List list3 = list2;
        C1859870yOE c1859870yOE2 = c1859870yOE;
        boolean z2 = z;
        InterfaceC1857730yKm interfaceC1857730yKm2 = interfaceC1857730yKm;
        LoadMoreStatus loadMoreStatus2 = loadMoreStatus;
        List items = list;
        if ((i & 1) != 0) {
            items = sessionListState.a;
        }
        if ((i & 2) != 0) {
            loadMoreStatus2 = sessionListState.b;
        }
        if ((i & 4) != 0) {
            interfaceC1857730yKm2 = sessionListState.c;
        }
        if ((i & 8) != 0) {
            z2 = sessionListState.d;
        }
        if ((i & 16) != 0) {
            c1859870yOE2 = sessionListState.e;
        }
        if ((i & 32) != 0) {
            list3 = sessionListState.f;
        }
        if ((i & 64) != 0) {
            c503710JiQ2 = sessionListState.g;
        }
        if ((i & 128) != 0) {
            traceLog2 = sessionListState.h;
        }
        sessionListState.getClass();
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(loadMoreStatus2, "loadMoreStatus");
        return new SessionListState(items, loadMoreStatus2, interfaceC1857730yKm2, z2, c1859870yOE2, list3, c503710JiQ2, traceLog2);
    }
}
