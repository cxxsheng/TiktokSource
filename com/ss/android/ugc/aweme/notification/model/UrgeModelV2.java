package com.ss.android.ugc.aweme.notification.model;

import X.AbstractC1023460cdB;
import X.C1008460cEz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.message.model.GiftStatisticsStruct;
import com.ss.android.ugc.aweme.message.model.ReverseUrgeListResponse;
import com.ss.android.ugc.aweme.message.model.ReverseUrgeListWithinWeekResponse;
import com.ss.android.ugc.aweme.message.model.UrgeUserStruct;
import com.ss.android.ugc.aweme.notification.api.UrgeApiV2;
import com.ss.android.ugc.aweme.notification.model.UrgeModelV2;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class UrgeModelV2 extends AbstractC1023460cdB<UrgeUserStruct, Data> {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // X.AbstractC1023460cdB
    public final boolean needCheckEmptyForQueryType() {
        return false;
    }

    public static final class Data {
        public final long cursor;
        public final GiftStatisticsStruct giftStatistics;
        public final List<UrgeUserStruct> historyList;
        public final boolean isEndOfHistoryList;
        public final boolean isEndOfWeekList;
        public final int sendGiftCount;
        public final String topTitle;
        public final int urgeLiveCount;
        public final List<UrgeUserStruct> weekList;

        public Data() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return Intrinsics.areEqual(this.weekList, data.weekList) && Intrinsics.areEqual(this.historyList, data.historyList) && Intrinsics.areEqual(this.giftStatistics, data.giftStatistics) && this.cursor == data.cursor && this.isEndOfWeekList == data.isEndOfWeekList && this.isEndOfHistoryList == data.isEndOfHistoryList && Intrinsics.areEqual(this.topTitle, data.topTitle) && this.urgeLiveCount == data.urgeLiveCount && this.sendGiftCount == data.sendGiftCount;
        }

        public final int hashCode() {
            int iHashCode = ((this.weekList.hashCode() * 31) + this.historyList.hashCode()) * 31;
            GiftStatisticsStruct giftStatisticsStruct = this.giftStatistics;
            int iHashCode2 = giftStatisticsStruct == null ? 0 : giftStatisticsStruct.hashCode();
            long j = this.cursor;
            return ((((((((((((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.isEndOfWeekList ? 1231 : 1237)) * 31) + (this.isEndOfHistoryList ? 1231 : 1237)) * 31) + this.topTitle.hashCode()) * 31) + this.urgeLiveCount) * 31) + this.sendGiftCount;
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Data(weekList=");
            sb.append(this.weekList);
            sb.append(", historyList=");
            sb.append(this.historyList);
            sb.append(", giftStatistics=");
            sb.append(this.giftStatistics);
            sb.append(", cursor=");
            sb.append(this.cursor);
            sb.append(", isEndOfWeekList=");
            sb.append(this.isEndOfWeekList);
            sb.append(", isEndOfHistoryList=");
            sb.append(this.isEndOfHistoryList);
            sb.append(", topTitle=");
            sb.append(this.topTitle);
            sb.append(", urgeLiveCount=");
            sb.append(this.urgeLiveCount);
            sb.append(", sendGiftCount=");
            sb.append(this.sendGiftCount);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final long LIZIZ() {
            return this.cursor;
        }

        public final GiftStatisticsStruct LIZJ() {
            return this.giftStatistics;
        }

        public final List<UrgeUserStruct> LIZLLL() {
            return this.historyList;
        }

        public final int LJ() {
            return this.sendGiftCount;
        }

        public final String LJFF() {
            return this.topTitle;
        }

        public final int LJI() {
            return this.urgeLiveCount;
        }

        public final List<UrgeUserStruct> LJII() {
            return this.weekList;
        }

        public final boolean LJIIIIZZ() {
            return this.isEndOfHistoryList;
        }

        public final boolean LJIIIZ() {
            return this.isEndOfWeekList;
        }

        public /* synthetic */ Data(int i) {
            this(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null, 0L, false, false, "", 0, 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Data(List<? extends UrgeUserStruct> weekList, List<? extends UrgeUserStruct> historyList, GiftStatisticsStruct giftStatisticsStruct, long j, boolean z, boolean z2, String topTitle, int i, int i2) {
            Intrinsics.checkNotNullParameter(weekList, "weekList");
            Intrinsics.checkNotNullParameter(historyList, "historyList");
            Intrinsics.checkNotNullParameter(topTitle, "topTitle");
            this.weekList = weekList;
            this.historyList = historyList;
            this.giftStatistics = giftStatisticsStruct;
            this.cursor = j;
            this.isEndOfWeekList = z;
            this.isEndOfHistoryList = z2;
            this.topTitle = topTitle;
            this.urgeLiveCount = i;
            this.sendGiftCount = i2;
        }

        public static Data LIZ(Data data, List list, List list2, GiftStatisticsStruct giftStatisticsStruct, long j, boolean z, boolean z2, String str, int i, int i2, int i3) {
            int i4 = i2;
            int i5 = i;
            String topTitle = str;
            boolean z3 = z2;
            long j2 = j;
            GiftStatisticsStruct giftStatisticsStruct2 = giftStatisticsStruct;
            List historyList = list2;
            boolean z4 = z;
            List weekList = list;
            if ((i3 & 1) != 0) {
                weekList = data.weekList;
            }
            if ((i3 & 2) != 0) {
                historyList = data.historyList;
            }
            if ((i3 & 4) != 0) {
                giftStatisticsStruct2 = data.giftStatistics;
            }
            if ((i3 & 8) != 0) {
                j2 = data.cursor;
            }
            if ((i3 & 16) != 0) {
                z4 = data.isEndOfWeekList;
            }
            if ((i3 & 32) != 0) {
                z3 = data.isEndOfHistoryList;
            }
            if ((i3 & 64) != 0) {
                topTitle = data.topTitle;
            }
            if ((i3 & 128) != 0) {
                i5 = data.urgeLiveCount;
            }
            if ((i3 & 256) != 0) {
                i4 = data.sendGiftCount;
            }
            data.getClass();
            Intrinsics.checkNotNullParameter(weekList, "weekList");
            Intrinsics.checkNotNullParameter(historyList, "historyList");
            Intrinsics.checkNotNullParameter(topTitle, "topTitle");
            return new Data(weekList, historyList, giftStatisticsStruct2, j2, z4, z3, topTitle, i5, i4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<UrgeUserStruct> getItems() {
        Data data = (Data) this.mData;
        if (data != null) {
            return CollectionsKt___CollectionsKt.plus((Collection) data.LJII(), (Iterable) data.LIZLLL());
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        Data data = (Data) this.mData;
        if (data == null || !data.LJIIIZ() || !data.LJIIIIZZ()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIJJI() {
        final Data data = (Data) this.mData;
        int i = 0;
        if (data == null) {
            data = new Data(i);
        }
        if (!data.LJIIIZ()) {
            C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: com.ss.android.ugc.aweme.notification.model.UrgeModelV2$fetchUrgeList$1
                @Override // java.util.concurrent.Callable
                public final Object call() throws ExecutionException, InterruptedException {
                    try {
                        UrgeModelV2 urgeModelV2 = this.this$0;
                        UrgeModelV2.Data data2 = data;
                        urgeModelV2.getClass();
                        ReverseUrgeListWithinWeekResponse reverseUrgeListWithinWeekResponse = ((UrgeApiV2) PlatformAbility.LIZIZ.getNetwork().LIZ(UrgeApiV2.class, "https://aweme.snssdk.com")).fetchUrgeListWithinWeek(data.LIZIZ(), 20).get();
                        Intrinsics.checkNotNullExpressionValue(reverseUrgeListWithinWeekResponse, "get(...)");
                        return UrgeModelV2.LJIILIIL(data2, reverseUrgeListWithinWeekResponse);
                    } catch (ExecutionException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.mo.UrgeModelV2$fetchUrgeList$1", "cal", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                        throw ModelChecker.getCompatibleException(e);
                    }
                }
            }, 0);
        } else {
            if (data.LJIIIIZZ()) {
                return;
            }
            C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: com.ss.android.ugc.aweme.notification.model.UrgeModelV2$fetchUrgeList$2
                @Override // java.util.concurrent.Callable
                public final Object call() throws ExecutionException, InterruptedException {
                    try {
                        UrgeModelV2 urgeModelV2 = this.this$0;
                        UrgeModelV2.Data data2 = data;
                        urgeModelV2.getClass();
                        ReverseUrgeListResponse reverseUrgeListResponse = ((UrgeApiV2) PlatformAbility.LIZIZ.getNetwork().LIZ(UrgeApiV2.class, "https://aweme.snssdk.com")).fetchUrgeListAfterWeek().get();
                        Intrinsics.checkNotNullExpressionValue(reverseUrgeListResponse, "get(...)");
                        List<UrgeUserStruct> listLJJLIIIJLJLI = reverseUrgeListResponse.LJJLIIIJLJLI();
                        if (listLJJLIIIJLJLI == null) {
                            listLJJLIIIJLJLI = data2.LIZLLL();
                        }
                        return UrgeModelV2.Data.LIZ(data2, null, listLJJLIIIJLJLI, null, 0L, false, true, null, 0, 0, 477);
                    } catch (ExecutionException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.mo.UrgeModelV2$fetchUrgeList$2", "cal", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                        throw ModelChecker.getCompatibleException(e);
                    }
                }
            }, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    public final void handleData(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.mData = data;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 0) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIJJI();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.ss.android.ugc.aweme.notification.model.UrgeModelV2$Data] */
    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.mData = new Data(0);
        LJIIJJI();
    }

    public static Data LJIILIIL(Data data, ReverseUrgeListWithinWeekResponse reverseUrgeListWithinWeekResponse) {
        List<UrgeUserStruct> listLJII;
        boolean z;
        List<UrgeUserStruct> listLJJLIIIJLJLI = reverseUrgeListWithinWeekResponse.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI == null || (listLJII = CollectionsKt___CollectionsKt.plus((Collection) data.LJII(), (Iterable) listLJJLIIIJLJLI)) == null) {
            listLJII = data.LJII();
        }
        GiftStatisticsStruct giftStatisticsStructLJJLIIJ = reverseUrgeListWithinWeekResponse.LJJLIIJ();
        long cursor = reverseUrgeListWithinWeekResponse.getCursor();
        if (reverseUrgeListWithinWeekResponse.getHasMore() == 0) {
            z = true;
        } else {
            z = false;
        }
        String strLJJLJ = reverseUrgeListWithinWeekResponse.LJJLJ();
        if (strLJJLJ == null) {
            strLJJLJ = "";
        }
        return Data.LIZ(data, listLJII, null, giftStatisticsStructLJJLIIJ, cursor, z, false, strLJJLJ, reverseUrgeListWithinWeekResponse.LJJLJLI(), reverseUrgeListWithinWeekResponse.LJJLIIIJLLLLLLLZ(), 34);
    }
}
