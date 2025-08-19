package com.ss.android.ugc.aweme.notification.model;

import X.AbstractC1023460cdB;
import X.C1008460cEz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.message.model.ForwardUrgeListResponse;
import com.ss.android.ugc.aweme.message.model.UrgeUserStruct;
import com.ss.android.ugc.aweme.notification.api.UrgeApiV2;
import com.ss.android.ugc.aweme.notification.model.MyUrgeModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MyUrgeModel extends AbstractC1023460cdB<UrgeUserStruct, Data> {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public static final class Data {
        public final long cursor;
        public final boolean isEndOfList;
        public final List<UrgeUserStruct> list;

        public Data() {
            this(0);
        }

        public final Object[] LIZJ() {
            return new Object[]{this.list, Long.valueOf(this.cursor), Boolean.valueOf(this.isEndOfList)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Data) {
                return CheckNpe.checkEqual(((Data) obj).LIZJ(), LIZJ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZJ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("MyUrgeModel$Data:%s,%s,%s", LIZJ());
        }

        public final long LIZ() {
            return this.cursor;
        }

        public final List<UrgeUserStruct> LIZIZ() {
            return this.list;
        }

        public final boolean LIZLLL() {
            return this.isEndOfList;
        }

        public /* synthetic */ Data(int i) {
            this(CollectionsKt__CollectionsKt.emptyList(), 0L, false);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Data(List<? extends UrgeUserStruct> list, long j, boolean z) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.list = list;
            this.cursor = j;
            this.isEndOfList = z;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<UrgeUserStruct> getItems() {
        Data data = (Data) this.mData;
        if (data != null) {
            return data.LIZIZ();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        if (((Data) this.mData) == null) {
            return true;
        }
        return !r1.LIZLLL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIJJI() {
        final Data data = (Data) this.mData;
        int i = 0;
        if (data == null) {
            data = new Data(i);
        }
        if (!data.LIZLLL()) {
            C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: com.ss.android.ugc.aweme.notification.model.MyUrgeModel$fetchMyUrgeList$1
                @Override // java.util.concurrent.Callable
                public final Object call() throws ExecutionException, InterruptedException {
                    List<UrgeUserStruct> list;
                    boolean z;
                    try {
                        MyUrgeModel myUrgeModel = this.this$0;
                        MyUrgeModel.Data data2 = data;
                        myUrgeModel.getClass();
                        ForwardUrgeListResponse forwardUrgeListResponse = ((UrgeApiV2) PlatformAbility.LIZIZ.getNetwork().LIZ(UrgeApiV2.class, "https://aweme.snssdk.com")).fetchMyUrgeList(data.LIZ(), 20).get();
                        Intrinsics.checkNotNullExpressionValue(forwardUrgeListResponse, "get(...)");
                        ForwardUrgeListResponse forwardUrgeListResponse2 = forwardUrgeListResponse;
                        myUrgeModel.getClass();
                        List<UrgeUserStruct> listLJJLIIIJLJLI = forwardUrgeListResponse2.LJJLIIIJLJLI();
                        if (listLJJLIIIJLJLI == null || (list = CollectionsKt___CollectionsKt.plus((Collection) data2.LIZIZ(), (Iterable) listLJJLIIIJLJLI)) == null) {
                            list = data2.LIZIZ();
                        }
                        long cursor = forwardUrgeListResponse2.getCursor();
                        if (forwardUrgeListResponse2.getHasMore() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        data2.getClass();
                        Intrinsics.checkNotNullParameter(list, "list");
                        return new MyUrgeModel.Data(list, cursor, z);
                    } catch (ExecutionException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.mo.MyUrgeModel$fetchMyUrgeList$1", "cal", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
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

    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.ss.android.ugc.aweme.notification.model.MyUrgeModel$Data] */
    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.mData = new Data(0);
        LJIIJJI();
    }
}
