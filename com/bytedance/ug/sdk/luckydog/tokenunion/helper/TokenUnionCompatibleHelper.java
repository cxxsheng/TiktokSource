package com.bytedance.ug.sdk.luckydog.tokenunion.helper;

import X.C461170Hw0;
import X.C461360HwJ;
import X.C461510HwY;
import X.C461590Hwg;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.tokenunion.dataunion.DataUnionSDK;
import com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionConfigManager;
import com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class TokenUnionCompatibleHelper {
    public volatile boolean LIZ;
    public volatile String LIZIZ = "";
    public volatile String LIZJ = "";
    public volatile String LIZLLL = "";
    public volatile String LJ = "";
    public Context LJFF;

    public static TokenUnionCompatibleHelper getInstance() {
        return C461360HwJ.LIZ;
    }

    public String getActBase() {
        if (!this.LIZ) {
            return "";
        }
        if (!TokenUnionManager.getInstance().LJ) {
            C461510HwY.LIZIZ("TokenUnionCompatibleHelper", "getActBase() 没有初始化，返回sp中的值");
            return this.LIZLLL;
        }
        TokenUnionHelper tokenUnionHelper = TokenUnionHelper.getInstance();
        if (tokenUnionHelper.LIZIZ == null) {
            return "";
        }
        return tokenUnionHelper.LIZIZ.LIZ;
    }

    public String getActData() {
        if (!this.LIZ) {
            return "";
        }
        if (!TokenUnionManager.getInstance().LJ) {
            C461510HwY.LIZIZ("TokenUnionCompatibleHelper", "getActData() 没有初始化，返回sp中的值");
            return this.LJ;
        }
        TokenUnionHelper tokenUnionHelper = TokenUnionHelper.getInstance();
        if (tokenUnionHelper.LIZIZ == null) {
            return "";
        }
        return tokenUnionHelper.LIZIZ.LIZIZ;
    }

    public final synchronized void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cleanData() on call; mIsInit = ");
        sb.append(this.LIZ);
        C461510HwY.LIZIZ("TokenUnionCompatibleHelper", StringBuilderCache.release(sb));
        if (!this.LIZ) {
            return;
        }
        this.LIZLLL = "";
        this.LJ = "";
        C461590Hwg.LIZ().LIZJ("compat_act_base", this.LIZLLL);
        C461590Hwg.LIZ().LIZJ("compat_act_data", this.LJ);
    }

    public String getActToken() {
        if (!this.LIZ) {
            return "";
        }
        if (!TokenUnionManager.getInstance().LJ) {
            C461510HwY.LIZIZ("TokenUnionCompatibleHelper", "getActToken() 没有初始化，从sp中直接取");
            return this.LIZJ;
        }
        final TokenUnionManager tokenUnionManager = TokenUnionManager.getInstance();
        if (!tokenUnionManager.LJ) {
            C461510HwY.LIZ("TokenUnionManager", "getDeviceToken() on call; 没有初始化 return");
        } else {
            String strLIZIZ = DataUnionSDK.LIZIZ(tokenUnionManager.LIZLLL());
            if (TextUtils.isEmpty(strLIZIZ) && !tokenUnionManager.LIZJ && tokenUnionManager.LIZLLL) {
                TokenUnionConfigManager.getInstance().LIZIZ(new Runnable() { // from class: X.0HwH
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TokenUnionManager tokenUnionManager2 = tokenUnionManager;
                        String strLIZJ = tokenUnionManager2.LIZJ(tokenUnionManager2.LIZLLL());
                        TokenUnionManager tokenUnionManager3 = tokenUnionManager;
                        tokenUnionManager3.LJFF(tokenUnionManager3.LIZLLL(), strLIZJ);
                    }
                });
            }
            if (strLIZIZ != null) {
                return strLIZIZ;
            }
        }
        return "";
    }

    public final synchronized void LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateActBase() on call; mIsInit = ");
        sb.append(this.LIZ);
        C461510HwY.LIZIZ("TokenUnionCompatibleHelper", StringBuilderCache.release(sb));
        if (!this.LIZ) {
            return;
        }
        if (!TextUtils.isEmpty(str) && !str.equals(this.LIZLLL)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateActBase() 执行更新； actBase = ");
            sb2.append(str);
            C461510HwY.LIZIZ("TokenUnionCompatibleHelper", StringBuilderCache.release(sb2));
            this.LIZLLL = str;
            C461590Hwg.LIZ().LIZJ("compat_act_base", this.LIZLLL);
        }
    }

    public final synchronized void LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateActData() on call; mIsInit = ");
        sb.append(this.LIZ);
        C461510HwY.LIZIZ("TokenUnionCompatibleHelper", StringBuilderCache.release(sb));
        if (!this.LIZ) {
            return;
        }
        if (!TextUtils.isEmpty(str) && !str.equals(this.LJ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateActData() 执行更新； actData = ");
            sb2.append(str);
            C461510HwY.LIZIZ("TokenUnionCompatibleHelper", StringBuilderCache.release(sb2));
            this.LJ = str;
            C461590Hwg.LIZ().LIZJ("compat_act_data", this.LJ);
        }
    }

    public final synchronized void LIZLLL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateActTokenKey() on call; mIsInit = ");
        sb.append(this.LIZ);
        C461510HwY.LIZIZ("TokenUnionCompatibleHelper", StringBuilderCache.release(sb));
        if (!this.LIZ) {
            return;
        }
        if (!TextUtils.isEmpty(str) && !str.equals(this.LIZIZ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateActTokenKey() 执行更新； newKey = ");
            sb2.append(str);
            C461510HwY.LIZIZ("TokenUnionCompatibleHelper", StringBuilderCache.release(sb2));
            this.LIZIZ = str;
            C461590Hwg.LIZ().LIZJ("compat_act_token_key", this.LIZIZ);
            this.LIZJ = C461170Hw0.LIZ(this.LJFF).LIZIZ(this.LIZIZ);
        }
    }
}
