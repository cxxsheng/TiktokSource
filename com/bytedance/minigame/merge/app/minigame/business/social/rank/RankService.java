package com.bytedance.minigame.merge.app.minigame.business.social.rank;

import X.C483820IrR;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.netapi.apt.miniGame.service.GetRankParams;
import com.bytedance.minigame.merge.netapi.apt.miniGame.service.SetRankObj;
import com.bytedance.minigame.merge.netapi.apt.miniGame.service.SetRankParams;
import com.bytedance.minigame.merge.netapi.apt.miniGame.service.SetUserGroupObj;
import com.bytedance.minigame.merge.netapi.apt.miniGame.service.SetUserGroupParams;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class RankService extends ContextService<BdpAppContext> {
    public final RankRequester mRankRequester;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public RankService(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.mRankRequester = new RankRequester(getAppContext());
    }

    public void setRankData(JSONObject jSONObject, final RankDataCallback rankDataCallback) {
        Chain<NetResult<JSONObject>> chainRequestSetRank = this.mRankRequester.requestSetRank(new SetRankParams(new SetRankObj(jSONObject)));
        chainRequestSetRank.onLifecycle(getAppContext());
        chainRequestSetRank.map((ICnCall<NetResult<JSONObject>, N>) new ICnCall<NetResult<JSONObject>, Object>() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.rank.RankService.4
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public Object call(NetResult<JSONObject> netResult, Flow flow) {
                JSONObject jSONObject2 = netResult.data;
                if (jSONObject2 != null) {
                    rankDataCallback.onSucceed(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    return null;
                }
                rankDataCallback.onRequestFail();
                return null;
            }
        }).catchJava(Throwable.class, new ICnCall<Throwable, Object>() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.rank.RankService.3
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public Object call(Throwable th, Flow flow) {
                rankDataCallback.onException(th);
                return null;
            }
        }).start();
    }

    public void setUserGroup(String str, final UserGroupCallback userGroupCallback) {
        SetUserGroupObj setUserGroupObj = new SetUserGroupObj();
        setUserGroupObj.groupid = str;
        Chain<NetResult<JSONObject>> chainRequestSetUserGroup = this.mRankRequester.requestSetUserGroup(new SetUserGroupParams(setUserGroupObj));
        chainRequestSetUserGroup.onLifecycle(getAppContext());
        chainRequestSetUserGroup.map((ICnCall<NetResult<JSONObject>, N>) new ICnCall<NetResult<JSONObject>, Object>() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.rank.RankService.6
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public Object call(NetResult<JSONObject> netResult, Flow flow) {
                String str2;
                if (netResult.data != null) {
                    userGroupCallback.onSucceed();
                    return null;
                }
                ErrorInfo errorInfo = netResult.errInfo;
                if (errorInfo.isServerErrCode) {
                    userGroupCallback.onServerError(errorInfo.msg, errorInfo.errCode);
                    return null;
                }
                if (errorInfo.errCode == DefLocalErrorCode.reqParamError.code) {
                    String appId = HostAppInfoUtil.getInstance().getAppId();
                    String appId2 = RankService.this.getAppContext().getAppInfo().getAppId();
                    if (appId2 == null) {
                        str2 = "";
                    } else {
                        str2 = appId2;
                    }
                    userGroupCallback.onUserGroupParamError(C483820IrR.LIZJ(str2), appId, appId2);
                    return null;
                }
                userGroupCallback.onNullResult();
                return null;
            }
        }).catchJava(Throwable.class, new ICnCall<Throwable, Object>() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.rank.RankService.5
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public Object call(Throwable th, Flow flow) {
                userGroupCallback.onException(th);
                return null;
            }
        }).start();
    }

    public void getRankData(JSONObject jSONObject, final RankDataCallback rankDataCallback) {
        String string;
        GetRankParams getRankParams = new GetRankParams();
        getRankParams.queryKey = jSONObject.optString("key");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cloudStorageKeyList");
        if (jSONArrayOptJSONArray == null) {
            string = "";
        } else {
            string = jSONArrayOptJSONArray.toString();
        }
        getRankParams.queryCloudStorageKeyList = string;
        Chain<NetResult<JSONObject>> chainRequestGetRank = this.mRankRequester.requestGetRank(getRankParams);
        chainRequestGetRank.onLifecycle(getAppContext());
        chainRequestGetRank.map((ICnCall<NetResult<JSONObject>, N>) new ICnCall<NetResult<JSONObject>, Object>() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.rank.RankService.2
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public Object call(NetResult<JSONObject> netResult, Flow flow) {
                JSONObject jSONObject2 = netResult.data;
                if (jSONObject2 != null) {
                    rankDataCallback.onSucceed(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    return null;
                }
                rankDataCallback.onRequestFail();
                return null;
            }
        }).catchJava(Throwable.class, new ICnCall<Throwable, Object>() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.rank.RankService.1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public Object call(Throwable th, Flow flow) {
                rankDataCallback.onException(th);
                return null;
            }
        }).start();
    }
}
