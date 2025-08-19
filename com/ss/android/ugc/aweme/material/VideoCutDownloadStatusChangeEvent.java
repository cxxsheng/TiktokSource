package com.ss.android.ugc.aweme.material;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.util.HashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class VideoCutDownloadStatusChangeEvent {
    public static final /* synthetic */ int LJ = 0;
    public final EventType LIZ;
    public final DownloadInfo LIZIZ;
    public final int LIZJ;
    public final HashMap<String, String> LIZLLL;

    public VideoCutDownloadStatusChangeEvent() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoCutDownloadStatusChangeEvent)) {
            return false;
        }
        VideoCutDownloadStatusChangeEvent videoCutDownloadStatusChangeEvent = (VideoCutDownloadStatusChangeEvent) obj;
        return this.LIZ == videoCutDownloadStatusChangeEvent.LIZ && Intrinsics.areEqual(this.LIZIZ, videoCutDownloadStatusChangeEvent.LIZIZ) && this.LIZJ == videoCutDownloadStatusChangeEvent.LIZJ && Intrinsics.areEqual(this.LIZLLL, videoCutDownloadStatusChangeEvent.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        DownloadInfo downloadInfo = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (downloadInfo == null ? 0 : downloadInfo.hashCode())) * 31) + this.LIZJ) * 31;
        HashMap<String, String> map = this.LIZLLL;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoCutDownloadStatusChangeEvent(eventType=");
        sb.append(this.LIZ);
        sb.append(", downloadInfo=");
        sb.append(this.LIZIZ);
        sb.append(", progress=");
        sb.append(this.LIZJ);
        sb.append(", trackMap=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EventType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EventType[] $VALUES;
        public static final EventType DOWNLOAD_ACTIVE;
        public static final EventType DOWNLOAD_FAILED;
        public static final EventType DOWNLOAD_FINISHED;
        public static final EventType DOWNLOAD_PAUSED;
        public static final EventType DOWNLOAD_START;
        public static final EventType IDLE;
        public static final EventType INSTALLED;

        public static EnumEntries<EventType> getEntries() {
            return $ENTRIES;
        }

        public static EventType[] values() {
            return (EventType[]) $VALUES.clone();
        }

        static {
            EventType eventType = new EventType("IDLE", 0);
            IDLE = eventType;
            EventType eventType2 = new EventType("DOWNLOAD_START", 1);
            DOWNLOAD_START = eventType2;
            EventType eventType3 = new EventType("DOWNLOAD_ACTIVE", 2);
            DOWNLOAD_ACTIVE = eventType3;
            EventType eventType4 = new EventType("DOWNLOAD_PAUSED", 3);
            DOWNLOAD_PAUSED = eventType4;
            EventType eventType5 = new EventType("DOWNLOAD_FAILED", 4);
            DOWNLOAD_FAILED = eventType5;
            EventType eventType6 = new EventType("INSTALLED", 5);
            INSTALLED = eventType6;
            EventType eventType7 = new EventType("DOWNLOAD_FINISHED", 6);
            DOWNLOAD_FINISHED = eventType7;
            EventType[] eventTypeArr = {eventType, eventType2, eventType3, eventType4, eventType5, eventType6, eventType7};
            $VALUES = eventTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventTypeArr);
        }

        public static EventType valueOf(String str) {
            return (EventType) Enum.valueOf(EventType.class, str);
        }

        public EventType(String str, int i) {
        }
    }

    public VideoCutDownloadStatusChangeEvent(EventType eventType, DownloadInfo downloadInfo, HashMap map, int i) {
        downloadInfo = (i & 2) != 0 ? null : downloadInfo;
        int downloadProcess = 0;
        if ((i & 4) != 0 && downloadInfo != null) {
            downloadProcess = downloadInfo.getDownloadProcess();
        }
        map = (i & 8) != 0 ? null : map;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = eventType;
        this.LIZIZ = downloadInfo;
        this.LIZJ = downloadProcess;
        this.LIZLLL = map;
    }
}
