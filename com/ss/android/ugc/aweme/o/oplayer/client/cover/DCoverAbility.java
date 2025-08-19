package com.ss.android.ugc.aweme.o.oplayer.client.cover;

import X.InterfaceC1684010toa;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.internal.DBaseViewAbility;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class DCoverAbility extends DBaseViewAbility<SmartImageView> implements InterfaceC1684010toa {
    @Override // X.InterfaceC1684010toa
    public final void hideCover() {
        LJLJJI(AFLambdaS383S0000000_25.get$arr$(458));
    }

    @Override // X.InterfaceC1684010toa
    public final void showCover() {
        LJLJJI(AFLambdaS383S0000000_25.get$arr$(459));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DCoverAbility(DClientConfig clientConfig) {
        super(clientConfig);
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
    }
}
