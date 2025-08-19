package com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata;

import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.OpenPlatformMicroAppExtraInfo;
import java.io.Serializable;

/* loaded from: classes11.dex */
public interface MicroAppData extends Parcelable, Serializable {
    OpenPlatformMicroAppExtraInfo getMicroAppExtraInfo();

    String getMicroAppId();

    MicroAppModel getMicroAppModel();

    AVMusic getMiniAppShareBgm();

    int getMiniAppShareBgmStatusCode();

    void setMicroAppExtraInfo(OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfo);

    void setMicroAppId(String str);

    void setMicroAppModel(MicroAppModel microAppModel);

    void setMiniAppShareBgm(AVMusic aVMusic);

    void setMiniAppShareBgmStatusCode(int i);
}
