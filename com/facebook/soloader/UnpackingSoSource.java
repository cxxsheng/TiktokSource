package com.facebook.soloader;

import android.content.Context;
import android.os.Parcel;
import android.os.StrictMode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Closeable;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.SyncFailedException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public abstract class UnpackingSoSource extends DirectorySoSource {
    public String[] mAbis;
    public final Context mContext;
    public String mCorruptedLib;
    public FileLocker mInstanceLock;
    public final Map<String, Object> mLibsBeingLoaded;

    public interface InputDso extends Closeable {
        int available();

        Dso getDso();

        String getFileName();

        InputStream getStream();

        void write(DataOutput dataOutput, byte[] bArr);
    }

    public static abstract class InputDsoIterator implements Closeable {
        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        public abstract boolean hasNext();

        public abstract InputDso next();
    }

    public static abstract class Unpacker implements Closeable {
        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        public abstract DsoManifest getDsoManifest();

        public abstract InputDsoIterator openDsoIterator();
    }

    public String getSoNameFromFileName(String str) {
        return str;
    }

    public abstract Unpacker makeUnpacker(byte b);

    public static class InputDsoStream implements InputDso {
        public final InputStream content;
        public final Dso dso;

        @Override // com.facebook.soloader.UnpackingSoSource.InputDso
        public Dso getDso() {
            return this.dso;
        }

        @Override // com.facebook.soloader.UnpackingSoSource.InputDso
        public InputStream getStream() {
            return this.content;
        }

        @Override // com.facebook.soloader.UnpackingSoSource.InputDso
        public int available() {
            return this.content.available();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.content.close();
        }

        @Override // com.facebook.soloader.UnpackingSoSource.InputDso
        public String getFileName() {
            return this.dso.name;
        }

        public InputDsoStream(Dso dso, InputStream inputStream) {
            this.dso = dso;
            this.content = inputStream;
        }

        @Override // com.facebook.soloader.UnpackingSoSource.InputDso
        public void write(DataOutput dataOutput, byte[] bArr) throws IOException {
            SysUtil.copyBytes(dataOutput, this.content, UserPublishActiveness.INVALID_VALUE, bArr);
        }
    }

    @Override // com.facebook.soloader.SoSource
    public String[] getSoSourceAbis() {
        String[] strArr = this.mAbis;
        if (strArr == null) {
            return super.getSoSourceAbis();
        }
        return strArr;
    }

    public byte[] getDepsBlock() {
        Parcel parcelObtain = Parcel.obtain();
        Unpacker unpackerMakeUnpacker = makeUnpacker((byte) 1);
        try {
            Dso[] dsoArr = unpackerMakeUnpacker.getDsoManifest().dsos;
            parcelObtain.writeByte((byte) 1);
            parcelObtain.writeInt(dsoArr.length);
            for (int i = 0; i < dsoArr.length; i++) {
                parcelObtain.writeString(dsoArr[i].name);
                parcelObtain.writeString(dsoArr[i].hash);
            }
            unpackerMakeUnpacker.close();
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            return bArrMarshall;
        } catch (Throwable th) {
            if (unpackerMakeUnpacker != null) {
                try {
                    unpackerMakeUnpacker.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    public void setSoSourceAbis(String[] strArr) {
        this.mAbis = strArr;
    }

    public static final class DsoManifest {
        public final Dso[] dsos;

        public DsoManifest(Dso[] dsoArr) {
            this.dsos = dsoArr;
        }

        public static final DsoManifest read(DataInput dataInput) throws IOException {
            if (dataInput.readByte() == 1) {
                int i = dataInput.readInt();
                if (i >= 0) {
                    Dso[] dsoArr = new Dso[i];
                    for (int i2 = 0; i2 < i; i2++) {
                        dsoArr[i2] = new Dso(dataInput.readUTF(), dataInput.readUTF());
                    }
                    return new DsoManifest(dsoArr);
                }
                throw new RuntimeException("illegal number of shared libraries");
            }
            throw new RuntimeException("wrong dso manifest version");
        }

        public final void write(DataOutput dataOutput) throws IOException {
            dataOutput.writeByte(1);
            dataOutput.writeInt(this.dsos.length);
            int i = 0;
            while (true) {
                Dso[] dsoArr = this.dsos;
                if (i < dsoArr.length) {
                    dataOutput.writeUTF(dsoArr[i].name);
                    dataOutput.writeUTF(this.dsos[i].hash);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // com.facebook.soloader.DirectorySoSource, com.facebook.soloader.SoSource
    public String getLibraryPath(String str) {
        File soFileByName = getSoFileByName(str);
        if (soFileByName == null) {
            return null;
        }
        return soFileByName.getCanonicalPath();
    }

    private Object getLibraryLock(String str) {
        Object obj;
        synchronized (this.mLibsBeingLoaded) {
            obj = this.mLibsBeingLoaded.get(str);
            if (obj == null) {
                obj = new Object();
                this.mLibsBeingLoaded.put(str, obj);
            }
        }
        return obj;
    }

    public synchronized void prepare(String str) {
        synchronized (getLibraryLock(str)) {
            this.mCorruptedLib = str;
            prepare(2);
        }
    }

    private void deleteUnmentionedFiles(Dso[] dsoArr) throws IOException {
        String[] list = this.soDirectory.list();
        if (list != null) {
            for (String str : list) {
                if (!str.equals("dso_state") && !str.equals("dso_lock") && !str.equals("dso_instance_lock") && !str.equals("dso_deps") && !str.equals("dso_manifest")) {
                    int i = 0;
                    while (true) {
                        if (i < dsoArr.length) {
                            String str2 = dsoArr[i].name;
                            getSoNameFromFileName(str);
                            if (!str2.equals(str)) {
                                i++;
                                if (0 == 0) {
                                }
                            }
                        } else {
                            SysUtil.dumbDeleteRecursive(new File(this.soDirectory, str));
                            break;
                        }
                    }
                }
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unable to list directory ");
        sb.append(this.soDirectory);
        throw new IOException(StringBuilderCache.release(sb));
    }

    @Override // com.facebook.soloader.SoSource
    public void prepare(int i) throws IOException {
        SysUtil.mkdirOrThrow(this.soDirectory);
        FileLocker orCreateLock = getOrCreateLock(new File(this.soDirectory, "dso_lock"), true);
        if (this.mInstanceLock == null) {
            this.mInstanceLock = getOrCreateLock(new File(this.soDirectory, "dso_instance_lock"), false);
        }
        boolean zCanWrite = this.soDirectory.canWrite();
        if (!zCanWrite) {
            try {
                this.soDirectory.setWritable(true);
            } finally {
                if (!zCanWrite) {
                    this.soDirectory.setWritable(false);
                }
                if (orCreateLock != null) {
                    orCreateLock.close();
                }
            }
        }
        if (refreshLocked(orCreateLock, i, getDepsBlock())) {
            orCreateLock = null;
        }
    }

    public static class Dso {
        public final String hash;
        public final String name;

        public Dso(String str, String str2) {
            this.name = str;
            this.hash = str2;
        }
    }

    public boolean depsChanged(byte[] bArr, byte[] bArr2) {
        return !Arrays.equals(bArr, bArr2);
    }

    public FileLocker getOrCreateLock(File file, boolean z) {
        return SysUtil.getOrCreateLockOnDir(this.soDirectory, file, z);
    }

    public UnpackingSoSource(Context context, File file) {
        super(file, 1);
        this.mLibsBeingLoaded = new HashMap();
        this.mContext = context;
    }

    public UnpackingSoSource(Context context, String str) {
        super(getSoStorePath(context, str), 1);
        this.mLibsBeingLoaded = new HashMap();
        this.mContext = context;
    }

    public static File getSoStorePath(Context context, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(context.getApplicationInfo().dataDir);
        sb.append("/");
        sb.append(str);
        return new File(StringBuilderCache.release(sb));
    }

    private void extractDso(InputDso inputDso, byte[] bArr) {
        try {
            if (this.soDirectory.setWritable(true)) {
                extractDsoImpl(inputDso, bArr);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cannot make directory writable for us: ");
            sb.append(this.soDirectory);
            throw new IOException(StringBuilderCache.release(sb));
        } finally {
            this.soDirectory.setWritable(false);
        }
    }

    public static void writeState(File file, byte b) throws IOException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                randomAccessFile.seek(0L);
                randomAccessFile.write(b);
                randomAccessFile.setLength(randomAccessFile.getFilePointer());
                randomAccessFile.getFD().sync();
                randomAccessFile.close();
            } finally {
            }
        } catch (SyncFailedException unused) {
        }
    }

    private void extractDsoImpl(InputDso inputDso, byte[] bArr) throws IOException {
        RandomAccessFile randomAccessFile;
        File file = new File(this.soDirectory, inputDso.getFileName());
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                if (file.exists()) {
                    file.setWritable(true);
                }
                try {
                    randomAccessFile = new RandomAccessFile(file, "rw");
                } catch (IOException unused) {
                    SysUtil.dumbDeleteRecursive(file);
                    randomAccessFile = new RandomAccessFile(file, "rw");
                }
                randomAccessFile2 = randomAccessFile;
                int iAvailable = inputDso.available();
                if (iAvailable > 1) {
                    SysUtil.fallocateIfSupported(randomAccessFile.getFD(), iAvailable);
                }
                inputDso.write(randomAccessFile2, bArr);
                randomAccessFile2.setLength(randomAccessFile2.getFilePointer());
                if (file.setExecutable(true, false)) {
                    file.setWritable(false);
                    randomAccessFile2.close();
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cannot make file executable: ");
                    sb.append(file);
                    throw new IOException(StringBuilderCache.release(sb));
                }
            } catch (IOException e) {
                SysUtil.dumbDeleteRecursive(file);
                throw e;
            }
        } catch (Throwable th) {
            file.setWritable(false);
            if (randomAccessFile2 != null) {
                randomAccessFile2.close();
            }
            throw th;
        }
    }

    @Override // com.facebook.soloader.DirectorySoSource, com.facebook.soloader.SoSource
    public int loadLibrary(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        int iLoadLibraryFrom;
        synchronized (getLibraryLock(str)) {
            iLoadLibraryFrom = loadLibraryFrom(str, i, this.soDirectory, threadPolicy);
        }
        return iLoadLibraryFrom;
    }

    private void regenerate(byte b, DsoManifest dsoManifest, InputDsoIterator inputDsoIterator) throws IOException {
        DsoManifest dsoManifest2;
        RandomAccessFile randomAccessFile = new RandomAccessFile(new File(this.soDirectory, "dso_manifest"), "rw");
        if (b == 1) {
            try {
                try {
                    dsoManifest2 = DsoManifest.read(randomAccessFile);
                } catch (Throwable th) {
                    try {
                        randomAccessFile.close();
                        throw th;
                    } finally {
                        th.addSuppressed(th);
                    }
                }
            } catch (Exception unused) {
            }
        } else {
            dsoManifest2 = null;
        }
        if (dsoManifest2 == null) {
            dsoManifest2 = new DsoManifest(new Dso[0]);
        }
        deleteUnmentionedFiles(dsoManifest.dsos);
        byte[] bArr = new byte[32768];
        while (inputDsoIterator.hasNext()) {
            InputDso next = inputDsoIterator.next();
            boolean z = true;
            int i = 0;
            while (true) {
                try {
                    if (i >= dsoManifest2.dsos.length) {
                        break;
                    }
                    if (!dsoManifest2.dsos[i].name.equals(next.getDso().name) || !dsoManifest2.dsos[i].hash.equals(next.getDso().hash)) {
                        i++;
                        if (1 == 0) {
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                } finally {
                }
            }
            if (!new File(this.soDirectory, next.getFileName()).exists() || z) {
                extractDso(next, bArr);
            }
            next.close();
        }
        randomAccessFile.close();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean refreshLocked(com.facebook.soloader.FileLocker r15, int r16, byte[] r17) throws java.io.IOException {
        /*
            r14 = this;
            java.io.File r10 = new java.io.File
            r7 = r14
            java.io.File r1 = r7.soDirectory
            java.lang.String r0 = "dso_state"
            r10.<init>(r1, r0)
            java.io.RandomAccessFile r0 = new java.io.RandomAccessFile
            java.lang.String r3 = "rw"
            r0.<init>(r10, r3)
            r4 = 1
            r6 = 0
            byte r5 = r0.readByte()     // Catch: java.lang.Throwable -> L18 java.io.EOFException -> L24
            goto L22
        L18:
            r1 = move-exception
            r0.close()     // Catch: java.lang.Throwable -> L1d
            throw r1
        L1d:
            r0 = move-exception
            r1.addSuppressed(r0)
            throw r1
        L22:
            if (r5 == r4) goto L25
        L24:
            r5 = 0
        L25:
            r0.close()
            java.io.File r11 = new java.io.File
            java.io.File r1 = r7.soDirectory
            java.lang.String r0 = "dso_deps"
            r11.<init>(r1, r0)
            java.io.RandomAccessFile r2 = new java.io.RandomAccessFile
            r2.<init>(r11, r3)
            long r0 = r2.length()     // Catch: java.lang.Throwable -> Lb2
            int r3 = (int) r0     // Catch: java.lang.Throwable -> Lb2
            byte[] r1 = new byte[r3]     // Catch: java.lang.Throwable -> Lb2
            int r0 = r2.read(r1)     // Catch: java.lang.Throwable -> Lb2
            if (r0 == r3) goto L44
            r5 = 0
        L44:
            r9 = r17
            boolean r0 = r7.depsChanged(r1, r9)     // Catch: java.lang.Throwable -> Lb2
            if (r0 == 0) goto L4e
            r5 = 0
            goto L5b
        L4e:
            if (r5 == 0) goto L5b
            r0 = r16 & 2
            if (r0 != 0) goto L5b
            r12 = 0
        L55:
            r2.close()
            if (r12 != 0) goto L76
            return r6
        L5b:
            writeState(r10, r6)     // Catch: java.lang.Throwable -> Lb2
            com.facebook.soloader.UnpackingSoSource$Unpacker r3 = r7.makeUnpacker(r5)     // Catch: java.lang.Throwable -> Lb2
            com.facebook.soloader.UnpackingSoSource$DsoManifest r12 = r3.getDsoManifest()     // Catch: java.lang.Throwable -> La6
            com.facebook.soloader.UnpackingSoSource$InputDsoIterator r0 = r3.openDsoIterator()     // Catch: java.lang.Throwable -> La6
            r7.regenerate(r5, r12, r0)     // Catch: java.lang.Throwable -> L9a
            if (r0 == 0) goto L72
            r0.close()     // Catch: java.lang.Throwable -> La6
        L72:
            r3.close()     // Catch: java.lang.Throwable -> Lb2
            goto L55
        L76:
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            r8 = r15
            java.lang.Runnable r3 = r7.createSyncer(r8, r9, r10, r11, r12, r13)
            r0 = r16 & 1
            if (r0 == 0) goto L96
            com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread r2 = new com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread
            java.lang.String r1 = "SoSync:"
            java.io.File r0 = r7.soDirectory
            java.lang.String r0 = r0.getName()
            java.lang.String r0 = O.O.C(r1, r0)
            r2.<init>(r3, r0)
            com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.start(r2)
            return r4
        L96:
            r3.run()
            return r4
        L9a:
            r1 = move-exception
            if (r0 == 0) goto La5
            r0.close()     // Catch: java.lang.Throwable -> La1
            goto La5
        La1:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch: java.lang.Throwable -> La6
        La5:
            throw r1     // Catch: java.lang.Throwable -> La6
        La6:
            r1 = move-exception
            if (r3 == 0) goto Lb1
            r3.close()     // Catch: java.lang.Throwable -> Lad
            goto Lb1
        Lad:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch: java.lang.Throwable -> Lb2
        Lb1:
            throw r1     // Catch: java.lang.Throwable -> Lb2
        Lb2:
            r1 = move-exception
            r2.close()     // Catch: java.lang.Throwable -> Lb7
            throw r1
        Lb7:
            r0 = move-exception
            r1.addSuppressed(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.UnpackingSoSource.refreshLocked(com.facebook.soloader.FileLocker, int, byte[]):boolean");
    }

    private Runnable createSyncer(final FileLocker fileLocker, final byte[] bArr, final File file, final File file2, final DsoManifest dsoManifest, final Boolean bool) {
        return new Runnable() { // from class: com.facebook.soloader.UnpackingSoSource.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    try {
                        RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
                        try {
                            randomAccessFile.write(bArr);
                            randomAccessFile.setLength(randomAccessFile.getFilePointer());
                            randomAccessFile.close();
                            randomAccessFile = new RandomAccessFile(new File(UnpackingSoSource.this.soDirectory, "dso_manifest"), "rw");
                            try {
                                dsoManifest.write(randomAccessFile);
                                randomAccessFile.close();
                                SysUtil.fsyncRecursive(UnpackingSoSource.this.soDirectory);
                                UnpackingSoSource.writeState(file, (byte) 1);
                            } finally {
                            }
                        } finally {
                        }
                    } finally {
                        fileLocker.close();
                    }
                } catch (IOException e) {
                    if (!bool.booleanValue()) {
                        throw new RuntimeException(e);
                    }
                }
            }
        };
    }
}
