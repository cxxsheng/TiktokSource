package com.ss.android.ugc.aweme.im.group.impl.common.picker;

import X.C0LUF;
import X.C0MRR;
import X.C1749600vWN;
import X.C1839270xr0;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes29.dex */
public final class GroupMemberCommonDataSource extends C0MRR<IMMember> {
    public final C1749600vWN LIZ;
    public List<? extends IMMember> LIZIZ;
    public final Map<String, IMMember> LIZJ;
    public final Mutex LIZLLL;

    @Override // X.C0MRR, X.C0LU6
    public final void onRelease() {
        LJIIIIZZ();
    }

    public final void LJIIIIZZ() {
        if (this.LIZLLL.isLocked()) {
            try {
                Mutex.DefaultImpls.unlock$default(this.LIZLLL, null, 1, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.com.pic.GroupMemberCommonDataSource", "relloc2", "java/lang/Exception", ProfileManager.VERSION);
                IMLog2.LIZLLL(IMModuleTag.GROUP_MEMBER, "GroupMemberCommonDataSource releaseLock failed", e);
            }
        }
    }

    public GroupMemberCommonDataSource(C1749600vWN p) {
        Intrinsics.checkNotNullParameter(p, "p");
        this.LIZ = p;
        this.LIZIZ = CollectionsKt__CollectionsKt.emptyList();
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = MutexKt.Mutex(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJII(kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, ? extends com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember>> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonDataSource$getSecUidToMemberMap$1
            if (r0 == 0) goto L2c
            r5 = r7
            com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonDataSource$getSecUidToMemberMap$1 r5 = (com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonDataSource$getSecUidToMemberMap$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L2c
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 0
            r0 = 1
            if (r1 == 0) goto L3a
            if (r1 != r0) goto L32
            java.lang.Object r1 = r5.L$1
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            java.lang.Object r0 = r5.L$0
            com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonDataSource r0 = (com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonDataSource) r0
            kotlin.ResultKt.throwOnFailure(r4)
            goto L4d
        L2c:
            com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonDataSource$getSecUidToMemberMap$1 r5 = new com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonDataSource$getSecUidToMemberMap$1
            r5.<init>(r6, r7)
            goto L12
        L32:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L3a:
            kotlin.ResultKt.throwOnFailure(r4)
            kotlinx.coroutines.sync.Mutex r1 = r6.LIZLLL
            r5.L$0 = r6
            r5.L$1 = r1
            r5.label = r0
            java.lang.Object r0 = r1.lock(r2, r5)
            if (r0 != r3) goto L4c
            return r3
        L4c:
            r0 = r6
        L4d:
            java.util.Map<java.lang.String, com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember> r0 = r0.LIZJ     // Catch: java.lang.Throwable -> L53
            r1.unlock(r2)
            return r0
        L53:
            r0 = move-exception
            r1.unlock(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonDataSource.LJII(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00de  */
    @Override // X.C0MRR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<? extends com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember>>> r9) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonDataSource.LJI(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    @Override // X.C0MRR, X.C0LU6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(java.util.List r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonDataSource$onLoadFinish$1
            if (r0 == 0) goto L5f
            r4 = r7
            com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonDataSource$onLoadFinish$1 r4 = (com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonDataSource$onLoadFinish$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5f
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L4f
            if (r1 != r0) goto L6b
            java.lang.Object r6 = r4.L$1
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r4 = r4.L$0
            com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonDataSource r4 = (com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonDataSource) r4
            kotlin.ResultKt.throwOnFailure(r3)
        L2a:
            r4.LIZIZ = r6
            java.util.Map<java.lang.String, com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember> r0 = r4.LIZJ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            r0.clear()
            java.util.Iterator r3 = r6.iterator()
        L37:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L65
            java.lang.Object r2 = r3.next()
            com.ss.android.ugc.aweme.im.service.model.IMContact r2 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r2
            java.util.Map<java.lang.String, com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember> r1 = r4.LIZJ
            java.lang.String r0 = r2.getSecUid()
            if (r0 == 0) goto L37
            r1.put(r0, r2)
            goto L37
        L4f:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r5
            r4.L$1 = r6
            r4.label = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != r2) goto L5d
            return r2
        L5d:
            r4 = r5
            goto L2a
        L5f:
            com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonDataSource$onLoadFinish$1 r4 = new com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonDataSource$onLoadFinish$1
            r4.<init>(r5, r7)
            goto L12
        L65:
            r4.LJIIIIZZ()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L6b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonDataSource.LIZLLL(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.C0MRR, X.C0LU6
    public final Object LJ(String str, List<? extends IMMember> list, Continuation<? super C0LUF<IMMember>> continuation) {
        List listLJFF = C1839270xr0.LIZIZ.LJFF(str, list, this.LIZ.LIZJ);
        if (!(listLJFF instanceof List)) {
            listLJFF = null;
        }
        if (listLJFF == null) {
            listLJFF = CollectionsKt__CollectionsKt.emptyList();
        }
        return new C0LUF(str, listLJFF, false, 0L);
    }

    @Override // X.C0MRR, X.C0LU6
    public final Object LIZ(int i, String str, long j, Continuation continuation) {
        return LJ(str, this.LIZIZ, continuation);
    }
}
