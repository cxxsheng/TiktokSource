package com.xiaomi.push;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes3.dex */
public final class s {
    public static final Set<String> a = Collections.synchronizedSet(new HashSet());

    /* renamed from: a, reason: collision with other field name */
    public Context f954a;

    /* renamed from: a, reason: collision with other field name */
    public RandomAccessFile f955a;

    /* renamed from: a, reason: collision with other field name */
    public String f956a;

    /* renamed from: a, reason: collision with other field name */
    public FileLock f957a;

    public void a() throws IOException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unLock: ");
        sb.append(this.f957a);
        com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
        FileLock fileLock = this.f957a;
        if (fileLock != null && fileLock.isValid()) {
            try {
                this.f957a.release();
            } catch (IOException unused) {
            }
            this.f957a = null;
        }
        RandomAccessFile randomAccessFile = this.f955a;
        if (randomAccessFile != null) {
            v.a(randomAccessFile);
        }
        a.remove(this.f956a);
    }

    public s(Context context) {
        this.f954a = context;
    }

    public static s a(Context context, File file) throws IOException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Locking: ");
        sb.append(file.getAbsolutePath());
        com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(file.getAbsolutePath());
        sb2.append(".LOCK");
        String strRelease = StringBuilderCache.release(sb2);
        File file2 = new File(strRelease);
        if (!file2.exists()) {
            file2.getParentFile().mkdirs();
            file2.createNewFile();
        }
        Set<String> set = a;
        if (set.add(strRelease)) {
            s sVar = new s(context);
            sVar.f956a = strRelease;
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
                sVar.f955a = randomAccessFile;
                sVar.f957a = randomAccessFile.getChannel().lock();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Locked: ");
                sb3.append(strRelease);
                sb3.append(" :");
                sb3.append(sVar.f957a);
                com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb3));
                if (sVar.f957a == null) {
                    RandomAccessFile randomAccessFile2 = sVar.f955a;
                    if (randomAccessFile2 != null) {
                        v.a(randomAccessFile2);
                    }
                    set.remove(sVar.f956a);
                }
                return sVar;
            } catch (Throwable th) {
                if (sVar.f957a == null) {
                    RandomAccessFile randomAccessFile3 = sVar.f955a;
                    if (randomAccessFile3 != null) {
                        v.a(randomAccessFile3);
                    }
                    a.remove(sVar.f956a);
                }
                throw th;
            }
        }
        throw new IOException("abtain lock failure");
    }
}
