package com.bytedance.locallife.aweme.groupon.basicmodule.preload.preload;

import X.AbstractC974570bMK;
import X.C1001530c3o;
import X.C781840Uex;
import X.C974760bMd;
import androidx.fragment.app.Fragment;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.UtilsKt;
import com.bytedance.locallife.aweme.groupon.bizmodule.opt.NearbyUndertakePerfOptManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2LynxPreloadExp;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.experiment.GrouponPythiaPerfMarkExperiment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Lazy;

/* loaded from: classes17.dex */
public final class InPagePreloadHandler extends AbstractC974570bMK {
    public final NearbyPageType LJ;
    public final Fragment LJFF;

    @Override // X.AbstractC974570bMK
    public final boolean LIZ() {
        C1001530c3o c1001530c3o;
        if (!this.LIZLLL) {
            return false;
        }
        if (GrouponPythiaPerfMarkExperiment.LIZ("mall_lynx_preload")) {
            Lazy lazy = UtilsKt.LIZ;
            return false;
        }
        NearbyUndertakePerfOptManager nearbyUndertakePerfOptManagerLIZ = NearbyUndertakePerfOptManager.Companion.LIZ(this.LJ);
        if (nearbyUndertakePerfOptManagerLIZ != null && (c1001530c3o = nearbyUndertakePerfOptManagerLIZ.LJII) != null && c1001530c3o.LIZLLL()) {
            Lazy lazy2 = UtilsKt.LIZ;
            return false;
        }
        C974760bMd c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ();
        if (c974760bMdLIZ != null && c974760bMdLIZ.LJIILIIL() == 1) {
            return true;
        }
        Lazy lazy3 = UtilsKt.LIZ;
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // X.AbstractC974570bMK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r6 = this;
            kotlin.Lazy r0 = com.bytedance.locallife.aweme.groupon.basicmodule.preload.UtilsKt.LIZ
            com.bytedance.locallife.aweme.groupon.basicmodule.preload.PreloadMediator r0 = r6.LIZIZ
            com.bytedance.locallife.aweme.groupon.basicmodule.preload.preload.PreloadTriggerType r2 = com.bytedance.locallife.aweme.groupon.basicmodule.preload.preload.PreloadTriggerType.APP_COLD_START
            boolean r0 = r0.LIZ(r2)
            java.lang.String r1 = "triggerType"
            if (r0 == 0) goto L2e
            com.bytedance.locallife.aweme.groupon.basicmodule.preload.PreloadMediator r0 = r6.LIZIZ
            r0.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
            java.util.List<X.0bMg> r0 = r0.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        L1e:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L4e
            java.lang.Object r0 = r1.next()
            X.0bMg r0 = (X.InterfaceC974790bMg) r0
            r0.LIZIZ(r2)
            goto L1e
        L2e:
            com.bytedance.locallife.aweme.groupon.basicmodule.preload.PreloadMediator r0 = r6.LIZIZ
            r0.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
            java.util.List<X.0bMg> r0 = r0.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        L3e:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L4e
            java.lang.Object r0 = r1.next()
            X.0bMg r0 = (X.InterfaceC974790bMg) r0
            r0.LIZ(r2)
            goto L3e
        L4e:
            r5 = 1
            r6.LIZJ = r5
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.LJ
            boolean r0 = com.bytedance.locallife.aweme.groupon.basicmodule.preload.UtilsKt.LIZLLL(r0)
            if (r0 == 0) goto Lc0
            X.0bJW<com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2SaasFeedCacheManager> r0 = com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2SaasFeedCacheManager.LJIJ
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.LJ
            com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2SaasFeedCacheManager r0 = X.C974610bMO.LIZ(r0)
            if (r0 == 0) goto Lbe
            boolean r0 = r0.LJI()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L6b:
            r3 = 0
            if (r0 == 0) goto Lbc
            boolean r4 = r0.booleanValue()
        L72:
            X.0bJW<com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedPreloadManager> r0 = com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedPreloadManager.f8721O
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.LJ
            com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedPreloadManager r0 = X.C974770bMe.LIZ(r0)
            if (r0 == 0) goto Lba
            boolean r1 = r0.LJII(r3)
        L80:
            if (r4 != 0) goto Lad
            if (r1 != 0) goto Lad
            r2 = 0
        L85:
            boolean r0 = X.C974780bMf.LIZ
            if (r0 == 0) goto L8b
            if (r4 != 0) goto La2
        L8b:
            if (r1 != 0) goto La2
            r5 = 0
        L8e:
            r3 = r5
        L8f:
            X.0bJW<com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager> r0 = com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager.LJJLIIIJJI
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.LJ
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager r1 = X.C973550bKg.LIZIZ(r0)
            if (r1 == 0) goto La1
            com.bytedance.locallife.aweme.groupon.basicmodule.preload.preload.InPagePreloadHandler$preload$1 r0 = new com.bytedance.locallife.aweme.groupon.basicmodule.preload.preload.InPagePreloadHandler$preload$1
            r0.<init>(r6, r2, r3)
            r1.LIZIZ(r0)
        La1:
            return
        La2:
            X.0buJ r0 = X.C995620buH.LIZ
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.LJ
            boolean r0 = X.C995620buH.LJIILIIL(r0)
            if (r0 == 0) goto L8e
            goto L8f
        Lad:
            r2 = 1
            X.0buJ r0 = X.C995620buH.LIZ
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.LJ
            boolean r0 = X.C995620buH.LJIILJJIL(r0)
            if (r0 == 0) goto L85
            r2 = 0
            goto L85
        Lba:
            r1 = 0
            goto L80
        Lbc:
            r4 = 0
            goto L72
        Lbe:
            r0 = 0
            goto L6b
        Lc0:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L6b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.basicmodule.preload.preload.InPagePreloadHandler.LIZIZ():void");
    }

    public InPagePreloadHandler(C781840Uex c781840Uex) {
        Fragment fragment;
        NearbyPageType nearbyPageType;
        this.LJ = (c781840Uex == null || (nearbyPageType = (NearbyPageType) c781840Uex.LIZ(NearbyPageType.class)) == null) ? NearbyPageType.TAB_GROUP_BUY : nearbyPageType;
        if (c781840Uex != null) {
            fragment = (Fragment) c781840Uex.LIZ(Fragment.class);
        } else {
            fragment = null;
        }
        this.LJFF = fragment;
    }
}
