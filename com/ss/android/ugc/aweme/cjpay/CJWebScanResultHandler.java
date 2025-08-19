package com.ss.android.ugc.aweme.cjpay;

import O.O;
import X.C1523090pd2;
import X.C1523100pd3;
import android.app.Activity;
import android.net.Uri;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.Constants;
import java.net.URI;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@ScanHandler(desc = "扫码进财经容器处理器：A、Z联扫码支付等", owner = "dengzhenyu@bytedance.com", priority = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, uri = {".*"})
/* loaded from: classes26.dex */
public final class CJWebScanResultHandler extends AbstractScanResultHandler {
    public static final C1523090pd2 Companion = new Object() { // from class: X.0pd2
    };
    public static final List<String> localWhiteList = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://pretran-test.tianquetech.com", "http://101.231.114.222:1010", "https://qr.95516.com", "https://yyfweb.postar.cn", "http://atu-pay-test.shouqianpay.com", "http://ceshi.jt0393.com", "http://fpmcs.suning.com", "http://fpmcsxgpre.cnsuning.com", "http://lgx.sx-xpay.com", "http://qrpay.icardpay.com", "http://web.duoyoucai.com.cn", "http://wifi.xiamenyifeng.com", "http://www.aiqiankeyun.com", "http://yunqufu.yunqufu.com", "https://api.xjmdpay.com", "https://catering.2b3.cn", "https://faas.mypays.cn", "https://hrpay.ehuirong.net", "https://hzscp.hkrt.cn", "https://mer.huishangshuju.com", "https://mq.hkrt.cn", "https://pay.jt0393.com", "https://pay.xadxwlkj.com", "https://payapi.bgywallet.com", "https://payapi.duoyoucai.com.cn", "https://qr.zhuduan.vip", "https://www.yunqufu.com", "https://wxopen.ljda.net", "https://xlink.91xft.cn", "https://qr.chinaums.com", "http://babazhixing.com", "http://dtbooking.superqj.com", "http://pay.zcmpark.com", "http://www.wzzhtc.cn", "https://api.icarcom.cn", "https://charger.superqj.com", "https://cszh.yrcbank.com", "https://gd.yrcbank.com", "https://lztc.yrcbank.com", "https://tcsf.yrcbank.com", "https://weixin.zjdybank.com", "https://wjc.yrcbank.com", "https://jhzf.hb96568.com", "https://epay.hxb.com.cn", "https://mf.jlpay.com", "https://mf-pre.jlpay.com", "http://cs.park.hnkgsy.com", "http://dtcustomer.bestonepay.com", "http://pay.qd-metro.com", "https://caixin.ke51.com", "https://ibsbjstar.ccb.com.cn", "https://pay.ythtc.com", "https://qr.shouqianba.com", "https://sjzcttc.cn", "https://sjzcttc.net", "https://ythtc.com", "https://qr.bankcomm.com", "http://cashier.yqszpay.com", "http://h5.qiuxin.tech", "http://hfq.dctpay.com", "https://h0.ink", "https://mbp.99bill.com", "https://pay.qiuxin.tech", "https://smartmgr.hentre.com", "https://up.Toplion.com.cn", "https://web.99bill.com", "https://q.lakala.com", "https://qr.haoshengyi365.com", "http://bill.catail.cn", "http://xxzf.umfintech.com", "http://nxt.nongxinyin.com", "http://nxy.nongxinyin.com", "https://nxt.nongxinyin.com", "https://nxy.nongxinyin.com", "https://pay.lnrcb.cn", "https://pay.lnrcc.com", "http://lpn.ebopark.com", "https://unpay.yianchong.com", "https://wx.ebopark.com", "https://b.pingan.com.cn", "http://qrcode.meituan.com", "https://api.jiajiepay.com", "https://front.neoby.com", "https://qr.dawanggu.cn", "https://qr.doufenle.com", "https://www.dawanggu.cn", "https://www.doufenle.com", "https://www.ifooji.com", "https://wx.jiajiepay.com", "https://pk.lhtc.top", "https://www.lhtc.top", "http://admin.duorou.ltd", "https://pretran.tianquetech.com", "https://syb.allinpay.com", "https://payx.jd.com", "https://cashier-api.mfe88.net", "https://dev-saas.mfe88.com", "https://island.mfe88.com", "https://mini.jindd.com.cn", "https://mpay-api.mfe88.net", "https://pay.huashangck.com", "https://saas.mfe88.com", "https://tcserver.jindd.com.cn", "https://www.mfhcd.com", "http://qwsd.zbcs.cibfintech.com", "https://ac.95516.com", "https://app-nxy.grgbanking.com", "https://braptml.pingan.com.cn", "https://gspay.gsbankchina.com", "https://gzuo2ospay.spdb.com.cn", "https://h5.xyphzhnp.com", "https://payapp.citicbank.com", "https://qpay.cibfintech.com", "https://qr-spay.cgbchina.com.cn", "https://qwsd.dev.cibfintech.com", "https://qwsd.sit.cibfintech.com", "https://qwsd.uat.cibfintech.com", "https://qwsdqpay.cib.com.cn", "https://spay.spdb.swiftpass.cn", "https://spay3.swiftpass.cn", "https://wftefapiao.gdrcu.com", "https://zjyw.hnnxs.com", "http://006.ngrok.jclinx.com", "http://app.datacn.org.cn", "http://public.api.datacn.org.cn", "http://s.appykt.com", "https://95516.yiqietong.com", "https://Charge.xiaoxing.info", "https://dmdpay.orange666.com", "https://jcpay.orange666.com", "https://orderapi.ems.com.cn", "https://tstpaysit.11185.cn", "https://tstpayuat.11185.cn", "https://u.mwpark.cn", "https://zypay.orange666.com", "http://cj.landeli.com", "http://ebopark.com", "http://keytop.cn", "http://ldldev2.landeli.com", "http://longchang.cdcitypark.com", "http://longchang.cdjtzhtc.com", "http://mp.ebopark.com", "http://vip0.szbmyu.com", "http://vip1.szbmyu.com", "http://www.ln1pay.com", "https://ldl.sovell.com", "https://msyd.gzmypay.com", "https://pass.sovell.com", "https://pay.xiaofubao.com", "https://unifiedpay.lsmart.wang", "https://wap.landeli.com", "https://wap.wash.ltd", "https://www.artstoneusa.com", "https://www.njtcjt.com", "https://wx.artstoneusa.com", "https://xjcjdx.mp.sinojy.cn", "https://ytc.zjxinai.com", "http://power.lvstar.net", "http://power1.lvstar.net"});

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "cj_web";
    }

    private final boolean checkUrlInBlackList(String str) {
        String baseUrl = getBaseUrl(str);
        if (baseUrl == null || StringsKt__StringsKt.isBlank(baseUrl)) {
            return false;
        }
        List<String> listLIZIZ = C1523100pd3.LIZ().LIZIZ();
        if ((listLIZIZ instanceof Collection) && listLIZIZ.isEmpty()) {
            return false;
        }
        Iterator<T> it = listLIZIZ.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next(), baseUrl)) {
                return true;
            }
        }
        return false;
    }

    private final String getBaseUrl(String str) {
        try {
            URI uri = new URI(str);
            new StringBuilder();
            return O.C(uri.getScheme(), "://", uri.getAuthority());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cjp.CJWebScanResultHandler", "getBaseUrl", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    private final boolean checkUrlInWhiteList(String str) {
        String baseUrl = getBaseUrl(str);
        if (baseUrl == null || StringsKt__StringsKt.isBlank(baseUrl)) {
            return false;
        }
        List<String> list = localWhiteList;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), baseUrl)) {
                    return true;
                }
            }
        }
        List<String> listLIZJ = C1523100pd3.LIZ().LIZJ();
        if ((listLIZJ instanceof Collection) && listLIZJ.isEmpty()) {
            return false;
        }
        Iterator<T> it2 = listLIZJ.iterator();
        while (it2.hasNext()) {
            if (Intrinsics.areEqual(it2.next(), baseUrl)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scanResult=");
        sb.append(scanResult);
        sb.append(", scanFrom =");
        sb.append(scanResult.LIZJ);
        aLogServiceLIZJ.i("CJWebScanResultHandler", StringBuilderCache.release(sb));
        String result = scanResult.getResult();
        if (result == null || result.length() == 0 || C1523100pd3.LIZ().LJI() == 0) {
            return false;
        }
        boolean zCheckUrlInBlackList = checkUrlInBlackList(result);
        ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("URL in black list: ");
        sb2.append(zCheckUrlInBlackList);
        aLogServiceLIZJ2.d("ScanResultHandler", StringBuilderCache.release(sb2));
        if (zCheckUrlInBlackList) {
            return false;
        }
        boolean zCheckUrlInWhiteList = checkUrlInWhiteList(result);
        ALogService aLogServiceLIZJ3 = CJHelper.LIZJ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("URL in white list: ");
        sb3.append(zCheckUrlInWhiteList);
        aLogServiceLIZJ3.d("ScanResultHandler", StringBuilderCache.release(sb3));
        if (!zCheckUrlInWhiteList) {
            return false;
        }
        String string = Uri.parse("aweme://webview").buildUpon().appendQueryParameter("url", result).appendQueryParameter("bid", "cjpay").appendQueryParameter("is_cj_web_scan", ProfileManager.VERSION).appendQueryParameter("clear_url_params", ProfileManager.VERSION).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            return false;
        }
        SmartRouter.buildRoute(topActivity, string).open();
        return true;
    }
}
