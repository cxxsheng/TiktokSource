package com.ss.android.ugc.aweme.im.picker.business.datasource;

import X.C1723450uqC;
import X.C1839710xri;
import X.InterfaceC1710080uUd;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.extension.UnitExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ConversationPageDataSource extends SupportPageDataSource<Conversation> {
    public boolean LJI;
    public long LJ = Long.MAX_VALUE;
    public boolean LJFF = true;
    public final Set<Long> LJII = new LinkedHashSet();
    public final List<Conversation> LJIIIIZZ = new ArrayList();
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 396));

    @Override // X.AbstractC1836530xma
    public final void LJ() {
        if (!this.LJI) {
            return;
        }
        InterfaceC1710080uUd interfaceC1710080uUd = (InterfaceC1710080uUd) ((Reference) this.LJIIIZ.getValue()).get();
        if (interfaceC1710080uUd != null) {
            C1723450uqC.LIZ().LJJI(interfaceC1710080uUd);
        }
        IMLog2.LJIIJ(IMModuleTag.SHARE, "ConversationPageDataSource: remove observer", null);
    }

    @Override // X.AbstractC1840950xti
    public final IMContact LJI(Object obj) {
        Conversation item = (Conversation) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.isSingleChat()) {
            return ConversationExtKt.LJIILIIL(item, "ConversationPageDataSource");
        }
        C1839710xri.LIZ.getClass();
        return C1839710xri.LIZIZ(item, false, false);
    }

    public final void LJIIL(boolean z) {
        if (this.LJI) {
            if (!z) {
                IMLog2.LJIIJ(IMModuleTag.SHARE, "ConversationPageDataSource: remove observer", null);
                InterfaceC1710080uUd interfaceC1710080uUd = (InterfaceC1710080uUd) ((Reference) this.LJIIIZ.getValue()).get();
                if (interfaceC1710080uUd != null) {
                    C1723450uqC.LIZ().LJJI(interfaceC1710080uUd);
                    return;
                }
                return;
            }
            return;
        }
        if (!z) {
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.SHARE, "ConversationPageDataSource: add observer", null);
        InterfaceC1710080uUd interfaceC1710080uUd2 = (InterfaceC1710080uUd) ((Reference) this.LJIIIZ.getValue()).get();
        if (interfaceC1710080uUd2 != null) {
            C1723450uqC.LIZ().LIZ(interfaceC1710080uUd2);
        }
        this.LJI = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005d -> B:11:0x002d). Please report as a decompilation issue!!! */
    @Override // com.ss.android.ugc.aweme.im.picker.business.datasource.SupportPageDataSource, X.AbstractC1836530xma
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(int r9, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact>> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.im.picker.business.datasource.ConversationPageDataSource$getData$1
            if (r0 == 0) goto L6a
            r6 = r10
            com.ss.android.ugc.aweme.im.picker.business.datasource.ConversationPageDataSource$getData$1 r6 = (com.ss.android.ugc.aweme.im.picker.business.datasource.ConversationPageDataSource$getData$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6a
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r5 = 0
            r4 = 1
            if (r0 == 0) goto L60
            if (r0 != r4) goto L71
            int r9 = r6.I$0
            java.lang.Object r3 = r6.L$1
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r2 = r6.L$0
            com.ss.android.ugc.aweme.im.picker.business.datasource.ConversationPageDataSource r2 = (com.ss.android.ugc.aweme.im.picker.business.datasource.ConversationPageDataSource) r2
            kotlin.ResultKt.throwOnFailure(r1)
        L2d:
            java.util.List r1 = (java.util.List) r1
            kotlin.Pair r0 = r2.LJIIIZ(r9, r5, r1)
            java.lang.Object r1 = r0.getSecond()
            java.util.List r1 = (java.util.List) r1
            java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> r0 = r2.LIZ
            r0.addAll(r1)
            r3.addAll(r1)
        L41:
            int r0 = r3.size()
            if (r0 >= r9) goto L70
            boolean r0 = r2.LJFF
            if (r0 == 0) goto L70
            int r0 = r3.size()
            int r0 = r9 - r0
            r6.L$0 = r2
            r6.L$1 = r3
            r6.I$0 = r9
            r6.label = r4
            java.lang.Object r1 = r2.LJIIJJI(r0, r5, r6)
            if (r1 != r7) goto L2d
            return r7
        L60:
            kotlin.ResultKt.throwOnFailure(r1)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2 = r8
            goto L41
        L6a:
            com.ss.android.ugc.aweme.im.picker.business.datasource.ConversationPageDataSource$getData$1 r6 = new com.ss.android.ugc.aweme.im.picker.business.datasource.ConversationPageDataSource$getData$1
            r6.<init>(r8, r10)
            goto L12
        L70:
            return r3
        L71:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.business.datasource.ConversationPageDataSource.LIZLLL(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LJIILIIL(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        if (updateConversationInfo != null && conversation != null && !UnitExtensionKt.LIZ(Boolean.valueOf(updateConversationInfo.isBatchConversations())) && !CollectionsKt___CollectionsKt.contains(this.LJII, Long.valueOf(conversation.getConversationShortId())) && UnitExtensionKt.LIZ(Boolean.valueOf(updateConversationInfo.LIZ()))) {
            IMModuleTag iMModuleTag = IMModuleTag.SHARE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ConversationPageDataSource: observe: ");
            sb.append(Long.valueOf(conversation.getConversationShortId()));
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            ((ArrayList) this.LJIIIIZZ).add(conversation);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0094  */
    @Override // com.ss.android.ugc.aweme.im.picker.business.datasource.SupportPageDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJJI(int r12, int r13, kotlin.coroutines.Continuation<? super java.util.List<? extends com.bytedance.im.core.model.Conversation>> r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.im.picker.business.datasource.ConversationPageDataSource$getOriginPageList$1
            if (r0 == 0) goto L94
            r2 = r14
            com.ss.android.ugc.aweme.im.picker.business.datasource.ConversationPageDataSource$getOriginPageList$1 r2 = (com.ss.android.ugc.aweme.im.picker.business.datasource.ConversationPageDataSource$getOriginPageList$1) r2
            int r3 = r2.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r3 & r1
            if (r0 == 0) goto L94
            int r3 = r3 - r1
            r2.label = r3
        L12:
            java.lang.Object r5 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r2.label
            r1 = 1
            if (r0 == 0) goto L57
            if (r0 != r1) goto L9f
            java.lang.Object r0 = r2.L$0
            com.ss.android.ugc.aweme.im.picker.business.datasource.ConversationPageDataSource r0 = (com.ss.android.ugc.aweme.im.picker.business.datasource.ConversationPageDataSource) r0
            kotlin.ResultKt.throwOnFailure(r5)
        L26:
            java.util.List r5 = (java.util.List) r5
            if (r5 != 0) goto L2e
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
        L2e:
            java.util.Set<java.lang.Long> r4 = r0.LJII
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r5, r0)
            r3.<init>(r0)
            java.util.Iterator r2 = r5.iterator()
        L3f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L9b
            java.lang.Object r0 = r2.next()
            com.bytedance.im.core.model.Conversation r0 = (com.bytedance.im.core.model.Conversation) r0
            long r0 = r0.getConversationShortId()
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)
            r3.add(r0)
            goto L3f
        L57:
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r0 = r11.LJFF
            if (r0 != 0) goto L63
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        L63:
            r2.L$0 = r11
            r2.label = r1
            kotlin.coroutines.SafeContinuation r1 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r2)
            r1.<init>(r0)
            X.14qf r4 = X.C1723450uqC.LIZ()
            r9 = 0
            int[] r5 = new int[r9]
            long r6 = r11.LJ
            X.0Kn1 r10 = new X.0Kn1
            r10.<init>()
            r8 = r12
            r4.LJIIL(r5, r6, r8, r9, r10)
            java.lang.Object r5 = r1.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r5 != r0) goto L8f
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r2)
        L8f:
            if (r5 != r3) goto L92
            return r3
        L92:
            r0 = r11
            goto L26
        L94:
            com.ss.android.ugc.aweme.im.picker.business.datasource.ConversationPageDataSource$getOriginPageList$1 r2 = new com.ss.android.ugc.aweme.im.picker.business.datasource.ConversationPageDataSource$getOriginPageList$1
            r2.<init>(r11, r14)
            goto L12
        L9b:
            r4.addAll(r3)
            return r5
        L9f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.business.datasource.ConversationPageDataSource.LJIIJJI(int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
