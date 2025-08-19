package com.ss.videoarch.strategy.network;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.network.model.HttpResponseException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class HttpApi {
    public final String apiHost;
    public final List<Pair<String, String>> commonParams;
    public final IHttpExecutor executor;

    public JSONObject getJson(String str) {
        return doGetJson(str);
    }

    public HttpApi(LSSDKConfig lSSDKConfig) {
        this.apiHost = lSSDKConfig.mApiHost;
        this.executor = lSSDKConfig.mHttpExecutor;
        this.commonParams = lSSDKConfig.mCommonParams;
    }

    private JSONObject handleGetResponse(JSONObject jSONObject) throws HttpResponseException {
        if (jSONObject != null) {
            return JSONObjectProtectorUtils.getJSONObject(jSONObject, "Result");
        }
        throw new HttpResponseException(0);
    }

    private JSONObject handlePostResponse(JSONObject jSONObject) throws HttpResponseException {
        if (jSONObject != null) {
            return JSONObjectProtectorUtils.getJSONObject(jSONObject, "Result");
        }
        throw new HttpResponseException(0);
    }

    private JSONObject doGetJson(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.apiHost);
        sb.append(str);
        return new JSONObject(this.executor.executeGet(addParams(StringBuilderCache.release(sb), this.commonParams)));
    }

    public JSONObject postJson(String str, Object obj) {
        return doPostJson(str, obj);
    }

    public static String encode(String str, String str2) {
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.n.HttpApi", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            throw new IllegalArgumentException(e);
        }
    }

    private JSONObject doPostJson(String str, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.apiHost);
        sb.append(str);
        return new JSONObject(this.executor.executePost(addParams(StringBuilderCache.release(sb), this.commonParams), obj.toString().getBytes("UTF-8"), "gzip", "application/json; charset=utf-8"));
    }

    public static String addParams(String str, List<Pair<String, String>> list) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        if (str.indexOf(63) < 0) {
            if (list.size() > 0) {
                sb.append("?");
            }
        } else {
            sb.append("&");
        }
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) {
                sb.append("&");
            }
            Pair<String, String> pair = list.get(i);
            sb.append((String) pair.first);
            sb.append('=');
            sb.append(encode((String) pair.second, "UTF-8"));
        }
        return sb.toString();
    }
}
