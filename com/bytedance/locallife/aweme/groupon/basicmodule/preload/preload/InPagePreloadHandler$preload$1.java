package com.bytedance.locallife.aweme.groupon.basicmodule.preload.preload;

import X.AbstractC974560bMJ;
import X.C781840Uex;
import X.C972830bJW;
import X.C973550bKg;
import X.C974280bLr;
import X.C974310bLu;
import X.C974340bLx;
import X.C974460bM9;
import X.C974600bMN;
import X.C974610bMO;
import X.C974760bMd;
import X.C978530bSi;
import X.InterfaceC987570bhI;
import X.RunnableC974630bMQ;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.TriggerAction;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.UtilsKt;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.precreate.PrecreateTriggerType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2LynxPreloadExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2PreHomepageApiExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2SaasFeedCacheManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS297S0300000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class InPagePreloadHandler$preload$1 implements InterfaceC987570bhI {
    public RunnableC974630bMQ a;
    public final /* synthetic */ InPagePreloadHandler b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    @Override // X.InterfaceC987570bhI
    public final void LJ(boolean z) {
    }

    @Override // X.InterfaceC987570bhI
    public final void LJJI() {
    }

    @Override // X.InterfaceC987570bhI
    public final void LIZIZ() {
        C974760bMd c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ();
        if (c974760bMdLIZ != null && c974760bMdLIZ.LJ() == 1) {
            LIZJ();
        }
    }

    @Override // X.InterfaceC987570bhI
    public final void LJJIIJZLJL() {
        RunnableC974630bMQ runnableC974630bMQ = this.a;
        if (runnableC974630bMQ != null) {
            runnableC974630bMQ.LIZ();
        }
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.b.LJ);
        if (nearbyC2FmpManagerLIZIZ != null) {
            nearbyC2FmpManagerLIZIZ.LJJJLL(this);
        }
    }

    public final void LIZJ() {
        Context context;
        Map mutableMap;
        List<C974600bMN> listLIZ;
        Context context2;
        Fragment fragment = this.b.LJFF;
        if (fragment != null && (context2 = fragment.getContext()) != null) {
            InPagePreloadHandler inPagePreloadHandler = this.b;
            C978530bSi c978530bSi = C978530bSi.LIZ;
            ALambdaS297S0300000_23 aLambdaS297S0300000_23 = new ALambdaS297S0300000_23(inPagePreloadHandler, this, context2, 1);
            c978530bSi.getClass();
            C978530bSi.LIZJ(aLambdaS297S0300000_23);
        }
        if (this.a != null) {
            return;
        }
        if (UtilsKt.LIZLLL(this.b.LJ)) {
            C972830bJW<NearbyC2SaasFeedCacheManager> c972830bJW = NearbyC2SaasFeedCacheManager.LJIJ;
            NearbyC2SaasFeedCacheManager nearbyC2SaasFeedCacheManagerLIZ = C974610bMO.LIZ(this.b.LJ);
            if (nearbyC2SaasFeedCacheManagerLIZ != null && nearbyC2SaasFeedCacheManagerLIZ.LIZLLL() && this.c && this.d) {
                LIZ(null);
                return;
            }
        }
        Fragment fragment2 = this.b.LJFF;
        if (fragment2 != null && (context = fragment2.getContext()) != null) {
            InPagePreloadHandler inPagePreloadHandler2 = this.b;
            boolean z = this.d;
            boolean z2 = this.c;
            NearbyPageType nearbyPageType = inPagePreloadHandler2.LJ;
            PreloadedCachePool preloadedCachePool = C974340bLx.LIZLLL;
            synchronized (preloadedCachePool) {
                Map<C974310bLu, Integer> mapLIZ = preloadedCachePool.LIZ(new C974280bLr(context, nearbyPageType));
                if (mapLIZ != null) {
                    mutableMap = MapsKt__MapsKt.toMutableMap(mapLIZ);
                } else {
                    mutableMap = null;
                }
                listLIZ = UtilsKt.LIZ(nearbyPageType, new LinkedHashMap());
                CollectionsKt__MutableCollectionsKt.removeAll((List) listLIZ, (Function1) new ALambdaS907S0100000_23(mutableMap, (Map<String, ? extends Object>) 27));
            }
            if (z) {
                CollectionsKt__MutableCollectionsKt.removeAll((List) listLIZ, (Function1) AFLambdaS381S0000000_23.get$arr$(37));
            }
            if (z2) {
                CollectionsKt__MutableCollectionsKt.removeAll((List) listLIZ, (Function1) AFLambdaS381S0000000_23.get$arr$(38));
            }
            if (((ArrayList) listLIZ).isEmpty()) {
                LIZ(null);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("进入团购页剩余预加载的卡片：");
            sb.append(listLIZ);
            UtilsKt.LJFF(StringBuilderCache.release(sb));
            LIZ(listLIZ);
            this.a = new RunnableC974630bMQ(context, inPagePreloadHandler2.LJ, listLIZ, TriggerAction.INPAGE, preloadedCachePool);
            C974760bMd c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ();
            if (c974760bMdLIZ != null && c974760bMdLIZ.LJIL() == 1) {
                RunnableC974630bMQ runnableC974630bMQ = this.a;
                if (runnableC974630bMQ != null) {
                    runnableC974630bMQ.LIZIZ();
                    return;
                }
                return;
            }
            RunnableC974630bMQ runnableC974630bMQ2 = this.a;
            if (runnableC974630bMQ2 == null) {
                return;
            }
            runnableC974630bMQ2.LIZJ();
        }
    }

    public final void LIZ(List<C974600bMN> list) {
        PrecreateTriggerType precreateTriggerType = PrecreateTriggerType.ENTER_PAGE;
        C781840Uex c781840Uex = new C781840Uex();
        InPagePreloadHandler inPagePreloadHandler = this.b;
        c781840Uex.LIZIZ(NearbyPageType.class, inPagePreloadHandler.LJ);
        c781840Uex.LIZIZ(List.class, list);
        c781840Uex.LIZIZ(Fragment.class, inPagePreloadHandler.LJFF);
        AbstractC974560bMJ abstractC974560bMJLIZ = C974460bM9.LIZ(precreateTriggerType, c781840Uex);
        if (abstractC974560bMJLIZ.LIZ()) {
            abstractC974560bMJLIZ.LIZIZ();
        }
    }

    @Override // X.InterfaceC987570bhI
    public final void LJIIIIZZ(String area, boolean z) {
        Intrinsics.checkNotNullParameter(area, "area");
    }

    public InPagePreloadHandler$preload$1(InPagePreloadHandler inPagePreloadHandler, boolean z, boolean z2) {
        C974760bMd c974760bMdLIZ;
        this.b = inPagePreloadHandler;
        this.c = z;
        this.d = z2;
        if (!NearbyC2PreHomepageApiExp.LIZIZ() && (c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ()) != null && c974760bMdLIZ.LJ() == 1) {
            return;
        }
        LIZJ();
    }
}
