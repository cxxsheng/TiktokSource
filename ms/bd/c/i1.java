package ms.bd.c;

import O.O;
import android.content.Context;
import android.util.Log;
import com.GlobalProxyLancet;
import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.Locale;
import ms.bd.c.g1;

/* loaded from: classes41.dex */
public final class i1 {
    public final HashSet a = new HashSet();
    public final g1.b b;
    public final g1.a c;

    public i1(g1.b bVar, d dVar) {
        this.b = bVar;
        this.c = dVar;
    }

    public final void a(Context context, String str) throws IOException {
        if (context != null) {
            if (str != null && str.length() != 0) {
                String.format(Locale.US, "Beginning load of %s...", str);
                a(context, str, null);
                return;
            }
            throw new IllegalArgumentException("Given library is either null or empty");
        }
        throw new IllegalArgumentException("Given context is null");
    }

    private void a(Context context, String str, String str2) throws IOException {
        String strMapLibraryName;
        boolean z;
        File file;
        String strMapLibraryName2;
        File file2;
        String strMapLibraryName3;
        String strMapLibraryName4;
        if (this.a.contains(str)) {
            String.format(Locale.US, "%s already loaded previously!", str);
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
            this.a.add(str);
            String.format(Locale.US, "%s (%s) was loaded normally!", str, str2);
        } catch (UnsatisfiedLinkError e) {
            Object[] objArr = {Log.getStackTraceString(e)};
            Locale locale = Locale.US;
            String.format(locale, "Loading the library normally failed: %s", objArr);
            String.format(locale, "%s (%s) was not loaded normally, re-linking...", str, str2);
            if (str.startsWith("lib") && str.endsWith(".so")) {
                strMapLibraryName = str;
            } else {
                strMapLibraryName = System.mapLibraryName(str);
            }
            if (str2 != null && str2.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                file = new File(context.getDir("lib", 0), strMapLibraryName);
            } else {
                File dir = context.getDir("lib", 0);
                new StringBuilder();
                file = new File(dir, O.C(strMapLibraryName, ".", str2));
            }
            if (!file.exists()) {
                File dir2 = context.getDir("lib", 0);
                if (str.startsWith("lib") && str.endsWith(".so")) {
                    strMapLibraryName2 = str;
                } else {
                    strMapLibraryName2 = System.mapLibraryName(str);
                }
                if (str2 != null && str2.length() != 0) {
                    File dir3 = context.getDir("lib", 0);
                    new StringBuilder();
                    file2 = new File(dir3, O.C(strMapLibraryName2, ".", str2));
                } else {
                    file2 = new File(context.getDir("lib", 0), strMapLibraryName2);
                }
                if (str.startsWith("lib") && str.endsWith(".so")) {
                    strMapLibraryName3 = str;
                } else {
                    strMapLibraryName3 = System.mapLibraryName(str);
                }
                File[] fileArrListFiles = dir2.listFiles(new h1(strMapLibraryName3));
                if (fileArrListFiles != null) {
                    for (File file3 : fileArrListFiles) {
                        if (!file3.getAbsolutePath().equals(file2.getAbsolutePath())) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
                        }
                    }
                }
                g1.a aVar = this.c;
                String[] strArrA = ((x1) this.b).a();
                if (str.startsWith("lib") && str.endsWith(".so")) {
                    strMapLibraryName4 = str;
                } else {
                    strMapLibraryName4 = System.mapLibraryName(str);
                }
                ((d) aVar).a(context, strArrA, strMapLibraryName4, file, this);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(file.getAbsolutePath());
            this.a.add(str);
            String.format(Locale.US, "%s (%s) was re-linked!", str, str2);
        }
    }
}
