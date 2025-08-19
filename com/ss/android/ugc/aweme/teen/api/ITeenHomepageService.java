package com.ss.android.ugc.aweme.teen.api;

import android.app.Activity;
import android.view.View;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook;

/* loaded from: classes22.dex */
public interface ITeenHomepageService {
    boolean LIZ();

    <T extends AbsGlobalNitaView> View LIZIZ(Activity activity, int i, String str);

    View LIZJ(Activity activity);

    boolean LJ();

    void addNitaView();

    VideoUrlHook preCacheVideoHook();

    void preloadNitaView();
}
