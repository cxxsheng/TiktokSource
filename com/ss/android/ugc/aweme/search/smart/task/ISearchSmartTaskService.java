package com.ss.android.ugc.aweme.search.smart.task;

import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes20.dex */
public interface ISearchSmartTaskService {
    public static final Companion Companion = Companion.LIZ;

    boolean isReady();

    void runTask(SearchSmartInData searchSmartInData, SearchSmartCallback searchSmartCallback);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<DefaultSearchSmartTaskService> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(808));

        @JvmStatic
        public final ISearchSmartTaskService instance() {
            DefaultSearchSmartTaskService defaultImpl = LIZIZ.getValue();
            Intrinsics.checkNotNullParameter(defaultImpl, "defaultImpl");
            return (ISearchSmartTaskService) ServiceManagerExt.getOrDefault((KClass<DefaultSearchSmartTaskService>) Reflection.getOrCreateKotlinClass(ISearchSmartTaskService.class), defaultImpl);
        }
    }
}
