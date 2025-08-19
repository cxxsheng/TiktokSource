package com.ss.android.ugc.aweme.fund.redpacket.share;

import X.C0KK5;
import com.ss.android.ugc.aweme.share.LinkDefaultSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class RedPacketSharePackage extends LinkDefaultSharePackage {
    public static final /* synthetic */ int b = 0;
    public final C0KK5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketSharePackage(SharePackage.Builder builder, C0KK5 param) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = param;
    }
}
