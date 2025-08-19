package com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp.MiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* loaded from: classes30.dex */
public class CommonDisablePageHandler extends DefaultAppbrandDisablePageHandler {
    public String LIZIZ;

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.DefaultAppbrandDisablePageHandler, com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.IAppbrandDisablePageHandler
    public final boolean canHandle(String str) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            str = URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.m.com197", "canh", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.LIZIZ = Uri.parse(str).getQueryParameter("other_open");
        return !TextUtils.isEmpty(r0);
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.DefaultAppbrandDisablePageHandler, com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.IAppbrandDisablePageHandler
    public final boolean LIZ(BdpAppContext bdpAppContext, Context context, String str) {
        IRouterDepend routerDepend;
        if (!LIZIZ(bdpAppContext) && (routerDepend = MiniAppService.inst().getRouterDepend()) != null) {
            routerDepend.handleAppbrandDisablePage(context, this.LIZIZ);
        }
        return true;
    }
}
