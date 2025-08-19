package org.eclipse.mat.hprof;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.eclipse.mat.collect.IteratorLong;
import org.eclipse.mat.hprof.extension.IParsingEnhancer;
import org.eclipse.mat.parser.IIndexBuilder;
import org.eclipse.mat.parser.IPreliminaryIndex;
import org.eclipse.mat.parser.index.IIndexReader;
import org.eclipse.mat.parser.index.IndexWriter;
import org.eclipse.mat.util.IProgressListener;
import org.eclipse.mat.util.MessageUtil;
import org.eclipse.mat.util.SimpleMonitor;

/* loaded from: classes49.dex */
public class HprofIndexBuilder implements IIndexBuilder {
    public List<IParsingEnhancer> enhancers;
    public File file;
    public IIndexReader.IOne2LongIndex id2position;
    public String prefix;

    public static final class IndexIterator implements IteratorLong {
        public final IIndexReader.IOne2LongIndex id2position;
        public int nextIndex;
        public final int[] purgedMapping;

        @Override // org.eclipse.mat.collect.IteratorLong
        public boolean hasNext() {
            if (this.nextIndex < this.purgedMapping.length) {
                return true;
            }
            return false;
        }

        @Override // org.eclipse.mat.collect.IteratorLong
        public long next() {
            long j = this.id2position.get(this.nextIndex);
            findNext();
            return j;
        }

        public void findNext() {
            this.nextIndex++;
            while (true) {
                int i = this.nextIndex;
                int[] iArr = this.purgedMapping;
                if (i < iArr.length && iArr[i] < 0) {
                    this.nextIndex = i + 1;
                } else {
                    return;
                }
            }
        }

        public IndexIterator(IIndexReader.IOne2LongIndex iOne2LongIndex, int[] iArr) {
            this.nextIndex = -1;
            this.id2position = iOne2LongIndex;
            this.purgedMapping = iArr;
            findNext();
        }
    }

    @Override // org.eclipse.mat.parser.IIndexBuilder
    public void cancel() {
        IIndexReader.IOne2LongIndex iOne2LongIndex = this.id2position;
        if (iOne2LongIndex != null) {
            try {
                iOne2LongIndex.close();
            } catch (IOException unused) {
            }
            this.id2position.delete();
        }
    }

    @Override // org.eclipse.mat.parser.IIndexBuilder
    public void init(File file, String str) {
        this.file = file;
        this.prefix = str;
        this.enhancers = new ArrayList();
    }

    @Override // org.eclipse.mat.parser.IIndexBuilder
    public void clean(int[] iArr, IProgressListener iProgressListener) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.prefix);
        sb.append("o2hprof.index");
        File file = new File(StringBuilderCache.release(sb));
        iProgressListener.subTask(MessageUtil.format(Messages.HprofIndexBuilder_Writing, file.getAbsolutePath()));
        try {
            new IndexWriter.LongIndexStreamer().writeTo(file, new IndexIterator(this.id2position, iArr)).close();
        } catch (IOException unused) {
        }
        try {
            this.id2position.close();
        } catch (IOException unused2) {
        }
        this.id2position.delete();
        this.id2position = null;
    }

    @Override // org.eclipse.mat.parser.IIndexBuilder
    public void fill(IPreliminaryIndex iPreliminaryIndex, IProgressListener iProgressListener) {
        SimpleMonitor simpleMonitor = new SimpleMonitor(MessageUtil.format(Messages.HprofIndexBuilder_Parsing, this.file.getAbsolutePath()), iProgressListener, new int[]{LivePhotoEditExperiments.DEFAULT, 1500});
        iProgressListener.beginTask(MessageUtil.format(Messages.HprofIndexBuilder_Parsing, this.file.getName()), 3000);
        HprofParserHandlerImpl hprofParserHandlerImpl = new HprofParserHandlerImpl();
        hprofParserHandlerImpl.beforePass1(iPreliminaryIndex.getSnapshotInfo());
        SimpleMonitor.Listener listener = (SimpleMonitor.Listener) simpleMonitor.nextMonitor();
        listener.beginTask(MessageUtil.format(Messages.HprofIndexBuilder_Scanning, this.file.getAbsolutePath()), (int) (this.file.length() / 1000));
        new Pass1Parser(hprofParserHandlerImpl, listener).read(this.file);
        if (!iProgressListener.isCanceled()) {
            listener.done();
            hprofParserHandlerImpl.beforePass2(iProgressListener);
            SimpleMonitor.Listener listener2 = (SimpleMonitor.Listener) simpleMonitor.nextMonitor();
            listener2.beginTask(MessageUtil.format(Messages.HprofIndexBuilder_ExtractingObjects, this.file.getAbsolutePath()), (int) (this.file.length() / 1000));
            new Pass2Parser(hprofParserHandlerImpl, listener2).read(this.file);
            if (!iProgressListener.isCanceled()) {
                listener2.done();
                if (!iProgressListener.isCanceled()) {
                    Iterator<IParsingEnhancer> it = this.enhancers.iterator();
                    while (it.hasNext()) {
                        it.next().onParsingCompleted(hprofParserHandlerImpl.getSnapshotInfo());
                    }
                    this.id2position = hprofParserHandlerImpl.fillIn(iPreliminaryIndex);
                    return;
                }
                throw new IProgressListener.OperationCanceledException();
            }
            throw new IProgressListener.OperationCanceledException();
        }
        throw new IProgressListener.OperationCanceledException();
    }
}
