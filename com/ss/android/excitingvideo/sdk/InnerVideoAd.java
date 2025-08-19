package com.ss.android.excitingvideo.sdk;

import X.C21462418sF;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.excitingvideo.log.AdLog;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import com.ss.android.excitingvideo.video.VideoPreloadManager;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class InnerVideoAd {
    public static InnerVideoAd sInstance = new InnerVideoAd();
    public boolean mUseAdFromCache;
    public Map<String, VideoCacheModel> mVideoCacheMap = new HashMap();

    public static InnerVideoAd inst() {
        return sInstance;
    }

    public boolean isUseAdFromCache() {
        return this.mUseAdFromCache;
    }

    private VideoCacheModel getVideoCacheModel() {
        return this.mVideoCacheMap.get("key_default_ad_from");
    }

    public void setUseAdFromCache(boolean z) {
        this.mUseAdFromCache = z;
    }

    public void setVideoCacheModel(VideoCacheModel videoCacheModel) {
        if (videoCacheModel != null) {
            this.mVideoCacheMap.put("key_default_ad_from", videoCacheModel);
        }
    }

    private void removeAdCache(String str) {
        VideoCacheModel videoCacheModel = this.mVideoCacheMap.get(str);
        if (videoCacheModel != null) {
            videoCacheModel.release();
        }
        this.mVideoCacheMap.remove("key_default_ad_from");
        this.mVideoCacheMap.remove(str);
    }

    public void onAdClickVideoEvent(Context context) {
        AdLog.Log log = AdLog.get(getVideoAd(null, null));
        log.tag("game_ad");
        log.label("otherclick");
        log.refer("game");
        log.sendV1(context);
    }

    private boolean hasVideoCacheModel(String str) {
        VideoCacheModel videoCacheModel = this.mVideoCacheMap.get(str);
        if (videoCacheModel == null || videoCacheModel.getVideoAd() == null) {
            return false;
        }
        if (videoCacheModel.getVideoAd().getLastTime() < System.currentTimeMillis() - ExtensionsKt.getTypeAdCacheDuration(videoCacheModel.getVideoAd().getType())) {
            return false;
        }
        return true;
    }

    private VideoCacheModel getVideoCacheModel(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return getVideoCacheModel();
        }
        VideoCacheModel videoCacheModel = this.mVideoCacheMap.get(str);
        if (videoCacheModel != null && videoCacheModel.getVideoAd() != null) {
            long typeAdCacheDuration = ExtensionsKt.getTypeAdCacheDuration(videoCacheModel.getVideoAd().getType());
            long jCurrentTimeMillis = System.currentTimeMillis() - videoCacheModel.getVideoAd().getLastTime();
            if (jCurrentTimeMillis <= typeAdCacheDuration) {
                return videoCacheModel;
            }
            videoCacheModel.release();
            this.mVideoCacheMap.remove(str);
            ExcitingSdkMonitorUtils.monitorAdCacheExpired(videoCacheModel.getVideoAd(), typeAdCacheDuration, jCurrentTimeMillis);
            return null;
        }
        return null;
    }

    private void addVideoAd(String str, VideoCacheModel videoCacheModel) {
        if (videoCacheModel != null) {
            this.mVideoCacheMap.put(str, videoCacheModel);
        }
    }

    public VideoAd getVideoAd(String str, String str2) {
        VideoCacheModel videoCacheModel = getVideoCacheModel(str, str2);
        if (videoCacheModel != null) {
            return videoCacheModel.getVideoAd();
        }
        return null;
    }

    public VideoCacheModel getVideoCacheModel(String str, String str2) {
        if (!isUseAdFromCache() && !TextUtils.isEmpty(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(str2);
            return getVideoCacheModel(StringBuilderCache.release(sb));
        }
        return getVideoCacheModel(str);
    }

    public void removeAdCache(String str, String str2) {
        if (!isUseAdFromCache() && !TextUtils.isEmpty(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(str2);
            removeAdCache(StringBuilderCache.release(sb));
            return;
        }
        removeAdCache(str);
    }

    public boolean hasVideoCacheModel(String str, String str2) {
        if (!isUseAdFromCache() && !TextUtils.isEmpty(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(str2);
            return hasVideoCacheModel(StringBuilderCache.release(sb));
        }
        return hasVideoCacheModel(str);
    }

    public void saveVideoCacheModel(String str, String str2, VideoCacheModel videoCacheModel) {
        if (!isUseAdFromCache() && !TextUtils.isEmpty(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(str2);
            addVideoAd(StringBuilderCache.release(sb), videoCacheModel);
        } else {
            addVideoAd(str, videoCacheModel);
        }
        if (videoCacheModel != null) {
            VideoPreloadManager.preloadVideo(videoCacheModel, 1);
            C21462418sF.LIZ(videoCacheModel, 1);
        }
    }

    public void onAdEvent(Context context, String str, String str2, long j, JSONObject jSONObject) {
        AdLog.Log log = AdLog.get();
        log.tag(str);
        log.label(str2);
        log.creativeId(j);
        log.param(jSONObject);
        log.sendV1(context);
    }
}
