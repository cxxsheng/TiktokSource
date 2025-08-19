package com.bytedance.minigame.bdp.unitycontainer.bridge.share;

import X.C484670Iso;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeType;
import com.bytedance.minigame.merge.appbase.cpapi.impl.intercept.BridgeShareContextServiceImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.UNBridge;
import com.tt.miniapp.jsbridge.DataBufferUtils;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UcBridgeShareContextServiceImpl extends BridgeShareContextServiceImpl {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BridgeType.values().length];
            try {
                iArr[BridgeType.API_BUFFER_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.bd.uni8.br.sha.UcBridgeShareContextServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[BridgeType.API_COMMON.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.bd.uni8.br.sha.UcBridgeShareContextServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[BridgeType.UNBRIDGE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.bd.uni8.br.sha.UcBridgeShareContextServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UcBridgeShareContextServiceImpl(C484670Iso appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.minigame.merge.appbase.cpapi.impl.intercept.BridgeShareContextServiceImpl, com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeShareContextService
    public void nativeCallJs(BridgeType type, String event, JSONObject params) throws JSONException {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    UNBridge.call(event, params);
                    return;
                }
                return;
            }
            ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).sendMsgToJsCore(event, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params));
            return;
        }
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).sendBufferDataToJsCore(DataBufferUtils.eventAndParamToByteArray(event, params), null).start();
    }
}
