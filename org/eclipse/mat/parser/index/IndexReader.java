package org.eclipse.mat.parser.index;

import com.GlobalProxyLancet;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.lang.ref.SoftReference;
import org.eclipse.mat.collect.ArrayIntCompressed;
import org.eclipse.mat.collect.ArrayLongCompressed;
import org.eclipse.mat.collect.HashMapIntObject;
import org.eclipse.mat.collect.IteratorInt;
import org.eclipse.mat.collect.IteratorLong;
import org.eclipse.mat.parser.index.IIndexReader;
import org.eclipse.mat.parser.index.IndexWriter;
import org.eclipse.mat.parser.internal.Messages;
import org.eclipse.mat.parser.io.SimpleBufferedRandomAccessInputStream;

/* loaded from: classes49.dex */
public abstract class IndexReader {

    public static class IntIndex1NSortedReader extends IntIndex1NReader {
        @Override // org.eclipse.mat.parser.index.IndexReader.IntIndex1NReader, org.eclipse.mat.parser.index.IIndexReader
        public /* bridge */ /* synthetic */ void close() {
            super.close();
        }

        @Override // org.eclipse.mat.parser.index.IndexReader.IntIndex1NReader, org.eclipse.mat.parser.index.IIndexReader
        public /* bridge */ /* synthetic */ void delete() {
            super.delete();
        }

        @Override // org.eclipse.mat.parser.index.IndexReader.IntIndex1NReader, org.eclipse.mat.parser.index.IIndexReader
        public /* bridge */ /* synthetic */ void unload() {
            super.unload();
        }

        @Override // org.eclipse.mat.parser.index.IndexReader.IntIndex1NReader, org.eclipse.mat.parser.index.IIndexReader
        public /* bridge */ /* synthetic */ int size() {
            return super.size();
        }

        public IntIndex1NSortedReader(File file) {
            super(file);
        }

        @Override // org.eclipse.mat.parser.index.IndexReader.IntIndex1NReader, org.eclipse.mat.parser.index.IIndexReader.IOne2ManyIndex
        public int[] get(int i) {
            int[] next;
            int i2 = i + 1;
            if (i2 < this.header.size()) {
                next = this.header.getNext(i, 2);
                if (next[0] == 0) {
                    return new int[0];
                }
                while (true) {
                    i2++;
                    if (next[1] >= next[0] || i2 >= this.header.size()) {
                        break;
                    }
                    next[1] = this.header.get(i2);
                }
                if (next[1] < next[0]) {
                    next[1] = this.body.size() + 1;
                }
            } else {
                int i3 = this.header.get(i);
                next = new int[]{i3, 0};
                if (i3 == 0) {
                    return new int[0];
                }
                next[1] = this.body.size() + 1;
            }
            IntIndexReader intIndexReader = this.body;
            int i4 = next[0];
            return intIndexReader.getNext(i4 - 1, next[1] - i4);
        }

        public IntIndex1NSortedReader(File file, IIndexReader.IOne2OneIndex iOne2OneIndex, IIndexReader.IOne2OneIndex iOne2OneIndex2) {
            super(file, iOne2OneIndex, iOne2OneIndex2);
        }
    }

    public static class IntIndexReader extends IndexWriter.IntIndex<SoftReference<ArrayIntCompressed>> implements IIndexReader.IOne2OneIndex {
        public Object LOCK;
        public SimpleBufferedRandomAccessInputStream in;
        public File indexFile;
        public long[] pageStart;

