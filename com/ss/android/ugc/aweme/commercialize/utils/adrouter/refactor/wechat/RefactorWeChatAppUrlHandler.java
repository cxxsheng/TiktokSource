package com.ss.android.ugc.aweme.commercialize.utils.adrouter.refactor.wechat;

import X.C12VK;
import X.C12VM;
import X.C12VO;
import X.C12VQ;
import X.C1558850qYi;
import X.C19808012Vf;
import X.C19808212Vh;
import X.C19809712Vw;
import X.C21403318ii;
import X.C21403418ij;
import android.content.Context;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.wechat.WeChatMiniAppInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class RefactorWeChatAppUrlHandler extends AbsAdRouterHandler {
    public WeChatMiniAppInfo LJJLIIIJJI;

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
    public final String LJI() {
        return "wechat";
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
    public final void LIZIZ() {
        Context contextLJFF = LJFF();
        if (contextLJFF == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(contextLJFF, contextLJFF.getString(R.string.__res_0x7f11634c), 0));
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean LIZ() throws JSONException {
        String userName;
        String str;
        String path;
        Aweme awemeLIZLLL;
        C19808212Vh c19808212Vh = new C19808212Vh(0);
        c19808212Vh.LIZJ = LJ();
        String str2 = this.LIZIZ.LJ.LIZ;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c19808212Vh.LIZ = str2;
        c19808212Vh.LIZIZ = this.LIZIZ.LJ.LIZIZ;
        ALambdaS862S0100000_31 aLambdaS862S0100000_31 = new ALambdaS862S0100000_31(this, 353);
        Long lValueOf = null;
        AwemeRawAd awemeRawAdLIZIZ = null;
        if (this.LJJLIIIJJI != null && (awemeLIZLLL = LIZLLL()) != null && AwemeRawAdExtensions.LIZIZ(awemeLIZLLL) != null) {
            Context contextLJFF = LJFF();
            Aweme awemeLIZLLL2 = LIZLLL();
            if (awemeLIZLLL2 != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL2);
            }
            return C19808012Vf.LIZJ(contextLJFF, c19808212Vh, awemeRawAdLIZIZ, this.LJJLIIIJJI, new ALambdaS870S0100000_39((Function0) aLambdaS862S0100000_31, (Function0<Unit>) 486));
        }
        C12VM c12vm = new C12VM();
        c12vm.LJII = this.LIZIZ.LIZ.LIZJ;
        WeChatMiniAppInfo weChatMiniAppInfo = this.LJJLIIIJJI;
        String str3 = "";
        if (weChatMiniAppInfo == null || (userName = weChatMiniAppInfo.getUserName()) == null) {
            userName = "";
        }
        c12vm.LJIIIIZZ = userName;
        WeChatMiniAppInfo weChatMiniAppInfo2 = this.LJJLIIIJJI;
        if (weChatMiniAppInfo2 != null && (path = weChatMiniAppInfo2.getPath()) != null) {
            str3 = path;
        }
        c12vm.LJIIIZ = str3;
        C12VO c12vo = new C12VO();
        C1558850qYi c1558850qYi = this.LIZIZ.LIZ;
        c12vo.LIZ.LIZIZ = c1558850qYi.LIZIZ;
        c12vo.LJFF(c1558850qYi.LIZJ);
        c12vo.LIZ.LJIIJJI = c12vm;
        C12VK c12vkLIZ = c12vo.LIZ();
        C12VQ c12vq = new C12VQ();
        c12vq.LIZ.LIZLLL = this.LIZIZ.LJ.LIZ;
        JSONObject jSONObject = new JSONObject();
        Map<String, C21403318ii> map = C21403418ij.LIZ;
        WeChatMiniAppInfo weChatMiniAppInfo3 = this.LJJLIIIJJI;
        if (weChatMiniAppInfo3 != null) {
            lValueOf = Long.valueOf(weChatMiniAppInfo3.getCid());
        }
        C21403318ii c21403318ii = (C21403318ii) ((LinkedHashMap) map).get(String.valueOf(lValueOf));
        if (c21403318ii != null && (str = c21403318ii.LJIJ) != null) {
            jSONObject.put("card_name", str);
        }
        c12vq.LIZ.LJII = jSONObject;
        return C19808012Vf.LJ(LJFF(), c12vkLIZ, c12vq.LIZ(), aLambdaS862S0100000_31);
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean canHandle() {
        boolean booleanValue;
        WeChatMiniAppInfo weChatMiniAppInfo;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("we_chat_handler_opt", true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.set.wec2", "gena", "java/lang/Exception", ProfileManager.VERSION);
            booleanValue = true;
        }
        String wcMiniAppSdkUrl = null;
        if (booleanValue) {
            WeChatMiniAppInfo weChatMiniAppInfo2 = this.LIZIZ.LJII.LIZIZ;
            if (weChatMiniAppInfo2 == null) {
                Aweme awemeLIZLLL = LIZLLL();
                if (awemeLIZLLL != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL)) != null) {
                    weChatMiniAppInfo2 = awemeRawAdLIZIZ2.getWeChatMiniAppInfo();
                } else {
                    weChatMiniAppInfo2 = null;
                }
            }
            this.LJJLIIIJJI = weChatMiniAppInfo2;
            if (weChatMiniAppInfo2 != null) {
                LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
                if (!loaderUtil.isNotNullOrEmpty(weChatMiniAppInfo2.getUserName())) {
                    WeChatMiniAppInfo weChatMiniAppInfo3 = this.LJJLIIIJJI;
                    if (weChatMiniAppInfo3 != null) {
                        wcMiniAppSdkUrl = weChatMiniAppInfo3.getWcMiniAppSdkUrl();
                    }
                    if (!loaderUtil.isNotNullOrEmpty(wcMiniAppSdkUrl)) {
                        return false;
                    }
                }
                if (C19809712Vw.LIZ(LJFF())) {
                    return true;
                }
                return false;
            }
            return false;
        }
        Aweme awemeLIZLLL2 = LIZLLL();
        if (awemeLIZLLL2 == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL2)) == null || (weChatMiniAppInfo = awemeRawAdLIZIZ.getWeChatMiniAppInfo()) == null) {
            weChatMiniAppInfo = this.LIZIZ.LJII.LIZIZ;
        }
        this.LJJLIIIJJI = weChatMiniAppInfo;
        if (weChatMiniAppInfo != null) {
            LoaderUtil loaderUtil2 = LoaderUtil.INSTANCE;
            if (!loaderUtil2.isNotNullOrEmpty(weChatMiniAppInfo.getUserName())) {
                WeChatMiniAppInfo weChatMiniAppInfo4 = this.LJJLIIIJJI;
                if (weChatMiniAppInfo4 != null) {
                    wcMiniAppSdkUrl = weChatMiniAppInfo4.getWcMiniAppSdkUrl();
                }
                if (!loaderUtil2.isNotNullOrEmpty(wcMiniAppSdkUrl)) {
                    return false;
                }
            }
            if (C19809712Vw.LIZ(LJFF())) {
                return true;
            }
            return false;
        }
        return false;
    }
}
