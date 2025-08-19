package okio;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.FileTime;
import kotlin.jvm.internal.Intrinsics;
import okio.Path;

/* loaded from: classes32.dex */
public class NioSystemFileSystem extends JvmSystemFileSystem {
    @Override // okio.JvmSystemFileSystem
    public String toString() {
        return "NioSystemFileSystem";
    }

    @Override // okio.JvmSystemFileSystem, okio.FileSystem
    public FileMetadata metadataOrNull(Path path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return metadataOrNull(path.toNioPath());
    }

    private final Long zeroToNull(FileTime fileTime) {
        Long lValueOf = Long.valueOf(fileTime.toMillis());
        if (lValueOf.longValue() == 0) {
            return null;
        }
        return lValueOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final FileMetadata metadataOrNull(java.nio.file.Path nioPath) throws IOException {
        java.nio.file.Path symbolicLink;
        Path path;
        Long lZeroToNull;
        Long lZeroToNull2;
        Intrinsics.checkNotNullParameter(nioPath, "nioPath");
        Long lZeroToNull3 = null;
        try {
            BasicFileAttributes attributes = Files.readAttributes(nioPath, (Class<BasicFileAttributes>) BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
            if (attributes.isSymbolicLink()) {
                symbolicLink = Files.readSymbolicLink(nioPath);
            } else {
                symbolicLink = null;
            }
            boolean zIsRegularFile = attributes.isRegularFile();
            boolean zIsDirectory = attributes.isDirectory();
            if (symbolicLink != null) {
                path = Path.Companion.get$default(Path.Companion, symbolicLink, false, 1, (Object) null);
            } else {
                path = null;
            }
            Long lValueOf = Long.valueOf(attributes.size());
            FileTime fileTimeCreationTime = attributes.creationTime();
            if (fileTimeCreationTime != null) {
                lZeroToNull = zeroToNull(fileTimeCreationTime);
            } else {
                lZeroToNull = null;
            }
            FileTime fileTimeLastModifiedTime = attributes.lastModifiedTime();
            if (fileTimeLastModifiedTime != null) {
                lZeroToNull2 = zeroToNull(fileTimeLastModifiedTime);
            } else {
                lZeroToNull2 = null;
            }
            FileTime fileTimeLastAccessTime = attributes.lastAccessTime();
            if (fileTimeLastAccessTime != null) {
                lZeroToNull3 = zeroToNull(fileTimeLastAccessTime);
            }
            return new FileMetadata(zIsRegularFile, zIsDirectory, path, lValueOf, lZeroToNull, lZeroToNull2, lZeroToNull3, null, 128, 0 == true ? 1 : 0);
        } catch (NoSuchFileException | FileSystemException unused) {
            return null;
        }
    }

    @Override // okio.JvmSystemFileSystem, okio.FileSystem
    public void createSymlink(Path source, Path target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        Files.createSymbolicLink(source.toNioPath(), target.toNioPath(), new FileAttribute[0]);
    }

    @Override // okio.JvmSystemFileSystem, okio.FileSystem
    public void atomicMove(Path source, Path target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        try {
            Files.move(source.toNioPath(), target.toNioPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (UnsupportedOperationException unused) {
            throw new IOException("atomic move not supported");
        } catch (NoSuchFileException e) {
            throw new FileNotFoundException(e.getMessage());
        }
    }
}
