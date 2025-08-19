package com.ss.android.ugc.aweme.search.smart.common;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public interface ISearchSmartPostService {
    public static final Companion LIZ = Companion.LIZ;

    JSONObject LIZ(String str);

    String getGeneralFeature(String str);

    void updateGeneralFeature(String str);

    /* loaded from: classes20.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<DefaultSearchSmartPostService> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(791));

        @JvmStatic
        public static ISearchSmartPostService LIZ() {
            DefaultSearchSmartPostService defaultImpl = LIZIZ.getValue();
            Intrinsics.checkNotNullParameter(defaultImpl, "defaultImpl");
            return (ISearchSmartPostService) ServiceManagerExt.LIZ(Reflection.getOrCreateKotlinClass(ISearchSmartPostService.class), defaultImpl);
        }
    }
}
