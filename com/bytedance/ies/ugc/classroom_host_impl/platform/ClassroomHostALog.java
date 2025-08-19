package com.bytedance.ies.ugc.classroom_host_impl.platform;

import com.bytedance.classroom.hostapi.platform.IHostALog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.alog.middleware.ALogService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ClassroomHostALog implements IHostALog {
    private final boolean isDebug() {
        return false;
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostALog
    public void d(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ALogService.dSafely(tag, str);
        isDebug();
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostALog
    public void e(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ALogService.LIZ(tag, str);
        isDebug();
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostALog
    public void i(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ALogService.LIZLLL(tag, str);
        isDebug();
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostALog
    public void v(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ALogService.LJFF(tag, str);
        isDebug();
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostALog
    public void w(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ALogService.LJI(tag, str);
        isDebug();
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostALog
    public void e(String str, Throwable th) {
        String message;
        ALogService.LIZJ(str, th);
        if (isDebug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trInfo: ");
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            sb.append(message);
            StringBuilderCache.release(sb);
        }
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostALog
    public void w(String str, Throwable th) {
        String message;
        ALogService.LJIIIIZZ(str, th);
        if (isDebug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" trInfo: ");
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            sb.append(message);
            StringBuilderCache.release(sb);
        }
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostALog
    public void e(String tag, String str, Throwable th) {
        String message;
        Intrinsics.checkNotNullParameter(tag, "tag");
        ALogService.LIZIZ(tag, str, th);
        if (isDebug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("msg: ");
            sb.append(str);
            sb.append(" trInfo: ");
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            sb.append(message);
            StringBuilderCache.release(sb);
        }
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostALog
    public void w(String tag, String str, Throwable th) {
        String message;
        Intrinsics.checkNotNullParameter(tag, "tag");
        ALogService.LJII(tag, str, th);
        if (isDebug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("msg: ");
            sb.append(str);
            sb.append(" trInfo: ");
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            sb.append(message);
            StringBuilderCache.release(sb);
        }
    }
}
