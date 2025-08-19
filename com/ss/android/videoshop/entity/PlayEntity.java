package com.ss.android.videoshop.entity;

import X.C2330261G3h;
import android.os.Bundle;
import android.text.TextUtils;
import com.ss.android.videoshop.settings.PlaySettings;
import com.ss.ttvideoengine.DataSource;
import com.ss.ttvideoengine.model.VideoModel;
import java.util.Map;

/* loaded from: classes48.dex */
public class PlayEntity {
    public String authorization;
    public Bundle bundle;
    public Object businessModel;
    public Map<String, String> customHeaders;
    public DataSource dataSource;
    public String decryptionKey;
    public String definition;
    public String directUrlUseDataLoader;
    public String enCodedKey;
    public long id;
    public String localUrl;
    public C2330261G3h localVideoSource;
    public String musicPath;
    public String musicUrl;
    public int playApiVersion;
    public String playAuthToken;
    public boolean portrait;
    public String preloadTaskKey;
    public String ptoken;
    public boolean rotateToFullScreenEnable;
    public String subTag;
    public String tag;
    public String title;
    public boolean useQualityToChooseVideoInfo;
    public String videoId;
    public VideoModel videoModel;
    public String videoUrl;
    public PlaySettings playSettings = PlaySettings.getDefaultSettings();
    public long adId = 0;
    public String category = null;
    public long itemId = 0;
    public long startPosition = -1;

    public C2330261G3h getLocalVideoSource() {
        return null;
    }

    public PlayEntity setLocalVideoSource(C2330261G3h c2330261G3h) {
        return this;
    }

    public long getAdId() {
        return this.adId;
    }

    public String getAuthorization() {
        return this.authorization;
    }

    public Bundle getBundle() {
        return this.bundle;
    }

    public Object getBusinessModel() {
        return this.businessModel;
    }

    public String getCategory() {
        return this.category;
    }

    public Map<String, String> getCustomHeaders() {
        return this.customHeaders;
    }

    public DataSource getDataSource() {
        return this.dataSource;
    }

    public String getDecryptionKey() {
        return this.decryptionKey;
    }

    public String getDefinition() {
        return this.definition;
    }

    public String getDirectUrlUseDataLoader() {
        return this.directUrlUseDataLoader;
    }

    public String getEnCodedKey() {
        return this.enCodedKey;
    }

    public long getItemId() {
        return this.itemId;
    }

    public String getLocalUrl() {
        return this.localUrl;
    }

    public String getMusicPath() {
        return this.musicPath;
    }

    public String getMusicUrl() {
        return this.musicUrl;
    }

    public int getPlayApiVersion() {
        return this.playApiVersion;
    }

    public String getPlayAuthToken() {
        return this.playAuthToken;
    }

    public PlaySettings getPlaySettings() {
        return this.playSettings;
    }

    public String getPreloadTaskKey() {
        return this.preloadTaskKey;
    }

    public String getPtoken() {
        return this.ptoken;
    }

    public long getStartPosition() {
        return this.startPosition;
    }

    public String getSubTag() {
        return this.subTag;
    }

    public String getTag() {
        return this.tag;
    }

    public String getTitle() {
        return this.title;
    }

    public String getVideoId() {
        return this.videoId;
    }

    public VideoModel getVideoModel() {
        return this.videoModel;
    }

    public String getVideoUrl() {
        return this.videoUrl;
    }

    public boolean isPortrait() {
        return this.portrait;
    }

    public boolean isRotateToFullScreenEnable() {
        return this.rotateToFullScreenEnable;
    }

    public boolean isUseQualityToChooseVideoInfo() {
        return this.useQualityToChooseVideoInfo;
    }

