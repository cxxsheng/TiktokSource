package com.ss.android.ugc.aweme.plugin.xground.player.api;

import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.cloudplay.common.api.CloudPlayer;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.audio.CGAudioCaptureListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.location.CloudGameLocationListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.media.CGMediaDownloadListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.media.CGMediaUploadListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.media.CGUploadStatusListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.permission.CGPermissionListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.video.CGVideoCaptureConfig;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.video.CGVideoCaptureListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.video.IVideoCaptureCallback;
import kotlin.Deprecated;

/* loaded from: classes35.dex */
public interface CloudGameBizInterface {
    void addMonitorCommonParams(String str, Object obj);

    void addPermissionListener(CGPermissionListener cGPermissionListener);

    void auth(DependCallBack dependCallBack);

    void collect(boolean z, DependCallBack dependCallBack);

    void downloadMediaFile(String str, String str2, IDownloadListener iDownloadListener);

    void downloadMediaFile(XplayDownloadInfo[] xplayDownloadInfoArr, IXplayDownloadCallback iXplayDownloadCallback);

    void feedback(DependCallBack dependCallBack);

    XplayLocalStreamService getLocalStreamService();

    XplayViewInterface getXplayView();

    void init(FragmentActivity fragmentActivity, CloudGameInfo cloudGameInfo, BusinessListener businessListener);

    void init(CloudGameInfo cloudGameInfo, BusinessListener businessListener);

    void isCollected(DependCallBack dependCallBack);

    boolean isNotLoginOrNotRealName();

    boolean isVideoRecording(VideoRecord videoRecord);

    void release();

    void setAudioCaptureListener(CGAudioCaptureListener cGAudioCaptureListener);

    void setBusinessListener(BusinessListener businessListener);

    void setFocusedCloudPlayer(CloudPlayer cloudPlayer);

    void setLocationListener(CloudGameLocationListener cloudGameLocationListener);

    void setMediaDownloadListener(CGMediaDownloadListener cGMediaDownloadListener);

    void setMediaUploadListener(CGMediaUploadListener cGMediaUploadListener);

    @Deprecated(message = "后续使用addPermissionListener")
    void setPermissionDelegate(CloudGamePermissionDelegate cloudGamePermissionDelegate);

    void setVideoCaptureListener(CGVideoCaptureListener cGVideoCaptureListener);

    void share(String str, DependCallBack dependCallBack);

    void startVideoCapture(CGVideoCaptureConfig cGVideoCaptureConfig, IVideoCaptureCallback iVideoCaptureCallback);

    void startVideoRecord(VideoRecordRequest videoRecordRequest);

    void stopVideoCapture();

    void stopVideoRecord(VideoRecord videoRecord);

    void uploadMediaFile(Uri uri, int i, CGUploadStatusListener cGUploadStatusListener);
}
