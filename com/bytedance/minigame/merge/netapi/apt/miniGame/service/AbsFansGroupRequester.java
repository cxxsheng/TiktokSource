package com.bytedance.minigame.merge.netapi.apt.miniGame.service;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AbsFansGroupRequester extends AbsNetRequester {
    public final BdpAppContext appContext;

    public static final class CanJoinParams {
        public String app_id;
        public String group_id;
        public String open_id;

        public final JSONObject getPostData() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Constants.APP_ID, this.app_id);
            jSONObject.put("open_id", this.open_id);
            jSONObject.put("group_id", this.group_id);
            return jSONObject;
        }

        public final String paramErrMsg() {
            if (TextUtils.isEmpty(this.app_id)) {
                return "app_id is null!";
            }
            if (TextUtils.isEmpty(this.open_id)) {
                return "open_id is null!";
            }
            if (TextUtils.isEmpty(this.group_id)) {
                return "group_id is null!";
            }
            return null;
        }
    }

    public static final class CheckGroupInfoParams {
        public String code;
        public String mp_id;
        public String open_id;

        public final JSONObject getPostData() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mp_id", this.mp_id);
            jSONObject.put("open_id", this.open_id);
            jSONObject.put("code", this.code);
            return jSONObject;
        }

        public final String paramErrMsg() {
            if (TextUtils.isEmpty(this.mp_id)) {
                return "mp_id is null!";
            }
            if (TextUtils.isEmpty(this.open_id)) {
                return "open_id is null!";
            }
            return null;
        }
    }

    public static final class CreateGroupInfoParams {
        public String code;
        public String group_desc;
        public String group_name;
        public String mp_id;

        public final JSONObject getPostData() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mp_id", this.mp_id);
            jSONObject.put("group_name", this.group_name);
            jSONObject.put("group_desc", this.group_desc);
            jSONObject.put("code", this.code);
            return jSONObject;
        }

        public final String paramErrMsg() {
            if (TextUtils.isEmpty(this.mp_id)) {
                return "mp_id is null!";
            }
            if (TextUtils.isEmpty(this.group_name)) {
                return "group_name is null!";
            }
            if (TextUtils.isEmpty(this.group_desc)) {
                return "group_desc is null!";
            }
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsFansGroupRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    public final Chain<NetResult<JSONObject>> requestCanJoin(CanJoinParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("CanJoin");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.onLifecycleOnlyDestroy(this.appContext);
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("CanJoin");
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 105));
    }

    public final Chain<NetResult<JSONObject>> requestCheckGroupInfo(CheckGroupInfoParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("CheckGroupInfo");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.onLifecycleOnlyDestroy(this.appContext);
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("CheckGroupInfo");
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 106));
    }

    public final Chain<NetResult<JSONObject>> requestCreateGroupInfo(CreateGroupInfoParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("CreateGroupInfo");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.onLifecycleOnlyDestroy(this.appContext);
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("CreateGroupInfo");
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 107));
    }
}
