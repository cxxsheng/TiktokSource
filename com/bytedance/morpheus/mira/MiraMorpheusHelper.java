package com.bytedance.morpheus.mira;

import X.C2320111Fl0;
import X.C459470HtG;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.MiraPluginEventListener;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.plugin.Plugin;
import java.util.HashMap;

/* loaded from: classes47.dex */
public final class MiraMorpheusHelper {
    public static boolean LIZ;

    public enum DownloadType {
        QUEUE,
        CONCURRENCE
    }

    public static void LIZIZ() {
        final C459470HtG c459470HtGLIZ = C459470HtG.LIZ();
        synchronized (c459470HtGLIZ) {
            if (c459470HtGLIZ.LIZIZ) {
                return;
            }
            Mira.registerPluginEventListener(new MiraPluginEventListener() { // from class: X.0HtE
                @Override // com.bytedance.mira.MiraPluginEventListener
                public final void onPluginLoaded(String str) {
                }

                @Override // com.bytedance.mira.MiraPluginEventListener
                public final void onPluginInstallResult(String str, boolean z) {
                    C2320001Fkp c2320001Fkp;
                    Plugin pluginLIZJ = C458010Hqu.LIZIZ().LIZJ(str);
                    int i = 0;
                    if (z) {
                        if (pluginLIZJ != null) {
                            i = pluginLIZJ.c;
                        }
                        c2320001Fkp = new C2320001Fkp(str, i, 5);
                    } else {
                        if (pluginLIZJ != null) {
                            i = pluginLIZJ.c;
                        }
                        c2320001Fkp = new C2320001Fkp(str, i, 6);
                        c2320001Fkp.LJI = -100;
                        Exception exc = (Exception) ((HashMap) c459470HtGLIZ.LIZJ).get(str);
                        if (exc != null) {
                            c2320001Fkp.LJIIIIZZ = exc;
                            ((HashMap) c459470HtGLIZ.LIZJ).remove(str);
                        }
                    }
                    C2320021Fkr.LIZ().LIZJ(c2320001Fkp);
                    C2320021Fkr.LIZ().LIZIZ(c2320001Fkp);
                }
            });
            c459470HtGLIZ.LIZIZ = true;
        }
    }

    public static void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadAndInstallImmediately ");
        sb.append(str);
        MiraLogger.LIZ("mira/morpheus", StringBuilderCache.release(sb));
        C2320111Fl0.LJ().LIZIZ(1, str);
    }
}
