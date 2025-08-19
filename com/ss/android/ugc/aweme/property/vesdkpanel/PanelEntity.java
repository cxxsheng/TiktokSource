package com.ss.android.ugc.aweme.property.vesdkpanel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes23.dex */
public interface PanelEntity {
    EditKind LIZ();

    String LIZIZ();

    void LIZJ(String str);

    boolean filter(String str);

    CharSequence getDescription();

    String getKey();

    void getOption();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EditKind {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EditKind[] $VALUES;
        public static final EditKind CheckBox;
        public static final EditKind MutiString;
        public static final EditKind String;

        public static EnumEntries<EditKind> getEntries() {
            return $ENTRIES;
        }

        public static EditKind[] values() {
            return (EditKind[]) $VALUES.clone();
        }

        static {
            EditKind editKind = new EditKind("CheckBox", 0);
            CheckBox = editKind;
            EditKind editKind2 = new EditKind("String", 1);
            String = editKind2;
            EditKind editKind3 = new EditKind("MutiString", 2);
            MutiString = editKind3;
            EditKind[] editKindArr = {editKind, editKind2, editKind3};
            $VALUES = editKindArr;
            $ENTRIES = EnumEntriesKt.enumEntries(editKindArr);
        }

        public static EditKind valueOf(String str) {
            return (EditKind) Enum.valueOf(EditKind.class, str);
        }

        public EditKind(String str, int i) {
        }
    }
}
