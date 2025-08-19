package com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share;

import X.C595230NGc;
import android.os.Bundle;
import com.ss.android.ugc.aweme.share.LinkDefaultSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AnchorV3GoodSharePackage extends LinkDefaultSharePackage {
    public static final C595230NGc b = new Object() { // from class: X.0NGc
    };
    public final Bundle a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorV3GoodSharePackage(SharePackage.Builder builder, Bundle param) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = param;
    }
}
