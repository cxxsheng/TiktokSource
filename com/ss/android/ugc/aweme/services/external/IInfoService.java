package com.ss.android.ugc.aweme.services.external;

import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.video.VideoExposureData;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public interface IInfoService {

    public static final class DefaultImpls {
    }

    void agreePrivacyPolicy();

    void calculateAdaptPlan(Context context);

    void checkSecurityDialogReadyStatus(Activity activity);

    VideoExposureData convertToExposureData(Object obj);

    boolean enableLinkToThirdAppTraffic(String str);

    boolean enableStyleRecommend();

    void endDownloadEffectAlog(Effect effect, long j, long j2, int i, ExceptionResult exceptionResult);

    Map<Object, Object> getDataMapForEditActivity(Context context);

    long getDurationSinceAppForeground(String str);

    String getLastPagePlayGid();

    List<MediaModel> getMediaLoaderImages(Context context, int i, int i2);

    Map<String, String> getRecommendMobParams();

    Map<String, String> getRecommendMobParams(Aweme aweme, String str);

    String getRegion(int i);

    VideoFileInfo getVideoFileInfo(String str);

    ICreativeLancetService lancetService();

    void notifyRouteOutIdToXS();

    void setLastPlayVideoInfo(Aweme aweme, String str, String str2);

    void setRecordPresetMusic(MusicModel musicModel, String str);

    ShareContext shareContextInfo(Object obj);

    void startDownloadEffectAlog(Effect effect, long j);

    ICreativeUIKitService uiKitService();
}
