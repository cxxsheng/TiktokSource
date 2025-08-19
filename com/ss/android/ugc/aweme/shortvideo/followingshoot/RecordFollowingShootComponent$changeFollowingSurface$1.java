package com.ss.android.ugc.aweme.shortvideo.followingshoot;

import X.C2274291DtI;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.vesdk.listener.VERetCallback;
import kotlin.jvm.internal.ALambdaS847S0100000_16;

/* loaded from: classes9.dex */
public final class RecordFollowingShootComponent$changeFollowingSurface$1 implements VERetCallback {
    public final /* synthetic */ RecordFollowingShootComponent LIZ;

    public RecordFollowingShootComponent$changeFollowingSurface$1(RecordFollowingShootComponent recordFollowingShootComponent) {
        this.LIZ = recordFollowingShootComponent;
    }

    @Override // com.ss.android.vesdk.listener.RetCallback
    public final void onDone(int i) {
        MapModeKtxKt.runOnUiThread(C2274291DtI.LJFF(this.LIZ), 0L, new ALambdaS847S0100000_16(this.LIZ, 501));
    }
}
