package com.minigame.merge.miniapp.manager;

import X.C0IZ9;
import X.C0JJ3;
import X.C473260IaP;
import X.C482810Ipo;
import X.C483500Iqv;
import X.C485620IuL;
import X.C486620Ivx;
import X.C486640Ivz;
import X.C487080Iwh;
import X.InterfaceC478510Iis;
import X.InterfaceC486890IwO;
import X.InterfaceC487020Iwb;
import X.InterfaceC487060Iwf;
import X.InterfaceC487070Iwg;
import X.SharedPreferencesC490270J4k;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.byted.mgl.merge.service.api.host.BdpGameAccountService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpBindPhoneNumberCallback;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.account.AccountService;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.LoginMiniAppModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.LoginMiniAppParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.minigame.merge.miniapphost.game.IGameModuleManagerService;
import com.tt.miniapphost.AppBrandLogger;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class UserInfoManager extends ContextService<BdpAppContext> {
    public static final C487080Iwh Companion = new Object() { // from class: X.0Iwh
    };
    public final UserInfoRequester a;
    public Pair<String, ? extends C0JJ3> b;
    public boolean c;
    public String d;
    public final GroupConfig e;

    public void getServerUserInfo(BdpPermission permission, boolean z, boolean z2, boolean z3, boolean z4, SimpleDataFetchListener<AccountService.ServerUserInfo> userInfoListener) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(userInfoListener, "userInfoListener");
    }

    public void getUserTotalInfo(JSONArray agreement, String desc, SimpleDataFetchListener<AccountService.ServerUserInfo> userInfoListener) {
        Intrinsics.checkNotNullParameter(agreement, "agreement");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(userInfoListener, "userInfoListener");
    }

    public final boolean getFistResume() {
        return this.c;
    }

    public final String getSOpenId() {
        return this.d;
    }

    public final GroupConfig getSingleGroupId() {
        return this.e;
    }

    public final UserInfoRequester getUserInfoRequester() {
        return this.a;
    }

    public final C0JJ3 getHostClientUserInfo() {
        return getHostClientUserInfo(false);
    }

    public final String getLocalTmpId() {
        return this.a.LIZJ();
    }

    public final boolean isLogin() {
        return getHostClientUserInfo().LJFF;
    }

    public final void recordUserInfoCrossEmpty() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("msg", "ipc userinfo emtpy");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.man.use30", "recusicro2emp", "org/json/JSONException", ProfileManager.VERSION);
        }
        C486640Ivz.LIZJ(getAppContext(), null, null, "mp_userinfo_lost", 20001, jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String requestOpenId() throws InterruptedException {
        if (!TextUtils.isEmpty(this.d)) {
            return this.d;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        requestOpenIdAsync().map(new ALambdaS587S0200000_11(objectRef, (Ref.ObjectRef<String>) countDownLatch, (CountDownLatch) 191)).start(null);
        try {
            countDownLatch.await(5L, TimeUnit.SECONDS);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.man.use30", "reopid", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestOpenIdSync fail:");
            sb.append(e.getMessage());
            AppBrandLogger.d("UserInfoManager", StringBuilderCache.release(sb));
        }
        return (String) objectRef.element;
    }

    public final Chain<NetResult<String>> requestOpenIdAsync() {
        String str = this.d;
        if (str != null) {
            Chain.Companion companion = Chain.Companion;
            HashMap map = new HashMap();
            ErrorCode errorCode = DefLocalErrorCode.success;
            return companion.simple(new NetResult(str, map, new ErrorInfo(errorCode.code, errorCode.msg)));
        }
        C0JJ3 hostClientUserInfo = getHostClientUserInfo();
        if (hostClientUserInfo != null && !TextUtils.isEmpty(hostClientUserInfo.LJIIIIZZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(HostAppInfoUtil.getInstance().getAppId());
            sb.append('_');
            sb.append(getAppContext().getAppInfo().getAppId());
            sb.append('_');
            sb.append(hostClientUserInfo.LJI);
            String strRelease = StringBuilderCache.release(sb);
            return this.a.requestOpenId().map(new ALambdaS180S1200000_11(this, SharedPreferencesC490270J4k.LIZJ(getAppContext().getApplicationContext(), "sp_open_id"), strRelease, 32));
        }
        HashMap map2 = new HashMap();
        ErrorCode errorCode2 = DefLocalErrorCode.reqParamError;
        int i = errorCode2.code;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(errorCode2.msg);
        sb2.append("sessionId");
        return Chain.Companion.simple(new NetResult(null, map2, new ErrorInfo(i, StringBuilderCache.release(sb2))));
    }

    public final void setFistResume(boolean z) {
        this.c = z;
    }

    public final void setSOpenId(String str) {
        this.d = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserInfoManager(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = new UserInfoRequester(appContext);
        this.c = true;
        this.e = BdpTask.Companion.produceGroup(1);
    }

    public final void fetchHostClientUserInfo(InterfaceC487070Iwg fetcher) {
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnCPU();
        Chain<N> map = chainCreate.map(new ALambdaS948S0100000_11(this, 456));
        map.runOnMain();
        map.certain(new ALambdaS998S0100000_11(fetcher, 46)).start();
    }

    public final Chain<NetResult<String>> fetchOpenId(boolean[] isLogin) {
        Intrinsics.checkNotNullParameter(isLogin, "isLogin");
        return Chain.Companion.create().map(new ALambdaS587S0200000_11(isLogin, this, BuildConfig.VERSION_CODE)).join(new ALambdaS948S0100000_11(this, 457));
    }

    public final void requestBindPhoneNumber(final InterfaceC487060Iwf bindPhoneListener) {
        Intrinsics.checkNotNullParameter(bindPhoneListener, "bindPhoneListener");
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            bindPhoneListener.onFail(0);
        } else if (((BdpGameAccountService) BdpManager.getInst().getService(BdpGameAccountService.class)).bindPhoneNumber(currentActivity, new BdpBindPhoneNumberCallback() { // from class: X.0Iwa
            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpBindPhoneNumberCallback
            public final void onFail() {
                bindPhoneListener.onFail(0);
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_phone_bind_page_result", this.getAppContext(), null, null);
                c473260IaPLIZ.LIZ.kv("result_type", "close");
                c473260IaPLIZ.LIZ();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpBindPhoneNumberCallback
            public final void onSuccess() {
                bindPhoneListener.onSuccess();
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_phone_bind_page_result", this.getAppContext(), null, null);
                c473260IaPLIZ.LIZ.kv("result_type", "success");
                c473260IaPLIZ.LIZ();
            }
        })) {
            C0IZ9.LIZ("mp_phone_bind_page_show", getAppContext(), null, null).LIZ();
        } else {
            bindPhoneListener.onFail(2);
        }
    }

    public final C0JJ3 getHostClientUserInfo(boolean z) throws JSONException {
        Bundle bundleLJI;
        C0JJ3 c0jj3;
        boolean z2;
        Pair<String, ? extends C0JJ3> pair;
        if (!z && (pair = this.b) != null && Intrinsics.areEqual(pair.getFirst(), getAppContext().getAppInfo().getAppId()) && pair.getSecond() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appId: ");
            sb.append(getAppContext().getAppInfo().getAppId());
            sb.append(" use cache user info");
            BdpLogger.d("UserInfoManager", StringBuilderCache.release(sb));
            C0JJ3 second = pair.getSecond();
            Intrinsics.checkNotNull(second);
            return second;
        }
        if (getAppContext().getAppInfo().isInteractGame()) {
            try {
                bundleLJI = C483500Iqv.LIZ().getUserInfo(getAppContext().getAppInfo().getAppId());
            } catch (IpcException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.pro3.int30", "gusi", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
                BdpLogger.e("InteractHostProcessBridge", "getUserInfo ipc fail", e);
            }
        } else {
            bundleLJI = C485620IuL.LJI();
        }
        if (bundleLJI != null) {
            c0jj3 = new C0JJ3(bundleLJI);
            z2 = true;
        } else {
            recordUserInfoCrossEmpty();
            c0jj3 = C0JJ3.LJIIJJI;
            Intrinsics.checkNotNullExpressionValue(c0jj3, "{\n            recordUser….UserInfo.EMPTY\n        }");
            z2 = false;
        }
        if (c0jj3.LJFF && TextUtils.isEmpty(c0jj3.LJIIIIZZ)) {
            C486640Ivz.LIZJ(getAppContext(), null, null, "mp_user_session_id_error", 1000, new JSONObject());
        }
        if (C482810Ipo.LIZIZ() && z2) {
            this.b = new Pair<>(getAppContext().getAppInfo().getAppId(), c0jj3);
        }
        return c0jj3;
    }

    public final Chain<NetResult<LoginMiniAppModel>> loginMiniAppPlatform(long j, LoginMiniAppParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.a.LIZLLL(j, params);
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void stateChanged(LifecycleOwner source, Lifecycle.Event event) throws JSONException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        super.stateChanged(source, event);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lifecycle stateChanged appId:");
        sb.append(getAppContext().getAppInfo().getAppId());
        sb.append(" event:");
        sb.append(event);
        BdpLogger.d("UserInfoManager", StringBuilderCache.release(sb));
        if (event == Lifecycle.Event.ON_RESUME) {
            if (this.c) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("lifecycle onShow appId:");
                sb2.append(getAppContext().getAppInfo().getAppId());
                sb2.append(" fist resume");
                BdpLogger.d("UserInfoManager", StringBuilderCache.release(sb2));
                this.c = false;
                return;
            }
            if (C482810Ipo.LIZIZ()) {
                getHostClientUserInfo(true);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("lifecycle onShow appId:");
                sb3.append(getAppContext().getAppInfo().getAppId());
                sb3.append(" refresh user: ");
                sb3.append(this.b);
                BdpLogger.d("UserInfoManager", StringBuilderCache.release(sb3));
            }
        }
    }

    public final void requestLoginHostClient(InterfaceC487020Iwb hostClientLoginListener, HashMap<String, Object> map, String str) {
        Intrinsics.checkNotNullParameter(hostClientLoginListener, "hostClientLoginListener");
        requestLoginHostClient(getAppContext().getCurrentActivity(), hostClientLoginListener, map, true, str);
    }

    public final void requestGetBindPhoneNumber(final IAppInfo appInfo, final boolean z, final boolean z2, final InterfaceC478510Iis getBindPhoneListener) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(getBindPhoneListener, "getBindPhoneListener");
        BdpPool.execute(BdpTask.TaskType.IO, new Function0<Unit>() { // from class: com.minigame.merge.miniapp.manager.UserInfoManager.requestGetBindPhoneNumber.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                UserInfoManager.this.getBindPhoneNumber(appInfo, z, z2, getBindPhoneListener);
                return Unit.INSTANCE;
            }
        });
    }

    public final void requestLoginMiniAppPlatform(boolean z, long j, InterfaceC486890IwO miniAppPlatformLoginListener, InterfaceC487020Iwb interfaceC487020Iwb) {
        Intrinsics.checkNotNullParameter(miniAppPlatformLoginListener, "miniAppPlatformLoginListener");
        BdpLogger.d("UserInfoManager", "requestLoginMiniAppPlatform forceLoginHostClient:", Boolean.valueOf(z));
        C0JJ3 hostClientUserInfo = getHostClientUserInfo();
        String str = null;
        if (!hostClientUserInfo.LJFF) {
            if (z) {
                if (interfaceC487020Iwb == null) {
                    miniAppPlatformLoginListener.onLoginFail("error host login fail");
                    return;
                } else {
                    requestLoginHostClient(interfaceC487020Iwb, null, null);
                    return;
                }
            }
        } else {
            str = hostClientUserInfo.LJIIIIZZ;
        }
        LoginMiniAppParams loginMiniAppParams = new LoginMiniAppParams();
        loginMiniAppParams.headerXTmaHostSessionid = str;
        loginMiniAppPlatform(j, loginMiniAppParams).map(new ALambdaS948S0100000_11(miniAppPlatformLoginListener, 458)).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0052 A[PHI: r6
      0x0052: PHI (r6v2 java.lang.String) = (r6v1 java.lang.String), (r6v4 java.lang.String), (r6v4 java.lang.String) binds: [B:18:0x0051, B:6:0x001a, B:8:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void getBindPhoneNumber(com.bytedance.bdp.appbase.core.IAppInfo r8, boolean r9, final boolean r10, final X.InterfaceC478510Iis r11) {
        /*
            r7 = this;
            X.0JJ3 r0 = r7.getHostClientUserInfo()
            boolean r1 = r0.LJFF
            boolean r0 = r8.isInteractGame()
            r4 = 0
            if (r0 == 0) goto L43
            if (r1 == 0) goto L51
            java.lang.String r0 = r8.getAppId()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r6 = X.C483500Iqv.LIZIZ(r0)
        L1a:
            if (r6 == 0) goto L52
            int r0 = r6.length()
            if (r0 == 0) goto L52
            r0 = 0
        L23:
            java.lang.String r3 = "login_status_before_action"
            java.lang.String r1 = "mp_auth_process_trigger"
            if (r0 == 0) goto L54
            if (r9 == 0) goto L3e
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r7.getAppContext()
            X.0IaP r2 = new X.0IaP
            r2.<init>(r1, r0, r4, r4)
            com.bytedance.bdp.appbase.base.event.BdpAppEvent$Builder r1 = r2.LIZ
            java.lang.String r0 = "False"
            r1.kv(r3, r0)
            r2.LIZ()
        L3e:
            r0 = 4
            r11.onFail(r0)
            return
        L43:
            if (r1 == 0) goto L51
            java.lang.String r0 = r8.getAppId()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r6 = X.C483820IrR.LIZJ(r0)
            goto L1a
        L51:
            r6 = r4
        L52:
            r0 = 1
            goto L23
        L54:
            if (r9 == 0) goto L69
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r7.getAppContext()
            X.0IaP r2 = new X.0IaP
            r2.<init>(r1, r0, r4, r4)
            com.bytedance.bdp.appbase.base.event.BdpAppEvent$Builder r1 = r2.LIZ
            java.lang.String r0 = "True"
            r1.kv(r3, r0)
            r2.LIZ()
        L69:
            android.app.Application r1 = com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil.getHostApplication()
            java.lang.String r0 = "getHostApplication()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.bdp.bdpbase.util.TTCode r0 = com.bytedance.bdp.bdpbase.util.TTCodeHolder.getCode(r1)
            java.lang.String r5 = r0.code
            java.lang.String r4 = r0.i
            java.lang.String r3 = r0.v
            com.minigame.merge.miniapp.manager.UserInfoRequester r2 = r7.a
            com.bytedance.minigame.merge.netapi.apt.miniapp.service.PhoneNumberParams r1 = new com.bytedance.minigame.merge.netapi.apt.miniapp.service.PhoneNumberParams
            if (r5 != 0) goto La3
            java.lang.String r0 = ""
        L84:
            r1.<init>(r6, r0)
            com.bytedance.bdp.appbase.chain.Chain r2 = r2.requestPhoneNumber(r1)
            kotlin.jvm.internal.ALambdaS85S2100000_11 r1 = new kotlin.jvm.internal.ALambdaS85S2100000_11
            r0 = 11
            r1.<init>(r7, r6, r5, r0)
            com.bytedance.bdp.appbase.chain.Chain r1 = r2.join(r1)
            com.minigame.merge.miniapp.manager.UserInfoManager$getBindPhoneNumber$2 r0 = new com.minigame.merge.miniapp.manager.UserInfoManager$getBindPhoneNumber$2
            r0.<init>()
            com.bytedance.bdp.appbase.chain.Chain r0 = r1.map(r0)
            r0.start()
            return
        La3:
            r0 = r5
            goto L84
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.manager.UserInfoManager.getBindPhoneNumber(com.bytedance.bdp.appbase.core.IAppInfo, boolean, boolean, X.0Iis):void");
    }

    public void requestLoginHostClient(Activity activity, final InterfaceC487020Iwb hostClientLoginListener, HashMap<String, Object> map, boolean z, String str) {
        Intrinsics.checkNotNullParameter(hostClientLoginListener, "hostClientLoginListener");
        AppBrandLogger.d("UserInfoManager", "requestLoginHostClient");
        if (activity == null) {
            hostClientLoginListener.onLoginFail("activity is null");
            return;
        }
        if (z) {
            C486620Ivx foreBackgroundManager = ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getForeBackgroundManager();
            if (foreBackgroundManager.LIZJ || !foreBackgroundManager.LIZIZ) {
                AppBrandLogger.i("UserInfoManager", "requestLoginHostClient when background or going background");
                hostClientLoginListener.onLoginWhenBackground();
                return;
            }
        }
        AppBrandLogger.i("UserInfoManager", "requestLoginHostClient when foreground");
        if (!((BdpGameAccountService) BdpManager.getInst().getService(BdpGameAccountService.class)).login(activity, map, new BdpLoginCallback() { // from class: X.0IwZ
            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
            public final void onSuccess(BdpUserInfo userInfo) throws JSONException {
                Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                AppBrandLogger.d("UserInfoManager", "host client login success");
                C473260IaP c473260IaP = new C473260IaP("mp_login_page_result", this.LIZ.getAppContext(), null, null);
                c473260IaP.LIZ.kv("result_type", "success");
                c473260IaP.LIZ();
                hostClientLoginListener.onLoginSuccess(userInfo);
                ((IGameModuleManagerService) this.LIZ.getAppContext().getService(IGameModuleManagerService.class)).handleHostClientLoginResult(hostClientLoginListener);
                this.LIZ.setSOpenId(null);
                if (C482810Ipo.LIZIZ()) {
                    this.LIZ.getHostClientUserInfo(true);
                }
                this.LIZ.requestOpenIdAsync().start(null);
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
            public final void onCancel(String errorCode, String msg) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(msg, "msg");
                AppBrandLogger.d("UserInfoManager", "host client login fail");
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_login_page_result", this.LIZ.getAppContext(), null, null);
                c473260IaPLIZ.LIZ.kv("result_type", "close");
                c473260IaPLIZ.LIZ();
                hostClientLoginListener.onLoginFail(msg);
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
            public final void onFail(String errorCode, String msg) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(msg, "msg");
                AppBrandLogger.d("UserInfoManager", "host client login fail");
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_login_page_result", this.LIZ.getAppContext(), null, null);
                c473260IaPLIZ.LIZ.kv("result_type", "close");
                c473260IaPLIZ.LIZ();
                hostClientLoginListener.onLoginFail(msg);
            }
        }, getAppContext().getAppInfo().getAppId())) {
            hostClientLoginListener.onLoginUnSupport();
            return;
        }
        AppBrandLogger.d("UserInfoManager", "triggerHostClientLogin");
        hostClientLoginListener.onTriggerHostClientLogin(str);
        new C473260IaP("mp_login_page_show", getAppContext(), null, null).LIZ();
    }
}
