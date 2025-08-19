package com.ss.android.ugc.aweme.im.picker.business.datasource;

import X.C1740710vI2;
import X.C1743730vMu;
import X.C1839710xri;
import X.C1841550xug;
import X.InterfaceC1841700xuv;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class RecentShareGroupDataSource extends NoSupportPageDataSource<IMContact> implements InterfaceC1841700xuv {
    @Override // X.AbstractC1840950xti
    public final IMContact LJI(Object obj) {
        IMContact item = (IMContact) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        return item;
    }

    @Override // X.InterfaceC1841700xuv
    public final void LIZJ(List<? extends IMContact> contact) {
        IMConversation iMConversation;
        String conversationId;
        Intrinsics.checkNotNullParameter(contact, "contact");
        List<String> list = C1743730vMu.LIZ;
        ((ArrayList) list).clear();
        ArrayList arrayList = new ArrayList();
        for (IMContact iMContact : contact) {
            if ((iMContact instanceof IMConversation) && (iMConversation = (IMConversation) iMContact) != null && (conversationId = iMConversation.getConversationId()) != null) {
                arrayList.add(conversationId);
            }
        }
        ((ArrayList) list).addAll(arrayList);
        for (IMContact iMContact2 : contact) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("zyh ttt SharePanelInsertMobHelper RecentShareGroupDataSource contact");
            sb.append(iMContact2);
            IMLog.LIZ(StringBuilderCache.release(sb));
            iMContact2.putExtra("insert_type", "recent_share_group");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource
    public final Object LJIIJJI(Continuation<? super List<? extends IMContact>> continuation) {
        List<String> recentShareGroupsList = PlatformAbility.LIZIZ.getShare().getRecentShareGroupsList();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("source: scene=recent_share_group, origin list=");
        sb.append(recentShareGroupsList);
        C1841550xug.LIZ(StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        for (String str : recentShareGroupsList) {
            ArrayList arrayList2 = new ArrayList();
            IMContact iMContactLIZLLL = C1839710xri.LIZ.LIZLLL(null, 0, ToolUtils.isMainProcess(C1740710vI2.LIZJ()), arrayList2, str);
            if (iMContactLIZLLL != null) {
                arrayList.add(iMContactLIZLLL);
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC1841700xuv
    public final boolean LIZIZ(int i, List curList) {
        Intrinsics.checkNotNullParameter(curList, "curList");
        if (i <= curList.size() && i >= 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    @Override // com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource, X.AbstractC1836530xma
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(int r6, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.im.picker.business.datasource.RecentShareGroupDataSource$getData$1
            if (r0 == 0) goto L54
            r4 = r7
            com.ss.android.ugc.aweme.im.picker.business.datasource.RecentShareGroupDataSource$getData$1 r4 = (com.ss.android.ugc.aweme.im.picker.business.datasource.RecentShareGroupDataSource$getData$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L54
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L3f
            if (r1 != r0) goto L5a
            int r6 = r4.I$0
            java.lang.Object r0 = r4.L$1
            X.0xti r0 = (X.AbstractC1840950xti) r0
            java.lang.Object r2 = r4.L$0
            X.0xti r2 = (X.AbstractC1840950xti) r2
            kotlin.ResultKt.throwOnFailure(r3)
        L2c:
            java.util.Collection r3 = (java.util.Collection) r3
            java.util.List r1 = kotlin.collections.CollectionsKt.toMutableList(r3)
            r0.LJIIIIZZ(r1)
            r0 = 0
            kotlin.Pair r0 = r2.LJIIIZ(r6, r0, r1)
            java.lang.Object r0 = r0.getSecond()
            return r0
        L3f:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r5
            r4.L$1 = r5
            r4.I$0 = r6
            r4.label = r0
            java.lang.Object r3 = r5.LJIIJJI(r4)
            if (r3 != r2) goto L51
            return r2
        L51:
            r2 = r5
            r0 = r5
            goto L2c
        L54:
            com.ss.android.ugc.aweme.im.picker.business.datasource.RecentShareGroupDataSource$getData$1 r4 = new com.ss.android.ugc.aweme.im.picker.business.datasource.RecentShareGroupDataSource$getData$1
            r4.<init>(r5, r7)
            goto L12
        L5a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.business.datasource.RecentShareGroupDataSource.LIZLLL(int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
