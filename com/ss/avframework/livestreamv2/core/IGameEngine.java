package com.ss.avframework.livestreamv2.core;

import android.content.Intent;
import android.view.View;
import com.ss.avframework.engine.AudioSink;
import com.ss.avframework.engine.VideoSink;
import com.ss.avframework.livestreamv2.game.MessageBox;
import com.ss.avframework.utils.TEBundle;

/* loaded from: classes8.dex */
public interface IGameEngine {

    public interface GameEventListener {
        void onGameFirstRemoteFrameAvailable();
    }

    public interface GameLoadCallback extends GamePreloadCallback {
        void onError(String str, Throwable th);

        void onSuccess(String str, IGameClient iGameClient);
    }

    public interface GamePreloadCallback {

        public interface GamePreloadTask {
            boolean cancel();

            String getGameId();
        }

        void onDownloadCancel(String str);

        void onDownloadError(String str, String str2, Throwable th);

        void onDownloadStart(String str, GamePreloadTask gamePreloadTask);

        void onDownloadSuccess(String str);

        void onDownloadingProgress(String str, int i);
    }

    public interface IGameClient {

        public interface Listener {
            void onGameSetMessageHandler(boolean z);

            void onReceiveGameClientMessage(MessageBox messageBox);
        }

        void destroy();

        void pause();

        boolean postMessage(MessageBox messageBox);

        void resume();

        void setListener(Listener listener);
    }

    void clearGameResource(String str);

    void disableCameraWhenPublishGame(boolean z);

    void enablePublish(boolean z);

    String getAudioLayerName();

    float getRenderFps();

    TEBundle getRtcParameter();

    String getVideoLayerName();

    void initGameEngine();

    boolean isEnablePublish();

    boolean isEnableRender();

    boolean isGamePackageDownloaded(String str);

    boolean onActivityResult(String str, int i, int i2, Intent intent);

    boolean onBackPressed(String str);

    void onMemoryWarning(String str, int i);

    void onRequestPermissionsResult(String str, int i, String[] strArr, int[] iArr);

    void preload(String str, GamePreloadCallback gamePreloadCallback);

    void release();

    void setDisplay(View view);

    void setEnableRender(boolean z);

    void setGameCallback(VideoSink videoSink, AudioSink audioSink);

    void setGameEventListener(GameEventListener gameEventListener);

    void setPublishStreamWithGameResolution(boolean z);

    void setRtcParameter(TEBundle tEBundle);

    void setUseCameraMainGameMode(boolean z);

    void startGame(String str, GameLoadCallback gameLoadCallback, GameLauncherParameter gameLauncherParameter);

    void updateCameraPosition(float f, float f2, float f3, float f4, boolean z);
}
