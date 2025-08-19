package com.bytedance.minigame.merge.appbase.service.protocol.media;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.minigame.merge.appbase.service.protocol.media.entity.BdpAudioState;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public abstract class AudioService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public static final int COMMAND_PLAY = 1;
    public static final int COMMAND_PAUSE = 2;
    public static final int COMMAND_STOP = 3;
    public static final int COMMAND_SEEK = 4;
    public static final int CAUSE_UNKNOWN_COMMAND = 1;
    public static final int CAUSE_INTERNAL_ERROR = 2;
    public static final int AUDIO_INIT_FAIL_CODE = 3;
    public static int AUDIO_CREATE_FAIL_CODE = 4;
    public static int APP_IN_BACKGROUND_CODE = 5;
    public static int AUDIO_INTERNAL_ERROR_CODE = 6;
    public static int AUDIO_STATE_ERROR_CODE = 7;
    public static int AUDIO_PAUSE_ERROR_CODE = 8;

    public interface MediaEditListener {
        void onFail(String str);

        void onProgress(int i);

        void onSuccess(String str, long j);
    }

    public interface ResultCallback<T> {
        void onFailed(int i, String str);

        void onSucceed(T t2);
    }

    public interface ResultLessCallback {
        void onFailed(int i, String str);

        void onSucceed();
    }

    public abstract void addAudioTrack(String str, JSONArray jSONArray, MediaEditListener mediaEditListener);

    public abstract void createAudioInstance(ResultCallback<Integer> resultCallback);

    public abstract void destroyAudioInstance(int i, ResultLessCallback resultLessCallback);

    public abstract BdpAudioState getAudioState(int i);

    public abstract void onEnterBackground();

    public abstract void onEnterForeground();

    public abstract void operateAudio(int i, int i2, ResultLessCallback resultLessCallback, Object... objArr);

    public abstract void releaseAllPlayers();

    public abstract void setAudioState(String str, ResultLessCallback resultLessCallback);

    public abstract void setGameAudioMute(boolean z);

    public static final class Companion {
        public final int getAPP_IN_BACKGROUND_CODE() {
            return AudioService.APP_IN_BACKGROUND_CODE;
        }

        public final int getAUDIO_CREATE_FAIL_CODE() {
            return AudioService.AUDIO_CREATE_FAIL_CODE;
        }

        public final int getAUDIO_INIT_FAIL_CODE() {
            return AudioService.AUDIO_INIT_FAIL_CODE;
        }

        public final int getAUDIO_INTERNAL_ERROR_CODE() {
            return AudioService.AUDIO_INTERNAL_ERROR_CODE;
        }

        public final int getAUDIO_PAUSE_ERROR_CODE() {
            return AudioService.AUDIO_PAUSE_ERROR_CODE;
        }

        public final int getAUDIO_STATE_ERROR_CODE() {
            return AudioService.AUDIO_STATE_ERROR_CODE;
        }

        public final int getCAUSE_INTERNAL_ERROR() {
            return AudioService.CAUSE_INTERNAL_ERROR;
        }

        public final int getCAUSE_UNKNOWN_COMMAND() {
            return AudioService.CAUSE_UNKNOWN_COMMAND;
        }

        public final int getCOMMAND_PAUSE() {
            return AudioService.COMMAND_PAUSE;
        }

        public final int getCOMMAND_PLAY() {
            return AudioService.COMMAND_PLAY;
        }

        public final int getCOMMAND_SEEK() {
            return AudioService.COMMAND_SEEK;
        }

        public final int getCOMMAND_STOP() {
            return AudioService.COMMAND_STOP;
        }

        public final void setAPP_IN_BACKGROUND_CODE(int i) {
            AudioService.APP_IN_BACKGROUND_CODE = i;
        }

        public final void setAUDIO_CREATE_FAIL_CODE(int i) {
            AudioService.AUDIO_CREATE_FAIL_CODE = i;
        }

        public final void setAUDIO_INTERNAL_ERROR_CODE(int i) {
            AudioService.AUDIO_INTERNAL_ERROR_CODE = i;
        }

        public final void setAUDIO_PAUSE_ERROR_CODE(int i) {
            AudioService.AUDIO_PAUSE_ERROR_CODE = i;
        }

        public final void setAUDIO_STATE_ERROR_CODE(int i) {
            AudioService.AUDIO_STATE_ERROR_CODE = i;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
