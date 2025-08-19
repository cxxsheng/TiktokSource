package com.bytedance.ug.sdk.luckycat.impl.route;

import X.C1154750g2w;
import X.C1155590g4I;
import X.C1155740g4X;
import X.C1157430g7G;
import X.C1160410gC4;
import X.C633902So;
import android.net.Uri;
import com.bytedance.crash.Npth;
import com.bytedance.ies.bullet.core.monitor.BulletTracert;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.utils.LuckyCatUtils;
import com.bytedance.ug.sdk.route.LuckyRouteInterceptor;
import com.bytedance.ug.sdk.route.LuckyRouteRequest;

/* loaded from: classes19.dex */
public class SchemaProxyInterceptor implements LuckyRouteInterceptor {
    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public boolean canIntercept(LuckyRouteRequest luckyRouteRequest) {
        return true;
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public int getInterceptorType() {
        return 0;
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public boolean isMustBeAwakened() {
        return true;
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public boolean intercept(LuckyRouteRequest luckyRouteRequest) {
        String str;
        String url = luckyRouteRequest.getUrl();
        if (C633902So.LIZIZ(url)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strLIZ = C1155740g4X.LIZ(luckyRouteRequest.context, url, (C1155590g4I) luckyRouteRequest.routeRequestCallback);
            BulletTracert.INSTANCE.injectCategory(url, "proxy_parse_duration", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            if (strLIZ != null) {
                if (!C633902So.LIZIZ(strLIZ)) {
                    luckyRouteRequest.setUrl(strLIZ);
                }
                if (C1154750g2w.LIZLLL(strLIZ) && C1157430g7G.LIZIZ.get() && url != null) {
                    Uri uri = Uri.parse(url);
                    String queryParameter = uri.getQueryParameter("ug_activity_id");
                    String queryParameter2 = uri.getQueryParameter("scene_key");
                    if (LoaderUtil.INSTANCE.isNotNullOrEmpty(queryParameter2)) {
                        Npth.addTag("polaris_last_proxy_scene_key", queryParameter2);
                        if (queryParameter != null) {
                            str = queryParameter;
                        } else {
                            str = "default";
                        }
                        Npth.addTag("polaris_last_proxy_ug_activity_id", str);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("add proxy tag,activity:");
                        sb.append(queryParameter);
                        sb.append(",scene:");
                        sb.append(queryParameter2);
                        C1160410gC4.LIZ("SlardarAscribeManager", StringBuilderCache.release(sb));
                    }
                }
            }
            luckyRouteRequest.enableAppendCommonParams = LuckyCatUtils.LJFF(luckyRouteRequest.getUrl());
            return false;
        }
        return false;
    }
}
