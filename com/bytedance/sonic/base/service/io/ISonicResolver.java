package com.bytedance.sonic.base.service.io;

import java.io.File;
import java.io.IOException;

/* loaded from: classes4.dex */
public interface ISonicResolver {
    void reject(IOException iOException);

    void resolve(File file);

    void resolve(byte[] bArr, int i, int i2);
}
