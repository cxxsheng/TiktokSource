package com.ss.android.ugc.aweme.mate.matelist.data;

import X.C08CP;
import X.C103Q;
import X.C1DCZ;
import X.C372450EcC;
import X.C372560EcN;
import X.C375130EgW;
import X.C382790Ess;
import X.C382810Esu;
import X.C382920Et5;
import X.C390610FDc;
import X.C556160Lkp;
import X.InterfaceC382930Et6;
import Y.AObjectS148S0100000_8;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mate.list.MateListState;
import com.ss.android.ugc.aweme.mate.matelist.MateListUtils;
import com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo;
import com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$notifySingleItemUpdate$1;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class MateListDataRepo {
    public final C382810Esu LIZ;
    public LifecycleOwner LIZIZ;
    public final CoroutineScope LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public boolean LJFF;
    public final C382790Ess LJI;
    public final MutableStateFlow<C372450EcC> LJII;
    public final MutableSharedFlow<User> LJIIIIZZ;

    public final MateListState LIZLLL() {
        MateListState mateListState;
        C372450EcC value = this.LJII.getValue();
        if (value == null || (mateListState = value.LIZ) == null) {
            return MateListState.Init;
        }
        return mateListState;
    }

    public final List<User> LJ() {
        List<User> list;
        C372450EcC value = this.LJII.getValue();
        if (value == null || (list = value.LIZIZ) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    public final void LIZJ() {
        LJI("getByLocalAndNetwork");
        LifecycleOwner lifecycleOwner = this.LIZIZ;
        if (lifecycleOwner != null && !this.LJFF) {
            LJI("prepare");
            this.LJFF = true;
            C375130EgW.LIZ(this.LIZJ, lifecycleOwner);
            C382920Et5 c382920Et5 = (C382920Et5) this.LIZLLL.getValue();
            InterfaceC382930Et6 interfaceC382930Et6 = new InterfaceC382930Et6() { // from class: X.0EZG
                @Override // X.InterfaceC382930Et6
                public final void LIZIZ(User user) {
                    Intrinsics.checkNotNullParameter(user, "user");
                    MateListDataRepo mateListDataRepo = this.LIZ;
                    BuildersKt__Builders_commonKt.launch$default(mateListDataRepo.LIZJ, null, null, new MateListDataRepo$notifySingleItemUpdate$1(mateListDataRepo, user, null), 3, null);
                }

                @Override // X.InterfaceC382930Et6
                public final User LIZ(String str) {
                    Object next;
                    Iterator<T> it = this.LIZ.LJ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((User) next).getUid(), str)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    return (User) next;
                }
            };
            c382920Et5.getClass();
            c382920Et5.LIZLLL = interfaceC382930Et6;
            c382920Et5.LIZJ = lifecycleOwner;
            IUserService iUserService = C556160Lkp.LIZ;
            iUserService.LJJIZ(C08CP.LIZ(new ALambdaS892S0100000_8(lifecycleOwner, 320)), new AObjectS148S0100000_8(c382920Et5, 22));
            iUserService.LJ(C08CP.LIZ(new ALambdaS892S0100000_8(lifecycleOwner, 322)), new AObjectS148S0100000_8(c382920Et5, 23));
            iUserService.LJJIL(C08CP.LIZ(new ALambdaS892S0100000_8(lifecycleOwner, 324)), new AObjectS148S0100000_8(c382920Et5, 24));
            iUserService.LJIIJ(C08CP.LIZ(new ALambdaS892S0100000_8(lifecycleOwner, 326)), new AObjectS148S0100000_8(c382920Et5, 25));
            if (this.LIZ.LJFF.LIZ) {
                C390610FDc c390610FDc = (C390610FDc) this.LJ.getValue();
                c390610FDc.getClass();
                c390610FDc.LIZ = lifecycleOwner;
                c390610FDc.LIZ();
            }
            LifecycleOwner lifecycleOwner2 = this.LIZIZ;
            if (lifecycleOwner2 != null) {
                if (this.LIZ.LIZJ.LIZ) {
                    C1DCZ.LIZIZ.LIZIZ().LIZ().LIZ(new C103Q(lifecycleOwner2, "mate_list_repo"), new ALambdaS892S0100000_8(this, 317));
                }
                iUserService.LJJJ(C08CP.LIZ(new ALambdaS892S0100000_8(this, 318)), new AObjectS148S0100000_8(this, 20));
                iUserService.LJJIIJ(C08CP.LIZ(new ALambdaS892S0100000_8(this, 319)), new AObjectS148S0100000_8(this, 21));
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MateListDataRepo$getByLocalAndNetwork$1(this, null), 2, null);
    }

    public static void LJI(String str) {
        MateListUtils.LJI("mate_list_repo", str);
    }

    public final User LIZIZ(String str) {
        Object next;
        Iterator<T> it = LJ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((User) next).getUid(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (User) next;
    }

    public MateListDataRepo(C382810Esu config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZJ = C372560EcN.LIZ(null, "mate_list");
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(294));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(295));
        this.LJI = new C382790Ess();
        this.LJII = StateFlowKt.MutableStateFlow(null);
        this.LJIIIIZZ = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$getListByBoth$1
            if (r0 == 0) goto Ld0
            r5 = r10
            com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$getListByBoth$1 r5 = (com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$getListByBoth$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Ld0
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r6 = 2
            r3 = 1
            if (r0 == 0) goto L30
            if (r0 == r3) goto L28
            if (r0 != r6) goto Ld7
            kotlin.ResultKt.throwOnFailure(r1)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            java.lang.Object r7 = r5.L$0
            com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo r7 = (com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo) r7
            kotlin.ResultKt.throwOnFailure(r1)
            goto L92
        L30:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0Ess r2 = r9.LJI
            r2.getClass()
            long r0 = android.os.SystemClock.elapsedRealtime()
            r2.LIZ = r0
            com.ss.android.ugc.aweme.mate.list.MateListState r8 = com.ss.android.ugc.aweme.mate.list.MateListState.Loading
            r5.L$0 = r9
            r5.label = r3
            kotlinx.coroutines.flow.MutableStateFlow<X.0EcC> r0 = r9.LJII
            java.lang.Object r7 = r0.getValue()
            X.0EcC r7 = (X.C372450EcC) r7
            if (r7 != 0) goto L5a
            X.0EcC r7 = new X.0EcC
            com.ss.android.ugc.aweme.mate.list.MateListState r2 = com.ss.android.ugc.aweme.mate.list.MateListState.Content
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            r0 = 6
            r7.<init>(r2, r1, r0)
        L5a:
            java.util.List<com.ss.android.ugc.aweme.profile.model.User> r3 = r7.LIZIZ
            int r1 = r7.LIZJ
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "userList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.0EcC r2 = new X.0EcC
            r2.<init>(r8, r3, r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "emitStateChange only:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            LJI(r0)
            kotlinx.coroutines.flow.MutableStateFlow<X.0EcC> r0 = r9.LJII
            java.lang.Object r1 = r0.emit(r2, r5)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 == r0) goto L8e
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L8e:
            if (r1 != r4) goto L91
            return r4
        L91:
            r7 = r9
        L92:
            kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef
            r3.<init>()
            X.1DCZ r0 = X.C1DCZ.LIZIZ
            X.0Esh r0 = r0.LIZLLL()
            com.ss.android.ugc.aweme.socialrelation.read.query.LocalizedDataSupportNetworkQueryImpl r8 = r0.LIZIZ()
            X.0Esu r0 = r7.LIZ
            java.lang.String r2 = r0.LIZ
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            X.0ErN r1 = new X.0ErN
            r1.<init>(r2)
            X.0Esu r0 = r7.LIZ
            X.0Esy r0 = r0.LJ
            boolean r0 = r0.LIZ
            r1.LIZIZ = r0
            X.0Et7 r0 = r8.LIZJ(r1)
            kotlinx.coroutines.flow.Flow r2 = r0.LIZ()
            com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$getListByBoth$2 r1 = new com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$getListByBoth$2
            r1.<init>(r3, r7)
            r0 = 0
            r5.L$0 = r0
            r5.label = r6
            java.lang.Object r0 = r2.collect(r1, r5)
            if (r0 != r4) goto L25
            return r4
        Ld0:
            com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$getListByBoth$1 r5 = new com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$getListByBoth$1
            r5.<init>(r9, r10)
            goto L12
        Ld7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo.LJFF(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIIZZ(X.C103O r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$onMateChange$1
            if (r0 == 0) goto L94
            r5 = r10
            com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$onMateChange$1 r5 = (com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$onMateChange$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L94
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r7 = 0
            r6 = 2
            r2 = 1
            if (r0 == 0) goto L31
            if (r0 == r2) goto L29
            if (r0 != r6) goto L9b
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L29:
            java.lang.Object r3 = r5.L$0
            com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo r3 = (com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo) r3
            kotlin.ResultKt.throwOnFailure(r1)
            goto L73
        L31:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.mate.list.MateListState r1 = r8.LIZLLL()
            com.ss.android.ugc.aweme.mate.list.MateListState r0 = com.ss.android.ugc.aweme.mate.list.MateListState.Content
            if (r1 == r0) goto L5e
            com.ss.android.ugc.aweme.mate.list.MateListState r1 = r8.LIZLLL()
            com.ss.android.ugc.aweme.mate.list.MateListState r0 = com.ss.android.ugc.aweme.mate.list.MateListState.Empty
            if (r1 == r0) goto L5e
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onMateChange, skip for state:"
            r1.append(r0)
            com.ss.android.ugc.aweme.mate.list.MateListState r0 = r8.LIZLLL()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            LJI(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5e:
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$onMateChange$2 r0 = new com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$onMateChange$2
            r0.<init>(r8, r9, r7)
            r5.L$0 = r8
            r5.label = r2
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r5)
            if (r1 != r4) goto L72
            return r4
        L72:
            r3 = r8
        L73:
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r0 = r1.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.Object r2 = r1.getSecond()
            java.util.List r2 = (java.util.List) r2
            if (r0 == 0) goto La3
            r5.L$0 = r7
            r5.label = r6
            r1 = 6
            r0 = 0
            java.lang.Object r0 = r3.LJII(r2, r1, r0, r5)
            if (r0 != r4) goto L26
            return r4
        L94:
            com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$onMateChange$1 r5 = new com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$onMateChange$1
            r5.<init>(r8, r10)
            goto L12
        L9b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        La3:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo.LJIIIIZZ(X.103O, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object LJII(List<? extends User> list, int i, boolean z, Continuation<? super Unit> continuation) {
        MateListState mateListState;
        if (z && LJ().isEmpty()) {
            LJI("notifyUserListChange, but skip for empty");
            return Unit.INSTANCE;
        }
        if (list.isEmpty()) {
            mateListState = MateListState.Empty;
        } else {
            mateListState = MateListState.Content;
        }
        Object objLIZ = LIZ(list, i, mateListState, continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }

    public final Object LIZ(List<? extends User> userList, int i, MateListState state, Continuation<? super Unit> continuation) {
        if (this.LJII.getValue() == null) {
            new C372450EcC(MateListState.Content, CollectionsKt__CollectionsKt.emptyList(), 6);
        }
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(userList, "userList");
        C372450EcC c372450EcC = new C372450EcC(state, userList, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("emit data:");
        sb.append(c372450EcC);
        LJI(StringBuilderCache.release(sb));
        Object objEmit = this.LJII.emit(c372450EcC, continuation);
        if (objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objEmit;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0074 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIZ(java.util.List<? extends com.ss.android.ugc.aweme.profile.model.User> r10, int r11, com.ss.android.ugc.aweme.mate.list.MateListState r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r9 = this;
            boolean r0 = r13 instanceof com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$onUserListLoaded$1
            if (r0 == 0) goto L75
            r5 = r13
            com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$onUserListLoaded$1 r5 = (com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$onUserListLoaded$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L75
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r8 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r7 = 3
            r6 = 2
            r3 = 1
            r2 = 0
            if (r0 == 0) goto L3a
            if (r0 == r3) goto L83
            if (r0 == r6) goto L2c
            if (r0 != r7) goto L7b
            kotlin.ResultKt.throwOnFailure(r8)
        L29:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2c:
            int r11 = r5.I$0
            java.lang.Object r10 = r5.L$1
            java.util.List r10 = (java.util.List) r10
            java.lang.Object r1 = r5.L$0
            com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo r1 = (com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L67
        L3a:
            kotlin.ResultKt.throwOnFailure(r8)
            com.ss.android.ugc.aweme.mate.list.MateListState r1 = com.ss.android.ugc.aweme.mate.list.MateListState.Error
            if (r12 != r1) goto L4e
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r5.label = r3
            java.lang.Object r0 = r9.LIZ(r0, r11, r1, r5)
            if (r0 != r4) goto L86
            return r4
        L4e:
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$onUserListLoaded$2 r0 = new com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$onUserListLoaded$2
            r0.<init>(r9, r10, r2)
            r5.L$0 = r9
            r5.L$1 = r10
            r5.I$0 = r11
            r5.label = r6
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r5)
            if (r0 != r4) goto L66
            return r4
        L66:
            r1 = r9
        L67:
            r5.L$0 = r2
            r5.L$1 = r2
            r5.label = r7
            r0 = 0
            java.lang.Object r0 = r1.LJII(r10, r11, r0, r5)
            if (r0 != r4) goto L29
            return r4
        L75:
            com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$onUserListLoaded$1 r5 = new com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$onUserListLoaded$1
            r5.<init>(r9, r13)
            goto L12
        L7b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L83:
            kotlin.ResultKt.throwOnFailure(r8)
        L86:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo.LJIIIZ(java.util.List, int, com.ss.android.ugc.aweme.mate.list.MateListState, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
