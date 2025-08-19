package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.wechat.WeChatMiniAppInfo;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class bullet_Creator_openAdPage {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0qo1
            public final String a;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                this.a = "openAdPage";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Context contextLIZJ;
                Object objCreateFailure;
                Object objCreateFailure2;
                C1673740tY1 c1673740tY1LIZ;
                C1673830tYA<Object> c1673830tYA;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                C1569040qp9 c1569040qp9 = (C1569040qp9) getContextProviderFactory().provideInstance(C1569040qp9.class);
                if (c1569040qp9 != null && (contextLIZJ = c1569040qp9.LIZJ()) != null) {
                    String strOptString = params.optString("web_url");
                    String strOptString2 = params.optString("web_title");
                    String strOptString3 = params.optString("lynx_url");
                    String strOptString4 = params.optString("open_url");
                    try {
                        objCreateFailure = (WeChatMiniAppInfo) GsonUtil.fromJson(params.optString("wechat_mp_info"), WeChatMiniAppInfo.class);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.lok.xbr2.xbr3.ope51", "h", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    WeChatMiniAppInfo weChatMiniAppInfo = (WeChatMiniAppInfo) objCreateFailure;
                    String strOptString5 = params.optString("mp_url");
                    try {
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.exp1.WeChatMiniAppJsbOptSettings", "gena", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (SettingsManager.getInstance().getBooleanValue("we_chat_mini_app_jsb_opt", true)) {
                        if (((strOptString != null && strOptString.length() != 0) || ((strOptString4 != null && strOptString4.length() != 0) || ((strOptString3 != null && strOptString3.length() != 0) || (strOptString5 != null && strOptString5.length() != 0)))) && weChatMiniAppInfo == null) {
                            weChatMiniAppInfo = new WeChatMiniAppInfo();
                        }
                    }
                    try {
                        objCreateFailure2 = (C1566330qkm) GsonUtil.fromJson(params.optString("log_data"), C1566330qkm.class);
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com1.f.lok.xbr2.xbr3.ope51", "h", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure2)) {
                        objCreateFailure2 = null;
                    }
                    if (AdOpenUtilsService.LIZ().LJJIJIIJIL(contextLIZJ, c1569040qp9.LIZIZ(), weChatMiniAppInfo, strOptString4, strOptString5, strOptString3, strOptString, 38, (C1566330qkm) objCreateFailure2, 1, params.optJSONObject("arrange_method_weights"), strOptString2)) {
                        if (CommonAdDataBaseUtils.LJJJZ(c1569040qp9.LIZIZ()) && (c1673740tY1LIZ = C08OV.LIZ(c1569040qp9.LIZLLL(), 6)) != null && (c1673830tYA = c1673740tY1LIZ.o) != null) {
                            c1673830tYA.setValue(null);
                        }
                        iReturn.onSuccess("success");
                        return;
                    }
                    iReturn.onFailed(1, "cannot open any page");
                    return;
                }
                iReturn.onFailed(1, "has not initialized context");
            }
        };
    }
}
