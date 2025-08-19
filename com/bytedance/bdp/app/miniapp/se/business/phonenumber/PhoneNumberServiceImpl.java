package com.bytedance.bdp.app.miniapp.se.business.phonenumber;

import X.C478370Iie;
import X.C478540Iiv;
import X.C478730IjE;
import X.C478790IjK;
import X.C478800IjL;
import X.C487250Iwy;
import X.C487480IxL;
import X.InterfaceC487260Iwz;
import X.InterfaceC487270Ix0;
import android.app.Activity;
import android.app.Application;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoRequester;
import com.bytedance.bdp.app.miniapp.se.business.phonenumber.PhoneNumberServiceImpl;
import com.bytedance.bdp.app.miniapp.se.contextservice.phonenumber.PhoneNumberConstant$GetBindPhoneNumberFailType;
import com.bytedance.bdp.app.miniapp.se.contextservice.phonenumber.PhoneNumberService;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpBindPhoneNumberCallback;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.lynx.EventSubscriber;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import com.tt.miniapp.lynx.StartUpParam;
import com.tt.miniapp.lynx.model.ContainerType;
import com.tt.miniapp.permission.AuthorizeConfig;
import com.tt.miniapp.permission.PhoneNumberAuthHelper;
import com.tt.miniapp.permission.contextservice.manager.PhoneNumberOptimizeAB;
import com.tt.miniapp.permission.ui.phone.PhoneNumberRequester;
import com.tt.miniapphost.EventHelper;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS19S3100000_11;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.ALambdaS85S2100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public final class PhoneNumberServiceImpl extends PhoneNumberService {
    public static final C487250Iwy Companion = new C487250Iwy();
    public static final Lazy<BdpBulletService> bulletService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(163));
    public final PhoneNumberServiceImpl$mPhoneManager$1 a;

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.phonenumber.PhoneNumberService
    public InterfaceC487260Iwz getPhoneNumberManager() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneNumberServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new PhoneNumberServiceImpl$mPhoneManager$1(this);
    }

    /* renamed from: com.bytedance.bdp.app.miniapp.se.business.phonenumber.PhoneNumberServiceImpl$secondConfirm$1, reason: invalid class name */
    public static final class AnonymousClass1 extends IBulletLifecycleListener.Base {
        public boolean LIZ;
        public final /* synthetic */ Function1<String, Unit> LIZJ;
        public final /* synthetic */ Function0<Unit> LIZLLL;

        @Override // com.tt.miniapp.lynx.IBulletLifecycleListener.Base, com.tt.miniapp.lynx.IBulletLifecycleListener
        public final void onClose(String containerId) {
            Intrinsics.checkNotNullParameter(containerId, "containerId");
            BdpPool.postLogic(PageSessionHandleDelay.DEFAULT, new ALambdaS285S0300000_11(this, (AnonymousClass1) PhoneNumberServiceImpl.this, (PhoneNumberServiceImpl) this.LIZLLL, (Function0<Unit>) 7));
        }

        @Override // com.tt.miniapp.lynx.IBulletLifecycleListener.Base, com.tt.miniapp.lynx.IBulletLifecycleListener
        public final void onLoadSuccess(String containerId) {
            Intrinsics.checkNotNullParameter(containerId, "containerId");
            PhoneNumberServiceImpl.Companion.getClass();
            BdpBulletService bdpBulletServiceLIZ = C487250Iwy.LIZ();
            String appId = PhoneNumberServiceImpl.this.getAppContext().getAppInfo().getAppId();
            final PhoneNumberServiceImpl phoneNumberServiceImpl = PhoneNumberServiceImpl.this;
            final Function1<String, Unit> function1 = this.LIZJ;
            final Function0<Unit> function0 = this.LIZLLL;
            bdpBulletServiceLIZ.registerEventSubscriber(appId, "ma_publish_to_client_event", new EventSubscriber() { // from class: X.0Izi
                @Override // com.tt.miniapp.lynx.EventSubscriber
                public void onReceiveEvent(String eventName, Map<String, ? extends Object> map) {
                    Object obj;
                    String str;
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    if (Intrinsics.areEqual(eventName, "ma_publish_to_client_event") && map != null && (obj = map.get("eventName")) != null && Intrinsics.areEqual(obj, "second_confirm_result")) {
                        this.LIZ.LIZ = true;
                        PhoneNumberServiceImpl.Companion.getClass();
                        C487250Iwy.LIZ().unregisterEventSubscriber(phoneNumberServiceImpl.getAppContext().getAppInfo().getAppId(), "ma_publish_to_client_event");
                        Object obj2 = map.get("id");
                        Object obj3 = null;
                        if (obj2 instanceof String) {
                            str = (String) obj2;
                        } else {
                            str = null;
                        }
                        Object value = MapsKt__MapsKt.getValue(map, "isSuccess");
                        if (value instanceof Boolean) {
                            obj3 = value;
                        }
                        if (Intrinsics.areEqual(obj3, Boolean.TRUE) && str != null && !StringsKt__StringsKt.isBlank(str)) {
                            function1.invoke(str);
                        } else {
                            function0.invoke();
                        }
                    }
                }
            });
        }

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super String, Unit> function1, Function0<Unit> function0) {
            this.LIZJ = function1;
            this.LIZLLL = function0;
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.phonenumber.PhoneNumberService
    public void requestBindPhoneNumber(final InterfaceC487270Ix0 bindPhoneListener) {
        Intrinsics.checkNotNullParameter(bindPhoneListener, "bindPhoneListener");
        BdpAccountService bdpAccountService = (BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class);
        Activity currentActivity = getAppContext().getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        if (bdpAccountService.bindPhoneNumber(currentActivity, new BdpBindPhoneNumberCallback() { // from class: X.0Iws
            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpBindPhoneNumberCallback
            public final void onFail() {
                bindPhoneListener.onFail(0);
                Event.Builder builder = Event.builder("mp_phone_bind_page_result", this.getAppContext(), null, null);
                builder.kv("result_type", "close");
                builder.flush();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpBindPhoneNumberCallback
            public final void onSuccess() {
                bindPhoneListener.onSuccess();
                Event.Builder builder = Event.builder("mp_phone_bind_page_result", this.getAppContext(), null, null);
                builder.kv("result_type", "success");
                builder.flush();
            }
        })) {
            Event.builder("mp_phone_bind_page_show", getAppContext(), null, null).flush();
        } else {
            bindPhoneListener.onFail(1);
        }
    }

    public final void secondConfirm(Function1<? super String, Unit> function1, Function0<Unit> function0) {
        if (getAppContext().getCurrentActivity() == null) {
            function0.invoke();
        } else {
            Companion.getClass();
            C487250Iwy.LIZ().openMiniAppDynamicContainer(getAppContext(), new StartUpParam("second_confirm_phone_number", ContainerType.LYNX_PAGE.getValue(), "", PhoneNumberAuthHelper.INSTANCE.buildAddPhonePageSchema(getAppContext(), true), "", "", false), new AnonymousClass1(function1, function0));
        }
    }

    public final void requestGetPhoneNumber(String str, String str2, ExtendDataFetchListener<C487480IxL, PhoneNumberConstant$GetBindPhoneNumberFailType> extendDataFetchListener) {
        String str3;
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(Bdp…ass.java).hostApplication");
        TTCode code = TTCodeHolder.getCode(hostApplication);
        String str4 = code.code;
        String str5 = code.i;
        String str6 = code.v;
        UserInfoRequester userInfoRequester = ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getUserInfoRequester();
        if (str4 == null) {
            str3 = "";
        } else {
            str3 = str4;
        }
        C478370Iie c478370Iie = new C478370Iie(str3);
        c478370Iie.LIZJ = str;
        c478370Iie.LIZLLL = str2;
        userInfoRequester.LJFF(c478370Iie).join(new ALambdaS19S3100000_11(str4, userInfoRequester, str, str2, 0)).map(new ALambdaS85S2100000_11(str5, str6, (String) extendDataFetchListener, (ExtendDataFetchListener<C487480IxL, PhoneNumberConstant$GetBindPhoneNumberFailType>) 8)).start();
    }

    public final void requestPhoneNumberPermission(String str, final String str2, final String str3, final ExtendDataFetchListener<C487480IxL, PhoneNumberConstant$GetBindPhoneNumberFailType> extendDataFetchListener) {
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        sandboxJsonObject.put("phoneNumber", str);
        AuthorizationService authorizationService = (AuthorizationService) getAppContext().getService(AuthorizationService.class);
        AuthorizeManager authorizeManager = authorizationService.getAuthorizeManager();
        final AuthorizeEventManager authorizeEventManager = authorizationService.getAuthorizeEventManager();
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setNeedAuthPrivacyScopes(CollectionsKt__CollectionsJVMKt.listOf(2));
        builder.setExtraData(sandboxJsonObject);
        AppPermissionRequest appPermissionRequest = new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(MiniAppPermissions.PHONE_NUMBER), builder.build());
        EventHelper.mpAuthPageShow(getAppContext(), PhoneNumberOptimizeAB.INSTANCE.getEnablePhoneNumberAuthOpt(), 1);
        authorizeManager.requestBdpAppPermission(appPermissionRequest, new AppAuthorizeCallback() { // from class: X.0Iwk
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onGranted(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                BdpLogger.i("AppAuthorizeCallback", "request permission onGranted");
                authorizeEventManager.reportAppPermissionSuccess(MiniAppPermissions.PHONE_NUMBER.getPermissionId());
                Event.Builder builder2 = Event.builder("mp_auth_page_result", this.getAppContext(), null, null);
                builder2.kv("result_type", "success");
                builder2.flush();
                this.requestGetPhoneNumber(str2, str3, extendDataFetchListener);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                BdpLogger.i("AppAuthorizeCallback", "request permission onDenied");
                authorizeEventManager.reportAppPermissionAuthDeny(MiniAppPermissions.PHONE_NUMBER.getPermissionId());
                Event.Builder builder2 = Event.builder("mp_auth_page_result", this.getAppContext(), null, null);
                builder2.kv("result_type", "close");
                builder2.flush();
                extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_AUTH_DENY, null));
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("request permission onFail ");
                sb.append(result.getErrMsg());
                BdpLogger.i("AppAuthorizeCallback", StringBuilderCache.release(sb));
                authorizeEventManager.reportAppPermissionAuthDeny(MiniAppPermissions.PHONE_NUMBER.getPermissionId());
                Event.Builder builder2 = Event.builder("mp_auth_page_result", this.getAppContext(), null, null);
                builder2.kv("result_type", "close");
                builder2.flush();
                if (!result.isPrivacyScopeBeyondError() && !result.isPrivacyAuthDeny()) {
                    extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_AUTH_DENY, null));
                } else {
                    extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(result.getResultType(), null));
                }
            }
        }, null);
    }

    public final void requestPhoneNumberPermissionV2(JSONArray jSONArray, final String str, final String str2, final ExtendDataFetchListener<C487480IxL, PhoneNumberConstant$GetBindPhoneNumberFailType> extendDataFetchListener) {
        C478790IjK c478790IjK;
        C478800IjL c478800IjL;
        String str3;
        if (jSONArray.length() == 0) {
            extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createInternalError("phoneArray is empty", null));
            return;
        }
        AuthorizationService authorizationService = (AuthorizationService) getAppContext().getService(AuthorizationService.class);
        AuthorizeManager authorizeManager = authorizationService.getAuthorizeManager();
        final AuthorizeEventManager authorizeEventManager = authorizationService.getAuthorizeEventManager();
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        sandboxJsonObject.put("phoneNumber", jSONArray);
        if (Intrinsics.areEqual(str, "clueForm")) {
            PhoneNumberRequester phoneNumberRequester = new PhoneNumberRequester(getAppContext());
            C478730IjE c478730IjE = new C478730IjE();
            c478730IjE.LIZ = str2;
            NetResult<C478790IjK> orNull = phoneNumberRequester.requestPhoneNumberDialogDesc(c478730IjE).getOrNull(7L, TimeUnit.SECONDS);
            if (orNull != null && (c478790IjK = orNull.data) != null && (c478800IjL = c478790IjK.LIZ) != null && (str3 = c478800IjL.LIZ) != null) {
                sandboxJsonObject.put("purpose", str3);
            }
        }
        builder.setExtraData(sandboxJsonObject);
        builder.setNeedAuthPrivacyScopes(CollectionsKt__CollectionsJVMKt.listOf(2));
        AppPermissionRequest appPermissionRequest = new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(MiniAppPermissions.PHONE_NUMBER), builder.build());
        EventHelper.mpAuthPageShow(getAppContext(), PhoneNumberOptimizeAB.INSTANCE.getEnablePhoneNumberAuthOpt(), jSONArray.length());
        authorizeManager.requestBdpAppPermission(appPermissionRequest, new AppAuthorizeCallback() { // from class: X.0Iwj
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                BdpLogger.i("AppAuthorizeCallback", "request permission onDenied");
                authorizeEventManager.reportAppPermissionAuthDeny(MiniAppPermissions.PHONE_NUMBER.getPermissionId());
                Event.Builder builder2 = Event.builder("mp_auth_page_result", this.getAppContext(), null, null);
                builder2.kv("result_type", "close");
                builder2.flush();
                extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_AUTH_DENY, null));
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("request permission onFail ");
                sb.append(result.getErrMsg());
                BdpLogger.i("AppAuthorizeCallback", StringBuilderCache.release(sb));
                authorizeEventManager.reportAppPermissionAuthDeny(MiniAppPermissions.PHONE_NUMBER.getPermissionId());
                Event.Builder builder2 = Event.builder("mp_auth_page_result", this.getAppContext(), null, null);
                builder2.kv("result_type", "close");
                builder2.flush();
                if (!result.isPrivacyScopeBeyondError() && !result.isPrivacyAuthDeny()) {
                    extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_AUTH_DENY, null));
                } else {
                    extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(result.getResultType(), null));
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onGranted(AppPermissionResult result) {
                Long l;
                Intrinsics.checkNotNullParameter(result, "result");
                BdpLogger.i("AppAuthorizeCallback", "request permission onGranted");
                authorizeEventManager.reportAppPermissionSuccess(MiniAppPermissions.PHONE_NUMBER.getPermissionId());
                Object obj = null;
                Event.Builder builder2 = Event.builder("mp_auth_page_result", this.getAppContext(), null, null);
                builder2.kv("result_type", "success");
                builder2.flush();
                SandboxJsonObject sandboxJsonObject2 = result.extraData;
                if (sandboxJsonObject2 != null) {
                    obj = sandboxJsonObject2.get("id");
                }
                if ((obj instanceof Long) && (l = (Long) obj) != null) {
                    this.requestGetPhoneNumberV2(String.valueOf(l.longValue()), str, str2, false, extendDataFetchListener);
                } else {
                    extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createInternalError("phone id is null!", null));
                }
            }
        }, null);
    }

    public final void requestGetPhoneNumberV2(final String str, final String str2, final String str3, final boolean z, final ExtendDataFetchListener<C487480IxL, PhoneNumberConstant$GetBindPhoneNumberFailType> extendDataFetchListener) {
        final boolean zContains;
        String str4;
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(Bdp…ass.java).hostApplication");
        TTCode code = TTCodeHolder.getCode(hostApplication);
        final String str5 = code.code;
        final String str6 = code.i;
        final String str7 = code.v;
        if (z) {
            zContains = false;
        } else {
            zContains = CollectionsKt___CollectionsKt.contains(AuthorizeConfig.Companion.getCheckPhoneUsableList(), getAppContext().getAppInfo().getAppId());
        }
        final UserInfoRequester userInfoRequester = ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getUserInfoRequester();
        if (str5 == null) {
            str4 = "";
        } else {
            str4 = str5;
        }
        C478370Iie c478370Iie = new C478370Iie(str4);
        c478370Iie.LIZJ = str2;
        c478370Iie.LIZLLL = str3;
        c478370Iie.LJ = str;
        c478370Iie.LJFF = String.valueOf(zContains);
        userInfoRequester.LJFF(c478370Iie).join(new Function2<Flow, NetResult<C478540Iiv>, Chain<NetResult<C478540Iiv>>>() { // from class: com.bytedance.bdp.app.miniapp.se.business.phonenumber.PhoneNumberServiceImpl.requestGetPhoneNumberV2.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Chain<NetResult<C478540Iiv>> invoke(Flow flow, NetResult<C478540Iiv> netResult) {
                Flow join = flow;
                NetResult<C478540Iiv> param = netResult;
                Intrinsics.checkNotNullParameter(join, "$this$join");
                Intrinsics.checkNotNullParameter(param, "param");
                if (param.data == null && param.origin == null) {
                    String str8 = str5;
                    if (str8 == null) {
                        str8 = "";
                    }
                    C478370Iie c478370Iie2 = new C478370Iie(str8);
                    String str9 = str2;
                    String str10 = str3;
                    String str11 = str;
                    boolean z2 = zContains;
                    c478370Iie2.LIZIZ = "https://microapp.bytedance.com";
                    c478370Iie2.LIZJ = str9;
                    c478370Iie2.LIZLLL = str10;
                    str11.toString();
                    c478370Iie2.LJ = str11;
                    c478370Iie2.LJFF = String.valueOf(z2);
                    return userInfoRequester.LJFF(c478370Iie2);
                }
                return Chain.Companion.simple(param);
            }
        }).map(new Function2<Flow, NetResult<C478540Iiv>, Unit>() { // from class: com.bytedance.bdp.app.miniapp.se.business.phonenumber.PhoneNumberServiceImpl.requestGetPhoneNumberV2.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x0075 A[PHI: r10
              0x0075: PHI (r10v10 java.lang.String) = (r10v5 java.lang.String), (r10v11 java.lang.String) binds: [B:23:0x0073, B:21:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0088  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00aa A[PHI: r10
              0x00aa: PHI (r10v6 java.lang.String) = (r10v5 java.lang.String), (r10v10 java.lang.String) binds: [B:23:0x0073, B:25:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00ad A[PHI: r10 r11
              0x00ad: PHI (r10v7 java.lang.String) = (r10v6 java.lang.String), (r10v9 java.lang.String), (r10v9 java.lang.String) binds: [B:36:0x00aa, B:28:0x007c, B:30:0x0082] A[DONT_GENERATE, DONT_INLINE]
              0x00ad: PHI (r11v6 java.lang.String) = (r11v5 java.lang.String), (r11v8 java.lang.String), (r11v8 java.lang.String) binds: [B:36:0x00aa, B:28:0x007c, B:30:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.bdp.appbase.chain.Flow r18, com.bytedance.bdp.appbase.netapi.base.NetResult<X.C478540Iiv> r19) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 386
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.se.business.phonenumber.PhoneNumberServiceImpl.AnonymousClass3.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        }).start();
    }
}
