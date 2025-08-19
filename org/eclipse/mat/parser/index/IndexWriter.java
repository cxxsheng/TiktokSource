package org.eclipse.mat.parser.index;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.lang.ref.SoftReference;
import java.util.Arrays;
import java.util.NoSuchElementException;
import org.eclipse.mat.collect.ArrayInt;
import org.eclipse.mat.collect.ArrayIntCompressed;
import org.eclipse.mat.collect.ArrayLong;
import org.eclipse.mat.collect.ArrayLongCompressed;
import org.eclipse.mat.collect.ArrayUtils;
import org.eclipse.mat.collect.BitField;
import org.eclipse.mat.collect.HashMapIntLong;
import org.eclipse.mat.collect.HashMapIntObject;
import org.eclipse.mat.collect.IteratorInt;
import org.eclipse.mat.collect.IteratorLong;
import org.eclipse.mat.collect.SetInt;
import org.eclipse.mat.parser.index.IIndexReader;
import org.eclipse.mat.parser.index.IndexReader;
import org.eclipse.mat.parser.io.BitOutputStream;
import org.eclipse.mat.util.IProgressListener;

/* loaded from: classes49.dex */
public abstract class IndexWriter {

    public interface KeyWriter {
        void storeKey(int i, Serializable serializable);
    }

    public static int mostSignificantBit(int i) {
        int i2;
        if (((-65536) & i) != 0) {
            i >>= 16;
            i2 = 16;
        } else {
            i2 = 0;
        }
        if ((65280 & i) != 0) {
            i2 += 8;
            i >>= 8;
        }
        if ((i & ReportExperiment.MASK_REPORT) != 0) {
            i2 += 4;
            i >>= 4;
        }
        if ((i & 12) != 0) {
            i2 += 2;
            i >>= 2;
        }
        if ((i & 2) != 0) {
            i2++;
            i >>= 1;
        }
        if ((i & 1) != 0) {
            i2++;
        }
        return i2 - 1;
    }

    public static class Identifier implements IIndexReader.IOne2LongIndex {
        public long[] identifiers;
        public int size;

        @Override // org.eclipse.mat.parser.index.IIndexReader
        public void close() {
        }

        @Override // org.eclipse.mat.parser.index.IIndexReader
        public void delete() {
            this.identifiers = null;
        }

        @Override // org.eclipse.mat.parser.index.IIndexReader
        public int size() {
            return this.size;
        }

        public IteratorLong iterator() {
            return new IteratorLong() { // from class: org.eclipse.mat.parser.index.IndexWriter.Identifier.1
                public int index;

                @Override // org.eclipse.mat.collect.IteratorLong
                public boolean hasNext() {
                    if (this.index < Identifier.this.size) {
                        return true;
                    }
                    return false;
                }

                @Override // org.eclipse.mat.collect.IteratorLong
                public long next() {
                    long[] jArr = Identifier.this.identifiers;
                    int i = this.index;
                    this.index = i + 1;
                    return jArr[i];
                }
            };
        }

        @Override // org.eclipse.mat.parser.index.IIndexReader
        public void unload() {
            throw new UnsupportedOperationException();
        }

        public void sort() {
            Arrays.sort(this.identifiers, 0, this.size);
        }

        @Override // org.eclipse.mat.parser.index.IIndexReader.IOne2LongIndex
        public long get(int i) {
            if (i >= 0 && i < this.size) {
                return this.identifiers[i];
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // org.eclipse.mat.parser.index.IIndexReader.IOne2LongIndex
        public int reverse(long j) {
            int i = this.size;
            int i2 = 0;
            while (i2 < i) {
                int i3 = (i2 + i) >>> 1;
                long j2 = get(i3);
                if (j < j2) {
                    i = i3;
                } else if (j2 < j) {
                    i2 = i3 + 1;
                } else {
                    return i3;
                }
            }
            return (-1) - i2;
        }

        public void add(long j) {
            if (this.identifiers == null) {
                this.identifiers = new long[10000];
                this.size = 0;
            }
            int i = this.size;
            int i2 = i + 1;
            long[] jArr = this.identifiers;
            if (i2 > jArr.length) {
                int length = ((jArr.length * 3) / 2) + 1;
                if (length < i + 1) {
                    length = i + 1;
                }
                this.identifiers = IndexWriter.copyOf(jArr, length);
            }
            long[] jArr2 = this.identifiers;
            int i3 = this.size;
            this.size = i3 + 1;
            jArr2[i3] = j;
        }

        @Override // org.eclipse.mat.parser.index.IIndexReader.IOne2LongIndex
        public long[] getNext(int i, int i2) {
            long[] jArr = new long[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                jArr[i3] = this.identifiers[i + i3];
            }
            return jArr;
        }
    }

    public static class InboundWriter {
        public int bitLength;
        public File indexFile;
        public int pageSize;
        public int[] segmentSizes;
        public BitOutputStream[] segments;
        public int size;

        public File getIndexFile() {
            return this.indexFile;
        }

        public synchronized void close() {
            if (this.segments != null) {
                int i = 0;
                while (true) {
                    BitOutputStream[] bitOutputStreamArr = this.segments;
                    if (i >= bitOutputStreamArr.length) {
                        break;
                    }
                    BitOutputStream bitOutputStream = bitOutputStreamArr[i];
                    if (bitOutputStream != null) {
                        bitOutputStream.flush();
                        this.segments[i].close();
                        this.segments[i] = null;
                    }
                    i++;
                }
            }
        }

        public synchronized void cancel() {
            File file;
            try {
                close();
                if (this.segments != null) {
                    for (int i = 0; i < this.segments.length; i++) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.indexFile.getAbsolutePath());
                        sb.append(i);
                        sb.append(".log");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(StringBuilderCache.release(sb)));
                    }
                }
                file = this.indexFile;
            } catch (IOException unused) {
                file = this.indexFile;
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.indexFile);
                throw th;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }

