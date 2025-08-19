package com.bytedance.ies.ugc.aweme.network;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bdinstall.Level;
import com.bytedance.ies.ugc.aweme.network.NetworkCommonParams;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.network.INetWorkControlService;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class AwemeNetworkCommonParams implements NetworkCommonParams.INetworkCommonParams {
    public static volatile AwemeNetworkCommonParams LIZ;

    public static AwemeNetworkCommonParams LIZJ() {
        if (LIZ == null) {
            synchronized (AwemeNetworkCommonParams.class) {
                if (LIZ == null) {
                    LIZ = new AwemeNetworkCommonParams();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.network.NetworkCommonParams.INetworkCommonParams
    public final String LIZ(String url, boolean z, Level level, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(level, "level");
        Uri uri = Uri.parse(url);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String path = uri.getPath();
        String str = "";
        if (path == null) {
            path = "";
        }
        String host = uri.getHost();
        if (host != null) {
            str = host;
        }
        LIZIZ(linkedHashMap, path, str, z, level, map);
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            if (!queryParameterNames.contains(str2) && !TextUtils.isEmpty(str3)) {
                builderBuildUpon.appendQueryParameter(str2, str3);
            }
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.bytedance.ies.ugc.aweme.network.NetworkCommonParams.INetworkCommonParams
    public final void LIZIZ(Map<String, String> receiver, String path, String domain, boolean z, Level level, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(level, "level");
        NetUtil.putCommonParamsWithLevel(receiver, z, level);
        INetWorkControlService iNetWorkControlServiceNetWorkControlService = ComplianceServiceProvider.netWorkControlService();
        if (map == null) {
            map = new HashMap<>(2);
        }
        map.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
        map.put("host", domain);
        iNetWorkControlServiceNetWorkControlService.LIZIZ(receiver, map);
    }
}
