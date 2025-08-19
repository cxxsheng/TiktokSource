package com.bytedance.geckox;

import O.O;
import X.C1560500qbN;
import com.bytedance.gkfs.storage.GkFSChunkStorage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class GkFSUtils {
    public static final List<Function0<Unit>> LIZ = new ArrayList();

    public static boolean LIZJ() {
        AppSettingsManager appSettingsManagerInst = AppSettingsManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(appSettingsManagerInst, "AppSettingsManager.inst()");
        return appSettingsManagerInst.getGkFSEnable();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(kotlin.jvm.functions.Function0 r4) {
        /*
            boolean r0 = LIZJ()
            if (r0 != 0) goto L7
            return
        L7:
            java.util.concurrent.atomic.AtomicBoolean r0 = com.bytedance.gkfs.GeckoFileSystem.LIZJ
            boolean r0 = r0.get()
            if (r0 != 0) goto L10
            return
        L10:
            java.lang.String r1 = "gkfs_clean"
            r0 = 1
            com.bytedance.keva.Keva r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(r1, r0)
            java.lang.String r0 = "Keva.getRepo(\"gkfs_clean…tants.MODE_MULTI_PROCESS)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r0)
            monitor-enter(r2)
            java.lang.String r1 = "is_cleaned_3470"
            java.lang.String r0 = "0"
            java.lang.String r3 = r2.getStringJustDisk(r1, r0)     // Catch: java.lang.Throwable -> L75
            if (r3 == 0) goto L57
            int r1 = r3.hashCode()     // Catch: java.lang.Throwable -> L75
            r0 = 49
            if (r1 == r0) goto L40
            r0 = 50
            if (r1 != r0) goto L57
            java.lang.String r0 = "2"
            boolean r0 = r3.equals(r0)     // Catch: java.lang.Throwable -> L75
            if (r0 == 0) goto L57
            r4.invoke()     // Catch: java.lang.Throwable -> L75
            monitor-exit(r2)
            return
        L40:
            java.lang.String r0 = "1"
            boolean r0 = r3.equals(r0)     // Catch: java.lang.Throwable -> L75
            if (r0 == 0) goto L57
            java.util.List<kotlin.jvm.functions.Function0<kotlin.Unit>> r1 = com.bytedance.geckox.GkFSUtils.LIZ     // Catch: java.lang.Throwable -> L75
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L75
            r0 = r1
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L54
            r0.add(r4)     // Catch: java.lang.Throwable -> L54
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L75
            monitor-exit(r2)
            return
        L54:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L75
            throw r0     // Catch: java.lang.Throwable -> L75
        L57:
            java.lang.String r1 = "is_cleaned_3470"
            java.lang.String r0 = "1"
            r2.storeStringJustDisk(r1, r0)     // Catch: java.lang.Throwable -> L75
            java.util.List<kotlin.jvm.functions.Function0<kotlin.Unit>> r1 = com.bytedance.geckox.GkFSUtils.LIZ     // Catch: java.lang.Throwable -> L75
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L75
            r0 = r1
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L72
            r0.add(r4)     // Catch: java.lang.Throwable -> L72
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L75
            monitor-exit(r2)
            com.bytedance.geckox.GkFSUtils$cleanOldExperiments$2 r0 = new com.bytedance.geckox.GkFSUtils$cleanOldExperiments$2
            r0.<init>()
            com.bytedance.gkfs.GkFSExecutor.LIZ(r0)
            return
        L72:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L75
            throw r0     // Catch: java.lang.Throwable -> L75
        L75:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.geckox.GkFSUtils.LIZ(kotlin.jvm.functions.Function0):void");
    }

    public static Pair LIZLLL(String str, String str2) {
        Pair pair;
        if (!LIZJ()) {
            return TuplesKt.to(Boolean.FALSE, CollectionsKt__CollectionsKt.emptyList());
        }
        AppSettingsManager appSettingsManagerInst = AppSettingsManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(appSettingsManagerInst, "AppSettingsManager.inst()");
        List<C1560500qbN> gkFSTestChannels = appSettingsManagerInst.getGkFSTestChannels();
        if (gkFSTestChannels != null) {
            Iterator<C1560500qbN> it = gkFSTestChannels.iterator();
            while (true) {
                if (it.hasNext()) {
                    C1560500qbN next = it.next();
                    List<String> list = next.LIZIZ.get(str);
                    if (list != null && list.contains(str2)) {
                        Boolean bool = Boolean.TRUE;
                        List<String> listEmptyList = next.LIZJ;
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        pair = TuplesKt.to(bool, listEmptyList);
                    }
                } else {
                    pair = TuplesKt.to(Boolean.FALSE, CollectionsKt__CollectionsKt.emptyList());
                    break;
                }
            }
            if (pair != null) {
                return pair;
            }
        }
        return TuplesKt.to(Boolean.FALSE, CollectionsKt__CollectionsKt.emptyList());
    }

    public static String LIZIZ(String str, String str2, String str3) {
        if (StringsKt__StringsJVMKt.endsWith$default(str3, ".gkfsf", false, 2, null)) {
            return str3;
        }
        if (GkFSChunkStorage.LIZJ.get()) {
            return null;
        }
        Pair pairLIZLLL = LIZLLL(str, str2);
        boolean zBooleanValue = ((Boolean) pairLIZLLL.getFirst()).booleanValue();
        List list = (List) pairLIZLLL.getSecond();
        if (!zBooleanValue) {
            return null;
        }
        if (!list.isEmpty()) {
            Integer numValueOf = Integer.valueOf(StringsKt__StringsKt.lastIndexOf$default((CharSequence) str3, ".", 0, false, 6, (Object) null));
            if (numValueOf.intValue() != -1) {
                String strSubstring = str3.substring(numValueOf.intValue());
                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                if (strSubstring.length() > 0) {
                    if (!list.contains(strSubstring)) {
                        return null;
                    }
                }
            }
            return str3;
        }
        new StringBuilder();
        return O.C(str3, ".gkfsf");
    }
}
