package com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.abs;

import X.InterfaceC845510WzS;
import android.util.SparseArray;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* loaded from: classes14.dex */
public final class Composer<CV extends InterfaceC845510WzS, V extends View, P extends KProperty1<CV, ? extends V>> {
    public final V LIZ;
    public final SparseArray<List<Runnable>> LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TaskType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TaskType[] $VALUES;
        public static final TaskType COMMON;
        public static final TaskType MIDDLE;
        public static final TaskType SPECIAL;
        public final int priority;

        public static EnumEntries<TaskType> getEntries() {
            return $ENTRIES;
        }

        public final int getPriority() {
            return this.priority;
        }

        public static TaskType[] values() {
            return (TaskType[]) $VALUES.clone();
        }

        static {
            TaskType taskType = new TaskType("SPECIAL", 0, 1);
            SPECIAL = taskType;
            TaskType taskType2 = new TaskType("MIDDLE", 1, 2);
            MIDDLE = taskType2;
            TaskType taskType3 = new TaskType("COMMON", 2, 3);
            COMMON = taskType3;
            TaskType[] taskTypeArr = {taskType, taskType2, taskType3};
            $VALUES = taskTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(taskTypeArr);
        }

        public static TaskType valueOf(String str) {
            return (TaskType) Enum.valueOf(TaskType.class, str);
        }

        public TaskType(String str, int i, int i2) {
            this.priority = i2;
        }
    }

    public Composer(CV container, P property) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(property, "property");
        this.LIZ = (V) property.get(container);
        this.LIZIZ = new SparseArray<>();
    }

    public final void LIZ(TaskType type, final Function1<? super V, Unit> action) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(action, "action");
        final V v = this.LIZ;
        if (v == null) {
            return;
        }
        List<Runnable> arrayList = this.LIZIZ.get(type.getPriority());
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.LIZIZ.append(type.getPriority(), arrayList);
        }
        arrayList.add(new Runnable() { // from class: X.0WzQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                action.invoke(v);
            }
        });
    }
}
