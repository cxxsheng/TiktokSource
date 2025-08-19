package com.bytedance.ug.sdk.luckydog.tokenunion.helper;

import X.C461370HwK;
import X.C461380HwL;
import X.C461440HwR;
import X.C461510HwY;
import X.C461590Hwg;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionConfigManager;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TokenUnionHelper {
    public volatile boolean LIZ;
    public volatile C461370HwK LIZIZ;
    public volatile String LIZJ;
    public volatile boolean LJ;
    public volatile boolean LIZLLL = true;
    public final Gson LJFF = new Gson();

    public static TokenUnionHelper getInstance() {
        return C461380HwL.LIZ;
    }

    public List<C461440HwR> getActivityInfoList() {
        if (this.LIZIZ == null) {
            return new ArrayList();
        }
        return this.LIZIZ.LIZJ;
    }

    public final synchronized void LIZIZ() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cleanCommonParams() on call; mCommonResp == null ? ");
        if (this.LIZIZ == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C461510HwY.LIZIZ("TokenUnionHelper", StringBuilderCache.release(sb));
        if (this.LIZ && this.LIZIZ != null) {
            this.LIZIZ.LIZ = "";
            this.LIZIZ.LIZIZ = "";
            this.LIZIZ.LIZJ = new ArrayList();
            this.LIZIZ.LIZLLL = false;
            this.LIZJ = "";
            C461590Hwg.LIZ().LIZJ("act_common", this.LIZJ);
            this.LJ = true;
            TokenUnionCompatibleHelper.getInstance().LIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0058 A[Catch: all -> 0x0075, TryCatch #0 {, blocks: (B:4:0x0003, B:8:0x001c, B:13:0x0054, B:15:0x0058, B:16:0x0066, B:18:0x006f, B:19:0x0071, B:12:0x0040, B:10:0x0030), top: B:25:0x0003, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006f A[Catch: all -> 0x0075, TryCatch #0 {, blocks: (B:4:0x0003, B:8:0x001c, B:13:0x0054, B:15:0x0058, B:16:0x0066, B:18:0x006f, B:19:0x0071, B:12:0x0040, B:10:0x0030), top: B:25:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZJ() {
        /*
            r5 = this;
            java.lang.String r0 = "initData() on call; mInitToken = "
            monitor-enter(r5)
            java.lang.String r2 = "TokenUnionHelper"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L75
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L75
            boolean r0 = r5.LIZ     // Catch: java.lang.Throwable -> L75
            r1.append(r0)     // Catch: java.lang.Throwable -> L75
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L75
            X.C461510HwY.LIZIZ(r2, r0)     // Catch: java.lang.Throwable -> L75
            boolean r0 = r5.LIZ     // Catch: java.lang.Throwable -> L75
            if (r0 == 0) goto L1c
            monitor-exit(r5)
            return
        L1c:
            X.0Hwg r1 = X.C461590Hwg.LIZ()     // Catch: java.lang.Throwable -> L75
            java.lang.String r0 = "act_common"
            java.lang.String r0 = r1.LIZIZ(r0)     // Catch: java.lang.Throwable -> L75
            r5.LIZJ = r0     // Catch: java.lang.Throwable -> L75
            java.lang.String r0 = r5.LIZJ     // Catch: java.lang.Throwable -> L75
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L75
            if (r0 != 0) goto L54
            com.google.gson.Gson r2 = r5.LJFF     // Catch: java.lang.Throwable -> L3f
            java.lang.String r1 = r5.LIZJ     // Catch: java.lang.Throwable -> L3f
            java.lang.Class<X.0HwK> r0 = X.C461370HwK.class
            java.lang.Object r0 = r2.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L3f
            X.0HwK r0 = (X.C461370HwK) r0     // Catch: java.lang.Throwable -> L3f
            r5.LIZIZ = r0     // Catch: java.lang.Throwable -> L3f
            goto L54
        L3f:
            r4 = move-exception
            java.lang.String r3 = "c.b.ug.sd.luc.tokenunion.h.TokenUnionHelper"
            java.lang.String r2 = "ind"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L75
            java.lang.String r1 = "TokenUnionHelper"
            java.lang.String r0 = r4.getLocalizedMessage()     // Catch: java.lang.Throwable -> L75
            X.C461510HwY.LIZIZ(r1, r0)     // Catch: java.lang.Throwable -> L75
        L54:
            X.0HwK r0 = r5.LIZIZ     // Catch: java.lang.Throwable -> L75
            if (r0 != 0) goto L66
            java.lang.String r1 = "TokenUnionHelper"
            java.lang.String r0 = "initTokenData(); initToken finish; data is null; 初始化完成，数据为空"
            X.C461510HwY.LIZIZ(r1, r0)     // Catch: java.lang.Throwable -> L75
            X.0HwK r0 = new X.0HwK     // Catch: java.lang.Throwable -> L75
            r0.<init>()     // Catch: java.lang.Throwable -> L75
            r5.LIZIZ = r0     // Catch: java.lang.Throwable -> L75
        L66:
            X.0HwK r0 = r5.LIZIZ     // Catch: java.lang.Throwable -> L75
            boolean r1 = LIZ(r0)     // Catch: java.lang.Throwable -> L75
            r0 = 1
            if (r1 != 0) goto L71
            r5.LJ = r0     // Catch: java.lang.Throwable -> L75
        L71:
            r5.LIZ = r0     // Catch: java.lang.Throwable -> L75
            monitor-exit(r5)
            return
        L75:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.tokenunion.helper.TokenUnionHelper.LIZJ():void");
    }

    public static boolean LIZ(C461370HwK c461370HwK) {
        if (c461370HwK != null) {
            if (TextUtils.isEmpty(c461370HwK.LIZ) && TextUtils.isEmpty(c461370HwK.LIZIZ)) {
                List<C461440HwR> list = c461370HwK.LIZJ;
                if (list == null || list.size() <= 0) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public final synchronized void LIZLLL(JSONObject jSONObject) {
        C461370HwK c461370HwK;
        C461510HwY.LIZIZ("TokenUnionHelper", "updateCommonData() on call; mInitToken = mInitToken " + this.LIZ + ", commonResp == null ?false");
        if (!this.LIZ) {
            return;
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        if (TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            return;
        }
        try {
            c461370HwK = (C461370HwK) this.LJFF.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C461370HwK.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.h.TokenUnionHelper", "updateActCommonData", "java/lang/Throwable", ProfileManager.VERSION);
            C461510HwY.LIZIZ("TokenUnionHelper", th.getLocalizedMessage());
            c461370HwK = null;
        }
        if (!LIZ(c461370HwK)) {
            C461510HwY.LIZ("TokenUnionHelper", "updateCommonData() 通参数据都为空，无效数据，返回return");
            return;
        }
        if (!TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString) && !strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.equals(this.LIZJ)) {
            C461510HwY.LIZIZ("TokenUnionHelper", "updateCommonData() 数据发生变化，执行更新数据。update data");
            this.LIZIZ = c461370HwK;
            this.LIZJ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            C461590Hwg.LIZ().LIZJ("act_common", this.LIZJ);
            C461510HwY.LIZIZ("TokenUnionHelper", "updateActCommonData() 执行兼容数据更新");
            TokenUnionCompatibleHelper.getInstance().LIZIZ(this.LIZIZ.LIZ);
            TokenUnionCompatibleHelper.getInstance().LIZJ(this.LIZIZ.LIZIZ);
        }
        if (this.LIZLLL) {
            TokenUnionConfigManager.getInstance().getClass();
            TokenUnionConfigManager.LIZLLL();
            this.LIZLLL = false;
        }
        if (this.LJ) {
            TokenUnionConfigManager.getInstance().getClass();
            TokenUnionConfigManager.LJI();
            this.LJ = false;
        }
    }
}
