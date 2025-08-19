package com.bytedance.minigame.merge.cpapi.impl.handler.shortcut;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutRequest;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsAddShortcutApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ApiAddShortcutHandler extends AbsAddShortcutApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        int i;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ShortcutService shortcutService = (ShortcutService) getContext().getService(ShortcutService.class);
        if (!shortcutService.isSupported()) {
            callbackFeatureNotSupport();
            return;
        }
        if (Intrinsics.areEqual(new AbsAddShortcutApiHandler.ParamParser(apiInvokeInfo).from, "user_exit")) {
            i = 6;
        } else {
            i = 1;
        }
        shortcutService.installShortcut(new ShortcutRequest(i, shortcutService.getShortcutEntityFromContext()), new ShortcutResultCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.shortcut.ApiAddShortcutHandler.handleApi.1

            /* renamed from: com.bytedance.minigame.merge.cpapi.impl.handler.shortcut.ApiAddShortcutHandler$handleApi$1$WhenMappings */
            /* loaded from: classes3.dex */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[ShortcutResultCallback.ShortcutError.values().length];
                    try {
                        iArr[ShortcutResultCallback.ShortcutError.PERMISSION_DENY.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.sho2.ApiAddShortcutHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[ShortcutResultCallback.ShortcutError.FEATURE_UNSUPPORTED.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.sho2.ApiAddShortcutHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[ShortcutResultCallback.ShortcutError.TIMEOUT.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.sho2.ApiAddShortcutHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[ShortcutResultCallback.ShortcutError.UPDATE_DENY.ordinal()] = 4;
                    } catch (NoSuchFieldError e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.ha.sho2.ApiAddShortcutHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
            public void onCancel() {
                ShortcutResultCallback.DefaultImpls.onCancel(this);
                ApiAddShortcutHandler.this.callbackUserCancel();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
            public void onSuccess(ShortcutResultCallback.ShortcutInfo shortcutInfo) {
                ApiAddShortcutHandler.this.callbackOk();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
            public void onFail(ShortcutResultCallback.ShortcutError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                int i2 = WhenMappings.$EnumSwitchMapping$0[error.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 != 4) {
                                ApiAddShortcutHandler.this.callbackInstallFail();
                                return;
                            } else {
                                ApiAddShortcutHandler.this.callbackUpdateDenied();
                                return;
                            }
                        }
                        ApiAddShortcutHandler.this.callbackTimeout();
                        return;
                    }
                    ApiAddShortcutHandler.this.callbackFeatureNotSupport();
                    return;
                }
                ApiAddShortcutHandler.this.callbackPermissionDenied();
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiAddShortcutHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
