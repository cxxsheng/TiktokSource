package com.bytedance.oscar.filecache.extension;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.oscar.filecache.service.FileCacheService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.Comparator;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.io.FilesKt__FileTreeWalkKt;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes21.dex */
public final class FileExtensionKt {
    public static final void LIZ(File file) {
        try {
            file.mkdirs();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.os.filecache.ext1.FileExtensionKt", "ensureDirExist", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static final Sequence<File> LIZJ(final File file, final boolean z) {
        return SequencesKt___SequencesKt.sortedWith(SequencesKt___SequencesKt.filter(FilesKt__FileTreeWalkKt.walk$default(file, null, 1, null), new Function1<File, Boolean>() { // from class: com.bytedance.oscar.filecache.extension.FileExtensionKt$traverseCache$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ java.lang.Boolean invoke(java.io.File r3) {
                /*
                    r2 = this;
                    java.io.File r3 = (java.io.File) r3
                    boolean r0 = r3
                    if (r0 == 0) goto L26
                    boolean r0 = r3.isDirectory()
                    if (r0 == 0) goto L24
                    java.lang.String r1 = r3.getPath()
                    java.io.File r0 = r2
                    java.lang.String r0 = r0.getPath()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    r1 = 1
                    r0 = r0 ^ 1
                    if (r0 == 0) goto L24
                L1f:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
                    return r0
                L24:
                    r1 = 0
                    goto L1f
                L26:
                    boolean r1 = r3.isFile()
                    goto L1f
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.oscar.filecache.extension.FileExtensionKt$traverseCache$1.invoke(java.lang.Object):java.lang.Object");
            }
        }), new Comparator<T>() { // from class: X.02QF
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((File) t3).lastModified()), Long.valueOf(((File) t2).lastModified()));
            }
        });
    }

    public static final void LIZIZ(File file, Function1<? super BufferedWriter, Unit> function1) {
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true)));
            try {
                function1.invoke(bufferedWriter);
                bufferedWriter.flush();
                try {
                    bufferedWriter.close();
                } catch (Throwable th) {
                    th = th;
                    CatcherTrace.reportThrowable(th, "c.b.os.filecache.ext1.FileExtensionKt", "safelyWrite", "java/lang/Throwable", ProfileManager.VERSION);
                    FileCacheService.LJI.getClass();
                    if (!FileCacheService.LJFF) {
                        return;
                    }
                    th.getMessage();
                }
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.b.os.filecache.ext1.FileExtensionKt", "safelyWrite", "java/lang/Throwable", ProfileManager.VERSION);
                    FileCacheService.LJI.getClass();
                    if (FileCacheService.LJFF) {
                        th2.getMessage();
                    }
                    try {
                        bufferedWriter.close();
                    } catch (Throwable th3) {
                        th = th3;
                        CatcherTrace.reportThrowable(th, "c.b.os.filecache.ext1.FileExtensionKt", "safelyWrite", "java/lang/Throwable", ProfileManager.VERSION);
                        FileCacheService.LJI.getClass();
                        if (!FileCacheService.LJFF) {
                            return;
                        }
                        th.getMessage();
                    }
                } catch (Throwable th4) {
                    try {
                        bufferedWriter.close();
                        throw th4;
                    } finally {
                    }
                }
            }
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.b.os.filecache.ext1.FileExtensionKt", "safelyWrite", "java/lang/Throwable", ProfileManager.VERSION);
            FileCacheService.LJI.getClass();
            if (FileCacheService.LJFF) {
                th5.getMessage();
            }
        }
    }
}
