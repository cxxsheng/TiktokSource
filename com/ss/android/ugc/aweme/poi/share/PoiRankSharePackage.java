package com.ss.android.ugc.aweme.poi.share;

import X.C20689215qp;
import com.ss.android.ugc.aweme.share.LinkDefaultSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiRankSharePackage extends LinkDefaultSharePackage {
    public static final /* synthetic */ int b = 0;
    public final C20689215qp a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiRankSharePackage(SharePackage.Builder builder, C20689215qp params) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
    }
}
