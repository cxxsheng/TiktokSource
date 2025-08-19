package com.ss.android.ugc.aweme.im.picker.business.datasource;

import X.C0FQE;
import X.C0MCD;
import X.C1723450uqC;
import X.C1748690vUu;
import X.C1835430xko;
import X.C1838770xqC;
import X.C1839710xri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class NonPublicGroupPageDataSource extends SupportPageDataSource<Conversation> {
    public long LJ = Long.MAX_VALUE;
    public boolean LJFF = true;

    @Override // X.AbstractC1840950xti
    public final IMContact LJI(Object obj) {
        Conversation item = (Conversation) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        return C1839710xri.LIZIZ(item, false, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0061 -> B:11:0x002d). Please report as a decompilation issue!!! */
    @Override // com.ss.android.ugc.aweme.im.picker.business.datasource.SupportPageDataSource, X.AbstractC1836530xma
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(int r9, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact>> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.im.picker.business.datasource.NonPublicGroupPageDataSource$getData$1
            if (r0 == 0) goto L6e
            r6 = r10
            com.ss.android.ugc.aweme.im.picker.business.datasource.NonPublicGroupPageDataSource$getData$1 r6 = (com.ss.android.ugc.aweme.im.picker.business.datasource.NonPublicGroupPageDataSource$getData$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6e
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r5 = 0
            r4 = 1
            if (r0 == 0) goto L64
            if (r0 != r4) goto L75
            int r9 = r6.I$0
            java.lang.Object r3 = r6.L$1
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r2 = r6.L$0
            com.ss.android.ugc.aweme.im.picker.business.datasource.NonPublicGroupPageDataSource r2 = (com.ss.android.ugc.aweme.im.picker.business.datasource.NonPublicGroupPageDataSource) r2
            kotlin.ResultKt.throwOnFailure(r1)
        L2d:
            java.util.List r1 = (java.util.List) r1
            int r0 = r1.size()
            kotlin.Pair r0 = r2.LJIIIZ(r0, r5, r1)
            java.lang.Object r1 = r0.getSecond()
            java.util.List r1 = (java.util.List) r1
            java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> r0 = r2.LIZ
            r0.addAll(r1)
            r3.addAll(r1)
        L45:
            int r0 = r3.size()
            if (r0 >= r9) goto L74
            boolean r0 = r2.LJFF
            if (r0 == 0) goto L74
            int r0 = r3.size()
            int r0 = r9 - r0
            r6.L$0 = r2
            r6.L$1 = r3
            r6.I$0 = r9
            r6.label = r4
            java.lang.Object r1 = r2.LJIIJJI(r0, r5, r6)
            if (r1 != r7) goto L2d
            return r7
        L64:
            kotlin.ResultKt.throwOnFailure(r1)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2 = r8
            goto L45
        L6e:
            com.ss.android.ugc.aweme.im.picker.business.datasource.NonPublicGroupPageDataSource$getData$1 r6 = new com.ss.android.ugc.aweme.im.picker.business.datasource.NonPublicGroupPageDataSource$getData$1
            r6.<init>(r8, r10)
            goto L12
        L74:
            return r3
        L75:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.business.datasource.NonPublicGroupPageDataSource.LIZLLL(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.im.picker.business.datasource.SupportPageDataSource
    public final Object LJIIJJI(int i, int i2, Continuation<? super List<? extends Conversation>> continuation) {
        int size;
        long sortOrder;
        boolean z;
        Conversation conversation;
        if (!this.LJFF) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List list = null;
        try {
            C1835430xko c1835430xko = C1838770xqC.LIZ;
            boolean z2 = true;
            List listLJIILLIIL = C1723450uqC.LIZ().LJIILLIIL(this.LJ, Long.parseLong(C0FQE.LIZ()), 1, i);
            if (listLJIILLIIL != null) {
                size = listLJIILLIIL.size();
            } else {
                size = 0;
            }
            if (size > 0 && listLJIILLIIL != null && (conversation = (Conversation) listLJIILLIIL.get(size - 1)) != null) {
                sortOrder = conversation.getSortOrder();
            } else {
                sortOrder = 0;
            }
            if (size == i && sortOrder > 0) {
                z = true;
            } else {
                z = false;
            }
            C0MCD c0mcd = new C0MCD(listLJIILLIIL, sortOrder, z, null);
            this.LJ = sortOrder;
            if (!this.LJFF || !C1748690vUu.LIZIZ(listLJIILLIIL)) {
                z2 = false;
            }
            this.LJFF = z2;
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_CHAT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NonPublicGroupPageDataSource");
            sb.append(": getConversation ");
            sb.append(c0mcd);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            list = listLJIILLIIL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.pic.bu.dat3.non5", "gcon3", "java/lang/Exception", ProfileManager.VERSION);
            IMModuleTag iMModuleTag2 = IMModuleTag.ERROR;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("NonPublicGroupPageDataSource");
            sb2.append(" getConversation ");
            sb2.append(e);
            IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
            this.LJFF = false;
        }
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }
}
