package okio;

import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes47.dex */
public abstract class ForwardingFileSystem extends FileSystem {
    public final FileSystem delegate;

    public Path onPathParameter(Path path, String functionName, String parameterName) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        Intrinsics.checkNotNullParameter(parameterName, "parameterName");
        return path;
    }

    public Path onPathResult(Path path, String functionName) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        return path;
    }

    public final FileSystem delegate() {
        return this.delegate;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Reflection.getOrCreateKotlinClass(getClass()).getSimpleName());
        sb.append('(');
        sb.append(this.delegate);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public ForwardingFileSystem(FileSystem delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // okio.FileSystem
    public Path canonicalize(Path path) {
        Intrinsics.checkNotNullParameter(path, "path");
        onPathParameter(path, "canonicalize", AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
        Path pathCanonicalize = this.delegate.canonicalize(path);
        onPathResult(pathCanonicalize, "canonicalize");
        return pathCanonicalize;
    }

    @Override // okio.FileSystem
    public FileHandle openReadOnly(Path file) {
        Intrinsics.checkNotNullParameter(file, "file");
        onPathParameter(file, "openReadOnly", "file");
        return this.delegate.openReadOnly(file);
    }

    @Override // okio.FileSystem
    public Source source(Path file) {
        Intrinsics.checkNotNullParameter(file, "file");
        onPathParameter(file, "source", "file");
        return this.delegate.source(file);
    }

    @Override // okio.FileSystem
    public List<Path> list(Path dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        onPathParameter(dir, "list", "dir");
        List<Path> list = this.delegate.list(dir);
        ArrayList arrayList = new ArrayList();
        for (Path path : list) {
            onPathResult(path, "list");
            arrayList.add(path);
        }
        CollectionsKt__MutableCollectionsJVMKt.sort(arrayList);
        return arrayList;
    }

    @Override // okio.FileSystem
    public List<Path> listOrNull(Path dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        onPathParameter(dir, "listOrNull", "dir");
        List<Path> listListOrNull = this.delegate.listOrNull(dir);
        if (listListOrNull == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Path path : listListOrNull) {
            onPathResult(path, "listOrNull");
            arrayList.add(path);
        }
        CollectionsKt__MutableCollectionsJVMKt.sort(arrayList);
        return arrayList;
    }

    @Override // okio.FileSystem
    public FileMetadata metadataOrNull(Path path) {
        Intrinsics.checkNotNullParameter(path, "path");
        onPathParameter(path, "metadataOrNull", AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
        FileMetadata fileMetadataMetadataOrNull = this.delegate.metadataOrNull(path);
        if (fileMetadataMetadataOrNull == null) {
            return null;
        }
        if (fileMetadataMetadataOrNull.getSymlinkTarget() == null) {
            return fileMetadataMetadataOrNull;
        }
        Path symlinkTarget = fileMetadataMetadataOrNull.getSymlinkTarget();
        onPathResult(symlinkTarget, "metadataOrNull");
        return FileMetadata.copy$default(fileMetadataMetadataOrNull, false, false, symlinkTarget, null, null, null, null, null, 251, null);
    }

    @Override // okio.FileSystem
    public void createDirectory(Path dir, boolean z) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        onPathParameter(dir, "createDirectory", "dir");
        this.delegate.createDirectory(dir, z);
    }

    @Override // okio.FileSystem
    public void delete(Path path, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        onPathParameter(path, "delete", AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
        this.delegate.delete(path, z);
    }

    @Override // okio.FileSystem
    public Sink appendingSink(Path file, boolean z) {
        Intrinsics.checkNotNullParameter(file, "file");
        onPathParameter(file, "appendingSink", "file");
        return this.delegate.appendingSink(file, z);
    }

    @Override // okio.FileSystem
    public void atomicMove(Path source, Path target) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        onPathParameter(source, "atomicMove", "source");
        onPathParameter(target, "atomicMove", "target");
        this.delegate.atomicMove(source, target);
    }

    @Override // okio.FileSystem
    public void createSymlink(Path source, Path target) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        onPathParameter(source, "createSymlink", "source");
        onPathParameter(target, "createSymlink", "target");
        this.delegate.createSymlink(source, target);
    }

    @Override // okio.FileSystem
    public Sequence<Path> listRecursively(Path dir, boolean z) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        onPathParameter(dir, "listRecursively", "dir");
        return SequencesKt___SequencesKt.map(this.delegate.listRecursively(dir, z), new ALambdaS934S0100000_50(this, 278));
    }

    @Override // okio.FileSystem
    public Sink sink(Path file, boolean z) {
        Intrinsics.checkNotNullParameter(file, "file");
        onPathParameter(file, "sink", "file");
        return this.delegate.sink(file, z);
    }

    @Override // okio.FileSystem
    public FileHandle openReadWrite(Path file, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(file, "file");
        onPathParameter(file, "openReadWrite", "file");
        return this.delegate.openReadWrite(file, z, z2);
    }
}
