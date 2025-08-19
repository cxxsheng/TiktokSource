package com.ss.android.ugc.aweme.teen.search.services;

import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.teen.search.api.ISearchService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class SearchServiceImpl implements ISearchService {
    public static volatile SearchServiceImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(647));

    public static SearchServiceImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (SearchServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    public static ISearchService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchService.class, false);
        if (serviceFromMap != null) {
            return (ISearchService) serviceFromMap;
        }
        return LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.teen.search.api.ISearchService
    public final boolean isVoiceSearchEnabled() {
        boolean zCheckPluginLoaded;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue()) {
            IPluginService iPluginService = (IPluginService) this.LIZ.getValue();
            if (iPluginService != null) {
                zCheckPluginLoaded = iPluginService.checkPluginLoaded("com.ss.android.ugc.aweme.v8");
                if (!zCheckPluginLoaded) {
                }
                return zCheckPluginLoaded;
            }
            zCheckPluginLoaded = false;
            IPluginService iPluginService2 = (IPluginService) this.LIZ.getValue();
            if (iPluginService2 != null && iPluginService2.checkPluginInstalled("com.ss.android.ugc.aweme.v8")) {
                IPluginService iPluginService3 = (IPluginService) this.LIZ.getValue();
                if (iPluginService3 != null) {
                    iPluginService3.preload("com.ss.android.ugc.aweme.v8");
                }
            }
            return zCheckPluginLoaded;
        }
        return true;
    }
}
