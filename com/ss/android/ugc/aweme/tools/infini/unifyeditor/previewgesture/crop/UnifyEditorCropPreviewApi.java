package com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop;

import X.C692300Qyv;
import X.C767620Tx7;
import X.InterfaceC383470Ety;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.crop.UnifyEditorCropPanelComponent$onCreate$2$1;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.crop.UnifyEditorCropPanelComponent$onCreate$2$2;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes11.dex */
public interface UnifyEditorCropPreviewApi extends InterfaceC383470Ety {
    MutableLiveData Ab1();

    int E();

    boolean IY();

    void LX();

    C692300Qyv Z21();

    void fZ0();

    int getResourceType();

    void ik1(C767620Tx7 c767620Tx7);

    boolean isPlaying();

    void kw0(SaveCropInfoFrom saveCropInfoFrom);

    void nW(UnifyEditorCropPanelComponent$onCreate$2$1 unifyEditorCropPanelComponent$onCreate$2$1);

    C692300Qyv nj1();

    void pause();

    void reset();

    void resume();

    void un(UnifyEditorCropPanelComponent$onCreate$2$2 unifyEditorCropPanelComponent$onCreate$2$2);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SaveCropInfoFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SaveCropInfoFrom[] $VALUES;
        public static final SaveCropInfoFrom CONFIRM_CLICK;
        public static final SaveCropInfoFrom SCREEN_WIDTH_CHANGE;
        public static final SaveCropInfoFrom SWITCH_FUNCTION;
        public static final SaveCropInfoFrom SWITCH_TO_LAST;
        public static final SaveCropInfoFrom SWITCH_TO_NEXT;
        public static final SaveCropInfoFrom THUMBNAIL_CLICK;

        public static EnumEntries<SaveCropInfoFrom> getEntries() {
            return $ENTRIES;
        }

        public static SaveCropInfoFrom[] values() {
            return (SaveCropInfoFrom[]) $VALUES.clone();
        }

        static {
            SaveCropInfoFrom saveCropInfoFrom = new SaveCropInfoFrom("CONFIRM_CLICK", 0);
            CONFIRM_CLICK = saveCropInfoFrom;
            SaveCropInfoFrom saveCropInfoFrom2 = new SaveCropInfoFrom("SWITCH_TO_NEXT", 1);
            SWITCH_TO_NEXT = saveCropInfoFrom2;
            SaveCropInfoFrom saveCropInfoFrom3 = new SaveCropInfoFrom("SWITCH_TO_LAST", 2);
            SWITCH_TO_LAST = saveCropInfoFrom3;
            SaveCropInfoFrom saveCropInfoFrom4 = new SaveCropInfoFrom("THUMBNAIL_CLICK", 3);
            THUMBNAIL_CLICK = saveCropInfoFrom4;
            SaveCropInfoFrom saveCropInfoFrom5 = new SaveCropInfoFrom("SWITCH_FUNCTION", 4);
            SWITCH_FUNCTION = saveCropInfoFrom5;
            SaveCropInfoFrom saveCropInfoFrom6 = new SaveCropInfoFrom("SCREEN_WIDTH_CHANGE", 5);
            SCREEN_WIDTH_CHANGE = saveCropInfoFrom6;
            SaveCropInfoFrom[] saveCropInfoFromArr = {saveCropInfoFrom, saveCropInfoFrom2, saveCropInfoFrom3, saveCropInfoFrom4, saveCropInfoFrom5, saveCropInfoFrom6};
            $VALUES = saveCropInfoFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(saveCropInfoFromArr);
        }

        public static SaveCropInfoFrom valueOf(String str) {
            return (SaveCropInfoFrom) Enum.valueOf(SaveCropInfoFrom.class, str);
        }

        public SaveCropInfoFrom(String str, int i) {
        }
    }
}
