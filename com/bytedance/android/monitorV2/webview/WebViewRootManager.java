package com.bytedance.android.monitorV2.webview;

import X.C1GXP;
import android.net.Uri;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class WebViewRootManager {
    public final String LIZ;
    public final Lazy LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public WebViewRootManager() {
        this("");
    }

    public final LinkedBlockingDeque<String> LIZIZ() {
        return (LinkedBlockingDeque) this.LIZIZ.getValue();
    }

    public WebViewRootManager(String str) {
        this.LIZ = str;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(244));
        this.LIZJ = "rifle";
        this.LIZLLL = "navigationStart";
        this.LJ = "res_loader_perf";
    }

    public final void LIZ(C1GXP c1gxp, String str, NavigationDataManager navigationDataManager) {
        String first;
        c1gxp.LIZIZ = "web";
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.clearQuery();
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.build().toString()");
        c1gxp.LIZJ = string;
        c1gxp.LIZLLL = str;
        String str2 = null;
        if (LIZIZ().size() >= 1) {
            first = LIZIZ().getFirst();
        } else {
            first = null;
        }
        c1gxp.LJ = first;
        if (LIZIZ().size() > 1) {
            str2 = (String) CollectionsKt___CollectionsKt.elementAt(LIZIZ(), LIZIZ().size() - 2);
        }
        c1gxp.LJFF = str2;
        if (navigationDataManager != null) {
            c1gxp.navigationId = navigationDataManager.LJI.navigationId;
        }
        c1gxp.LJI = this.LIZ;
    }
}
