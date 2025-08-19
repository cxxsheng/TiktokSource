package com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes13.dex */
public final class RenderFrequencyManager {
    public final Map<String, Long> LIZ = new LinkedHashMap();
    public final Map<String, Long> LIZIZ = new LinkedHashMap();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RenderType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RenderType[] $VALUES;
        public static final RenderType POI_SEARCH_BAR_WORD;
        public final String type = "poi_search_bar_word";

        public static EnumEntries<RenderType> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }

        public static RenderType[] values() {
            return (RenderType[]) $VALUES.clone();
        }

        static {
            RenderType renderType = new RenderType();
            POI_SEARCH_BAR_WORD = renderType;
            RenderType[] renderTypeArr = {renderType};
            $VALUES = renderTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(renderTypeArr);
        }

        public static RenderType valueOf(String str) {
            return (RenderType) Enum.valueOf(RenderType.class, str);
        }
    }
}
