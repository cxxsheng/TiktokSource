package com.bytedance.android.xrtc.setting;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;

/* loaded from: classes2.dex */
public final class XRtcWebAccessConfig {

    @SerializedName("retry_delay")
    public int retryDelay;

    @SerializedName("api_list")
    public List<XrtcWsMethod> apiAllowedList = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("http_max_try")
    public int httpMaxTryCount = 3;

    @SerializedName("http_timeout")
    public long httpTimeoutMillis = 15000;

    @SerializedName("ws_max_try")
    public int wsMaxTryCount = 1;

    @SerializedName("ws_timeout")
    public long wsTimeoutMillis = 5000;

    public final List<XrtcWsMethod> getApiAllowedList() {
        return this.apiAllowedList;
    }

    public final int getHttpMaxTryCount() {
        return this.httpMaxTryCount;
    }

    public final long getHttpTimeoutMillis() {
        return this.httpTimeoutMillis;
    }

    public final int getRetryDelay() {
        return this.retryDelay;
    }

    public final int getWsMaxTryCount() {
        return this.wsMaxTryCount;
    }

    public final long getWsTimeoutMillis() {
        return this.wsTimeoutMillis;
    }

    private final List<XrtcWsMethod> defaultSupportWsMethod() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new XrtcWsMethod[]{new XrtcWsMethod("/im/voip/call/keepalive", 1016, 2100), new XrtcWsMethod("/im/voip/call/ack", 1016, 2200), new XrtcWsMethod("/im/voip/patch/v3", 1016, 1203)});
    }

    public final List<Pair<Integer, Integer>> getSupportWsMethod() {
        List<XrtcWsMethod> listDefaultSupportWsMethod;
        new ArrayList();
        List<XrtcWsMethod> list = this.apiAllowedList;
        if (list != null && !list.isEmpty()) {
            listDefaultSupportWsMethod = this.apiAllowedList;
        } else {
            listDefaultSupportWsMethod = defaultSupportWsMethod();
        }
        if (listDefaultSupportWsMethod != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listDefaultSupportWsMethod) {
                XrtcWsMethod xrtcWsMethod = (XrtcWsMethod) obj;
                if (xrtcWsMethod.getService() > 0 && xrtcWsMethod.getMethod() > 0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                XrtcWsMethod xrtcWsMethod2 = (XrtcWsMethod) it.next();
                arrayList2.add(new Pair(Integer.valueOf(xrtcWsMethod2.getService()), Integer.valueOf(xrtcWsMethod2.getMethod())));
            }
            return arrayList2;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XRtcWebAccessConfig{enableWsHttpStrategy=true, httpMaxTryCount=");
        sb.append(this.httpMaxTryCount);
        sb.append(", httpTimeoutMillis=");
        sb.append(this.httpTimeoutMillis);
        sb.append(", retryDelay=");
        sb.append(this.retryDelay);
        sb.append(", wsMaxTryCount=");
        sb.append(this.wsMaxTryCount);
        sb.append(", wsTimeoutMillis=");
        sb.append(this.wsTimeoutMillis);
        sb.append("}, apiAllowedList=");
        sb.append(this.apiAllowedList);
        return StringBuilderCache.release(sb);
    }

    public final void setApiAllowedList(List<XrtcWsMethod> list) {
        this.apiAllowedList = list;
    }

    public final void setHttpMaxTryCount(int i) {
        this.httpMaxTryCount = i;
    }

    public final void setHttpTimeoutMillis(long j) {
        this.httpTimeoutMillis = j;
    }

    public final void setRetryDelay(int i) {
        this.retryDelay = i;
    }

    public final void setWsMaxTryCount(int i) {
        this.wsMaxTryCount = i;
    }

    public final void setWsTimeoutMillis(long j) {
        this.wsTimeoutMillis = j;
    }
}
