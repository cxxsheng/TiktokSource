package com.ss.android.ugc.aweme.tools.infini.voiceclone;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public abstract class VoiceCloneTaskError extends Error {
    public final int errorCode;
    public final String msg;
    public final String name;
    public final long taskStartTime;

    public static final class AuthKeyError extends VoiceCloneTaskError {
        public final int errorCode;
        public final String msg;
        public final long taskStartTime;

        @Override // com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneTaskError
        public int getErrorCode() {
            return this.errorCode;
        }

        @Override // com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneTaskError
        public String getMsg() {
            return this.msg;
        }

        @Override // com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneTaskError
        public long getTaskStartTime() {
            return this.taskStartTime;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AuthKeyError(String msg, int i, long j) {
            super("AuthKeyError", msg, i, j);
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.msg = msg;
            this.errorCode = i;
            this.taskStartTime = j;
        }
    }

    public static final class FetchEffectError extends VoiceCloneTaskError {
        public final int errorCode;
        public final String msg;
        public final long taskStartTime;

        @Override // com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneTaskError
        public int getErrorCode() {
            return this.errorCode;
        }

        @Override // com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneTaskError
        public String getMsg() {
            return this.msg;
        }

        @Override // com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneTaskError
        public long getTaskStartTime() {
            return this.taskStartTime;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FetchEffectError(String msg, int i, long j) {
            super("FetchEffectError", msg, i, j);
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.msg = msg;
            this.errorCode = i;
            this.taskStartTime = j;
        }
    }

    public static final class LokiCreateEffectError extends VoiceCloneTaskError {
        public final int errorCode;
        public final String msg;
        public final long taskStartTime;

        @Override // com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneTaskError
        public int getErrorCode() {
            return this.errorCode;
        }

        @Override // com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneTaskError
        public String getMsg() {
            return this.msg;
        }

        @Override // com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneTaskError
        public long getTaskStartTime() {
            return this.taskStartTime;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LokiCreateEffectError(String msg, int i, long j) {
            super("LokiCreateEffectError", msg, i, j);
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.msg = msg;
            this.errorCode = i;
            this.taskStartTime = j;
        }
    }

    public static final class OtherError extends VoiceCloneTaskError {
        public final int errorCode;
        public final String msg;
        public final long taskStartTime;

        @Override // com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneTaskError
        public int getErrorCode() {
            return this.errorCode;
        }

        @Override // com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneTaskError
        public String getMsg() {
            return this.msg;
        }

        @Override // com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneTaskError
        public long getTaskStartTime() {
            return this.taskStartTime;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OtherError(String msg, int i, long j) {
            super("OtherError", msg, i, j);
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.msg = msg;
            this.errorCode = i;
            this.taskStartTime = j;
        }
    }

    public static final class SamiCreateVoiceCloneError extends VoiceCloneTaskError {
        public final int errorCode;
        public final String msg;
        public final long taskStartTime;

        @Override // com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneTaskError
        public int getErrorCode() {
            return this.errorCode;
        }

        @Override // com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneTaskError
        public String getMsg() {
            return this.msg;
        }

        @Override // com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneTaskError
        public long getTaskStartTime() {
            return this.taskStartTime;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SamiCreateVoiceCloneError(String msg, int i, long j) {
            super("SamiCreateVoiceCloneError", msg, i, j);
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.msg = msg;
            this.errorCode = i;
            this.taskStartTime = j;
        }
    }

    public static final class UploadAudioFileError extends VoiceCloneTaskError {
        public final int errorCode;
        public final String msg;
        public final long taskStartTime;

        @Override // com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneTaskError
        public int getErrorCode() {
            return this.errorCode;
        }

        @Override // com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneTaskError
        public String getMsg() {
            return this.msg;
        }

        @Override // com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneTaskError
        public long getTaskStartTime() {
            return this.taskStartTime;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UploadAudioFileError(String msg, int i, long j) {
            super("UploadAudioFileError", msg, i, j);
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.msg = msg;
            this.errorCode = i;
            this.taskStartTime = j;
        }
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getName() {
        return this.name;
    }

    public long getTaskStartTime() {
        return this.taskStartTime;
    }

    public VoiceCloneTaskError(String str, String str2, int i, long j) {
        this.name = str;
        this.msg = str2;
        this.errorCode = i;
        this.taskStartTime = j;
    }
}
