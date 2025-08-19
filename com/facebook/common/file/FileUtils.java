package com.facebook.common.file;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.internal.Preconditions;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* loaded from: classes32.dex */
public final class FileUtils {

    public static class CreateDirectoryException extends IOException {
        public CreateDirectoryException(String str) {
            super(str);
        }

        public CreateDirectoryException(String str, Throwable th) {
            super(str);
            initCause(th);
        }
    }

    public static class FileDeleteException extends IOException {
        public FileDeleteException(String str) {
            super(str);
        }
    }

    public static class ParentDirNotFoundException extends FileNotFoundException {
        public ParentDirNotFoundException(String str) {
            super(str);
        }
    }

    public static class RenameException extends IOException {
        public RenameException(String str) {
            super(str);
        }

        public RenameException(String str, Throwable th) {
            super(str);
            initCause(th);
        }
    }

    public static void LIZ(File file) throws CreateDirectoryException {
        if (file.exists()) {
            if (file.isDirectory()) {
                return;
            }
            if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
                throw new CreateDirectoryException(file.getAbsolutePath(), new FileDeleteException(file.getAbsolutePath()));
            }
        }
        if (!file.mkdirs() && !file.isDirectory()) {
            throw new CreateDirectoryException(file.getAbsolutePath());
        }
    }

    public static void LIZIZ(File file, File file2) {
        Throwable fileDeleteException;
        Preconditions.checkNotNull(file);
        Preconditions.checkNotNull(file2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
        if (file.renameTo(file2)) {
            return;
        }
        if (!file2.exists()) {
            if (file.getParentFile().exists()) {
                if (!file.exists()) {
                    fileDeleteException = new FileNotFoundException(file.getAbsolutePath());
                } else {
                    fileDeleteException = null;
                }
            } else {
                fileDeleteException = new ParentDirNotFoundException(file.getAbsolutePath());
            }
        } else {
            fileDeleteException = new FileDeleteException(file2.getAbsolutePath());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unknown error renaming ");
        sb.append(file.getAbsolutePath());
        sb.append(" to ");
        sb.append(file2.getAbsolutePath());
        throw new RenameException(StringBuilderCache.release(sb), fileDeleteException);
    }
}
