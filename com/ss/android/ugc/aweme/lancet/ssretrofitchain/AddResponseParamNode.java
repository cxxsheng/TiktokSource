package com.ss.android.ugc.aweme.lancet.ssretrofitchain;

import X.C0VHR;
import X.C0VO3;
import X.C0VOP;
import X.C0VOS;
import X.C0VOT;
import X.C796470V6c;
import X.C798360VDj;
import X.C802800VUl;
import X.C802810VUm;
import android.text.TextUtils;
import androidx.collection.RenamedArraySet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.InterceptResult;
import com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainNode;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class AddResponseParamNode extends ChainNode {
    public static final boolean DEBUG = false;

    public AddResponseParamNode(ChainNode chainNode) {
        super(chainNode);
    }

    private String extractSecUid(SsResponse ssResponse) {
        List<Header> listHeaders = ssResponse.raw().headers("d-ticket-sec-uid");
        if (listHeaders != null && listHeaders.size() > 0) {
            return listHeaders.get(0).getValue();
        }
        return "";
    }

    private String extractDTicket(SsResponse ssResponse) {
        String value;
        List<Header> listHeaders;
        List<Header> listHeaders2 = ssResponse.raw().headers("d-ticket");
        if (listHeaders2 == null || listHeaders2.size() <= 0) {
            value = "";
        } else {
            value = listHeaders2.get(0).getValue();
        }
        if (TextUtils.isEmpty(value) && (listHeaders = ssResponse.raw().headers("set-cookie")) != null) {
            Iterator<Header> it = listHeaders.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String value2 = it.next().getValue();
                if (value2 != null && value2.contains("d_ticket")) {
                    for (String str : value2.split(";")) {
                        if (str.contains("d_ticket")) {
                            String[] strArrSplit = str.split("=");
                            if (strArrSplit.length < 2) {
                                return "";
                            }
                            return strArrSplit[1];
                        }
                    }
                }
            }
        }
        return value;
    }

    private int parseErrorCode(C802800VUl c802800VUl, SsResponse ssResponse) {
        C802810VUm c802810VUm;
        if (c802800VUl != null && (c802810VUm = c802800VUl.LIZ) != null) {
            return c802810VUm.LIZ;
        }
        try {
            return JSONObjectProtectorUtils.getJSONObject(new JSONObject(ssResponse.body().toString()), "data").optInt("error_code");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.ssr.add24", "paercod", "org/json/JSONException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainNode
    public ChainNode.Result doSelf(C802800VUl c802800VUl, Request request, SsResponse ssResponse) {
        Map<String, String> map;
        if (request != null && !TextUtils.isEmpty(request.getUrl()) && ssResponse != null && ssResponse.body() != null) {
            C0VOT c0votInterceptorService = AccountProxyService.get().interceptorService();
            int errorCode = parseErrorCode(c802800VUl, ssResponse);
            String string = ssResponse.body().toString();
            String url = request.getUrl();
            c0votInterceptorService.getClass();
            String path = request.getPath();
            RenamedArraySet<Integer> renamedArraySet = C0VOS.LIZ;
            boolean z = false;
            InterceptResult interceptResultLIZ = null;
            if (!C796470V6c.LIZ(errorCode, path, string) && C0VOS.LIZ.contains(Integer.valueOf(errorCode))) {
                C0VHR.LIZLLL(errorCode, "network_intercepted");
                C0VO3 c0vo3 = new C0VO3(false);
                C798360VDj.LIZIZ.LIZJ(String.valueOf(errorCode));
                interceptResultLIZ = C0VOP.LIZ(c0vo3, url, request, string, errorCode, null);
            }
            if (request.getUrl().contains("/passport/") && errorCode == 0 && ssResponse.raw() != null) {
                String strExtractDTicket = extractDTicket(ssResponse);
                String strExtractSecUid = extractSecUid(ssResponse);
                if (!TextUtils.isEmpty(strExtractDTicket)) {
                    AccountProxyService.loginService().LJII(strExtractDTicket, strExtractSecUid);
                }
            }
            if (interceptResultLIZ != null && (map = interceptResultLIZ.LIZ) != null && !map.isEmpty()) {
                InterceptResult.ParamsTypeEnum paramsTypeEnum = interceptResultLIZ.LIZIZ;
                if (paramsTypeEnum == InterceptResult.ParamsTypeEnum.BODY || (paramsTypeEnum == InterceptResult.ParamsTypeEnum.AUTO && "post".equalsIgnoreCase(request.getMethod()))) {
                    z = true;
                }
                return new ChainNode.Result(true, true, interceptResultLIZ.LIZ, z);
            }
            return ChainManager.IGNORE_RESULT;
        }
        return ChainManager.IGNORE_RESULT;
    }
}
