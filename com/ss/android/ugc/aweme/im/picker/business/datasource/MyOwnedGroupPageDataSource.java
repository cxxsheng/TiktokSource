package com.ss.android.ugc.aweme.im.picker.business.datasource;

import X.C1835430xko;
import X.C1838770xqC;
import X.C1839710xri;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class MyOwnedGroupPageDataSource extends SupportPageDataSource<Conversation> {
    public long LJ;
    public boolean LJFF = true;

    @Override // X.AbstractC1840950xti
    public final IMContact LJI(Object obj) {
        Conversation item = (Conversation) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        return C1839710xri.LIZIZ(item, false, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00af  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00a2 -> B:11:0x002d). Please report as a decompilation issue!!! */
    @Override // com.ss.android.ugc.aweme.im.picker.business.datasource.SupportPageDataSource, X.AbstractC1836530xma
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(int r12, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact>> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.ss.android.ugc.aweme.im.picker.business.datasource.MyOwnedGroupPageDataSource$getData$1
            if (r0 == 0) goto Laf
            r5 = r13
            com.ss.android.ugc.aweme.im.picker.business.datasource.MyOwnedGroupPageDataSource$getData$1 r5 = (com.ss.android.ugc.aweme.im.picker.business.datasource.MyOwnedGroupPageDataSource$getData$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Laf
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r9 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r4 = 0
            r3 = 1
            if (r0 == 0) goto La5
            if (r0 != r3) goto Lb7
            int r12 = r5.I$0
            java.lang.Object r2 = r5.L$1
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r1 = r5.L$0
            com.ss.android.ugc.aweme.im.picker.business.datasource.MyOwnedGroupPageDataSource r1 = (com.ss.android.ugc.aweme.im.picker.business.datasource.MyOwnedGroupPageDataSource) r1
            kotlin.ResultKt.throwOnFailure(r9)
        L2d:
            java.util.List r9 = (java.util.List) r9
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r8 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.SHARE_MY_GROUP_PANEL
            java.lang.StringBuilder r7 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "MyOwnGroupPageDataSource getData sourceData: size: "
            r7.append(r0)
            int r0 = r9.size()
            r7.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r7)
            r7 = 0
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r8, r0, r7)
            kotlin.Pair r0 = r1.LJIIIZ(r12, r4, r9)
            java.lang.Object r10 = r0.getSecond()
            java.util.List r10 = (java.util.List) r10
            java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> r0 = r1.LIZ
            r0.addAll(r10)
            r2.addAll(r10)
            java.lang.StringBuilder r9 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "MyOwnGroupPageDataSource getData handleData: size: "
            r9.append(r0)
            int r0 = r10.size()
            r9.append(r0)
            java.lang.String r0 = " loaded: "
            r9.append(r0)
            int r0 = r2.size()
            r9.append(r0)
            java.lang.String r0 = " count: "
            r9.append(r0)
            r9.append(r12)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r9)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r8, r0, r7)
        L86:
            int r0 = r2.size()
            if (r0 >= r12) goto Lb6
            boolean r0 = r1.LJFF
            if (r0 == 0) goto Lb6
            int r0 = r2.size()
            int r0 = r12 - r0
            r5.L$0 = r1
            r5.L$1 = r2
            r5.I$0 = r12
            r5.label = r3
            java.lang.Object r9 = r1.LJIIJJI(r0, r4, r5)
            if (r9 != r6) goto L2d
            return r6
        La5:
            kotlin.ResultKt.throwOnFailure(r9)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1 = r11
            goto L86
        Laf:
            com.ss.android.ugc.aweme.im.picker.business.datasource.MyOwnedGroupPageDataSource$getData$1 r5 = new com.ss.android.ugc.aweme.im.picker.business.datasource.MyOwnedGroupPageDataSource$getData$1
            r5.<init>(r11, r13)
            goto L12
        Lb6:
            return r2
        Lb7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.business.datasource.MyOwnedGroupPageDataSource.LIZLLL(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.im.picker.business.datasource.SupportPageDataSource
    public final Object LJIIJJI(int i, int i2, Continuation<? super List<? extends Conversation>> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        if (!this.LJFF) {
            List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            Result.m1866constructorimpl(listEmptyList);
            safeContinuation.resumeWith(listEmptyList);
        }
        C1835430xko c1835430xko = C1838770xqC.LIZ;
        C1838770xqC.LIZIZ(this.LJ, i, new Function4<List<Conversation>, Long, Boolean, IMError, Unit>() { // from class: com.ss.android.ugc.aweme.im.picker.business.datasource.MyOwnedGroupPageDataSource$getOriginPageList$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(List<Conversation> list, Long l, Boolean bool, IMError iMError) {
                List<Conversation> listEmptyList2;
                Integer numValueOf;
                List<Conversation> list2 = list;
                long jLongValue = l.longValue();
                boolean zBooleanValue = bool.booleanValue();
                IMError iMError2 = iMError;
                if (iMError2 == null) {
                    MyOwnedGroupPageDataSource myOwnedGroupPageDataSource = this.this$0;
                    myOwnedGroupPageDataSource.LJ = jLongValue;
                    myOwnedGroupPageDataSource.LJFF = zBooleanValue;
                    Continuation<List<? extends Conversation>> continuation2 = safeContinuation;
                    if (list2 == null) {
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    } else {
                        listEmptyList2 = list2;
                    }
                    Result.m1866constructorimpl(listEmptyList2);
                    continuation2.resumeWith(listEmptyList2);
                    IMModuleTag iMModuleTag = IMModuleTag.SHARE_MY_GROUP_PANEL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("MyOwnGroupPageDataSource getOriginPageList success cursor: ");
                    sb.append(this.this$0.LJ);
                    sb.append(" hasMore: ");
                    sb.append(zBooleanValue);
                    sb.append(" result: ");
                    if (list2 != null) {
                        numValueOf = Integer.valueOf(list2.size());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                } else {
                    this.this$0.LJFF = false;
                    Continuation<List<? extends Conversation>> continuation3 = safeContinuation;
                    List listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
                    Result.m1866constructorimpl(listEmptyList3);
                    continuation3.resumeWith(listEmptyList3);
                    IMModuleTag iMModuleTag2 = IMModuleTag.SHARE_MY_GROUP_PANEL;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MyOwnGroupPageDataSource getOriginPageList error cursor: ");
                    sb2.append(this.this$0.LJ);
                    sb2.append(' ');
                    sb2.append(iMError2);
                    IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
                }
                return Unit.INSTANCE;
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