        public InboundWriter(int i, File file) {
            this.size = i;
            this.indexFile = file;
            int i2 = 1;
            while (i2 < (i / 500000) + 1) {
                i2 <<= 1;
            }
            this.bitLength = IndexWriter.mostSignificantBit(i) + 1;
            this.pageSize = (i / i2) + 1;
            this.segments = new BitOutputStream[i2];
            this.segmentSizes = new int[i2];
        }

        /* JADX WARN: Removed duplicated region for block: B:45:0x00f1  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public org.eclipse.mat.parser.index.IIndexReader.IOne2ManyObjectsIndex flush(org.eclipse.mat.util.IProgressListener r16, org.eclipse.mat.parser.index.IndexWriter.KeyWriter r17) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 245
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: org.eclipse.mat.parser.index.IndexWriter.InboundWriter.flush(org.eclipse.mat.util.IProgressListener, org.eclipse.mat.parser.index.IndexWriter$KeyWriter):org.eclipse.mat.parser.index.IIndexReader$IOne2ManyObjectsIndex");
        }

        public void log(int i, int i2, boolean z) throws IOException {
            int i3 = i / this.pageSize;
            if (this.segments[i3] == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.indexFile.getAbsolutePath());
                sb.append(i3);
                sb.append(".log");
                this.segments[i3] = new BitOutputStream(new FileOutputStream(new File(StringBuilderCache.release(sb))));
            }
            this.segments[i3].writeBit(z ? 1 : 0);
            this.segments[i3].writeInt(i, this.bitLength);
            this.segments[i3].writeInt(i2, this.bitLength);
            int[] iArr = this.segmentSizes;
            iArr[i3] = iArr[i3] + 1;
        }

        private void processSegment(IProgressListener iProgressListener, KeyWriter keyWriter, int[] iArr, IntIndexStreamer intIndexStreamer, int[] iArr2, int[] iArr3) {
            ArrayUtils.sort(iArr2, iArr3);
            int i = -1;
            int i2 = 0;
            for (int i3 = 0; i3 <= iArr2.length; i3++) {
                if (i3 == 0) {
                    i = iArr2[i3];
                } else {
                    if (i3 == iArr2.length || i != iArr2[i3]) {
                        if (!iProgressListener.isCanceled()) {
                            iArr[i] = intIndexStreamer.size() + 1;
                            processObject(keyWriter, iArr, intIndexStreamer, i, iArr3, i2, i3);
                            if (i3 < iArr2.length) {
                                i = iArr2[i3];
                            }
                        } else {
                            throw new IProgressListener.OperationCanceledException();
                        }
                    }
                }
                i2 = i3;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v1, types: [int[], java.io.Serializable] */
        private void processObject(KeyWriter keyWriter, int[] iArr, IntIndexStreamer intIndexStreamer, int i, int[] iArr2, int i2, int i3) {
            int i4;
            Arrays.sort(iArr2, i2, i3);
            int i5 = i3 - i2;
            if (i5 > 100000) {
                BitField bitField = new BitField(this.size);
                int i6 = i2;
                i4 = i2;
                while (i6 < i3) {
                    int i7 = iArr2[i6];
                    if (i7 >= 0) {
                        break;
                    }
                    i4++;
                    int i8 = (-i7) - 1;
                    iArr2[i6] = i8;
                    if (!bitField.get(i8)) {
                        intIndexStreamer.add(iArr2[i6]);
                        bitField.set(iArr2[i6]);
                    }
                    i6++;
                }
                while (i6 < i3) {
                    if ((i6 == i2 || iArr2[i6 - 1] != iArr2[i6]) && !bitField.get(iArr2[i6])) {
                        intIndexStreamer.add(iArr2[i6]);
                    }
                    i6++;
                }
            } else {
                SetInt setInt = new SetInt(i5);
                int i9 = i2;
                i4 = i2;
                while (i9 < i3) {
                    int i10 = iArr2[i9];
                    if (i10 >= 0) {
                        break;
                    }
                    i4++;
                    int i11 = (-i10) - 1;
                    iArr2[i9] = i11;
                    if (setInt.add(i11)) {
                        intIndexStreamer.add(iArr2[i9]);
                    }
                    i9++;
                }
                while (i9 < i3) {
                    if ((i9 == i2 || iArr2[i9 - 1] != iArr2[i9]) && !setInt.contains(iArr2[i9])) {
                        intIndexStreamer.add(iArr2[i9]);
                    }
                    i9++;
                }
            }
            if (i4 > i2) {
                keyWriter.storeKey(i, new int[]{iArr[i] - 1, i4 - i2});
            }
        }
    }

    public static class IntArray1NUncompressedCollector {
        public int[][] elements;
        public File indexFile;

        public File getIndexFile() {
            return this.indexFile;
        }

        public IIndexReader.IOne2ManyIndex flush() {
            IntArray1NSortedWriter intArray1NSortedWriter = new IntArray1NSortedWriter(this.elements.length, this.indexFile);
            int i = 0;
            while (true) {
                int[][] iArr = this.elements;
                if (i < iArr.length) {
                    int[] iArr2 = iArr[i];
                    if (iArr2 != null) {
                        intArray1NSortedWriter.log(i, iArr2);
                    }
                    i++;
                } else {
                    return intArray1NSortedWriter.flush();
                }
            }
        }

        public IntArray1NUncompressedCollector(int i, File file) {
            this.elements = new int[i][];
            this.indexFile = file;
        }

        public void log(int i, int i2) {
            int[][] iArr = this.elements;
            int[] iArr2 = iArr[i];
            if (iArr2 == null) {
                iArr[i] = new int[]{i2};
                return;
            }
            int[] iArr3 = new int[iArr2.length + 1];
            System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
            int[][] iArr4 = this.elements;
            iArr3[iArr4[i].length] = i2;
            iArr4[i] = iArr3;
        }
    }

    public static class IntArray1NWriter {
        public IntIndexStreamer body;
        public int[] header;
        public File indexFile;
        public DataOutputStream out;

        public File getIndexFile() {
            return this.indexFile;
        }

        public void cancel() {
            try {
                DataOutputStream dataOutputStream = this.out;
                if (dataOutputStream != null) {
                    dataOutputStream.close();
                    this.body = null;
                    this.out = null;
                }
                if (!this.indexFile.exists()) {
                    return;
                }
            } catch (IOException unused) {
                if (!this.indexFile.exists()) {
                    return;
                }
            } catch (Throwable th) {
                if (this.indexFile.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.indexFile);
                }
                throw th;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.indexFile);
        }

        public IIndexReader.IOne2ManyIndex flush() throws IOException {
            long jCloseStream = this.body.closeStream();
            IIndexReader.IOne2OneIndex iOne2OneIndexWriteTo = new IntIndexStreamer().writeTo(this.out, jCloseStream, this.header);
            this.out.writeLong(jCloseStream);
            this.out.close();
            this.out = null;
            return createReader(iOne2OneIndexWriteTo, this.body.getReader(null));
        }

        public IIndexReader.IOne2ManyIndex createReader(IIndexReader.IOne2OneIndex iOne2OneIndex, IIndexReader.IOne2OneIndex iOne2OneIndex2) {
            return new IndexReader.IntIndex1NReader(this.indexFile, iOne2OneIndex, iOne2OneIndex2);
        }

        public void log(int i, int[] iArr) {
            set(i, iArr, 0, iArr.length);
        }

        public void log(int i, ArrayInt arrayInt) {
            set(i, arrayInt.toArray(), 0, arrayInt.size());
        }

        public IntArray1NWriter(int i, File file) {
            this.header = new int[i];
            this.indexFile = file;
            this.out = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
            IntIndexStreamer intIndexStreamer = new IntIndexStreamer();
            this.body = intIndexStreamer;
            intIndexStreamer.openStream(this.out, 0L);
        }

        public void log(Identifier identifier, int i, ArrayLong arrayLong) {
            int iReverse;
            int i2;
            long jFirstElement = arrayLong.firstElement();
            arrayLong.sort();
            int size = arrayLong.size();
            int[] iArr = new int[size];
            long jFirstElement2 = arrayLong.firstElement() - 1;
            int i3 = 1;
            int i4 = 0;
            while (i4 < size) {
                long j = arrayLong.get(i4);
                if (jFirstElement2 != j && (iReverse = identifier.reverse(j)) >= 0) {
                    if (j == jFirstElement) {
                        i2 = i3;
                        i3 = 0;
                    } else {
                        i2 = i3 + 1;
                    }
                    iArr[i3] = iReverse;
                    i3 = i2;
                }
                i4++;
                jFirstElement2 = j;
            }
            set(i, iArr, 0, i3);
        }

        public void set(int i, int[] iArr, int i2, int i3) {
            this.header[i] = this.body.size();
            this.body.add(i3);
            this.body.addAll(iArr, i2, i3);
        }
    }

    public static abstract class IntIndex<V> {
        public int pageSize;
        public Pages<V> pages;
        public int size;

        public abstract ArrayIntCompressed getPage(int i);

        public IntIndex() {
        }

        public int size() {
            return this.size;
        }

        public IteratorInt iterator() {
            return new IntIndexIterator(this);
        }

        public synchronized void unload() {
            this.pages = new Pages<>((this.size / this.pageSize) + 1);
        }

        public IntIndex(int i) {
            init(i, 1000000);
        }

        public int get(int i) {
            return getPage(i / this.pageSize).get(i % this.pageSize);
        }

        public int[] getAll(int[] iArr) {
            int length = iArr.length;
            int[] iArr2 = new int[length];
            int i = -1;
            ArrayIntCompressed page = null;
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = iArr[i2] / this.pageSize;
                if (i3 != i) {
                    page = getPage(i3);
                    i = i3;
                }
                iArr2[i2] = page.get(iArr[i2] % this.pageSize);
            }
            return iArr2;
        }

        public void init(int i, int i2) {
            this.size = i;
            this.pageSize = i2;
            this.pages = new Pages<>((i / i2) + 1);
        }

        public void set(int i, int i2) {
            getPage(i / this.pageSize).set(i % this.pageSize, i2);
        }

        public int[] getNext(int i, int i2) {
            int[] iArr = new int[i2];
            int i3 = this.pageSize;
            int i4 = i / i3;
            int i5 = i % i3;
            ArrayIntCompressed page = getPage(i4);
            for (int i6 = 0; i6 < i2; i6++) {
                int i7 = i5 + 1;
                iArr[i6] = page.get(i5);
                if (i7 >= this.pageSize) {
                    i4++;
                    page = getPage(i4);
                    i5 = 0;
                } else {
                    i5 = i7;
                }
            }
            return iArr;
        }
    }

    public static class IntIndexCollector extends IntIndex<ArrayIntCompressed> implements IIndexReader.IOne2OneIndex {
        public int mostSignificantBit;

        @Override // org.eclipse.mat.parser.index.IIndexReader
        public void close() {
        }

        @Override // org.eclipse.mat.parser.index.IIndexReader
        public void delete() {
            this.pages = null;
        }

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

        @Override // org.eclipse.mat.parser.index.IndexWriter.IntIndex, org.eclipse.mat.parser.index.IIndexReader.IOne2OneIndex
        public /* bridge */ /* synthetic */ int get(int i) {
            return super.get(i);
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.IntIndex, org.eclipse.mat.parser.index.IIndexReader.IOne2OneIndex
        public /* bridge */ /* synthetic */ int[] getAll(int[] iArr) {
            return super.getAll(iArr);
        }

        public IIndexReader.IOne2OneIndex writeTo(File file) {
            return new IntIndexStreamer().writeTo(file, iterator());
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.IntIndex
        public ArrayIntCompressed getPage(int i) {
            ArrayIntCompressed arrayIntCompressed = (ArrayIntCompressed) this.pages.get(i);
            if (arrayIntCompressed == null) {
                int i2 = this.size;
                int i3 = this.pageSize;
                if (i >= i2 / i3) {
                    i3 = i2 % i3;
                }
                ArrayIntCompressed arrayIntCompressed2 = new ArrayIntCompressed(i3, 31 - this.mostSignificantBit, 0);
                this.pages.put(i, arrayIntCompressed2);
                return arrayIntCompressed2;
            }
            return arrayIntCompressed;
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.IntIndex
        public /* bridge */ /* synthetic */ void set(int i, int i2) {
            super.set(i, i2);
        }

        public IntIndexCollector(int i, int i2) {
            super(i);
            this.mostSignificantBit = i2;
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.IntIndex, org.eclipse.mat.parser.index.IIndexReader.IOne2OneIndex
        public /* bridge */ /* synthetic */ int[] getNext(int i, int i2) {
            return super.getNext(i, i2);
        }

        public IIndexReader.IOne2OneIndex writeTo(DataOutputStream dataOutputStream, long j) {
            return new IntIndexStreamer().writeTo(dataOutputStream, j, iterator());
        }
    }

    public static class IntIndexStreamer extends IntIndex<SoftReference<ArrayIntCompressed>> {
        public int left;
        public DataOutputStream out;
        public int[] page;
        public ArrayLong pageStart;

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

        private void addPage() {
            int[] iArr = this.page;
            ArrayIntCompressed arrayIntCompressed = new ArrayIntCompressed(iArr, 0, iArr.length - this.left);
            byte[] byteArray = arrayIntCompressed.toByteArray();
            this.out.write(byteArray);
            int length = byteArray.length;
            Pages<V> pages = this.pages;
            pages.put(pages.size(), new SoftReference(arrayIntCompressed));
            ArrayLong arrayLong = this.pageStart;
            arrayLong.add(arrayLong.lastElement() + length);
            this.left = this.page.length;
        }

        public long closeStream() throws IOException {
            if (this.left < this.page.length) {
                addPage();
            }
            for (int i = 0; i < this.pageStart.size(); i++) {
                this.out.writeLong(this.pageStart.get(i));
            }
            this.out.writeInt(this.pageSize);
            this.out.writeInt(this.size);
            this.page = null;
            this.out = null;
            return ((this.pageStart.lastElement() + (this.pageStart.size() * 8)) + 8) - this.pageStart.firstElement();
        }

        public void addAll(int[] iArr) {
            addAll(iArr, 0, iArr.length);
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.IntIndex, org.eclipse.mat.parser.index.IIndexReader.IOne2OneIndex
        public /* bridge */ /* synthetic */ int get(int i) {
            return super.get(i);
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.IntIndex, org.eclipse.mat.parser.index.IIndexReader.IOne2OneIndex
        public /* bridge */ /* synthetic */ int[] getAll(int[] iArr) {
            return super.getAll(iArr);
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.IntIndex
        public ArrayIntCompressed getPage(int i) {
            throw new UnsupportedOperationException();
        }

        public void addAll(IteratorInt iteratorInt) {
            while (iteratorInt.hasNext()) {
                add(iteratorInt.next());
            }
        }

        public void add(int i) {
            if (this.left == 0) {
                addPage();
            }
            int[] iArr = this.page;
            int length = iArr.length;
            int i2 = this.left;
            this.left = i2 - 1;
            iArr[length - i2] = i;
            this.size++;
        }

        public IndexReader.IntIndexReader getReader(File file) {
            return new IndexReader.IntIndexReader(file, this.pages, this.size, this.pageSize, this.pageStart.toArray());
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.IntIndex
        public /* bridge */ /* synthetic */ void set(int i, int i2) {
            super.set(i, i2);
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.IntIndex, org.eclipse.mat.parser.index.IIndexReader.IOne2OneIndex
        public /* bridge */ /* synthetic */ int[] getNext(int i, int i2) {
            return super.getNext(i, i2);
        }

        public void openStream(DataOutputStream dataOutputStream, long j) {
            this.out = dataOutputStream;
            init(0, 1000000);
            this.page = new int[this.pageSize];
            ArrayLong arrayLong = new ArrayLong();
            this.pageStart = arrayLong;
            arrayLong.add(j);
            this.left = this.page.length;
        }

        public IIndexReader.IOne2OneIndex writeTo(File file, int[] iArr) throws IOException {
            DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
            openStream(dataOutputStream, 0L);
            addAll(iArr);
            closeStream();
            dataOutputStream.close();
            return getReader(file);
        }

        public IIndexReader.IOne2OneIndex writeTo(File file, IteratorInt iteratorInt) throws IOException {
            DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
            openStream(dataOutputStream, 0L);
            addAll(iteratorInt);
            closeStream();
            dataOutputStream.close();
            return getReader(file);
        }

        public IIndexReader.IOne2OneIndex writeTo(DataOutputStream dataOutputStream, long j, IteratorInt iteratorInt) throws IOException {
            openStream(dataOutputStream, j);
            addAll(iteratorInt);
            closeStream();
            return getReader(null);
        }

        public IIndexReader.IOne2OneIndex writeTo(DataOutputStream dataOutputStream, long j, int[] iArr) throws IOException {
            openStream(dataOutputStream, j);
            addAll(iArr);
            closeStream();
            return getReader(null);
        }

        public void addAll(int[] iArr, int i, int i2) {
            while (i2 > 0) {
                if (this.left == 0) {
                    addPage();
                }
                int iMin = Math.min(this.left, i2);
                int[] iArr2 = this.page;
                System.arraycopy(iArr, i, iArr2, iArr2.length - this.left, iMin);
                this.left -= iMin;
                this.size += iMin;
                i2 -= iMin;
                i += iMin;
            }
        }
    }

    public static class LongArray1NWriter {
        public LongIndexStreamer body;
        public int[] header;
        public File indexFile;
        public DataOutputStream out;

        public File getIndexFile() {
            return this.indexFile;
        }

        public void cancel() {
            try {
                DataOutputStream dataOutputStream = this.out;
                if (dataOutputStream != null) {
                    dataOutputStream.close();
                    this.body = null;
                    this.out = null;
                }
                if (!this.indexFile.exists()) {
                    return;
                }
            } catch (IOException unused) {
                if (!this.indexFile.exists()) {
                    return;
                }
            } catch (Throwable th) {
                if (this.indexFile.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.indexFile);
                }
                throw th;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.indexFile);
        }

        public void flush() throws IOException {
            long jCloseStream = this.body.closeStream();
            new IntIndexStreamer().writeTo(this.out, jCloseStream, this.header).close();
            this.out.writeLong(jCloseStream);
            this.out.close();
            this.out = null;
        }

        public void log(int i, long[] jArr) {
            set(i, jArr, 0, jArr.length);
        }

        public LongArray1NWriter(int i, File file) {
            this.header = new int[i];
            this.indexFile = file;
            this.out = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
            LongIndexStreamer longIndexStreamer = new LongIndexStreamer();
            this.body = longIndexStreamer;
            longIndexStreamer.openStream(this.out, 0L);
        }

        public void set(int i, long[] jArr, int i2, int i3) {
            this.header[i] = this.body.size() + 1;
            this.body.add(i3);
            this.body.addAll(jArr, i2, i3);
        }
    }

    public static abstract class LongIndex {
        public HashMapIntLong binarySearchCache = new HashMapIntLong(1024);
        public int pageSize;
        public HashMapIntObject<Object> pages;
        public int size;

        public abstract ArrayLongCompressed getPage(int i);

        public int size() {
            return this.size;
        }

        public IteratorLong iterator() {
            return new LongIndexIterator(this);
        }

        public LongIndex() {
        }

        public synchronized void unload() {
            this.pages = new HashMapIntObject<>((this.size / this.pageSize) + 1);
            this.binarySearchCache = new HashMapIntLong(1024);
        }

        public long get(int i) {
            return getPage(i / this.pageSize).get(i % this.pageSize);
        }

        public LongIndex(int i) {
            init(i, 500000);
        }

        public int reverse(long j) {
            long j2;
            int i = this.size - 1;
            int i2 = 0;
            ArrayLongCompressed page = null;
            int i3 = -1;
            int i4 = 0;
            while (i2 <= i) {
                int i5 = (i2 + i) >> 1;
                int i6 = i4 + 1;
                if (i4 < 10) {
                    try {
                        j2 = this.binarySearchCache.get(i5);
                    } catch (NoSuchElementException unused) {
                        int i7 = i5 / this.pageSize;
                        if (i7 != i3) {
                            page = getPage(i7);
                            i3 = i7;
                        }
                        j2 = page.get(i5 % this.pageSize);
                        this.binarySearchCache.put(i5, j2);
                    }
                } else {
                    int i8 = i5 / this.pageSize;
                    if (i8 != i3) {
                        page = getPage(i8);
                        i3 = i8;
                    }
                    j2 = page.get(i5 % this.pageSize);
                }
                if (j2 < j) {
                    i2 = i5 + 1;
                } else if (j2 > j) {
                    i = i5 - 1;
                } else {
                    return i5;
                }
                i4 = i6;
            }
            return -(i2 + 1);
        }

        public void init(int i, int i2) {
            this.size = i;
            this.pageSize = i2;
            this.pages = new HashMapIntObject<>((i / i2) + 1);
        }

        public void set(int i, long j) {
            getPage(i / this.pageSize).set(i % this.pageSize, j);
        }

        public long[] getNext(int i, int i2) {
            long[] jArr = new long[i2];
            int i3 = this.pageSize;
            int i4 = i / i3;
            int i5 = i % i3;
            ArrayLongCompressed page = getPage(i4);
            for (int i6 = 0; i6 < i2; i6++) {
                int i7 = i5 + 1;
                jArr[i6] = page.get(i5);
                if (i7 >= this.pageSize) {
                    i4++;
                    page = getPage(i4);
                    i5 = 0;
                } else {
                    i5 = i7;
                }
            }
            return jArr;
        }
    }

    public static class LongIndexCollector extends LongIndex {
        public int mostSignificantBit;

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

        @Override // org.eclipse.mat.parser.index.IndexWriter.LongIndex, org.eclipse.mat.parser.index.IIndexReader.IOne2LongIndex
        public /* bridge */ /* synthetic */ long get(int i) {
            return super.get(i);
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.LongIndex, org.eclipse.mat.parser.index.IIndexReader.IOne2LongIndex
        public /* bridge */ /* synthetic */ int reverse(long j) {
            return super.reverse(j);
        }

        public IIndexReader.IOne2LongIndex writeTo(File file) {
            return new LongIndexStreamer().writeTo(file, this.size, this.pages, this.pageSize);
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.LongIndex
        public ArrayLongCompressed getPage(int i) {
            ArrayLongCompressed arrayLongCompressed = (ArrayLongCompressed) this.pages.get(i);
            if (arrayLongCompressed == null) {
                int i2 = this.size;
                int i3 = this.pageSize;
                if (i >= i2 / i3) {
                    i3 = i2 % i3;
                }
                ArrayLongCompressed arrayLongCompressed2 = new ArrayLongCompressed(i3, 63 - this.mostSignificantBit, 0);
                this.pages.put(i, arrayLongCompressed2);
                return arrayLongCompressed2;
            }
            return arrayLongCompressed;
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.LongIndex
        public /* bridge */ /* synthetic */ void set(int i, long j) {
            super.set(i, j);
        }

        public LongIndexCollector(int i, int i2) {
            super(i);
            this.mostSignificantBit = i2;
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.LongIndex, org.eclipse.mat.parser.index.IIndexReader.IOne2LongIndex
        public /* bridge */ /* synthetic */ long[] getNext(int i, int i2) {
            return super.getNext(i, i2);
        }
    }

    public static class LongIndexStreamer extends LongIndex {
        public int left;
        public DataOutputStream out;
        public long[] page;
        public ArrayLong pageStart;

        public LongIndexStreamer() {
        }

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

        public void close() throws IOException {
            DataOutputStream dataOutputStream = this.out;
            closeStream();
            dataOutputStream.close();
        }

        private void addPage() {
            long[] jArr = this.page;
            ArrayLongCompressed arrayLongCompressed = new ArrayLongCompressed(jArr, 0, jArr.length - this.left);
            byte[] byteArray = arrayLongCompressed.toByteArray();
            this.out.write(byteArray);
            int length = byteArray.length;
            HashMapIntObject<Object> hashMapIntObject = this.pages;
            hashMapIntObject.put(hashMapIntObject.size(), new SoftReference(arrayLongCompressed));
            ArrayLong arrayLong = this.pageStart;
            arrayLong.add(arrayLong.lastElement() + length);
            this.left = this.page.length;
        }

        public long closeStream() throws IOException {
            if (this.left < this.page.length) {
                addPage();
            }
            for (int i = 0; i < this.pageStart.size(); i++) {
                this.out.writeLong(this.pageStart.get(i));
            }
            this.out.writeInt(this.pageSize);
            this.out.writeInt(this.size);
            this.page = null;
            this.out = null;
            return ((this.pageStart.lastElement() + (this.pageStart.size() * 8)) + 8) - this.pageStart.firstElement();
        }

        public void addAll(long[] jArr) {
            addAll(jArr, 0, jArr.length);
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.LongIndex, org.eclipse.mat.parser.index.IIndexReader.IOne2LongIndex
        public /* bridge */ /* synthetic */ long get(int i) {
            return super.get(i);
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.LongIndex
        public ArrayLongCompressed getPage(int i) {
            throw new UnsupportedOperationException();
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.LongIndex, org.eclipse.mat.parser.index.IIndexReader.IOne2LongIndex
        public /* bridge */ /* synthetic */ int reverse(long j) {
            return super.reverse(j);
        }

        public void addAll(IteratorLong iteratorLong) {
            while (iteratorLong.hasNext()) {
                add(iteratorLong.next());
            }
        }

        public LongIndexStreamer(File file) {
            openStream(new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file))), 0L);
        }

        public void add(long j) {
            if (this.left == 0) {
                addPage();
            }
            long[] jArr = this.page;
            int length = jArr.length;
            int i = this.left;
            this.left = i - 1;
            jArr[length - i] = j;
            this.size++;
        }

        public void addAll(ArrayLong arrayLong) {
            IteratorLong it = arrayLong.iterator();
            while (it.hasNext()) {
                add(it.next());
            }
        }

        public IndexReader.LongIndexReader getReader(File file) {
            return new IndexReader.LongIndexReader(file, this.pages, this.size, this.pageSize, this.pageStart.toArray());
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.LongIndex
        public /* bridge */ /* synthetic */ void set(int i, long j) {
            super.set(i, j);
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.LongIndex, org.eclipse.mat.parser.index.IIndexReader.IOne2LongIndex
        public /* bridge */ /* synthetic */ long[] getNext(int i, int i2) {
            return super.getNext(i, i2);
        }

        public void openStream(DataOutputStream dataOutputStream, long j) {
            this.out = dataOutputStream;
            init(0, 500000);
            this.page = new long[this.pageSize];
            ArrayLong arrayLong = new ArrayLong();
            this.pageStart = arrayLong;
            arrayLong.add(j);
            this.left = this.page.length;
        }

        public IIndexReader.IOne2LongIndex writeTo(File file, ArrayLong arrayLong) throws IOException {
            DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
            openStream(dataOutputStream, 0L);
            addAll(arrayLong);
            closeStream();
            dataOutputStream.close();
            return getReader(file);
        }

        public IIndexReader.IOne2LongIndex writeTo(File file, long[] jArr) throws IOException {
            DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
            openStream(dataOutputStream, 0L);
            addAll(jArr);
            closeStream();
            dataOutputStream.close();
            return getReader(file);
        }

        public IIndexReader.IOne2LongIndex writeTo(File file, IteratorLong iteratorLong) throws IOException {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(fileOutputStream));
                openStream(dataOutputStream, 0L);
                addAll(iteratorLong);
                closeStream();
                dataOutputStream.flush();
                return getReader(file);
            } finally {
                try {
                    fileOutputStream.close();
                } catch (IOException unused) {
                }
            }
        }

        public void addAll(long[] jArr, int i, int i2) {
            while (i2 > 0) {
                if (this.left == 0) {
                    addPage();
                }
                int iMin = Math.min(this.left, i2);
                long[] jArr2 = this.page;
                System.arraycopy(jArr, i, jArr2, jArr2.length - this.left, iMin);
                this.left -= iMin;
                this.size += iMin;
                i2 -= iMin;
                i += iMin;
            }
        }

        public IIndexReader.IOne2LongIndex writeTo(File file, int i, HashMapIntObject<Object> hashMapIntObject, int i2) throws IOException {
            int i3;
            int i4;
            DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
            openStream(dataOutputStream, 0L);
            int i5 = i / i2;
            int i6 = i % i2;
            if (i6 > 0) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            int i7 = i5 + i3;
            int i8 = 0;
            while (i8 < i7) {
                ArrayLongCompressed arrayLongCompressed = (ArrayLongCompressed) hashMapIntObject.get(i8);
                i8++;
                if (i8 < i7) {
                    i4 = i2;
                } else {
                    i4 = i6;
                }
                if (arrayLongCompressed == null) {
                    addAll(new long[i4]);
                } else {
                    for (int i9 = 0; i9 < i4; i9++) {
                        add(arrayLongCompressed.get(i9));
                    }
                }
            }
            closeStream();
            dataOutputStream.close();
            return getReader(file);
        }
    }

    public static class Pages<V> {
        public Object[] elements;
        public int size;

        public int size() {
            return this.size;
        }

        public Pages(int i) {
            this.elements = new Object[i];
        }

        public V get(int i) {
            Object[] objArr = this.elements;
            if (i >= objArr.length) {
                return null;
            }
            return (V) objArr[i];
        }

        private void ensureCapacity(int i) {
            Object[] objArr = this.elements;
            int length = objArr.length;
            if (i > length) {
                int i2 = ((length * 3) / 2) + 1;
                if (i2 >= i) {
                    i = i2;
                }
                Object[] objArr2 = new Object[i];
                System.arraycopy(objArr, 0, objArr2, 0, Math.min(objArr.length, i));
                this.elements = objArr2;
            }
        }

        public void put(int i, V v) {
            int i2 = i + 1;
            ensureCapacity(i2);
            this.elements[i] = v;
            this.size = Math.max(this.size, i2);
        }
    }

    public static class IntIndexIterator implements IteratorInt {
        public IntIndex<?> intArray;
        public int nextIndex;

        @Override // org.eclipse.mat.collect.IteratorInt
        public boolean hasNext() {
            if (this.nextIndex < this.intArray.size()) {
                return true;
            }
            return false;
        }

        @Override // org.eclipse.mat.collect.IteratorInt
        public int next() {
            IntIndex<?> intIndex = this.intArray;
            int i = this.nextIndex;
            this.nextIndex = i + 1;
            return intIndex.get(i);
        }

        public IntIndexIterator(IntIndex<?> intIndex) {
            this.intArray = intIndex;
        }
    }

    public static class LongIndexIterator implements IteratorLong {
        public LongIndex longArray;
        public int nextIndex;

        @Override // org.eclipse.mat.collect.IteratorLong
        public boolean hasNext() {
            if (this.nextIndex < this.longArray.size()) {
                return true;
            }
            return false;
        }

        @Override // org.eclipse.mat.collect.IteratorLong
        public long next() {
            LongIndex longIndex = this.longArray;
            int i = this.nextIndex;
            this.nextIndex = i + 1;
            return longIndex.get(i);
        }

        public LongIndexIterator(LongIndex longIndex) {
            this.longArray = longIndex;
        }
    }

    public static class IntIndexCollectorUncompressed {
        public int[] dataElements;

        public IntIndexCollectorUncompressed(int i) {
            this.dataElements = new int[i];
        }

        public int get(int i) {
            return this.dataElements[i];
        }

        public IIndexReader.IOne2OneIndex writeTo(File file) {
            return new IntIndexStreamer().writeTo(file, this.dataElements);
        }

        public void set(int i, int i2) {
            this.dataElements[i] = i2;
        }
    }

    public static class LongIndexCollectorUncompressed {
        public long[] dataElements;

        public LongIndexCollectorUncompressed(int i) {
            this.dataElements = new long[i];
        }

        public long get(int i) {
            return this.dataElements[i];
        }

        public IIndexReader.IOne2LongIndex writeTo(File file) {
            return new LongIndexStreamer().writeTo(file, this.dataElements);
        }

        public void set(int i, long j) {
            this.dataElements[i] = j;
        }
    }

    public static int mostSignificantBit(long j) {
        long j2 = j >>> 32;
        if (j2 == 0) {
            return mostSignificantBit((int) j);
        }
        return mostSignificantBit((int) j2) + 32;
    }

    public static class IntArray1NSortedWriter extends IntArray1NWriter {
        public IntArray1NSortedWriter(int i, File file) {
            super(i, file);
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.IntArray1NWriter
        public IIndexReader.IOne2ManyIndex createReader(IIndexReader.IOne2OneIndex iOne2OneIndex, IIndexReader.IOne2OneIndex iOne2OneIndex2) {
            return new IndexReader.IntIndex1NSortedReader(this.indexFile, iOne2OneIndex, iOne2OneIndex2);
        }

        @Override // org.eclipse.mat.parser.index.IndexWriter.IntArray1NWriter
        public void set(int i, int[] iArr, int i2, int i3) {
            this.header[i] = this.body.size() + 1;
            this.body.addAll(iArr, i2, i3);
        }
    }

    public static long[] copyOf(long[] jArr, int i) {
        long[] jArr2 = new long[i];
        System.arraycopy(jArr, 0, jArr2, 0, Math.min(jArr.length, i));
        return jArr2;
    }
}
