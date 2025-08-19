package com.ss.android.ugc.aweme.usercenter.internal.net;

import X.C378670EmE;
import X.C379230En8;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCGetResponse;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.GetRowsRequestParam;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.GetRowsV2RequestParam;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.GetRowsV2Response;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.SyncPlanRequestParam;
import com.ss.android.ugc.aweme.usercenter.model.RequestType;
import com.ss.android.ugc.aweme.usercenter.service.IUCBusinessService;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class UserCenterNetRepo {
    public static final UserCenterNetRepo LIZ = new UserCenterNetRepo();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(370));

    public static IUserCenterApi LIZ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IUserCenterApi) value;
    }

    public static String LIZIZ() {
        Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.usercenter.internal.net.UserCenterNetRepo$getRequestTag$provider$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        return (String) second;
    }

    public static Object LIZJ(Map map, Continuation continuation) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C379230En8.LIZ(linkedHashMap);
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_usercenter_service_IUCBusinessService = MonsterSingleTon.com_ss_android_ugc_aweme_usercenter_service_IUCBusinessService(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_usercenter_service_IUCBusinessService, "getServices(...)");
        Iterator it = setCom_ss_android_ugc_aweme_usercenter_service_IUCBusinessService.iterator();
        while (it.hasNext()) {
            ((IUCBusinessService) it.next()).LIZ(RequestType.Plan, linkedHashMap);
        }
        return LIZ().getSyncPlan(LIZIZ(), new SyncPlanRequestParam(map, linkedHashMap), continuation);
    }

    public static UCGetResponse LIZLLL(List ids, UCTable table) {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(ids, "ids");
        GetRowsRequestParam getRowsRequestParam = new GetRowsRequestParam(table.getIdlTableName(), C378670EmE.LJ(table), ids);
        getRowsRequestParam.beforePost(table.getApiTable(), RequestType.Get);
        UCGetResponse uCGetResponseBody = LIZ().getTableRows(LIZIZ(), getRowsRequestParam).execute().body();
        String tableMeta = uCGetResponseBody.getTableMeta();
        if (tableMeta != null && tableMeta.length() != 0) {
            C378670EmE.LJIIIIZZ(table, uCGetResponseBody.getTableMeta(), "get_rows");
        }
        Intrinsics.checkNotNull(uCGetResponseBody);
        return uCGetResponseBody;
    }

    public static GetRowsV2Response LJ(List ids, UCTable table) {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(ids, "ids");
        GetRowsV2RequestParam getRowsV2RequestParam = new GetRowsV2RequestParam(table.getIdlTableName(), C378670EmE.LIZJ(), ids);
        getRowsV2RequestParam.beforePost(table.getApiTable(), RequestType.Get);
        GetRowsV2Response getRowsV2ResponseBody = LIZ().getTableRowsV2(LIZIZ(), getRowsV2RequestParam).execute().body();
        String syncParams = getRowsV2ResponseBody.getSyncParams();
        if (syncParams != null && syncParams.length() != 0) {
            C378670EmE.LJI(getRowsV2ResponseBody.getSyncParams());
        }
        Intrinsics.checkNotNull(getRowsV2ResponseBody);
        return getRowsV2ResponseBody;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(com.ss.android.ugc.aweme.usercenter.internal.model.UCTable r9, java.util.List<com.ss.android.ugc.aweme.usercenter.internal.model.UCRowStruct> r10, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.usercenter.internal.model.api.ReportResponse> r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.usercenter.internal.net.UserCenterNetRepo$report$1
            if (r0 == 0) goto L87
            r6 = r11
            com.ss.android.ugc.aweme.usercenter.internal.net.UserCenterNetRepo$report$1 r6 = (com.ss.android.ugc.aweme.usercenter.internal.net.UserCenterNetRepo$report$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L87
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r5 = r6.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 1
            if (r0 == 0) goto L54
            if (r0 != r4) goto L8d
            java.lang.Object r9 = r6.L$0
            com.ss.android.ugc.aweme.usercenter.internal.model.UCTable r9 = (com.ss.android.ugc.aweme.usercenter.internal.model.UCTable) r9
            kotlin.ResultKt.throwOnFailure(r5)
        L26:
            r3 = r5
            com.ss.android.ugc.aweme.usercenter.internal.model.api.ReportResponse r3 = (com.ss.android.ugc.aweme.usercenter.internal.model.api.ReportResponse) r3
            java.lang.String r0 = r3.getTableMeta()
            if (r0 == 0) goto L3e
            int r0 = r0.length()
            if (r0 == 0) goto L3e
            java.lang.String r1 = r3.getTableMeta()
            java.lang.String r0 = "report"
            X.C378670EmE.LJIIIIZZ(r9, r1, r0)
        L3e:
            com.ss.android.ugc.aweme.usercenter.internal.logic.UCReportManager r2 = com.ss.android.ugc.aweme.usercenter.internal.logic.UCReportManager.LIZ
            com.ss.android.ugc.aweme.usercenter.internal.model.api.UCDataReportTaskModel r0 = r3.getReportTask()
            if (r0 == 0) goto L51
            long r0 = r0.getReportAt()
        L4a:
            r2.getClass()
            com.ss.android.ugc.aweme.usercenter.internal.logic.UCReportManager.LIZLLL(r9, r0)
            return r5
        L51:
            r0 = 0
            goto L4a
        L54:
            kotlin.ResultKt.throwOnFailure(r5)
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            com.ss.android.ugc.aweme.usercenter.service.IUCBusinessService r1 = X.C379000Eml.LIZ(r9)
            if (r1 == 0) goto L67
            com.ss.android.ugc.aweme.usercenter.model.RequestType r0 = com.ss.android.ugc.aweme.usercenter.model.RequestType.Report
            r1.LIZ(r0, r3)
        L67:
            com.ss.android.ugc.aweme.usercenter.internal.model.api.ReportParam r2 = new com.ss.android.ugc.aweme.usercenter.internal.model.api.ReportParam
            java.lang.String r1 = r9.getIdlTableName()
            java.lang.String r0 = X.C378670EmE.LJ(r9)
            r2.<init>(r1, r0, r10, r3)
            com.ss.android.ugc.aweme.usercenter.internal.net.IUserCenterApi r1 = LIZ()
            java.lang.String r0 = LIZIZ()
            r6.L$0 = r9
            r6.label = r4
            java.lang.Object r5 = r1.report(r0, r2, r6)
            if (r5 != r7) goto L26
            return r7
        L87:
            com.ss.android.ugc.aweme.usercenter.internal.net.UserCenterNetRepo$report$1 r6 = new com.ss.android.ugc.aweme.usercenter.internal.net.UserCenterNetRepo$report$1
            r6.<init>(r8, r11)
            goto L12
        L8d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.usercenter.internal.net.UserCenterNetRepo.LJFF(com.ss.android.ugc.aweme.usercenter.internal.model.UCTable, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
