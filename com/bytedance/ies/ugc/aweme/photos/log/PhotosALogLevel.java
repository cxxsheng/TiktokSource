package com.bytedance.ies.ugc.aweme.photos.log;

import com.bytedance.ies.ugc.aweme.category.utils.ILogLevel;
import com.ss.android.agilelogger.ALog;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PhotosALogLevel implements ILogLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PhotosALogLevel[] $VALUES;
    public static final PhotosALogLevel DEBUG;
    public static final PhotosALogLevel ERROR;
    public static final PhotosALogLevel INFO;
    public static final PhotosALogLevel VERBOSE;
    public static final PhotosALogLevel WARN;
    public final int priorityLevel;

    public static EnumEntries<PhotosALogLevel> getEntries() {
        return $ENTRIES;
    }

    public int getPriorityLevel() {
        return this.priorityLevel;
    }

    public static PhotosALogLevel[] values() {
        return (PhotosALogLevel[]) $VALUES.clone();
    }

    static {
        PhotosALogLevel photosALogLevel = new PhotosALogLevel("VERBOSE", 0, 2);
        VERBOSE = photosALogLevel;
        PhotosALogLevel photosALogLevel2 = new PhotosALogLevel("DEBUG", 1, 3);
        DEBUG = photosALogLevel2;
        PhotosALogLevel photosALogLevel3 = new PhotosALogLevel("INFO", 2, 4);
        INFO = photosALogLevel3;
        PhotosALogLevel photosALogLevel4 = new PhotosALogLevel("WARN", 3, 5);
        WARN = photosALogLevel4;
        PhotosALogLevel photosALogLevel5 = new PhotosALogLevel("ERROR", 4, 6);
        ERROR = photosALogLevel5;
        PhotosALogLevel[] photosALogLevelArr = {photosALogLevel, photosALogLevel2, photosALogLevel3, photosALogLevel4, photosALogLevel5};
        $VALUES = photosALogLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(photosALogLevelArr);
    }

    public static PhotosALogLevel valueOf(String str) {
        return (PhotosALogLevel) Enum.valueOf(PhotosALogLevel.class, str);
    }

    @Override // com.bytedance.ies.ugc.aweme.category.utils.ILogLevel
    public void printMsg(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        int priorityLevel = getPriorityLevel();
        if (priorityLevel != 2) {
            if (priorityLevel != 3) {
                if (priorityLevel != 4) {
                    if (priorityLevel != 5) {
                        if (priorityLevel == 6) {
                            Lazy lazy = PhotosALog.LIZ;
                            PhotosALog.LIZJ(6, tag, msg);
                            return;
                        }
                        return;
                    }
                    Lazy lazy2 = PhotosALog.LIZ;
                    PhotosALog.LIZJ(5, tag, msg);
                    return;
                }
                PhotosALog.LIZIZ(tag, msg);
                return;
            }
            PhotosALog.LIZ(tag, msg);
            return;
        }
        Lazy lazy3 = PhotosALog.LIZ;
        PhotosALog.LIZJ(2, tag, msg);
    }

    public final void printErr$lbusiness_api_release(String tag, Throwable e) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(e, "e");
        int priorityLevel = getPriorityLevel();
        if (priorityLevel != 2) {
            if (priorityLevel != 3) {
                if (priorityLevel != 4) {
                    if (priorityLevel != 5) {
                        if (priorityLevel == 6) {
                            Lazy lazy = PhotosALog.LIZ;
                            ALog.LogInstance logInstance = (ALog.LogInstance) PhotosALog.LIZ.getValue();
                            if (logInstance != null) {
                                logInstance.LIZIZ(6, tag, e);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    Lazy lazy2 = PhotosALog.LIZ;
                    ALog.LogInstance logInstance2 = (ALog.LogInstance) PhotosALog.LIZ.getValue();
                    if (logInstance2 == null) {
                        return;
                    }
                    logInstance2.LIZIZ(5, tag, e);
                    return;
                }
                Lazy lazy3 = PhotosALog.LIZ;
                ALog.LogInstance logInstance3 = (ALog.LogInstance) PhotosALog.LIZ.getValue();
                if (logInstance3 == null) {
                    return;
                }
                logInstance3.LIZIZ(4, tag, e);
                return;
            }
            Lazy lazy4 = PhotosALog.LIZ;
            ALog.LogInstance logInstance4 = (ALog.LogInstance) PhotosALog.LIZ.getValue();
            if (logInstance4 == null) {
                return;
            }
            logInstance4.LIZIZ(3, tag, e);
            return;
        }
        Lazy lazy5 = PhotosALog.LIZ;
        ALog.LogInstance logInstance5 = (ALog.LogInstance) PhotosALog.LIZ.getValue();
        if (logInstance5 == null) {
            return;
        }
        logInstance5.LIZIZ(2, tag, e);
    }

    public PhotosALogLevel(String str, int i, int i2) {
        this.priorityLevel = i2;
    }

    public void printErr(String tag, String msg, Throwable e) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(e, "e");
        printErr$lbusiness_api_release(tag, e);
    }
}
