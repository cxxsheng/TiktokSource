package com.bytedance.android.livesdk.player.rtcplay;

import X.InterfaceC642010P0a;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.Surface;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import java.util.List;

@ServiceLookup("com.bytedance.android.rtcplayer.LiveRTCPlayerService")
/* loaded from: classes16.dex */
public interface ILiveRTCPlayerService extends IService {
    boolean initRtcEngine(Context context);

    void playWtnStream(String str, boolean z, boolean z2);

    void releaseWtnStream(String str);

    void setRtcCallback(String str, InterfaceC642010P0a interfaceC642010P0a);

    void setWTNRemoteVideoRenderColorFilter(String str, List<Bitmap> list, List<Float> list2);

    void setWtnStreamPlayMute(String str, boolean z);

    void setWtnStreamPlaySurface(String str, Surface surface);

    void stopPlayWtnStream(String str, boolean z, boolean z2);
}
