package com.ss.android.ugc.aweme.lancet.ssretrofitchain;

import X.C0V67;
import X.C796430V5y;
import X.C802800VUl;
import X.C802810VUm;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainNode;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes13.dex */
public final class NonMainlandVerifyNodeV2 extends ChainNode {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public final boolean shouldIntercept(int i, String url, Request request) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(request, "request");
        return i == 3002130;
    }

    public NonMainlandVerifyNodeV2(ChainNode chainNode) {
        super(chainNode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final HashMap<String, String> getPostParamFromRequest(Request request) throws IOException {
        String string;
        boolean z;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                request.getBody().writeTo(byteArrayOutputStream);
                string = byteArrayOutputStream.toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.ssr.non4", "gpoparfre", "java/lang/Exception", ProfileManager.VERSION);
                byteArrayOutputStream.close();
                string = "";
            }
            Intrinsics.checkNotNull(string);
            HashMap<String, String> map = new HashMap<>();
            if (!TextUtils.isEmpty(string)) {
                for (String str : StringsKt__StringsKt.split$default((CharSequence) string, new String[]{"&"}, false, 0, 6, (Object) null)) {
                    if (str != null && str.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"="}, false, 0, 6, (Object) null);
                        if (listSplit$default.size() > 1) {
                            map.put(listSplit$default.get(0), listSplit$default.get(1));
                        } else {
                            map.put(listSplit$default.get(0), "");
                        }
                    }
                }
            }
            return map;
        } finally {
            byteArrayOutputStream.close();
        }
    }

    @Override // com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainNode
    public ChainNode.Result doSelf(C802800VUl c802800VUl, Request request, SsResponse<?> ssResponse) throws IOException {
        int i;
        String string;
        List<Header> listEmptyList;
        boolean z;
        Object objBody;
        C802810VUm c802810VUm;
        if (request != null && !TextUtils.isEmpty(request.getUrl())) {
            if (c802800VUl == null && ssResponse == null) {
                ChainNode.Result IGNORE_RESULT = ChainManager.IGNORE_RESULT;
                Intrinsics.checkNotNullExpressionValue(IGNORE_RESULT, "IGNORE_RESULT");
                return IGNORE_RESULT;
            }
            if (c802800VUl != null && (c802810VUm = c802800VUl.LIZ) != null) {
                i = c802810VUm.LIZ;
            } else {
                i = 0;
            }
            String url = request.getUrl();
            Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
            if (shouldIntercept(i, url, request)) {
                C0V67 c0v67NonMainlandService = AccountProxyService.get().nonMainlandService();
                String value = "";
                if (ssResponse == null || (objBody = ssResponse.body()) == null || (string = objBody.toString()) == null) {
                    string = "";
                }
                HashMap<String, String> postParamFromRequest = getPostParamFromRequest(request);
                if (ssResponse == null || (listEmptyList = ssResponse.headers()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (!listEmptyList.isEmpty()) {
                    for (Header header : listEmptyList) {
                        if (StringsKt__StringsJVMKt.equals("x-tt-Logid", header.getName(), true)) {
                            value = header.getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        }
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("code == ");
                sb.append(i);
                sb.append(" server result = ");
                sb.append(string);
                sb.append(" server body is null? = ");
                if (ssResponse != null && ssResponse.body() != null) {
                    z = false;
                } else {
                    z = true;
                }
                sb.append(z);
                sb.append("  postParams = ");
                sb.append(postParamFromRequest);
                sb.append(" logid = ");
                sb.append(value);
                CrashlyticsWrapper.log(4, "NonMainlandService", StringBuilderCache.release(sb));
                String url2 = request.getUrl();
                Intrinsics.checkNotNullExpressionValue(url2, "getUrl(...)");
                Map mapLIZ = ((C796430V5y) c0v67NonMainlandService).LIZ(url2, i, string, postParamFromRequest, true);
                if (mapLIZ == null) {
                    return new ChainNode.Result(true, false);
                }
                return new ChainNode.Result(true, true, mapLIZ, true);
            }
            ChainNode.Result IGNORE_RESULT2 = ChainManager.IGNORE_RESULT;
            Intrinsics.checkNotNullExpressionValue(IGNORE_RESULT2, "IGNORE_RESULT");
            return IGNORE_RESULT2;
        }
        ChainNode.Result IGNORE_RESULT3 = ChainManager.IGNORE_RESULT;
        Intrinsics.checkNotNullExpressionValue(IGNORE_RESULT3, "IGNORE_RESULT");
        return IGNORE_RESULT3;
    }
}
