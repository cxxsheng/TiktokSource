package com.ss.android.ugc.aweme.tools.infini.subtitle;

import X.C689040Qtf;
import X.C705340Rer;
import X.C727670SZm;
import X.InterfaceC383470Ety;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes10.dex */
public interface InfiniSubtitleApi extends InterfaceC383470Ety {
    void Aa();

    boolean F7();

    C705340Rer<Unit> L1();

    boolean LJIIIIZZ();

    C705340Rer<Unit> V6();

    void Vb();

    void a9(int i, int i2, String str, String str2);

    void bd();

    void dh();

    void jc(String str);

    void qL0(C727670SZm c727670SZm);

    C689040Qtf<Boolean> w();

    void w81(boolean z, boolean z2);

    void xa(StickerItemModel stickerItemModel);

    LiveData<Boolean> y0();

    void yR(String str);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class UndoRedoType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UndoRedoType[] $VALUES;
        public static final UndoRedoType ADD;
        public static final UndoRedoType DELETE;
        public static final UndoRedoType UPDATE;

        public static EnumEntries<UndoRedoType> getEntries() {
            return $ENTRIES;
        }

        public static UndoRedoType[] values() {
            return (UndoRedoType[]) $VALUES.clone();
        }

        static {
            UndoRedoType undoRedoType = new UndoRedoType("ADD", 0);
            ADD = undoRedoType;
            UndoRedoType undoRedoType2 = new UndoRedoType("DELETE", 1);
            DELETE = undoRedoType2;
            UndoRedoType undoRedoType3 = new UndoRedoType("UPDATE", 2);
            UPDATE = undoRedoType3;
            UndoRedoType[] undoRedoTypeArr = {undoRedoType, undoRedoType2, undoRedoType3};
            $VALUES = undoRedoTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(undoRedoTypeArr);
        }

        public static UndoRedoType valueOf(String str) {
            return (UndoRedoType) Enum.valueOf(UndoRedoType.class, str);
        }

        public UndoRedoType(String str, int i) {
        }
    }
}
