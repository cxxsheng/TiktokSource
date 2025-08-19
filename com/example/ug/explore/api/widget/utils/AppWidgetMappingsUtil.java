package com.example.ug.explore.api.widget.utils;

import X.AbstractC464440I3b;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.widget.WidgetAuxiliaryServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.IWidgetAuxiliaryService;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class AppWidgetMappingsUtil {
    public static final AppWidgetMappingsUtil LIZ = new AppWidgetMappingsUtil();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(135));

    public static BaseAppWidgetAction LIZ(AppWidgetKey key) {
        IWidgetAuxiliaryService iWidgetAuxiliaryServiceLIZIZ;
        AbstractC464440I3b abstractC464440I3b;
        BaseAppWidgetAction baseAppWidgetActionLIZIZ;
        Intrinsics.checkNotNullParameter(key, "key");
        Class clsLIZIZ = LIZIZ(key);
        Object objNewInstance = null;
        if (clsLIZIZ != null) {
            objNewInstance = clsLIZIZ.newInstance();
        }
        if (!(objNewInstance instanceof AbstractC464440I3b) || (abstractC464440I3b = (AbstractC464440I3b) objNewInstance) == null || (baseAppWidgetActionLIZIZ = abstractC464440I3b.LIZIZ()) == null) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IWidgetAuxiliaryService.class, false);
            if (serviceFromMap != null) {
                iWidgetAuxiliaryServiceLIZIZ = (IWidgetAuxiliaryService) serviceFromMap;
            } else {
                iWidgetAuxiliaryServiceLIZIZ = WidgetAuxiliaryServiceImpl.LIZIZ();
            }
            return iWidgetAuxiliaryServiceLIZIZ.LIZ(key);
        }
        return baseAppWidgetActionLIZIZ;
    }

    public static Class LIZIZ(AppWidgetKey key) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(key, "key");
        String str = (String) ((Map) LIZIZ.getValue()).get(key.name());
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = null;
        try {
            CrashlyticsWrapper.log(4, "AppWidgetMappingsUtil", key.getValue());
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get ");
            sb.append(key.getValue());
            sb.append(" widget provider class failed, message: ");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            CrashlyticsWrapper.log(4, "AppWidgetMappingsUtil", StringBuilderCache.release(sb));
        }
        return clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
    }
}
