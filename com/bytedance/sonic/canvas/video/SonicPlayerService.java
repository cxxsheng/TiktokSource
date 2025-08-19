package com.bytedance.sonic.canvas.video;

import android.view.Surface;
import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.base.service.SonicService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class SonicPlayerService implements SonicService {

    public interface SonicPlayer {

        public interface SonicPlayerListener {
            void LIZ(SonicPlayer sonicPlayer);

            void onCompletion(SonicPlayer sonicPlayer);

            boolean onError(SonicPlayer sonicPlayer, Error error);

            void onPrepared(SonicPlayer sonicPlayer);

            void onRenderStart(SonicPlayer sonicPlayer);
        }

        int getCurrentPosition();

        int getDuration();

        int getVideoHeight();

        int getVideoWidth();

        boolean isPlaying();

        void pause();

        void play();

        void prepare();

        void release();

        void seekTo(int i);

        void setDataSource(String str);

        void setListener(SonicPlayerListener sonicPlayerListener);

        void setLooping(boolean z);

        void setSurface(Surface surface);

        void setVolume(float f, float f2);

        void stop();
    }

    public abstract SonicPlayer createPlayer();

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onDestroy() {
        SonicService.DefaultImpls.onDestroy(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onPause() {
        SonicService.DefaultImpls.onPause(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onResume() {
        SonicService.DefaultImpls.onResume(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onInit(SonicApp sonicApp) {
        Intrinsics.checkNotNullParameter(sonicApp, "sonicApp");
        SonicService.DefaultImpls.onInit(this, sonicApp);
    }
}
