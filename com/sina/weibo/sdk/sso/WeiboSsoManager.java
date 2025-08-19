package com.sina.weibo.sdk.sso;

import X.C0HP6;
import X.C2221721Bqh;
import X.C2221761Bql;
import X.InterfaceC2221771Bqm;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.sina.weibo.sdk.utils.LogUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.weibo.ssosdk.WeiboSsoSdk;

/* loaded from: classes43.dex */
public final class WeiboSsoManager {
    public String aid;

    public static class Instance {
        public static final WeiboSsoManager instance = new WeiboSsoManager();
    }

    public WeiboSsoManager() {
    }

    public static synchronized WeiboSsoManager getInstance() {
        return Instance.instance;
    }

    private void initAid() {
        final WeiboSsoSdk weiboSsoSdk;
        try {
            WeiboSsoSdk weiboSsoSdk2 = WeiboSsoSdk.LJ;
            synchronized (WeiboSsoSdk.class) {
                if (WeiboSsoSdk.LJ == null) {
                    WeiboSsoSdk.LJ = new WeiboSsoSdk();
                }
                weiboSsoSdk = WeiboSsoSdk.LJ;
            }
            final InterfaceC2221771Bqm interfaceC2221771Bqm = new InterfaceC2221771Bqm() { // from class: com.sina.weibo.sdk.sso.WeiboSsoManager.1
                @Override // X.InterfaceC2221771Bqm
                public void handler(C2221761Bql c2221761Bql) {
                    if (c2221761Bql != null) {
                        WeiboSsoManager.this.aid = c2221761Bql.LIZ;
                    } else {
                        LogUtil.d("WeiboSsoManager", "VisitorLoginInfo is null.");
                    }
                }
            };
            C2221761Bql c2221761Bql = weiboSsoSdk.LIZJ;
            if (c2221761Bql != null && !TextUtils.isEmpty(c2221761Bql.LIZ) && !TextUtils.isEmpty(weiboSsoSdk.LIZJ.LIZIZ)) {
                interfaceC2221771Bqm.handler(weiboSsoSdk.LIZJ);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor().execute(new Runnable() { // from class: X.1Bqk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            weiboSsoSdk.LIZJ(1, "");
                        } catch (Exception unused) {
                        }
                        WeiboSsoSdk weiboSsoSdk3 = weiboSsoSdk;
                        if (weiboSsoSdk3.LIZJ == null) {
                            weiboSsoSdk3.LIZJ = new C2221761Bql();
                        }
                        interfaceC2221771Bqm.handler(weiboSsoSdk3.LIZJ);
                    }
                });
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            LogUtil.e("WeiboSsoManager", e.getMessage());
        }
    }

    public String getMfp(Context context) {
        return C0HP6.LJ(context);
    }

    public String getAid(Context context, String str) {
        LogUtil.d("WeiboSsoManager", "getAid()");
        if (TextUtils.isEmpty(this.aid)) {
            init(context, str);
        }
        return this.aid;
    }

    public void init(Context context, String str) {
        LogUtil.d("WeiboSsoManager", "init config");
        C2221721Bqh c2221721Bqh = new C2221721Bqh();
        c2221721Bqh.a = context.getApplicationContext();
        c2221721Bqh.b = str;
        c2221721Bqh.d = "1478195010";
        c2221721Bqh.e = "1000_0001";
        WeiboSsoSdk weiboSsoSdk = WeiboSsoSdk.LJ;
        synchronized (WeiboSsoSdk.class) {
            if (c2221721Bqh.LIZIZ() && WeiboSsoSdk.LJFF == null) {
                WeiboSsoSdk.LJFF = (C2221721Bqh) c2221721Bqh.clone();
            }
        }
        initAid();
    }
}