        @Override // org.eclipse.mat.parser.index.IndexWriter.IntIndex, org.eclipse.mat.parser.index.IIndexReader
        public /* bridge */ /* synthetic */ void unload() {
            super.unload();
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.IntIndex
        public /* bridge */ /* synthetic */ IteratorInt iterator() {
            return super.iterator();
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.IntIndex, org.eclipse.mat.parser.index.IIndexReader
        public /* bridge */ /* synthetic */ int size() {
            return super.size();
        }

        @Override // org.eclipse.mat.parser.index.IIndexReader
        public void delete() {
            close();
            File file = this.indexFile;
            if (file != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        }

        @Override // org.eclipse.mat.parser.index.IIndexReader
        public synchronized void close() {
            unload();
            SimpleBufferedRandomAccessInputStream simpleBufferedRandomAccessInputStream = this.in;
            if (simpleBufferedRandomAccessInputStream != null) {
                try {
                    simpleBufferedRandomAccessInputStream.close();
                } catch (IOException unused) {
                } catch (Throwable th) {
                    this.in = null;
                    throw th;
                }
                this.in = null;
            }
        }

        private synchronized void open() {
            try {
                if (this.in != null) {
                    return;
                }
                if (this.indexFile != null) {
                    this.in = new SimpleBufferedRandomAccessInputStream(new RandomAccessFile(this.indexFile, "r"));
                    return;
                }
                throw new IOException(Messages.IndexReader_Error_IndexIsEmbedded);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.IntIndex, org.eclipse.mat.parser.index.IIndexReader.IOne2OneIndex
        public /* bridge */ /* synthetic */ int get(int i) {
            return super.get(i);
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.IntIndex, org.eclipse.mat.parser.index.IIndexReader.IOne2OneIndex
        public /* bridge */ /* synthetic */ int[] getAll(int[] iArr) {
            return super.getAll(iArr);
        }

        public IntIndexReader(File file) {
            this(new SimpleBufferedRandomAccessInputStream(new RandomAccessFile(file, "r")), 0L, file.length());
            this.indexFile = file;
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.IntIndex
        public ArrayIntCompressed getPage(int i) {
            ArrayIntCompressed arrayIntCompressed;
            ArrayIntCompressed arrayIntCompressed2;
            SoftReference softReference = (SoftReference) this.pages.get(i);
            if (softReference == null || (arrayIntCompressed2 = (ArrayIntCompressed) softReference.get()) == null) {
                synchronized (this.LOCK) {
                    SoftReference softReference2 = (SoftReference) this.pages.get(i);
                    if (softReference2 == null || (arrayIntCompressed = (ArrayIntCompressed) softReference2.get()) == null) {
                        try {
                            this.in.seek(this.pageStart[i]);
                            long[] jArr = this.pageStart;
                            int i2 = (int) (jArr[i + 1] - jArr[i]);
                            byte[] bArr = new byte[i2];
                            if (this.in.read(bArr) == i2) {
                                arrayIntCompressed = new ArrayIntCompressed(bArr);
                                synchronized (this.pages) {
                                    this.pages.put(i, new SoftReference(arrayIntCompressed));
                                }
                            } else {
                                throw new IOException();
                            }
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
                return arrayIntCompressed;
            }
            return arrayIntCompressed2;
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.IntIndex
        public /* bridge */ /* synthetic */ void set(int i, int i2) {
            super.set(i, i2);
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.IntIndex, org.eclipse.mat.parser.index.IIndexReader.IOne2OneIndex
        public /* bridge */ /* synthetic */ int[] getNext(int i, int i2) {
            return super.getNext(i, i2);
        }

        public IntIndexReader(SimpleBufferedRandomAccessInputStream simpleBufferedRandomAccessInputStream, long j, long j2) throws IOException {
            int i;
            this.LOCK = new Object();
            this.in = simpleBufferedRandomAccessInputStream;
            long j3 = (j + j2) - 8;
            simpleBufferedRandomAccessInputStream.seek(j3);
            int i2 = this.in.readInt();
            int i3 = this.in.readInt();
            init(i3, i2);
            int i4 = i3 / i2;
            if (i3 % i2 > 0) {
                i = 2;
            } else {
                i = 1;
            }
            this.pageStart = new long[i4 + i];
            this.in.seek(j3 - (r0.length * 8));
            this.in.readLongArray(this.pageStart);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public IntIndexReader(File file, IndexWriter.Pages<SoftReference<ArrayIntCompressed>> pages, int i, int i2, long[] jArr) {
            this.LOCK = new Object();
            this.size = i;
            this.pageSize = i2;
            this.pages = pages;
            this.indexFile = file;
            this.pageStart = jArr;
            if (file != null) {
                open();
            }
        }
    }

    public static class LongIndexReader extends IndexWriter.LongIndex implements IIndexReader.IOne2LongIndex {
        public Object LOCK;
        public SimpleBufferedRandomAccessInputStream in;
        public File indexFile;
        public long[] pageStart;

        @Override // org.eclipse.mat.parser.index.IndexWriter.LongIndex, org.eclipse.mat.parser.index.IIndexReader
        public /* bridge */ /* synthetic */ void unload() {
            super.unload();
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.LongIndex
        public /* bridge */ /* synthetic */ IteratorLong iterator() {
            return super.iterator();
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.LongIndex, org.eclipse.mat.parser.index.IIndexReader
        public /* bridge */ /* synthetic */ int size() {
            return super.size();
        }

        @Override // org.eclipse.mat.parser.index.IIndexReader
        public void delete() {
            close();
            File file = this.indexFile;
            if (file != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        }

        @Override // org.eclipse.mat.parser.index.IIndexReader
        public synchronized void close() {
            unload();
            SimpleBufferedRandomAccessInputStream simpleBufferedRandomAccessInputStream = this.in;
            if (simpleBufferedRandomAccessInputStream != null) {
                try {
                    simpleBufferedRandomAccessInputStream.close();
                } catch (IOException unused) {
                } catch (Throwable th) {
                    this.in = null;
                    throw th;
                }
                this.in = null;
            }
        }

        private synchronized void open() {
            if (this.in != null) {
                return;
            }
            if (this.indexFile != null) {
                this.in = new SimpleBufferedRandomAccessInputStream(new RandomAccessFile(this.indexFile, "r"));
                return;
            }
            throw new IOException(Messages.IndexReader_Error_IndexIsEmbedded);
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.LongIndex, org.eclipse.mat.parser.index.IIndexReader.IOne2LongIndex
        public /* bridge */ /* synthetic */ long get(int i) {
            return super.get(i);
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.LongIndex, org.eclipse.mat.parser.index.IIndexReader.IOne2LongIndex
        public /* bridge */ /* synthetic */ int reverse(long j) {
            return super.reverse(j);
        }

        public LongIndexReader(File file) {
            this(new SimpleBufferedRandomAccessInputStream(new RandomAccessFile(file, "r")), 0L, file.length());
            this.indexFile = file;
            open();
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.LongIndex
        public ArrayLongCompressed getPage(int i) {
            ArrayLongCompressed arrayLongCompressed;
            ArrayLongCompressed arrayLongCompressed2;
            SoftReference softReference = (SoftReference) this.pages.get(i);
            if (softReference == null || (arrayLongCompressed2 = (ArrayLongCompressed) softReference.get()) == null) {
                synchronized (this.LOCK) {
                    SoftReference softReference2 = (SoftReference) this.pages.get(i);
                    if (softReference2 == null || (arrayLongCompressed = (ArrayLongCompressed) softReference2.get()) == null) {
                        try {
                            this.in.seek(this.pageStart[i]);
                            long[] jArr = this.pageStart;
                            int i2 = (int) (jArr[i + 1] - jArr[i]);
                            byte[] bArr = new byte[i2];
                            if (this.in.read(bArr) == i2) {
                                arrayLongCompressed = new ArrayLongCompressed(bArr);
                                synchronized (this.pages) {
                                    this.pages.put(i, new SoftReference(arrayLongCompressed));
                                }
                            } else {
                                throw new IOException();
                            }
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
                return arrayLongCompressed;
            }
            return arrayLongCompressed2;
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.LongIndex
        public /* bridge */ /* synthetic */ void set(int i, long j) {
            super.set(i, j);
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.LongIndex, org.eclipse.mat.parser.index.IIndexReader.IOne2LongIndex
        public /* bridge */ /* synthetic */ long[] getNext(int i, int i2) {
            return super.getNext(i, i2);
        }

        public LongIndexReader(SimpleBufferedRandomAccessInputStream simpleBufferedRandomAccessInputStream, long j, long j2) throws IOException {
            int i;
            this.LOCK = new Object();
            this.in = simpleBufferedRandomAccessInputStream;
            long j3 = (j + j2) - 8;
            simpleBufferedRandomAccessInputStream.seek(j3);
            int i2 = this.in.readInt();
            int i3 = this.in.readInt();
            init(i3, i2);
            int i4 = i3 / i2;
            if (i3 % i2 > 0) {
                i = 2;
            } else {
                i = 1;
            }
            this.pageStart = new long[i4 + i];
            this.in.seek(j3 - (r0.length * 8));
            this.in.readLongArray(this.pageStart);
        }

        public LongIndexReader(File file, HashMapIntObject<Object> hashMapIntObject, int i, int i2, long[] jArr) {
            this.LOCK = new Object();
            this.size = i;
            this.pageSize = i2;
            this.pages = hashMapIntObject;
            this.indexFile = file;
            this.pageStart = jArr;
            open();
        }
    }

    public static class IntIndex1NReader implements IIndexReader.IOne2ManyIndex {
        public IntIndexReader body;
        public IntIndexReader header;
        public SimpleBufferedRandomAccessInputStream in;
        public File indexFile;

        @Override // org.eclipse.mat.parser.index.IIndexReader
        public int size() {
            return this.header.size();
        }

        @Override // org.eclipse.mat.parser.index.IIndexReader
        public void delete() {
            close();
            File file = this.indexFile;
            if (file != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        }

        @Override // org.eclipse.mat.parser.index.IIndexReader
        public void unload() {
            this.header.unload();
            this.body.unload();
        }

        public synchronized void open() {
            try {
                if (this.in == null) {
                    SimpleBufferedRandomAccessInputStream simpleBufferedRandomAccessInputStream = new SimpleBufferedRandomAccessInputStream(new RandomAccessFile(this.indexFile, "r"));
                    this.in = simpleBufferedRandomAccessInputStream;
                    IntIndexReader intIndexReader = this.header;
                    if (intIndexReader != null) {
                        intIndexReader.in = simpleBufferedRandomAccessInputStream;
                    }
                    IntIndexReader intIndexReader2 = this.body;
                    if (intIndexReader2 != null) {
                        intIndexReader2.in = simpleBufferedRandomAccessInputStream;
                    }
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // org.eclipse.mat.parser.index.IIndexReader
        public synchronized void close() {
            IntIndexReader intIndexReader;
            this.header.unload();
            this.body.unload();
            SimpleBufferedRandomAccessInputStream simpleBufferedRandomAccessInputStream = this.in;
            if (simpleBufferedRandomAccessInputStream != null) {
                try {
                    try {
                        simpleBufferedRandomAccessInputStream.close();
                        this.in = null;
                        IntIndexReader intIndexReader2 = this.header;
                        if (intIndexReader2 != null) {
                            intIndexReader2.in = null;
                        }
                        intIndexReader = this.body;
                    } catch (Throwable th) {
                        this.in = null;
                        IntIndexReader intIndexReader3 = this.header;
                        if (intIndexReader3 != null) {
                            intIndexReader3.in = null;
                        }
                        IntIndexReader intIndexReader4 = this.body;
                        if (intIndexReader4 != null) {
                            intIndexReader4.in = null;
                        }
                        throw th;
                    }
                } catch (IOException unused) {
                    this.in = null;
                    IntIndexReader intIndexReader5 = this.header;
                    if (intIndexReader5 != null) {
                        intIndexReader5.in = null;
                    }
                    intIndexReader = this.body;
                    if (intIndexReader != null) {
                    }
                }
                if (intIndexReader != null) {
                    intIndexReader.in = null;
                }
            }
        }

        @Override // org.eclipse.mat.parser.index.IIndexReader.IOne2ManyIndex
        public int[] get(int i) {
            int i2 = this.header.get(i);
            return this.body.getNext(i2 + 1, this.body.get(i2));
        }

        public IntIndex1NReader(File file) throws IOException {
            try {
                this.indexFile = file;
                open();
                long length = file.length();
                this.in.seek(length - 8);
                long j = this.in.readLong();
                this.header = new IntIndexReader(this.in, j, (length - j) - 8);
                IntIndexReader intIndexReader = new IntIndexReader(this.in, 0L, j);
                this.body = intIndexReader;
                intIndexReader.LOCK = this.header.LOCK;
            } catch (RuntimeException e) {
                close();
                throw e;
            }
        }

        public IntIndex1NReader(File file, IIndexReader.IOne2OneIndex iOne2OneIndex, IIndexReader.IOne2OneIndex iOne2OneIndex2) {
            this.indexFile = file;
            IntIndexReader intIndexReader = (IntIndexReader) iOne2OneIndex;
            this.header = intIndexReader;
            IntIndexReader intIndexReader2 = (IntIndexReader) iOne2OneIndex2;
            this.body = intIndexReader2;
            intIndexReader2.LOCK = intIndexReader.LOCK;
            open();
        }
    }

    public static class LongIndex1NReader implements IIndexReader {
        public LongIndexReader body;
        public IntIndexReader header;
        public SimpleBufferedRandomAccessInputStream in;
        public File indexFile;

        @Override // org.eclipse.mat.parser.index.IIndexReader
        public int size() {
            return this.header.size();
        }

        @Override // org.eclipse.mat.parser.index.IIndexReader
        public void delete() {
            close();
            File file = this.indexFile;
            if (file != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        }

        @Override // org.eclipse.mat.parser.index.IIndexReader
        public void unload() {
            this.header.unload();
            this.body.unload();
        }

        @Override // org.eclipse.mat.parser.index.IIndexReader
        public synchronized void close() {
            unload();
            SimpleBufferedRandomAccessInputStream simpleBufferedRandomAccessInputStream = this.in;
            if (simpleBufferedRandomAccessInputStream != null) {
                try {
                    simpleBufferedRandomAccessInputStream.close();
                    IntIndexReader intIndexReader = this.header;
                    this.body.in = null;
                    intIndexReader.in = null;
                } catch (IOException unused) {
                    IntIndexReader intIndexReader2 = this.header;
                    this.body.in = null;
                    intIndexReader2.in = null;
                } catch (Throwable th) {
                    IntIndexReader intIndexReader3 = this.header;
                    this.body.in = null;
                    intIndexReader3.in = null;
                    this.in = null;
                    throw th;
                }
                this.in = null;
            }
        }

        public synchronized void open() {
            try {
                if (this.in == null) {
                    SimpleBufferedRandomAccessInputStream simpleBufferedRandomAccessInputStream = new SimpleBufferedRandomAccessInputStream(new RandomAccessFile(this.indexFile, "r"));
                    this.in = simpleBufferedRandomAccessInputStream;
                    IntIndexReader intIndexReader = this.header;
                    if (intIndexReader != null) {
                        intIndexReader.in = simpleBufferedRandomAccessInputStream;
                    }
                    LongIndexReader longIndexReader = this.body;
                    if (longIndexReader != null) {
                        longIndexReader.in = simpleBufferedRandomAccessInputStream;
                    }
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        public long[] get(int i) {
            int i2 = this.header.get(i);
            if (i2 == 0) {
                return new long[0];
            }
            return this.body.getNext(i2, (int) this.body.get(i2 - 1));
        }

        public LongIndex1NReader(File file) throws IOException {
            this.indexFile = file;
            open();
            long length = file.length();
            this.in.seek(length - 8);
            long j = this.in.readLong();
            this.header = new IntIndexReader(this.in, j, (length - j) - 8);
            LongIndexReader longIndexReader = new LongIndexReader(this.in, 0L, j);
            this.body = longIndexReader;
            longIndexReader.LOCK = this.header.LOCK;
        }
    }

    public static class InboundReader extends IntIndex1NSortedReader implements IIndexReader.IOne2ManyObjectsIndex {
        public InboundReader(File file) {
            super(file);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.eclipse.mat.parser.index.IIndexReader.IOne2ManyObjectsIndex
        public int[] getObjectsOf(Serializable serializable) {
            int[] next;
            if (serializable == 0) {
                return new int[0];
            }
            int[] iArr = (int[]) serializable;
            synchronized (this) {
                next = this.body.getNext(iArr[0], iArr[1]);
            }
            return next;
        }

        public InboundReader(File file, IIndexReader.IOne2OneIndex iOne2OneIndex, IIndexReader.IOne2OneIndex iOne2OneIndex2) {
            super(file, iOne2OneIndex, iOne2OneIndex2);
        }
    }
}
