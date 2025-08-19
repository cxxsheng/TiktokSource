package kotlin.jvm.internal;

import X.C1720600ulb;
import X.C1723990ur4;
import X.C1731270v2o;
import X.C1750190vXK;
import X.C1750440vXj;
import android.os.SystemClock;
import com.bd.im.model.group.dispatch.GroupLinkInfo;
import com.bd.im.model.group.groupchains.GroupChainsRangeResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.business.group.groupchains.data.GroupChainsDataFetcher;
import com.ss.android.ugc.aweme.im.business.group.groupchains.data.GroupChainsDataRepository;
import com.ss.android.ugc.aweme.im.sdk.model.InfoOtherSceneResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class ALambdaS26S1100100_34 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS26S1100100_34 aLambdaS26S1100100_34, Object obj) {
        String strValueOf;
        String errorMsg;
        Throwable th = (Throwable) obj;
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_CHAINS;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realRequestRangeGroupChains fail convId:");
        sb.append(((GroupChainsDataFetcher) aLambdaS26S1100100_34.l1).LIZ);
        sb.append(' ');
        sb.append(th.getMessage());
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        GroupChainsDataFetcher groupChainsDataFetcher = (GroupChainsDataFetcher) aLambdaS26S1100100_34.l1;
        Intrinsics.checkNotNull(th);
        groupChainsDataFetcher.getClass();
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            strValueOf = String.valueOf(apiServerException.getErrorCode());
            errorMsg = apiServerException.getErrorMsg();
        } else {
            strValueOf = null;
            errorMsg = null;
        }
        Pair pair = TuplesKt.to(strValueOf, errorMsg);
        C1723990ur4.LIZ(((GroupChainsDataFetcher) aLambdaS26S1100100_34.l1).LIZ, "range", aLambdaS26S1100100_34.s0, null, SystemClock.elapsedRealtime() - aLambdaS26S1100100_34.j2, false, (String) pair.getFirst(), (String) pair.getSecond());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS26S1100100_34 aLambdaS26S1100100_34, Object obj) {
        boolean z;
        InfoOtherSceneResponse infoOtherSceneResponse = (InfoOtherSceneResponse) obj;
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_LINK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchGroupLinkData ");
        sb.append(infoOtherSceneResponse);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (infoOtherSceneResponse.status_code == 0) {
            GroupLinkInfo groupLinkInfoLJJLIIIJLJLI = infoOtherSceneResponse.LJJLIIIJLJLI();
            if (groupLinkInfoLJJLIIIJLJLI != null) {
                C1750440vXj c1750440vXj = (C1750440vXj) aLambdaS26S1100100_34.l1;
                IMKevaConfig.Companion.getClass();
                C1750190vXK.LIZ().setImGroupLinkInfo(c1750440vXj.LIZ, groupLinkInfoLJJLIIIJLJLI);
            }
        } else {
            IMLog2.LIZJ(IMModuleTag.ERROR, "fetchGroupLinkData error");
        }
        Function1<? super GroupLinkInfo, Unit> function1 = ((C1750440vXj) aLambdaS26S1100100_34.l1).LIZIZ;
        if (function1 != null) {
            function1.invoke(infoOtherSceneResponse.LJJLIIIJLJLI());
        }
        C1720600ulb c1720600ulb = C1720600ulb.LIZIZ;
        String str = aLambdaS26S1100100_34.s0;
        String str2 = ((C1750440vXj) aLambdaS26S1100100_34.l1).LIZ;
        int i = infoOtherSceneResponse.status_code;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        Integer numValueOf = Integer.valueOf(i);
        String str3 = infoOtherSceneResponse.status_msg;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS26S1100100_34.j2;
        c1720600ulb.getClass();
        C1720600ulb.LIZIZ(str, str2, jCurrentTimeMillis, z, numValueOf, str3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS26S1100100_34 r10, java.lang.Object r11) {
        /*
            java.lang.Throwable r11 = (java.lang.Throwable) r11
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            r9 = 0
            if (r0 == 0) goto L6c
            r1 = r11
            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r1 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r1
            r0 = r11
            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r0 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r0
            if (r0 == 0) goto L6d
            java.lang.Object r4 = r0.getRawResponse()
        L13:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r3 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.ERROR
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "fetchGroupLinkData error "
            r2.append(r0)
            java.lang.String r0 = r11.getMessage()
            r2.append(r0)
            java.lang.String r0 = ", rsp: "
            r2.append(r0)
            r2.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r3, r0)
            java.lang.Object r0 = r10.l1
            X.0vXj r0 = (X.C1750440vXj) r0
            kotlin.jvm.functions.Function1<? super com.bd.im.model.group.dispatch.GroupLinkInfo, kotlin.Unit> r0 = r0.LIZIZ
            if (r0 == 0) goto L3f
            r0.invoke(r9)
        L3f:
            X.0ulb r2 = X.C1720600ulb.LIZIZ
            java.lang.String r3 = r10.s0
            java.lang.Object r0 = r10.l1
            X.0vXj r0 = (X.C1750440vXj) r0
            java.lang.String r4 = r0.LIZ
            r7 = 0
            if (r1 == 0) goto L6a
            int r0 = r1.getErrorCode()
        L50:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
            if (r1 == 0) goto L5a
            java.lang.String r9 = r1.getErrorMsg()
        L5a:
            long r5 = java.lang.System.currentTimeMillis()
            long r0 = r10.j2
            long r5 = r5 - r0
            r2.getClass()
            X.C1720600ulb.LIZIZ(r3, r4, r5, r7, r8, r9)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L6a:
            r0 = -1
            goto L50
        L6c:
            r1 = r9
        L6d:
            r4 = r9
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS26S1100100_34.invoke$3(kotlin.jvm.internal.ALambdaS26S1100100_34, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS26S1100100_34 aLambdaS26S1100100_34, Object obj) {
        List<C1731270v2o> groupChainsList;
        Integer numValueOf;
        ArrayList arrayList;
        GroupChainsRangeResponse groupChainsRangeResponse = (GroupChainsRangeResponse) obj;
        if (groupChainsRangeResponse != null) {
            groupChainsList = groupChainsRangeResponse.LJJLIIIJLJLI();
        } else {
            groupChainsList = null;
        }
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_CHAINS;
        StringBuilder sb = new StringBuilder("realRequestRangeGroupChains success convId:");
        sb.append(((GroupChainsDataFetcher) aLambdaS26S1100100_34.l1).LIZ);
        sb.append(" size: ");
        if (groupChainsList != null) {
            numValueOf = Integer.valueOf(groupChainsList.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" chainsIds: ");
        if (groupChainsList != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(groupChainsList, 10));
            Iterator<T> it = groupChainsList.iterator();
            while (it.hasNext()) {
                arrayList.add(((C1731270v2o) it.next()).LIZIZ());
            }
        } else {
            arrayList = null;
        }
        sb.append(arrayList);
        sb.append('}');
        IMLog2.LJIIJ(iMModuleTag, sb.toString(), null);
        C1723990ur4.LIZ(((GroupChainsDataFetcher) aLambdaS26S1100100_34.l1).LIZ, "range", aLambdaS26S1100100_34.s0, null, SystemClock.elapsedRealtime() - aLambdaS26S1100100_34.j2, true, null, null);
        if (groupChainsList != null && !groupChainsList.isEmpty()) {
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().saveGroupChainsVersion(((GroupChainsDataFetcher) aLambdaS26S1100100_34.l1).LIZ, ((C1731270v2o) CollectionsKt___CollectionsKt.first((List) groupChainsList)).LIZLLL());
            Lazy lazy = GroupChainsDataRepository.LIZ;
            String convId = ((GroupChainsDataFetcher) aLambdaS26S1100100_34.l1).LIZ;
            Intrinsics.checkNotNullParameter(convId, "convId");
            Intrinsics.checkNotNullParameter(groupChainsList, "groupChainsList");
            Iterator<T> it2 = groupChainsList.iterator();
            while (it2.hasNext()) {
                GroupChainsDataRepository.LIZIZ(convId, (C1731270v2o) it2.next(), "rangeRequest");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S1100100_34(C1750440vXj c1750440vXj, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1750440vXj;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S1100100_34(GroupChainsDataFetcher groupChainsDataFetcher, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = groupChainsDataFetcher;
        this.s0 = str;
        this.j2 = j;
    }
}
