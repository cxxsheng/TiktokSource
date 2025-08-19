package com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.jsbpanel;

import android.os.Bundle;
import com.ss.android.ugc.aweme.share.LinkDefaultSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class EcomActivitySharePackage extends LinkDefaultSharePackage {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcomActivitySharePackage(SharePackage.Builder builder, Bundle param, JSONObject jsbConfig) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(jsbConfig, "jsbConfig");
    }
}