    public boolean isMusic() {
        return !TextUtils.isEmpty(this.musicUrl);
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        String str = this.videoId;
        int iHashCode7 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.videoUrl;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str3 = this.localUrl;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31 * 31;
        String str4 = this.musicUrl;
        if (str4 != null) {
            iHashCode4 = str4.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        String str5 = this.musicPath;
        if (str5 != null) {
            iHashCode5 = str5.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i5 = (i4 + iHashCode5) * 31;
        String str6 = this.preloadTaskKey;
        if (str6 != null) {
            iHashCode6 = str6.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i6 = (i5 + iHashCode6) * 31;
        String str7 = this.directUrlUseDataLoader;
        if (str7 != null) {
            iHashCode7 = str7.hashCode();
        }
        return ((i6 + iHashCode7) * 31) + ((int) (this.id * 31));
    }

    public PlayEntity setAdId(long j) {
        this.adId = j;
        return this;
    }

    public PlayEntity setAuthorization(String str) {
        this.authorization = str;
        return this;
    }

    public PlayEntity setBundle(Bundle bundle) {
        this.bundle = bundle;
        return this;
    }

    public PlayEntity setBusinessModel(Object obj) {
        this.businessModel = obj;
        return this;
    }

    public PlayEntity setCategory(String str) {
        this.category = str;
        return this;
    }

    public void setCustomHeaders(Map<String, String> map) {
        this.customHeaders = map;
    }

    public PlayEntity setDataSource(DataSource dataSource) {
        this.dataSource = dataSource;
        return this;
    }

    public PlayEntity setDecryptionKey(String str) {
        this.decryptionKey = str;
        return this;
    }

    public PlayEntity setDefinition(String str) {
        this.definition = str;
        return this;
    }

    public void setDirectUrlUseDataLoader(String str) {
        this.directUrlUseDataLoader = str;
    }

    public PlayEntity setEncodedKey(String str) {
        this.enCodedKey = str;
        return this;
    }

    public PlayEntity setId(long j) {
        this.id = j;
        return this;
    }

    public PlayEntity setItemId(long j) {
        this.itemId = j;
        return this;
    }

    public PlayEntity setLocalUrl(String str) {
        this.localUrl = str;
        return this;
    }

    public PlayEntity setMusicPath(String str) {
        this.musicPath = str;
        return this;
    }

    public PlayEntity setMusicUrl(String str) {
        this.musicUrl = str;
        return this;
    }

    public PlayEntity setPlayApiVersion(int i) {
        this.playApiVersion = i;
        return this;
    }

    public PlayEntity setPlayAuthToken(String str) {
        this.playAuthToken = str;
        return this;
    }

    public PlayEntity setPlaySettings(PlaySettings playSettings) {
        this.playSettings = playSettings;
        return this;
    }

    public PlayEntity setPortrait(boolean z) {
        this.portrait = z;
        return this;
    }

    public void setPreloadTaskKey(String str) {
        this.preloadTaskKey = str;
    }

    public PlayEntity setPtoken(String str) {
        this.ptoken = str;
        return this;
    }

    public PlayEntity setRotateToFullScreenEnable(boolean z) {
        this.rotateToFullScreenEnable = z;
        return this;
    }

    public PlayEntity setStartPosition(long j) {
        this.startPosition = j;
        return this;
    }

    public PlayEntity setSubTag(String str) {
        this.subTag = str;
        return this;
    }

    public PlayEntity setTag(String str) {
        this.tag = str;
        return this;
    }

    public PlayEntity setTitle(String str) {
        this.title = str;
        return this;
    }

    public void setUseQualityToChooseVideoInfo(boolean z) {
        this.useQualityToChooseVideoInfo = z;
    }

    public PlayEntity setVideoId(String str) {
        this.videoId = str;
        return this;
    }

    public PlayEntity setVideoModel(VideoModel videoModel) {
        this.videoModel = videoModel;
        return this;
    }

    public PlayEntity setVideoUrl(String str) {
        this.videoUrl = str;
        return this;
    }

    public <T> T getBusinessModel(Class<T> cls) {
        if (cls.isInstance(this.businessModel)) {
            return cls.cast(this.businessModel);
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PlayEntity playEntity = (PlayEntity) obj;
        if (this.id == playEntity.id && isEquals(this.videoId, playEntity.videoId) && isEquals(this.videoModel, playEntity.videoModel) && isEquals(this.videoUrl, playEntity.videoUrl) && isEquals(this.localUrl, playEntity.localUrl) && isEquals(null, null) && isEquals(this.musicUrl, playEntity.musicUrl) && isEquals(this.musicPath, playEntity.musicPath) && isEquals(this.preloadTaskKey, playEntity.preloadTaskKey) && isEquals(this.directUrlUseDataLoader, playEntity.directUrlUseDataLoader)) {
            return true;
        }
        return false;
    }

    private boolean isEquals(Object obj, Object obj2) {
        if (obj == null) {
            if (obj2 == null) {
                return true;
            }
            return false;
        }
        return obj.equals(obj2);
    }
}
