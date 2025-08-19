package com.ss.android.ugc.aweme.mate.matelist.list;

import X.C372450EcC;
import X.C372560EcN;
import X.C375070EgQ;
import X.C382820Esv;
import X.InterfaceC370710EYo;
import X.InterfaceC375090EgS;
import X.InterfaceC375120EgV;
import com.bytedance.ies.ezlist.ext.nopaging.EzNoPagingListViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mate.matelist.MateListUtils;
import com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class MateListDataVM extends EzNoPagingListViewModel<InterfaceC375120EgV> implements InterfaceC370710EYo {
    public long e;
    public InterfaceC375090EgS f;
    public final MutableStateFlow<C372450EcC> h;
    public final MateListDataVM$special$$inlined$mapNotNull$1 i;
    public Function1<? super Integer, Unit> j;
    public boolean k;
    public final CoroutineScope d = C372560EcN.LIZ(null, "mate_list");
    public final MateListDataRepo g = new MateListDataRepo(C382820Esv.LIZ(AFLambdaS360S0000000_8.get$arr$(272)));

    @Override // X.InterfaceC370710EYo
    public final List<InterfaceC375120EgV> GL0() {
        return getData().getData();
    }

    public MateListDataVM() {
        MutableStateFlow<C372450EcC> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.h = MutableStateFlow;
        this.i = new MateListDataVM$special$$inlined$mapNotNull$1(FlowKt.filterNotNull(MutableStateFlow));
    }

    @Override // X.InterfaceC370710EYo
    public final void hC0(int i) {
        Function1<? super Integer, Unit> function1 = this.j;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i));
        }
    }

    public final void bl1(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vm, ");
        sb.append(str);
        MateListUtils.LJFF(StringBuilderCache.release(sb));
    }

    public final void el1(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh: ");
        sb.append(scene);
        bl1(StringBuilderCache.release(sb));
        this.g.LIZJ();
    }

    @Override // X.InterfaceC370710EYo
    public final Object q00(Continuation continuation, Function1 function1) {
        List<User> listLJ = this.g.LJ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ, 10));
        Iterator<T> it = listLJ.iterator();
        while (it.hasNext()) {
            arrayList.add(new C375070EgQ((User) it.next()));
        }
        if (((Boolean) function1.invoke(arrayList)).booleanValue()) {
            Object objDl1 = dl1("updateUserList", arrayList, continuation);
            if (objDl1 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objDl1;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0099 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object cl1(X.C372450EcC r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM$onListDataFlowChange$1
            if (r0 == 0) goto L9e
            r7 = r11
            com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM$onListDataFlowChange$1 r7 = (com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM$onListDataFlowChange$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L9e
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r1 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r8 = 2
            r3 = 1
            if (r0 == 0) goto L34
            if (r0 == r3) goto L28
            if (r0 != r8) goto La5
            kotlin.ResultKt.throwOnFailure(r1)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            java.lang.Object r10 = r7.L$1
            X.0EcC r10 = (X.C372450EcC) r10
            java.lang.Object r5 = r7.L$0
            com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM r5 = (com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM) r5
            kotlin.ResultKt.throwOnFailure(r1)
            goto L75
        L34:
            kotlin.ResultKt.throwOnFailure(r1)
            boolean r0 = r10.LIZ()
            if (r0 == 0) goto L72
            java.util.List<com.ss.android.ugc.aweme.profile.model.User> r1 = r10.LIZIZ
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r4.<init>(r0)
            java.util.Iterator r2 = r1.iterator()
        L4e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.profile.model.User r1 = (com.ss.android.ugc.aweme.profile.model.User) r1
            X.0EgQ r0 = new X.0EgQ
            r0.<init>(r1)
            r4.add(r0)
            goto L4e
        L63:
            r7.L$0 = r9
            r7.L$1 = r10
            r7.label = r3
            java.lang.String r0 = "onListDataFlowChange"
            java.lang.Object r0 = r9.dl1(r0, r4, r7)
            if (r0 != r6) goto L74
            return r6
        L72:
            r5 = r9
            goto L8a
        L74:
            r5 = r9
        L75:
            boolean r0 = r5.k
            if (r0 != 0) goto L8a
            int r0 = r10.LIZJ
            if (r0 != r8) goto L9a
            r4 = 1
        L7e:
            r5.k = r3
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r0 = r5.e
            long r2 = r2 - r0
            X.C382800Est.LIZ(r2, r4)
        L8a:
            kotlinx.coroutines.flow.MutableStateFlow<X.0EcC> r1 = r5.h
            r0 = 0
            r7.L$0 = r0
            r7.L$1 = r0
            r7.label = r8
            java.lang.Object r0 = r1.emit(r10, r7)
            if (r0 != r6) goto L25
            return r6
        L9a:
            r4 = 0
            if (r0 != r3) goto L8a
            goto L7e
        L9e:
            com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM$onListDataFlowChange$1 r7 = new com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM$onListDataFlowChange$1
            r7.<init>(r9, r11)
            goto L12
        La5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM.cl1(X.0EcC, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object dl1(java.lang.String r9, java.util.List r10, kotlin.coroutines.Continuation r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM$onUserListChange$1
            if (r0 == 0) goto L29
            r5 = r11
            com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM$onUserListChange$1 r5 = (com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM$onUserListChange$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L29
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r7 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r6 = 2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L43
            if (r0 == r2) goto L37
            if (r0 != r6) goto L2f
            java.lang.Object r0 = r5.L$0
            kotlin.ResultKt.throwOnFailure(r7)
            return r0
        L29:
            com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM$onUserListChange$1 r5 = new com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM$onUserListChange$1
            r5.<init>(r8, r11)
            goto L12
        L2f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L37:
            java.lang.Object r9 = r5.L$1
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r2 = r5.L$0
            com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM r2 = (com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5d
        L43:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM$onUserListChange$resp$1 r0 = new com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM$onUserListChange$resp$1
            r0.<init>(r8, r10, r3)
            r5.L$0 = r8
            r5.L$1 = r9
            r5.label = r2
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r5)
            if (r7 != r4) goto L5c
            return r4
        L5c:
            r2 = r8
        L5d:
            X.0EgT r7 = (X.C375100EgT) r7
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onUserListChange:"
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = ", group: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.bl1(r0)
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM$onUserListChange$2 r0 = new com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM$onUserListChange$2
            r0.<init>(r2, r7, r3)
            r5.L$0 = r7
            r5.L$1 = r3
            r5.label = r6
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r5)
            if (r0 != r4) goto L90
            return r4
        L90:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM.dl1(java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
