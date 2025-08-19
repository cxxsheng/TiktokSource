package ms.bd.c;

import android.content.Context;
import android.system.ErrnoException;
import android.system.Os;
import java.io.IOException;

/* loaded from: classes41.dex */
public final class g1 {

    public interface a {
    }

    public interface b {
    }

    public static void a(Context context, String str) throws IOException, ErrnoException {
        try {
            Os.setenv("28d7fdd567361198183fa7b8e", "a7", true);
        } catch (Exception unused) {
        }
        new i1(new x1(), new d()).a(context, str);
    }
}
