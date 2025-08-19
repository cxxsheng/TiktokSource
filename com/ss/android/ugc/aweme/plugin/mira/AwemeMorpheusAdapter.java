package com.ss.android.ugc.aweme.plugin.mira;

import X.AbstractC2320241FlD;
import X.C01R1;
import X.C2319531Fk4;
import X.C2319721FkN;
import X.C459940Hu1;
import X.C781702ui;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginExperiment;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginInternalExperiment;
import com.bytedance.mira.Mira;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.plugin.v2.service.PluginExperiment;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class AwemeMorpheusAdapter extends AbstractC2320241FlD {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(790));

    @Override // X.AbstractC2320241FlD
    public final void LJIIIIZZ() {
    }

    @Override // X.AbstractC2320241FlD
    public final boolean LIZLLL() {
        return C01R1.LIZ();
    }

    @Override // X.AbstractC2320241FlD
    public final boolean LIZIZ() {
        IPluginExperiment.LIZ.getClass();
        return PluginExperiment.LJIIJJI().LJIIIZ();
    }

    @Override // X.AbstractC2320241FlD
    public final boolean LIZJ() {
        IPluginInternalExperiment.LIZ.getClass();
        return C781702ui.LIZ().LIZIZ();
    }

    @Override // X.AbstractC2320241FlD
    public final boolean LJ() {
        return SettingsManager.getInstance().getBooleanValue("plugin_download_on_sub_listener", true);
    }

    @Override // X.AbstractC2320241FlD
    public final Application LJII() {
        Context context = Mira.LIZ;
        if (context instanceof Application) {
            return (Application) context;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC2320241FlD
    public final String LIZ() {
        if (LocalTest.get().isPluginBoeMode()) {
            return null;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = "lf-aweme-saveu-exp-c1.douyinstatic.com";
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        return (String) callScope.getCallResult().value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC2320241FlD
    public final String LJI() {
        if (LocalTest.get().isPluginBoeMode()) {
            return null;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = "lf-aweme-saveu-exp-c2.douyinstatic.com";
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        return (String) callScope.getCallResult().value;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    @Override // X.AbstractC2320241FlD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIZ() {
        /*
            r5 = this;
            com.bytedance.ies.abmock.ABManager r4 = com.bytedance.ies.abmock.ABManager.getInstance()
            r1 = 31744(0x7c00, float:4.4483E-41)
            java.lang.String r0 = "plugin_pre_download_before_host"
            r3 = 1
            r2 = 0
            boolean r0 = r4.getBooleanValue(r3, r0, r1, r2)
            if (r0 != 0) goto L1a
            X.1Fjh r0 = com.ss.android.ugc.aweme.plugin.experiment.PluginPreDownloadBeforeHostOptV2.LIZ()
            boolean r0 = r0.LIZJ()
            if (r0 == 0) goto L53
        L1a:
            boolean r0 = X.C2319491Fk0.LIZ
            X.1Fjk r1 = X.C2319491Fk0.LIZIZ
            if (r1 == 0) goto L52
            boolean r0 = r1.LJII
            if (r0 == 0) goto L48
            boolean r0 = r1.LJFF
            if (r0 != 0) goto L48
            com.ss.android.ugc.effectmanager.common.ConcurrentHashSet<java.lang.String> r0 = r1.LJ
            java.util.Iterator r1 = r0.iterator()
            java.lang.String r0 = "iterator(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        L33:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L52
            java.lang.Object r0 = r1.next()
            java.lang.String r0 = (java.lang.String) r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = X.C2319651FkG.LIZLLL(r0)
            if (r0 != 0) goto L33
        L48:
            X.1Fjh r0 = com.ss.android.ugc.aweme.plugin.experiment.PluginPreDownloadBeforeHostOptV2.LIZ()
            boolean r0 = r0.LJII()
            if (r0 != 0) goto L53
        L52:
            r2 = 1
        L53:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isPreDownloadReady:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C2319721FkN.LJI(r0, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.plugin.mira.AwemeMorpheusAdapter.LJIIIZ():boolean");
    }

    @Override // X.AbstractC2320241FlD
    public final String LJFF(byte[] localPluginInfoBytes) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(localPluginInfoBytes, "localPluginInfoBytes");
        if (TextUtils.isEmpty(TeaAgent.getServerDeviceId()) && !ABManager.getInstance().getBooleanValue(true, "plugin_fetch_when_did_null", 31744, false)) {
            C2319721FkN.LJI("don't execute fetch plugin request, because did=0", true);
            return null;
        }
        try {
            if (LocalTest.get().isPluginBoeMode()) {
                objCreateFailure = LocalTest.get().requestBoePluginInfo(a.PARSE_IS_REMOVABLE_PREINSTALLED_APK, localPluginInfoBytes, "application/json; charset=utf-8");
            } else {
                objCreateFailure = NetworkUtils.executePost(a.PARSE_IS_REMOVABLE_PREINSTALLED_APK, C459940Hu1.LIZ(), localPluginInfoBytes, NetworkUtils.CompressType.GZIP, "application/json; charset=utf-8");
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.mir.awe51", "exeplure", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        ResultKt.throwOnFailure(objCreateFailure);
        String str = (String) objCreateFailure;
        C2319531Fk4 c2319531Fk4LIZ = C2319531Fk4.LIZ();
        int i = c2319531Fk4LIZ.LIZ;
        c2319531Fk4LIZ.LIZ = 0;
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "data");
                if (jSONObject != null) {
                    C2319531Fk4.LIZJ(i, jSONObject);
                    return str;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.mir.plu5", "sares1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0085  */
    @Override // X.AbstractC2320241FlD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(X.C2320221FlB r7) {
        /*
            r6 = this;
            java.lang.String r0 = "pluginDownloadBean"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "transformBean: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3 = 1
            X.C2319721FkN.LJI(r0, r3)
            int r0 = r7.LJIIL
            if (r0 != 0) goto L9c
            kotlin.Lazy r0 = r6.LIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.IPluginAutoCleanService r1 = (com.ss.android.ugc.aweme.IPluginAutoCleanService) r1
            java.lang.String r0 = r7.LIZ
            java.lang.String r2 = "mPackageName"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            boolean r4 = r1.LIZIZ(r0)
            if (r4 == 0) goto Le9
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "AwemeMorpheusAdapter 过期插件 "
            r1.append(r0)
            java.lang.String r0 = r7.LIZ
            r1.append(r0)
            java.lang.String r0 = " ，屏蔽预加载"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C21320018Ot.LIZ(r0)
        L51:
            boolean r0 = X.C2319651FkG.LIZJ()
            if (r0 != 0) goto L85
            if (r4 != 0) goto L85
            java.lang.String r5 = r7.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r2)
            X.1Cbf[] r0 = com.ss.android.ugc.aweme.plugin.autodownload.v2.setting.PluginPreDownloadBlacklist.LIZ
            java.lang.String r2 = "default_pre_download"
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.plugin.autodownload.v2.setting.PluginPreDownloadBlacklist.LIZIZ
            java.lang.Object r0 = r1.getValue()
            java.util.Map r0 = (java.util.Map) r0
            boolean r0 = r0.containsKey(r2)
            r4 = 0
            if (r0 == 0) goto L9d
            java.lang.Object r0 = r1.getValue()
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r0 = r0.get(r2)
            java.util.Set r0 = (java.util.Set) r0
            if (r0 == 0) goto L9d
            boolean r0 = r0.contains(r5)
            if (r0 != r3) goto L9d
        L85:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "transformBean: skip pre download "
            r1.append(r0)
            java.lang.String r0 = r7.LIZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C2319721FkN.LJI(r0, r3)
        L9a:
            r7.LJIIL = r3
        L9c:
            return
        L9d:
            X.1Fk4 r0 = X.C2319531Fk4.LIZ()
            r0.getClass()
            java.util.Map<java.lang.String, X.1Fk3> r1 = X.C2319531Fk4.LIZLLL
            if (r1 == 0) goto Lba
            java.lang.String r0 = r7.LIZ
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            X.1Fk3 r0 = (X.C2319521Fk3) r0
            if (r0 == 0) goto Lba
            X.1Fk1 r0 = r0.LJFF
            if (r0 == 0) goto Lba
            r0.LIZIZ = r3
        Lba:
            com.bytedance.ies.ugc.aweme.plugin.service.IPluginService r2 = com.ss.android.ugc.aweme.plugin.OldPluginService.createIPluginServicebyMonsterPlugin(r4)
            X.1Bn0 r1 = new X.1Bn0
            r1.<init>()
            java.lang.String r0 = r7.LIZ
            r1.LIZIZ = r0
            r1.LIZLLL = r4
            r1.LIZJ = r3
            X.1Bmz r0 = new X.1Bmz
            r0.<init>(r1)
            r2.install(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "transformBean: pre download "
            r1.append(r0)
            java.lang.String r0 = r7.LIZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C2319721FkN.LJI(r0, r3)
            goto L9a
        Le9:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "AwemeMorpheusAdapter 正常插件 "
            r1.append(r0)
            java.lang.String r0 = r7.LIZ
            r1.append(r0)
            java.lang.String r0 = " ，启动预加载"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C21320018Ot.LIZ(r0)
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.plugin.mira.AwemeMorpheusAdapter.LJIIJ(X.1FlB):void");
    }

    @Override // X.AbstractC2320241FlD
    public void onDownloadEvent(String str, Map<String, String> map) {
        TrackerAttributionWrapper.LIZJ(str, "com.ss.android.ugc.aweme.plugin.mira.AwemeMorpheusAdapter", "com.ss.android.ugc.aweme.plugin.mira.AwemeMorpheusAdapter", "onDownloadEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0", map);
    }
}
