package kotlin.io.path;

import java.nio.file.FileSystemException;
import java.nio.file.Path;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class IllegalFileNameException extends FileSystemException {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IllegalFileNameException(Path file) {
        this(file, null, null);
        Intrinsics.checkNotNullParameter(file, "file");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IllegalFileNameException(Path file, Path path, String str) {
        String string;
        Intrinsics.checkNotNullParameter(file, "file");
        String string2 = file.toString();
        if (path != null) {
            string = path.toString();
        } else {
            string = null;
        }
        super(string2, string, str);
    }
}
