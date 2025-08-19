package com.tt.miniapp.jsworker;

import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PreLaunchJsStatus {
    public static final Companion Companion = new Companion();
    public static final String PRE_LAUNCH_FILE_NAME = "tt-prelaunch.js";
    public final MiniAppFileDao fileDao;
    public final String fileName;
    public Throwable injectError;
    public Status status;
    public String uniqueId;

    @JvmStatic
    public static final String getFilename(MiniAppFileDao miniAppFileDao) {
        return Companion.getFilename(miniAppFileDao);
    }

    public static final String getPRE_LAUNCH_FILE_NAME() {
        return Companion.getPRE_LAUNCH_FILE_NAME();
    }

    public final void resetHandlePrefetch() {
        this.uniqueId = null;
    }

    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void getPRE_LAUNCH_FILE_NAME$annotations() {
        }

        public final String getPRE_LAUNCH_FILE_NAME() {
            return PreLaunchJsStatus.PRE_LAUNCH_FILE_NAME;
        }

        @JvmStatic
        public final String getFilename(MiniAppFileDao fileDao) {
            Intrinsics.checkNotNullParameter(fileDao, "fileDao");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fileDao.cachePkgId);
            sb.append('/');
            sb.append(getPRE_LAUNCH_FILE_NAME());
            return StringBuilderCache.release(sb);
        }
    }

    public final Throwable getInjectError() {
        return this.injectError;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public static abstract class Status {
        public final int id;

        public static final class Create extends Status {
            public static final Create INSTANCE = new Create();

            public Create() {
                super(0);
            }
        }

        public static final class HandlePreLaunchJs extends Status {
            public static final HandlePreLaunchJs INSTANCE = new HandlePreLaunchJs();

            public HandlePreLaunchJs() {
                super(2);
            }
        }

        public static final class InjectPreLaunchJs extends Status {
            public static final InjectPreLaunchJs INSTANCE = new InjectPreLaunchJs();

            public InjectPreLaunchJs() {
                super(1);
            }
        }

        public Status(int i) {
            this.id = i;
        }

        public final int compareTo(Status other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.compare(this.id, other.id);
        }
    }

    public final void setHandlePrefetchResult(String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        this.status = Status.HandlePreLaunchJs.INSTANCE;
        this.uniqueId = uniqueId;
    }

    public final void setInjectPreLaunchJsResult(Throwable th) {
        this.status = Status.InjectPreLaunchJs.INSTANCE;
        this.uniqueId = null;
        this.injectError = th;
    }

    public PreLaunchJsStatus(MiniAppFileDao fileDao) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        this.fileDao = fileDao;
        this.fileName = Companion.getFilename(fileDao);
        this.status = Status.Create.INSTANCE;
    }
}
