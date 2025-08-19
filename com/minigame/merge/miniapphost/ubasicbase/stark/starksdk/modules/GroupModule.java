package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import X.C0IYB;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.CheckGroupInfoCallBack;
import com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.CreateGroupInfoCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.FansGroupService;
import com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.JoinGroupCallBack;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.AwemeCheckGroupInfoApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.AwemeCreateGroupInfoApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.AwemeJoinGroupApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.GroupModule;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GroupModule implements IBridgeModule {
    public final BdpAppContext LIZ;
    public final String LIZIZ;
    public final ConcurrentHashMap<String, UNBridgeContext> LIZJ;

    public final BdpAppContext getAppContext() {
        return this.LIZ;
    }

    public GroupModule(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
        this.LIZIZ = "GroupModule";
        this.LIZJ = new ConcurrentHashMap<>();
    }

    @UNBridgeMethod
    public final void bindUnionGroup(@UNBridgeParam UNBridgeContext context, @UNBridgeParam("unionId") String unionId) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(unionId, "unionId");
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindUnionGroup unionId-->");
        sb.append(unionId);
        BdpLogger.d(str, StringBuilderCache.release(sb));
        LIZ(context, "bindUnionGroup", unionId);
    }

    @UNBridgeMethod
    public final void getUnionGroupInfo(@UNBridgeParam UNBridgeContext context, @UNBridgeParam("unionId") String unionId) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(unionId, "unionId");
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getUnionGroupInfo unionId-->");
        sb.append(unionId);
        BdpLogger.d(str, StringBuilderCache.release(sb));
        LIZ(context, "getUnionGroupInfo", unionId);
    }

    @UNBridgeMethod
    public final void joinUnionGroup(@UNBridgeParam UNBridgeContext context, @UNBridgeParam("unionId") String unionId) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(unionId, "unionId");
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("joinUnionGroup unionId-->");
        sb.append(unionId);
        BdpLogger.d(str, StringBuilderCache.release(sb));
        LIZ(context, "joinUnionGroup", unionId);
    }

    @UNBridgeMethod
    public final void unbindUnionGroup(@UNBridgeParam UNBridgeContext context, @UNBridgeParam("unionId") String unionId) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(unionId, "unionId");
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unbindUnionGroup unionId-->");
        sb.append(unionId);
        BdpLogger.d(str, StringBuilderCache.release(sb));
        LIZ(context, "unbindUnionGroup", unionId);
    }

    @UNBridgeMethod
    public final void createGroupInfo(@UNBridgeParam final UNBridgeContext context, @UNBridgeParam("groupName") String groupName, @UNBridgeParam("groupDesc") String groupDesc) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(groupDesc, "groupDesc");
        Bundle bundle = new Bundle();
        bundle.putString("groupName", groupName);
        bundle.putString("groupDesc", groupDesc);
        ((FansGroupService) this.LIZ.getService(FansGroupService.class)).createGroupInfo(bundle, new CreateGroupInfoCallback() { // from class: X.1Euy
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.CreateGroupInfoCallback
            public final void onSuccess(JSONObject data) throws JSONException {
                Intrinsics.checkNotNullParameter(data, "data");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("groupid", data.optString("group_id"));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("data", jSONObject);
                context.callBackResult(jSONObject2);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.CreateGroupInfoCallback
            public final void onFailure(int i, String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                if (i != AwemeCreateGroupInfoApiHandler.Companion.getERR_USER_NOT_AUTH() && i != 40022) {
                    if (i == 10001) {
                        context.callBackFailed(21002, "service unavailable");
                        return;
                    } else if (i == 20071) {
                        context.callBackFailed(21004, "The user has not completed real-name authentication in app");
                        return;
                    } else {
                        context.callBackFailed(21003, "internal error");
                        return;
                    }
                }
                context.callBackFailed(21000, "user not authorized to app");
            }
        });
    }

    public final void LIZ(UNBridgeContext uNBridgeContext, String str, String str2) throws JSONException {
        try {
            if (C0IYB.LIZ.LIZ(this.LIZ)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("unionId", str2);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("method", str);
                jSONObject2.put("param", jSONObject);
                String str3 = this.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("internalUnionGroupOp, callJs param-->");
                sb.append(jSONObject2);
                BdpLogger.d(str3, StringBuilderCache.release(sb));
                ((JsRuntimeService) this.LIZ.getService(JsRuntimeService.class)).sendMsgToJsCore("onUNInvoke", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                this.LIZJ.put(str, uNBridgeContext);
                return;
            }
            uNBridgeContext.callBackFailed(-1, "init js runtime error", "F");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.gro30", "int1unigrop", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("call ");
            sb2.append(str);
            sb2.append(" error, ");
            sb2.append(e.getMessage());
            uNBridgeContext.callBackFailed(-1, StringBuilderCache.release(sb2), "F");
        }
    }

    public final void unionGroupCallback(String funcName, String type, JSONObject callbackData) {
        Intrinsics.checkNotNullParameter(funcName, "funcName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(callbackData, "callbackData");
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unionGroupCallback, funcName ->");
        sb.append(funcName);
        sb.append(", type ->");
        sb.append(type);
        sb.append(" callbackData-->");
        sb.append(callbackData);
        BdpLogger.d(str, StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(type, "success")) {
            UNBridgeContext uNBridgeContextRemove = this.LIZJ.remove(funcName);
            if (uNBridgeContextRemove != null) {
                uNBridgeContextRemove.callBackResult(callbackData);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(type, "fail")) {
            return;
        }
        UNBridgeContext uNBridgeContextRemove2 = this.LIZJ.remove(funcName);
        int iOptInt = callbackData.optInt("errorCode");
        String strOptString = callbackData.optString("errorType");
        if (strOptString == null) {
            strOptString = "F";
        }
        String strOptString2 = callbackData.optString(BgAudioManagerClient.API_CALLBACK_ERRMSG);
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        if (uNBridgeContextRemove2 == null) {
            return;
        }
        uNBridgeContextRemove2.callBackFailed(iOptInt, strOptString2, strOptString);
    }

    @UNBridgeMethod
    public final void checkGroupInfo(@UNBridgeParam final UNBridgeContext context, @UNBridgeParam("openId") String openId, @UNBridgeParam("sessionFrom") String str, @UNBridgeParam("extraInfo") String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(openId, "openId");
        Bundle bundle = new Bundle();
        bundle.putString("openid", openId);
        ((FansGroupService) this.LIZ.getService(FansGroupService.class)).checkGroupInfo(bundle, new CheckGroupInfoCallBack() { // from class: X.1Euz
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.CheckGroupInfoCallBack
            public final void onSuccess(JSONObject data) throws JSONException {
                Intrinsics.checkNotNullParameter(data, "data");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("groupInfoList", data.opt("group_info_list"));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("data", jSONObject);
                context.callBackResult(jSONObject2);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.CheckGroupInfoCallBack
            public final void onFailure(int i, String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                if (i != AwemeCheckGroupInfoApiHandler.Companion.getERR_USER_NOT_AUTH() && i != 40022) {
                    if (i == 10001) {
                        context.callBackFailed(21002, "service unavailable");
                        return;
                    } else {
                        context.callBackFailed(21003, "internal error");
                        return;
                    }
                }
                context.callBackFailed(21000, "user not authorized to app");
            }
        });
    }

    @UNBridgeMethod
    public final void joinGroup(@UNBridgeParam final UNBridgeContext context, @UNBridgeParam("groupId") final String groupId, @UNBridgeParam("sessionFrom") String str, @UNBridgeParam("extraInfo") String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Bundle bundle = new Bundle();
        bundle.putString("groupid", groupId);
        ((FansGroupService) this.LIZ.getService(FansGroupService.class)).joinGroup(bundle, new JoinGroupCallBack() { // from class: X.0Ipd
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.JoinGroupCallBack
            public final void onSuccess() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                String str3 = groupId;
                GroupModule groupModule = this;
                jSONObject.put("groupid", str3);
                jSONObject.put("openid", ((UserInfoManager) groupModule.getAppContext().getService(UserInfoManager.class)).requestOpenId());
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("data", jSONObject);
                context.callBackResult(jSONObject2);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.JoinGroupCallBack
            public final void onFailure(int i, String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                if (i == AwemeJoinGroupApiHandler.Companion.getERR_GROUP_NOT_AUTH()) {
                    context.callBackFailed(21000, "user not authorized to app");
                } else {
                    context.callBackFailed(i, errMsg);
                }
            }
        });
    }
}
