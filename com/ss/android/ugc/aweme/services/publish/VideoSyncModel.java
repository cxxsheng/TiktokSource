package com.ss.android.ugc.aweme.services.publish;

import X.C0GHI;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class VideoSyncModel {
    public static String creationId;
    public static boolean hasData;
    public static boolean isOpenExclusive;
    public static boolean isOpenOriginal;
    public static boolean isOpenSync;
    public static final VideoSyncModel INSTANCE = new VideoSyncModel();
    public static boolean isPublic = true;

    public final String getCreationId() {
        return creationId;
    }

    public final boolean getHasData() {
        return hasData;
    }

    public final boolean isOpenExclusive() {
        return isOpenExclusive;
    }

    public final boolean isOpenOriginal() {
        return isOpenOriginal;
    }

    public final boolean isPublic() {
        return isPublic;
    }

    public final boolean isOpenSync() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isOpenSync:");
        sb.append(isOpenSync);
        sb.append("  isPublic:");
        sb.append(isPublic);
        sb.append(" VideoSyncModel = ");
        sb.append(INSTANCE);
        videoSyncStatusLog("isOpenSyncFun", StringBuilderCache.release(sb));
        if (isOpenSync && isPublic) {
            return true;
        }
        return false;
    }

    public final void setCreationId(String str) {
        creationId = str;
    }

    public final void setHasData(boolean z) {
        hasData = z;
    }

    public final void setIsOpenSync(boolean z) {
        isOpenSync = z;
    }

    public final void setOpenExclusive(boolean z) {
        isOpenExclusive = z;
    }

    public final void setOpenOriginal(boolean z) {
        isOpenOriginal = z;
    }

    public final void setPublic(boolean z) {
        isPublic = z;
    }

    public final void videoSyncStatusLog(String subTag, String message) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(message, "message");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(subTag);
        sb.append(":--->>>> ");
        sb.append(message);
        ToolsLogUtil.i(c0ghi, "VideoSyncStatus", StringBuilderCache.release(sb));
    }
}
