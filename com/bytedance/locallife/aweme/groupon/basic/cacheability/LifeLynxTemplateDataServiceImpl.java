package com.bytedance.locallife.aweme.groupon.basic.cacheability;

import X.C547560LSt;
import X.C5661022m;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.basic.experiment.GrouponCacheEnableConfig;
import com.ss.android.ugc.aweme.basic.experiment.GrouponCacheEnableExp;
import com.ss.android.ugc.aweme.basic.experiment.Item;
import com.ss.android.ugc.aweme.poi.service.ILifeLynxTemplateDataConfigService;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LifeLynxTemplateDataServiceImpl implements ILifeLynxTemplateDataConfigService {
    public static volatile LifeLynxTemplateDataServiceImpl LIZ;

    public static LifeLynxTemplateDataServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (LifeLynxTemplateDataServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LifeLynxTemplateDataServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.ILifeLynxTemplateDataConfigService
    public final TemplateData getTemplateDataByUrl(String url) {
        Map<String, String> mapEmptyMap;
        Unit unit;
        String str = "";
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Uri uri = Uri.parse(url);
            GrouponCacheEnableConfig grouponCacheEnableConfig = (GrouponCacheEnableConfig) GrouponCacheEnableExp.LIZIZ.getValue();
            String queryParameter = uri.getQueryParameter("channel");
            String queryParameter2 = uri.getQueryParameter("bundle");
            if (grouponCacheEnableConfig == null || (mapEmptyMap = grouponCacheEnableConfig.getCommonParam()) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            for (Map.Entry<String, String> entry : mapEmptyMap.entrySet()) {
                String queryParameter3 = uri.getQueryParameter(entry.getKey());
                if (!TextUtils.equals(queryParameter3, entry.getValue())) {
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    if (queryParameter2 != null) {
                        str = queryParameter2;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("common_check_fail_");
                    sb.append(entry.getKey());
                    sb.append('_');
                    sb.append(queryParameter3);
                    C5661022m.LIZ("get_data", queryParameter, str, StringBuilderCache.release(sb), false);
                    return null;
                }
            }
            List<Item> enableList = grouponCacheEnableConfig.getEnableList();
            if (enableList != null) {
                for (Item item : enableList) {
                    if (Intrinsics.areEqual(queryParameter, item.getChannel()) && Intrinsics.areEqual(queryParameter2, item.getBundle())) {
                        String strLIZJ = GrouponCacheAbilityImpl.LIZ.LIZJ(url);
                        TemplateData templateDataEmpty = TemplateData.empty();
                        if (C547560LSt.LIZLLL(item.getInjectSchema(), true)) {
                            templateDataEmpty.put("life_mall_cache_schema", url);
                        }
                        templateDataEmpty.put("raw_data", strLIZJ);
                        return templateDataEmpty;
                    }
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas1.cacheability.LifeLynxTemplateDataServiceImpl", "gtemdbur", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }
}
