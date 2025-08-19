package com.ss.android.ugc.aweme.player.sdk.psmv3.control;

import X.InterfaceC20108313fK;
import X.InterfaceC20110913fk;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PlayControl implements InterfaceC20108313fK {
    public final InterfaceC20110913fk LIZ;

    @Override // X.InterfaceC20108313fK
    public final void release() {
        this.LIZ.release();
    }

    public PlayControl(InterfaceC20110913fk recycler) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        this.LIZ = recycler;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005f  */
    @Override // X.InterfaceC20108313fK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C20108213fJ LIZIZ(com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3 r4, com.ss.android.ugc.playerkit.model.PrepareData r5, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener r6, kotlin.jvm.functions.Function0<kotlin.Unit> r7) {
        /*
            r3 = this;
            java.lang.String r0 = "prepareData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "clean"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = X.C20108013fH.LIZIZ(r4, r5)
            if (r0 == 0) goto L63
            if (r4 == 0) goto L4c
            X.13Z0 r1 = new X.13Z0
            java.lang.String r0 = r5.LJI
            r1.<init>(r0)
            r0 = 0
            java.lang.Object r1 = r4.LIZIZ(r0, r1)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L4c
            if (r4 == 0) goto L4c
            com.ss.android.ugc.playerkit.model.PrepareData r0 = r4.LJII
            if (r0 == 0) goto L5f
            boolean r1 = r0.LJFF(r5)
            r0 = 1
            if (r1 != r0) goto L5f
            java.lang.Boolean r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.isSamePrepareDataPrepareResume()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L5d
            boolean r0 = r4.LJIIIZ
            if (r0 != 0) goto L59
            boolean r0 = r4.LJIIJ
            if (r0 != 0) goto L59
            java.lang.String r1 = "PlayControl"
            java.lang.String r0 = "same PrepareData; doNothing， just reuse"
            X.C20108113fI.LIZIZ(r1, r0)
        L4c:
            r0 = 106(0x6a, float:1.49E-43)
            kotlin.jvm.internal.AFLambdaS398S0000000_40 r0 = kotlin.jvm.internal.AFLambdaS398S0000000_40.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS398S0000000_40 r0 = (kotlin.jvm.internal.AFLambdaS398S0000000_40) r0
            X.13fJ r0 = X.C20108713fO.LIZIZ(r4, r0)
            return r0
        L59:
            r4.LJIILLIIL()
            goto L4c
        L5d:
            if (r4 == 0) goto L4c
        L5f:
            r4.LJIILLIIL()
            goto L4c
        L63:
            X.13fk r0 = r3.LIZ
            com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3 r2 = r0.LIZIZ(r5)
            kotlin.jvm.internal.ALambdaS513S0200000_40 r1 = new kotlin.jvm.internal.ALambdaS513S0200000_40
            r0 = 44
            r1.<init>(r3, r4, r0)
            X.13fJ r0 = X.C20108713fO.LIZIZ(r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.player.sdk.psmv3.control.PlayControl.LIZIZ(com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3, com.ss.android.ugc.playerkit.model.PrepareData, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener, kotlin.jvm.functions.Function0):X.13fJ");
    }
}
