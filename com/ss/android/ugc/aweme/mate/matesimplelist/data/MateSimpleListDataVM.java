package com.ss.android.ugc.aweme.mate.matesimplelist.data;

import X.C194921117s;
import X.C372450EcC;
import X.C372560EcN;
import X.C382230Ery;
import X.C382820Esv;
import X.InterfaceC375120EgV;
import android.os.SystemClock;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ezlist.ext.nopaging.EzNoPagingListViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.mate.matelist.MateListUtils;
import com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class MateSimpleListDataVM extends EzNoPagingListViewModel<InterfaceC375120EgV> {
    public long e;
    public final MutableStateFlow<C372450EcC> g;
    public final MateSimpleListDataVM$special$$inlined$mapNotNull$1 h;
    public boolean i;
    public final CoroutineScope d = C372560EcN.LIZ(null, "mate_list");
    public final MateListDataRepo f = new MateListDataRepo(C382820Esv.LIZ(AFLambdaS360S0000000_8.get$arr$(279)));

    public MateSimpleListDataVM() {
        MutableStateFlow<C372450EcC> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.g = MutableStateFlow;
        this.h = new MateSimpleListDataVM$special$$inlined$mapNotNull$1(FlowKt.filterNotNull(MutableStateFlow));
    }

    public final void cl1(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vm, ");
        sb.append(str);
        MateListUtils.LJFF(StringBuilderCache.release(sb));
    }

    public final void fl1(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh: ");
        sb.append(scene);
        cl1(StringBuilderCache.release(sb));
        this.f.LIZJ();
    }

    public final void bl1(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.e = SystemClock.elapsedRealtime();
        MateListDataRepo mateListDataRepo = this.f;
        mateListDataRepo.getClass();
        mateListDataRepo.LIZIZ = lifecycleOwner;
        BuildersKt__Builders_commonKt.launch$default(this.d, null, null, new MateSimpleListDataVM$init$1(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.d, null, null, new MateSimpleListDataVM$init$2(this, null), 3, null);
        if (C194921117s.LIZIZ.isExperimentOn()) {
            CloseFriendsDataService.INSTANCE.LIZJ(C382230Ery.LIZ(new ALambdaS892S0100000_8(lifecycleOwner, 341)), new ALambdaS892S0100000_8(this, 340));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0099 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object dl1(X.C372450EcC r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListDataVM$onListDataFlowChange$1
            if (r0 == 0) goto L9e
            r7 = r11
            com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListDataVM$onListDataFlowChange$1 r7 = (com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListDataVM$onListDataFlowChange$1) r7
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
            com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListDataVM r5 = (com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListDataVM) r5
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
            java.lang.Object r0 = r9.el1(r0, r4, r7)
            if (r0 != r6) goto L74
            return r6
        L72:
            r5 = r9
            goto L8a
        L74:
            r5 = r9
        L75:
            boolean r0 = r5.i
            if (r0 != 0) goto L8a
            int r0 = r10.LIZJ
            if (r0 != r8) goto L9a
            r4 = 1
        L7e:
            r5.i = r3
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r0 = r5.e
            long r2 = r2 - r0
            X.C382800Est.LIZ(r2, r4)
        L8a:
            kotlinx.coroutines.flow.MutableStateFlow<X.0EcC> r1 = r5.g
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
            com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListDataVM$onListDataFlowChange$1 r7 = new com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListDataVM$onListDataFlowChange$1
            r7.<init>(r9, r11)
            goto L12
        La5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListDataVM.dl1(X.0EcC, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object el1(String str, List list, Continuation continuation) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserListChange:");
        sb.append(str);
        sb.append(", count: ");
        sb.append(((ArrayList) list).size());
        cl1(StringBuilderCache.release(sb));
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new MateSimpleListDataVM$onUserListChange$2(this, list, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }
}
