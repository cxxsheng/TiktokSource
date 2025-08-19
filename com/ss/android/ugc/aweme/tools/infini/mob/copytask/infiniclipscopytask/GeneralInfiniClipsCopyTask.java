package com.ss.android.ugc.aweme.tools.infini.mob.copytask.infiniclipscopytask;

import X.C0HJ8;
import X.C0TWS;
import X.C2268221DjV;
import X.C757900ThR;
import X.InterfaceC429180GlV;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class GeneralInfiniClipsCopyTask {
    public final List<File> LIZ;
    public final DraftResourceType LIZIZ;
    public final Function1<File, String> LIZJ;
    public final InterfaceC429180GlV LIZLLL;
    public final C0TWS LJ;

    public final void LIZ() throws FileLenIsZeroException, FileNotFoundException {
        for (File file : this.LIZ) {
            if (file.exists()) {
                if (file.length() == 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("File Path:");
                    sb.append(file.getAbsolutePath());
                    sb.append(" length is zero");
                    throw new FileLenIsZeroException(StringBuilderCache.release(sb));
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("File Path:");
                sb2.append(file.getAbsolutePath());
                sb2.append(" not exist");
                throw new FileNotFoundException(StringBuilderCache.release(sb2));
            }
        }
    }

    public static final class FileLenIsZeroException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FileLenIsZeroException(String s) {
            super(s);
            Intrinsics.checkNotNullParameter(s, "s");
        }
    }

    public final void LIZLLL(File file) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZLLL.LIZ(file.getAbsolutePath(), this.LIZJ.invoke(file), this.LIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[copyFilesToTargetDraftDic]: copy ");
        sb.append(file);
        sb.append(" spend: ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public static String LIZIZ(File file) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] byteArray = null;
        byteArray = null;
        byteArray = null;
        Closeable closeable = null;
        if (file.length() > 500) {
            FileInputStream fileInputStreamLIZJ = C757900ThR.LIZJ(file);
            try {
                if (fileInputStreamLIZJ != null) {
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream(LivePhotoEditExperiments.DEFAULT);
                        try {
                            C757900ThR.LIZIZ(fileInputStreamLIZJ, byteArrayOutputStream);
                            byteArray = byteArrayOutputStream.toByteArray();
                            file = byteArrayOutputStream;
                        } catch (IOException e) {
                            e = e;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.mob.cop.inf33.gen16", "reainpstr1", "java/io/IOException", ProfileManager.VERSION);
                            file = byteArrayOutputStream;
                            C757900ThR.LIZ(file);
                            return C0HJ8.LIZJ(byteArray);
                        }
                    } catch (IOException e2) {
                        e = e2;
                        byteArrayOutputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        C757900ThR.LIZ(closeable);
                        throw th;
                    }
                    C757900ThR.LIZ(file);
                }
                return C0HJ8.LIZJ(byteArray);
            } catch (Throwable th2) {
                th = th2;
                closeable = file;
            }
        } else {
            return C0HJ8.LIZ(file, null);
        }
    }

    public final boolean LIZJ(File file) {
        File fileLIZ = this.LJ.LIZ(file);
        if (!fileLIZ.exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[isSrcEquals2TargetFile]: targetFileInDraft: ");
            sb.append(fileLIZ);
            sb.append(" not exist");
            DraftMonitorLog.LJI(StringBuilderCache.release(sb));
            return false;
        }
        long length = file.length();
        long length2 = fileLIZ.length();
        if (length != length2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[isSrcEquals2TargetFile]: src: ");
            sb2.append(file);
            sb2.append(" length: ");
            sb2.append(length);
            sb2.append(" target: ");
            sb2.append(fileLIZ);
            sb2.append(" length: ");
            sb2.append(length2);
            sb2.append(" not equal");
            DraftMonitorLog.LJI(StringBuilderCache.release(sb2));
            return false;
        }
        if (!Intrinsics.areEqual(LIZIZ(file), LIZIZ(fileLIZ))) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[isSrcEquals2TargetFile]: src: ");
            sb3.append(file);
            sb3.append(" target: ");
            sb3.append(fileLIZ);
            sb3.append(" md5 not equal");
            DraftMonitorLog.LJI(StringBuilderCache.release(sb3));
            return false;
        }
        return true;
    }

    public GeneralInfiniClipsCopyTask(String str, List pendingCopiedFiles, DraftResourceType targetDraftDicType) {
        AFLambdaS363S0000000_10 fileNameMapper = AFLambdaS363S0000000_10.get$arr$(43);
        Intrinsics.checkNotNullParameter(pendingCopiedFiles, "pendingCopiedFiles");
        Intrinsics.checkNotNullParameter(targetDraftDicType, "targetDraftDicType");
        Intrinsics.checkNotNullParameter(fileNameMapper, "fileNameMapper");
        this.LIZ = pendingCopiedFiles;
        this.LIZIZ = targetDraftDicType;
        this.LIZJ = fileNameMapper;
        DraftPathService draftPathServiceLJ = C2268221DjV.LIZ().LJLL().LJ(str);
        this.LIZLLL = draftPathServiceLJ;
        this.LJ = new C0TWS(draftPathServiceLJ, targetDraftDicType, fileNameMapper);
    }
}
