package com.bytedance.minigame.merge.appbase.service.protocol.media;

import android.view.View;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.minigame.merge.appbase.service.protocol.media.entity.BDPAudioFocusRequest;

/* loaded from: classes43.dex */
public abstract class MediaService extends ContextService<BdpAppContext> {

    /* loaded from: classes4.dex */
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

    public abstract void exitFullScreen(View view);

    public MediaService(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
