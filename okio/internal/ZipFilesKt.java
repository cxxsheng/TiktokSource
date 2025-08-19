package okio.internal;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okio.BufferedSource;
import okio.FileHandle;
import okio.FileSystem;
import okio.Okio;
import okio.Path;
import okio.ZipFileSystem;

/* loaded from: classes47.dex */
public final class ZipFilesKt {
    public static final long filetimeToEpochMillis(long j) {
        return (j / 10000) - 11644473600000L;
    }

    public static final void skipLocalHeader(BufferedSource bufferedSource) throws IOException {
        Intrinsics.checkNotNullParameter(bufferedSource, "<this>");
        readOrSkipLocalHeader(bufferedSource, null);
    }

    public static final String getHex(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("0x");
        CharsKt.checkRadix(16);
        String string = Integer.toString(i, 16);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        return StringBuilderCache.release(sb);
    }

    public static final EocdRecord readEocdRecord(BufferedSource bufferedSource) throws IOException {
        int shortLe = bufferedSource.readShortLe() & 65535;
        int shortLe2 = bufferedSource.readShortLe() & 65535;
        long shortLe3 = bufferedSource.readShortLe() & 65535;
        if (shortLe3 == (bufferedSource.readShortLe() & 65535) && shortLe == 0 && shortLe2 == 0) {
            bufferedSource.skip(4L);
            return new EocdRecord(shortLe3, 4294967295L & bufferedSource.readIntLe(), bufferedSource.readShortLe() & 65535);
        }
        throw new IOException("unsupported zip: spanned");
    }

