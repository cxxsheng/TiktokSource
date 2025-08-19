package com.ss.android.ugc.aweme.usercenter.internal.logic.query;

import X.AbstractC380560EpH;
import X.C379160En1;
import X.C379170En2;
import X.C379350EnK;
import X.C379400EnP;
import X.C379880EoB;
import X.InterfaceC379550Ene;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.usercenter.internal.model.SyncRequestType;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCGetResponse;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.GetRowsV2Response;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.MixRowData;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.SyncMsgPayload;
import com.ss.android.ugc.aweme.usercenter.internal.net.UserCenterNetRepo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes54.dex */
public final class SingleTableQueryTask {
    public final UCTable LIZ;
    public final boolean LIZIZ;
    public final Object LIZJ;
    public final Lazy LIZLLL;
    public Function1<? super List<? extends AbstractC380560EpH>, Unit> LJ;

    public final void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleTableQuery:");
        sb.append(this.LIZJ);
        sb.append(", ");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(str);
        C379350EnK.LIZLLL(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.ArrayList] */
    public final Object LIZJ(List<String> list) {
        Object obj;
        String message;
        Object objEmptyList;
        List<SyncMsgPayload> payloads;
        AbstractC380560EpH abstractC380560EpHLIZIZ;
        if (this.LIZ.getConfig().LIZJ == SyncRequestType.Single) {
            try {
                UserCenterNetRepo userCenterNetRepo = UserCenterNetRepo.LIZ;
                UCGetResponse uCGetResponseLIZLLL = UserCenterNetRepo.LIZLLL(list, this.LIZ);
                C379170En2.LIZ(uCGetResponseLIZLLL, new C379160En1(FetchV3Method.METHOD_GET, ((InterfaceC379550Ene) this.LIZLLL.getValue()).getTargetUid()));
                List<AbstractC380560EpH> listLIZIZ = C379400EnP.LIZIZ(uCGetResponseLIZLLL, this.LIZ);
                if (listLIZIZ == null) {
                    listLIZIZ = CollectionsKt__CollectionsKt.emptyList();
                }
                Result.m1866constructorimpl(listLIZIZ);
                return listLIZIZ;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.use.in.log1.que1.sin9", "senreq4ioaf1a", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                return objCreateFailure;
            }
        }
        try {
            UserCenterNetRepo userCenterNetRepo2 = UserCenterNetRepo.LIZ;
            GetRowsV2Response getRowsV2ResponseLJ = UserCenterNetRepo.LJ(list, this.LIZ);
            C379170En2.LIZ(getRowsV2ResponseLJ, new C379160En1("get_v2", ((InterfaceC379550Ene) this.LIZLLL.getValue()).getTargetUid()));
            Result.m1866constructorimpl(getRowsV2ResponseLJ);
            obj = getRowsV2ResponseLJ;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.use.in.log1.que1.sin9", "senreq4ioaf1a", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
            obj = objCreateFailure2;
        }
        if (Result.m1873isSuccessimpl(obj)) {
            boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
            Object obj2 = obj;
            if (zM1872isFailureimpl) {
                obj2 = null;
            }
            GetRowsV2Response getRowsV2Response = (GetRowsV2Response) obj2;
            if (getRowsV2Response != null && (payloads = getRowsV2Response.getPayloads()) != null) {
                objEmptyList = new ArrayList();
                Iterator<T> it = payloads.iterator();
                while (it.hasNext()) {
                    MixRowData rowDatas = ((SyncMsgPayload) it.next()).getRowDatas();
                    if (rowDatas != null) {
                        abstractC380560EpHLIZIZ = C379880EoB.LIZIZ(this.LIZ, rowDatas);
                    } else {
                        abstractC380560EpHLIZIZ = null;
                    }
                    if (abstractC380560EpHLIZIZ != null) {
                        objEmptyList.add(abstractC380560EpHLIZIZ);
                    }
                }
            } else {
                objEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Result.m1866constructorimpl(objEmptyList);
            return objEmptyList;
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl == null || (message = thM1869exceptionOrNullimpl.getMessage()) == null) {
            message = "get net failed";
        }
        Object objCreateFailure3 = ResultKt.createFailure(new RuntimeException(message));
        Result.m1866constructorimpl(objCreateFailure3);
        return objCreateFailure3;
    }

    public static List LIZLLL(List list, List list2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10)), 16));
        for (Object obj : list2) {
            linkedHashMap.put(((AbstractC380560EpH) obj).getPrimaryKey(), obj);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object obj2 = linkedHashMap.get(it.next());
            if (obj2 != null) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.util.List<java.lang.String> r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.usercenter.internal.logic.query.SingleTableQueryTask.LIZIZ(java.util.List, boolean):java.lang.Object");
    }

    public SingleTableQueryTask(UCTable table, boolean z, String taskTogId) {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(taskTogId, "taskTogId");
        this.LIZ = table;
        this.LIZIZ = z;
        this.LIZJ = taskTogId.length() == 0 ? Integer.valueOf(hashCode()) : taskTogId;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 408));
    }
}
