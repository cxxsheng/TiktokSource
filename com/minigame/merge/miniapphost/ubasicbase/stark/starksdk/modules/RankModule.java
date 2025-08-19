package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import X.C1C2J;
import X.C1C2K;
import X.C1C2L;
import X.C472780IZd;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListDataCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListService;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import com.minigame.merge.miniapp.business.rank.ResultType;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class RankModule implements IBridgeModule {
    public final BdpAppContext LIZ;
    public final String LIZIZ;

    public final BdpAppContext getAppContext() {
        return this.LIZ;
    }

    public RankModule(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
        this.LIZIZ = "RankModule";
    }

    @UNBridgeMethod
    public final void setImRankData(@UNBridgeParam final UNBridgeContext context, @UNBridgeParam("dataType") int i, @UNBridgeParam("value") String value, @UNBridgeParam("priority") int i2, @UNBridgeParam(MiPushMessage.KEY_EXTRA) String str, @UNBridgeParam("zoneId") String str2) {
        String str3 = str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(value, "value");
        BdpLogger.d(this.LIZIZ, "setImRankData");
        if (TextUtils.isEmpty(str3)) {
            str3 = "default";
        }
        ((RankListService) this.LIZ.getService(RankListService.class)).setRankData(new C1C2K(i, value, Integer.valueOf(i2), str, str3), new RankListDataCallback() { // from class: X.1C2H
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListDataCallback
            public final void onSuccess(JSONObject jSONObject) throws JSONException {
                context.callBackResult(new HashMap());
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListDataCallback
            public final void onFail(ResultType resultType, String str4) {
                Intrinsics.checkNotNullParameter(resultType, "resultType");
                int i3 = C1C2F.LIZ[resultType.ordinal()];
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 != 4) {
                                UNBridgeContext uNBridgeContext = context;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("unknown error ");
                                sb.append(str4);
                                uNBridgeContext.callBackFailed(-1, StringBuilderCache.release(sb));
                                return;
                            }
                            context.callBackFailed(21104, "zone num exceed limit");
                            return;
                        }
                        context.callBackFailed(21102, String.valueOf(str4));
                        return;
                    }
                    context.callBackFailed(21103, "internal error");
                    return;
                }
                context.callBackFailed(21101, "user not login");
            }
        });
    }

    @UNBridgeMethod
    public final void getImRankList(@UNBridgeParam final UNBridgeContext context, @UNBridgeParam("rankType") String rankType, @UNBridgeParam("dataType") int i, @UNBridgeParam("relationType") String str, @UNBridgeParam("suffix") String str2, @UNBridgeParam("rankTitle") String str3, @UNBridgeParam("zoneId") String str4) {
        String str5 = str4;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rankType, "rankType");
        BdpLogger.d(this.LIZIZ, "getImRankList");
        if (TextUtils.isEmpty(str5)) {
            str5 = "default";
        }
        ((RankListService) this.LIZ.getService(RankListService.class)).rankListGetList(new C1C2L(rankType, i, str, str2, str3, str5), new RankListDataCallback() { // from class: X.1C2G
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListDataCallback
            public final void onSuccess(JSONObject jSONObject) throws JSONException {
                context.callBackResult(new HashMap());
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListDataCallback
            public final void onFail(ResultType resultType, String str6) {
                Intrinsics.checkNotNullParameter(resultType, "resultType");
                int i2 = C1C2E.LIZ[resultType.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 != 4) {
                                UNBridgeContext uNBridgeContext = context;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("unknown error ");
                                sb.append(str6);
                                uNBridgeContext.callBackFailed(-1, StringBuilderCache.release(sb));
                                return;
                            }
                            context.callBackFailed(21104, "zone num exceed limit");
                            return;
                        }
                        context.callBackFailed(21102, String.valueOf(str6));
                        return;
                    }
                    context.callBackFailed(21103, "internal error");
                    return;
                }
                context.callBackFailed(21101, "user not login");
            }
        });
    }

    @UNBridgeMethod
    public final void getImRankData(@UNBridgeParam final UNBridgeContext context, @UNBridgeParam("relationType") String relationType, @UNBridgeParam("dataType") int i, @UNBridgeParam("rankType") String rankType, @UNBridgeParam("pageNum") int i2, @UNBridgeParam("pageSize") int i3, @UNBridgeParam("zoneId") String str) throws JSONException {
        String str2 = str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(relationType, "relationType");
        Intrinsics.checkNotNullParameter(rankType, "rankType");
        BdpLogger.d(this.LIZIZ, "getImRankData");
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ("sc_settings_open_context_api_white_list");
        if (jSONObjectLIZIZ == null) {
            jSONObjectLIZIZ = new JSONObject();
            jSONObjectLIZIZ.put("switch", false);
        }
        if (jSONObjectLIZIZ.optBoolean("switch", true)) {
            JSONArray jSONArrayOptJSONArray = jSONObjectLIZIZ.optJSONArray("white_list");
            if (jSONArrayOptJSONArray == null) {
                context.callBackFailed(-1, "getImRankData is not open");
                return;
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i4 = 0; i4 < length; i4++) {
                if (!Intrinsics.areEqual(this.LIZ.getAppInfo().getAppId(), jSONArrayOptJSONArray.get(i4))) {
                }
            }
            context.callBackFailed(-1, "getImRankData is not open");
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "default";
        }
        ((RankListService) this.LIZ.getService(RankListService.class)).rankListGetData(new C1C2J(relationType, i, rankType, i2, i3, str2), new RankListDataCallback() { // from class: X.1C2I
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListDataCallback
            public final void onSuccess(JSONObject jSONObject) {
                if (jSONObject == null) {
                    context.callBackFailed(-1, "response data is null");
                } else {
                    context.callBackResult(jSONObject);
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListDataCallback
            public final void onFail(ResultType resultType, String str3) {
                Intrinsics.checkNotNullParameter(resultType, "resultType");
                int i5 = C1C2D.LIZ[resultType.ordinal()];
                if (i5 != 1) {
                    if (i5 != 2) {
                        if (i5 != 3) {
                            if (i5 != 4) {
                                UNBridgeContext uNBridgeContext = context;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("unknown error ");
                                sb.append(str3);
                                uNBridgeContext.callBackFailed(-1, StringBuilderCache.release(sb));
                                return;
                            }
                            context.callBackFailed(21104, "zone num exceed limit");
                            return;
                        }
                        context.callBackFailed(21102, String.valueOf(str3));
                        return;
                    }
                    context.callBackFailed(21103, "internal error");
                    return;
                }
                context.callBackFailed(21101, "user not login");
            }
        });
    }
}
