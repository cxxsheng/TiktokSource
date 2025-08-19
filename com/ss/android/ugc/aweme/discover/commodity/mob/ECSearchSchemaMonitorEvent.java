package com.ss.android.ugc.aweme.discover.commodity.mob;

import X.C1174300gYT;
import X.C303600zn;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.commodity.absettings.EcSearchResultCostOptV2;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import java.util.ArrayList;
import java.util.Set;

/* loaded from: classes20.dex */
public final class ECSearchSchemaMonitorEvent extends BaseSearchMobEvent<ECSearchSchemaMonitorEvent> {
    public static volatile Uri LJJIFFI;

    public ECSearchSchemaMonitorEvent() {
        super("search_send_request");
    }

    public final void LJLJL(Uri uri) {
        Set<String> queryParameterNames;
        if (uri != null && (queryParameterNames = uri.getQueryParameterNames()) != null && !queryParameterNames.isEmpty()) {
            if (((C1174300gYT) EcSearchResultCostOptV2.LIZIZ.getValue()).LIZJ()) {
                ArrayList arrayListLIZ = C303600zn.LIZ();
                for (String str : queryParameterNames) {
                    if (arrayListLIZ.contains(str)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("schema_");
                        sb.append(str);
                        String strRelease = StringBuilderCache.release(sb);
                        String queryParameter = uri.getQueryParameter(str);
                        if (queryParameter == null) {
                            queryParameter = "";
                        }
                        LJJI(strRelease, queryParameter);
                    }
                }
                return;
            }
            for (String str2 : queryParameterNames) {
                if (C303600zn.LIZ().contains(str2)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("schema_");
                    sb2.append(str2);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    String queryParameter2 = uri.getQueryParameter(str2);
                    if (queryParameter2 == null) {
                        queryParameter2 = "";
                    }
                    LJJI(strRelease2, queryParameter2);
                }
            }
        }
    }
}
