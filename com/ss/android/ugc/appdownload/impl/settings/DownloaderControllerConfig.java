package com.ss.android.ugc.appdownload.impl.settings;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class DownloaderControllerConfig {

    @SerializedName("monitor_list")
    public List<String> monitorList;

    @SerializedName("monitor_list_float_progress")
    public List<String> monitorListFloatProgress;

    @SerializedName("monitor_list_mock_progress")
    public List<String> monitorListMockProgress;

    @SerializedName("url")
    public String url;

    public final List<String> getMonitorList() {
        return this.monitorList;
    }

    public final List<String> getMonitorListFloatProgress() {
        return this.monitorListFloatProgress;
    }

    public final List<String> getMonitorListMockProgress() {
        return this.monitorListMockProgress;
    }

    public final String getUrl() {
        return this.url;
    }

    public DownloaderControllerConfig() {
        this("", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"luna_download", "luna_download_product", "luna_download_innovative", "luna_download_share", "luna_download_default", "ulike_download", "kesong_download"}), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"luna_download", "luna_download_product", "luna_download_innovative", "luna_download_share", "luna_download_default"}), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"luna_download", "luna_download_product", "luna_download_innovative", "luna_download_share", "luna_download_default"}));
    }

    public final void setMonitorList(List<String> list) {
        this.monitorList = list;
    }

    public final void setMonitorListFloatProgress(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.monitorListFloatProgress = list;
    }

    public final void setMonitorListMockProgress(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.monitorListMockProgress = list;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public DownloaderControllerConfig(String url, List<String> list, List<String> monitorListMockProgress, List<String> monitorListFloatProgress) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(monitorListMockProgress, "monitorListMockProgress");
        Intrinsics.checkNotNullParameter(monitorListFloatProgress, "monitorListFloatProgress");
        this.url = url;
        this.monitorList = list;
        this.monitorListMockProgress = monitorListMockProgress;
        this.monitorListFloatProgress = monitorListFloatProgress;
    }
}
