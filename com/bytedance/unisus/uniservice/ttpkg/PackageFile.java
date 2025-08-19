package com.bytedance.unisus.uniservice.ttpkg;

import com.bytedance.unisus.uniservice.ErrorCodeException;
import java.io.InputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class PackageFile implements AutoCloseable {
    public long ptr;

    @Override // java.lang.AutoCloseable
    public void close() {
        long j = this.ptr;
        if (j != 0) {
            this.ptr = 0L;
            PackageManager.closeHandle(j);
        }
    }

    public PackageFile(long j) {
        this.ptr = j;
    }

    public final byte[] readSync(String str) {
        return PackageManager.readSync(this.ptr, str);
    }

    public final InputStream open(String str) {
        long jOpenForRead = PackageManager.openForRead(this.ptr, str);
        if (jOpenForRead == 0) {
            return null;
        }
        return new Reader(this.ptr, jOpenForRead);
    }

    public final void read(String str, Function2<? super ErrorCodeException, ? super byte[], Unit> function2) {
        PackageManager.read(this.ptr, str, function2);
    }
}
