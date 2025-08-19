package org.eclipse.mat;

/* loaded from: classes49.dex */
public class SnapshotException extends Exception {
    public static final long serialVersionUID = 1;

    public SnapshotException() {
    }

    public SnapshotException(String str) {
        super(str);
    }

    public SnapshotException(Throwable th) {
        super(th);
    }

    public static final SnapshotException rethrow(Throwable th) throws Throwable {
        if (th instanceof RuntimeException) {
            if (th.getCause() instanceof SnapshotException) {
                return (SnapshotException) th.getCause();
            }
            throw th;
        }
        if (th instanceof SnapshotException) {
            return (SnapshotException) th;
        }
        return new SnapshotException(th);
    }

    public SnapshotException(String str, Throwable th) {
        super(str, th);
    }
}
