package com.ss.android.ugc.aweme.search.smart.feature;

import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes43.dex */
public interface ISearchSmartFeatureService {
    public static final Companion Companion = Companion.LIZ;

    Object LIZ(SearchSmartFeatureConfig searchSmartFeatureConfig);

    Object getStringFeature(SearchSmartFeatureConfig searchSmartFeatureConfig);

    String tryGetStringFeature(SearchSmartFeatureConfig searchSmartFeatureConfig);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<DefaultSearchSmartFeatureService> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(120));

        @JvmStatic
        public final ISearchSmartFeatureService instance() {
            DefaultSearchSmartFeatureService defaultImpl = LIZIZ.getValue();
            Intrinsics.checkNotNullParameter(defaultImpl, "defaultImpl");
            return (ISearchSmartFeatureService) ServiceManagerExt.getOrDefault((KClass<DefaultSearchSmartFeatureService>) Reflection.getOrCreateKotlinClass(ISearchSmartFeatureService.class), defaultImpl);
        }
    }
}
