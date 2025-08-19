package com.ss.android.ugc.aweme.miniapp.webviewpage.independent.jsbridge;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.webkit.WebView;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp.webviewpage.independent.openid.OpenIdRequester;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class FeedBackJsBridge {
    public final Activity LIZ;
    public final Intent LIZIZ;
    public final WebView LIZJ;
    public final SchemaInfo LIZLLL;
    public final OpenIdRequester LJ;
    public final String LJFF;

    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public FeedBackJsBridge(Activity mActivity, Intent mIntent, WebView webView) throws ReqParamError {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(mIntent, "mIntent");
        this.LIZ = mActivity;
        this.LIZIZ = mIntent;
        this.LIZJ = webView;
        String stringExtra = mIntent.getStringExtra("schema");
        stringExtra = (stringExtra == null || !(StringsKt__StringsKt.isBlank(stringExtra) ^ true)) ? String.valueOf(mIntent.getData()) : stringExtra;
        this.LIZLLL = SchemaInfo.Companion.parse(stringExtra);
        try {
            this.LJFF = Uri.parse(stringExtra).getQueryParameter("group_id");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.web5.ind.j.fee14", "<i", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("FeedBackJsBridge", "init", e);
        }
        String stringExtra2 = this.LIZIZ.getStringExtra(Constants.APP_ID);
        stringExtra2 = stringExtra2 == null ? "" : stringExtra2;
        BdpUserInfo userInfo = ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getUserInfo(stringExtra2);
        if (userInfo != null) {
            OpenIdRequester openIdRequester = new OpenIdRequester(stringExtra2, userInfo);
            openIdRequester.LIZIZ();
            this.LJ = openIdRequester;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0213  */
    @android.webkit.JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String invoke(java.lang.String r27, java.lang.String r28, int r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp.webviewpage.independent.jsbridge.FeedBackJsBridge.invoke(java.lang.String, java.lang.String, int):java.lang.String");
    }

    public final void LIZ(boolean z, String str, int i, int i2, JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        if (!z) {
            try {
                jSONObject.putOpt(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
                jSONObject.putOpt("errNo", Integer.valueOf(i2));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.web5.ind.j.fee14", "choimcalms", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("FeedBackJsBridge", e);
            }
        } else {
            try {
                jSONObject.putOpt(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
                jSONObject.putOpt("tempFilePaths", jSONArray);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.m.web5.ind.j.fee14", "choimcalms", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("FeedBackJsBridge", e2);
            }
        }
        final String str2 = "javascript:invokeHandler(" + i + ", " + jSONObject + ')';
        WebView webView = this.LIZJ;
        if (webView != null) {
            TimonTransmit.android_view_View_post(webView, new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.webviewpage.independent.jsbridge.FeedBackJsBridge$evaluateJS$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ.evaluateJavascript(str2, null);
                }
            });
        }
    }
}
