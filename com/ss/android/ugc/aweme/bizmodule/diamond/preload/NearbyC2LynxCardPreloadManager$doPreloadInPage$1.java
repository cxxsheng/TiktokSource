package com.ss.android.ugc.aweme.bizmodule.diamond.preload;

import X.C1748690vUu;
import X.C972830bJW;
import X.C973550bKg;
import X.C974760bMd;
import X.InterfaceC987570bhI;
import X.RunnableC974840bMl;
import X.RunnableC974870bMo;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2LynxPreloadExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2PreHomepageApiExp;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2LynxCardPreloadManager$doPreloadInPage$1 implements InterfaceC987570bhI {
    public RunnableC974870bMo a;
    public RunnableC974840bMl b;
    public RunnableC974870bMo c;
    public final /* synthetic */ NearbyPageType d;
    public final /* synthetic */ Fragment e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean g;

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
        RunnableC974870bMo runnableC974870bMo = this.a;
        if (runnableC974870bMo != null) {
            runnableC974870bMo.LIZ();
        }
        RunnableC974840bMl runnableC974840bMl = this.b;
        if (runnableC974840bMl != null) {
            runnableC974840bMl.j = true;
            synchronized (runnableC974840bMl.c) {
                runnableC974840bMl.c.clear();
            }
        }
        C974760bMd c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ();
        if (c974760bMdLIZ != null && c974760bMdLIZ.LIZLLL() == 1) {
            return;
        }
        RunnableC974870bMo runnableC974870bMo2 = this.c;
        if (runnableC974870bMo2 != null) {
            runnableC974870bMo2.LIZ();
        }
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.d);
        if (nearbyC2FmpManagerLIZIZ == null) {
            return;
        }
        nearbyC2FmpManagerLIZIZ.LJJJLL(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager$doPreloadInPage$1.LIZJ():void");
    }

    @Override // X.InterfaceC987570bhI
    public final void LJ(boolean z) {
        C974760bMd c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ();
        if (c974760bMdLIZ != null && c974760bMdLIZ.LIZLLL() == 1 && !z) {
            RunnableC974870bMo runnableC974870bMo = this.c;
            if (runnableC974870bMo != null) {
                runnableC974870bMo.LIZ();
            }
            C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
            NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.d);
            if (nearbyC2FmpManagerLIZIZ != null) {
                nearbyC2FmpManagerLIZIZ.LJJJLL(this);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.util.List<X.C974920bMt> r15) {
        /*
            Method dump skipped, instructions count: 661
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager$doPreloadInPage$1.LIZ(java.util.List):void");
    }

    @Override // X.InterfaceC987570bhI
    public final void LJIIIIZZ(String area, boolean z) {
        C974760bMd c974760bMdLIZ;
        Context context;
        Intrinsics.checkNotNullParameter(area, "area");
        if (z && Intrinsics.areEqual(area, ProfileManager.VERSION) && this.c == null && (c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ()) != null && c974760bMdLIZ.LJIIJJI() == 1) {
            NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
            if (C1748690vUu.LIZIZ(NearbyC2LynxCardPreloadManager.LJIILIIL(this.d)) && (context = this.e.getContext()) != null) {
                Fragment fragment = this.e;
                NearbyPageType nearbyPageType = this.d;
                NearbyC2LynxCardPreloadManager.LJ(fragment, nearbyPageType);
                List listLIZLLL = NearbyC2LynxCardPreloadManager.LIZLLL(context, nearbyPageType, false, false);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("缓存直出渲染完成后需要预加载的卡片：");
                sb.append(listLIZLLL);
                NearbyC2LynxCardPreloadManager.LJIILL(StringBuilderCache.release(sb));
                if (C1748690vUu.LIZIZ(listLIZLLL)) {
                    RunnableC974870bMo runnableC974870bMo = new RunnableC974870bMo(context, nearbyPageType, listLIZLLL, TriggerAction.INPAGE);
                    this.c = runnableC974870bMo;
                    runnableC974870bMo.LIZJ();
                }
            }
        }
    }

    public NearbyC2LynxCardPreloadManager$doPreloadInPage$1(NearbyPageType nearbyPageType, Fragment fragment, boolean z, boolean z2) {
        C974760bMd c974760bMdLIZ;
        this.d = nearbyPageType;
        this.e = fragment;
        this.f = z;
        this.g = z2;
        if (!NearbyC2PreHomepageApiExp.LIZIZ() && (c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ()) != null && c974760bMdLIZ.LJ() == 1) {
            return;
        }
        LIZJ();
    }
}
