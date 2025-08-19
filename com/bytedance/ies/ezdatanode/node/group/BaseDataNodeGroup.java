package com.bytedance.ies.ezdatanode.node.group;

import X.C1405490mZM;
import X.C1405730mZk;
import X.C1405750mZm;
import X.C1405780mZp;
import X.C1405790mZq;
import X.C1405800mZr;
import X.C1405810mZs;
import X.InterfaceC1405700mZh;
import X.InterfaceC1405720mZj;
import X.InterfaceC1405840mZv;
import X.InterfaceC1405900ma1;
import X.InterfaceC1406020maD;
import X.InterfaceC1406050maG;
import X.InterfaceC1406080maJ;
import Y.AObjectS122S0000000_29;
import com.GlobalProxyLancet;
import com.bytedance.ies.ezdatanode.data.DataNodeMutationType;
import com.bytedance.ies.ezdatanode.node.BaseDataNode;
import com.bytedance.ies.ezdatanode.node.group.BaseDataNodeGroup;
import com.bytedance.ies.ezdatanode.state.DataNodeState;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.data.node.MomentDraftDataNode;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes24.dex */
public abstract class BaseDataNodeGroup<T> extends BaseDataNode<T> implements InterfaceC1405700mZh<T>, InterfaceC1406020maD {
    public final List<BaseDataNode<T>> LJIILIIL;
    public final Map<String, List<T>> LJIILJJIL;
    public C1405730mZk LJIILL;
    public BaseDataNodeGroup$provideStateChangeListenerForChildNodes$1 LJIILLIIL;
    public InterfaceC1405720mZj<T> LJIIZILJ;
    public volatile boolean LJIJ;
    public C1405780mZp LJIJI;

    @Override // X.InterfaceC1406020maD
    public final void LJIJI() {
        this.LJIJ = false;
    }

    @Override // com.bytedance.ies.ezdatanode.node.BaseDataNode
    public final boolean LJJIJ() {
        return true;
    }

    public abstract InterfaceC1405720mZj<T> LJJIJLIJ();

    @Override // X.InterfaceC1406020maD
    public final boolean LJI() {
        boolean z = this.LJIJ;
        this.LJIJ = false;
        return z;
    }

    public C1405750mZm<T> LJJIJL() {
        return new C1405750mZm<>(this.LJ, this.LJIILIIL, this.LJIILJJIL, this.LJIIIIZZ);
    }

    @Override // com.bytedance.ies.ezdatanode.node.BaseDataNode
    public final String LJJIIJ() {
        return CollectionsKt___CollectionsKt.joinToString$default(this.LJIILIIL, "_", "[", "]", 0, null, new AObjectS122S0000000_29(0), 24, null);
    }

    @Override // com.bytedance.ies.ezdatanode.node.BaseDataNode
    public final InterfaceC1406080maJ LJJIJIL() {
        if (this.LJIILIIL.isEmpty()) {
            return new C1405800mZr(LJJIIJZLJL());
        }
        return new C1405790mZq(LJJIIJZLJL(), this.LJIILIIL);
    }

    @Override // com.bytedance.ies.ezdatanode.node.BaseDataNode, X.InterfaceC1405990maA
    public void reset() {
        if (!LJJ()) {
            return;
        }
        super.reset();
        InterfaceC1405720mZj<T> interfaceC1405720mZj = this.LJIIZILJ;
        if (interfaceC1405720mZj == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childNodeScheduleEngine");
            interfaceC1405720mZj = null;
        }
        interfaceC1405720mZj.reset();
    }

