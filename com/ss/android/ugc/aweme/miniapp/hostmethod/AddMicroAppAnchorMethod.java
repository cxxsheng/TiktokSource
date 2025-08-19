package com.ss.android.ugc.aweme.miniapp.hostmethod;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.ipc.HostProcessHelper;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider;
import com.ss.android.ugc.aweme.miniapp_api.listener.AddMicroAppAnchorCallback;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.tt.miniapp.base.MiniAppContext;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class AddMicroAppAnchorMethod extends BdpHostMethod {
    public AddMicroAppAnchorMethod() {
        super("aweme_addMicroAppAnchor");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.String] */
    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
    public final void callAsync(final BdpHostMethodParams params, final BdpHostMethodCallback callback) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MainHostIpcProvider mainHostIpcProvider = (MainHostIpcProvider) HostProcessHelper.getProvider(MainHostIpcProvider.class);
        JSONObject params2 = params.getParams();
        String appId = ((MiniAppContext) params.getAppContext()).getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        params2.put("appId", appId);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = params.getParams().optString(MiPushMessage.KEY_EXTRA);
        try {
            JSONObject jSONObject = new JSONObject((String) objectRef.element);
            if (Intrinsics.areEqual(jSONObject.optString("entrance_source"), "ma_taskbox")) {
                str = "mp_taskset_center";
            } else {
                str = "direct_bind";
            }
            jSONObject.put("mp_bind_channel", str);
            objectRef.element = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.m.hos4.add32", "calas", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        params2.put(MiPushMessage.KEY_EXTRA, objectRef.element);
        mainHostIpcProvider.addMicroAppAnchor(params2, new IpcBaseCallback<Integer>() { // from class: com.ss.android.ugc.aweme.miniapp.hostmethod.AddMicroAppAnchorMethod.callAsync.2
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str2, Integer num) {
                Object objCreateFailure;
                String strOptString;
                if (num != null && num.intValue() == 0) {
                    callback.onResponse(BdpHostMethodResult.Builder.createOk().build());
                    ((LaunchScheduler) ((BdpAppContext) params.getAppContext()).getService(LaunchScheduler.class)).tryFinishApp(CameraPositionSearchWaitTime.DEFAULT);
                    return;
                }
                int value = AddMicroAppAnchorCallback.ErrorNo.USER_HAS_NO_PERMISSION.getValue();
                if (num != null && num.intValue() == value) {
                    try {
                        objCreateFailure = new JSONObject(str2);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.m.hos4.AddMicroAppAnchorMethod$callAsync$2", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    JSONObject jSONObject2 = (JSONObject) objCreateFailure;
                    if (jSONObject2 == null || (strOptString = jSONObject2.optString("unmount_reason")) == null) {
                        strOptString = "";
                    }
                    if (!StringsKt__StringsKt.isBlank(strOptString)) {
                        BdpHostBaseUIService bdpHostBaseUIService = (BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class);
                        Activity activity = params.getActivity();
                        BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
                        builder.setTitle("添加失败");
                        builder.setContent(strOptString);
                        builder.setConfirmText("确认");
                        bdpHostBaseUIService.showModal(activity, builder.build(), new BdpShowModalCallback() { // from class: com.ss.android.ugc.aweme.miniapp.hostmethod.AddMicroAppAnchorMethod$callAsync$2$onResponse$1
                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                            public final void onCancelClick() {
                            }

                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                            public final void onConfirmClick() {
                            }

                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                            public final void onConfirmClickWithContent(String str3) {
                            }

                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                            public final /* synthetic */ void onShow() {
                                BdpShowModalCallback.CC.$default$onShow(this);
                            }
                        });
                    }
                }
                callback.onResponse(BdpHostMethodResult.Builder.createFail("").build());
            }
        });
    }
}
