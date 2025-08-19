package com.bytedance.bdp.app.miniapp.se.subscribe.data;

import X.C1801750wsU;
import X.C1802120wt5;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.storage.StorageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes30.dex */
public final class SubscribeMessageCache {
    public static final /* synthetic */ int LIZLLL = 0;
    public final BdpAppContext LIZ;
    public final Lazy LIZIZ;
    public final String LIZJ;

    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append("_asked_templates");
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append("_switch_main");
        return StringBuilderCache.release(sb);
    }

    public final boolean LJI() {
        String strLIZIZ = LIZIZ();
        Boolean bool = Boolean.TRUE;
        C1802120wt5 storage = ((StorageService) this.LIZIZ.getValue()).getStorage(StorageService.StorageType.InnerUser, strLIZIZ);
        if (storage.LIZ) {
            return Boolean.parseBoolean(storage.LIZLLL);
        }
        if (bool != null) {
            return true;
        }
        return false;
    }

    public final void LJIIIIZZ() {
        ((StorageService) this.LIZIZ.getValue()).removeStorage(StorageService.StorageType.InnerUser, LIZIZ());
        Iterator it = LJ(LIZ()).iterator();
        while (it.hasNext()) {
            ((StorageService) this.LIZIZ.getValue()).removeStorage(StorageService.StorageType.InnerUser, LJFF((String) it.next()));
        }
        String strLIZ = LIZ();
        StorageService storageService = (StorageService) this.LIZIZ.getValue();
        StorageService.StorageType storageType = StorageService.StorageType.InnerUser;
        storageService.removeStorage(storageType, strLIZ);
        ((StorageService) this.LIZIZ.getValue()).removeStorage(storageType, "Subscribe_Message_cache_init");
    }

    public final String LJFF(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append("_template_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final Set LJ(String str) {
        List listSplit$default;
        Set mutableSet;
        String str2 = ((StorageService) this.LIZIZ.getValue()).getStorage(StorageService.StorageType.InnerUser, str).LIZLLL;
        if (!(!StringsKt__StringsKt.isBlank(str2)) || str2 == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null || (mutableSet = CollectionsKt___CollectionsKt.toMutableSet(listSplit$default)) == null) {
            return new LinkedHashSet();
        }
        return mutableSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1801790wsY LIZJ(java.lang.Long r7) {
        /*
            r6 = this;
            r5 = 0
            if (r7 != 0) goto L4
            return r5
        L4:
            long r2 = r7.longValue()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r6.LIZJ
            r1.append(r0)
            java.lang.String r0 = "_auth_config_"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            kotlin.Lazy r0 = r6.LIZIZ
            java.lang.Object r1 = r0.getValue()
            com.bytedance.bdp.appbase.service.protocol.storage.StorageService r1 = (com.bytedance.bdp.appbase.service.protocol.storage.StorageService) r1
            com.bytedance.bdp.appbase.service.protocol.storage.StorageService$StorageType r0 = com.bytedance.bdp.appbase.service.protocol.storage.StorageService.StorageType.InnerUser
            X.0wt5 r0 = r1.getStorage(r0, r2)
            java.lang.String r1 = r0.LIZLLL
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            java.lang.String r2 = ""
            if (r0 == 0) goto L3e
            r1 = r2
        L36:
            r2 = r1
        L37:
            boolean r0 = kotlin.text.StringsKt.isBlank(r2)
            if (r0 != 0) goto L6b
            goto L41
        L3e:
            if (r1 != 0) goto L36
            goto L37
        L41:
            com.google.gson.Gson r1 = new com.google.gson.Gson     // Catch: com.google.gson.JsonSyntaxException -> L4f
            r1.<init>()     // Catch: com.google.gson.JsonSyntaxException -> L4f
            java.lang.Class<X.0wsY> r0 = X.C1801790wsY.class
            java.lang.Object r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r1, r2, r0)     // Catch: com.google.gson.JsonSyntaxException -> L4f
            X.0wsY r0 = (X.C1801790wsY) r0     // Catch: com.google.gson.JsonSyntaxException -> L4f
            return r0
        L4f:
            r4 = move-exception
            java.lang.String r3 = "c.b.bd.ap.m.se.sub.dat.sub14"
            java.lang.String r2 = "gsav1did"
            java.lang.String r1 = "com/google/gson/JsonSyntaxException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r0 = 2
            java.lang.Object[] r2 = new java.lang.Object[r0]
            r1 = 0
            java.lang.String r0 = "cast dialog data fail"
            r2[r1] = r0
            r0 = 1
            r2[r0] = r4
            java.lang.String r0 = "SubscribeMessageCache"
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r0, r2)
        L6b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.se.subscribe.data.SubscribeMessageCache.LIZJ(java.lang.Long):X.0wsY");
    }

    public final C1801750wsU LIZLLL(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        String str2 = ((StorageService) this.LIZIZ.getValue()).getStorage(StorageService.StorageType.InnerUser, LJFF(str)).LIZLLL;
        String str3 = "";
        try {
            if (StringsKt__StringsKt.isBlank(str2)) {
                str2 = "";
            } else {
                if (str2 != null) {
                }
                return (C1801750wsU) GsonProtectorUtils.fromJson(new Gson(), str3, C1801750wsU.class);
            }
            return (C1801750wsU) GsonProtectorUtils.fromJson(new Gson(), str3, C1801750wsU.class);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.sub.dat.sub14", "gsav1temd", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            BdpLogger.e("SubscribeMessageCache", "cast subscribe result fail", e);
            return null;
        }
        str3 = str2;
    }

    public final void LJIIJ(String str, Object obj) {
        ((StorageService) this.LIZIZ.getValue()).setStorage(StorageService.StorageType.InnerUser, str, String.valueOf(obj), "");
    }

    public SubscribeMessageCache(String str, BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 116));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Subscribe_Message_");
        sb.append(str);
        this.LIZJ = StringBuilderCache.release(sb);
    }

    public final void LJII(boolean z, boolean z2) {
        if (z2) {
            LJIIJ(LIZIZ(), Boolean.valueOf(z));
            return;
        }
        if (((StorageService) this.LIZIZ.getValue()).getStorage(StorageService.StorageType.InnerUser, LIZIZ()).LIZ) {
            return;
        }
        LJIIJ(LIZIZ(), Boolean.valueOf(z));
    }

    public final void LJIIIZ(C1801750wsU c1801750wsU, boolean z) {
        String strLIZJ = c1801750wsU.LIZJ();
        if (strLIZJ != null && strLIZJ.length() != 0) {
            LJIIJ(LJFF(strLIZJ), c1801750wsU.toString());
            if (z && strLIZJ != null && !StringsKt__StringsKt.isBlank(strLIZJ)) {
                Set setLJ = LJ(LIZ());
                String strLIZ = LIZ();
                setLJ.add(strLIZJ);
                StorageService storageService = (StorageService) this.LIZIZ.getValue();
                StorageService.StorageType storageType = StorageService.StorageType.InnerUser;
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(setLJ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                if (strJoinToString$default == null) {
                    strJoinToString$default = "";
                }
                storageService.setStorage(storageType, strLIZ, strJoinToString$default, "");
            }
        }
    }
}
