package ms.bd.c;

import java.io.File;
import java.io.FilenameFilter;

/* loaded from: classes41.dex */
public final class h1 implements FilenameFilter {
    public final /* synthetic */ String a;

    public h1(String str) {
        this.a = str;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return str.startsWith(this.a);
    }
}
