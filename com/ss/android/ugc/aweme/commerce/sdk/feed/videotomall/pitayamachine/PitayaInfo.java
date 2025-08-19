package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine;

import X.C1027390cjW;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYPackageCallback;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.pitaya.api.mutilinstance.HostSetupListener;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.bytedance.pitaya.api.mutilinstance.LiteHostSetupListener;
import com.bytedance.pitaya.api.mutilinstance.LiteHostSetupWatcher;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class PitayaInfo {
    public static volatile boolean LIZJ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
    public static volatile String LIZLLL = "";
    public static volatile String LJ = "";
    public static volatile String LJFF = "";

    static {
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine.PitayaInfo.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                HostSetupWatcher.INSTANCE.registerHostSetupListener(new HostSetupListener() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine.PitayaInfo.1.1
                    @Override // com.bytedance.pitaya.api.mutilinstance.HostSetupListener
                    public void onHostSetup(boolean z) {
                        if (z) {
                            Lazy lazy = PitayaInfo.LIZ;
                            PitayaInfo.LIZJ = true;
                            PitayaInfo.LIZ();
                        }
                    }
                });
                LiteHostSetupWatcher.INSTANCE.registerListener(new LiteHostSetupListener() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine.PitayaInfo.1.2
                    @Override // com.bytedance.pitaya.api.mutilinstance.LiteHostSetupListener
                    public void onLiteHostSetup(boolean z) {
                        if (z) {
                            Lazy lazy = PitayaInfo.LIZ;
                            PitayaInfo.LIZJ = true;
                            PitayaInfo.LIZ();
                        }
                    }
                });
            }
        });
    }

    public static void LIZ() {
        Lazy lazy = LIZ;
        ((IPitayaCore) lazy.getValue()).queryPackage("pitaya_analyze_interest_on_good", new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine.PitayaInfo$queryPackage$1
            @Override // com.bytedance.pitaya.api.PTYPackageCallback
            public void onResult(boolean z, PTYError pTYError, PTYPackageInfo pTYPackageInfo) throws JSONException {
                String version;
                if (z) {
                    Lazy lazy2 = PitayaInfo.LIZ;
                    if (pTYPackageInfo == null || (version = pTYPackageInfo.getVersion()) == null || !C1027390cjW.LIZ(version)) {
                        version = "query_pkg_success_version_is_null";
                    }
                    PitayaInfo.LIZLLL = version;
                    if (Intrinsics.areEqual("pitaya_analyze_interest_on_good", "pitaya_analyze_interest_on_good")) {
                        IPitayaCore iPitayaCore = (IPitayaCore) PitayaInfo.LIZ.getValue();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("pitaya_method", "get_xtab_nn_version");
                        iPitayaCore.runTask("pitaya_analyze_interest_on_good", new PTYTaskData(jSONObject), new PTYTaskConfig(false, null, -1.0f), new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine.PitayaInfo$getNNVersion$2
                            /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
                            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public void onResult(boolean r6, com.bytedance.pitaya.api.bean.PTYError r7, com.bytedance.pitaya.api.bean.PTYTaskData r8, com.bytedance.pitaya.api.bean.PTYPackageInfo r9) {
                                /*
                                    r5 = this;
                                    if (r6 == 0) goto L51
                                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine.PitayaInfo.LIZ     // Catch: java.lang.Throwable -> L3a
                                    if (r8 == 0) goto L30
                                    org.json.JSONObject r1 = r8.getParams()     // Catch: java.lang.Throwable -> L3a
                                    if (r1 == 0) goto L30
                                    java.lang.String r0 = "result"
                                    org.json.JSONObject r1 = r1.optJSONObject(r0)     // Catch: java.lang.Throwable -> L3a
                                    if (r1 == 0) goto L30
                                    java.lang.String r0 = "xtab_nn_version"
                                    java.lang.String r1 = r1.optString(r0)     // Catch: java.lang.Throwable -> L3a
                                    if (r1 == 0) goto L30
                                    int r0 = r1.length()     // Catch: java.lang.Throwable -> L3a
                                    if (r0 <= 0) goto L24
                                    r0 = 1
                                    goto L25
                                L24:
                                    r0 = 0
                                L25:
                                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L3a
                                    boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L3a
                                    if (r0 == 0) goto L30
                                    goto L32
                                L30:
                                    java.lang.String r1 = "get_xtab_nn_version_success_version_is_null"
                                L32:
                                    com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine.PitayaInfo.LJFF = r1     // Catch: java.lang.Throwable -> L3a
                                    kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L3a
                                    kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L3a
                                    goto L4d
                                L3a:
                                    r4 = move-exception
                                    java.lang.String r3 = "java/lang/Throwable"
                                    java.lang.String r2 = "1"
                                    java.lang.String r1 = "c.s.a.u.aw.com2.sd.f.vid16.pitayamachine.PitayaInfo$getNNVersion$2"
                                    java.lang.String r0 = "ores"
                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                                    java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
                                    kotlin.Result.m1866constructorimpl(r0)
                                L4d:
                                    kotlin.Result.m1865boximpl(r0)
                                    return
                                L51:
                                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine.PitayaInfo.LIZ
                                    java.lang.String r0 = "get_xtab_nn_version_error"
                                    com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine.PitayaInfo.LJFF = r0
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine.PitayaInfo$getNNVersion$2.onResult(boolean, com.bytedance.pitaya.api.bean.PTYError, com.bytedance.pitaya.api.bean.PTYTaskData, com.bytedance.pitaya.api.bean.PTYPackageInfo):void");
                            }
                        });
                        return;
                    }
                    return;
                }
                Lazy lazy3 = PitayaInfo.LIZ;
                PitayaInfo.LIZLLL = "query_pkg_error";
                PitayaInfo.LJFF = "query_pkg_error";
            }
        });
        ((IPitayaCore) lazy.getValue()).queryPackage("ecom_act_after_video", new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine.PitayaInfo$queryPackage$2
            @Override // com.bytedance.pitaya.api.PTYPackageCallback
            public void onResult(boolean z, PTYError pTYError, PTYPackageInfo pTYPackageInfo) {
                String version;
                Lazy lazy2 = PitayaInfo.LIZ;
                if (z) {
                    if (pTYPackageInfo == null || (version = pTYPackageInfo.getVersion()) == null || !C1027390cjW.LIZ(version)) {
                        version = "query_pkg_success_version_is_null";
                    }
                } else {
                    version = "query_pkg_error";
                }
                PitayaInfo.LJ = version;
            }
        });
    }
}
