package okio;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Path;

/* loaded from: classes47.dex */
public class JvmSystemFileSystem extends FileSystem {
    public String toString() {
        return "JvmSystemFileSystem";
    }

    @Override // okio.FileSystem
    public List<Path> list(Path dir) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        List<Path> list = list(dir, true);
        Intrinsics.checkNotNull(list);
        return list;
    }

    @Override // okio.FileSystem
    public List<Path> listOrNull(Path dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        return list(dir, false);
    }

    @Override // okio.FileSystem
    public Source source(Path file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return Okio.source(file.toFile());
    }

    private final void requireCreate(Path path) throws IOException {
        if (!exists(path)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(path);
        sb.append(" already exists.");
        throw new IOException(StringBuilderCache.release(sb));
    }

    private final void requireExist(Path path) throws IOException {
        if (exists(path)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(path);
        sb.append(" doesn't exist.");
        throw new IOException(StringBuilderCache.release(sb));
    }

    @Override // okio.FileSystem
    public FileHandle openReadOnly(Path file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return new JvmFileHandle(false, new RandomAccessFile(file.toFile(), "r"));
    }

    @Override // okio.FileSystem
    public Path canonicalize(Path path) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        File canonicalFile = path.toFile().getCanonicalFile();
        if (canonicalFile.exists()) {
            Path.Companion companion = Path.Companion;
            Intrinsics.checkNotNull(canonicalFile);
            return Path.Companion.get$default(companion, canonicalFile, false, 1, (Object) null);
        }
        throw new FileNotFoundException("no such file");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // okio.FileSystem
    public FileMetadata metadataOrNull(Path path) {
        Intrinsics.checkNotNullParameter(path, "path");
        File file = path.toFile();
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        long jLastModified = file.lastModified();
        long length = file.length();
        if (!zIsFile && !zIsDirectory && jLastModified == 0 && length == 0 && !file.exists()) {
            return null;
        }
        return new FileMetadata(zIsFile, zIsDirectory, null, Long.valueOf(length), 0 == true ? 1 : 0, Long.valueOf(jLastModified), 0 == true ? 1 : 0, 0 == true ? 1 : 0, 128, 0 == true ? 1 : 0);
    }

    @Override // okio.FileSystem
    public Sink appendingSink(Path file, boolean z) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (z) {
            requireExist(file);
        }
        return Okio.sink(file.toFile(), true);
    }

    @Override // okio.FileSystem
    public void createSymlink(Path source, Path target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        throw new IOException("unsupported");
    }

    @Override // okio.FileSystem
    public Sink sink(Path file, boolean z) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (z) {
            requireCreate(file);
        }
        return Okio__JvmOkioKt.sink$default(file.toFile(), false, 1, null);
    }

    @Override // okio.FileSystem
    public void atomicMove(Path source, Path target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        if (source.toFile().renameTo(target.toFile())) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failed to move ");
        sb.append(source);
        sb.append(" to ");
        sb.append(target);
        throw new IOException(StringBuilderCache.release(sb));
    }

    private final List<Path> list(Path path, boolean z) throws IOException {
        File file = path.toFile();
        String[] list = file.list();
        if (list == null) {
            if (z) {
                if (!file.exists()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("no such file: ");
                    sb.append(path);
                    throw new FileNotFoundException(StringBuilderCache.release(sb));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("failed to list ");
                sb2.append(path);
                throw new IOException(StringBuilderCache.release(sb2));
            }
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            Intrinsics.checkNotNull(str);
            arrayList.add(path.resolve(str));
        }
        CollectionsKt__MutableCollectionsJVMKt.sort(arrayList);
        return arrayList;
    }

    @Override // okio.FileSystem
    public void createDirectory(Path dir, boolean z) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        if (!dir.toFile().mkdir()) {
            FileMetadata fileMetadataMetadataOrNull = metadataOrNull(dir);
            if (fileMetadataMetadataOrNull != null && fileMetadataMetadataOrNull.isDirectory()) {
                if (!z) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(dir);
                sb.append(" already exists.");
                throw new IOException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("failed to create directory: ");
            sb2.append(dir);
            throw new IOException(StringBuilderCache.release(sb2));
        }
    }

    @Override // okio.FileSystem
    public void delete(Path path, boolean z) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        if (!Thread.interrupted()) {
            File file = path.toFile();
            if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
                if (!file.exists()) {
                    if (z) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("no such file: ");
                        sb.append(path);
                        throw new FileNotFoundException(StringBuilderCache.release(sb));
                    }
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("failed to delete ");
                sb2.append(path);
                throw new IOException(StringBuilderCache.release(sb2));
            }
            return;
        }
        throw new InterruptedIOException("interrupted");
    }

    @Override // okio.FileSystem
    public FileHandle openReadWrite(Path file, boolean z, boolean z2) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (z) {
            if (!z2) {
                requireCreate(file);
            } else {
                "Cannot require mustCreate and mustExist at the same time.".toString();
                throw new IllegalArgumentException("Cannot require mustCreate and mustExist at the same time.");
            }
        }
        if (z2) {
            requireExist(file);
        }
        return new JvmFileHandle(true, new RandomAccessFile(file.toFile(), "rw"));
    }
}
