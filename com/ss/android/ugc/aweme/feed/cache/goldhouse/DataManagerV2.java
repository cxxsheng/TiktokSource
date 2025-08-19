package com.ss.android.ugc.aweme.feed.cache.goldhouse;

import X.C13S7;
import X.C13U1;
import X.C13WO;
import X.C13WP;
import X.C13WR;
import X.C13WS;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class DataManagerV2 {
    public static final String LIZ;
    public static final Lazy LIZIZ;

    public static final class AwemeFetcher {
        public static final Lazy LIZ;
        public static final Lazy LIZIZ;

        static {
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
            LIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS325S0000000_27.get$arr$(833));
            LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS325S0000000_27.get$arr$(832));
        }

        /* JADX WARN: Removed duplicated region for block: B:113:0x0230  */
        /* JADX WARN: Removed duplicated region for block: B:135:0x02fa  */
        /* JADX WARN: Removed duplicated region for block: B:137:0x031e  */
        /* JADX WARN: Removed duplicated region for block: B:139:0x0322  */
        /* JADX WARN: Removed duplicated region for block: B:143:0x032d  */
        /* JADX WARN: Removed duplicated region for block: B:146:0x0336  */
        /* JADX WARN: Removed duplicated region for block: B:173:0x0399  */
        /* JADX WARN: Removed duplicated region for block: B:179:0x03a7  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x0147  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x014a  */
        /* JADX WARN: Removed duplicated region for block: B:96:0x01c2  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.util.List LIZ(int r34, java.util.List r35) {
            /*
                Method dump skipped, instructions count: 1029
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cache.goldhouse.DataManagerV2.AwemeFetcher.LIZ(int, java.util.List):java.util.List");
        }
    }

    static {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext());
        Intrinsics.checkNotNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir);
        String absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.getAbsolutePath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(absolutePath);
        sb.append("/gold_house_cache_v2");
        LIZ = StringBuilderCache.release(sb);
        LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS338S0000000_40.get$arr$(345));
    }

    public static List LIZJ() {
        List<File> arrayList;
        String dir = LIZ;
        Intrinsics.checkNotNullParameter(dir, "dir");
        File fileLIZIZ = C13WS.LIZIZ(dir);
        if (fileLIZIZ.exists()) {
            File[] fileArrListFiles = fileLIZIZ.listFiles();
            Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "listFiles(...)");
            arrayList = ArraysKt___ArraysKt.toList(fileArrListFiles);
        } else {
            arrayList = new ArrayList();
        }
        ArrayList arrayList2 = new ArrayList();
        for (File file : arrayList) {
            if (file != null && file.exists()) {
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                String name2 = file.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                String string = ((Keva) LIZIZ.getValue()).getString(name2, "");
                Intrinsics.checkNotNull(string);
                arrayList2.add(new C13WP(name, string));
            }
        }
        return arrayList2;
    }

    public static void LIZIZ(List awemeWrapperList) {
        Intrinsics.checkNotNullParameter(awemeWrapperList, "awemeWrapperList");
        Iterator it = awemeWrapperList.iterator();
        while (it.hasNext()) {
            C13WP c13wp = (C13WP) it.next();
            String dir = LIZ;
            String name = c13wp.LIZIZ;
            Intrinsics.checkNotNullParameter(dir, "dir");
            Intrinsics.checkNotNullParameter(name, "name");
            File file = new File(C13WS.LIZIZ(dir), name);
            if (file.exists() && c13wp.LIZ == null) {
                Aweme awemeLIZIZ = C13WR.LIZIZ(file);
                c13wp.LIZ = awemeLIZIZ;
                if (awemeLIZIZ == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fillAweme fail,aid:");
                    sb.append(c13wp.LIZIZ);
                    C13WO.LIZ(StringBuilderCache.release(sb));
                }
            }
        }
    }

    public static void LIZ(List awemeWrapperList) {
        Intrinsics.checkNotNullParameter(awemeWrapperList, "awemeWrapperList");
        Iterator it = awemeWrapperList.iterator();
        while (it.hasNext()) {
            C13WP c13wp = (C13WP) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cleanAweme,aid:");
            sb.append(c13wp.LIZIZ);
            C13WO.LIZ(StringBuilderCache.release(sb));
            String dir = LIZ;
            String name = c13wp.LIZIZ;
            Intrinsics.checkNotNullParameter(dir, "dir");
            Intrinsics.checkNotNullParameter(name, "name");
            File file = new File(C13WS.LIZIZ(dir), name);
            if (file.exists()) {
                if (c13wp.LIZ == null) {
                    c13wp.LIZ = C13WR.LIZIZ(file);
                }
                if (c13wp.LIZ == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("cleanAweme not found aweme file,aid:");
                    sb2.append(c13wp.LIZIZ);
                    C13WO.LIZ(StringBuilderCache.release(sb2));
                }
            }
            SimVideoUrlModel simVideoUrlModelLIZJ = C13S7.LIZJ(null, c13wp.LIZ);
            if (simVideoUrlModelLIZJ != null) {
                C13U1.LIZ().LJIJJ(simVideoUrlModelLIZJ);
            }
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            ((Keva) LIZIZ.getValue()).erase(c13wp.LIZIZ);
        }
        awemeWrapperList.clear();
    }
}
