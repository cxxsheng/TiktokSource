package com.ss.android.ugc.aweme.miniapp.bdp.service.share;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService;
import com.bytedance.bdp.appbase.service.protocol.host.method.IHostEventCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareBaseInfo;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareDialogCallback;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.im.service.model.FloatingTipsParams;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.miniapp.EventMapBuilder;
import com.ss.android.ugc.aweme.miniapp.utils.DataConvertUtils;
import com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IIMDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.ContactShareHelper;
import com.ss.android.ugc.aweme.port.in.IAVShootMobService;
import com.ss.android.ugc.aweme.services.IAVServiceProxy;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.tt.miniapp.settings.util.SettingsUtil;
import com.tt.miniapp.share.ScreenShotShareManager;
import com.tt.miniapp.share.ShareExperimentHelper;
import com.tt.miniapphost.process.HostProcessBridge;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.util.ProcessIpcUtil;
import com.tt.option.share.ShareInfoModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS154S0400000_35;
import kotlin.jvm.internal.ALambdaS211S1100000_35;
import kotlin.jvm.internal.ALambdaS309S0300000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class BdpShareServiceImpl implements BdpShareService {
    public static final ConcurrentLinkedQueue<Pair<String, List<Object>>> c;
    public static final ConcurrentHashMap<String, BdpShareCallback> d;
    public final String a = "BdpShareService";
    public BdpShareCallback b;

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService
    public final boolean auditShareInfo() {
        return true;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService
    public final boolean isSupportPictureToken() {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService
    public final boolean solidifyImageWhenImageShare() {
        return true;
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService
    public final void clearShareInfo() {
        c.clear();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService
    public final Pair<String, List<Object>> getNextShareInfo() {
        return c.poll();
    }

    static {
        new Companion(0);
        c = new ConcurrentLinkedQueue<>();
        d = new ConcurrentHashMap<>();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService
    public final void registerShareCallback(BdpShareCallback bdpShareCallback) {
        this.b = bdpShareCallback;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService
    public final boolean isShareToDailyEnable(int i) {
        return ShareExperimentHelper.INSTANCE.isShareToDailyEnable(i);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService
    public final void addShareInfo(Pair<String, ? extends List<? extends Object>> shareInfo) {
        Intrinsics.checkNotNullParameter(shareInfo, "shareInfo");
        c.offer(shareInfo);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService
    public final boolean isBlockChannelDefault(String str, boolean z) {
        if (!z) {
            return false;
        }
        if (!TextUtils.equals(str, UGCMonitor.TYPE_VIDEO) && !TextUtils.equals(str, "poi")) {
            return false;
        }
        return true;
    }

    public static void LIZ(String str, BdpShareBaseInfo shareInfoModel, String eventName) {
        ShareInfoModel shareInfoModel2;
        BdpAppContext bdpAppContext;
        Intrinsics.checkNotNullParameter(shareInfoModel, "shareInfoModel");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ConcurrentHashMap<String, BdpShareCallback> concurrentHashMap = d;
        TypeIntrinsics.asMutableMap(concurrentHashMap).remove(str);
        if (concurrentHashMap.size() == 0 && (shareInfoModel instanceof ShareInfoModel) && (shareInfoModel2 = (ShareInfoModel) shareInfoModel) != null && (bdpAppContext = shareInfoModel2.appContext) != null) {
            ((HostMethodCtxService) bdpAppContext.getService(HostMethodCtxService.class)).removeHostEventListener(eventName);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService
    public final void openShareDialog(final Activity activity, BdpShareBaseInfo bdpShareBaseInfo, final BdpShareDialogCallback bdpShareDialogCallback, boolean z) {
        String str;
        boolean z2;
        String str2;
        ShareInfoModel shareInfoModel;
        IAppInfo appInfo;
        MetaInfo metaInfo;
        BdpShareBaseInfo.ShareAppInfo shareAppInfo;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
        intent.putExtra("proxy_type", 24);
        JSONArray jSONArray = null;
        if (bdpShareBaseInfo != null) {
            str = bdpShareBaseInfo.innerChannel;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "") && Intrinsics.areEqual(bdpShareBaseInfo.from, "imCoupon")) {
            z2 = false;
        } else {
            z2 = true;
        }
        intent.putExtra("extra_data", z2);
        if (bdpShareBaseInfo != null && (shareAppInfo = bdpShareBaseInfo.shareAppInfo) != null) {
            str2 = shareAppInfo.appId;
        } else {
            str2 = null;
        }
        if ((bdpShareBaseInfo instanceof ShareInfoModel) && (shareInfoModel = (ShareInfoModel) bdpShareBaseInfo) != null && (appInfo = shareInfoModel.getAppInfo()) != null && (metaInfo = appInfo.getMetaInfo()) != null) {
            jSONArray = metaInfo.category;
        }
        intent.putExtra("blockChannels", ShareExperimentHelper.INSTANCE.getBlockChannels(str2, jSONArray));
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.share.BdpShareServiceImpl.openShareDialog.1
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcConnectError() {
                BdpLogger.e(BdpShareServiceImpl.this.a, "open share dialog ipc error");
                BdpShareDialogCallback bdpShareDialogCallback2 = bdpShareDialogCallback;
                if (bdpShareDialogCallback2 != null) {
                    bdpShareDialogCallback2.onCancel();
                }
            }

            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) {
                JSONArray jSONArray2 = null;
                if (bundle == null) {
                    BdpShareCallback bdpShareCallback = BdpShareServiceImpl.this.b;
                    if (bdpShareCallback != null) {
                        bdpShareCallback.onFail("call back data is null", null);
                        return;
                    }
                    BdpShareDialogCallback bdpShareDialogCallback2 = bdpShareDialogCallback;
                    if (bdpShareDialogCallback2 == null) {
                        return;
                    }
                    bdpShareDialogCallback2.onCancel();
                    return;
                }
                String string = bundle.getString("proxy_final_result");
                if (bundle.getBoolean("proxy_result")) {
                    if (bundle.getBoolean("isItemClick")) {
                        BdpShareDialogCallback bdpShareDialogCallback3 = bdpShareDialogCallback;
                        if (bdpShareDialogCallback3 == null) {
                            return;
                        }
                        bdpShareDialogCallback3.onItemClick(string, bundle.getBoolean("canCallback"));
                        return;
                    }
                    String str3 = BdpShareServiceImpl.this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("open share dialog success, result=");
                    sb.append(string);
                    BdpLogger.i(str3, StringBuilderCache.release(sb));
                    ArrayList arrayList = new ArrayList();
                    int i = bundle.getInt("proxy_event_extra");
                    for (int i2 = 0; i2 < i; i2++) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("proxy_event_extra");
                        sb2.append(i2);
                        Serializable serializable = bundle.getSerializable(StringBuilderCache.release(sb2));
                        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMContact");
                        arrayList.add(serializable);
                    }
                    IIMDepend iMDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getIMDepend();
                    if (iMDepend != null) {
                        Activity activity2 = activity;
                        jSONArray2 = null;
                        iMDepend.showImSnackBar(activity2, arrayList, new FloatingTipsParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity2.getWindow()), null, null, null, null, null, 62), null, null);
                    }
                    BdpShareCallback bdpShareCallback2 = BdpShareServiceImpl.this.b;
                    if (bdpShareCallback2 != null) {
                        bdpShareCallback2.onSuccess(string, jSONArray2);
                        return;
                    }
                    BdpShareDialogCallback bdpShareDialogCallback4 = bdpShareDialogCallback;
                    if (bdpShareDialogCallback4 == null) {
                        return;
                    }
                    bdpShareDialogCallback4.onSuccess(string);
                    return;
                }
                if (bundle.getBoolean("proxy_cancel")) {
                    BdpShareCallback bdpShareCallback3 = BdpShareServiceImpl.this.b;
                    if (bdpShareCallback3 != null) {
                        bdpShareCallback3.onCancel(string);
                        return;
                    }
                    BdpShareDialogCallback bdpShareDialogCallback5 = bdpShareDialogCallback;
                    if (bdpShareDialogCallback5 == null) {
                        return;
                    }
                    bdpShareDialogCallback5.onCancel();
                    return;
                }
                String str4 = BdpShareServiceImpl.this.a;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("open share dialog fail, result=");
                sb3.append(string);
                BdpLogger.i(str4, StringBuilderCache.release(sb3));
                BdpShareCallback bdpShareCallback4 = BdpShareServiceImpl.this.b;
                if (bdpShareCallback4 == null) {
                    return;
                }
                bdpShareCallback4.onFail(string, null);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService
    public final boolean share(final Activity activity, final BdpShareBaseInfo shareInfoModel, BdpShareCallback bdpShareCallback, BdpShareCallback bdpShareCallback2) throws JSONException {
        JSONObject jsonHostFirst;
        BdpAppContext bdpAppContext;
        ShareInfoModel shareInfoModel2;
        IAppInfo appInfo;
        SchemaInfo schemeInfo;
        ShareInfoModel shareInfoModel3;
        BdpAppContext bdpAppContext2;
        boolean zOptBoolean;
        final BdpShareCallback bdpShareCallback3 = bdpShareCallback;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shareInfoModel, "shareInfoModel");
        if (bdpShareCallback3 == null) {
            bdpShareCallback3 = this.b;
        }
        if (shareInfoModel.shareAppInfo == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appid:");
        sb.append(shareInfoModel.shareAppInfo.appId);
        sb.append(" query:");
        sb.append(shareInfoModel.queryString);
        sb.append(" has_extra_data:");
        sb.append(shareInfoModel.getExtraString());
        BdpLogger.i("share_info_extra_checker", StringBuilderCache.release(sb));
        IMonitorDepend monitorDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getMonitorDepend();
        if (monitorDepend != null) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("appid", shareInfoModel.shareAppInfo.appId);
            eventMapBuilder.appendParam("schema", shareInfoModel.shareAppInfo.schema);
            eventMapBuilder.appendParam("query", shareInfoModel.queryString);
            eventMapBuilder.appendParam("has_extra", !TextUtils.isEmpty(shareInfoModel.getExtraString()) ? 1 : 0);
            monitorDepend.onEventV3("share_info_model", eventMapBuilder.builder());
        }
        String schema = null;
        Map<String, String> shootCommonParams = null;
        enterFromMerge = null;
        enterFromMerge = null;
        enterFromMerge = null;
        String enterFromMerge = null;
        if (TextUtils.equals("screenshot", shareInfoModel.from)) {
            if (shareInfoModel.isVideoShare) {
                VideoShareHelper videoShareHelper = VideoShareHelper.LIZ;
                Intrinsics.checkNotNull(shareInfoModel, "null cannot be cast to non-null type com.tt.option.share.ShareInfoModel");
                ShareInfoModel shareInfoModel4 = (ShareInfoModel) shareInfoModel;
                videoShareHelper.getClass();
                Intrinsics.checkNotNullParameter(shareInfoModel4, "shareInfoModel");
                if (!TextUtils.equals(UGCMonitor.TYPE_VIDEO, shareInfoModel4.innerChannel)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("not video channel share , channel =  ");
                    sb2.append(shareInfoModel4.innerChannel);
                    BdpLogger.e("VideoShareHelper", StringBuilderCache.release(sb2));
                } else {
                    Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
                    intent.addFlags(268435456);
                    shareInfoModel4.shareExtra.updateData("deletable", Boolean.TRUE);
                    VideoShareHelper.LIZ(activity, shareInfoModel4, intent, 2, false);
                    intent.putExtra("micro_app_title", shareInfoModel4.title);
                    intent.putExtra("micro_app_screen_shot_path", shareInfoModel4.screenShotPath);
                    JSONObject jSONObject = (JSONObject) shareInfoModel4.shareExtra.getData("anchor");
                    if (jSONObject != null) {
                        zOptBoolean = jSONObject.optBoolean("show", true);
                    } else {
                        zOptBoolean = true;
                    }
                    intent.putExtra("micro_app_anchor_enable", zOptBoolean);
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("openImageVideoEdit, creationId = ");
                    sb3.append(string);
                    BdpLogger.d("VideoShareHelper", StringBuilderCache.release(sb3));
                    intent.putExtra("creation_id", string);
                    intent.putExtra("shoot_way", "mp_share_page");
                    ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new VideoShareHelper$fillCrossProcessCallBack$1(bdpShareCallback3, null));
                    intent.putExtra("proxy_type", 5);
                    intent.putExtra("call_time", System.currentTimeMillis());
                    VideoShareHelper.LJFF(activity, intent);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("shoot_way", "mp_share_page");
                    jSONObject2.put("creation_id", string);
                    IAVServiceProxy iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false);
                    if (iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin != null) {
                        IAVShootMobService shootMobService = iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin.getShootMobService();
                        if (shootMobService != null) {
                            shootCommonParams = shootMobService.getShootCommonParams();
                        }
                        ExtensionsKt.putAll(jSONObject2, shootCommonParams);
                    }
                    HostProcessBridge.logEvent("shoot", jSONObject2);
                    return true;
                }
            } else {
                Intent intent2 = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
                intent2.putExtra("proxy_type", 4);
                intent2.putExtra("micro_app_schema", shareInfoModel.shareAppInfo.schema);
                intent2.putExtra("micro_app_screen_shot_path", shareInfoModel.screenShotPath);
                intent2.putExtra("micro_app_id", shareInfoModel.shareAppInfo.appId);
                ProcessIpcUtil.fillCrossProcessCallbackIntent(intent2, new IpcCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.share.BdpShareServiceImpl$dealWithScreenShotShare$1
                    @Override // com.tt.miniapphost.process.callback.IpcCallback
                    public final void onIpcConnectError() {
                        BdpShareCallback bdpShareCallback4 = bdpShareCallback3;
                        if (bdpShareCallback4 != null) {
                            bdpShareCallback4.onFail("ipc fail", null);
                        }
                    }

                    @Override // com.tt.miniapphost.process.callback.IpcCallback
                    public final void onIpcCallback(Bundle bundle) {
                        if (bundle == null) {
                            BdpShareCallback bdpShareCallback4 = bdpShareCallback3;
                            if (bdpShareCallback4 != null) {
                                bdpShareCallback4.onFail(null, null);
                                return;
                            }
                            return;
                        }
                        if (bundle.getBoolean("proxy_result")) {
                            BdpShareCallback bdpShareCallback5 = bdpShareCallback3;
                            if (bdpShareCallback5 == null) {
                                return;
                            }
                            bdpShareCallback5.onSuccess("{}", null);
                            return;
                        }
                        if (!TextUtils.isEmpty(bundle.getString("proxy_event"))) {
                            BdpShareCallback bdpShareCallback6 = bdpShareCallback3;
                            if (bdpShareCallback6 == null) {
                                return;
                            }
                            bdpShareCallback6.onProcessEvent(bundle.getString("proxy_event"), bundle.getString("proxy_event_extra"));
                            return;
                        }
                        BdpShareCallback bdpShareCallback7 = bdpShareCallback3;
                        if (bdpShareCallback7 != null) {
                            bdpShareCallback7.onCancel("{}");
                        }
                        ScreenShotShareManager.INSTANCE.setSharing(false);
                    }
                });
                IRouterDepend routerDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getRouterDepend();
                if (routerDepend != null) {
                    routerDepend.openQrShareActivity(activity, intent2, DataConvertUtils.convertToMicroShareInfo(shareInfoModel), new OnMicroShareEventListener() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.share.BdpShareServiceImpl$getShareListener$1
                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final /* synthetic */ void onDialogHide(String str) {
                            OnMicroShareEventListener.CC.$default$onDialogHide(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onItemClick(String str, boolean z) {
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onCancel(String str) {
                            BdpShareCallback bdpShareCallback4 = bdpShareCallback3;
                            if (bdpShareCallback4 != null) {
                                bdpShareCallback4.onCancel(str);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onFail(String str) {
                            BdpShareCallback bdpShareCallback4 = bdpShareCallback3;
                            if (bdpShareCallback4 != null) {
                                bdpShareCallback4.onFail(str, null);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onSuccess(String str) {
                            BdpShareCallback bdpShareCallback4 = bdpShareCallback3;
                            if (bdpShareCallback4 != null) {
                                bdpShareCallback4.onSuccess(str, null);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onDialogShow(String str) {
                            BdpShareCallback bdpShareCallback4;
                            if (TextUtils.equals(str, "screenshot_qrcode") && (bdpShareCallback4 = bdpShareCallback3) != null) {
                                bdpShareCallback4.onProcessEvent("screenshot_qrcode_share_dialog_show", "{}");
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onFail(String str, List<Object> list) {
                            onFail(str);
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onDialogClick(String str, String str2) {
                            BdpShareCallback bdpShareCallback4;
                            if (TextUtils.equals(str, "screenshot_qrcode") && (bdpShareCallback4 = bdpShareCallback3) != null) {
                                bdpShareCallback4.onProcessEvent("screenshot_qrcode_share_dialog_click", str2);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onSuccess(String str, List<Object> list) {
                            JSONObject jSONObjectSafeToJsonObj = JsonUtils.Companion.safeToJsonObj(str);
                            com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.putAll(jSONObjectSafeToJsonObj, ContactShareHelper.INSTANCE.mapAnyToShareResult(list));
                            onSuccess(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectSafeToJsonObj));
                        }
                    });
                    return true;
                }
            }
            return true;
        }
        if (TextUtils.equals(UGCMonitor.TYPE_VIDEO, shareInfoModel.innerChannel) && (shareInfoModel instanceof ShareInfoModel)) {
            return VideoShareHelper.LIZ.LIZJ(activity, (ShareInfoModel) shareInfoModel, bdpShareCallback3, bdpShareCallback2);
        }
        if (TextUtils.equals("fancyCodeShare", shareInfoModel.innerChannel)) {
            BdpPool.runOnMain(new ALambdaS309S0300000_35(activity, shareInfoModel, bdpShareCallback3, 17));
        } else if (TextUtils.equals("aweme_friend", shareInfoModel.innerChannel)) {
            IRouterDepend routerDepend2 = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getRouterDepend();
            if (routerDepend2 != null) {
                routerDepend2.openShareGameActivity(activity, DataConvertUtils.convertToMicroShareInfo(shareInfoModel));
                return true;
            }
        } else if (TextUtils.equals(shareInfoModel.shareType, "copy")) {
            IBaseLibDepend baseLibDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
            if (baseLibDepend != null) {
                baseLibDepend.copyLink(activity, shareInfoModel.outerShareUrl);
            }
            if (bdpShareCallback3 != null) {
                bdpShareCallback3.onSuccess("success", null);
                return true;
            }
        } else {
            if (TextUtils.equals(shareInfoModel.shareType, "chat_mergeIM")) {
                ((AwemeIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeIpcProvider.class)).updateShareDialogInfo(DataConvertUtils.convertToMicroShareInfo(shareInfoModel));
                return true;
            }
            String str = "mp_more_selected_friendlist";
            if (!TextUtils.equals(shareInfoModel.shareType, "chat_merge") && !TextUtils.equals(shareInfoModel.from, "quick_share_more") && !TextUtils.equals(shareInfoModel.from, "rewardVideo")) {
                if (!TextUtils.equals(shareInfoModel.shareType, "weixin") && !TextUtils.equals(shareInfoModel.shareType, "qq") && !TextUtils.equals(shareInfoModel.shareType, "qzone") && !TextUtils.equals(shareInfoModel.shareType, "weixin_moments")) {
                    if (TextUtils.equals(shareInfoModel.from, "quick_share")) {
                        Pair<String, List<Object>> nextShareInfo = getNextShareInfo();
                        if (nextShareInfo != null) {
                            String first = nextShareInfo.getFirst();
                            Bundle bundle = new Bundle();
                            final List<Object> second = nextShareInfo.getSecond();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : second) {
                                if (obj instanceof Serializable) {
                                    arrayList.add(obj);
                                }
                            }
                            Iterator it = arrayList.iterator();
                            int i = 0;
                            while (it.hasNext()) {
                                Object next = it.next();
                                int i2 = i + 1;
                                if (i < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                bundle.putSerializable(String.valueOf(i), (Serializable) next);
                                i = i2;
                            }
                            BdpLogger.i(this.a, "send message{" + first + "} to " + second.size() + " contacts from quick_share");
                            Intent intent3 = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
                            intent3.putExtra("proxy_type", 25);
                            intent3.putExtra("enter_from", "mp_more_selected_friendlist");
                            intent3.putExtra("extra_data", DataConvertUtils.convertToMicroShareInfo(shareInfoModel));
                            intent3.putExtra("contactList", bundle);
                            intent3.putExtra("contactListSize", bundle.size());
                            intent3.putExtra("message", first);
                            ProcessIpcUtil.fillCrossProcessCallbackIntent(intent3, new IpcCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.share.BdpShareServiceImpl.share.3
                                @Override // com.tt.miniapphost.process.callback.IpcCallback
                                public final void onIpcConnectError() {
                                    BdpLogger.e(this.a, "open share dialog ipc error");
                                    BdpShareCallback bdpShareCallback4 = bdpShareCallback3;
                                    if (bdpShareCallback4 != null) {
                                        bdpShareCallback4.onFail("ipc fail", null);
                                    }
                                }

                                @Override // com.tt.miniapphost.process.callback.IpcCallback
                                public final void onIpcCallback(Bundle bundle2) {
                                    if (bundle2 == null) {
                                        BdpShareCallback bdpShareCallback4 = bdpShareCallback3;
                                        if (bdpShareCallback4 != null) {
                                            bdpShareCallback4.onFail("data is null", null);
                                            return;
                                        }
                                        return;
                                    }
                                    String string2 = bundle2.getString("proxy_final_result");
                                    if (bundle2.getBoolean("proxy_result")) {
                                        String str2 = this.a;
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("share directly success, result=");
                                        sb4.append(string2);
                                        BdpLogger.i(str2, StringBuilderCache.release(sb4));
                                        IIMDepend iMDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getIMDepend();
                                        if (iMDepend != null) {
                                            Activity activity2 = activity;
                                            iMDepend.showImSnackBar(activity2, second, new FloatingTipsParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity2.getWindow()), null, null, null, null, null, 62), null, null);
                                        }
                                        BdpShareCallback bdpShareCallback5 = bdpShareCallback3;
                                        if (bdpShareCallback5 == null) {
                                            return;
                                        }
                                        bdpShareCallback5.onSuccess(string2, null);
                                        return;
                                    }
                                    String str3 = this.a;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("share directly fail, result=");
                                    sb5.append(string2);
                                    BdpLogger.i(str3, StringBuilderCache.release(sb5));
                                    BdpShareCallback bdpShareCallback6 = bdpShareCallback3;
                                    if (bdpShareCallback6 == null) {
                                        return;
                                    }
                                    bdpShareCallback6.onFail(string2, null);
                                }
                            });
                            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent3);
                            return true;
                        }
                        if (bdpShareCallback3 != null) {
                            bdpShareCallback3.onFail("share info is null", null);
                            return true;
                        }
                    } else if (!TextUtils.equals(shareInfoModel.innerChannel, "share_to_story") && !TextUtils.equals(shareInfoModel.shareType, "share_to_story")) {
                        IRouterDepend routerDepend3 = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getRouterDepend();
                        if (routerDepend3 != null) {
                            routerDepend3.openShareCommandDialog(activity, DataConvertUtils.convertToMicroShareInfo(shareInfoModel), new OnMicroShareEventListener() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.share.BdpShareServiceImpl$getShareListener$1
                                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                                public final /* synthetic */ void onDialogHide(String str2) {
                                    OnMicroShareEventListener.CC.$default$onDialogHide(this, str2);
                                }

                                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                                public final void onItemClick(String str2, boolean z) {
                                }

                                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                                public final void onCancel(String str2) {
                                    BdpShareCallback bdpShareCallback4 = bdpShareCallback3;
                                    if (bdpShareCallback4 != null) {
                                        bdpShareCallback4.onCancel(str2);
                                    }
                                }

                                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                                public final void onFail(String str2) {
                                    BdpShareCallback bdpShareCallback4 = bdpShareCallback3;
                                    if (bdpShareCallback4 != null) {
                                        bdpShareCallback4.onFail(str2, null);
                                    }
                                }

                                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                                public final void onSuccess(String str2) {
                                    BdpShareCallback bdpShareCallback4 = bdpShareCallback3;
                                    if (bdpShareCallback4 != null) {
                                        bdpShareCallback4.onSuccess(str2, null);
                                    }
                                }

                                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                                public final void onDialogShow(String str2) {
                                    BdpShareCallback bdpShareCallback4;
                                    if (TextUtils.equals(str2, "screenshot_qrcode") && (bdpShareCallback4 = bdpShareCallback3) != null) {
                                        bdpShareCallback4.onProcessEvent("screenshot_qrcode_share_dialog_show", "{}");
                                    }
                                }

                                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                                public final void onFail(String str2, List<Object> list) {
                                    onFail(str2);
                                }

                                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                                public final void onDialogClick(String str2, String str22) {
                                    BdpShareCallback bdpShareCallback4;
                                    if (TextUtils.equals(str2, "screenshot_qrcode") && (bdpShareCallback4 = bdpShareCallback3) != null) {
                                        bdpShareCallback4.onProcessEvent("screenshot_qrcode_share_dialog_click", str22);
                                    }
                                }

                                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                                public final void onSuccess(String str2, List<Object> list) {
                                    JSONObject jSONObjectSafeToJsonObj = JsonUtils.Companion.safeToJsonObj(str2);
                                    com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.putAll(jSONObjectSafeToJsonObj, ContactShareHelper.INSTANCE.mapAnyToShareResult(list));
                                    onSuccess(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectSafeToJsonObj));
                                }
                            });
                            return true;
                        }
                    } else {
                        BdpLogger.i(this.a, "share_to_story:start");
                        Intent intent4 = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("miniapp_");
                        sb4.append(shareInfoModel.shareAppInfo.appId);
                        sb4.append('_');
                        sb4.append(UUID.randomUUID());
                        final String strRelease = StringBuilderCache.release(sb4);
                        if (bdpShareCallback3 != null) {
                            d.put(strRelease, bdpShareCallback3);
                        }
                        IHostEventCallback iHostEventCallback = new IHostEventCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.share.BdpShareServiceImpl.share.5
                            public final /* synthetic */ String LIZ = "publish_callback";

                            @Override // com.bytedance.bdp.appbase.service.protocol.host.method.IHostEventCallback
                            public void onEventCallback(JSONObject jSONObject3) {
                                String strOptString;
                                String strOptString2;
                                if (jSONObject3 != null) {
                                    strOptString = jSONObject3.optString("react_id");
                                } else {
                                    strOptString = null;
                                }
                                BdpShareCallback bdpShareCallback4 = BdpShareServiceImpl.d.get(strOptString);
                                if (bdpShareCallback4 != null) {
                                    String str2 = BdpShareServiceImpl.this.a;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("share_to_story:params:");
                                    sb5.append(FormatExtensionKtKt.toJSONString(jSONObject3));
                                    BdpLogger.i(str2, StringBuilderCache.release(sb5));
                                    if (jSONObject3 != null && (strOptString2 = jSONObject3.optString("type")) != null) {
                                        int iHashCode = strOptString2.hashCode();
                                        if (iHashCode != -441938006) {
                                            if (iHashCode != -356190867) {
                                                if (iHashCode == 1062405331 && strOptString2.equals("publish_success")) {
                                                    bdpShareCallback4.onSuccess("success", null);
                                                    BdpShareServiceImpl bdpShareServiceImpl = BdpShareServiceImpl.this;
                                                    BdpShareBaseInfo bdpShareBaseInfo = shareInfoModel;
                                                    String str3 = this.LIZ;
                                                    bdpShareServiceImpl.getClass();
                                                    BdpShareServiceImpl.LIZ(strOptString, bdpShareBaseInfo, str3);
                                                    BdpShareServiceImpl bdpShareServiceImpl2 = BdpShareServiceImpl.this;
                                                    Activity context = activity;
                                                    String content = BrandService.INSTANCE.getString("已转发到{social_brand}");
                                                    bdpShareServiceImpl2.getClass();
                                                    Intrinsics.checkNotNullParameter(context, "context");
                                                    Intrinsics.checkNotNullParameter(content, "content");
                                                    BdpPool.runOnMain(new ALambdaS211S1100000_35(context, content, 10));
                                                    return;
                                                }
                                                return;
                                            }
                                            if (!strOptString2.equals("publish_failed")) {
                                                return;
                                            }
                                            bdpShareCallback4.onFail("fail", null);
                                            BdpShareServiceImpl bdpShareServiceImpl3 = BdpShareServiceImpl.this;
                                            BdpShareBaseInfo bdpShareBaseInfo2 = shareInfoModel;
                                            String str4 = this.LIZ;
                                            bdpShareServiceImpl3.getClass();
                                            BdpShareServiceImpl.LIZ(strOptString, bdpShareBaseInfo2, str4);
                                            return;
                                        }
                                        if (!strOptString2.equals("publish_cancel")) {
                                            return;
                                        }
                                        bdpShareCallback4.onCancel("cancel");
                                        BdpShareServiceImpl bdpShareServiceImpl4 = BdpShareServiceImpl.this;
                                        BdpShareBaseInfo bdpShareBaseInfo3 = shareInfoModel;
                                        String str5 = this.LIZ;
                                        bdpShareServiceImpl4.getClass();
                                        BdpShareServiceImpl.LIZ(strOptString, bdpShareBaseInfo3, str5);
                                    }
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super("publish_callback");
                            }
                        };
                        boolean z = shareInfoModel instanceof ShareInfoModel;
                        if (z && (shareInfoModel3 = (ShareInfoModel) shareInfoModel) != null && (bdpAppContext2 = shareInfoModel3.appContext) != null) {
                            ((HostMethodCtxService) bdpAppContext2.getService(HostMethodCtxService.class)).addHostEventListener(iHostEventCallback);
                        }
                        intent4.putExtra("react_id", strRelease);
                        intent4.putExtra("proxy_type", 27);
                        if (z && (shareInfoModel2 = (ShareInfoModel) shareInfoModel) != null) {
                            bdpAppContext = shareInfoModel2.appContext;
                            if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null && (schemeInfo = appInfo.getSchemeInfo()) != null) {
                                enterFromMerge = schemeInfo.getEnterFromMerge();
                            }
                        } else {
                            bdpAppContext = null;
                        }
                        intent4.putExtra("enter_from_merge", enterFromMerge);
                        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent4, new IpcCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.share.BdpShareServiceImpl.share.6
                            @Override // com.tt.miniapphost.process.callback.IpcCallback
                            public final void onIpcConnectError() {
                                BdpLogger.e(this.a, "share_to_story:ipc error");
                                BdpShareCallback bdpShareCallback4 = bdpShareCallback3;
                                if (bdpShareCallback4 != null) {
                                    bdpShareCallback4.onFail("ipc fail", null);
                                }
                            }

                            @Override // com.tt.miniapphost.process.callback.IpcCallback
                            public final void onIpcCallback(Bundle bundle2) {
                                if (bundle2 != null && Intrinsics.areEqual("cancel", bundle2.getString("proxy_final_result"))) {
                                    BdpShareCallback bdpShareCallback4 = bdpShareCallback3;
                                    if (bdpShareCallback4 != null) {
                                        bdpShareCallback4.onCancel("cancel");
                                    }
                                    BdpShareServiceImpl bdpShareServiceImpl = this;
                                    String str2 = strRelease;
                                    BdpShareBaseInfo bdpShareBaseInfo = shareInfoModel;
                                    bdpShareServiceImpl.getClass();
                                    BdpShareServiceImpl.LIZ(str2, bdpShareBaseInfo, "publish_callback");
                                    BdpLogger.i(this.a, "share_to_story:onIpcCallback:cancel");
                                }
                            }
                        });
                        if (TextUtils.isEmpty(shareInfoModel.imageUrl) && bdpAppContext != null) {
                            BdpPool.runOnAsyncIfMain(new ALambdaS154S0400000_35(bdpAppContext, intent4, shareInfoModel, activity, 3));
                            return true;
                        }
                        intent4.putExtra("extra_data", DataConvertUtils.convertToMicroShareInfo(shareInfoModel));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent4);
                        return true;
                    }
                } else {
                    if (shareInfoModel.shareAppInfo.type == 2 && (jsonHostFirst = SettingsUtil.getJsonHostFirst("bdp_share_token")) != null && jsonHostFirst.optInt("open", 0) == 1) {
                        SchemaInfo.Builder builder = new SchemaInfo.Builder(shareInfoModel.shareAppInfo.schema);
                        String SHARE_TOKEN = MicroConstants.Scene.SHARE_TOKEN;
                        Intrinsics.checkNotNullExpressionValue(SHARE_TOKEN, "SHARE_TOKEN");
                        builder.scene(SHARE_TOKEN);
                        String shareToken = shareInfoModel.shareToken;
                        Intrinsics.checkNotNullExpressionValue(shareToken, "shareToken");
                        builder.customField("share_token", shareToken);
                        builder.bdpLogLaunchFrom("share");
                        builder.bdpLogLocation("share_token");
                        SchemaInfo schemaInfoBuild = builder.build();
                        IRouterDepend routerDepend4 = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getRouterDepend();
                        if (routerDepend4 != null) {
                            BdpShareBaseInfo.ShareAppInfo shareAppInfo = shareInfoModel.shareAppInfo;
                            String str2 = shareAppInfo.appId;
                            String str3 = shareAppInfo.appName;
                            if (schemaInfoBuild != null) {
                                schema = schemaInfoBuild.toSchema();
                            }
                            routerDepend4.showCommandDialog(activity, str2, str3, schema, shareInfoModel.shareType, new OnMicroShareEventListener() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.share.BdpShareServiceImpl$getShareListener$1
                                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                                public final /* synthetic */ void onDialogHide(String str22) {
                                    OnMicroShareEventListener.CC.$default$onDialogHide(this, str22);
                                }

                                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                                public final void onItemClick(String str22, boolean z2) {
                                }

                                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                                public final void onCancel(String str22) {
                                    BdpShareCallback bdpShareCallback4 = bdpShareCallback3;
                                    if (bdpShareCallback4 != null) {
                                        bdpShareCallback4.onCancel(str22);
                                    }
                                }

                                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                                public final void onFail(String str22) {
                                    BdpShareCallback bdpShareCallback4 = bdpShareCallback3;
                                    if (bdpShareCallback4 != null) {
                                        bdpShareCallback4.onFail(str22, null);
                                    }
                                }

                                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                                public final void onSuccess(String str22) {
                                    BdpShareCallback bdpShareCallback4 = bdpShareCallback3;
                                    if (bdpShareCallback4 != null) {
                                        bdpShareCallback4.onSuccess(str22, null);
                                    }
                                }

                                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                                public final void onDialogShow(String str22) {
                                    BdpShareCallback bdpShareCallback4;
                                    if (TextUtils.equals(str22, "screenshot_qrcode") && (bdpShareCallback4 = bdpShareCallback3) != null) {
                                        bdpShareCallback4.onProcessEvent("screenshot_qrcode_share_dialog_show", "{}");
                                    }
                                }

                                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                                public final void onFail(String str22, List<Object> list) {
                                    onFail(str22);
                                }

                                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                                public final void onDialogClick(String str22, String str222) {
                                    BdpShareCallback bdpShareCallback4;
                                    if (TextUtils.equals(str22, "screenshot_qrcode") && (bdpShareCallback4 = bdpShareCallback3) != null) {
                                        bdpShareCallback4.onProcessEvent("screenshot_qrcode_share_dialog_click", str222);
                                    }
                                }

                                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                                public final void onSuccess(String str22, List<Object> list) {
                                    JSONObject jSONObjectSafeToJsonObj = JsonUtils.Companion.safeToJsonObj(str22);
                                    com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.putAll(jSONObjectSafeToJsonObj, ContactShareHelper.INSTANCE.mapAnyToShareResult(list));
                                    onSuccess(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectSafeToJsonObj));
                                }
                            });
                        }
                        return true;
                    }
                    IRouterDepend routerDepend5 = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getRouterDepend();
                    if (routerDepend5 != null) {
                        routerDepend5.openShareCommandDialog(activity, DataConvertUtils.convertToMicroShareInfo(shareInfoModel), new OnMicroShareEventListener() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.share.BdpShareServiceImpl$getShareListener$1
                            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                            public final /* synthetic */ void onDialogHide(String str22) {
                                OnMicroShareEventListener.CC.$default$onDialogHide(this, str22);
                            }

                            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                            public final void onItemClick(String str22, boolean z2) {
                            }

                            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                            public final void onCancel(String str22) {
                                BdpShareCallback bdpShareCallback4 = bdpShareCallback3;
                                if (bdpShareCallback4 != null) {
                                    bdpShareCallback4.onCancel(str22);
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                            public final void onFail(String str22) {
                                BdpShareCallback bdpShareCallback4 = bdpShareCallback3;
                                if (bdpShareCallback4 != null) {
                                    bdpShareCallback4.onFail(str22, null);
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                            public final void onSuccess(String str22) {
                                BdpShareCallback bdpShareCallback4 = bdpShareCallback3;
                                if (bdpShareCallback4 != null) {
                                    bdpShareCallback4.onSuccess(str22, null);
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                            public final void onDialogShow(String str22) {
                                BdpShareCallback bdpShareCallback4;
                                if (TextUtils.equals(str22, "screenshot_qrcode") && (bdpShareCallback4 = bdpShareCallback3) != null) {
                                    bdpShareCallback4.onProcessEvent("screenshot_qrcode_share_dialog_show", "{}");
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                            public final void onFail(String str22, List<Object> list) {
                                onFail(str22);
                            }

                            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                            public final void onDialogClick(String str22, String str222) {
                                BdpShareCallback bdpShareCallback4;
                                if (TextUtils.equals(str22, "screenshot_qrcode") && (bdpShareCallback4 = bdpShareCallback3) != null) {
                                    bdpShareCallback4.onProcessEvent("screenshot_qrcode_share_dialog_click", str222);
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                            public final void onSuccess(String str22, List<Object> list) {
                                JSONObject jSONObjectSafeToJsonObj = JsonUtils.Companion.safeToJsonObj(str22);
                                com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.putAll(jSONObjectSafeToJsonObj, ContactShareHelper.INSTANCE.mapAnyToShareResult(list));
                                onSuccess(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectSafeToJsonObj));
                            }
                        });
                        return true;
                    }
                }
            } else {
                Intent intent5 = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
                intent5.putExtra("proxy_type", 3);
                intent5.putExtra("micro_app_schema", shareInfoModel.shareAppInfo.schema);
                intent5.putExtra("micro_app_id", shareInfoModel.shareAppInfo.appId);
                String str4 = shareInfoModel.from;
                if (!Intrinsics.areEqual(str4, "quick_share_more")) {
                    if (Intrinsics.areEqual(str4, "rewardVideo")) {
                        str = "mp_more_selected_friendlist_reward_ad";
                    } else {
                        str = shareInfoModel.from;
                    }
                }
                intent5.putExtra("enter_from", str);
                ProcessIpcUtil.fillCrossProcessCallbackIntent(intent5, new IpcCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.share.BdpShareServiceImpl.share.1
                    @Override // com.tt.miniapphost.process.callback.IpcCallback
                    public final void onIpcConnectError() {
                        BdpShareCallback bdpShareCallback4 = bdpShareCallback3;
                        if (bdpShareCallback4 != null) {
                            bdpShareCallback4.onFail("ipc fail", null);
                        }
                    }

                    @Override // com.tt.miniapphost.process.callback.IpcCallback
                    public final void onIpcCallback(Bundle bundle2) {
                        if (bundle2 == null) {
                            BdpShareCallback bdpShareCallback4 = bdpShareCallback3;
                            if (bdpShareCallback4 != null) {
                                bdpShareCallback4.onFail(null, null);
                                return;
                            }
                            return;
                        }
                        if (bundle2.getBoolean("proxy_result")) {
                            BdpShareCallback bdpShareCallback5 = bdpShareCallback3;
                            if (bdpShareCallback5 == null) {
                                return;
                            }
                            bdpShareCallback5.onSuccess(bundle2.getString("proxy_final_result"), null);
                            return;
                        }
                        BdpShareCallback bdpShareCallback6 = bdpShareCallback3;
                        if (bdpShareCallback6 == null) {
                            return;
                        }
                        bdpShareCallback6.onCancel(bundle2.getString("proxy_final_result"));
                    }
                });
                IRouterDepend routerDepend6 = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getRouterDepend();
                if (routerDepend6 != null) {
                    routerDepend6.openImShareActivity(activity, intent5, DataConvertUtils.convertToMicroShareInfo(shareInfoModel), str, new OnMicroShareEventListener() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.share.BdpShareServiceImpl$getShareListener$1
                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final /* synthetic */ void onDialogHide(String str22) {
                            OnMicroShareEventListener.CC.$default$onDialogHide(this, str22);
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onItemClick(String str22, boolean z2) {
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onCancel(String str22) {
                            BdpShareCallback bdpShareCallback4 = bdpShareCallback3;
                            if (bdpShareCallback4 != null) {
                                bdpShareCallback4.onCancel(str22);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onFail(String str22) {
                            BdpShareCallback bdpShareCallback4 = bdpShareCallback3;
                            if (bdpShareCallback4 != null) {
                                bdpShareCallback4.onFail(str22, null);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onSuccess(String str22) {
                            BdpShareCallback bdpShareCallback4 = bdpShareCallback3;
                            if (bdpShareCallback4 != null) {
                                bdpShareCallback4.onSuccess(str22, null);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onDialogShow(String str22) {
                            BdpShareCallback bdpShareCallback4;
                            if (TextUtils.equals(str22, "screenshot_qrcode") && (bdpShareCallback4 = bdpShareCallback3) != null) {
                                bdpShareCallback4.onProcessEvent("screenshot_qrcode_share_dialog_show", "{}");
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onFail(String str22, List<Object> list) {
                            onFail(str22);
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onDialogClick(String str22, String str222) {
                            BdpShareCallback bdpShareCallback4;
                            if (TextUtils.equals(str22, "screenshot_qrcode") && (bdpShareCallback4 = bdpShareCallback3) != null) {
                                bdpShareCallback4.onProcessEvent("screenshot_qrcode_share_dialog_click", str222);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onSuccess(String str22, List<Object> list) {
                            JSONObject jSONObjectSafeToJsonObj = JsonUtils.Companion.safeToJsonObj(str22);
                            com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.putAll(jSONObjectSafeToJsonObj, ContactShareHelper.INSTANCE.mapAnyToShareResult(list));
                            onSuccess(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectSafeToJsonObj));
                        }
                    });
                    return true;
                }
            }
        }
        return true;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService
    public final void openShareDialog(Activity activity, BdpShareBaseInfo bdpShareBaseInfo, String[] strArr, final BdpShareDialogCallback bdpShareDialogCallback, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IRouterDepend routerDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getRouterDepend();
        if (routerDepend != null) {
            routerDepend.openShareDialog(activity, strArr, new OnMicroShareEventListener() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.share.BdpShareServiceImpl.openShareDialog.2
                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final /* synthetic */ void onDialogClick(String str, String str2) {
                    OnMicroShareEventListener.CC.$default$onDialogClick(this, str, str2);
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final /* synthetic */ void onDialogHide(String str) {
                    OnMicroShareEventListener.CC.$default$onDialogHide(this, str);
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final /* synthetic */ void onDialogShow(String str) {
                    OnMicroShareEventListener.CC.$default$onDialogShow(this, str);
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onFail(String str) {
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final /* synthetic */ void onFail(String str, List list) {
                    onFail(str);
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onSuccess(String str) {
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final /* synthetic */ void onSuccess(String str, List list) {
                    onSuccess(str);
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onCancel(String str) {
                    BdpShareDialogCallback bdpShareDialogCallback2 = bdpShareDialogCallback;
                    if (bdpShareDialogCallback2 != null) {
                        bdpShareDialogCallback2.onCancel();
                    }
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onItemClick(String str, boolean z2) {
                    BdpShareDialogCallback bdpShareDialogCallback2 = bdpShareDialogCallback;
                    if (bdpShareDialogCallback2 != null) {
                        bdpShareDialogCallback2.onItemClick(str, z2);
                    }
                }
            });
        }
    }
}
