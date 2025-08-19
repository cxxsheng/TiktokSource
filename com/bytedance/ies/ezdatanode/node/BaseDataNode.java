package com.bytedance.ies.ezdatanode.node;

import X.AbstractC1405970ma8;
import X.C1402430mUQ;
import X.C1405470mZK;
import X.C1405630mZa;
import X.C1405640mZb;
import X.C1405740mZl;
import X.C1405780mZp;
import X.C1405800mZr;
import X.C1405810mZs;
import X.C1405960ma7;
import X.InterfaceC1405550mZS;
import X.InterfaceC1405660mZd;
import X.InterfaceC1405840mZv;
import X.InterfaceC1405900ma1;
import X.InterfaceC1405950ma6;
import X.InterfaceC1406000maB;
import X.InterfaceC1406050maG;
import X.InterfaceC1406080maJ;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.ies.ezdatanode.data.DataNodeMutationType;
import com.bytedance.ies.ezdatanode.node.BaseDataNode;
import com.bytedance.ies.ezdatanode.node.BaseDataNode$doInit$4$onDataChange$1;
import com.bytedance.ies.ezdatanode.state.DataNodeState;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes24.dex */
public abstract class BaseDataNode<T> implements InterfaceC1405550mZS<T> {
    public final C1405470mZK<T> LIZ;
    public volatile boolean LIZIZ;
    public String LIZJ;
    public InterfaceC1406080maJ LIZLLL;
    public final List<T> LJ;
    public C1405740mZl LJFF;
    public final InterfaceC1405950ma6<T> LJI;
    public final boolean LJII;
    public final InterfaceC1406000maB<T> LJIIIIZZ;
    public final InterfaceC1405660mZd<T> LJIIIZ;
    public final long LJIIJ;
    public boolean LJIIJJI;
    public final boolean LJIIL;

    public abstract Object LJJIII(Continuation<? super List<? extends T>> continuation);

    public boolean LJJIJ() {
        return false;
    }

    public final String LJJIIJZLJL() {
        String str = this.LIZJ;
        if (str == null) {
            String strLJJIIJ = LJJIIJ();
            this.LIZJ = strLJJIIJ;
            return strLJJIIJ;
        }
        return str;
    }

    public InterfaceC1406080maJ LJJIJIL() {
        return new C1405800mZr(LJJIIJZLJL());
    }

    public final boolean LJJ() {
        boolean z;
        if (!this.LIZIZ) {
            synchronized (this) {
                if (!this.LIZIZ) {
                    LJJIIZ();
                }
                z = this.LIZIZ;
            }
            return z;
        }
        return true;
    }

