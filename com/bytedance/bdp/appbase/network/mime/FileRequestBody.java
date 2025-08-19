package com.bytedance.bdp.appbase.network.mime;

import com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class FileRequestBody extends BdpRequestBody {
    public final File LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody
    public final String md5() {
        return null;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody
    public final String contentType() {
        return this.LIZJ;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody
    public final String fileName() {
        return this.LIZ.getName();
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody
    public final long length() {
        return this.LIZ.length();
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody
    public final void writeTo(OutputStream output) throws IOException {
        Intrinsics.checkNotNullParameter(output, "output");
        byte[] bArr = new byte[this.LIZIZ];
        FileInputStream fileInputStream = new FileInputStream(this.LIZ);
        while (true) {
            try {
                int i = fileInputStream.read(bArr);
                if (i != -1) {
                    output.write(bArr, 0, i);
                } else {
                    return;
                }
            } finally {
                fileInputStream.close();
            }
        }
    }

    public FileRequestBody(String mineType, File file) {
        Intrinsics.checkNotNullParameter(mineType, "mineType");
        Intrinsics.checkNotNullParameter(file, "file");
        this.LIZ = file;
        this.LIZIZ = 4096;
        this.LIZJ = mineType.length() == 0 ? "application/octet-stream" : mineType;
    }
}
