package com.ss.android.ugc.aweme.setting;

import X.C785520Ukt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;

@SettingsKey("ug_sharepanel_dynamic_config")
/* loaded from: classes30.dex */
public final class SharePlatformSettings {
    public static final SharePlatformSettings INSTANCE;

    /* renamed from: default, reason: not valid java name */
    @Group(isDefault = true)
    public static final C785520Ukt f65default;
    public static final String fileName;
    public static final Lazy sharePanelSetting$delegate;

    public final C785520Ukt getDefault() {
        return f65default;
    }

    public final String getFileName() {
        return fileName;
    }

    public final C785520Ukt getSharePanelSetting() {
        return (C785520Ukt) sharePanelSetting$delegate.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        C785520Ukt c785520Ukt;
        SharePlatformSettings sharePlatformSettings = new SharePlatformSettings();
        INSTANCE = sharePlatformSettings;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "sharePlatform.json";
        }
        String str = (String) callScope.getCallResult().value;
        fileName = str;
        try {
            c785520Ukt = (C785520Ukt) new Gson().fromJson(sharePlatformSettings.readString(str, AppContextManager.INSTANCE.getApplicationContext()), C785520Ukt.class);
            if (c785520Ukt == null) {
                c785520Ukt = new C785520Ukt(new LinkedHashMap());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.sha31", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            c785520Ukt = new C785520Ukt(new LinkedHashMap());
        }
        f65default = c785520Ukt;
        sharePanelSetting$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(243));
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0057: MOVE (r8 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:33882199), block:B:23:0x0057 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String readString(java.lang.String r10, android.content.Context r11) throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/io/IOException"
            java.lang.String r5 = "reastr"
            java.lang.String r4 = "c.s.a.u.aw.set.sha31"
            java.lang.String r0 = "fileName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r8 = 0
            android.content.res.Resources r0 = r11.getResources()     // Catch: java.io.IOException -> L3e java.lang.Throwable -> L59
            android.content.res.AssetManager r0 = r0.getAssets()     // Catch: java.io.IOException -> L3e java.lang.Throwable -> L59
            java.io.InputStream r3 = r0.open(r10)     // Catch: java.io.IOException -> L3e java.lang.Throwable -> L59
            int r0 = r3.available()     // Catch: java.io.IOException -> L3c java.lang.Throwable -> L56
            byte[] r2 = new byte[r0]     // Catch: java.io.IOException -> L3c java.lang.Throwable -> L56
            r3.read(r2)     // Catch: java.io.IOException -> L3c java.lang.Throwable -> L56
            java.lang.String r1 = new java.lang.String     // Catch: java.io.IOException -> L3c java.lang.Throwable -> L56
            java.nio.charset.Charset r0 = kotlin.text.Charsets.UTF_8     // Catch: java.io.IOException -> L3c java.lang.Throwable -> L56
            r1.<init>(r2, r0)     // Catch: java.io.IOException -> L3c java.lang.Throwable -> L56
            r3.close()     // Catch: java.io.IOException -> L33
            goto L3b
        L33:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            return r1
        L3b:
            return r1
        L3c:
            r0 = move-exception
            goto L40
        L3e:
            r0 = move-exception
            r3 = r8
        L40:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L56
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L56
            if (r3 == 0) goto L55
            r3.close()     // Catch: java.io.IOException -> L4c
            goto L54
        L4c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            return r8
        L54:
            return r8
        L55:
            return r8
        L56:
            r1 = move-exception
            r8 = r3
            goto L5a
        L59:
            r1 = move-exception
        L5a:
            if (r8 == 0) goto L67
            r8.close()     // Catch: java.io.IOException -> L60
            throw r1
        L60:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L67:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.SharePlatformSettings.readString(java.lang.String, android.content.Context):java.lang.String");
    }
}
