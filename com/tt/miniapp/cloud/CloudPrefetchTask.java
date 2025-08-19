package com.tt.miniapp.cloud;

import android.net.Uri;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.manager.basebundle.prettrequest.PrefetchDetail;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CloudPrefetchTask {
    public static final Companion Companion = new Companion();
    public final AtomicInteger hitCount;
    public volatile PrefetchDetail prefetchDetail;
    public final String prefetchKey;
    public volatile boolean requesting;
    public volatile BdpNetResponse resp;
    public final long startTs;
    public final AtomicInteger waitCount;

    @JvmStatic
    public static final String buildPrefetchKey(String str, String str2, String str3, String str4) {
        return Companion.buildPrefetchKey(str, str2, str3, str4);
    }

    public final AtomicInteger getHitCount() {
        return this.hitCount;
    }

    public final PrefetchDetail getPrefetchDetail() {
        return this.prefetchDetail;
    }

    public final String getPrefetchKey() {
        return this.prefetchKey;
    }

    public final boolean getRequesting() {
        return this.requesting;
    }

    public final BdpNetResponse getResp() {
        return this.resp;
    }

    public final long getStartTs() {
        return this.startTs;
    }

    public final AtomicInteger getWaitCount() {
        return this.waitCount;
    }

    public final void setRequesting(boolean z) {
        this.requesting = z;
    }

    public final void setResp(BdpNetResponse bdpNetResponse) {
        this.resp = bdpNetResponse;
    }

    public final void setPrefetchDetail(PrefetchDetail prefetchDetail) {
        Intrinsics.checkNotNullParameter(prefetchDetail, "<set-?>");
        this.prefetchDetail = prefetchDetail;
    }

    public CloudPrefetchTask(String envId, String serviceId, String path, String str) {
        Intrinsics.checkNotNullParameter(envId, "envId");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(path, "path");
        this.startTs = System.currentTimeMillis();
        this.prefetchDetail = PrefetchDetail.DEFAULT;
        this.hitCount = new AtomicInteger(0);
        this.waitCount = new AtomicInteger(0);
        this.prefetchKey = Companion.buildPrefetchKey(envId, serviceId, path, str);
    }

    /* loaded from: classes45.dex */
    public static final class Companion {
        @JvmStatic
        public final String buildPrefetchKey(String envId, String serviceId, String path, String str) {
            Intrinsics.checkNotNullParameter(envId, "envId");
            Intrinsics.checkNotNullParameter(serviceId, "serviceId");
            Intrinsics.checkNotNullParameter(path, "path");
            if (str == null) {
                return null;
            }
            try {
                String string = Uri.parse(path).buildUpon().clearQuery().toString();
                Intrinsics.checkNotNullExpressionValue(string, "{\n                Uri.pa….toString()\n            }");
                return str + '_' + envId + '_' + serviceId + '_' + string;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.clo3.clo39", "bupre3k", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
    }
}
