package com.ss.android.ugc.pendant_base.playlet_incentive;

import X.C1129430fO6;
import X.C1134430fWA;
import X.C1690660tzJ;
import X.C779860Ubl;
import X.InterfaceC1129440fO7;
import X.InterfaceC1659530tB6;
import Y.AObserverS255S0100000_25;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import java.util.concurrent.ArrayBlockingQueue;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PlayletInnerAdComponent extends AbsFeedComponent {
    public final InterfaceC1129440fO7 j;
    public int k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f14061m;
    public ArrayBlockingQueue<String> n;
    public int o;
    public float p;
    public final AObserverS255S0100000_25 q;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PlayletInnerAdComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        C779860Ubl.LIZ("PlayletInnerAdComponent", "onDestroy");
        this.l = null;
        C1134430fWA.LIZ.getClass();
        C1134430fWA.LJJIFFI.removeObserver(this.q);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletInnerAdComponent(InterfaceC1659530tB6 feedContext) {
        InterfaceC1129440fO7 interfaceC1129440fO7;
        IVideoPendant iVideoPendantLIZIZ;
        C1129430fO6 pendantPipelineConfig;
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
        if (iPendantFactoryLJII != null && (iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ()) != null && (pendantPipelineConfig = iVideoPendantLIZIZ.getPendantPipelineConfig()) != null) {
            interfaceC1129440fO7 = pendantPipelineConfig.LIZJ;
        } else {
            interfaceC1129440fO7 = null;
        }
        this.j = interfaceC1129440fO7;
        this.n = new ArrayBlockingQueue<>(5);
        this.q = new AObserverS255S0100000_25(this, 10);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJZ(float r5) {
        /*
            r4 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setSpeedRate: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "PlayletInnerAdComponent"
            X.C779860Ubl.LIZJ(r0, r1)
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            r3 = 1
            if (r0 <= 0) goto L3d
            X.0fWA r0 = X.C1134430fWA.LIZ
            r0.getClass()
            X.C1134430fWA.LIZIZ = r3
        L23:
            r4.f14061m = r3
        L25:
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            r2 = 0
            if (r0 == 0) goto L2b
            r3 = 0
        L2b:
            java.lang.String r1 = "default"
            if (r3 == 0) goto L42
            boolean r0 = r4.f14061m
            if (r0 == 0) goto L3c
            X.0fO7 r0 = r4.j
            if (r0 == 0) goto L3a
            r0.LJIIJ(r5, r1)
        L3a:
            r4.f14061m = r2
        L3c:
            return
        L3d:
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 >= 0) goto L25
            goto L23
        L42:
            X.0fO7 r0 = r4.j
            if (r0 == 0) goto L49
            r0.LJIIJ(r5, r1)
        L49:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant_base.playlet_incentive.PlayletInnerAdComponent.LJJZ(float):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        String aid;
        float fLJIJJ;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePauseP, lastAid = ");
        sb.append(this.l);
        sb.append(", currentAweme = ");
        Aweme currentAweme = getCurrentAweme();
        String aid2 = null;
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        Log.i("PlayletInnerAdComponent", StringBuilderCache.release(sb));
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 != null) {
            aid2 = currentAweme2.getAid();
        }
        this.l = aid2;
        ArrayBlockingQueue<String> arrayBlockingQueue = new ArrayBlockingQueue<>(5);
        C1134430fWA c1134430fWA = C1134430fWA.LIZ;
        c1134430fWA.getClass();
        arrayBlockingQueue.addAll(C1134430fWA.LJJI);
        this.n = arrayBlockingQueue;
        this.o = this.k;
        InterfaceC1129440fO7 interfaceC1129440fO7 = this.j;
        if (interfaceC1129440fO7 != null) {
            fLJIJJ = interfaceC1129440fO7.LJIJJ();
        } else {
            fLJIJJ = 1.0f;
        }
        this.p = fLJIJJ;
        c1134430fWA.getClass();
        C1134430fWA.LJJI.clear();
        this.k = 0;
        LJJZ(1.0f);
        C779860Ubl.LIZ("PlayletInnerAdComponent", "handlePauseP");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        String aid;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleResumeP, lastAid = ");
        sb.append(this.l);
        sb.append(", currentAweme = ");
        Aweme currentAweme = getCurrentAweme();
        String aid2 = null;
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        Log.i("PlayletInnerAdComponent", StringBuilderCache.release(sb));
        String str = this.l;
        if (str != null) {
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 != null) {
                aid2 = currentAweme2.getAid();
            }
            if (Intrinsics.areEqual(str, aid2)) {
                C1134430fWA c1134430fWA = C1134430fWA.LIZ;
                ArrayBlockingQueue<String> arrayBlockingQueue = new ArrayBlockingQueue<>(5);
                arrayBlockingQueue.addAll(this.n);
                c1134430fWA.getClass();
                C1134430fWA.LJJI = arrayBlockingQueue;
                this.k = this.o;
                LJJZ(this.p);
            }
        }
        C779860Ubl.LIZ("PlayletInnerAdComponent", "handleResumeP");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0099  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(int r9) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant_base.playlet_incentive.PlayletInnerAdComponent.onPageSelected(int):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        C1134430fWA.LIZ.getClass();
        C1134430fWA.LJJIFFI.observeForever(this.q);
    }
}
