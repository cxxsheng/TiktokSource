package org.eclipse.mat.parser.internal.snapshot;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.eclipse.mat.collect.HashMapIntLong;
import org.eclipse.mat.parser.internal.Messages;
import org.eclipse.mat.parser.model.XSnapshotInfo;

/* loaded from: classes49.dex */
public class RetainedSizeCache {
    public String filename;
    public HashMapIntLong id2size;
    public boolean isDirty;

    public void close() {
        if (!this.isDirty) {
            return;
        }
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(this.filename)));
            for (int i : this.id2size.getAllKeys()) {
                dataOutputStream.writeInt(i);
                dataOutputStream.writeLong(this.id2size.get(i));
            }
            dataOutputStream.close();
            this.isDirty = false;
        } catch (IOException e) {
            Logger.getLogger(RetainedSizeCache.class.getName()).log(Level.WARNING, Messages.RetainedSizeCache_Warning_IgnoreError, (Throwable) e);
        }
    }

    public long get(int i) {
        try {
            return this.id2size.get(i);
        } catch (NoSuchElementException unused) {
            return 0L;
        }
    }

    public RetainedSizeCache(XSnapshotInfo xSnapshotInfo) throws Throwable {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(xSnapshotInfo.getPrefix());
        sb.append("i2sv2.index");
        this.filename = StringBuilderCache.release(sb);
        readId2Size(xSnapshotInfo.getPrefix());
    }

    private void readId2Size(String str) throws Throwable {
        File file = new File(this.filename);
        if (file.exists()) {
            doRead(file, false);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("i2s.index");
        File file2 = new File(StringBuilderCache.release(sb));
        if (file2.exists()) {
            doRead(file2, true);
        } else {
            this.id2size = new HashMapIntLong();
        }
    }

    public void put(int i, long j) {
        this.id2size.put(i, j);
        this.isDirty = true;
    }

    private void doRead(File file, boolean z) throws Throwable {
        DataInputStream dataInputStream = null;
        try {
            try {
                this.id2size = new HashMapIntLong(((int) file.length()) / 8);
                DataInputStream dataInputStream2 = new DataInputStream(new BufferedInputStream(new FileInputStream(file)));
                while (dataInputStream2.available() > 0) {
                    try {
                        int i = dataInputStream2.readInt();
                        long j = dataInputStream2.readLong();
                        if (j < 0 && z) {
                            j = -(j - (-9223372036854775807L));
                        }
                        this.id2size.put(i, j);
                    } catch (IOException e) {
                        e = e;
                        dataInputStream = dataInputStream2;
                        Logger.getLogger(RetainedSizeCache.class.getName()).log(Level.WARNING, Messages.RetainedSizeCache_ErrorReadingRetainedSizes, (Throwable) e);
                        this.id2size.clear();
                        if (dataInputStream != null) {
                            try {
                                dataInputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                        return;
                    } catch (Throwable th) {
                        th = th;
                        dataInputStream = dataInputStream2;
                        try {
                            dataInputStream.close();
                            throw th;
                        } catch (IOException unused2) {
                            throw th;
                        }
                    }
                }
                try {
                    dataInputStream2.close();
                } catch (IOException | RuntimeException unused3) {
                }
            } catch (Throwable th2) {
                th = th2;
                if (dataInputStream == null) {
                    throw th;
                }
            }
        } catch (IOException e2) {
            e = e2;
        }
    }
}
