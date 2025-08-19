package com.minigame.merge.miniapp.util;

import android.view.View;
import android.view.ViewStub;
import android.webkit.WebChromeClient;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.minigame.merge.miniapp.view.FullScreenVideoLayout;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes4.dex */
public final class VideoFullScreenHelper {
    public final BdpAppContext LIZ;
    public WebChromeClient.CustomViewCallback LIZIZ;
    public View LIZJ;
    public ScreenDirection LIZLLL = ScreenDirection.LANDSCAPE;
    public FullScreenVideoLayout LJ;

    public enum ScreenDirection {
        PORTRAIT,
        LANDSCAPE,
        REVERSE_LANDSCAPE
    }

    public VideoFullScreenHelper(BdpAppContext bdpAppContext) {
        this.LIZ = bdpAppContext;
    }

    public final FullScreenVideoLayout LIZ(FragmentActivity fragmentActivity) {
        if (this.LJ == null) {
            ViewStub viewStub = (ViewStub) fragmentActivity.findViewById(R.id.nsl);
            if (viewStub != null) {
                viewStub.inflate();
            }
            this.LJ = (FullScreenVideoLayout) fragmentActivity.findViewById(R.id.nrt);
        }
        return this.LJ;
    }
}
