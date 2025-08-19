package com.bytedance.ug.sdk.luckydog.tokenunion.manager;

import O.O;
import X.C461070Hvq;
import X.C461110Hvu;
import X.C461200Hw3;
import X.C461210Hw4;
import X.C461220Hw5;
import X.C461230Hw6;
import X.C461250Hw8;
import X.C461320HwF;
import X.C461350HwI;
import X.C461510HwY;
import X.C461590Hwg;
import X.InterfaceC461100Hvt;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.tokenunion.dataunion.DataUnionSDK;
import com.bytedance.ug.sdk.luckydog.tokenunion.dataunion.model.DataUnionStrategy;
import com.bytedance.ug.sdk.luckydog.tokenunion.helper.TokenUnionCompatibleHelper;
import com.bytedance.ug.sdk.luckydog.tokenunion.helper.TokenUnionHelper;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TokenUnionManager implements InterfaceC461100Hvt {
    public volatile boolean LIZ;
    public volatile boolean LIZIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;
    public volatile boolean LJ;
    public volatile C461320HwF LJFF;
    public volatile String LJI;
    public Context LJII;
    public volatile JSONObject LJIIIIZZ;
    public volatile boolean LJIIIZ;
    public final Gson LJIIJ = new Gson();

    public static TokenUnionManager getInstance() {
        return C461350HwI.LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZLLL() {
        /*
            r3 = this;
            boolean r0 = r3.LIZ
            java.lang.String r1 = ""
            if (r0 == 0) goto L16
            X.0HwF r0 = r3.LJFF
            if (r0 == 0) goto L16
            X.0HwF r0 = r3.LJFF
            java.lang.String r2 = r0.LIZLLL()
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L17
        L16:
            r2 = r1
        L17:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L1e
            return r1
        L1e:
            com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionConfigManager r0 = com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionConfigManager.getInstance()
            boolean r0 = r0.LIZLLL
            if (r0 == 0) goto L36
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "boe_"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L36:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionManager.LIZLLL():java.lang.String");
    }

    public final void LJIIIIZZ() {
        if (this.LJFF != null && this.LJFF.LJFF()) {
            TokenUnionConfigManager.getInstance().LIZIZ(new Runnable() { // from class: X.0HwE
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:7:0x002d  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r5 = this;
                        java.lang.StringBuilder r0 = new java.lang.StringBuilder
                        r0.<init>()
                        java.lang.StringBuilder r0 = new java.lang.StringBuilder
                        r0.<init>()
                        com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionConfigManager r0 = com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionConfigManager.getInstance()
                        com.bytedance.ug.sdk.luckydog.tokenunion.api.ITokenUnionDepend r0 = r0.LIZ
                        if (r0 == 0) goto L2d
                        java.lang.String r1 = r0.getHost()
                        boolean r0 = android.text.TextUtils.isEmpty(r1)
                        if (r0 != 0) goto L2d
                    L1c:
                        java.lang.String r0 = "/luckycat/activity/refresh_act_id/"
                        java.lang.String r0 = O.O.C(r1, r0)
                        java.lang.String r1 = X.C602302Gk.LIZ(r0)
                        java.lang.String r0 = "?need_token_params=1"
                        java.lang.String r0 = O.O.C(r1, r0)
                        goto L30
                    L2d:
                        java.lang.String r1 = "https://polaris.zijieapi.com"
                        goto L1c
                    L30:
                        X.C461390HwM.LIZ(r0)     // Catch: java.lang.Throwable -> L34
                        goto L4b
                    L34:
                        r4 = move-exception
                        java.lang.String r3 = "c.b.ug.sd.luc.tokenunion.man.TokenUnionManager$6"
                        java.lang.String r2 = "ru"
                        java.lang.String r1 = "java/lang/Throwable"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                        java.lang.String r1 = "TokenUnionManager"
                        java.lang.String r0 = r4.getMessage()
                        X.C461510HwY.LIZIZ(r1, r0)
                        return
                    L4b:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC461310HwE.run():void");
                }
            });
        } else {
            C461510HwY.LIZIZ("TokenUnionManager", "refreshActHash() on call; refreshActHash is false; return");
        }
    }

    public String getDeviceTokenLocal() {
        if (!this.LJ) {
            C461510HwY.LIZ("TokenUnionManager", "getLocalDeviceToken() on call; 没有初始化 return");
            return "";
        }
        String strLIZIZ = DataUnionSDK.LIZIZ(LIZLLL());
        if (TextUtils.isEmpty(strLIZIZ)) {
            C461510HwY.LIZ("TokenUnionManager", "getLocalDeviceToken() local token为空，返回空");
            return "";
        }
        return strLIZIZ;
    }

    public final synchronized void LJI() {
        C461510HwY.LIZIZ("TokenUnionManager", "initDeviceIdInner() on call;");
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        this.LJI = C461250Hw8.LIZJ(this.LJIIIIZZ);
        if (!TextUtils.isEmpty(this.LJI)) {
            C461510HwY.LIZIZ("TokenUnionManager", "initDeviceIdInner() 从pendingAppSettings里面获取到configBean，进行存储");
            C461590Hwg.LIZ().LIZJ("config_bean", this.LJI);
        } else {
            this.LJI = C461590Hwg.LIZ().LIZIZ("config_bean");
        }
        if (!TextUtils.isEmpty(this.LJI)) {
            try {
                this.LJFF = (C461320HwF) this.LJIIJ.fromJson(this.LJI, C461320HwF.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.man.TokenUnionManager", "initDeviceIdInner", "java/lang/Throwable", ProfileManager.VERSION);
                C461510HwY.LIZIZ("TokenUnionManager", th.getLocalizedMessage());
            }
            LJII();
            LJ();
        }
    }

    public final synchronized void LJII() {
        if (this.LJ) {
            return;
        }
        if (this.LJFF != null && this.LJFF.LJ() && !TextUtils.isEmpty(this.LJFF.LIZLLL())) {
            C461510HwY.LIZIZ("TokenUnionManager", "initToken(); 进行处理");
            C461230Hw6 c461230Hw6 = new C461230Hw6();
            c461230Hw6.LIZ.LIZIZ = C461250Hw8.LIZ(this.LJFF.LIZ());
            c461230Hw6.LIZ.LIZ = C461250Hw8.LIZLLL(this.LJFF.LIZJ(), false);
            TokenUnionConfigManager.getInstance();
            c461230Hw6.LIZ.getClass();
            TokenUnionConfigManager.getInstance();
            c461230Hw6.LIZ.getClass();
            DataUnionSDK.LIZJ(this.LJII, c461230Hw6.LIZ);
            TokenUnionHelper.getInstance().LIZJ();
            this.LJ = true;
            return;
        }
        C461510HwY.LIZ("TokenUnionManager", "initToken() passportData参数错误，开关没开，或者validKey为空; 需要等待appSettings传入开关配置");
    }

    public final synchronized void LJ() {
        if (this.LJFF != null && this.LJFF.LJ() && !TextUtils.isEmpty(LIZLLL())) {
            String strLIZLLL = LIZLLL();
            TokenUnionCompatibleHelper tokenUnionCompatibleHelper = TokenUnionCompatibleHelper.getInstance();
            String str = "";
            if (this.LIZ && this.LJFF != null) {
                String strLIZLLL2 = this.LJFF.LIZLLL();
                if (!TextUtils.isEmpty(strLIZLLL2)) {
                    str = strLIZLLL2;
                }
            }
            tokenUnionCompatibleHelper.LIZLLL(str);
            String strLIZIZ = DataUnionSDK.LIZIZ(strLIZLLL);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleToken() on call; key = ");
            sb.append(strLIZLLL);
            sb.append(", token = ");
            sb.append(strLIZIZ);
            C461510HwY.LIZIZ("TokenUnionManager", StringBuilderCache.release(sb));
            if (TextUtils.isEmpty(strLIZIZ)) {
                DataUnionSDK.LIZ(strLIZLLL, this);
                C461510HwY.LIZIZ("TokenUnionManager", "handleToken() 当前本地sp里面没有token，执行网络请求取token");
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("handleToken() 从本地sp里面拿到token了，token = ");
                sb2.append(strLIZIZ);
                C461510HwY.LIZIZ("TokenUnionManager", StringBuilderCache.release(sb2));
                TokenUnionConfigManager.getInstance().getClass();
                TokenUnionConfigManager.LJFF(false);
                LJIIIIZZ();
                this.LIZLLL = true;
            }
            C461070Hvq.LIZ(C461250Hw8.LIZLLL(this.LJFF.LIZIZ(), TokenUnionConfigManager.getInstance().LIZLLL));
            return;
        }
        C461510HwY.LIZ("TokenUnionManager", "handleToken() passportData参数错误，开关没开，或者validKey为空; 需要等待appSettings传入开关配置");
    }

    public final synchronized void LIZIZ(JSONObject jSONObject) {
        C461510HwY.LIZIZ("TokenUnionManager", "doAppSettingsUpdate is called");
        if (jSONObject != null) {
            String strLIZJ = C461250Hw8.LIZJ(jSONObject);
            if (!TextUtils.isEmpty(strLIZJ) && !strLIZJ.equals(this.LJI)) {
                try {
                    C461320HwF c461320HwF = (C461320HwF) this.LJIIJ.fromJson(strLIZJ, C461320HwF.class);
                    if (c461320HwF != null && !TextUtils.isEmpty(c461320HwF.LIZLLL())) {
                        C461510HwY.LIZIZ("TokenUnionManager", O.C("doAppSettingsUpdate() 配置数据发生变化，curConfig = ", this.LJI, ", newConfig = ", strLIZJ));
                        String strLIZLLL = LIZLLL();
                        this.LJI = strLIZJ;
                        this.LJFF = c461320HwF;
                        C461590Hwg.LIZ().LIZJ("config_bean", this.LJI);
                        if (!this.LJ) {
                            C461510HwY.LIZIZ("TokenUnionManager", O.C("doAppSettingsUpdate(); 没有初始化，执行初始化token操作，curKey = ", strLIZLLL, ", newKey = ", c461320HwF.LIZLLL()));
                            LJII();
                            LJ();
                        } else if (!c461320HwF.LIZLLL().equals(strLIZLLL)) {
                            C461510HwY.LIZIZ("TokenUnionManager", O.C("doAppSettingsUpdate(); key发生变化 handleToken()； curKey = ", strLIZLLL, ", key = ", c461320HwF.LIZLLL()));
                            LJ();
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.man.TokenUnionManager", "doAppSettingsUpdate", "java/lang/Throwable", ProfileManager.VERSION);
                    C461510HwY.LIZIZ("TokenUnionManager", th.getLocalizedMessage());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized java.lang.String LIZJ(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionManager.LIZJ(java.lang.String):java.lang.String");
    }

    @Override // X.InterfaceC461100Hvt
    public final synchronized void LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDataUnion() on call; key = ");
        sb.append(str);
        sb.append("; value = ");
        sb.append(str2);
        C461510HwY.LIZIZ("TokenUnionManager", StringBuilderCache.release(sb));
        if (this.LJFF == null) {
            C461510HwY.LIZ("TokenUnionManager", "onDataUnion() on call; mConfigBean is null, return;");
            return;
        }
        String strLIZLLL = LIZLLL();
        if (!strLIZLLL.equals(str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onDataUnion() validKey != key; return; validKey = ");
            sb2.append(strLIZLLL);
            sb2.append(", key = ");
            sb2.append(str);
            C461510HwY.LIZIZ("TokenUnionManager", StringBuilderCache.release(sb2));
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            String strLIZJ = LIZJ(str);
            this.LIZLLL = true;
            LJFF(str, strLIZJ);
        } else {
            LJIIIIZZ();
            TokenUnionConfigManager.getInstance().getClass();
            TokenUnionConfigManager.LJFF(true);
        }
    }

    public final void LJFF(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            C461210Hw4 c461210Hw4 = C461220Hw5.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setUnionValue() on call; key = ");
            sb.append(str);
            sb.append("; value = ");
            sb.append(str2);
            sb.append("; mInit = ");
            sb.append(c461210Hw4.LIZIZ);
            C461510HwY.LIZIZ("DataUnionManager", StringBuilderCache.release(sb));
            if (c461210Hw4.LIZIZ && !TextUtils.isEmpty(str)) {
                C461200Hw3.LIZ.LIZLLL(str, str2);
            }
            C461110Hvu.onDataUnionEvent(str, str2, "net", DataUnionStrategy.UNION_DEFAULT);
            TokenUnionConfigManager.getInstance().getClass();
            TokenUnionConfigManager.LJFF(true);
            LJIIIIZZ();
        }
    }
}
