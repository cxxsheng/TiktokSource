package com.bytedance.bdp.serviceapi.defaults.network;

import android.content.Context;
import android.util.Pair;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.serviceapi.defaults.network.BdpWsClient;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.Map;

/* loaded from: classes43.dex */
public interface BdpNetworkService extends IBdpService {

    /* renamed from: com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService$-CC, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final /* synthetic */ class CC {
        public static int $default$getNetQuality(BdpNetworkService bdpNetworkService) {
            return 0;
        }

        public static int $default$getNetSpeed(BdpNetworkService bdpNetworkService) {
            return 0;
        }

        public static String $default$getNetType(BdpNetworkService bdpNetworkService) {
            return "";
        }
    }

    BdpWsClient createWsClient(BdpWsClient.OnStateChangeListener onStateChangeListener);

    Pair<String, String> getDyeRequestTagHeader(boolean z);

    Pair<String, String> getDyeRequestTagHeader(boolean z, boolean z2);

    String getLibName();

    int getNetQuality();

    int getNetSpeed();

    String getNetType();

    IBdpHostNetCall newCall(BdpHostRequest bdpHostRequest);

    void observeNetworkState(Observer<kotlin.Pair<Integer, Integer>> observer);

    void preConnect(String str);

    void preConnect(String str, Map<String, String> map);

    void removeObserveNetworkState(Observer<kotlin.Pair<Integer, Integer>> observer);

    BdpResponse request(Context context, BdpRequest bdpRequest);

    void request(Context context, BdpRequest bdpRequest, BdpResponseListener bdpResponseListener);
}
