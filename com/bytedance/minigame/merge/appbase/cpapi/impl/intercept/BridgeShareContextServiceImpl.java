package com.bytedance.minigame.merge.appbase.cpapi.impl.intercept;

import X.C484670Iso;
import X.C485420Iu1;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BaseBridgeShareContext;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeShareContextService;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeShareResult;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.tt.miniapp.jsbridge.DataBufferUtils;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class BridgeShareContextServiceImpl extends BridgeShareContextService {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BridgeType.values().length];
            try {
                iArr[BridgeType.API_COMMON.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.cp.im.int11.BridgeShareContextServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[BridgeType.API_BUFFER_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.app.cp.im.int11.BridgeShareContextServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BridgeShareContextServiceImpl(C484670Iso appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeShareContextService
    public <DATA, T extends BaseBridgeShareContext<DATA>> BridgeShareResult<DATA> interceptBridge(T context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getType() == BridgeType.API_BUFFER_ARRAY) {
            BdpAppContext appContext = getAppContext();
            Intrinsics.checkNotNull(appContext, "null cannot be cast to non-null type com.minigame.merge.miniapp.base.MiniGameContext");
            BridgeShareResult<DATA> bridgeShareResult = (BridgeShareResult<DATA>) BridgeShareRuntimeProvider.getBufferArrayProvider((C484670Iso) appContext).interceptBridge(context);
            Intrinsics.checkNotNull(bridgeShareResult, "null cannot be cast to non-null type com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeShareResult<DATA of com.bytedance.minigame.merge.appbase.cpapi.impl.intercept.BridgeShareContextServiceImpl.interceptBridge>");
            return bridgeShareResult;
        }
        BdpAppContext appContext2 = getAppContext();
        Intrinsics.checkNotNull(appContext2, "null cannot be cast to non-null type com.minigame.merge.miniapp.base.MiniGameContext");
        BridgeShareResult<DATA> bridgeShareResult2 = (BridgeShareResult<DATA>) BridgeShareRuntimeProvider.getCommonProvider((C484670Iso) appContext2).interceptBridge(context);
        Intrinsics.checkNotNull(bridgeShareResult2, "null cannot be cast to non-null type com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeShareResult<DATA of com.bytedance.minigame.merge.appbase.cpapi.impl.intercept.BridgeShareContextServiceImpl.interceptBridge>");
        return bridgeShareResult2;
    }

    @Override // com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeShareContextService
    public <DATA> boolean shouldInterceptBridge(BaseBridgeShareContext<DATA> context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!allow(context.getEvent())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("this appid: ");
            sb.append(getAppContext().getAppInfo().getAppId());
            sb.append(" disable intercept bridge!!");
            BdpLogger.e("BridgeShareContextServiceImpl", StringBuilderCache.release(sb));
            return false;
        }
        if (context.getType() == BridgeType.API_BUFFER_ARRAY) {
            BdpAppContext appContext = getAppContext();
            Intrinsics.checkNotNull(appContext, "null cannot be cast to non-null type com.minigame.merge.miniapp.base.MiniGameContext");
            return BridgeShareRuntimeProvider.getBufferArrayProvider((C484670Iso) appContext).shouldInterceptBridge(context);
        }
        BdpAppContext appContext2 = getAppContext();
        Intrinsics.checkNotNull(appContext2, "null cannot be cast to non-null type com.minigame.merge.miniapp.base.MiniGameContext");
        return BridgeShareRuntimeProvider.getCommonProvider((C484670Iso) appContext2).shouldInterceptBridge(context);
    }

    private final boolean allow(String str) {
        int length;
        String strOptString;
        getAppContext().getApplicationContext();
        int iLIZIZ = C485420Iu1.LIZIZ(1, GameSettings.MglBridgeConfig.ENABLE);
        getAppContext().getApplicationContext();
        JSONArray jSONArrayLIZJ = C485420Iu1.LIZJ(GameSettings.MglBridgeConfig.ALLOW_LIST);
        if (iLIZIZ != 1) {
            return false;
        }
        if (jSONArrayLIZJ == null || jSONArrayLIZJ.length() == 0) {
            return true;
        }
        String appId = getAppContext().getAppInfo().getAppId();
        int length2 = jSONArrayLIZJ.length();
        for (int i = 0; i < length2; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayLIZJ.optJSONObject(i);
            if (Intrinsics.areEqual(jSONObjectOptJSONObject.optString(Constants.APP_ID), appId) || Intrinsics.areEqual(jSONObjectOptJSONObject.optString(Constants.APP_ID), "all")) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("black_methods");
                if (jSONArrayOptJSONArray == null || (length = jSONArrayOptJSONArray.length()) == 0) {
                    return true;
                }
                for (int i2 = 0; i2 < length; i2++) {
                    if (jSONArrayOptJSONArray != null) {
                        strOptString = jSONArrayOptJSONArray.optString(i2);
                    } else {
                        strOptString = null;
                    }
                    if (Intrinsics.areEqual(str, strOptString)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeShareContextService
    public void nativeCallJs(BridgeType type, String event, JSONObject params) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                BdpLogger.d("BridgeShareContextServiceImpl", "unbridge not support in minigame!!");
                return;
            } else {
                JsRuntimeService.sendBufferDataToJsCore$default((JsRuntimeService) getAppContext().getService(JsRuntimeService.class), DataBufferUtils.eventAndParamToByteArray(event, params), null, 2, null).start();
                return;
            }
        }
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).sendMsgToJsCore(event, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params));
    }
}