    @Override // com.bytedance.ies.ezdatanode.node.BaseDataNode
    public final InterfaceC1405840mZv<T> LJJIJIIJIL() {
        C1405750mZm<T> c1405750mZmLJJIJL;
        if (this.LJIILIIL.isEmpty()) {
            c1405750mZmLJJIJL = new C1405810mZs(this.LJ, this.LJIIIIZZ);
        } else {
            c1405750mZmLJJIJL = LJJIJL();
            c1405750mZmLJJIJL.LJ = this;
        }
        if (!this.LJII) {
            return c1405750mZmLJJIJL;
        }
        C1405780mZp c1405780mZp = new C1405780mZp(c1405750mZmLJJIJL, this.LJIIIIZZ);
        this.LJIJI = c1405780mZp;
        return c1405780mZp;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0mZk] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.ies.ezdatanode.node.group.BaseDataNodeGroup$provideStateChangeListenerForChildNodes$1] */
    @Override // com.bytedance.ies.ezdatanode.node.BaseDataNode
    public void LJJIFFI() {
        Iterator<T> it = this.LJIILIIL.iterator();
        while (it.hasNext()) {
            ((BaseDataNode) it.next()).LJJIIZ();
        }
        super.LJJIFFI();
        this.LJIILL = new InterfaceC1405900ma1(this) { // from class: X.0mZk
            public final /* synthetic */ BaseDataNodeGroup<Object> LIZ;

            @Override // X.InterfaceC1405900ma1
            public final boolean LIZJ() {
                return true;
            }

            {
                this.LIZ = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1405900ma1
            public final void LJIIJ(String tag, C1405940ma5 dataChangeException) {
                String strLIZIZ;
                InterfaceC1405680mZf interfaceC1405680mZf;
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(dataChangeException, "dataChangeException");
                if (C1405890ma0.LIZ(dataChangeException.getReason()) && !Intrinsics.areEqual(tag, this.LIZ.LJJIIJZLJL())) {
                    this.LIZ.getClass();
                }
                DataNodeMutationType reason = dataChangeException.getReason();
                Exception exception = dataChangeException.getException();
                C1405740mZl c1405740mZl = null;
                if (!(dataChangeException instanceof InterfaceC1405680mZf) || (interfaceC1405680mZf = (InterfaceC1405680mZf) dataChangeException) == null || (strLIZIZ = interfaceC1405680mZf.LIZIZ()) == null) {
                    strLIZIZ = tag;
                }
                C1405920ma3 c1405920ma3 = new C1405920ma3(reason, exception, tag, strLIZIZ);
                BaseDataNodeGroup<Object> baseDataNodeGroup = this.LIZ;
                String tag2 = baseDataNodeGroup.LJJIIJZLJL();
                Intrinsics.checkNotNullParameter(tag2, "tag");
                C1405740mZl c1405740mZl2 = baseDataNodeGroup.LJFF;
                if (c1405740mZl2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataOperatorDelegate");
                } else {
                    c1405740mZl = c1405740mZl2;
                }
                c1405740mZl.LJIIJ(tag2, c1405920ma3);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1405900ma1
            public final void LJI(String tag, C1405640mZb dataChangeResult) {
                String strLIZIZ;
                InterfaceC1405680mZf interfaceC1405680mZf;
                Object next;
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(dataChangeResult, "dataChangeResult");
                DataNodeMutationType type = dataChangeResult.getReason();
                Collection dataList = dataChangeResult.LIZJ;
                if (C1405890ma0.LIZ(type) && !Intrinsics.areEqual(tag, this.LIZ.LJJIIJZLJL())) {
                    this.LIZ.getClass();
                }
                if (this.LIZ.LJII) {
                    Intrinsics.checkNotNullParameter(type, "<this>");
                    int i = C1405870mZy.LIZ[type.ordinal()];
                    if (i == 4 || i == 11) {
                        return;
                    }
                }
                C1405780mZp c1405780mZp = this.LIZ.LJIJI;
                if (c1405780mZp != null) {
                    Intrinsics.checkNotNullParameter(type, "type");
                    c1405780mZp.LIZJ(type);
                }
                BaseDataNodeGroup<Object> baseDataNodeGroup = this.LIZ;
                baseDataNodeGroup.getClass();
                Intrinsics.checkNotNullParameter(dataList, "dataList");
                if (baseDataNodeGroup.LJJ()) {
                    Iterator<T> it2 = baseDataNodeGroup.LJIILIIL.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (Intrinsics.areEqual(((BaseDataNode) next).LJJIIJZLJL(), tag)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    BaseDataNode baseDataNode = (BaseDataNode) next;
                    if (baseDataNode != null) {
                        ((ConcurrentHashMap) baseDataNodeGroup.LJIILJJIL).put(baseDataNode.LJJIIJZLJL(), dataList);
                        baseDataNodeGroup.LJIJ = true;
                    }
                }
                BaseDataNode<Object> baseDataNodeLJIIL = this.LIZ.LJIIL(tag);
                if (baseDataNodeLJIIL != null) {
                    baseDataNodeLJIIL.LJIIJJI = false;
                }
                this.LIZ.getClass();
                List<Object> items = this.LIZ.getItems();
                List<T> list = dataChangeResult.LIZIZ;
                if (!(dataChangeResult instanceof InterfaceC1405680mZf) || (interfaceC1405680mZf = (InterfaceC1405680mZf) dataChangeResult) == null || (strLIZIZ = interfaceC1405680mZf.LIZIZ()) == null) {
                    strLIZIZ = tag;
                }
                C1405850mZw c1405850mZw = new C1405850mZw(type, items, list, tag, strLIZIZ);
                BaseDataNodeGroup<Object> baseDataNodeGroup2 = this.LIZ;
                baseDataNodeGroup2.LJJIJIIJI(baseDataNodeGroup2.LJJIIJZLJL(), c1405850mZw);
            }
        };
        this.LJIILLIIL = new InterfaceC1406050maG(this) { // from class: com.bytedance.ies.ezdatanode.node.group.BaseDataNodeGroup$provideStateChangeListenerForChildNodes$1
            public final /* synthetic */ BaseDataNodeGroup<Object> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC1406050maG
            public final void LIZ(String tag, DataNodeState prevState, DataNodeState curState) {
                Object next;
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(prevState, "prevState");
                Intrinsics.checkNotNullParameter(curState, "curState");
                if (curState == DataNodeState.FINISHED) {
                    Iterator<T> it2 = this.LIZ.LJIILIIL.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (Intrinsics.areEqual(((BaseDataNode) next).LJJIIJZLJL(), tag)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    BaseDataNode baseDataNode = (BaseDataNode) next;
                    if (baseDataNode == null || !baseDataNode.LJIIL) {
                        return;
                    }
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new BaseDataNodeGroup$provideStateChangeListenerForChildNodes$1$onStateChange$2(this.LIZ, tag, null), 2, null);
                }
            }
        };
        this.LJIIZILJ = LJJIJLIJ();
        Iterator<T> it2 = this.LJIILIIL.iterator();
        while (it2.hasNext()) {
            BaseDataNode baseDataNode = (BaseDataNode) it2.next();
            C1405730mZk c1405730mZk = this.LJIILL;
            BaseDataNodeGroup$provideStateChangeListenerForChildNodes$1 baseDataNodeGroup$provideStateChangeListenerForChildNodes$1 = null;
            if (c1405730mZk == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childNodeDataChangeListener");
                c1405730mZk = null;
            }
            baseDataNode.LJIJJ(c1405730mZk);
            BaseDataNodeGroup$provideStateChangeListenerForChildNodes$1 baseDataNodeGroup$provideStateChangeListenerForChildNodes$12 = this.LJIILLIIL;
            if (baseDataNodeGroup$provideStateChangeListenerForChildNodes$12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childNodeStateChangeListener");
            } else {
                baseDataNodeGroup$provideStateChangeListenerForChildNodes$1 = baseDataNodeGroup$provideStateChangeListenerForChildNodes$12;
            }
            baseDataNode.LJFF(baseDataNodeGroup$provideStateChangeListenerForChildNodes$1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDataNodeGroup(C1405490mZM<T> config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJIILIIL = CollectionsKt___CollectionsKt.toMutableList((Collection) config.LJIIIZ);
        this.LJIILJJIL = new ConcurrentHashMap();
        this.LJIJ = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1405700mZh
    public final BaseDataNode<T> LJIIL(String tag) {
        InterfaceC1405700mZh interfaceC1405700mZh;
        BaseDataNode<T> baseDataNodeLJIIL;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (!LJJ()) {
            return null;
        }
        Iterator<T> it = this.LJIILIIL.iterator();
        while (it.hasNext()) {
            MomentDraftDataNode momentDraftDataNode = (BaseDataNode<T>) ((BaseDataNode) it.next());
            if (Intrinsics.areEqual(momentDraftDataNode.LJJIIJZLJL(), tag)) {
                return momentDraftDataNode;
            }
            if ((momentDraftDataNode instanceof InterfaceC1405700mZh) && (interfaceC1405700mZh = (InterfaceC1405700mZh) momentDraftDataNode) != null && (baseDataNodeLJIIL = interfaceC1405700mZh.LJIIL(tag)) != null) {
                return baseDataNodeLJIIL;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0077  */
    @Override // com.bytedance.ies.ezdatanode.node.BaseDataNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIII(kotlin.coroutines.Continuation<? super java.util.List<? extends T>> r9) throws java.lang.Exception {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.bytedance.ies.ezdatanode.node.group.BaseDataNodeGroup$fetchDataReal$1
            if (r0 == 0) goto L77
            r6 = r9
            com.bytedance.ies.ezdatanode.node.group.BaseDataNodeGroup$fetchDataReal$1 r6 = (com.bytedance.ies.ezdatanode.node.group.BaseDataNodeGroup$fetchDataReal$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L77
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r5 = r6.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r2 = 0
            r4 = 1
            if (r0 == 0) goto L50
            if (r0 != r4) goto Lcb
            java.lang.Object r7 = r6.L$0
            com.bytedance.ies.ezdatanode.node.group.BaseDataNodeGroup r7 = (com.bytedance.ies.ezdatanode.node.group.BaseDataNodeGroup) r7
            kotlin.ResultKt.throwOnFailure(r5)
        L27:
            X.0ma8 r5 = (X.AbstractC1405970ma8) r5
            boolean r0 = r7.LJJ()
            r6 = 0
            if (r0 == 0) goto La1
            java.util.List<com.bytedance.ies.ezdatanode.node.BaseDataNode<T>> r0 = r7.LJIILIIL
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L3b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L7d
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.ies.ezdatanode.node.BaseDataNode r0 = (com.bytedance.ies.ezdatanode.node.BaseDataNode) r0
            boolean r0 = r0.LJIIJJI
            if (r0 == 0) goto L3b
            r3.add(r1)
            goto L3b
        L50:
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r0 = r8.LJJ()
            if (r0 != 0) goto L5e
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        L5e:
            X.0mZj<T> r1 = r8.LJIIZILJ
            if (r1 != 0) goto L68
            java.lang.String r0 = "childNodeScheduleEngine"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r1 = r2
        L68:
            java.util.List<com.bytedance.ies.ezdatanode.node.BaseDataNode<T>> r0 = r8.LJIILIIL
            r6.L$0 = r8
            r6.label = r4
            java.lang.Object r5 = r1.LIZ(r0, r6)
            if (r5 != r3) goto L75
            return r3
        L75:
            r7 = r8
            goto L27
        L77:
            com.bytedance.ies.ezdatanode.node.group.BaseDataNodeGroup$fetchDataReal$1 r6 = new com.bytedance.ies.ezdatanode.node.group.BaseDataNodeGroup$fetchDataReal$1
            r6.<init>(r8, r9)
            goto L12
        L7d:
            java.util.Iterator r3 = r3.iterator()
        L81:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L9f
            java.lang.Object r0 = r3.next()
            com.bytedance.ies.ezdatanode.node.BaseDataNode r0 = (com.bytedance.ies.ezdatanode.node.BaseDataNode) r0
            java.util.Map<java.lang.String, java.util.List<T>> r2 = r7.LJIILJJIL
            java.lang.String r1 = r0.LJJIIJZLJL()
            r0.LJIIJJI = r6
            java.util.List r0 = r0.getItems()
            java.util.concurrent.ConcurrentHashMap r2 = (java.util.concurrent.ConcurrentHashMap) r2
            r2.put(r1, r0)
            goto L81
        L9f:
            r7.LJIJ = r4
        La1:
            if (r5 == 0) goto Lc6
            boolean r0 = r5 instanceof X.C1405930ma4
            if (r0 != r4) goto Lb1
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.ies.ezdatanode.result.DataNodeFetchResult.Error<T of com.bytedance.ies.ezdatanode.node.group.BaseDataNodeGroup>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r0)
            X.0ma4 r5 = (X.C1405930ma4) r5
            java.lang.Exception r0 = r5.LIZIZ
            throw r0
        Lb1:
            boolean r0 = r5 instanceof X.C1405910ma2
            if (r0 != r4) goto Lc6
            boolean r0 = r5 instanceof X.C1405910ma2
            if (r0 == 0) goto Lc1
            X.0ma2 r5 = (X.C1405910ma2) r5
            if (r5 == 0) goto Lc1
            java.util.List<T> r0 = r5.LIZIZ
            if (r0 != 0) goto Lc5
        Lc1:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        Lc5:
            return r0
        Lc6:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        Lcb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ezdatanode.node.group.BaseDataNodeGroup.LJJIII(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
