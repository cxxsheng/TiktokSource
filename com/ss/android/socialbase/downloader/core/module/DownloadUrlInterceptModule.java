package com.ss.android.socialbase.downloader.core.module;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.core.AbsDownloadModule;
import com.ss.android.socialbase.downloader.core.IDownloadModule;
import com.ss.android.socialbase.downloader.core.IDownloadModuleChain;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.logger.Logger;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadUrlInterceptModule extends AbsDownloadModule {
    public JSONArray mHosts;
    public JSONArray mPaths;
    public JSONArray mPatterns;

    private boolean checkUrlIntercept() {
        String url = this.mDownloadInfo.getUrl();
        try {
            URL url2 = new URL(url);
            String host = url2.getHost();
            String path = url2.getPath();
            if (this.mHosts != null) {
                for (int i = 0; i < this.mHosts.length(); i++) {
                    String strOptString = this.mHosts.optString(i);
                    if (!TextUtils.isEmpty(strOptString) && host.equals(strOptString)) {
                        return true;
                    }
                }
            }
            if (this.mPaths != null) {
                for (int i2 = 0; i2 < this.mPaths.length(); i2++) {
                    String strOptString2 = this.mPaths.optString(i2);
                    if (!TextUtils.isEmpty(strOptString2) && path.equals(strOptString2)) {
                        return true;
                    }
                }
            }
            if (this.mPatterns != null) {
                for (int i3 = 0; i3 < this.mPatterns.length(); i3++) {
                    String strOptString3 = this.mPatterns.optString(i3);
                    if (!TextUtils.isEmpty(strOptString3)) {
                        try {
                            if (Pattern.matches(strOptString3, url)) {
                                return true;
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.co.mod.DownloadUrlInterceptModule", "checkUrlIntercept", "java/lang/Throwable", ProfileManager.VERSION);
                            int id = this.mDownloadInfo.getId();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Error:");
                            sb.append(th);
                            Logger.taskError("DownloadUrlInterceptModule", id, "checkUrlIntercept", StringBuilderCache.release(sb));
                        }
                    }
                }
            }
            return false;
        } catch (MalformedURLException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.co.mod.DownloadUrlInterceptModule", "checkUrlIntercept", "java/net/MalformedURLException", ProfileManager.VERSION);
            int id2 = this.mDownloadInfo.getId();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Error:");
            sb2.append(e);
            Logger.taskError("DownloadUrlInterceptModule", id2, "checkUrlIntercept", StringBuilderCache.release(sb2));
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.core.IDownloadModule
    public void proceed(IDownloadModuleChain iDownloadModuleChain) throws BaseException {
        if (!checkUrlIntercept()) {
            iDownloadModuleChain.proceed();
            return;
        }
        throw new BaseException(1083, "download url intercept");
    }

    @Override // com.ss.android.socialbase.downloader.core.AbsDownloadModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public IDownloadModule init(DownloadCommonParams downloadCommonParams) {
        JSONObject jSONObjectOptJSONObject = downloadCommonParams.mSetting.optJSONObject("url_intercept_config");
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        this.mHosts = jSONObjectOptJSONObject.optJSONArray("host_list");
        this.mPaths = jSONObjectOptJSONObject.optJSONArray("path_list");
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("pattern_list");
        this.mPatterns = jSONArrayOptJSONArray;
        if (this.mHosts == null && this.mPaths == null && jSONArrayOptJSONArray == null) {
            return null;
        }
        super.init(downloadCommonParams);
        return this;
    }
}
