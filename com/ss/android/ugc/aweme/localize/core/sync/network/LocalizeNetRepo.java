package com.ss.android.ugc.aweme.localize.core.sync.network;

import X.C376790EjC;
import X.C377140Ejl;
import X.C377160Ejn;
import X.C377200Ejr;
import X.C377240Ejv;
import X.C377310Ek2;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import com.ss.android.ugc.aweme.localize.model.LocalizeNetRequestType;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LocalizeNetRepo {
    public static final LocalizeNetRepo LIZ = new LocalizeNetRepo();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(277));

    public static String LIZ() {
        Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo$getRequestTag$provider$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        return (String) second;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0Ejr, X.0Ejt] */
    public static C377240Ejv LIZJ(final String table, final List ids) {
        String str;
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(ids, "ids");
        final String strLIZJ = C376790EjC.LIZJ(table);
        ?? r2 = new C377200Ejr(table, strLIZJ, ids) { // from class: X.0Ejt

            @SerializedName("table_name")
            public final String LIZLLL;

            @SerializedName("table_meta")
            public final String LJ;

            @SerializedName("ids")
            public final List<String> LJFF;

            public final Map<String, Object> LJ() {
                Map<String, Object> mutableMap = MapsKt__MapsKt.toMutableMap(LIZLLL());
                mutableMap.put("table_name", this.LIZLLL);
                mutableMap.put("table_meta", this.LJ);
                mutableMap.put("ids", this.LJFF);
                return mutableMap;
            }

            {
                this.LIZLLL = table;
                this.LJ = strLIZJ;
                this.LJFF = ids;
            }
        };
        r2.LIZIZ(table, LocalizeNetRequestType.Get);
        C377310Ek2 c377310Ek2LJFF = OutAbilityKt.LIZ().LJFF(r2.LJ());
        if (c377310Ek2LJFF.LIZIZ == null) {
            String str2 = (String) c377310Ek2LJFF.LIZ;
            if (str2 == null) {
                str = "";
            } else {
                str = str2;
            }
            C377140Ejl c377140Ejl = (C377140Ejl) C377160Ejn.LIZ(str, C377140Ejl.class);
            c377140Ejl.checkError();
            if (str2 == null) {
                str2 = "";
            }
            return new C377240Ejv(c377140Ejl, (JsonObject) C377160Ejn.LIZ(str2, JsonObject.class));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("http failed, ");
        sb.append(c377310Ek2LJFF.LIZIZ);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007e  */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.08D8] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(final java.util.Map<java.lang.String, java.lang.String> r8, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.localize.data.network.model.LocalizeSyncPlanResponse> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo$getSyncPlan$1
            if (r0 == 0) goto L7e
            r4 = r9
            com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo$getSyncPlan$1 r4 = (com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo$getSyncPlan$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7e
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r3 = 1
            if (r0 == 0) goto L28
            if (r0 != r3) goto L84
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            X.0Eii r1 = (X.C376490Eii) r1
            r1.checkError()
            return r1
        L28:
            kotlin.ResultKt.throwOnFailure(r1)
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            X.0Ejm r0 = com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt.LIZ()
            com.ss.android.ugc.aweme.localize.model.LocalizeNetRequestType r1 = com.ss.android.ugc.aweme.localize.model.LocalizeNetRequestType.Plan
            r0.LIZLLL(r1, r6)
            X.0Ejm r0 = com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt.LIZ()
            r0.LJIIJJI()
            X.0EmB r0 = X.C378640EmB.LIZ
            r0.LIZLLL(r1, r6)
            java.util.List r0 = com.ss.android.ugc.aweme.localize.core.access.TableConfigHelper.LIZIZ()
            java.util.Iterator r2 = r0.iterator()
        L4d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L5f
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService r1 = (com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService) r1
            com.ss.android.ugc.aweme.localize.model.LocalizeNetRequestType r0 = com.ss.android.ugc.aweme.localize.model.LocalizeNetRequestType.Plan
            r1.LIZLLL(r0, r6)
            goto L4d
        L5f:
            X.08D8 r2 = new X.08D8
            r2.<init>(r8, r6)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo.LIZIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.localize.data.network.ILocalizeNetApi r1 = (com.ss.android.ugc.aweme.localize.data.network.ILocalizeNetApi) r1
            java.lang.String r0 = LIZ()
            r4.label = r3
            java.lang.Object r1 = r1.getSyncPlan(r0, r2, r4)
            if (r1 != r5) goto L22
            return r5
        L7e:
            com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo$getSyncPlan$1 r4 = new com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo$getSyncPlan$1
            r4.<init>(r7, r9)
            goto L12
        L84:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo.LIZIZ(java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(java.lang.String r6, X.C377190Ejq r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo$sync$1
            if (r0 == 0) goto L4a
            r4 = r8
            com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo$sync$1 r4 = (com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo$sync$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4a
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L28
            if (r0 != r2) goto L50
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            X.0Eii r1 = (X.C376490Eii) r1
            r1.checkError()
            return r1
        L28:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.localize.model.LocalizeNetRequestType r0 = com.ss.android.ugc.aweme.localize.model.LocalizeNetRequestType.Sync
            r7.LIZIZ(r6, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo.LIZIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.localize.data.network.ILocalizeNetApi r1 = (com.ss.android.ugc.aweme.localize.data.network.ILocalizeNetApi) r1
            java.lang.String r0 = LIZ()
            r4.label = r2
            java.lang.Object r1 = r1.sync(r0, r7, r4)
            if (r1 != r3) goto L22
            return r3
        L4a:
            com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo$sync$1 r4 = new com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo$sync$1
            r4.<init>(r5, r8)
            goto L12
        L50:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo.LJ(java.lang.String, X.0Ejq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(java.lang.String r9, java.util.List<com.google.gson.JsonObject> r10, kotlin.coroutines.Continuation<? super X.C376860EjJ> r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo$report$1
            if (r0 == 0) goto L8c
            r6 = r11
            com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo$report$1 r6 = (com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo$report$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L8c
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r7 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 1
            if (r0 == 0) goto L54
            if (r0 != r4) goto L92
            java.lang.Object r9 = r6.L$0
            java.lang.String r9 = (java.lang.String) r9
            kotlin.ResultKt.throwOnFailure(r7)
        L26:
            r3 = r7
            X.0EjJ r3 = (X.C376860EjJ) r3
            java.lang.String r0 = r3.getTableMeta()
            if (r0 == 0) goto L3e
            int r0 = r0.length()
            if (r0 == 0) goto L3e
            java.lang.String r1 = r3.getTableMeta()
            java.lang.String r0 = "report"
            X.C376790EjC.LJII(r9, r1, r0)
        L3e:
            com.ss.android.ugc.aweme.localize.core.datacheck.report.LocalizeDataReportManager r2 = com.ss.android.ugc.aweme.localize.core.datacheck.report.LocalizeDataReportManager.LIZ
            X.0Eig r0 = r3.LIZ()
            if (r0 == 0) goto L51
            long r0 = r0.LIZ()
        L4a:
            r2.getClass()
            com.ss.android.ugc.aweme.localize.core.datacheck.report.LocalizeDataReportManager.LIZJ(r0, r9)
            return r7
        L51:
            r0 = 0
            goto L4a
        L54:
            kotlin.ResultKt.throwOnFailure(r7)
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService r1 = com.ss.android.ugc.aweme.localize.core.access.TableConfigHelper.LIZ(r9)
            if (r1 == 0) goto L67
            com.ss.android.ugc.aweme.localize.model.LocalizeNetRequestType r0 = com.ss.android.ugc.aweme.localize.model.LocalizeNetRequestType.Report
            r1.LIZLLL(r0, r3)
        L67:
            X.0Eju r2 = new X.0Eju
            java.lang.String r0 = X.C376790EjC.LIZJ(r9)
            r2.<init>(r9, r0, r10, r3)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo.LIZIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.localize.data.network.ILocalizeNetApi r1 = (com.ss.android.ugc.aweme.localize.data.network.ILocalizeNetApi) r1
            java.lang.String r0 = LIZ()
            r6.L$0 = r9
            r6.label = r4
            java.lang.Object r7 = r1.report(r0, r2, r6)
            if (r7 != r5) goto L26
            return r5
        L8c:
            com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo$report$1 r6 = new com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo$report$1
            r6.<init>(r8, r11)
            goto L12
        L92:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo.LIZLLL(java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
