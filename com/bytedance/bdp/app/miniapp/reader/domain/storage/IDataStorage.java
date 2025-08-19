package com.bytedance.bdp.app.miniapp.reader.domain.storage;

import X.C2222881BsZ;
import com.bytedance.bdp.app.miniapp.reader.domain.model.raw.Chapter;

/* loaded from: classes43.dex */
public interface IDataStorage {
    boolean checkSwitch(SwitchType switchType);

    C2222881BsZ getChapterMetaById(String str, String str2);

    C2222881BsZ getChapterMetaByIndex(String str, int i);

    Chapter getContent(String str, String str2);

    C2222881BsZ getNextChapterMetaById(String str, String str2);

    C2222881BsZ getPreviousChapterMetaById(String str, String str2);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SwitchType {
        public static final /* synthetic */ SwitchType[] $VALUES;
        public static final SwitchType CONTENTS_WRITTEN_EVER;
        public final String key = "__contents_written_ever__";
        public final String dataType = "switch_contents_written_ever";

        public static SwitchType valueOf(String str) {
            return (SwitchType) Enum.valueOf(SwitchType.class, str);
        }

        public static SwitchType[] values() {
            return (SwitchType[]) $VALUES.clone();
        }

        public final String getDataType() {
            return this.dataType;
        }

        public final String getKey() {
            return this.key;
        }

        static {
            SwitchType switchType = new SwitchType();
            CONTENTS_WRITTEN_EVER = switchType;
            $VALUES = new SwitchType[]{switchType};
        }
    }
}
