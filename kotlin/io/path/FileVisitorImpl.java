package kotlin.io.path;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class FileVisitorImpl extends SimpleFileVisitor<Path> {
    public final Function2<Path, IOException, FileVisitResult> onPostVisitDirectory;
    public final Function2<Path, BasicFileAttributes, FileVisitResult> onPreVisitDirectory;
    public final Function2<Path, BasicFileAttributes, FileVisitResult> onVisitFile;
    public final Function2<Path, IOException, FileVisitResult> onVisitFileFailed;

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public FileVisitResult postVisitDirectory(Path dir, IOException iOException) throws IOException {
        FileVisitResult fileVisitResultInvoke;
        Intrinsics.checkNotNullParameter(dir, "dir");
        Function2<Path, IOException, FileVisitResult> function2 = this.onPostVisitDirectory;
        if (function2 == null || (fileVisitResultInvoke = function2.invoke(dir, iOException)) == null) {
            FileVisitResult fileVisitResultPostVisitDirectory = super.postVisitDirectory((FileVisitorImpl) dir, iOException);
            Intrinsics.checkNotNullExpressionValue(fileVisitResultPostVisitDirectory, "postVisitDirectory(...)");
            return fileVisitResultPostVisitDirectory;
        }
        return fileVisitResultInvoke;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException {
        FileVisitResult fileVisitResultInvoke;
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Function2<Path, BasicFileAttributes, FileVisitResult> function2 = this.onPreVisitDirectory;
        if (function2 == null || (fileVisitResultInvoke = function2.invoke(dir, attrs)) == null) {
            FileVisitResult fileVisitResultPreVisitDirectory = super.preVisitDirectory((FileVisitorImpl) dir, attrs);
            Intrinsics.checkNotNullExpressionValue(fileVisitResultPreVisitDirectory, "preVisitDirectory(...)");
            return fileVisitResultPreVisitDirectory;
        }
        return fileVisitResultInvoke;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
        FileVisitResult fileVisitResultInvoke;
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Function2<Path, BasicFileAttributes, FileVisitResult> function2 = this.onVisitFile;
        if (function2 == null || (fileVisitResultInvoke = function2.invoke(file, attrs)) == null) {
            FileVisitResult fileVisitResultVisitFile = super.visitFile((FileVisitorImpl) file, attrs);
            Intrinsics.checkNotNullExpressionValue(fileVisitResultVisitFile, "visitFile(...)");
            return fileVisitResultVisitFile;
        }
        return fileVisitResultInvoke;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public FileVisitResult visitFileFailed(Path file, IOException exc) throws IOException {
        FileVisitResult fileVisitResultInvoke;
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(exc, "exc");
        Function2<Path, IOException, FileVisitResult> function2 = this.onVisitFileFailed;
        if (function2 == null || (fileVisitResultInvoke = function2.invoke(file, exc)) == null) {
            FileVisitResult fileVisitResultVisitFileFailed = super.visitFileFailed((FileVisitorImpl) file, exc);
            Intrinsics.checkNotNullExpressionValue(fileVisitResultVisitFileFailed, "visitFileFailed(...)");
            return fileVisitResultVisitFileFailed;
        }
        return fileVisitResultInvoke;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FileVisitorImpl(Function2<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> function2, Function2<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> function22, Function2<? super Path, ? super IOException, ? extends FileVisitResult> function23, Function2<? super Path, ? super IOException, ? extends FileVisitResult> function24) {
        this.onPreVisitDirectory = function2;
        this.onVisitFile = function22;
        this.onVisitFileFailed = function23;
        this.onPostVisitDirectory = function24;
    }
}
