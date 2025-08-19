package com.bytedance.bdp.app.miniapp.se.contextservice.auth;

import X.C0JIZ;
import X.C487680Ixf;
import X.C493860JIf;
import X.C493870JIg;
import X.C493880JIh;
import X.C493890JIi;
import X.C493900JIj;
import X.InterfaceC487050Iwe;
import android.content.Context;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import com.bytedance.bdp.appbase.netapi.base.RequestCallback;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class AuthContextService extends ContextService<BdpAppContext> {
    public static final C493890JIi Companion = new Object() { // from class: X.0JIi
    };
    public final String a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthContextService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "AuthContextService";
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0JIc] */
    public final void authPreCheckRequest(String str, final boolean z, final C0JIZ c0jiz) {
        final C493870JIg c493870JIg = new C493870JIg(getAppContext());
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        final C493880JIh c493880JIh = new C493880JIh(new C493900JIj(appId, str));
        final ?? r3 = new RequestCallback<C493860JIf>() { // from class: X.0JIc
            @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
            public final void onResult(NetResult<C493860JIf> result) {
                C493850JIe c493850JIe;
                Long l;
                C493850JIe c493850JIe2;
                String str2;
                String str3;
                C493850JIe c493850JIe3;
                Intrinsics.checkNotNullParameter(result, "result");
                C493860JIf c493860JIf = result.data;
                String str4 = null;
                if (c493860JIf != null && (c493850JIe = c493860JIf.LIZ) != null) {
                    if (c493850JIe.LIZ) {
                        C0JIZ c0jiz2 = c0jiz;
                        if (c0jiz2 != null) {
                            c0jiz2.LIZ(new C487680Ixf(0, null, null));
                            return;
                        }
                        return;
                    }
                    if (z && (str2 = c493850JIe.LIZIZ) != null && str2.length() > 0) {
                        ToastUtils toastUtils = ToastUtils.INSTANCE;
                        Context applicationContext = this.getAppContext().getApplicationContext().getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "appContext.applicationContext.applicationContext");
                        C493860JIf c493860JIf2 = result.data;
                        if (c493860JIf2 == null || (c493850JIe3 = c493860JIf2.LIZ) == null || (str3 = c493850JIe3.LIZIZ) == null) {
                            str3 = "";
                        }
                        toastUtils.showToast(applicationContext, str3, 0);
                    }
                    C0JIZ c0jiz3 = c0jiz;
                    if (c0jiz3 == null) {
                        return;
                    }
                    C493860JIf c493860JIf3 = result.data;
                    if (c493860JIf3 != null && (c493850JIe2 = c493860JIf3.LIZ) != null) {
                        l = c493850JIe2.LIZJ;
                    } else {
                        l = null;
                        if (c493860JIf3 != null) {
                        }
                        c0jiz3.LIZ(new C487680Ixf(3, l, str4));
                        return;
                    }
                    C493850JIe c493850JIe4 = c493860JIf3.LIZ;
                    if (c493850JIe4 != null) {
                        str4 = c493850JIe4.LIZLLL;
                    }
                    c0jiz3.LIZ(new C487680Ixf(3, l, str4));
                    return;
                }
                C0JIZ c0jiz4 = c0jiz;
                if (c0jiz4 != null) {
                    c0jiz4.LIZ(new C487680Ixf(2, null, null));
                }
            }
        };
        final ReqInfoCollect reqInfoCollect = new ReqInfoCollect("AuthPreCheck");
        c493870JIg.stageCreate(reqInfoCollect);
        Runnable runnable = new Runnable() { // from class: X.0JIb
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0077 A[Catch: all -> 0x016f, LOOP:0: B:14:0x0071->B:16:0x0077, LOOP_END, TryCatch #1 {all -> 0x016f, blocks: (B:3:0x0007, B:6:0x0024, B:11:0x0042, B:12:0x0057, B:13:0x0058, B:14:0x0071, B:16:0x0077, B:17:0x008d, B:19:0x00f2, B:21:0x0103, B:22:0x0136, B:23:0x0150, B:26:0x015d, B:7:0x0035), top: B:36:0x0007 }] */
            /* JADX WARN: Removed duplicated region for block: B:19:0x00f2 A[Catch: all -> 0x016f, TryCatch #1 {all -> 0x016f, blocks: (B:3:0x0007, B:6:0x0024, B:11:0x0042, B:12:0x0057, B:13:0x0058, B:14:0x0071, B:16:0x0077, B:17:0x008d, B:19:0x00f2, B:21:0x0103, B:22:0x0136, B:23:0x0150, B:26:0x015d, B:7:0x0035), top: B:36:0x0007 }] */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0150 A[Catch: all -> 0x016f, TryCatch #1 {all -> 0x016f, blocks: (B:3:0x0007, B:6:0x0024, B:11:0x0042, B:12:0x0057, B:13:0x0058, B:14:0x0071, B:16:0x0077, B:17:0x008d, B:19:0x00f2, B:21:0x0103, B:22:0x0136, B:23:0x0150, B:26:0x015d, B:7:0x0035), top: B:36:0x0007 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 420
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC493820JIb.run():void");
            }
        };
        BdpTask.Builder builderBuildTask = c493870JIg.buildTask("AuthPreCheck");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
        }
        builderBuildTask.lifecycleOnlyDestroy(c493870JIg.LIZ);
        builderBuildTask.onIO();
        builderBuildTask.runnable(runnable);
        builderBuildTask.start();
    }

    public final void authPreCheck(final String apiName, boolean z, final boolean z2, final C0JIZ c0jiz) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_business_account_check");
        if (settings != null && settings.optBoolean("open")) {
            if (z) {
                UserInfoManager userInfoManager = (UserInfoManager) getAppContext().getService(UserInfoManager.class);
                if (!userInfoManager.isLogin()) {
                    userInfoManager.requestLoginHostClient(new InterfaceC487050Iwe() { // from class: X.0JIa
                        @Override // X.InterfaceC487050Iwe
                        public final void LIZJ() {
                        }

                        @Override // X.InterfaceC487050Iwe
                        public final void onLoginUnSupport() {
                            C0JIZ c0jiz2 = c0jiz;
                            if (c0jiz2 != null) {
                                c0jiz2.LIZ(new C487680Ixf(1, null, null));
                            }
                        }

                        @Override // X.InterfaceC487050Iwe
                        public final void onLoginWhenBackground() {
                            C0JIZ c0jiz2 = c0jiz;
                            if (c0jiz2 != null) {
                                c0jiz2.LIZ(new C487680Ixf(1, null, null));
                            }
                        }

                        @Override // X.InterfaceC487050Iwe
                        public final void onLoginFail(String str) {
                            C0JIZ c0jiz2 = c0jiz;
                            if (c0jiz2 != null) {
                                c0jiz2.LIZ(new C487680Ixf(1, null, null));
                            }
                        }

                        @Override // X.InterfaceC487050Iwe
                        public final void onLoginSuccess(BdpUserInfo userInfo) {
                            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                            this.LIZ.authPreCheckRequest(apiName, z2, c0jiz);
                        }
                    }, null, null);
                    return;
                }
            }
            authPreCheckRequest(apiName, z2, c0jiz);
            return;
        }
        BdpLogger.i(this.a, "settings close");
        if (c0jiz != null) {
            c0jiz.LIZ(new C487680Ixf(0, null, null));
        }
    }
}
