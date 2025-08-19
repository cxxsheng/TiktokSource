package com.ss.android.ugc.aweme.memories.cloudalbum.utils;

import X.C2268221DjV;
import X.C440250H8a;
import X.C528890Khw;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EcFileUtils {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class WorkspaceDir {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ WorkspaceDir[] $VALUES;
        public static final WorkspaceDir DOWNLOADS;
        public static final WorkspaceDir IMAGE;
        public static final WorkspaceDir PREVIEW;
        public static final WorkspaceDir SDK;
        public static final WorkspaceDir UPLOAD;
        public static final WorkspaceDir VIDEO_INFO;

        public static EnumEntries<WorkspaceDir> getEntries() {
            return $ENTRIES;
        }

        public static WorkspaceDir[] values() {
            return (WorkspaceDir[]) $VALUES.clone();
        }

        static {
            WorkspaceDir workspaceDir = new WorkspaceDir("DOWNLOADS", 0);
            DOWNLOADS = workspaceDir;
            WorkspaceDir workspaceDir2 = new WorkspaceDir("PREVIEW", 1);
            PREVIEW = workspaceDir2;
            WorkspaceDir workspaceDir3 = new WorkspaceDir("SDK", 2);
            SDK = workspaceDir3;
            WorkspaceDir workspaceDir4 = new WorkspaceDir("IMAGE", 3);
            IMAGE = workspaceDir4;
            WorkspaceDir workspaceDir5 = new WorkspaceDir("VIDEO_INFO", 4);
            VIDEO_INFO = workspaceDir5;
            WorkspaceDir workspaceDir6 = new WorkspaceDir("UPLOAD", 5);
            UPLOAD = workspaceDir6;
            WorkspaceDir[] workspaceDirArr = {workspaceDir, workspaceDir2, workspaceDir3, workspaceDir4, workspaceDir5, workspaceDir6};
            $VALUES = workspaceDirArr;
            $ENTRIES = EnumEntriesKt.enumEntries(workspaceDirArr);
        }

        public static WorkspaceDir valueOf(String str) {
            return (WorkspaceDir) Enum.valueOf(WorkspaceDir.class, str);
        }

        public WorkspaceDir(String str, int i) {
        }
    }

    public static String LIZIZ() {
        return C2268221DjV.LIZ().LIZ().getFileProvider().LJ("cloud_album");
    }

    public static boolean LIZ(String str) {
        FileInputStream fileInputStreamLJIILJJIL;
        if (str != null && str.length() != 0 && (fileInputStreamLJIILJJIL = FileAdapterUtils.LJIILJJIL(0, str)) != null) {
            C440250H8a.LIZJ(fileInputStreamLJIILJJIL);
            return true;
        }
        return false;
    }

    public static String LIZJ(WorkspaceDir workspaceDir) {
        String str;
        Intrinsics.checkNotNullParameter(workspaceDir, "workspaceDir");
        switch (C528890Khw.LIZ[workspaceDir.ordinal()]) {
            case 1:
                str = "cloud_album/downloads";
                break;
            case 2:
                str = "cloud_album/preview";
                break;
            case 3:
                str = "cloud_album/sdk";
                break;
            case 4:
                str = "cloud_album/image";
                break;
            case 5:
                str = "cloud_album/videoinfo";
                break;
            case 6:
                str = "cloud_album/upload";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String strLJ = C2268221DjV.LIZ().LIZ().getFileProvider().LJ(str);
        FileUtils.ensureDirExists(new File(strLJ));
        return strLJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZLLL(java.lang.String r7) {
        /*
            r6 = 1
            r1 = 0
            if (r7 == 0) goto L86
            int r0 = r7.length()
            if (r0 == 0) goto L86
            r0 = 0
        Lb:
            r3 = 0
            java.lang.String r5 = "try rename "
            if (r0 != 0) goto Lbc
            java.lang.String r2 = ".mov"
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r7, r2, r1, r0, r3)
            if (r0 == 0) goto La5
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = kotlin.text.StringsKt.removeSuffix(r7, r2)
            r1.append(r0)
            java.lang.String r0 = ".mp4"
            r1.append(r0)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L41
            java.io.File r1 = new java.io.File
            r1.<init>(r4)
            boolean r0 = r1.exists()
            if (r0 == 0) goto L41
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r1)
        L41:
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L84
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L84
            java.io.File r2 = new java.io.File
            r2.<init>(r7)
            java.io.File r1 = new java.io.File
            r1.<init>(r4)
            boolean r0 = r2.exists()
            if (r0 == 0) goto L84
            boolean r0 = r2.renameTo(r1)
            if (r0 == 0) goto L84
        L63:
            java.lang.String r0 = " to "
            if (r6 != 0) goto L88
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r5)
            r1.append(r7)
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = " fail"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C501180JeL.LIZ(r0)
            return r3
        L84:
            r6 = 0
            goto L63
        L86:
            r0 = 1
            goto Lb
        L88:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r5)
            r1.append(r7)
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = " success"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C501180JeL.LIZ(r0)
            return r4
        La5:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r5)
            r1.append(r7)
            java.lang.String r0 = " fail cause it's not ended with mov"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C501180JeL.LIZ(r0)
            return r3
        Lbc:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r5)
            r1.append(r7)
            java.lang.String r0 = " fail cause it's null"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C501180JeL.LIZ(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcFileUtils.LIZLLL(java.lang.String):java.lang.String");
    }

    public static void LJ(File file, InputStream inputStream) throws Throwable {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        Throwable th = null;
        try {
            ByteStreamsKt.copyTo$default(inputStream, fileOutputStream, 0, 2, null);
            CloseableKt.closeFinally(fileOutputStream, null);
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mem1.clo2.ut.ecf8", "wrtfi", "java/lang/Throwable", ProfileManager.VERSION);
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                throw th2;
            } catch (Throwable th4) {
                th = th4;
                th = th2;
                CloseableKt.closeFinally(fileOutputStream, th);
                throw th;
            }
        }
    }
}
