package com.facebook.binaryresource;

import X.C1780540wKH;
import com.facebook.common.internal.Preconditions;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

/* loaded from: classes30.dex */
public class FileBinaryResource implements BinaryResource {
    public final File mFile;

    public File getFile() {
        return this.mFile;
    }

    public int hashCode() {
        return this.mFile.hashCode();
    }

    @Override // com.facebook.binaryresource.BinaryResource
    public InputStream openStream() {
        return new FileInputStream(this.mFile);
    }

    @Override // com.facebook.binaryresource.BinaryResource
    public long size() {
        return this.mFile.length();
    }

    @Override // com.facebook.binaryresource.BinaryResource
    public byte[] read() throws Throwable {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(this.mFile);
            try {
                byte[] bArrLIZ = C1780540wKH.LIZ(fileInputStream, fileInputStream.getChannel().size());
                fileInputStream.close();
                return bArrLIZ;
            } catch (Throwable th) {
                th = th;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
    }

    public FileBinaryResource(File file) {
        Preconditions.checkNotNull(file);
        this.mFile = file;
    }

    public static FileBinaryResource createOrNull(File file) {
        if (file != null) {
            return new FileBinaryResource(file);
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof FileBinaryResource)) {
            return this.mFile.equals(((FileBinaryResource) obj).mFile);
        }
        return false;
    }
}
