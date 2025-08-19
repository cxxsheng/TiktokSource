package com.ss.android.ugc.aweme.cjpay.helper;

import O.O;
import X.C05VW;
import X.C2219421Bmz;
import X.C2219431Bn0;
import X.InterfaceC1301440jrX;
import X.InterfaceC789150Uqk;
import android.content.Context;
import android.util.Log;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginState;
import com.bytedance.caijing.sdk.infra.base.core.support.CJCallback;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.cjpay.helper.CJPluginEnsureHelper;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS150S0101000_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CJPluginEnsureHelper {
    public final String LIZ = "com.ss.android.ugc.aweme.cert_plugin";
    public final String LIZIZ = "CJPluginEnsureHelper";
    public final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(96));
    public C05VW LJ;

    public final IPluginService LIZJ() {
        return (IPluginService) this.LIZLLL.getValue();
    }

    public final void LIZLLL(Context context, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            KtSafeMethodExtensionKt.safePut(jSONObject, Constants.PACKAGE_NAME, this.LIZ);
            KtSafeMethodExtensionKt.safePut(jSONObject, "plugin_host_version_code", Long.valueOf(LIZJ().getInstalledVersion(this.LIZ)));
            KtSafeMethodExtensionKt.safePut(jSONObject, "host_update_version_code", Integer.valueOf(CJHelper.LIZIZ().getHostUpdateVersionCode()));
            KtSafeMethodExtensionKt.safePut(jSONObject, "aid", CJHelper.LIZIZ().getHostAid());
            KtSafeMethodExtensionKt.safePut(jSONObject, "process_name", ToolUtils.getCurProcessName(context));
            KtSafeMethodExtensionKt.safePut(jSONObject, "params_for_special", "tppp");
            KtSafeMethodExtensionKt.safePut(jSONObject, "risk_source", str);
            ALogService aLogServiceLIZJ = CJHelper.LIZJ();
            String str2 = this.LIZIZ;
            new StringBuilder();
            aLogServiceLIZJ.i(str2, O.C(this.LIZ, ": load plugin..."));
            CJHelper.LIZ().onEventV3("wallet_rd_cert_plugin_load_start", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.h.cjp4", "reportPluginLoadStart", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LIZIZ(final Context context, boolean z, final CJCallback<PluginState> cJCallback, final String str) {
        C2219421Bmz c2219421Bmz;
        boolean z2;
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        String str2 = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(": doEnsurePluginReady---begin");
        aLogServiceLIZJ.i(str2, StringBuilderCache.release(sb));
        try {
            boolean zCheckInitialized = LIZJ().checkInitialized(true);
            boolean zCheckPluginLoaded = LIZJ().checkPluginLoaded(this.LIZ);
            long installedVersion = LIZJ().getInstalledVersion(this.LIZ);
            if (zCheckInitialized && zCheckPluginLoaded) {
                z2 = true;
            } else {
                z2 = false;
            }
            ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
            String str3 = this.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZ);
            sb2.append(": isPluginReady: ");
            sb2.append(z2);
            sb2.append("  miraInited: ");
            sb2.append(zCheckInitialized);
            sb2.append("  pluginLoaded: ");
            sb2.append(zCheckPluginLoaded);
            sb2.append("  pluginVerCodeHost: ");
            sb2.append(installedVersion);
            aLogServiceLIZJ2.i(str3, StringBuilderCache.release(sb2));
            if (z2) {
                LIZ(cJCallback, new CJResult<>(0, "", new PluginState(true)), context, !z, "success", "", "doEnsurePluginReady---isPluginReady true", str, false, 0L);
                return;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.h.cjp4", "isplurea2", "java/lang/Throwable", ProfileManager.VERSION);
            ALogService aLogServiceLIZJ3 = CJHelper.LIZJ();
            String str4 = this.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.LIZ);
            sb3.append(": isPluginReady exception with ");
            sb3.append(Log.getStackTraceString(th));
            aLogServiceLIZJ3.e(str4, StringBuilderCache.release(sb3));
        }
        try {
            ALogService aLogServiceLIZJ4 = CJHelper.LIZJ();
            String str5 = this.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(this.LIZ);
            sb4.append(": doEnsurePluginReady---isPluginReady false");
            aLogServiceLIZJ4.i(str5, StringBuilderCache.release(sb4));
            final long jCurrentTimeMillis = System.currentTimeMillis();
            C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
            c2219431Bn0.LIZIZ = this.LIZ;
            c2219431Bn0.LIZ = context;
            c2219431Bn0.LIZLLL = false;
            c2219431Bn0.LIZJ = false;
            c2219431Bn0.LJIIIIZZ = new InterfaceC789150Uqk() { // from class: X.11Kd
                @Override // X.InterfaceC789150Uqk
                public final /* synthetic */ void onFailed(String str6, boolean z3, int i) {
                }

                @Override // X.InterfaceC789150Uqk
                public final /* synthetic */ void onFailedInMainThread(String str6, boolean z3, int i) {
                    C789140Uqj.LIZ(this, str6, z3, i);
                }

                @Override // X.InterfaceC789150Uqk
                public final /* synthetic */ void onSuccessInMainThread(String str6, boolean z3) {
                    C789140Uqj.LIZIZ(this, str6, z3);
                }

                @Override // X.InterfaceC789150Uqk
                public final void onFailed(String str6, boolean z3) {
                    CJPluginEnsureHelper cJPluginEnsureHelper = this.LIZ;
                    CJCallback<PluginState> cJCallback2 = cJCallback;
                    CJResult<PluginState> cJResult = new CJResult<>(-1, "load failed", null);
                    Context context2 = context;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("load plugin failed packageName: ");
                    sb5.append(str6);
                    sb5.append("  isSilent: ");
                    sb5.append(z3);
                    sb5.append("  process: ");
                    sb5.append(ToolUtils.getCurProcessName(context));
                    cJPluginEnsureHelper.LIZ(cJCallback2, cJResult, context2, false, "failed", "load failed", StringBuilderCache.release(sb5), str, true, System.currentTimeMillis() - jCurrentTimeMillis);
                }

                @Override // X.InterfaceC789150Uqk
                public final void onSuccess(String str6, boolean z3) {
                    CJPluginEnsureHelper cJPluginEnsureHelper = this.LIZ;
                    CJCallback<PluginState> cJCallback2 = cJCallback;
                    CJResult<PluginState> cJResult = new CJResult<>(0, "", new PluginState(false));
                    Context context2 = context;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("load plugin success packageName: ");
                    sb5.append(str6);
                    sb5.append("  isSilent: ");
                    sb5.append(z3);
                    sb5.append("  process: ");
                    sb5.append(ToolUtils.getCurProcessName(context));
                    cJPluginEnsureHelper.LIZ(cJCallback2, cJResult, context2, false, "success", "", StringBuilderCache.release(sb5), str, true, System.currentTimeMillis() - jCurrentTimeMillis);
                }
            };
            c2219431Bn0.LJIIIZ = new InterfaceC1301440jrX() { // from class: com.ss.android.ugc.aweme.cjpay.helper.CJPluginEnsureHelper$doEnsurePluginReady$pluginInstallConfig$2
                @Override // X.InterfaceC1301440jrX
                public final void onDownloadProgressUpdate(int i) {
                    ToolsExtKt.runInUIThread(new ALambdaS150S0101000_2(this.LIZ, i, 1));
                }
            };
            c2219421Bmz = new C2219421Bmz(c2219431Bn0);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            LIZLLL(context, str);
            ToolsExtKt.runInUIThread(new ALambdaS833S0100000_2(this, BuildConfig.VERSION_CODE));
            LIZJ().install(c2219421Bmz);
        } catch (Throwable th3) {
            th = th3;
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.h.cjp4", "doensplurea2", "java/lang/Throwable", ProfileManager.VERSION);
            LIZ(cJCallback, new CJResult<>(-1, th.toString(), null), context, false, BgAudioManagerClient.API_CALLBACK_EXCEPTION, th.toString(), "load plugin exception", str, true, 0L);
        }
    }

    public final void LIZ(CJCallback<PluginState> cJCallback, CJResult<PluginState> cJResult, Context context, boolean z, String str, String str2, String str3, String str4, boolean z2, long j) {
        int i;
        C05VW c05vw = this.LJ;
        if (c05vw != null) {
            c05vw.LIZ.hidePopupToast();
        }
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        String str5 = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(": ");
        sb.append(str3);
        aLogServiceLIZJ.i(str5, StringBuilderCache.release(sb));
        cJCallback.onResult(cJResult);
        try {
            JSONObject jSONObject = new JSONObject();
            KtSafeMethodExtensionKt.safePut(jSONObject, Constants.PACKAGE_NAME, this.LIZ);
            int i2 = 1;
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            KtSafeMethodExtensionKt.safePut(jSONObject, "is_ready_before_usage", Integer.valueOf(i));
            KtSafeMethodExtensionKt.safePut(jSONObject, "status", str);
            KtSafeMethodExtensionKt.safePut(jSONObject, "err_msg", str2);
            KtSafeMethodExtensionKt.safePut(jSONObject, "plugin_host_version_code", Long.valueOf(LIZJ().getInstalledVersion(this.LIZ)));
            KtSafeMethodExtensionKt.safePut(jSONObject, "host_update_version_code", Integer.valueOf(CJHelper.LIZIZ().getHostUpdateVersionCode()));
            KtSafeMethodExtensionKt.safePut(jSONObject, "aid", CJHelper.LIZIZ().getHostAid());
            KtSafeMethodExtensionKt.safePut(jSONObject, "process_name", ToolUtils.getCurProcessName(context));
            KtSafeMethodExtensionKt.safePut(jSONObject, "params_for_special", "tppp");
            KtSafeMethodExtensionKt.safePut(jSONObject, "risk_source", str4);
            if (!z2) {
                i2 = 0;
            }
            KtSafeMethodExtensionKt.safePut(jSONObject, "cert_plugin_need_load", Integer.valueOf(i2));
            KtSafeMethodExtensionKt.safePut(jSONObject, "cert_plugin_load_duration", Long.valueOf(j));
            CJHelper.LIZJ().i(this.LIZIZ, "cert_plugin info " + jSONObject);
            CJHelper.LIZ().onEventV3("wallet_rd_cert_plugin_status", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.h.cjp4", "rplusta", "java/lang/Throwable", ProfileManager.VERSION);
        }
        this.LIZJ.set(false);
    }
}
