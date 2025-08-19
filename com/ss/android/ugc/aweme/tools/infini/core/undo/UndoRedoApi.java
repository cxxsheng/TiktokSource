package com.ss.android.ugc.aweme.tools.infini.core.undo;

import X.C0SM3;
import X.C0SM4;
import X.C0SM7;
import X.C0SM9;
import X.InterfaceC383470Ety;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.ugc.android.editor.core.listener.ActionType;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes10.dex */
public interface UndoRedoApi extends InterfaceC383470Ety, ViewModelStoreOwner {
    boolean EL(List<C0SM7> list);

    void Ew(NLEModel nLEModel, NLEModel nLEModel2);

    void Ez(String str, Object obj, ActionType actionType);

    boolean MV0(List<C0SM7> list);

    boolean Qx0();

    void Rn0(C0SM3 c0sm3);

    void clear();

    boolean gc0(List<C0SM7> list);

    boolean mi0();

    void pT(C0SM4 c0sm4);

    void yX(C0SM9 c0sm9);

    void zb0(C0SM9 c0sm9);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class OperationType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ OperationType[] $VALUES;
        public static final OperationType DONE;
        public static final OperationType REDO;
        public static final OperationType REMOVE;
        public static final OperationType UNDO;

        public static EnumEntries<OperationType> getEntries() {
            return $ENTRIES;
        }

        public static OperationType[] values() {
            return (OperationType[]) $VALUES.clone();
        }

        static {
            OperationType operationType = new OperationType("DONE", 0);
            DONE = operationType;
            OperationType operationType2 = new OperationType("UNDO", 1);
            UNDO = operationType2;
            OperationType operationType3 = new OperationType("REDO", 2);
            REDO = operationType3;
            OperationType operationType4 = new OperationType("REMOVE", 3);
            REMOVE = operationType4;
            OperationType[] operationTypeArr = {operationType, operationType2, operationType3, operationType4};
            $VALUES = operationTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(operationTypeArr);
        }

        public static OperationType valueOf(String str) {
            return (OperationType) Enum.valueOf(OperationType.class, str);
        }

        public OperationType(String str, int i) {
        }
    }
}
