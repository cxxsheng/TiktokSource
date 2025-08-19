package com.ss.android.ugc.aweme.discover.webview.experiment;

import X.C0CZP;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;

@ABKey("search_webview_prerender")
/* loaded from: classes53.dex */
public final class SearchWebViewPrerenderOpt {

    @Group(isDefault = true, value = "空配置")
    public static final Map<String, C0CZP> LIZ = MapsKt__MapsKt.emptyMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(738));

    public static String LIZIZ(String str) {
        C0CZP c0czp;
        if (str == null || (c0czp = (C0CZP) ((Map) LIZIZ.getValue()).get(str)) == null) {
            return null;
        }
        return c0czp.LIZIZ();
    }

    public static boolean LIZ(String str) {
        C0CZP c0czp;
        if (str == null) {
            return false;
        }
        Lazy lazy = LIZIZ;
        C0CZP c0czp2 = (C0CZP) ((Map) lazy.getValue()).get(str);
        if (c0czp2 == null || !c0czp2.LIZ() || (c0czp = (C0CZP) ((Map) lazy.getValue()).get(str)) == null || c0czp.LIZIZ() == null) {
            return false;
        }
        return true;
    }
}
