package com.ss.android.ugc.aweme.closefriends.moment3.feed.model.aweme;

import X.C1G2D;
import X.C1G2E;
import X.InterfaceC1400570mRQ;
import X.InterfaceC1400870mRu;
import X.InterfaceC2397051Ilo;
import android.net.Uri;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;
import kotlin.jvm.internal.AFLambdaS413S0000000_53;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class MomentDualImpByAweme implements InterfaceC1400870mRu, C1G2E<InterfaceC1400870mRu> {
    public final Aweme LIZ;
    public final InterfaceC1400870mRu LIZIZ;

    @Override // X.C1G2E
    public final InterfaceC1400870mRu getProxy() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1400870mRu
    public final InterfaceC1400570mRQ LIZ() {
        return (InterfaceC1400570mRQ) C1G2D.LIZ(this, AFLambdaS413S0000000_53.get$arr$(251), AFLambdaS351S0000000_53.get$arr$(BalanceExecutionNormalLow.ID));
    }

    @Override // X.InterfaceC1400870mRu
    public final Uri LJI(IMomentPost.SCENE scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return (Uri) C1G2D.LIZ(this, new ALambdaS937S0100000_53(scene, 59), new ALambdaS554S0200000_29(scene, this, 21));
    }

    public MomentDualImpByAweme(Aweme aweme, InterfaceC2397051Ilo interfaceC2397051Ilo) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
        this.LIZIZ = interfaceC2397051Ilo;
    }
}
