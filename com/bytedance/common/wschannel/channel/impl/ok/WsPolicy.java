package com.bytedance.common.wschannel.channel.impl.ok;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.wschannel.channel.impl.ok.policy.RetryPolicy;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Response;

/* loaded from: classes46.dex */
public class WsPolicy {
    public int mIndex;
    public RetryPolicy mRetryPolicy;
    public String mTargetUrl;
    public final List<String> mUrls;

    public synchronized void reset() {
        this.mRetryPolicy.reset();
        this.mTargetUrl = null;
        this.mIndex = 0;
    }

    public synchronized String getNextUrl() {
        int i = this.mIndex + 1;
        this.mIndex = i;
        if (this.mUrls.size() > i) {
            String str = this.mUrls.get(i);
            this.mTargetUrl = str;
            return str;
        }
        return "";
    }

    public synchronized String getUrl() {
        if (StringUtils.isEmpty(this.mTargetUrl)) {
            int size = this.mUrls.size();
            int i = this.mIndex;
            if (size > i) {
                this.mTargetUrl = this.mUrls.get(i);
            }
        }
        return this.mTargetUrl;
    }

    public synchronized Pair<String, Long> getRetryUrlAndInterval(Response response) {
        String url;
        long retryIntervalWithResponse;
        url = getUrl();
        retryIntervalWithResponse = this.mRetryPolicy.getRetryIntervalWithResponse(response);
        if (retryIntervalWithResponse == -1) {
            this.mRetryPolicy.reset();
            url = getNextUrl();
            if (!TextUtils.isEmpty(url)) {
                retryIntervalWithResponse = this.mRetryPolicy.getRandomInterval();
            }
        }
        return new Pair<>(url, Long.valueOf(retryIntervalWithResponse));
    }

    public WsPolicy(List<String> list, RetryPolicy retryPolicy) {
        ArrayList arrayList = new ArrayList();
        this.mUrls = arrayList;
        if (list != null) {
            arrayList.addAll(list);
        }
        this.mRetryPolicy = retryPolicy;
        reset();
    }
}
