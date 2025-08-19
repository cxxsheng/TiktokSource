package com.ss.android.ugc.aweme.shortvideo.ui.task;

import X.C699960RQx;
import android.os.Handler;
import android.os.Message;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordTaskManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(628));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(627));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(633));
    public static RecordStatus LIZLLL = RecordStatus.RECORD_ON_NONE;
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(630));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(631));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(632));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(629));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class WorkSignal {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ WorkSignal[] $VALUES;
        public static final WorkSignal TASK_EXEC;

        public static EnumEntries<WorkSignal> getEntries() {
            return $ENTRIES;
        }

        public static WorkSignal[] values() {
            return (WorkSignal[]) $VALUES.clone();
        }

        static {
            WorkSignal workSignal = new WorkSignal();
            TASK_EXEC = workSignal;
            WorkSignal[] workSignalArr = {workSignal};
            $VALUES = workSignalArr;
            $ENTRIES = EnumEntriesKt.enumEntries(workSignalArr);
        }

        public static WorkSignal valueOf(String str) {
            return (WorkSignal) Enum.valueOf(WorkSignal.class, str);
        }
    }

    @JvmStatic
    public static final void LIZ(ITask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (LIZLLL.ordinal() != RecordStatus.RECORD_ON_UI_SHOW.ordinal() && !task.directlyRun()) {
            ((ConcurrentLinkedDeque) LJ.getValue()).addFirst(task);
        } else {
            task.run();
        }
    }

    @JvmStatic
    public static final void LIZIZ(ITask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (LIZLLL.ordinal() != RecordStatus.RECORD_ON_UI_SHOW.ordinal() && !task.directlyRun()) {
            ((ConcurrentLinkedDeque) LJ.getValue()).add(task);
        } else {
            task.run();
        }
    }

    @JvmStatic
    public static final void LIZJ(RecordStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if ((C699960RQx.LIZLLL || C699960RQx.LIZJ) && LIZLLL == status && status == RecordStatus.RECORD_ON_FIRST_FRAME) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeRecordStatus:");
        sb.append(status);
        StringBuilderCache.release(sb);
        LIZLLL = status;
        Handler handler = (Handler) LJFF.getValue();
        Message messageObtain = Message.obtain();
        messageObtain.what = LIZLLL.ordinal();
        handler.sendMessage(messageObtain);
    }
}
