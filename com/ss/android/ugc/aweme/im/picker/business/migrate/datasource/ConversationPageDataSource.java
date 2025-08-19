package com.ss.android.ugc.aweme.im.picker.business.migrate.datasource;

import X.C0LU6;
import X.C0LUF;
import X.C0MQB;
import X.C1723450uqC;
import X.C1836520xmZ;
import X.C20433414qf;
import X.InterfaceC20414914ng;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.extension.UnitExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ConversationPageDataSource implements C0LU6<IMContact> {
    public final Set<Long> LIZ = new LinkedHashSet();
    public final List<Conversation> LIZIZ = new ArrayList();
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 400));

    @Override // X.C0LU6
    public final Unit LIZIZ() {
        return Unit.INSTANCE;
    }

    @Override // X.C0LU6
    public final Unit LIZJ() {
        return Unit.INSTANCE;
    }

    @Override // X.C0LU6
    public final void onInit() {
        C1723450uqC.LIZ().LIZ((C1836520xmZ) this.LIZJ.getValue());
    }

    @Override // X.C0LU6
    public final void onRelease() {
        C1723450uqC.LIZ().LJJI((C1836520xmZ) this.LIZJ.getValue());
    }

    @Override // X.C0LU6
    public final Object LIZLLL(List list, Continuation continuation) {
        return Unit.INSTANCE;
    }

    public final void LJI(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        if (updateConversationInfo != null && conversation != null && !UnitExtensionKt.LIZ(Boolean.valueOf(updateConversationInfo.isBatchConversations())) && !this.LIZ.contains(Long.valueOf(conversation.getConversationShortId())) && UnitExtensionKt.LIZ(Boolean.valueOf(updateConversationInfo.LIZ()))) {
            IMModuleTag iMModuleTag = IMModuleTag.SHARE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ConversationPageDataSource: observe: ");
            sb.append(conversation.getConversationShortId());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            ((ArrayList) this.LIZIZ).add(conversation);
        }
    }

    @Override // X.C0LU6
    public final Object LJ(String str, List<? extends IMContact> list, Continuation<? super C0LUF<IMContact>> continuation) throws Exception {
        C0MQB.LIZIZ();
        throw null;
    }

    @Override // X.C0LU6
    public final Object LJFF(int i, long j, Continuation continuation) {
        long j2 = j;
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        int[] iArr = new int[0];
        if (j2 == 0) {
            j2 = Long.MAX_VALUE;
        }
        c20433414qfLIZ.LJIIL(iArr, j2, i, false, new InterfaceC20414914ng() { // from class: X.0xmX
            @Override // X.InterfaceC20414914ng
            public final void LIZ(List list, boolean z, long j3) {
                IMContact iMContactLIZIZ;
                ArrayList arrayList = new ArrayList();
                if (!((ArrayList) this.LIZ.LIZIZ).isEmpty()) {
                    arrayList.addAll(this.LIZ.LIZIZ);
                    ((ArrayList) this.LIZ.LIZIZ).clear();
                }
                Intrinsics.checkNotNull(list);
                arrayList.addAll(list);
                Set<Long> set = this.LIZ.LIZ;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Long.valueOf(((Conversation) it.next()).getConversationShortId()));
                }
                set.addAll(arrayList2);
                Continuation<C0LUA<IMContact>> continuation2 = safeContinuation;
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Conversation conversation = (Conversation) it2.next();
                    if (conversation.isSingleChat()) {
                        iMContactLIZIZ = ConversationExtKt.LJIILIIL(conversation, "ConversationPageDataSource");
                    } else {
                        C1839710xri.LIZ.getClass();
                        iMContactLIZIZ = C1839710xri.LIZIZ(conversation, false, false);
                    }
                    if (iMContactLIZIZ != null) {
                        arrayList3.add(iMContactLIZIZ);
                    }
                }
                C0LUA c0lua = new C0LUA(arrayList3, z, j3, null);
                Result.m1866constructorimpl(c0lua);
                continuation2.resumeWith(c0lua);
                IMModuleTag iMModuleTag = IMModuleTag.SHARE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ConversationPageDataSource: getConversation: ");
                sb.append(list.size());
                sb.append(", ");
                sb.append(j3);
                sb.append(", ");
                sb.append(z);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // X.C0LU6
    public final Object LIZ(int i, String str, long j, Continuation continuation) throws Exception {
        C0MQB.LIZ();
        throw null;
    }
}
