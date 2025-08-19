package com.ss.android.ugc.aweme.growth;

import X.InterfaceC455200HmN;
import com.GlobalProxyLancet;
import com.bytedance.bdinstall.Level;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.CommonHttpException;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ugc.aweme.network.AwemeNetworkCommonParams;
import com.bytedance.ies.ugc.aweme.network.NetworkCommonParams;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.Url;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* loaded from: classes3.dex */
public final class UGDataINetwork implements InterfaceC455200HmN {

    public interface UGDataApi {
        @GET
        ListenableFuture<String> doGet(@Url String str, @HeaderList List<Header> list);
    }

    @Override // X.InterfaceC455200HmN
    public final String get(String str, Map map) throws Throwable {
        UGDataApi uGDataApi = (UGDataApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).needCommonParams(true).build().create(UGDataApi.class);
        ArrayList arrayList = new ArrayList();
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new Header((String) entry.getKey(), (String) entry.getValue()));
            }
        }
        try {
            return uGDataApi.doGet(str, arrayList).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.gro3.ugd", "g", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e.getCause();
        }
    }

    @Override // X.InterfaceC455200HmN
    public final String post(String str, Map map, byte[] bArr) {
        NetworkCommonParams.INetworkCommonParams iNetworkCommonParamsLIZJ;
        try {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(NetworkCommonParams.INetworkCommonParams.class, false);
            if (serviceFromMap != null) {
                iNetworkCommonParamsLIZJ = (NetworkCommonParams.INetworkCommonParams) serviceFromMap;
            } else {
                iNetworkCommonParamsLIZJ = AwemeNetworkCommonParams.LIZJ();
            }
            String strLIZ = iNetworkCommonParamsLIZJ.LIZ(str, false, Level.L0, null);
            HashMap map2 = new HashMap();
            if (!StringUtils.isEmpty("text/plain;charset=utf-8")) {
                map2.put("Content-Type", "text/plain;charset=utf-8");
            }
            if (map != null && !map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    map2.put(entry.getKey(), entry.getValue());
                }
            }
            NetworkClient.ReqContext reqContext = new NetworkClient.ReqContext();
            reqContext.addCommonParams = false;
            return NetworkClient.getDefault().post(strLIZ, bArr, map2, reqContext);
        } catch (CommonHttpException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.gro3.ugd", "po", "com/bytedance/common/utility/CommonHttpException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }
}
