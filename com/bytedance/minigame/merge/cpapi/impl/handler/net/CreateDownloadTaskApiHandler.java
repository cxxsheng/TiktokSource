package com.bytedance.minigame.merge.cpapi.impl.handler.net;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.service.protocol.permission.entity.UrlPermissionError;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCreateDownloadTaskApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CreateDownloadTaskApiHandler extends AbsCreateDownloadTaskApiHandler {
    public final String TAG;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UrlPermissionError.values().length];
            try {
                iArr[UrlPermissionError.INVALID_DOMAIN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.ne.CreateDownloadTaskApiHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[UrlPermissionError.INVALID_URL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.ne.CreateDownloadTaskApiHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[UrlPermissionError.PROTOCOL_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.ne.CreateDownloadTaskApiHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final String getApiOnDownloadTaskStateChange() {
        if (TextUtils.equals(getApiName(), "createInnerDownloadTask")) {
            return "onInnerDownloadTaskStateChange";
        }
        return "onDownloadTaskStateChange";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateDownloadTaskApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.TAG = "CreateDownloadTaskApiHandler";
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0177  */
    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCreateDownloadTaskApiHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData handleApi(com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCreateDownloadTaskApiHandler.ParamParser r29, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r30) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.cpapi.impl.handler.net.CreateDownloadTaskApiHandler.handleApi(com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCreateDownloadTaskApiHandler$ParamParser, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData");
    }
}
