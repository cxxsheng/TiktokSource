package com.bytedance.bdp.appbase.service.protocol.media;

import X.C0JHX;
import android.view.View;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest;

/* loaded from: classes4.dex */
public abstract class MediaService extends ContextService<BdpAppContext> {
    public static boolean globalFullScreen;
    public static boolean keepFullScreenWhenRemoveVideo;

    public enum ScreenOrientation {
        LANDSCAPE,
        REVERSE_LANDSCAPE,
        PORTRAIT,
        REVERSE_PORTRAIT,
        SENSOR_LANDSCAPE,
        SENSOR_PORTRAIT
    }

    public abstract void abandonAudioFocus(BDPAudioFocusRequest bDPAudioFocusRequest);

    public abstract BDPAudioFocusRequest.Result acquireAudioFocus(BDPAudioFocusRequest bDPAudioFocusRequest);

    public abstract void enterFullScreen(View view);

    public abstract void enterFullScreen(View view, ScreenOrientation screenOrientation);

    public abstract void enterFullScreen(View view, ScreenOrientation screenOrientation, boolean z);

    public abstract void exitFullScreen(View view);

    public boolean isGlobalFullScreen() {
        return globalFullScreen;
    }

    public boolean isKeepFullScreenWhenRemoveVideo() {
        return keepFullScreenWhenRemoveVideo;
    }

    public MediaService(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    public ScreenOrientation convertDirectionAngle2ScreenOrientation(int i) {
        if (i != 0) {
            if (i != 90) {
                return ScreenOrientation.LANDSCAPE;
            }
            return ScreenOrientation.REVERSE_LANDSCAPE;
        }
        return ScreenOrientation.PORTRAIT;
    }

    public int getActivityScreenOrientation(ScreenOrientation screenOrientation) {
        int i = C0JHX.LIZ[screenOrientation.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return 1;
                        }
                        return 6;
                    }
                    return 7;
                }
                return 8;
            }
            return 0;
        }
        return 9;
    }
}
