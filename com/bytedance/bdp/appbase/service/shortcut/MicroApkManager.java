package com.bytedance.bdp.appbase.service.shortcut;

import X.C1804890wxY;
import X.C457040HpL;
import X.RunnableC457080HpP;
import android.app.Activity;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.network.BdpAppNetService;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ApkInstallStatusCallback;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ApkRequest;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.permission.subpage.microapk.MicroApkApiHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class MicroApkManager {
    public final BdpAppContext LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public ApkRequest LIZLLL;
    public final HashMap<String, ApkRequest> LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final RunnableC457080HpP LJIIZILJ;
    public final Lazy LJIJ;

    public final JSONObject LIZLLL() {
        return (JSONObject) this.LJFF.getValue();
    }

    public final boolean LJ() {
        return ((Boolean) this.LJIIL.getValue()).booleanValue();
    }

    public final void LJFF() {
        C457040HpL c457040HpL = (C457040HpL) this.LJIJ.getValue();
        synchronized (c457040HpL) {
            c457040HpL.LIZ.clear();
            ((LinkedList) c457040HpL.LIZIZ).clear();
        }
        this.LJ.clear();
    }

    public final void LIZ(Integer num) {
        ApkRequest apkRequest;
        int iLIZIZ;
        if (this.LIZJ && (apkRequest = this.LIZLLL) != null) {
            if (num != null) {
                iLIZIZ = num.intValue();
            } else {
                Intrinsics.checkNotNull(apkRequest);
                iLIZIZ = LIZIZ(apkRequest);
            }
            if (iLIZIZ != 5 && iLIZIZ != 9) {
                BdpAppContext bdpAppContext = this.LIZ;
                ApkRequest apkRequest2 = this.LIZLLL;
                Intrinsics.checkNotNull(apkRequest2);
                C1804890wxY.LJ(bdpAppContext, "cancel", C1804890wxY.LIZ(apkRequest2.getRequestCaller()));
            } else {
                if (((Boolean) this.LJIILIIL.getValue()).booleanValue()) {
                    MicroApkApiHelper.INSTANCE.requestUploadUser(this.LIZ, null);
                }
                BdpAppContext bdpAppContext2 = this.LIZ;
                ApkRequest apkRequest3 = this.LIZLLL;
                Intrinsics.checkNotNull(apkRequest3);
                C1804890wxY.LJ(bdpAppContext2, "success", C1804890wxY.LIZ(apkRequest3.getRequestCaller()));
            }
            C457040HpL c457040HpL = (C457040HpL) this.LJIJ.getValue();
            ApkRequest apkRequest4 = this.LIZLLL;
            Intrinsics.checkNotNull(apkRequest4);
            c457040HpL.LIZ(apkRequest4, iLIZIZ);
            this.LIZLLL = null;
            this.LIZJ = false;
        }
    }

    public final int LIZIZ(ApkRequest apkRequest) {
        int i;
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        Activity currentActivity = this.LIZ.getCurrentActivity();
        if (currentActivity == null) {
            i = 7;
        } else {
            try {
                packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(currentActivity.getPackageManager(), apkRequest.getPackageName(), 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.se.sho2.mic9", "chapksta", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                if (Intrinsics.areEqual(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName, apkRequest.getVersionName()) && packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode >= apkRequest.getVersionCode()) {
                    i = 9;
                } else {
                    i = 11;
                }
            } else {
                i = 10;
            }
        }
        HashMap<String, ApkRequest> map = this.LJ;
        String appId = apkRequest.getAppId();
        Intrinsics.checkNotNullExpressionValue(appId, "apkRequest.appId");
        map.put(appId, apkRequest);
        return i;
    }

    /* JADX WARN: Type inference failed for: r0v29, types: [X.0HpP] */
    public MicroApkManager(BdpAppContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = "MicroApkManager";
        this.LJ = new HashMap<>();
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(46));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 28));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 31));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 30));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 20));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 21));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 22));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 23));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 27));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 25));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 24));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 26));
        this.LJIIZILJ = new Runnable() { // from class: X.0HpP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ(null);
            }
        };
        this.LJIJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS841S0100000_10(this, 29));
    }

    public final void LIZJ(final ApkRequest request, final ApkInstallStatusCallback apkInstallStatusCallback) {
        Intrinsics.checkNotNullParameter(request, "request");
        int i = request.LJII;
        if (i != Integer.MAX_VALUE) {
            if (apkInstallStatusCallback != null) {
                apkInstallStatusCallback.onResult(i);
                return;
            }
            return;
        }
        ApkRequest apkRequest = this.LJ.get(request.getAppId());
        if (apkRequest != null) {
            request.copy(apkRequest);
            if (apkInstallStatusCallback != null) {
                apkInstallStatusCallback.onResult(LIZIZ(request));
                return;
            }
            return;
        }
        BdpThreadUtil.runOnWorkThread(new Runnable() { // from class: X.0HpI
            public CallbackRunnable _d_p;

            /* JADX WARN: Not initialized variable reg: 3, insn: 0x016b: IGET (r0 I:com.bytedance.bdp.appbase.service.shortcut.MicroApkManager) = (r3 I:X.0HpI) (LINE:459115) X.0HpI.a com.bytedance.bdp.appbase.service.shortcut.MicroApkManager, block:B:58:0x015f */
            /* JADX WARN: Type inference failed for: r3v0, types: [X.0HpI] */
            @Override // java.lang.Runnable
            public final void run() {
                ?? r3;
                try {
                    BdpAppNetService bdpAppNetService = (BdpAppNetService) BdpManager.getInst().getService(BdpAppNetService.class);
                    SchemaInfo schemeInfo = this.a.LIZ.getAppInfo().getSchemeInfo();
                    if (!((Boolean) this.a.LJIILJJIL.getValue()).booleanValue()) {
                        String getVersionUrlString = request.toGetVersionUrlString((String) this.a.LJII.getValue());
                        if (TextUtils.isEmpty(getVersionUrlString)) {
                            ApkInstallStatusCallback apkInstallStatusCallback2 = apkInstallStatusCallback;
                            if (apkInstallStatusCallback2 != null) {
                                apkInstallStatusCallback2.onResult(16);
                                return;
                            }
                            return;
                        }
                        BdpResponse bdpResponse = bdpAppNetService.get(this.a.LIZ.getApplicationContext(), getVersionUrlString, null, BdpRequest.FromSource.shortcut, schemeInfo);
                        if (!bdpResponse.isSuccessful()) {
                            ApkInstallStatusCallback apkInstallStatusCallback3 = apkInstallStatusCallback;
                            if (apkInstallStatusCallback3 != null) {
                                apkInstallStatusCallback3.onResult(12);
                                return;
                            }
                            return;
                        }
                        String strOptString = new JSONObject(bdpResponse.getStringBody()).optString("version", null);
                        if (TextUtils.isEmpty(strOptString)) {
                            ApkInstallStatusCallback apkInstallStatusCallback4 = apkInstallStatusCallback;
                            if (apkInstallStatusCallback4 != null) {
                                apkInstallStatusCallback4.onResult(16);
                                return;
                            }
                            return;
                        }
                        request.setVersionName(strOptString);
                    }
                    BdpResponse bdpResponse2 = bdpAppNetService.get(this.a.LIZ.getApplicationContext(), request.LIZIZ((String) this.a.LJI.getValue(), ((Boolean) this.a.LJIILJJIL.getValue()).booleanValue()), null, BdpRequest.FromSource.shortcut, schemeInfo);
                    if (!bdpResponse2.isSuccessful()) {
                        ApkInstallStatusCallback apkInstallStatusCallback5 = apkInstallStatusCallback;
                        if (apkInstallStatusCallback5 != null) {
                            apkInstallStatusCallback5.onResult(12);
                            return;
                        }
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(bdpResponse2.getStringBody());
                    String strOptString2 = jSONObject.optString("download_link", null);
                    if (TextUtils.isEmpty(strOptString2)) {
                        ApkInstallStatusCallback apkInstallStatusCallback6 = apkInstallStatusCallback;
                        if (apkInstallStatusCallback6 != null) {
                            apkInstallStatusCallback6.onResult(17);
                            return;
                        }
                        return;
                    }
                    request.setDownloadUrl(strOptString2);
                    String strOptString3 = jSONObject.optString(Constants.PACKAGE_NAME, null);
                    if (!TextUtils.isEmpty(strOptString3)) {
                        request.LIZJ = strOptString3;
                    } else if (TextUtils.isEmpty(request.getPackageName())) {
                        ApkRequest apkRequest2 = request;
                        String str = String.format("com.bytedance.%s.miniapk", Arrays.copyOf(new Object[]{apkRequest2.getAppId()}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        apkRequest2.LIZJ = str;
                    }
                    if (((Boolean) this.a.LJIILJJIL.getValue()).booleanValue()) {
                        String strOptString4 = jSONObject.optString("version", null);
                        if (TextUtils.isEmpty(strOptString4)) {
                            ApkInstallStatusCallback apkInstallStatusCallback7 = apkInstallStatusCallback;
                            if (apkInstallStatusCallback7 != null) {
                                apkInstallStatusCallback7.onResult(16);
                                return;
                            }
                            return;
                        }
                        request.setVersionName(strOptString4);
                    }
                    ApkInstallStatusCallback apkInstallStatusCallback8 = apkInstallStatusCallback;
                    if (apkInstallStatusCallback8 != null) {
                        apkInstallStatusCallback8.onResult(this.a.LIZIZ(request));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.se.sho2.MicroApkManager$getApkAndRequestInfo$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e(r3.a.LIZIZ, e);
                    ApkInstallStatusCallback apkInstallStatusCallback9 = apkInstallStatusCallback;
                    if (apkInstallStatusCallback9 != null) {
                        apkInstallStatusCallback9.onResult(12);
                    }
                }
            }
        });
    }
}
