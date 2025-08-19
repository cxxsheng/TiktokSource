package com.ss.bytedance.ies.videoclip.api.timeline;

import android.view.Surface;
import com.ss.bytedance.ies.videoclip.api.export.IExporter;
import com.ss.bytedance.ies.videoclip.api.player.IPlayer;
import com.ss.bytedance.ies.videoclip.api.track.VideoClipTrack;
import com.ss.bytedance.ies.videoclip.base.CGSize;
import com.ss.bytedance.ies.videoclip.base.CMTime;
import com.ss.bytedance.ies.videoclip.canvas.IGLCanvasDrawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes8.dex */
public interface ITimeLine {
    void addAudioTrack(String str, VideoClipTrack videoClipTrack);

    void addVideoTrack(String str, VideoClipTrack videoClipTrack);

    IExporter getExporter();

    IPlayer getPlayer(Surface surface, int i, int i2);

    void notifyUpdate(Function2<? super IPlayer, ? super Boolean, Unit> function2);

    void release();

    void removeAudioTrack(String str);

    void removeVideoTrack(String str);

    void setBackgroundColor(int i);

    void setFrameDuration(CMTime cMTime);

    void setGlobalCanvasDrawable(IGLCanvasDrawable iGLCanvasDrawable);

    void setRenderLayoutMode(RenderLayoutModeProxy renderLayoutModeProxy);

    void setRenderSize(CGSize cGSize);

    void updateTrackAlign(String str, long j, CMTime cMTime);

    void updateTrackVolume(String str, float f);
}
