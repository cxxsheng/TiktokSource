package com.ss.android.ugc.tools.performance.check;

import X.C0R92;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class JumpProgressRuntimeException extends Throwable {
    public static final C0R92 Companion = new Object() { // from class: X.0R92
    };
    public final int code;
    public final String msg;

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public static final class MultiRecordDataError extends JumpProgressRuntimeException {
        public MultiRecordDataError() {
            super("recordData is null", -50015);
        }
    }

    public static final class BitmapSaveErrorException extends JumpProgressRuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BitmapSaveErrorException(String msg) {
            super(msg, -40002);
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    }

    public static final class BuildPageActionError extends JumpProgressRuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BuildPageActionError(String msg) {
            super(msg, -50010);
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    }

    public static final class ConcatMultiVideoError extends JumpProgressRuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConcatMultiVideoError(String msg) {
            super(msg, -50011);
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    }

    public static final class ConcatSingleVideoError extends JumpProgressRuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConcatSingleVideoError(String msg) {
            super(msg, -50010);
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    }

    public static final class EffectFrameFetchError extends JumpProgressRuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EffectFrameFetchError(String msg) {
            super(msg, -50001);
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    }

    public static final class OriginFrameFetchError extends JumpProgressRuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OriginFrameFetchError(String msg) {
            super(msg, -50002);
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    }

    public static final class RecordStateError extends JumpProgressRuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecordStateError(String msg) {
            super(msg, -50005);
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    }

    public static final class UnknownException extends JumpProgressRuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnknownException(String msg) {
            super(msg, -40000);
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JumpProgressRuntimeException(String msg, int i) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.msg = msg;
        this.code = i;
    }
}
