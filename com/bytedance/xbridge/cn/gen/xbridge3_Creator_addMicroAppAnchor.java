package com.bytedance.xbridge.cn.gen;

import X.C0K9K;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.miniapp_api.listener.AddMicroAppAnchorCallback;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppPlatformService;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppPlatformServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge3_Creator_addMicroAppAnchor {
    public static IDLXBridgeMethod create() {
        return new C0K9K() { // from class: X.0LDX
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v22, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.String] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(final IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                String str;
                C0K9L params = (C0K9L) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = GsonProtectorUtils.toJson(GsonHelper.get(), params.getExtra());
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
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.met.add32", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                IMiniAppPlatformService iMiniAppPlatformServiceLIZ = MiniAppPlatformServiceImpl.LIZ();
                MicroAppModel microAppModel = new MicroAppModel();
                microAppModel.setAppId(params.getAppId());
                microAppModel.setAppUrl(params.getAppUrl());
                microAppModel.setAppTitle(params.getAppTitle());
                microAppModel.setDescription(params.getDesc());
                microAppModel.setSchema(params.getSchema());
                microAppModel.setExtra((String) objectRef.element);
                iMiniAppPlatformServiceLIZ.addMicroAppAnchor(microAppModel, new AddMicroAppAnchorCallback() { // from class: X.0wsQ
                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.AddMicroAppAnchorCallback
                    public final void onSuccess() {
                        CompletionBlock<C0K9I> completionBlock = callback;
                        XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(C0K9I.class);
                        ((C0K9I) xBaseModelCreateModel).setCode(1);
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateModel, null, 2, null);
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.AddMicroAppAnchorCallback
                    public final void onFail(AddMicroAppAnchorCallback.ErrorNo errNo, JSONObject jSONObject2) {
                        String strOptString;
                        Intrinsics.checkNotNullParameter(errNo, "errNo");
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
                        if (errNo == AddMicroAppAnchorCallback.ErrorNo.USER_HAS_NO_PERMISSION) {
                            if (jSONObject2 == null || (strOptString = jSONObject2.optString("unmount_reason")) == null) {
                                strOptString = "";
                            }
                            if (!StringsKt__StringsKt.isBlank(strOptString)) {
                                BdpHostBaseUIService bdpHostBaseUIService = (BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class);
                                Activity ownerActivity = bridgeContext.getOwnerActivity();
                                if (ownerActivity == null) {
                                    return;
                                }
                                BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
                                builder.setTitle("添加失败");
                                builder.setContent(strOptString);
                                builder.setConfirmText("确认");
                                bdpHostBaseUIService.showModal(ownerActivity, builder.build(), new BdpShowModalCallback() { // from class: X.0wsR
                                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                                    public final void onCancelClick() {
                                    }

                                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                                    public final void onConfirmClick() {
                                    }

                                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                                    public final void onConfirmClickWithContent(String str2) {
                                    }

                                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                                    public final /* synthetic */ void onShow() {
                                        BdpShowModalCallback.CC.$default$onShow(this);
                                    }
                                });
                            }
                        }
                    }
                });
            }
        };
    }
}