    public String LJJIIJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DefaultNodeTag_");
        sb.append(SystemClock.elapsedRealtime());
        return StringBuilderCache.release(sb);
    }

    public final void LJJIIZ() {
        if (this.LIZIZ) {
            return;
        }
        synchronized (this) {
            if (this.LIZIZ) {
                return;
            }
            this.LIZIZ = true;
            LJJIFFI();
        }
    }

    public InterfaceC1405840mZv<T> LJJIJIIJIL() {
        C1405810mZs c1405810mZs = new C1405810mZs(this.LJ, this.LJIIIIZZ);
        if (this.LJII) {
            return new C1405780mZp(c1405810mZs, this.LJIIIIZZ);
        }
        return c1405810mZs;
    }

    @Override // X.InterfaceC1405990maA
    public final void finish() {
        if (!LJJ()) {
            return;
        }
        InterfaceC1406080maJ interfaceC1406080maJ = this.LIZLLL;
        if (interfaceC1406080maJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nodeStateDelegate");
            interfaceC1406080maJ = null;
        }
        interfaceC1406080maJ.finish();
    }

    @Override // X.InterfaceC1405710mZi
    public final List<T> getItems() {
        if (!LJJ()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        C1405740mZl c1405740mZl = this.LJFF;
        if (c1405740mZl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataOperatorDelegate");
            c1405740mZl = null;
        }
        return c1405740mZl.getItems();
    }

    @Override // X.InterfaceC1405990maA
    public final boolean isFinished() {
        if (!LJJ()) {
            return false;
        }
        InterfaceC1406080maJ interfaceC1406080maJ = this.LIZLLL;
        if (interfaceC1406080maJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nodeStateDelegate");
            interfaceC1406080maJ = null;
        }
        return interfaceC1406080maJ.isFinished();
    }

    @Override // X.InterfaceC1405990maA
    public final boolean isIdle() {
        if (!LJJ()) {
            return false;
        }
        InterfaceC1406080maJ interfaceC1406080maJ = this.LIZLLL;
        if (interfaceC1406080maJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nodeStateDelegate");
            interfaceC1406080maJ = null;
        }
        return interfaceC1406080maJ.isIdle();
    }

    @Override // X.InterfaceC1405990maA
    public final boolean isLoading() {
        if (!LJJ()) {
            return false;
        }
        InterfaceC1406080maJ interfaceC1406080maJ = this.LIZLLL;
        if (interfaceC1406080maJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nodeStateDelegate");
            interfaceC1406080maJ = null;
        }
        return interfaceC1406080maJ.isLoading();
    }

    @Override // X.InterfaceC1405990maA
    public void reset() {
        if (!LJJ()) {
            return;
        }
        InterfaceC1406080maJ interfaceC1406080maJ = this.LIZLLL;
        if (interfaceC1406080maJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nodeStateDelegate");
            interfaceC1406080maJ = null;
        }
        interfaceC1406080maJ.reset();
    }

    @Override // X.InterfaceC1405710mZi
    public final int size() {
        if (!LJJ()) {
            return 0;
        }
        C1405740mZl c1405740mZl = this.LJFF;
        if (c1405740mZl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataOperatorDelegate");
            c1405740mZl = null;
        }
        return c1405740mZl.size();
    }

    public void LJJIFFI() {
        this.LIZLLL = LJJIJIL();
        C1405740mZl c1405740mZl = new C1405740mZl(LJJIJIIJIL(), LJJIIJZLJL());
        this.LJFF = c1405740mZl;
        c1405740mZl.LJIJJ(this.LJIIIZ);
        Iterator it = ((ArrayList) this.LIZ.LJII).iterator();
        while (true) {
            C1405740mZl c1405740mZl2 = null;
            if (!it.hasNext()) {
                break;
            }
            InterfaceC1405900ma1<T> interfaceC1405900ma1 = (InterfaceC1405900ma1) it.next();
            C1405740mZl c1405740mZl3 = this.LJFF;
            if (c1405740mZl3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataOperatorDelegate");
            } else {
                c1405740mZl2 = c1405740mZl3;
            }
            c1405740mZl2.LJIJJ(interfaceC1405900ma1);
        }
        InterfaceC1406080maJ interfaceC1406080maJ = this.LIZLLL;
        if (interfaceC1406080maJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nodeStateDelegate");
            interfaceC1406080maJ = null;
        }
        interfaceC1406080maJ.LJFF(this.LJIIIZ);
        Iterator it2 = ((ArrayList) this.LIZ.LJIIIIZZ).iterator();
        while (it2.hasNext()) {
            InterfaceC1406050maG interfaceC1406050maG = (InterfaceC1406050maG) it2.next();
            InterfaceC1406080maJ interfaceC1406080maJ2 = this.LIZLLL;
            if (interfaceC1406080maJ2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nodeStateDelegate");
                interfaceC1406080maJ2 = null;
            }
            interfaceC1406080maJ2.LJFF(interfaceC1406050maG);
        }
        InterfaceC1406080maJ interfaceC1406080maJ3 = this.LIZLLL;
        if (interfaceC1406080maJ3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nodeStateDelegate");
            interfaceC1406080maJ3 = null;
        }
        interfaceC1406080maJ3.LJFF(new InterfaceC1406050maG(this) { // from class: X.0mZz
            public final /* synthetic */ BaseDataNode<T> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC1406050maG
            public final void LIZ(String tag, DataNodeState prevState, DataNodeState curState) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(prevState, "prevState");
                Intrinsics.checkNotNullParameter(curState, "curState");
                if (Intrinsics.areEqual(tag, this.LIZ.LJJIIJZLJL()) && prevState == DataNodeState.FINISHED) {
                    BaseDataNode<T> baseDataNode = this.LIZ;
                    if (baseDataNode.LJJ()) {
                        baseDataNode.LJJI(DataNodeMutationType.RESET);
                    }
                }
            }
        });
        if (this.LJII) {
            C1405740mZl c1405740mZl4 = this.LJFF;
            if (c1405740mZl4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataOperatorDelegate");
                c1405740mZl4 = null;
            }
            c1405740mZl4.LJIJJ(new InterfaceC1405900ma1<T>(this) { // from class: X.0mZt
                public final /* synthetic */ BaseDataNode<T> LIZ;

                @Override // X.InterfaceC1405900ma1
                public final boolean LIZJ() {
                    return false;
                }

                @Override // X.InterfaceC1405900ma1
                public final void LJIIJ(String tag, C1405940ma5 dataChangeException) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(dataChangeException, "dataChangeException");
                }

                {
                    this.LIZ = this;
                }

                @Override // X.InterfaceC1405900ma1
                public final void LJI(String tag, C1405640mZb dataChangeResult) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(dataChangeResult, "dataChangeResult");
                    if (!Intrinsics.areEqual(tag, this.LIZ.LJJIIJZLJL())) {
                        return;
                    }
                    DataNodeMutationType reason = dataChangeResult.getReason();
                    Intrinsics.checkNotNullParameter(reason, "<this>");
                    int i = C1405870mZy.LIZ[reason.ordinal()];
                    if (i == 4 || i == 11) {
                        return;
                    }
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new BaseDataNode$doInit$4$onDataChange$1(this.LIZ, dataChangeResult, null), 2, null);
                }
            });
            InterfaceC1405950ma6<T> interfaceC1405950ma6 = this.LJI;
            if (interfaceC1405950ma6 != null) {
                interfaceC1405950ma6.LIZJ(LJJIIJZLJL());
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new BaseDataNode$doInit$5(this, null), 2, null);
            }
        }
    }

    @Override // X.InterfaceC1405990maA
    public final void LJFF(InterfaceC1406050maG listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!LJJ()) {
            return;
        }
        InterfaceC1406080maJ interfaceC1406080maJ = this.LIZLLL;
        if (interfaceC1406080maJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nodeStateDelegate");
            interfaceC1406080maJ = null;
        }
        interfaceC1406080maJ.LJFF(listener);
    }

    @Override // X.InterfaceC1405710mZi
    public final boolean LJIILLIIL(C1402430mUQ c1402430mUQ) {
        DataNodeMutationType type = DataNodeMutationType.REMOVE;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!LJJ()) {
            return false;
        }
        C1405740mZl c1405740mZl = this.LJFF;
        if (c1405740mZl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataOperatorDelegate");
            c1405740mZl = null;
        }
        return c1405740mZl.LJIIZILJ(c1402430mUQ, type);
    }

    @Override // X.InterfaceC1405550mZS
    public final void LJIJJ(InterfaceC1405900ma1<T> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!LJJ()) {
            return;
        }
        C1405740mZl c1405740mZl = this.LJFF;
        if (c1405740mZl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataOperatorDelegate");
            c1405740mZl = null;
        }
        c1405740mZl.LJIJJ(listener);
    }

    public final void LJJI(DataNodeMutationType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C1405740mZl c1405740mZl = this.LJFF;
        if (c1405740mZl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataOperatorDelegate");
            c1405740mZl = null;
        }
        c1405740mZl.getClass();
        c1405740mZl.LJJ(type);
    }

    @Override // X.InterfaceC1405710mZi
    public final int indexOf(T t2) {
        if (!LJJ()) {
            return -1;
        }
        C1405740mZl c1405740mZl = this.LJFF;
        if (c1405740mZl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataOperatorDelegate");
            c1405740mZl = null;
        }
        return c1405740mZl.indexOf(t2);
    }

    @Override // X.InterfaceC1405550mZS
    public final Object LJIILL(Continuation<? super AbstractC1405970ma8<T>> continuation) {
        if (!LJJ()) {
            return new C1405960ma7("node not init");
        }
        if (!isIdle()) {
            return new C1405960ma7("invalid node state");
        }
        return LJJII(false, continuation);
    }

    public BaseDataNode(C1405470mZK<T> config) {
        boolean z;
        long jLongValue;
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZJ = config.LIZ;
        List<T> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        this.LJ = listSynchronizedList;
        InterfaceC1405950ma6<T> interfaceC1405950ma6 = config.LIZJ;
        if (interfaceC1405950ma6 != null) {
            interfaceC1405950ma6.LIZLLL(config.LIZIZ);
        } else {
            interfaceC1405950ma6 = null;
        }
        this.LJI = interfaceC1405950ma6;
        if (config.LIZIZ.LIZ && interfaceC1405950ma6 != null) {
            z = true;
        } else {
            z = false;
        }
        this.LJII = z;
        this.LJIIIIZZ = config.LIZLLL;
        InterfaceC1405660mZd<T> interfaceC1405660mZd = config.LJ;
        this.LJIIIZ = interfaceC1405660mZd == null ? new C1405630mZa<>() : interfaceC1405660mZd;
        Long l = config.LJFF;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        }
        this.LJIIJ = jLongValue;
        this.LJIIL = config.LJI;
    }

    @Override // X.InterfaceC1405710mZi
    public final boolean LJIJJLI(int i, C1402430mUQ c1402430mUQ) {
        return LJJIIZI(i, c1402430mUQ, DataNodeMutationType.INSERT);
    }

    @Override // X.InterfaceC1405710mZi
    public final boolean LJIILJJIL(List<? extends T> dataList, boolean z) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        return LJIIIZ(dataList, DataNodeMutationType.REMOVE, z);
    }

    public final void LJJIJIIJI(String tag, C1405640mZb<T> dataChangeResult) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(dataChangeResult, "dataChangeResult");
        this.LJIIJJI = true;
        C1405740mZl c1405740mZl = this.LJFF;
        if (c1405740mZl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataOperatorDelegate");
            c1405740mZl = null;
        }
        c1405740mZl.LJI(tag, dataChangeResult);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cd A[Catch: all -> 0x0122, Exception -> 0x0124, TryCatch #11 {Exception -> 0x0124, all -> 0x0122, blocks: (B:46:0x00bb, B:48:0x00c3, B:50:0x00c9, B:52:0x00cd, B:53:0x00d1, B:54:0x00d4), top: B:135:0x00bb }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x014b A[Catch: all -> 0x0194, TryCatch #4 {all -> 0x0194, blocks: (B:79:0x012e, B:81:0x014b, B:82:0x014f), top: B:131:0x012e }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x018a  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v20, types: [int] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJII(boolean r20, kotlin.coroutines.Continuation<? super X.AbstractC1405970ma8<T>> r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ezdatanode.node.BaseDataNode.LJJII(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean LJJIIZI(int i, C1402430mUQ c1402430mUQ, DataNodeMutationType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!LJJ()) {
            return false;
        }
        C1405740mZl c1405740mZl = this.LJFF;
        if (c1405740mZl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataOperatorDelegate");
            c1405740mZl = null;
        }
        c1405740mZl.getClass();
        return c1405740mZl.LJJI(i, c1402430mUQ, type);
    }

    public final boolean LJIIIZ(List<? extends T> dataList, DataNodeMutationType type, boolean z) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!LJJ()) {
            return false;
        }
        C1405740mZl c1405740mZl = this.LJFF;
        if (c1405740mZl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataOperatorDelegate");
            c1405740mZl = null;
        }
        return c1405740mZl.LJIIIZ(dataList, type, z);
    }
}
