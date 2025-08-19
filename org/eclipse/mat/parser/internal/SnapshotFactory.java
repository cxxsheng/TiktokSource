package org.eclipse.mat.parser.internal;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.eclipse.mat.SnapshotException;
import org.eclipse.mat.parser.IIndexBuilder;
import org.eclipse.mat.parser.internal.util.ParserRegistry;
import org.eclipse.mat.parser.model.XSnapshotInfo;
import org.eclipse.mat.snapshot.ISnapshot;
import org.eclipse.mat.util.IProgressListener;
import org.eclipse.mat.util.MessageUtil;

/* loaded from: classes49.dex */
public class SnapshotFactory {
    public Map<File, SnapshotEntry> snapshotCache = new HashMap();

    private void deleteIndexFiles(File file) {
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            parentFile = new File(".");
        }
        final String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            name = name.substring(0, iLastIndexOf);
        }
        final Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\.(.*\\.)?index$");
        final Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\.inbound\\.index.*\\.log$");
        File[] fileArrListFiles = parentFile.listFiles(new FileFilter() { // from class: org.eclipse.mat.parser.internal.SnapshotFactory.1
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                if (file2.isDirectory()) {
                    return false;
                }
                String name2 = file2.getName();
                if (!name2.startsWith(name)) {
                    return false;
                }
                if (!patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(name2).matches() && !patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2.matcher(name2).matches()) {
                    return false;
                }
                return true;
            }
        });
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
        }
    }

    public synchronized void dispose(ISnapshot iSnapshot) {
        Iterator<SnapshotEntry> it = this.snapshotCache.values().iterator();
        while (it.hasNext()) {
            SnapshotEntry next = it.next();
            ISnapshot iSnapshot2 = next.snapshot.get();
            if (iSnapshot2 == null) {
                it.remove();
            } else if (iSnapshot2 == iSnapshot) {
                int i = next.usageCount - 1;
                next.usageCount = i;
                if (i == 0) {
                    iSnapshot.dispose();
                    it.remove();
                }
                return;
            }
        }
        if (iSnapshot != null) {
            iSnapshot.dispose();
        }
    }

    public static class SnapshotEntry {
        public WeakReference<ISnapshot> snapshot;
        public int usageCount;

        public SnapshotEntry(int i, ISnapshot iSnapshot) {
            this.usageCount = i;
            this.snapshot = new WeakReference<>(iSnapshot);
        }
    }

    public ISnapshot openSnapshot(File file, Map<String, String> map, IProgressListener iProgressListener) throws Throwable {
        String strRelease;
        String name;
        ISnapshot fromFile;
        File file2;
        ISnapshot iSnapshot;
        SnapshotEntry snapshotEntry = this.snapshotCache.get(file);
        if (snapshotEntry != null && (iSnapshot = snapshotEntry.snapshot.get()) != null) {
            snapshotEntry.usageCount++;
            return iSnapshot;
        }
        String absolutePath = file.getAbsolutePath();
        int iLastIndexOf = absolutePath.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            strRelease = absolutePath.substring(0, iLastIndexOf + 1);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(absolutePath);
            sb.append(".");
            strRelease = StringBuilderCache.release(sb);
        }
        try {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("index");
            file2 = new File(StringBuilderCache.release(sb2));
        } catch (IOException e) {
            if (e.getMessage() != null) {
                name = e.getMessage();
            } else {
                name = e.getClass().getName();
            }
            String str = MessageUtil.format(Messages.SnapshotFactoryImpl_Error_ReparsingHeapDump, name);
            iProgressListener.sendUserMessage(IProgressListener.Severity.WARNING, str, e);
            iProgressListener.subTask(str);
        }
        if (file2.exists()) {
            if (file.lastModified() < file2.lastModified()) {
                fromFile = SnapshotImpl.readFromFile(file, strRelease, iProgressListener);
                if (fromFile == null) {
                }
            } else {
                iProgressListener.sendUserMessage(IProgressListener.Severity.INFO, MessageUtil.format(Messages.SnapshotFactoryImpl_ReparsingHeapDumpAsIndexOutOfDate, file.getPath(), new Date(file.lastModified()), file2.getPath(), new Date(file2.lastModified())), null);
                iProgressListener.subTask(Messages.SnapshotFactoryImpl_ReparsingHeapDumpWithOutOfDateIndex);
            }
            deleteIndexFiles(file);
            fromFile = parse(file, strRelease, map, iProgressListener);
        } else {
            deleteIndexFiles(file);
            fromFile = parse(file, strRelease, map, iProgressListener);
        }
        this.snapshotCache.put(file, new SnapshotEntry(1, fromFile));
        return fromFile;
    }

    private final ISnapshot parse(File file, String str, Map<String, String> map, IProgressListener iProgressListener) throws SnapshotException {
        List<ParserRegistry.Parser> listMatchParser = ParserRegistry.matchParser(file.getName());
        if (listMatchParser.isEmpty()) {
            listMatchParser.addAll(ParserRegistry.allParsers());
        }
        ArrayList arrayList = new ArrayList();
        for (ParserRegistry.Parser parser : listMatchParser) {
            IIndexBuilder indexBuilder = parser.getIndexBuilder();
            if (indexBuilder != null) {
                try {
                    indexBuilder.init(file, str);
                    XSnapshotInfo xSnapshotInfo = new XSnapshotInfo();
                    xSnapshotInfo.setPath(file.getAbsolutePath());
                    xSnapshotInfo.setPrefix(str);
                    xSnapshotInfo.setProperty("$heapFormat", parser.getId());
                    if (Boolean.parseBoolean(map.get("keep_unreachable_objects"))) {
                        xSnapshotInfo.setProperty("keep_unreachable_objects", 2048);
                    }
                    PreliminaryIndexImpl preliminaryIndexImpl = new PreliminaryIndexImpl(xSnapshotInfo);
                    indexBuilder.fill(preliminaryIndexImpl, iProgressListener);
                    SnapshotImplBuilder snapshotImplBuilder = new SnapshotImplBuilder(preliminaryIndexImpl.getSnapshotInfo());
                    indexBuilder.clean(GarbageCleaner.clean(preliminaryIndexImpl, snapshotImplBuilder, map, iProgressListener), iProgressListener);
                    SnapshotImpl snapshotImplCreate = snapshotImplBuilder.create(parser, iProgressListener);
                    snapshotImplCreate.calculateDominatorTree(iProgressListener);
                    return snapshotImplCreate;
                } catch (IOException e) {
                    arrayList.add(e);
                    indexBuilder.cancel();
                } catch (Exception e2) {
                    indexBuilder.cancel();
                    throw SnapshotException.rethrow(e2);
                }
            }
        }
        throw new SnapshotException(MessageUtil.format(Messages.SnapshotFactoryImpl_Error_NoParserRegistered, file.getName()));
    }
}
