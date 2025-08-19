package com.ss.android.ugc.aweme.plugin.mira;

import X.C21714919rs;
import X.C459580HtR;
import X.InterfaceC459070Hsc;
import android.content.pm.PackageInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.plugin.Plugin;
import java.io.File;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes3.dex */
public final class HandleHostOverridePluginListener implements InterfaceC459070Hsc {
    public static final HandleHostOverridePluginListener LIZ = new HandleHostOverridePluginListener();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(250));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(251));

    /* JADX WARN: Removed duplicated region for block: B:28:0x0115  */
    @Override // X.InterfaceC459070Hsc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.mira.plugin.Plugin r10) {
        /*
            r9 = this;
            if (r10 != 0) goto L3
            return
        L3:
            java.lang.String r0 = "targetVersionCode"
            java.lang.Object r0 = r10.LJJIFFI(r0)
            if (r0 == 0) goto L119
            java.lang.String r6 = r0.toString()
        L10:
            java.lang.String r5 = r10.a
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r4 = "HandleHostOverridePluginListener onPluginInitStart "
            r0.append(r4)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            java.lang.String r3 = "mira/init"
            com.bytedance.mira.log.MiraLogger.LIZ(r3, r0)
            java.lang.String r2 = ""
            if (r6 == 0) goto L115
            com.bytedance.keva.Keva r0 = X.C459580HtR.LIZ
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L115
            com.bytedance.keva.Keva r8 = X.C459580HtR.LIZ
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r7 = "PREVIOUS_TARGET_VERSION_"
            r0.append(r7)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            java.lang.String r1 = r8.getString(r0, r2)
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r7)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r8.storeString(r0, r6)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L115
            boolean r0 = r1.equals(r6)
            if (r0 != 0) goto L115
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            r1.append(r5)
            java.lang.String r0 = " isTargetVersionUpdated !!!"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.mira.log.MiraLogger.LJ(r3, r0)
            boolean r0 = X.C459580HtR.LIZJ(r5)
            if (r0 == 0) goto L88
            boolean r0 = X.C459580HtR.LIZIZ()
            if (r0 == 0) goto Lb3
        L88:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            r1.append(r5)
            java.lang.String r0 = " remove conflict plugin for plugin version changed"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.mira.log.MiraLogger.LIZJ(r3, r0)
            X.0HsU r0 = X.C458990HsU.LIZJ()
            r0.LJIIIIZZ(r5)
            r10.LJJIII()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.plugin.mira.HandleHostOverridePluginListener.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            r0.put(r5, r6)
        Lb3:
            boolean r0 = X.C459580HtR.LIZIZ()
            if (r0 == 0) goto L114
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L114
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            java.lang.String r8 = r0.getBuildUuid()
            com.bytedance.keva.Keva r7 = X.C459580HtR.LIZ
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r6 = "PREVIOUS_BUILD_UUID_"
            r0.append(r6)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            java.lang.String r1 = r7.getString(r0, r2)
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r6)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r7.storeString(r0, r8)
            boolean r0 = r1.equals(r8)
            r0 = r0 ^ 1
            if (r0 == 0) goto L114
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            r1.append(r5)
            java.lang.String r0 = " remove conflict plugin for build uuid changed"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.mira.log.MiraLogger.LIZJ(r3, r0)
            X.0HsU r0 = X.C458990HsU.LIZJ()
            r0.LJIIIIZZ(r5)
            r10.LJJIII()
        L114:
            return
        L115:
            X.C459580HtR.LIZJ(r5)
            goto Lb3
        L119:
            r6 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.plugin.mira.HandleHostOverridePluginListener.LIZ(com.bytedance.mira.plugin.Plugin):void");
    }

    @Override // X.InterfaceC459070Hsc
    public final void LIZIZ(Plugin plugin, File file, PackageInfo packageInfo) {
        Object obj;
        if (plugin != null && file != null && C459580HtR.LIZIZ()) {
            String path = file.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            Object value = LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (StringsKt__StringsJVMKt.startsWith$default(path, (String) value, false, 2, null) && (obj = ((Map) LIZIZ.getValue()).get(plugin.a)) != null && !Intrinsics.areEqual(obj, String.valueOf(packageInfo.versionCode))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HandleHostOverridePluginListener onPluginInstallStart ");
                sb.append(plugin.a);
                sb.append(" remove pushed plugin for plugin version changed");
                MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb));
                C21714919rs.LIZ(file);
            }
        }
    }
}
