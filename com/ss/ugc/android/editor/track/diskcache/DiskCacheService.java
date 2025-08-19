package com.ss.ugc.android.editor.track.diskcache;

import X.C0LW3;
import X.C0SMW;
import X.C568230MAg;
import X.C568260MAj;
import X.C568310MAo;
import X.InterfaceC568240MAh;
import X.InterfaceC568250MAi;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DiskCacheService {
    public static final DiskCacheService INSTANCE = new DiskCacheService();
    public static final InterfaceC568250MAi diskCache;

    static {
        C568260MAj c568260MAj;
        File file = new File(C0SMW.LIZIZ);
        synchronized (C568260MAj.class) {
            if (C568260MAj.LJFF == null) {
                C568260MAj.LJFF = new C568260MAj(file);
            }
            c568260MAj = C568260MAj.LJFF;
        }
        diskCache = c568260MAj;
    }

    public final void delete(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC568250MAi interfaceC568250MAi = diskCache;
        C568260MAj c568260MAj = (C568260MAj) interfaceC568250MAi;
        try {
            c568260MAj.LIZ().LJIILJJIL(c568260MAj.LIZ.LIZIZ(new C568310MAo(key)));
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.dis11.dis12", "del", "java/io/IOException", ProfileManager.VERSION);
        }
    }

    public final File get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC568250MAi interfaceC568250MAi = diskCache;
        C568260MAj c568260MAj = (C568260MAj) interfaceC568250MAi;
        try {
            C568230MAg c568230MAgLIZLLL = c568260MAj.LIZ().LIZLLL(c568260MAj.LIZ.LIZIZ(new C568310MAo(key)));
            if (c568230MAgLIZLLL != null) {
                return c568230MAgLIZLLL.LIZ[0];
            }
            return null;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.dis11.dis12", "g", "java/io/IOException", ProfileManager.VERSION);
            return null;
        }
    }

    public final void put(String key, final File file) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(file, "file");
        ((C568260MAj) diskCache).LIZIZ(new C568310MAo(key), new InterfaceC568240MAh(file) { // from class: X.0HPQ
            public final File LIZ;

            {
                Intrinsics.checkNotNullParameter(file, "source");
                this.LIZ = file;
            }

            @Override // X.InterfaceC568240MAh
            public final boolean LIZ(File file2) throws IOException {
                Intrinsics.checkNotNullParameter(file2, "file");
                File file3 = this.LIZ;
                if (file3.exists() && file3.isFile() && !file2.isDirectory()) {
                    if (file2.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                    }
                    try {
                        byte[] bArr = new byte[2048];
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file3));
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
                        while (true) {
                            int i = bufferedInputStream.read(bArr);
                            if (i == -1) {
                                bufferedInputStream.close();
                                bufferedOutputStream.flush();
                                bufferedOutputStream.close();
                                return true;
                            }
                            bufferedOutputStream.write(bArr, 0, i);
                        }
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.ut.IOUtils", "copfi", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                return false;
            }
        });
    }

    public final void put(String key, final C0LW3 writer) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(writer, "writer");
        ((C568260MAj) diskCache).LIZIZ(new C568310MAo(key), new InterfaceC568240MAh(writer) { // from class: X.0M5o
            public final C0LW3 LIZ;

            {
                Intrinsics.checkNotNullParameter(writer, "writer");
                this.LIZ = writer;
            }

            @Override // X.InterfaceC568240MAh
            public final boolean LIZ(File file) {
                Intrinsics.checkNotNullParameter(file, "file");
                return this.LIZ.LIZ(file);
            }
        });
    }

    public final void put(String key, final byte[] data) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        ((C568260MAj) diskCache).LIZIZ(new C568310MAo(key), new InterfaceC568240MAh(data) { // from class: X.0M5n
            public final byte[] LIZ;

            {
                Intrinsics.checkNotNullParameter(data, "data");
                this.LIZ = data;
            }

            @Override // X.InterfaceC568240MAh
            public final boolean LIZ(File file) {
                Intrinsics.checkNotNullParameter(file, "file");
                List<String> list = C568520MBj.LIZ;
                return C568520MBj.LIZJ(file, this.LIZ);
            }
        });
    }
}
