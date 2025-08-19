package kotlin.io.path;

import java.nio.file.FileSystemException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ExceptionsCollector {
    public final List<Exception> collectedExceptions;
    public final int limit;
    public Path path;
    public int totalExceptions;

    public ExceptionsCollector() {
        this(0, 1, null);
    }

    public final List<Exception> getCollectedExceptions() {
        return this.collectedExceptions;
    }

    public final Path getPath() {
        return this.path;
    }

    public final int getTotalExceptions() {
        return this.totalExceptions;
    }

    public final void setPath(Path path) {
        this.path = path;
    }

    public ExceptionsCollector(int i) {
        this.limit = i;
        this.collectedExceptions = new ArrayList();
    }

    public final void enterEntry(Path name) {
        Path pathResolve;
        Intrinsics.checkNotNullParameter(name, "name");
        Path path = this.path;
        if (path != null) {
            pathResolve = path.resolve(name);
        } else {
            pathResolve = null;
        }
        this.path = pathResolve;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, java.lang.Throwable] */
    public final void collect(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.totalExceptions++;
        if (this.collectedExceptions.size() < this.limit) {
            Exception exc = exception;
            if (this.path != null) {
                ?? InitCause = new FileSystemException(String.valueOf(this.path)).initCause(exception);
                Intrinsics.checkNotNull(InitCause, "null cannot be cast to non-null type java.nio.file.FileSystemException");
                exc = InitCause;
            }
            this.collectedExceptions.add(exc);
        }
    }

    public final void exitEntry(Path name) {
        Path fileName;
        Intrinsics.checkNotNullParameter(name, "name");
        Path path = this.path;
        Path parent = null;
        if (path != null) {
            fileName = path.getFileName();
        } else {
            fileName = null;
        }
        if (Intrinsics.areEqual(name, fileName)) {
            Path path2 = this.path;
            if (path2 != null) {
                parent = path2.getParent();
            }
            this.path = parent;
            return;
        }
        "Failed requirement.".toString();
        throw new IllegalArgumentException("Failed requirement.");
    }

    public /* synthetic */ ExceptionsCollector(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 64 : i);
    }
}
