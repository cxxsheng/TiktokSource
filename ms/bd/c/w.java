package ms.bd.c;

import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class w {
    public static void a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
