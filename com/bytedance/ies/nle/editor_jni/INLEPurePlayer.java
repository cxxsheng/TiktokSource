package com.bytedance.ies.nle.editor_jni;

import android.view.SurfaceView;
import android.view.TextureView;
import com.bytedance.ies.nlemedia.NLESurfaceFlag;

/* loaded from: classes50.dex */
public interface INLEPurePlayer {

    public static final class DefaultImpls {
    }

    /* loaded from: classes11.dex */
    public interface INLEPurePlayerInfoListener {

        public static final class DefaultImpls {
        }

        void LIZ(int i, long j);

        void LIZIZ();

        void LJI();

        void onPlayEnd();

        void onPrepared();
    }

    int LLIL();

    void LLILII(SurfaceView surfaceView, NLESurfaceFlag nLESurfaceFlag);

    void LLILIL(NLESurfaceFlag nLESurfaceFlag);

    boolean LLILL();

    void LLILLIZIL(INLEPurePlayerInfoListener iNLEPurePlayerInfoListener);

    void LLILLJJLI(NLESurfaceFlag nLESurfaceFlag);

    void LLILLL(TextureView textureView, NLESurfaceFlag nLESurfaceFlag);

    int LLILZ();

    void LLILZIL(INLEPurePlayerInfoListener iNLEPurePlayerInfoListener);

    int destroy();

    long getCurrentPosition();

    long getDuration();

    int pause();

    int play();

    int preload();

    int prepare();

    int seekTime(long j);

    int stop();
}
