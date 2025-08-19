package com.bytedance.minigame.merge.appbase.media;

import android.app.Activity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.serviceapi.defaults.image.BdpAlbumConfig;
import com.bytedance.minigame.merge.appbase.media.chooser.data.BdpChooseMediaParam;

/* loaded from: classes4.dex */
public interface BdpMediaService extends IBdpService {
    void chooseImage(Activity activity, BdpAppContext bdpAppContext, int i, boolean z, boolean z2, String str, BdpChooseImageCallback bdpChooseImageCallback);

    void chooseMedia(Activity activity, BdpAppContext bdpAppContext, BdpChooseMediaParam bdpChooseMediaParam, String str, BdpChooseMediaCallback bdpChooseMediaCallback);

    void chooseVideo(Activity activity, int i, boolean z, boolean z2, BdpChooseVideoCallback bdpChooseVideoCallback);

    BdpFileChooseHandler createChooseFileHandler(Activity activity);

    void openImageCapture(Activity activity, BdpChooseMediaCallback bdpChooseMediaCallback);

    void openVideoCapture(Activity activity, int i, BdpChooseMediaCallback bdpChooseMediaCallback);

    void startMediaPickActivity(Activity activity, BdpAlbumConfig bdpAlbumConfig, BdpChooseMediaCallback bdpChooseMediaCallback);
}
