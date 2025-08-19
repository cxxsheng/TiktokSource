package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import android.util.ArrayMap;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.MiniAppSubscribeMessageService;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.entity.SubscribeMsgError;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class SubscribeModule implements IBridgeModule {
    public final BdpAppContext LIZ;

    public final BdpAppContext getAppContext() {
        return this.LIZ;
    }

    public SubscribeModule(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
    }

    @UNBridgeMethod
    public final void requestSubscribeMessage(@UNBridgeParam final UNBridgeContext context, @UNBridgeParam("tmplIds") JSONArray templateIds) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(templateIds, "templateIds");
        if (templateIds.length() > 0 && (templateIds.opt(0) instanceof String)) {
            if (templateIds.length() > 3) {
                context.callBackFailed(1003, "template counts out of max bounds");
                return;
            } else {
                ((MiniAppSubscribeMessageService) this.LIZ.getService(MiniAppSubscribeMessageService.class)).requestSubScribeMessage(templateIds, new ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError>() { // from class: X.0JLv
                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                    public final void onCommonError(ExtendDataFetchResult<ArrayMap<String, String>, SubscribeMsgError> operateResult) {
                        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                        UNBridgeContext uNBridgeContext = context;
                        int iOrdinal = operateResult.getResultType().ordinal();
                        String errMsg = operateResult.getErrMsg();
                        if (errMsg == null) {
                            errMsg = "";
                        }
                        uNBridgeContext.callBackFailed(iOrdinal, errMsg);
                    }

                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                    public final void onSuccess(ArrayMap<String, String> arrayMap) throws JSONException {
                        ArrayMap<String, String> data = arrayMap;
                        Intrinsics.checkNotNullParameter(data, "data");
                        context.callBackResult(MapsKt__MapsKt.toMap(data));
                    }

                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                    public final void onBusinessError(Enum r4, ExtendDataFetchResult operateResult) {
                        int i;
                        String str;
                        SubscribeMsgError failType = (SubscribeMsgError) r4;
                        Intrinsics.checkNotNullParameter(failType, "failType");
                        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                        switch (C494790JLu.LIZ[failType.ordinal()]) {
                            case 1:
                                i = 1004;
                                str = "template not exist or invalid";
                                break;
                            case 2:
                                i = 1005;
                                str = "template type not the same";
                                break;
                            case 3:
                                i = 2001;
                                str = "network error";
                                break;
                            case 4:
                                i = 2002;
                                str = "service error";
                                break;
                            case 5:
                                i = 3001;
                                str = "auth deny";
                                break;
                            case 6:
                                i = 3002;
                                str = "login deny";
                                break;
                            case 7:
                                i = 4001;
                                str = "request count out of limit";
                                break;
                            case 8:
                                i = 4002;
                                str = "main switch off";
                                break;
                            case 9:
                                i = 4003;
                                str = "templates switches all off";
                                break;
                            case 10:
                                i = 10401;
                                str = "feature not supported";
                                break;
                            case 11:
                                i = 4004;
                                str = "forbidden";
                                break;
                            default:
                                i = -1;
                                str = "";
                                break;
                        }
                        context.callBackFailed(i, str);
                    }
                });
                return;
            }
        }
        context.callBackFailed(1002, "invalid params");
    }
}
