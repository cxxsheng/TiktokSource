package com.bytedance.android.xr.impl.network;

import X.AbstractC1827620xYD;
import X.C1844690xzk;
import com.bytedance.android.xferrari.network.DomainConfig;
import com.bytedance.android.xferrari.network.XQCall;
import com.bytedance.android.xferrari.network.XQHostNetwork;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xr.impl.network.XQApi;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.ugc.aweme.services.RetrofitService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XQHostNetworkManagerImpl extends AbstractC1827620xYD {
    public static volatile XQHostNetworkManagerImpl LIZJ;

    public static XQHostNetworkManagerImpl LIZLLL() {
        if (LIZJ == null) {
            synchronized (XQHostNetworkManagerImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new XQHostNetworkManagerImpl();
                }
            }
        }
        return LIZJ;
    }

    public XQHostNetworkManagerImpl() {
        this.LIZ.add(new DomainConfig(false, "aweme.snssdk.com"));
        for (DomainConfig domainConfig : this.LIZ) {
            this.LIZIZ.put(domainConfig.getDomain(), LIZJ(domainConfig.getDomain(), domainConfig.isHttp()));
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0xzk] */
    @Override // X.AbstractC1827620xYD
    public final C1844690xzk LIZJ(String domain, boolean z) {
        String strRelease;
        Intrinsics.checkNotNullParameter(domain, "domain");
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("http://");
            sb.append(domain);
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("https://");
            sb2.append(domain);
            strRelease = StringBuilderCache.release(sb2);
        }
        return new XQHostNetwork(strRelease) { // from class: X.0xzk
            public final XQApi LIZ;

            @Override // com.bytedance.android.xferrari.network.XQHostNetwork
            public final Map<String, String> getCommonParams() {
                HashMap map = new HashMap();
                NetUtil.putCommonParams(map, false);
                return map;
            }

            {
                super(strRelease);
                this.LIZ = (XQApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(strRelease).create(XQApi.class);
            }

            public static Map<String, String> LIZ(List<XQNameValuePair> list) {
                HashMap map = new HashMap();
                if (list != null) {
                    for (XQNameValuePair xQNameValuePair : list) {
                        map.put(xQNameValuePair.getName(), xQNameValuePair.getValue());
                    }
                }
                return map;
            }

            @Override // com.bytedance.android.xferrari.network.XQHostNetwork
            public final XQCall<C1827040xXH> get(String str, List<XQNameValuePair> list) {
                return new C1891650zDU(this.LIZ.get(str, LIZ(list)));
            }

            @Override // com.bytedance.android.xferrari.network.XQHostNetwork
            public final XQCall<C1827040xXH> uploadFile(String str, List<XQNameValuePair> list, TypedOutput typedOutput) {
                return new C1891650zDU(this.LIZ.postMultiPart(str, LIZ(list), typedOutput));
            }

            @Override // com.bytedance.android.xferrari.network.XQHostNetwork
            public final XQCall<C1827040xXH> get(String str, List<XQNameValuePair> list, List<XQNameValuePair> list2) {
                return new C1891650zDU(this.LIZ.get(str, LIZ(list), LIZ(list2)));
            }

            @Override // com.bytedance.android.xferrari.network.XQHostNetwork
            public final XQCall<C1827040xXH> post(String str, List<XQNameValuePair> list, String str2, byte[] bArr) {
                return new C1891650zDU(this.LIZ.post(str, new TypedByteArray(str2, bArr, new String[0]), LIZ(list)));
            }

            @Override // com.bytedance.android.xferrari.network.XQHostNetwork
            public final XQCall<C1827040xXH> downloadFile(boolean z2, int i, String str, List<XQNameValuePair> list, Object obj) {
                return new C1891650zDU(this.LIZ.downloadFile(z2, i, str, LIZ(list), obj));
            }
        };
    }
}
