package com.bytedance.bdp.appbase.service.protocol.media;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BdpAudioResult;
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

    public abstract String addAudioTrack(String str, JSONArray jSONArray, MediaEditListener mediaEditListener);

    public abstract void createAudioInstance(String str, ResultCallback<Integer> resultCallback);

    public abstract void destroyAudioInstance(int i, ResultLessCallback resultLessCallback);

    public abstract BdpAudioResult getAudioState(int i);

    public abstract void onEnterBackground();

    public abstract void onEnterForeground();

    public abstract void operateAudio(int i, int i2, ResultLessCallback resultLessCallback, Object... objArr);

    public abstract void releaseAllPlayers();

    public abstract void setAudioState(String str, ResultLessCallback resultLessCallback);

    public static final class Companion {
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
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
