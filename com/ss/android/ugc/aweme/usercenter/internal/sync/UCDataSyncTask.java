package com.ss.android.ugc.aweme.usercenter.internal.sync;

import X.C376470Eig;
import X.C376480Eih;
import X.C379350EnK;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.SyncPlanResponse;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.UCDataReportTaskModel;
import com.ss.android.ugc.aweme.usercenter.model.RequestSource;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class UCDataSyncTask {
    public final RequestSource LIZ;
    public Function1<? super Boolean, Unit> LIZIZ;
    public final String LIZJ;

    public UCDataSyncTask(RequestSource requestSource) {
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        this.LIZ = requestSource;
        this.LIZJ = String.valueOf(hashCode());
    }

    public final void LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append(',');
        sb.append(this.LIZ);
        sb.append(", single ");
        sb.append(str);
        C379350EnK.LJFF(StringBuilderCache.release(sb));
    }

    public static SyncPlanResponse LJ(C376480Eih c376480Eih) {
        ArrayList arrayList;
        SyncPlanResponse syncPlanResponse = new SyncPlanResponse();
        List<C376470Eig> list = c376480Eih.LIZLLL;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (C376470Eig c376470Eig : list) {
                UCDataReportTaskModel uCDataReportTaskModel = new UCDataReportTaskModel();
                uCDataReportTaskModel.setReportAt(c376470Eig.LIZ());
                uCDataReportTaskModel.setTableName(c376470Eig.LIZIZ());
                arrayList.add(uCDataReportTaskModel);
            }
        } else {
            arrayList = null;
        }
        syncPlanResponse.setReportTaskList(arrayList);
        syncPlanResponse.setTableMetaMap(c376480Eih.LIZJ);
        syncPlanResponse.setTableNames(c376480Eih.LIZIZ);
        return syncPlanResponse;
    }

    public final void LIZLLL(String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finish, ret=");
        sb.append(z);
        sb.append(", ");
        sb.append(str);
        LIZJ(StringBuilderCache.release(sb));
        Function1<? super Boolean, Unit> function1 = this.LIZIZ;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.Object r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.usercenter.internal.sync.UCDataSyncTask.LIZ(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0143  */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v27, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.util.List<java.lang.String> r21, kotlin.coroutines.Continuation<? super kotlin.Unit> r22) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.usercenter.internal.sync.UCDataSyncTask.LIZIZ(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
