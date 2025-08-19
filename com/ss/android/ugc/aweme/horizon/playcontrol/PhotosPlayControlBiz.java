package com.ss.android.ugc.aweme.horizon.playcontrol;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PhotosPlayControlBiz {
    public final Page LIZ;
    public final int LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Page {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Page[] $VALUES;
        public static final Page All;
        public static final Page Detail;
        public static final Page Feed;

        public static EnumEntries<Page> getEntries() {
            return $ENTRIES;
        }

        public static Page[] values() {
            return (Page[]) $VALUES.clone();
        }

        static {
            Page page = new Page("Feed", 0);
            Feed = page;
            Page page2 = new Page("Detail", 1);
            Detail = page2;
            Page page3 = new Page("All", 2);
            All = page3;
            Page[] pageArr = {page, page2, page3};
            $VALUES = pageArr;
            $ENTRIES = EnumEntriesKt.enumEntries(pageArr);
        }

        public static Page valueOf(String str) {
            return (Page) Enum.valueOf(Page.class, str);
        }

        public Page(String str, int i) {
        }
    }

    public PhotosPlayControlBiz(String bizName, Page scene, int i) {
        Intrinsics.checkNotNullParameter(bizName, "bizName");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = i;
    }
}
