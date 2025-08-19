package com.bytedance.android.shopping.api.playback;

import android.content.Context;
import java.io.Serializable;

/* loaded from: classes7.dex */
public interface IVideoPlaybackService {
    IAuthorInfoView getAuthorInfoView(Context context);

    IECPlaybackVideoView getPlaybackAwemeVideoView(boolean z, String str, String str2);

    void showAnchorV3Page(Context context, Serializable serializable, String str, String str2, boolean z, String str3, String str4, String str5, String str6, boolean z2);
}
