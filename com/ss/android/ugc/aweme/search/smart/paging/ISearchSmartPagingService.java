package com.ss.android.ugc.aweme.search.smart.paging;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes20.dex */
public interface ISearchSmartPagingService {
    public static final Companion Companion = Companion.LIZ;

    /* renamed from: com.ss.android.ugc.aweme.search.smart.paging.ISearchSmartPagingService$-CC, reason: invalid class name */
    /* loaded from: classes15.dex */
    public final /* synthetic */ class CC {
        static {
            Companion companion = ISearchSmartPagingService.Companion;
        }

        @JvmStatic
        public static ISearchSmartPagingService instance() {
            return ISearchSmartPagingService.Companion.instance();
        }
    }

    String getGeneralFeature(String str);

    void updateGeneralFeature(String str);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<DefaultSearchSmartPagingService> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(795));

        @JvmStatic
        public final ISearchSmartPagingService instance() {
            DefaultSearchSmartPagingService defaultImpl = LIZIZ.getValue();
            Intrinsics.checkNotNullParameter(defaultImpl, "defaultImpl");
            return (ISearchSmartPagingService) ServiceManagerExt.LIZ(Reflection.getOrCreateKotlinClass(ISearchSmartPagingService.class), defaultImpl);
        }
    }
}
