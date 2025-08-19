package com.ss.android.ugc.aweme.discover.commodity.helper;

import X.C1186340grt;
import X.C892690YtM;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

/* loaded from: classes20.dex */
public final class EcomSearchLynxTemplateDecodeHelper {
    public static volatile boolean LIZIZ;
    public static final ConcurrentHashMap<Triple<String, String, String>, C892690YtM> LIZ = new ConcurrentHashMap<>();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(156));

    public static void LIZ() {
        C1186340grt.LIZJ("EcomSearchResultPage:decodeStandaloneInBackground");
        if (((Boolean) LIZJ.getValue()).booleanValue()) {
            if (LIZIZ) {
                return;
            }
            LIZIZ = true;
            SearchTool.LJIILIIL(AFLambdaS324S0000000_26.get$arr$(155));
        }
        C1186340grt.LIZLLL("EcomSearchResultPage:decodeStandaloneInBackground");
    }
}
