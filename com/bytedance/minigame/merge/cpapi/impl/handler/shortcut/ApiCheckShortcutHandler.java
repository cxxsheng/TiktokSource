package com.bytedance.minigame.merge.cpapi.impl.handler.shortcut;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutRequest;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCheckShortcutApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ApiCheckShortcutHandler extends AbsCheckShortcutApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ShortcutService shortcutService = (ShortcutService) getContext().getService(ShortcutService.class);
        if (!shortcutService.isSupported()) {
            callbackFeatureNotSupport();
        } else {
            shortcutService.checkShortcut(new ShortcutRequest(1, shortcutService.getShortcutEntityFromContext()), new ShortcutResultCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.shortcut.ApiCheckShortcutHandler.handleApi.1

                /* renamed from: com.bytedance.minigame.merge.cpapi.impl.handler.shortcut.ApiCheckShortcutHandler$handleApi$1$WhenMappings */
                /* loaded from: classes3.dex */
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[ShortcutResultCallback.ShortcutError.values().length];
                        try {
                            iArr[ShortcutResultCallback.ShortcutError.FEATURE_UNSUPPORTED.ordinal()] = 1;
                        } catch (NoSuchFieldError e) {
                            CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.sho2.ApiCheckShortcutHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                public void onCancel() {
                    ShortcutResultCallback.DefaultImpls.onCancel(this);
                }

                @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                public void onFail(ShortcutResultCallback.ShortcutError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    if (WhenMappings.$EnumSwitchMapping$0[error.ordinal()] == 1) {
                        ApiCheckShortcutHandler.this.callbackFeatureNotSupport();
                    } else {
                        ApiCheckShortcutHandler.this.callbackCheckShortcutFail();
                    }
                }

                @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                public void onSuccess(ShortcutResultCallback.ShortcutInfo shortcutInfo) throws JSONException {
                    boolean z;
                    ApiCheckShortcutHandler apiCheckShortcutHandler = ApiCheckShortcutHandler.this;
                    AbsCheckShortcutApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsCheckShortcutApiHandler.CallbackParamBuilder.create();
                    JSONObject jSONObject = new JSONObject();
                    boolean z2 = false;
                    if (shortcutInfo != null) {
                        z = shortcutInfo.isInstalled;
                    } else {
                        z = false;
                    }
                    jSONObject.put("exist", z);
                    if (shortcutInfo != null) {
                        z2 = shortcutInfo.isNeedUpdate;
                    }
                    jSONObject.put("needUpdate", z2);
                    callbackParamBuilderCreate.status(jSONObject);
                    apiCheckShortcutHandler.callbackOk(callbackParamBuilderCreate.build());
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiCheckShortcutHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
