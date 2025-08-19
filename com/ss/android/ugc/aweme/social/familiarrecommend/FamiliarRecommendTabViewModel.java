package com.ss.android.ugc.aweme.social.familiarrecommend;

import X.C371790Eb8;
import X.C374020Eej;
import X.C374880Eg7;
import X.InterfaceC371780Eb7;
import X.InterfaceC371800Eb9;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRelationLabelCache;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.BaseViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;

/* loaded from: classes54.dex */
public final class FamiliarRecommendTabViewModel extends BaseViewModel implements InterfaceC371780Eb7<C374880Eg7>, InterfaceC371800Eb9<C374880Eg7> {
    public final Lazy e;
    public final SharedFlow<List<Aweme>> f;
    public final Lazy g;
    public final SharedFlow<List<Aweme>> h;
    public final List<Aweme> i;
    public final Lazy j;
    public final SharedFlow<C374020Eej> k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public int f12708m;
    public volatile User n;

    @Override // X.InterfaceC371800Eb9
    public final Unit a41() {
        return Unit.INSTANCE;
    }

    @Override // X.InterfaceC371800Eb9
    public final void IT0() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new FamiliarRecommendTabViewModel$onLoadMoreEmpty$1(this, null), 3, null);
    }

    @Override // X.InterfaceC371780Eb7
    public final void q() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new FamiliarRecommendTabViewModel$onRefreshEmpty$1(this, null), 3, null);
    }

    public FamiliarRecommendTabViewModel() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(332));
        this.e = lazy;
        this.f = FlowKt.asSharedFlow((MutableSharedFlow) lazy.getValue());
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(331));
        this.g = lazy2;
        this.h = FlowKt.asSharedFlow((MutableSharedFlow) lazy2.getValue());
        this.i = new ArrayList();
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(333));
        this.j = lazy3;
        this.k = FlowKt.asSharedFlow((MutableSharedFlow) lazy3.getValue());
        this.l = "";
        this.f12708m = 1000;
    }

    @Override // X.InterfaceC371800Eb9
    public final boolean gp(C371790Eb8 c371790Eb8) {
        return fl1(c371790Eb8);
    }

    @Override // X.InterfaceC371780Eb7
    public final boolean x30(C371790Eb8 c371790Eb8) {
        return gl1(c371790Eb8);
    }

    @Override // X.InterfaceC371800Eb9
    public final Object g7(Continuation<? super C374880Eg7> continuation) {
        Lazy lazy = FamiliarRecommendRepository.LIZ;
        return FamiliarRecommendRepository.LIZ(12, this.l, this.d, continuation);
    }

    @Override // X.InterfaceC371780Eb7
    public final Object e40(Continuation<? super C374880Eg7> continuation) {
        this.d = 0L;
        Lazy lazy = FamiliarRecommendRepository.LIZ;
        return FamiliarRecommendRepository.LIZ(20, this.l, this.d, continuation);
    }

    public final boolean fl1(C371790Eb8 c371790Eb8) {
        List<Aweme> listLJFF;
        C374880Eg7 c374880Eg7 = (C374880Eg7) c371790Eb8;
        if (c374880Eg7 != null && (listLJFF = c374880Eg7.LJFF()) != null && !listLJFF.isEmpty()) {
            return false;
        }
        return true;
    }

    public final boolean gl1(C371790Eb8 c371790Eb8) {
        List<Aweme> listLJFF;
        C374880Eg7 c374880Eg7 = (C374880Eg7) c371790Eb8;
        if (c374880Eg7 != null && (listLJFF = c374880Eg7.LJFF()) != null && !listLJFF.isEmpty()) {
            return false;
        }
        return true;
    }

    public final List<Aweme> jl1(List<? extends Aweme> list) {
        Aweme awemeLLIIIZ;
        ArrayList arrayList = new ArrayList();
        for (Aweme aweme : list) {
            AwemeRelationLabelCache.LJ(this.f12708m, aweme);
            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
            if (iAwemeServiceLJIJI != null && (awemeLLIIIZ = iAwemeServiceLJIJI.LLIIIZ(aweme)) != null) {
                arrayList.add(awemeLLIIIZ);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0064 -> B:30:0x006e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object hl1(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel$refreshToNotEmpty$1
            if (r0 == 0) goto La3
            r4 = r9
            com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel$refreshToNotEmpty$1 r4 = (com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel$refreshToNotEmpty$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La3
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r7 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r6 = 2
            r5 = 3
            r2 = 1
            if (r0 == 0) goto L33
            if (r0 == r2) goto L2b
            if (r0 == r6) goto L67
            if (r0 != r5) goto Laa
            java.lang.Object r1 = r4.L$0
            kotlin.ResultKt.throwOnFailure(r7)
        L2a:
            return r1
        L2b:
            java.lang.Object r2 = r4.L$0
            com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel r2 = (com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L46
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            r0 = 0
            r8.d = r0
            r4.L$0 = r8
            r4.label = r2
            java.lang.Object r7 = il1(r8, r4)
            if (r7 != r3) goto L45
            return r3
        L45:
            r2 = r8
        L46:
            X.0Eg7 r7 = (X.C374880Eg7) r7
            java.util.List r1 = r7.LJFF()
            if (r1 != 0) goto L52
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L52:
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L7b
            boolean r0 = r2.c
            if (r0 == 0) goto L7b
            r4.L$0 = r2
            r4.label = r6
            java.lang.Object r7 = il1(r2, r4)
            if (r7 != r3) goto L6e
            return r3
        L67:
            java.lang.Object r2 = r4.L$0
            com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel r2 = (com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel) r2
            kotlin.ResultKt.throwOnFailure(r7)
        L6e:
            X.0Eg7 r7 = (X.C374880Eg7) r7
            java.util.List r1 = r7.LJFF()
            if (r1 != 0) goto L52
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            goto L52
        L7b:
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r2.i
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r2.i
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.addAll(r1)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendUtils.LIZ
            com.ss.android.ugc.aweme.profile.model.User r0 = r2.n
            com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendUtils.LIZ(r0, r1)
            kotlin.Lazy r0 = r2.e
            java.lang.Object r0 = r0.getValue()
            kotlinx.coroutines.flow.MutableSharedFlow r0 = (kotlinx.coroutines.flow.MutableSharedFlow) r0
            r4.L$0 = r1
            r4.label = r5
            java.lang.Object r0 = r0.emit(r1, r4)
            if (r0 != r3) goto L2a
            return r3
        La3:
            com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel$refreshToNotEmpty$1 r4 = new com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel$refreshToNotEmpty$1
            r4.<init>(r8, r9)
            goto L12
        Laa:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel.hl1(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC371800Eb9
    public final Object Mf1(C371790Eb8 c371790Eb8, Continuation continuation) {
        Intrinsics.checkNotNull(c371790Eb8, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.utils.base.LoadMoreAction");
        Object objDl1 = dl1(c371790Eb8, continuation);
        if (objDl1 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return Unit.INSTANCE;
        }
        return objDl1;
    }

    @Override // X.InterfaceC371780Eb7
    public final Object Yh1(C371790Eb8 c371790Eb8, Continuation continuation) {
        Intrinsics.checkNotNull(c371790Eb8, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.utils.base.RefreshAction");
        Object objEl1 = el1(c371790Eb8, continuation);
        if (objEl1 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return Unit.INSTANCE;
        }
        return objEl1;
    }

    @Override // X.InterfaceC371780Eb7
    public final Object zt(Throwable th, Continuation<? super Unit> continuation) {
        final Exception exc;
        MutableSharedFlow mutableSharedFlow = (MutableSharedFlow) this.j.getValue();
        if (th instanceof Exception) {
            exc = (Exception) th;
        } else {
            exc = null;
        }
        Object objEmit = mutableSharedFlow.emit(new Object(exc) { // from class: X.0Eej
            public final int LIZ = 0;
            public final Exception LIZIZ;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C374020Eej)) {
                    return false;
                }
                C374020Eej c374020Eej = (C374020Eej) obj;
                return this.LIZ == c374020Eej.LIZ && Intrinsics.areEqual(this.LIZIZ, c374020Eej.LIZIZ);
            }

            public final int hashCode() {
                int i = this.LIZ * 31;
                Exception exc2 = this.LIZIZ;
                return i + (exc2 == null ? 0 : exc2.hashCode());
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ErrorParam(code=");
                sb.append(this.LIZ);
                sb.append(", e=");
                sb.append(this.LIZIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                this.LIZIZ = exc;
            }
        }, continuation);
        if (objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objEmit;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Type inference failed for: r7v3, types: [com.ss.android.ugc.aweme.utils.BaseViewModel] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object il1(com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel r7, kotlin.coroutines.Continuation<? super X.C374880Eg7> r8) {
        /*
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel$refreshToNotEmpty$getData$1
            if (r0 == 0) goto L4b
            r6 = r8
            com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel$refreshToNotEmpty$getData$1 r6 = (com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel$refreshToNotEmpty$getData$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4b
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r2 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 1
            if (r0 == 0) goto L35
            if (r0 != r4) goto L51
            java.lang.Object r7 = r6.L$0
            com.ss.android.ugc.aweme.utils.BaseViewModel r7 = (com.ss.android.ugc.aweme.utils.BaseViewModel) r7
            kotlin.ResultKt.throwOnFailure(r2)
        L26:
            X.0Eb8 r2 = (X.C371790Eb8) r2
            boolean r0 = r2.LIZ()
            r7.c = r0
            long r0 = r2.LIZIZ()
            r7.d = r0
            return r2
        L35:
            kotlin.ResultKt.throwOnFailure(r2)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendRepository.LIZ
            java.lang.String r3 = r7.l
            long r1 = r7.d
            r6.L$0 = r7
            r6.label = r4
            r0 = 20
            java.lang.Object r2 = com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendRepository.LIZ(r0, r3, r1, r6)
            if (r2 != r5) goto L26
            return r5
        L4b:
            com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel$refreshToNotEmpty$getData$1 r6 = new com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel$refreshToNotEmpty$getData$1
            r6.<init>(r8)
            goto L12
        L51:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel.il1(com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object el1(C371790Eb8 c371790Eb8, Continuation continuation) {
        List<Aweme> listJl1;
        List<Aweme> listLJFF = ((C374880Eg7) c371790Eb8).LJFF();
        if (listLJFF != null && (listJl1 = jl1(listLJFF)) != null && !listJl1.isEmpty()) {
            ((ArrayList) this.i).clear();
            ((ArrayList) this.i).addAll(listJl1);
            Lazy lazy = FamiliarRecommendUtils.LIZ;
            FamiliarRecommendUtils.LIZ(this.n, listJl1);
            Object objEmit = ((MutableSharedFlow) this.e.getValue()).emit(listJl1, continuation);
            if (objEmit != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return Unit.INSTANCE;
            }
            return objEmit;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b6  */
    /* renamed from: cl1, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object dl1(X.C374880Eg7 r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel$handleLoadMoreResult$1
            if (r0 == 0) goto Lb6
            r4 = r10
            com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel$handleLoadMoreResult$1 r4 = (com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel$handleLoadMoreResult$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb6
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 1
            if (r0 == 0) goto L38
            if (r0 != r5) goto Lbd
            java.lang.Object r2 = r4.L$2
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r9 = r4.L$1
            X.0Eg7 r9 = (X.C374880Eg7) r9
            java.lang.Object r0 = r4.L$0
            com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel r0 = (com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel) r0
            kotlin.ResultKt.throwOnFailure(r1)
        L2e:
            java.util.List r0 = r0.jl1(r2)
            r9.LJI(r0)
        L35:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L38:
            kotlin.ResultKt.throwOnFailure(r1)
            java.util.List r6 = r9.LJFF()
            if (r6 == 0) goto L35
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r1 = r8.i
            java.util.ArrayList r7 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r7.<init>(r0)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.util.Iterator r1 = r1.iterator()
        L54:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L68
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r0 = r0.getAid()
            r7.add(r0)
            goto L54
        L68:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r6 = r6.iterator()
        L71:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L8e
            java.lang.Object r1 = r6.next()
            r0 = r1
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r0 = r0.getAid()
            boolean r0 = r7.contains(r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L71
            r2.add(r1)
            goto L71
        L8e:
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r8.i
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.addAll(r2)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendUtils.LIZ
            com.ss.android.ugc.aweme.profile.model.User r0 = r8.n
            com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendUtils.LIZ(r0, r2)
            kotlin.Lazy r0 = r8.g
            java.lang.Object r0 = r0.getValue()
            kotlinx.coroutines.flow.MutableSharedFlow r0 = (kotlinx.coroutines.flow.MutableSharedFlow) r0
            r4.L$0 = r8
            r4.L$1 = r9
            r4.L$2 = r2
            r4.label = r5
            java.lang.Object r0 = r0.emit(r2, r4)
            if (r0 != r3) goto Lb3
            return r3
        Lb3:
            r0 = r8
            goto L2e
        Lb6:
            com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel$handleLoadMoreResult$1 r4 = new com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel$handleLoadMoreResult$1
            r4.<init>(r8, r10)
            goto L12
        Lbd:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel.dl1(X.0Eg7, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
