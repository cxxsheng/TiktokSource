package com.bytedance.common.support.impl;

import X.C0HZA;
import com.bytedance.common.network.DefaultNetWorkClient;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.utility.NetworkClient;

/* loaded from: classes3.dex */
public class PushNetworkClient extends NetworkClient {
    public static volatile PushNetworkClient networkClient;
    public final String TAG = "PushNetworkClient";
    public final NetworkClient mDefaultNetworkClient = new DefaultNetWorkClient();

    public static PushNetworkClient getDefault() {
        if (networkClient == null) {
            synchronized (PushNetworkClient.class) {
                if (networkClient == null) {
                    networkClient = new PushNetworkClient();
                }
            }
        }
        return networkClient;
    }

    private NetworkClient getNetworkClient() {
        NetworkClient networkClient2 = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIPushCommonConfiguration.getNetworkClient();
        if (networkClient2 != null) {
            return networkClient2;
        }
        NetworkClient networkClient3 = NetworkClient.getDefault();
        if (networkClient3.getClass().getName().contains("DummyNetworkClient")) {
            C0HZA.LJIIIZ("PushNetworkClient", "use DefaultNetWorkClient as backup networkClient because NetworkClient.getDefault() is DummyNetworkClient");
            return this.mDefaultNetworkClient;
        }
        return networkClient3;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0120  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.bytedance.common.utility.NetworkClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String get(java.lang.String r18, java.util.Map<java.lang.String, java.lang.String> r19, com.bytedance.common.utility.NetworkClient.ReqContext r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.support.impl.PushNetworkClient.get(java.lang.String, java.util.Map, com.bytedance.common.utility.NetworkClient$ReqContext):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0112  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.bytedance.common.utility.NetworkClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String post(java.lang.String r21, byte[] r22, java.util.Map<java.lang.String, java.lang.String> r23, com.bytedance.common.utility.NetworkClient.ReqContext r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.support.impl.PushNetworkClient.post(java.lang.String, byte[], java.util.Map, com.bytedance.common.utility.NetworkClient$ReqContext):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fe  */
    @Override // com.bytedance.common.utility.NetworkClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String post(java.lang.String r19, java.util.List<android.util.Pair<java.lang.String, java.lang.String>> r20, java.util.Map<java.lang.String, java.lang.String> r21, com.bytedance.common.utility.NetworkClient.ReqContext r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.support.impl.PushNetworkClient.post(java.lang.String, java.util.List, java.util.Map, com.bytedance.common.utility.NetworkClient$ReqContext):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String post(java.lang.String r20, java.util.List<android.util.Pair<java.lang.String, java.lang.String>> r21, java.util.Map<java.lang.String, java.lang.String> r22, com.bytedance.common.utility.NetworkClient.ReqContext r23, org.json.JSONObject r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.support.impl.PushNetworkClient.post(java.lang.String, java.util.List, java.util.Map, com.bytedance.common.utility.NetworkClient$ReqContext, org.json.JSONObject):java.lang.String");
    }
}
