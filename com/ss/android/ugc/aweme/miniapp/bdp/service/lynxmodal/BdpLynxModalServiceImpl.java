package com.ss.android.ugc.aweme.miniapp.bdp.service.lynxmodal;

import Y.ARunnableS51S1100000_35;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.BdpLynxModalService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.LynxModalCallback;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniapp.bdp.ipc.AwemePayIPCProvider;
import com.ss.android.ugc.aweme.miniapp.bdp.service.lynxmodal.LynxPayModalOnMainActivity;
import com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.view.BdpTransferActivity;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.util.ProcessIpcUtil;
import java.lang.ref.WeakReference;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class BdpLynxModalServiceImpl implements BdpLynxModalService {
    public final Set<String> a = new CopyOnWriteArraySet();

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.BdpLynxModalService
    public final void destroyLynxModal(String str, final LynxModalCallback lynxModalCallback) {
        ((AwemePayIPCProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemePayIPCProvider.class)).destroyLynxModal(str, new IpcBaseCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.lynxmodal.a
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public final void onResponse(int i, String str2, Object obj) {
                lynxModalCallback.onResponse(Integer.valueOf(i), str2);
            }
        });
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.BdpLynxModalService
    public final void setContainerIdContext(String containerId, Activity activity) {
        WeakReference<ContextProviderFactory> weakReference;
        ContextProviderFactory contextProviderFactory;
        LynxPayModalOnMainActivity.c.getClass();
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(activity, "activity");
        LynxPayModalOnMainActivity.BulletViewModal bulletViewModal = LynxPayModalOnMainActivity.g.get(containerId);
        if (bulletViewModal != null && (weakReference = bulletViewModal.LJFF) != null && (contextProviderFactory = weakReference.get()) != null) {
            contextProviderFactory.registerHolder(Context.class, activity);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.BdpLynxModalService
    public final void updateLynxModal(final Activity activity, final String str, JSONObject jSONObject, final LynxModalCallback lynxModalCallback) {
        ((AwemePayIPCProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemePayIPCProvider.class)).updateLynxModal(str, jSONObject, new IpcBaseCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.lynxmodal.e
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public final void onResponse(int i, String str2, Object obj) {
                Activity activity2 = activity;
                LynxModalCallback lynxModalCallback2 = lynxModalCallback;
                String str3 = str;
                if (i == 3) {
                    if (activity2 == null) {
                        lynxModalCallback2.onResponse(6, "currentActivity is null");
                        return;
                    }
                    Intent intent = new Intent();
                    intent.putExtra("containerId", str3);
                    LynxPayModalOnMainActivity.Companion companion = LynxPayModalOnMainActivity.c;
                    BdpActivityResultRequest.Callback callback = new BdpActivityResultRequest.Callback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.lynxmodal.f
                        @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
                        public final void onActivityResult(int i2, int i3, Intent intent2) {
                        }
                    };
                    companion.getClass();
                    LynxPayModalOnMainActivity.Companion.LJ(activity2, intent, callback);
                    lynxModalCallback2.onResponse(100, null);
                    return;
                }
                if (i == 100) {
                    lynxModalCallback2.onResponse(Integer.valueOf(i), null);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("statusCode:");
                sb.append(i);
                sb.append(", message:");
                sb.append(str2);
                BdpLogger.e("BdpLynxModalServiceImpl", StringBuilderCache.release(sb));
                lynxModalCallback2.onResponse(Integer.valueOf(i), str2);
            }
        });
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.BdpLynxModalService
    public final void openPaymentDesk(final String str, Activity activity, String str2, final LynxModalCallback lynxModalCallback) {
        if (((CopyOnWriteArraySet) this.a).contains(str)) {
            lynxModalCallback.onResponse(10001, "");
            return;
        }
        ((CopyOnWriteArraySet) this.a).add(str);
        BdpPool.postLogic(1000L, new ARunnableS51S1100000_35(this, str, 2));
        Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
        intent.putExtra("proxy_type", 26);
        intent.putExtra("extra_data", str2);
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.lynxmodal.BdpLynxModalServiceImpl.1
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcConnectError() {
                super.onIpcConnectError();
                lynxModalCallback.onResponse(10000, "IpcConnectError");
                ((CopyOnWriteArraySet) BdpLynxModalServiceImpl.this.a).remove(str);
            }

            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) {
                int i;
                String string;
                if (bundle != null) {
                    i = bundle.getInt("proxy_result");
                    string = bundle.getString("proxy_result_detail");
                } else {
                    i = -666;
                    string = "callbackData is null";
                }
                lynxModalCallback.onResponse(Integer.valueOf(i), string);
                ((CopyOnWriteArraySet) BdpLynxModalServiceImpl.this.a).remove(str);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.ss.android.ugc.aweme.miniapp.bdp.service.lynxmodal.b] */
    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.BdpLynxModalService
    public final void openLynxModal(Object obj, String schema, Boolean bool, final LynxModalCallback lynxModalCallback) {
        String str;
        int i = 0;
        if (obj instanceof BdpAppContext) {
            LynxPayModalOnMainActivity.Companion companion = LynxPayModalOnMainActivity.c;
            BdpAppContext bdpAppContext = (BdpAppContext) obj;
            final ?? r2 = new IpcBaseCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.lynxmodal.b
                @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                public final void onResponse(int i2, String str2, Object obj2) {
                    lynxModalCallback.onResponse(Integer.valueOf(i2), str2);
                }
            };
            companion.getClass();
            Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
            Intrinsics.checkNotNullParameter(schema, "schema");
            final Activity currentActivity = bdpAppContext.getCurrentActivity();
            if (currentActivity == null) {
                r2.onResponse(1, "currentActivity is null", null);
                return;
            }
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            MetaInfo metaInfo = bdpAppContext.getAppInfo().getMetaInfo();
            if (metaInfo == null || (str = metaInfo.appId) == null) {
                str = "";
            }
            final Intent intent = new Intent();
            intent.putExtra("schema", schema);
            intent.putExtra("uniqueId", string);
            intent.putExtra("mpId", str);
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                i = 1;
            } else if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
                i = -1;
            }
            intent.putExtra("isShowInt", i);
            if (i == -1) {
                LynxPayModalOnMainActivity.Companion.LJ(currentActivity, intent, new BdpActivityResultRequest.Callback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.lynxmodal.LynxPayModalOnMainActivity$Companion$openLynxModalAndGetContainerId$1
                    @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
                    public final void onActivityResult(int i2, int i3, Intent intent2) {
                    }
                });
            }
            ((AwemePayIPCProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemePayIPCProvider.class)).checkLynxNotExistAndGetContainerId(LynxPayModalOnMainActivity.h.getValue().intValue(), str, schema, Integer.valueOf(i), string, new IpcBaseCallback<String>() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.lynxmodal.LynxPayModalOnMainActivity$Companion$openLynxModalAndGetContainerId$2
                @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                public void onResponse(int i2, String str2, String str3) {
                    if (i2 == 2) {
                        LynxPayModalOnMainActivity.Companion companion2 = LynxPayModalOnMainActivity.c;
                        Activity activity = currentActivity;
                        Intent intent2 = intent;
                        LynxPayModalOnMainActivity$Companion$openLynxModalAndGetContainerId$2$onResponse$1 lynxPayModalOnMainActivity$Companion$openLynxModalAndGetContainerId$2$onResponse$1 = new BdpActivityResultRequest.Callback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.lynxmodal.LynxPayModalOnMainActivity$Companion$openLynxModalAndGetContainerId$2$onResponse$1
                            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
                            public final void onActivityResult(int i3, int i4, Intent intent3) {
                            }
                        };
                        companion2.getClass();
                        LynxPayModalOnMainActivity.Companion.LJ(activity, intent2, lynxPayModalOnMainActivity$Companion$openLynxModalAndGetContainerId$2$onResponse$1);
                        return;
                    }
                    r2.onResponse(i2, str2, str3);
                }
            });
            return;
        }
        BdpLogger.e("BdpLynxModalServiceImpl", "appContext is not BdpAppContext");
        lynxModalCallback.onResponse(5, "appContext is not BdpAppContext");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.BdpLynxModalService
    public final void sendLynxEvent(Boolean bool, Activity activity, String str, String str2, JSONObject jSONObject, final LynxModalCallback lynxModalCallback) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (bool.booleanValue() && "__inline_pay".equals(jSONObject.optString("eventName", ""))) {
            BdpTransferActivity.doNothing(activity, str, str2, jSONObject);
            lynxModalCallback.onResponse(100, null);
        } else {
            ((AwemePayIPCProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemePayIPCProvider.class)).sendLynxEvent(str, str2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), new IpcBaseCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.lynxmodal.c
                @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                public final void onResponse(int i, String str3, Object obj) {
                    lynxModalCallback.onResponse(Integer.valueOf(i), str3);
                }
            });
        }
    }
}
