package com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class RecentlyAppImageLoader {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes25.dex */
    public static final class ImageFromSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ImageFromSource[] $VALUES;
        public static final ImageFromSource DISK_CACHE;
        public static final ImageFromSource LOCAL;
        public static final ImageFromSource MEMORY_CACHE;
        public static final ImageFromSource NETWORK;
        public static final ImageFromSource UNKNOWN;

        public static EnumEntries<ImageFromSource> getEntries() {
            return $ENTRIES;
        }

        public static ImageFromSource[] values() {
            return (ImageFromSource[]) $VALUES.clone();
        }

        static {
            ImageFromSource imageFromSource = new ImageFromSource("UNKNOWN", 0);
            UNKNOWN = imageFromSource;
            ImageFromSource imageFromSource2 = new ImageFromSource("NETWORK", 1);
            NETWORK = imageFromSource2;
            ImageFromSource imageFromSource3 = new ImageFromSource("MEMORY_CACHE", 2);
            MEMORY_CACHE = imageFromSource3;
            ImageFromSource imageFromSource4 = new ImageFromSource("DISK_CACHE", 3);
            DISK_CACHE = imageFromSource4;
            ImageFromSource imageFromSource5 = new ImageFromSource("LOCAL", 4);
            LOCAL = imageFromSource5;
            ImageFromSource[] imageFromSourceArr = {imageFromSource, imageFromSource2, imageFromSource3, imageFromSource4, imageFromSource5};
            $VALUES = imageFromSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(imageFromSourceArr);
        }

        public static ImageFromSource valueOf(String str) {
            return (ImageFromSource) Enum.valueOf(ImageFromSource.class, str);
        }

        public ImageFromSource(String str, int i) {
        }
    }

    public static void LIZ(long j, String imageUrl, int i, String str, ImageFromSource imageFromSource, String location) {
        long jUptimeMillis;
        if (j != -1) {
            jUptimeMillis = SystemClock.uptimeMillis() - j;
        } else {
            jUptimeMillis = 0;
        }
        String loadState = String.valueOf(i);
        if (str == null) {
            str = "";
        }
        String fromSource = String.valueOf(imageFromSource.ordinal());
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        Intrinsics.checkNotNullParameter(location, "location");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration", jUptimeMillis);
        eventMapBuilderNewBuilder.appendParam("image_url", imageUrl);
        eventMapBuilderNewBuilder.appendParam("load_status", loadState);
        eventMapBuilderNewBuilder.appendParam("load_status_desc", str);
        eventMapBuilderNewBuilder.appendParam("from_source", fromSource);
        eventMapBuilderNewBuilder.appendParam("location", location);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_home_sidebar_image_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.SideBarEventReport", "com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.SideBarEventReport", "mpHomeSidebarImageMonitor", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