    public static final Map<Path, ZipEntry> buildIndex(List<ZipEntry> list) {
        Path path = Path.Companion.get$default(Path.Companion, "/", false, 1, (Object) null);
        Map<Path, ZipEntry> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(path, new ZipEntry(path, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null)));
        for (ZipEntry zipEntry : CollectionsKt___CollectionsKt.sortedWith(list, new Comparator() { // from class: okio.internal.ZipFilesKt$buildIndex$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues(((ZipEntry) t2).getCanonicalPath(), ((ZipEntry) t3).getCanonicalPath());
            }
        })) {
            if (mapMutableMapOf.put(zipEntry.getCanonicalPath(), zipEntry) == null) {
                while (true) {
                    Path pathParent = zipEntry.getCanonicalPath().parent();
                    if (pathParent == null) {
                        break;
                    }
                    ZipEntry zipEntry2 = mapMutableMapOf.get(pathParent);
                    if (zipEntry2 != null) {
                        zipEntry2.getChildren().add(zipEntry.getCanonicalPath());
                        break;
                    }
                    ZipEntry zipEntry3 = new ZipEntry(pathParent, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null);
                    mapMutableMapOf.put(pathParent, zipEntry3);
                    zipEntry3.getChildren().add(zipEntry.getCanonicalPath());
                    zipEntry = zipEntry3;
                }
            }
        }
        return mapMutableMapOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ZipEntry readCentralDirectoryZipEntry(final BufferedSource bufferedSource) throws IOException {
        long j;
        Intrinsics.checkNotNullParameter(bufferedSource, "<this>");
        int intLe = bufferedSource.readIntLe();
        if (intLe == 33639248) {
            bufferedSource.skip(4L);
            int shortLe = bufferedSource.readShortLe() & 65535;
            if ((shortLe & 1) == 0) {
                int shortLe2 = bufferedSource.readShortLe() & 65535;
                int shortLe3 = bufferedSource.readShortLe() & 65535;
                int shortLe4 = bufferedSource.readShortLe() & 65535;
                long intLe2 = bufferedSource.readIntLe() & 4294967295L;
                final Ref.LongRef longRef = new Ref.LongRef();
                longRef.element = bufferedSource.readIntLe() & 4294967295L;
                final Ref.LongRef longRef2 = new Ref.LongRef();
                longRef2.element = bufferedSource.readIntLe() & 4294967295L;
                int shortLe5 = bufferedSource.readShortLe() & 65535;
                int shortLe6 = bufferedSource.readShortLe() & 65535;
                int shortLe7 = bufferedSource.readShortLe() & 65535;
                bufferedSource.skip(8L);
                final Ref.LongRef longRef3 = new Ref.LongRef();
                longRef3.element = bufferedSource.readIntLe() & 4294967295L;
                String utf8 = bufferedSource.readUtf8(shortLe5);
                if (!StringsKt__StringsKt.contains$default((CharSequence) utf8, (char) 0, false, 2, (Object) null)) {
                    if (longRef2.element == 4294967295L) {
                        j = 8 + 0;
                    } else {
                        j = 0;
                    }
                    if (longRef.element == 4294967295L) {
                        j += 8;
                    }
                    if (longRef3.element == 4294967295L) {
                        j += 8;
                    }
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                    final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    final long j2 = j;
                    readExtra(bufferedSource, shortLe6, new Function2<Integer, Long, Unit>() { // from class: okio.internal.ZipFilesKt.readCentralDirectoryZipEntry.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Long l) throws IOException {
                            long longLe;
                            int iIntValue = num.intValue();
                            long jLongValue = l.longValue();
                            if (iIntValue != 1) {
                                if (iIntValue == 10) {
                                    if (jLongValue >= 4) {
                                        bufferedSource.skip(4L);
                                        final BufferedSource bufferedSource2 = bufferedSource;
                                        final Ref.ObjectRef<Long> objectRef4 = objectRef;
                                        final Ref.ObjectRef<Long> objectRef5 = objectRef2;
                                        final Ref.ObjectRef<Long> objectRef6 = objectRef3;
                                        ZipFilesKt.readExtra(bufferedSource2, (int) (jLongValue - 4), new Function2<Integer, Long, Unit>() { // from class: okio.internal.ZipFilesKt.readCentralDirectoryZipEntry.1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Long] */
                                            /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.Long] */
                                            /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Long] */
                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Integer num2, Long l2) throws IOException {
                                                int iIntValue2 = num2.intValue();
                                                long jLongValue2 = l2.longValue();
                                                if (iIntValue2 == 1) {
                                                    Ref.ObjectRef<Long> objectRef7 = objectRef4;
                                                    if (objectRef7.element == null) {
                                                        if (jLongValue2 == 24) {
                                                            objectRef7.element = Long.valueOf(bufferedSource2.readLongLe());
                                                            objectRef5.element = Long.valueOf(bufferedSource2.readLongLe());
                                                            objectRef6.element = Long.valueOf(bufferedSource2.readLongLe());
                                                        } else {
                                                            throw new IOException("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                                                        }
                                                    } else {
                                                        throw new IOException("bad zip: NTFS extra attribute tag 0x0001 repeated");
                                                    }
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        });
                                    } else {
                                        throw new IOException("bad zip: NTFS extra too short");
                                    }
                                }
                            } else {
                                Ref.BooleanRef booleanRef2 = booleanRef;
                                if (!booleanRef2.element) {
                                    booleanRef2.element = true;
                                    if (jLongValue >= j2) {
                                        Ref.LongRef longRef4 = longRef2;
                                        long longLe2 = longRef4.element;
                                        if (longLe2 == 4294967295L) {
                                            longLe2 = bufferedSource.readLongLe();
                                        }
                                        longRef4.element = longLe2;
                                        Ref.LongRef longRef5 = longRef;
                                        long longLe3 = 0;
                                        if (longRef5.element == 4294967295L) {
                                            longLe = bufferedSource.readLongLe();
                                        } else {
                                            longLe = 0;
                                        }
                                        longRef5.element = longLe;
                                        Ref.LongRef longRef6 = longRef3;
                                        if (longRef6.element == 4294967295L) {
                                            longLe3 = bufferedSource.readLongLe();
                                        }
                                        longRef6.element = longLe3;
                                    } else {
                                        throw new IOException("bad zip: zip64 extra too short");
                                    }
                                } else {
                                    throw new IOException("bad zip: zip64 extra repeated");
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    if (j > 0 && !booleanRef.element) {
                        throw new IOException("bad zip: zip64 extra required but absent");
                    }
                    return new ZipEntry(Path.Companion.get$default(Path.Companion, "/", false, 1, (Object) null).resolve(utf8), StringsKt__StringsJVMKt.endsWith$default(utf8, "/", false, 2, null), bufferedSource.readUtf8(shortLe7), intLe2, longRef.element, longRef2.element, shortLe2, longRef3.element, shortLe4, shortLe3, (Long) objectRef.element, (Long) objectRef2.element, (Long) objectRef3.element, null, null, null, 57344, null);
                }
                throw new IOException("bad zip: filename contains 0x00");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unsupported zip: general purpose bit flag=");
            sb.append(getHex(shortLe));
            throw new IOException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("bad zip: expected ");
        sb2.append(getHex(33639248));
        sb2.append(" but was ");
        sb2.append(getHex(intLe));
        throw new IOException(StringBuilderCache.release(sb2));
    }

    public static final ZipEntry readLocalHeader(BufferedSource bufferedSource, ZipEntry centralDirectoryZipEntry) throws IOException {
        Intrinsics.checkNotNullParameter(bufferedSource, "<this>");
        Intrinsics.checkNotNullParameter(centralDirectoryZipEntry, "centralDirectoryZipEntry");
        ZipEntry orSkipLocalHeader = readOrSkipLocalHeader(bufferedSource, centralDirectoryZipEntry);
        Intrinsics.checkNotNull(orSkipLocalHeader);
        return orSkipLocalHeader;
    }

    public static final Long dosDateTimeToEpochMillis(int i, int i2) {
        if (i2 == -1) {
            return null;
        }
        return Long.valueOf(_ZlibJvmKt.datePartsToEpochMillis(((i >> 9) & NitaOptAB.OPEN_ALL) + 1980, (i >> 5) & 15, i & 31, (i2 >> 11) & 31, (i2 >> 5) & 63, (i2 & 31) << 1));
    }

    public static final EocdRecord readZip64EocdRecord(BufferedSource bufferedSource, EocdRecord eocdRecord) throws IOException {
        bufferedSource.skip(12L);
        int intLe = bufferedSource.readIntLe();
        int intLe2 = bufferedSource.readIntLe();
        long longLe = bufferedSource.readLongLe();
        if (longLe == bufferedSource.readLongLe() && intLe == 0 && intLe2 == 0) {
            bufferedSource.skip(8L);
            return new EocdRecord(longLe, bufferedSource.readLongLe(), eocdRecord.getCommentByteCount());
        }
        throw new IOException("unsupported zip: spanned");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ZipEntry readOrSkipLocalHeader(final BufferedSource bufferedSource, ZipEntry zipEntry) throws IOException {
        int intLe = bufferedSource.readIntLe();
        if (intLe == 67324752) {
            bufferedSource.skip(2L);
            int shortLe = bufferedSource.readShortLe() & 65535;
            if ((shortLe & 1) == 0) {
                bufferedSource.skip(18L);
                long shortLe2 = bufferedSource.readShortLe() & EnvExperiment.INTERVAL_MASK;
                int shortLe3 = bufferedSource.readShortLe() & 65535;
                bufferedSource.skip(shortLe2);
                if (zipEntry == null) {
                    bufferedSource.skip(shortLe3);
                    return null;
                }
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                readExtra(bufferedSource, shortLe3, new Function2<Integer, Long, Unit>() { // from class: okio.internal.ZipFilesKt.readOrSkipLocalHeader.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.Integer] */
                    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Integer] */
                    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.Integer] */
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Long l) throws IOException {
                        boolean z;
                        boolean z2;
                        int iIntValue = num.intValue();
                        long jLongValue = l.longValue();
                        if (iIntValue == 21589) {
                            long j = 1;
                            if (jLongValue >= 1) {
                                int i = bufferedSource.readByte() & 255;
                                boolean z3 = false;
                                if ((i & 1) == 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if ((i & 2) == 2) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if ((i & 4) == 4) {
                                    z3 = true;
                                }
                                BufferedSource bufferedSource2 = bufferedSource;
                                if (z) {
                                    j = 5;
                                }
                                if (z2) {
                                    j += 4;
                                }
                                if (z3) {
                                    j += 4;
                                }
                                if (jLongValue >= j) {
                                    if (z) {
                                        objectRef.element = Integer.valueOf(bufferedSource2.readIntLe());
                                    }
                                    if (z2) {
                                        objectRef2.element = Integer.valueOf(bufferedSource.readIntLe());
                                    }
                                    if (z3) {
                                        objectRef3.element = Integer.valueOf(bufferedSource.readIntLe());
                                    }
                                } else {
                                    throw new IOException("bad zip: extended timestamp extra too short");
                                }
                            } else {
                                throw new IOException("bad zip: extended timestamp extra too short");
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
                return zipEntry.copy$okio((Integer) objectRef.element, (Integer) objectRef2.element, (Integer) objectRef3.element);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unsupported zip: general purpose bit flag=");
            sb.append(getHex(shortLe));
            throw new IOException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("bad zip: expected ");
        sb2.append(getHex(67324752));
        sb2.append(" but was ");
        sb2.append(getHex(intLe));
        throw new IOException(StringBuilderCache.release(sb2));
    }

    public static final void readExtra(BufferedSource bufferedSource, int i, Function2<? super Integer, ? super Long, Unit> function2) throws IOException {
        long j = i;
        while (j != 0) {
            if (j >= 4) {
                int shortLe = bufferedSource.readShortLe() & 65535;
                long shortLe2 = bufferedSource.readShortLe() & EnvExperiment.INTERVAL_MASK;
                long j2 = j - 4;
                if (j2 >= shortLe2) {
                    bufferedSource.require(shortLe2);
                    long size = bufferedSource.getBuffer().size();
                    function2.invoke(Integer.valueOf(shortLe), Long.valueOf(shortLe2));
                    long size2 = (bufferedSource.getBuffer().size() + shortLe2) - size;
                    if (size2 >= 0) {
                        if (size2 > 0) {
                            bufferedSource.getBuffer().skip(size2);
                        }
                        j = j2 - shortLe2;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("unsupported zip: too many bytes processed for ");
                        sb.append(shortLe);
                        throw new IOException(StringBuilderCache.release(sb));
                    }
                } else {
                    throw new IOException("bad zip: truncated value in extra field");
                }
            } else {
                throw new IOException("bad zip: truncated header in extra field");
            }
        }
    }

    public static final ZipFileSystem openZip(Path zipPath, FileSystem fileSystem, Function1<? super ZipEntry, Boolean> predicate) throws Throwable {
        Intrinsics.checkNotNullParameter(zipPath, "zipPath");
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        FileHandle fileHandleOpenReadOnly = fileSystem.openReadOnly(zipPath);
        try {
            long size = fileHandleOpenReadOnly.size() - 22;
            if (size >= 0) {
                long jMax = Math.max(size - 65536, 0L);
                do {
                    BufferedSource bufferedSourceBuffer = Okio.buffer(fileHandleOpenReadOnly.source(size));
                    try {
                        if (bufferedSourceBuffer.readIntLe() == 101010256) {
                            EocdRecord eocdRecord = readEocdRecord(bufferedSourceBuffer);
                            String utf8 = bufferedSourceBuffer.readUtf8(eocdRecord.getCommentByteCount());
                            bufferedSourceBuffer.close();
                            long j = size - 20;
                            if (j > 0) {
                                BufferedSource bufferedSourceBuffer2 = Okio.buffer(fileHandleOpenReadOnly.source(j));
                                try {
                                    if (bufferedSourceBuffer2.readIntLe() == 117853008) {
                                        int intLe = bufferedSourceBuffer2.readIntLe();
                                        long longLe = bufferedSourceBuffer2.readLongLe();
                                        if (bufferedSourceBuffer2.readIntLe() == 1 && intLe == 0) {
                                            BufferedSource bufferedSourceBuffer3 = Okio.buffer(fileHandleOpenReadOnly.source(longLe));
                                            try {
                                                int intLe2 = bufferedSourceBuffer3.readIntLe();
                                                if (intLe2 == 101075792) {
                                                    eocdRecord = readZip64EocdRecord(bufferedSourceBuffer3, eocdRecord);
                                                    try {
                                                        bufferedSourceBuffer3.close();
                                                    } catch (Throwable th) {
                                                        throw th;
                                                    }
                                                } else {
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append("bad zip: expected ");
                                                    sb.append(getHex(101075792));
                                                    sb.append(" but was ");
                                                    sb.append(getHex(intLe2));
                                                    throw new IOException(StringBuilderCache.release(sb));
                                                }
                                            } catch (Throwable th2) {
                                                if (bufferedSourceBuffer3 != null) {
                                                    try {
                                                        bufferedSourceBuffer3.close();
                                                        throw th2;
                                                    } catch (Throwable th3) {
                                                        try {
                                                            ExceptionsKt__ExceptionsKt.addSuppressed(th2, th3);
                                                            throw th2;
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            try {
                                                                bufferedSourceBuffer2.close();
                                                                throw th;
                                                            } catch (Throwable th5) {
                                                                ExceptionsKt__ExceptionsKt.addSuppressed(th, th5);
                                                                throw th;
                                                            }
                                                        }
                                                    }
                                                }
                                                throw th2;
                                            }
                                        } else {
                                            throw new IOException("unsupported zip: spanned");
                                        }
                                    }
                                    try {
                                        bufferedSourceBuffer2.close();
                                    } catch (Throwable th6) {
                                        throw th6;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    if (bufferedSourceBuffer2 == null) {
                                        throw th;
                                    }
                                }
                            }
                            ArrayList arrayList = new ArrayList();
                            BufferedSource bufferedSourceBuffer4 = Okio.buffer(fileHandleOpenReadOnly.source(eocdRecord.getCentralDirectoryOffset()));
                            try {
                                long entryCount = eocdRecord.getEntryCount();
                                for (long j2 = 0; j2 < entryCount; j2++) {
                                    ZipEntry centralDirectoryZipEntry = readCentralDirectoryZipEntry(bufferedSourceBuffer4);
                                    if (centralDirectoryZipEntry.getOffset() < eocdRecord.getCentralDirectoryOffset()) {
                                        if (predicate.invoke(centralDirectoryZipEntry).booleanValue()) {
                                            arrayList.add(centralDirectoryZipEntry);
                                        }
                                    } else {
                                        throw new IOException("bad zip: local file header offset >= central directory offset");
                                    }
                                }
                                if (bufferedSourceBuffer4 != null) {
                                    try {
                                        bufferedSourceBuffer4.close();
                                    } catch (Throwable th8) {
                                        throw th8;
                                    }
                                }
                                ZipFileSystem zipFileSystem = new ZipFileSystem(zipPath, fileSystem, buildIndex(arrayList), utf8);
                                try {
                                    fileHandleOpenReadOnly.close();
                                } catch (Throwable unused) {
                                }
                                return zipFileSystem;
                            } catch (Throwable th9) {
                                if (bufferedSourceBuffer4 != null) {
                                    try {
                                        bufferedSourceBuffer4.close();
                                        throw th9;
                                    } catch (Throwable th10) {
                                        ExceptionsKt__ExceptionsKt.addSuppressed(th9, th10);
                                        throw th9;
                                    }
                                }
                                throw th9;
                            }
                        }
                        bufferedSourceBuffer.close();
                        size--;
                    } catch (Throwable th11) {
                        bufferedSourceBuffer.close();
                        throw th11;
                    }
                } while (size >= jMax);
                throw new IOException("not a zip: end of central directory signature not found");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("not a zip: size=");
            sb2.append(fileHandleOpenReadOnly.size());
            throw new IOException(StringBuilderCache.release(sb2));
        } catch (Throwable th12) {
            if (fileHandleOpenReadOnly != null) {
                try {
                    fileHandleOpenReadOnly.close();
                    throw th12;
                } catch (Throwable th13) {
                    ExceptionsKt__ExceptionsKt.addSuppressed(th12, th13);
                    throw th12;
                }
            }
            throw th12;
        }
    }

    public static /* synthetic */ ZipFileSystem openZip$default(Path path, FileSystem fileSystem, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = AFLambdaS410S0000000_50.get$arr$(101);
        }
        return openZip(path, fileSystem, function1);
    }
}
