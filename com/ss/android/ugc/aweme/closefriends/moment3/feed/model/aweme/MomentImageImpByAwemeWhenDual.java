package com.ss.android.ugc.aweme.closefriends.moment3.feed.model.aweme;

import X.C1G2D;
import X.InterfaceC1400700mRd;
import X.InterfaceC2397051Ilo;
import android.net.Uri;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class MomentImageImpByAwemeWhenDual extends MomentImageImpByAweme {
    public final Aweme LIZJ;
    public final InterfaceC1400700mRd LIZLLL;

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.aweme.MomentImageImpByAweme
    /* renamed from: LIZ */
    public final InterfaceC1400700mRd getProxy() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.aweme.MomentImageImpByAweme, X.C1G2E
    public final InterfaceC1400700mRd getProxy() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.aweme.MomentImageImpByAweme, X.InterfaceC1400700mRd
    public final Uri LJ(IMomentPost.SCENE scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return (Uri) C1G2D.LIZ(this, new ALambdaS937S0100000_53(scene, 61), new ALambdaS554S0200000_29(scene, this, 23));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentImageImpByAwemeWhenDual(Aweme aweme, InterfaceC2397051Ilo interfaceC2397051Ilo) {
        super(aweme, interfaceC2397051Ilo);
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZJ = aweme;
        this.LIZLLL = interfaceC2397051Ilo;
    }
}
