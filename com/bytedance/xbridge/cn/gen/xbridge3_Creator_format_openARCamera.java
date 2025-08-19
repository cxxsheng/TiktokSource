package com.bytedance.xbridge.cn.gen;

import X.C0KA3;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class xbridge3_Creator_format_openARCamera {
    public static final xbridge3_Creator_format_openARCamera INSTANCE = new xbridge3_Creator_format_openARCamera();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new C0KA3() { // from class: X.0K9x
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) throws JSONException {
                C0KA4 params = (C0KA4) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, null, null, 6, null);
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(params.getTrackInfo());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("avatar_activity_video_skill_click", jSONObject);
                    Creation creation = CreationDslKt.creation(new ALambdaS235S0300000_12(params, jSONObject, jSONObject2, 2));
                    IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
                    CameraComposer camera = creation.getCamera();
                    Intrinsics.checkNotNull(camera);
                    EditorComposer infiniEditor = creation.getInfiniEditor();
                    Intrinsics.checkNotNull(infiniEditor);
                    IComposerService.DefaultImpls.startCamera$default(iComposerServiceComposerService, ownerActivity, camera, infiniEditor, creation.getPublish(), creation.getBizData(), null, creation.getFeatureConfig(), null, null, null, 640, null);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC517190K9y.class), null, 2, null);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.for11.j.FormatOpenARCameraMethod", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "bad track info", null, 4, null);
                }
            }
        };
    }
}
