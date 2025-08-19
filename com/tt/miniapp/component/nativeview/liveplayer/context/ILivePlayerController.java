package com.tt.miniapp.component.nativeview.liveplayer.context;

import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFEAction;
import com.tt.miniapp.component.nativeview.liveplayer.core.widget.LivePlayerTextureView;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public interface ILivePlayerController {
    String getPlayUrl();

    boolean isFullScreen();

    boolean isPlaying();

    void pause(LivePlayerFEAction livePlayerFEAction);

    void play(LivePlayerFEAction livePlayerFEAction);

    void release();

    void setDisplayMode(ITTLivePlayer.DisplayMode displayMode);

    void setLivePlayerView(LivePlayerTextureView livePlayerTextureView);

    void setMuted(boolean z, LivePlayerFEAction livePlayerFEAction);

    void setPlayUrl(String str, Map<String, String> map);

    void setPlayUrl(String str, Map<String, String> map, JSONObject jSONObject);

    void stop(LivePlayerFEAction livePlayerFEAction);
}
