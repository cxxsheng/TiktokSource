package com.bytedance.bdp.appbase.service.protocol.media;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.service.protocol.media.entity.AudioRecorderConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class RecorderService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public static final int COMMAND_START = 1;
    public static final int COMMAND_PAUSE = 2;
    public static final int COMMAND_RESUME = 3;
    public static final int COMMAND_STOP = 4;
    public static final int CAUSE_UNKNOWN_COMMAND = 1;
    public static final int CAUSE_INTERNAL_ERROR = 2;

    public interface Callback {
        void onFrameRecorded(byte[] bArr, boolean z);

        void onRecorderStateChange(String str, String str2);
    }

    public abstract void operateRecorder(int i, AudioRecorderConfig audioRecorderConfig);

    public abstract void registerRecorderCallback(Callback callback);

    public static final class Companion {
        public final int getCAUSE_INTERNAL_ERROR() {
            return RecorderService.CAUSE_INTERNAL_ERROR;
        }

        public final int getCAUSE_UNKNOWN_COMMAND() {
            return RecorderService.CAUSE_UNKNOWN_COMMAND;
        }

        public final int getCOMMAND_PAUSE() {
            return RecorderService.COMMAND_PAUSE;
        }

        public final int getCOMMAND_RESUME() {
            return RecorderService.COMMAND_RESUME;
        }

        public final int getCOMMAND_START() {
            return RecorderService.COMMAND_START;
        }

        public final int getCOMMAND_STOP() {
            return RecorderService.COMMAND_STOP;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecorderService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
