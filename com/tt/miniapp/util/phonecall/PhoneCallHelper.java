package com.tt.miniapp.util.phonecall;

import X.C478830IjO;
import X.C478840IjP;
import X.C478860IjR;
import X.C478870IjS;
import X.C480220Ild;
import X.C488940Izh;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import com.bytedance.bdp.appbase.netapi.base.RequestCallback;
import com.bytedance.bdp.appbase.service.protocol.device.manager.ICallManager;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpVersionInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.lynx.EventSubscriber;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import com.tt.miniapp.lynx.StartUpParam;
import com.tt.miniapp.lynx.model.ContainerType;
import com.tt.miniapp.service.suffixmeta.SuffixMetaEntity;
import com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS93S1200000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PhoneCallHelper {
    public static final PhoneCallHelper INSTANCE = new PhoneCallHelper();
    public static final Lazy bulletService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(628));

    public final BdpBulletService getBulletService() {
        return (BdpBulletService) bulletService$delegate.getValue();
    }

    private final EventSubscriber generateEventSubscriber(final BdpAppContext bdpAppContext, final ExtendOperateListener<ICallManager.CallPhoneError> extendOperateListener) {
        return new EventSubscriber() { // from class: com.tt.miniapp.util.phonecall.PhoneCallHelper.generateEventSubscriber.1
            @Override // com.tt.miniapp.lynx.EventSubscriber
            public void onReceiveEvent(String eventName, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                if (Intrinsics.areEqual(eventName, "life_governance_inlet_call_secret_num")) {
                    PhoneCallHelper phoneCallHelper = PhoneCallHelper.INSTANCE;
                    if (phoneCallHelper.isCurrentMiniApp(map, bdpAppContext)) {
                        extendOperateListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createOK());
                        phoneCallHelper.getBulletService().unregisterEventSubscriber(bdpAppContext.getAppInfo().getAppId(), "life_governance_inlet_close_secret_num");
                        phoneCallHelper.getBulletService().unregisterEventSubscriber(bdpAppContext.getAppInfo().getAppId(), "life_governance_inlet_call_secret_num");
                        return;
                    }
                    return;
                }
                if (!Intrinsics.areEqual(eventName, "life_governance_inlet_close_secret_num")) {
                    return;
                }
                PhoneCallHelper phoneCallHelper2 = PhoneCallHelper.INSTANCE;
                if (!phoneCallHelper2.isCurrentMiniApp(map, bdpAppContext)) {
                    return;
                }
                extendOperateListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_CANCEL, null));
                phoneCallHelper2.getBulletService().unregisterEventSubscriber(bdpAppContext.getAppInfo().getAppId(), "life_governance_inlet_close_secret_num");
                phoneCallHelper2.getBulletService().unregisterEventSubscriber(bdpAppContext.getAppInfo().getAppId(), "life_governance_inlet_call_secret_num");
            }
        };
    }

    public final boolean isCurrentMiniApp(Map<String, ? extends Object> map, BdpAppContext bdpAppContext) {
        Object obj;
        Object obj2;
        Object obj3;
        if (map != null && (obj = map.get("enter_from")) != null && obj.equals("mini_program") && (obj2 = map.get("enter_method")) != null && obj2.equals("make_phone_call") && (obj3 = map.get("biz_key")) != null && obj3.equals(bdpAppContext.getAppInfo().getAppId())) {
            return true;
        }
        return false;
    }

    private final void mpMakePhoneCall(BdpAppContext bdpAppContext, boolean z) {
        String strOptString;
        String strOptString2;
        String str;
        JSONObject bdpLog;
        JSONObject jSONObjectOptJSONObject;
        JSONObject bdpLog2;
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_make_phone_call", bdpAppContext.getAppInfo());
        SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        Map<String, String> startPageQuery = null;
        if (schemeInfo != null && (bdpLog2 = schemeInfo.getBdpLog()) != null) {
            strOptString = bdpLog2.optString("group_id");
        } else {
            strOptString = null;
        }
        SchemaInfo schemeInfo2 = bdpAppContext.getAppInfo().getSchemeInfo();
        if (schemeInfo2 != null && (bdpLog = schemeInfo2.getBdpLog()) != null && (jSONObjectOptJSONObject = bdpLog.optJSONObject("log_extra")) != null) {
            strOptString2 = jSONObjectOptJSONObject.optString("rit");
        } else {
            strOptString2 = null;
        }
        SchemaInfo schemeInfo3 = bdpAppContext.getAppInfo().getSchemeInfo();
        if (schemeInfo3 != null) {
            startPageQuery = schemeInfo3.getStartPageQuery();
        }
        if (!TextUtils.isEmpty(strOptString)) {
            builder.kv("group_id", strOptString);
        }
        if (!TextUtils.isEmpty(strOptString2)) {
            builder.kv("rit", strOptString2);
        }
        if (startPageQuery != null && startPageQuery.containsKey("adid")) {
            builder.kv("adid", startPageQuery.get("adid"));
        }
        builder.kv("location", bdpAppContext.getAppInfo().getLocation());
        builder.kv("page_path", ((BdpVersionInfoService) BdpManager.getInst().getService(BdpVersionInfoService.class)).getCurrentPagePath(bdpAppContext));
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        builder.kv("is_webview_label", str);
        builder.build().flush();
    }

    private final void getNeedPrivacyPhoneConfirm(BdpAppContext bdpAppContext, boolean z, final Function1<? super Boolean, Unit> function1) {
        if (z && !Intrinsics.areEqual(C488940Izh.LIZ(bdpAppContext, "webview_make_phone_call"), "logic_change")) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        SuffixMetaServiceInterface suffixMetaServiceInterface = (SuffixMetaServiceInterface) bdpAppContext.getService(SuffixMetaServiceInterface.class);
        SuffixMetaEntity orNull = suffixMetaServiceInterface.getOrNull(true);
        if (orNull != null) {
            function1.invoke(Boolean.valueOf(orNull.needPrivacyPhoneConfirm));
        } else {
            suffixMetaServiceInterface.subscribe(new SuffixMetaServiceInterface.SuffixMetaListener() { // from class: com.tt.miniapp.util.phonecall.PhoneCallHelper.getNeedPrivacyPhoneConfirm.1
                @Override // com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface.SuffixMetaListener
                public void onError(String str) {
                    function1.invoke(Boolean.FALSE);
                }

                @Override // com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface.SuffixMetaListener
                public void onSuccess(SuffixMetaEntity suffixMetaEntity) {
                    Function1<Boolean, Unit> function12 = function1;
                    boolean z2 = false;
                    if (suffixMetaEntity != null && suffixMetaEntity.needPrivacyPhoneConfirm) {
                        z2 = true;
                    }
                    function12.invoke(Boolean.valueOf(z2));
                }
            });
        }
    }

    public final void realMakePhoneCall(Context context, String str, ExtendOperateListener<ICallManager.CallPhoneError> extendOperateListener) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tel:");
        sb.append(str);
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse(StringBuilderCache.release(sb)));
        intent.setFlags(268435456);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        extendOperateListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createOK());
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [com.tt.miniapp.util.phonecall.PhoneCallHelper$requestSchemaShowDialog$1] */
    public final void requestSchemaShowDialog(final BdpAppContext bdpAppContext, final String str, final ExtendOperateListener<ICallManager.CallPhoneError> extendOperateListener) {
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(Bdp…ass.java).hostApplication");
        TTCode code = TTCodeHolder.getCode(hostApplication);
        String code2 = code.code;
        final String str2 = code.i;
        final String str3 = code.v;
        final C480220Ild c480220Ild = new C480220Ild(bdpAppContext);
        Intrinsics.checkNotNullExpressionValue(code2, "code");
        final C478840IjP c478840IjP = new C478840IjP(new C478830IjO(code2, str));
        final ?? r5 = new RequestCallback<C478860IjR>() { // from class: com.tt.miniapp.util.phonecall.PhoneCallHelper.requestSchemaShowDialog.1
            @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
            public void onResult(NetResult<C478860IjR> result) {
                C478870IjS c478870IjS;
                Intrinsics.checkNotNullParameter(result, "result");
                C478860IjR c478860IjR = result.data;
                if (c478860IjR != null) {
                    c478870IjS = c478860IjR.LIZ;
                } else {
                    c478870IjS = null;
                }
                if (c478870IjS == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("request schema fail, errNo:");
                    sb.append(result.errInfo.errCode);
                    sb.append(", errMsg:");
                    sb.append(result.errInfo.msg);
                    BdpLogger.e("PhoneCallHelper", StringBuilderCache.release(sb));
                    PhoneCallHelper phoneCallHelper = PhoneCallHelper.INSTANCE;
                    BdpAppContext bdpAppContext2 = bdpAppContext;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("aweme://lynxview_popup/?channel=life_governance_inlet_components&bundle=secret_number%2Ftemplate.js&hide_nav_bar=1&trans_status_bar=1&dynamic=1&use_gecko_first=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Faweme%2Flife%2Fgovernance%2Flife_governance_inlet_components%2Fsecret_number%2Ftemplate.js&enter_from=mini_program&enter_method=make_phone_call&template_id=43&biz_key=");
                    sb2.append(bdpAppContext.getAppInfo().getAppId());
                    sb2.append("&merchant_phone_number=");
                    sb2.append(str);
                    phoneCallHelper.showPrivacyPhoneConfirmDialog(bdpAppContext2, StringBuilderCache.release(sb2), extendOperateListener);
                    return;
                }
                if (c478870IjS.LIZ) {
                    String strAESDecrypt = SafetyUtil.AESDecrypt(str2, str3, c478870IjS.LIZIZ);
                    if (strAESDecrypt != null && strAESDecrypt.length() != 0) {
                        PhoneCallHelper.INSTANCE.showPrivacyPhoneConfirmDialog(bdpAppContext, strAESDecrypt, extendOperateListener);
                        return;
                    }
                    BdpLogger.e("PhoneCallHelper", "request schema is null");
                    PhoneCallHelper phoneCallHelper2 = PhoneCallHelper.INSTANCE;
                    BdpAppContext bdpAppContext3 = bdpAppContext;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("aweme://lynxview_popup/?channel=life_governance_inlet_components&bundle=secret_number%2Ftemplate.js&hide_nav_bar=1&trans_status_bar=1&dynamic=1&use_gecko_first=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Faweme%2Flife%2Fgovernance%2Flife_governance_inlet_components%2Fsecret_number%2Ftemplate.js&enter_from=mini_program&enter_method=make_phone_call&template_id=43&biz_key=");
                    sb3.append(bdpAppContext.getAppInfo().getAppId());
                    sb3.append("&merchant_phone_number=");
                    sb3.append(str);
                    phoneCallHelper2.showPrivacyPhoneConfirmDialog(bdpAppContext3, StringBuilderCache.release(sb3), extendOperateListener);
                    return;
                }
                PhoneCallHelper.INSTANCE.realMakePhoneCall(bdpAppContext.getApplicationContext(), str, extendOperateListener);
            }
        };
        final ReqInfoCollect reqInfoCollect = new ReqInfoCollect("getPrivacyPhoneSchema");
        c480220Ild.stageCreate(reqInfoCollect);
        Runnable runnable = new Runnable() { // from class: X.0IjN
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0078 A[Catch: all -> 0x018b, LOOP:0: B:14:0x0072->B:16:0x0078, LOOP_END, TryCatch #1 {all -> 0x018b, blocks: (B:3:0x0007, B:6:0x0025, B:11:0x0043, B:12:0x0058, B:13:0x0059, B:14:0x0072, B:16:0x0078, B:17:0x008e, B:19:0x00da, B:20:0x00df, B:22:0x010e, B:24:0x011f, B:25:0x0152, B:26:0x016c, B:29:0x0179, B:7:0x0036), top: B:39:0x0007 }] */
            /* JADX WARN: Removed duplicated region for block: B:19:0x00da A[Catch: all -> 0x018b, TryCatch #1 {all -> 0x018b, blocks: (B:3:0x0007, B:6:0x0025, B:11:0x0043, B:12:0x0058, B:13:0x0059, B:14:0x0072, B:16:0x0078, B:17:0x008e, B:19:0x00da, B:20:0x00df, B:22:0x010e, B:24:0x011f, B:25:0x0152, B:26:0x016c, B:29:0x0179, B:7:0x0036), top: B:39:0x0007 }] */
            /* JADX WARN: Removed duplicated region for block: B:22:0x010e A[Catch: all -> 0x018b, TryCatch #1 {all -> 0x018b, blocks: (B:3:0x0007, B:6:0x0025, B:11:0x0043, B:12:0x0058, B:13:0x0059, B:14:0x0072, B:16:0x0078, B:17:0x008e, B:19:0x00da, B:20:0x00df, B:22:0x010e, B:24:0x011f, B:25:0x0152, B:26:0x016c, B:29:0x0179, B:7:0x0036), top: B:39:0x0007 }] */
            /* JADX WARN: Removed duplicated region for block: B:26:0x016c A[Catch: all -> 0x018b, TryCatch #1 {all -> 0x018b, blocks: (B:3:0x0007, B:6:0x0025, B:11:0x0043, B:12:0x0058, B:13:0x0059, B:14:0x0072, B:16:0x0078, B:17:0x008e, B:19:0x00da, B:20:0x00df, B:22:0x010e, B:24:0x011f, B:25:0x0152, B:26:0x016c, B:29:0x0179, B:7:0x0036), top: B:39:0x0007 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 448
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC478820IjN.run():void");
            }
        };
        BdpTask.Builder builderBuildTask = c480220Ild.buildTask("getPrivacyPhoneSchema");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
        }
        builderBuildTask.lifecycleOnlyDestroy(c480220Ild.LIZ);
        builderBuildTask.onIO();
        builderBuildTask.runnable(runnable);
        builderBuildTask.start();
    }

    public final void showPrivacyPhoneConfirmDialog(final BdpAppContext bdpAppContext, String str, final ExtendOperateListener<ICallManager.CallPhoneError> extendOperateListener) {
        if (((ForeBackgroundService) bdpAppContext.getService(ForeBackgroundService.class)).isBackgroundOrGoingBackground()) {
            extendOperateListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createSpecifyCommonError(ResultType.ERROR_APP_BACKGROUND, null));
            return;
        }
        EventSubscriber eventSubscriberGenerateEventSubscriber = generateEventSubscriber(bdpAppContext, extendOperateListener);
        getBulletService().registerEventSubscriber(bdpAppContext.getAppInfo().getAppId(), "life_governance_inlet_close_secret_num", eventSubscriberGenerateEventSubscriber);
        getBulletService().registerEventSubscriber(bdpAppContext.getAppInfo().getAppId(), "life_governance_inlet_call_secret_num", eventSubscriberGenerateEventSubscriber);
        getBulletService().openMiniAppDynamicContainer(bdpAppContext, new StartUpParam("make_phone_call", ContainerType.LYNX_POPUP.getValue(), null, str, null, null, false), new IBulletLifecycleListener() { // from class: com.tt.miniapp.util.phonecall.PhoneCallHelper.showPrivacyPhoneConfirmDialog.1
            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
            public void onOpen() {
                if (DebugUtil.DEBUG) {
                    BdpLogger.d("PhoneCallHelper", "onOpen");
                }
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
            public void onLoadSuccess(String containerId) {
                Intrinsics.checkNotNullParameter(containerId, "containerId");
                if (DebugUtil.DEBUG) {
                    BdpLogger.d("PhoneCallHelper", "onLoadSuccess");
                }
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
            public void onLoadFailed(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                if (DebugUtil.DEBUG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onLoadFailed, errMsg:");
                    sb.append(throwable.getMessage());
                    BdpLogger.d("PhoneCallHelper", StringBuilderCache.release(sb));
                }
                extendOperateListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createNativeException(throwable));
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
            public void onClose(String containerId) {
                Intrinsics.checkNotNullParameter(containerId, "containerId");
                if (DebugUtil.DEBUG) {
                    BdpLogger.d("PhoneCallHelper", "onClose");
                }
                PhoneCallHelper phoneCallHelper = PhoneCallHelper.INSTANCE;
                if (phoneCallHelper.getBulletService().unregisterEventSubscriber(bdpAppContext.getAppInfo().getAppId(), "life_governance_inlet_close_secret_num") || phoneCallHelper.getBulletService().unregisterEventSubscriber(bdpAppContext.getAppInfo().getAppId(), "life_governance_inlet_call_secret_num")) {
                    extendOperateListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createCustomizeFail(ICallManager.CallPhoneError.ERROR_TIMEOUT));
                }
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
            public void onLoadFailed(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (DebugUtil.DEBUG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onLoadFailed, errMsg:");
                    sb.append(msg);
                    BdpLogger.d("PhoneCallHelper", StringBuilderCache.release(sb));
                }
                extendOperateListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createInternalError(msg));
            }
        });
    }

    @JvmStatic
    public static final void makePhoneCall(BdpAppContext context, String phone, boolean z, ExtendOperateListener<ICallManager.CallPhoneError> listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(listener, "listener");
        PhoneCallHelper phoneCallHelper = INSTANCE;
        phoneCallHelper.mpMakePhoneCall(context, z);
        phoneCallHelper.getNeedPrivacyPhoneConfirm(context, z, new ALambdaS93S1200000_11(context, (BdpAppContext) phone, (String) listener, (ExtendOperateListener<ICallManager.CallPhoneError>) 3));
    }
}
