package com.bytedance.locallife.aweme.groupon.api;

import androidx.fragment.app.Fragment;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes17.dex */
public interface IHalfScreenGuideViewCreator {
    Fragment createView(String str);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ViewType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ViewType[] $VALUES;
        public static final ViewType COLLECT_PAGE;
        public final String type = "COLLECT_PAGE";
        public final String clz = "com.ss.android.ugc.aweme.collect.halfscreen.PoiCollectViewCreator";

        public static EnumEntries<ViewType> getEntries() {
            return $ENTRIES;
        }

        public final String getClz() {
            return this.clz;
        }

        public final String getType() {
            return this.type;
        }

        public static ViewType[] values() {
            return (ViewType[]) $VALUES.clone();
        }

        static {
            ViewType viewType = new ViewType();
            COLLECT_PAGE = viewType;
            ViewType[] viewTypeArr = {viewType};
            $VALUES = viewTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(viewTypeArr);
        }

        public static ViewType valueOf(String str) {
            return (ViewType) Enum.valueOf(ViewType.class, str);
        }
    }
}
