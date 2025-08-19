package com.tt.miniapp.mvp;

import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface TTAppbrandView {
    void forceFallbackToNotOnline(ErrorCodeEvent errorCodeEvent);

    void loadSkeletonSuccess();

    void metaExpired(ErrorCodeEvent errorCodeEvent);

    void miniAppDownloadInstallFail(ErrorCodeEvent errorCodeEvent);

    void mismatchHost(ErrorCodeEvent errorCodeEvent);

    void noPermission(ErrorCodeEvent errorCodeEvent);

    void notOnline(ErrorCodeEvent errorCodeEvent);

    void offline(ErrorCodeEvent errorCodeEvent, MetaInfo metaInfo);

    void onDOMReady();

    void onEnvironmentReady(boolean z);

    void onFirstContentfulPaint(long j, boolean z);

    void onFirstMeaningfulPaint();

    void onFirstScreenPaint(long j);

    void onLargestContentfulPaint(long j, boolean z, String str, JSONObject jSONObject);

    void onProgressChanged(int i);

    void onStartLaunch(boolean z);

    void onUpdateMiniAppLaunchConfig();

    void onWebFirstInputDelay(long j, boolean z);

    void onWebTimeToInteractive(long j, boolean z);

    void onWebTotalBlockTime(long j, boolean z);

    void postError(ErrorCodeEvent errorCodeEvent);

    void requestAppInfoFail(ErrorCodeEvent errorCodeEvent);

    void requestAppInfoSuccess(AppInfo appInfo);

    void showNotSupportView(ErrorCodeEvent errorCodeEvent);
}
