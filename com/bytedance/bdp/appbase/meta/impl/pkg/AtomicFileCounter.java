package com.bytedance.bdp.appbase.meta.impl.pkg;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FilenameFilter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public final class AtomicFileCounter {
    public final File LIZ;
    public final String LIZIZ;
    public final Regex LIZJ;

    public final long get() {
        File fileLIZ;
        try {
            fileLIZ = LIZ(false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.met3.im.pk.ato1", "g", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("AtomicFileCounter", e);
        }
        if (fileLIZ == null) {
            return -1L;
        }
        String counterName = fileLIZ.getName();
        Regex regex = this.LIZJ;
        Intrinsics.checkNotNullExpressionValue(counterName, "counterName");
        MatchResult matchResultMatchEntire = regex.matchEntire(counterName);
        if (matchResultMatchEntire != null) {
            return Long.parseLong(matchResultMatchEntire.getGroupValues().get(1));
        }
        return -1L;
    }

    public final File LIZ(boolean z) {
        if (!this.LIZ.exists()) {
            this.LIZ.mkdirs();
        }
        File[] fileArrListFiles = this.LIZ.listFiles(new FilenameFilter() { // from class: X.0IW2
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String name) {
                Regex regex = this.LIZ.LIZJ;
                Intrinsics.checkNotNullExpressionValue(name, "name");
                return regex.matches(name);
            }
        });
        if (fileArrListFiles == null) {
            return null;
        }
        if (fileArrListFiles.length == 1) {
            return fileArrListFiles[0];
        }
        for (File file : fileArrListFiles) {
            IOUtils.delete(file);
        }
        File file2 = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("0.");
        sb.append(this.LIZIZ);
        File file3 = new File(file2, StringBuilderCache.release(sb));
        if (!z || !file3.createNewFile()) {
            return null;
        }
        return file3;
    }

    public final long addAndGet(long j) {
        int i = 0;
        do {
            try {
                File fileLIZ = LIZ(true);
                if (fileLIZ != null) {
                    String counterName = fileLIZ.getName();
                    Regex regex = this.LIZJ;
                    Intrinsics.checkNotNullExpressionValue(counterName, "counterName");
                    MatchResult matchResultMatchEntire = regex.matchEntire(counterName);
                    if (matchResultMatchEntire != null) {
                        long j2 = Long.parseLong(matchResultMatchEntire.getGroupValues().get(1));
                        long j3 = j2 + j;
                        if (fileLIZ.renameTo(new File(this.LIZ, StringsKt__StringsJVMKt.replaceFirst$default(counterName, String.valueOf(j2), String.valueOf(j3), false, 4, (Object) null)))) {
                            return j3;
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.met3.im.pk.ato1", "aandg", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("AtomicFileCounter", e);
            }
            i++;
        } while (i < 5);
        return -1L;
    }

    public final void set(long j) {
        int i = 0;
        do {
            try {
                File fileLIZ = LIZ(true);
                if (fileLIZ != null) {
                    String counterName = fileLIZ.getName();
                    Regex regex = this.LIZJ;
                    Intrinsics.checkNotNullExpressionValue(counterName, "counterName");
                    MatchResult matchResultMatchEntire = regex.matchEntire(counterName);
                    if (matchResultMatchEntire != null && fileLIZ.renameTo(new File(this.LIZ, StringsKt__StringsJVMKt.replaceFirst$default(counterName, String.valueOf(Long.parseLong(matchResultMatchEntire.getGroupValues().get(1))), String.valueOf(j), false, 4, (Object) null)))) {
                        return;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.met3.im.pk.ato1", "se", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("AtomicFileCounter", e);
            }
            i++;
        } while (i < 5);
    }

    public AtomicFileCounter(File dir, String suffix) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        this.LIZ = dir;
        this.LIZIZ = suffix;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(\\d+)\\.");
        sb.append(suffix);
        this.LIZJ = new Regex(StringBuilderCache.release(sb));
    }
}
