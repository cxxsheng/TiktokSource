package com.bytedance.minigame.merge.cpapi.apt.api.cpapi.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.scene.Scene;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class AbsGetLaunchOptionsSyncApiHandler extends AbsGameSyncApiHandler {

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder extra(String str) {
            this.params.put(MiPushMessage.KEY_EXTRA, str);
            return this;
        }

        public CallbackParamBuilder group_id(String str) {
            this.params.put("group_id", str);
            return this;
        }

        public CallbackParamBuilder isSticky(Boolean bool) {
            this.params.put("isSticky", bool);
            return this;
        }

        public CallbackParamBuilder path(String str) {
            this.params.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
            return this;
        }

        public CallbackParamBuilder query(String str) {
            this.params.put("query", str);
            return this;
        }

        public CallbackParamBuilder refererInfo(JSONObject jSONObject) {
            this.params.put("refererInfo", jSONObject);
            return this;
        }

        public CallbackParamBuilder scene(String str) {
            this.params.put(Scene.SCENE_SERVICE, str);
            return this;
        }

        public CallbackParamBuilder shareTicket(String str) {
            this.params.put("shareTicket", str);
            return this;
        }

        public CallbackParamBuilder subScene(String str) {
            this.params.put("subScene", str);
            return this;
        }

        public CallbackParamBuilder suggestCreateRoomAutomatically(Boolean bool) {
            this.params.put("suggestCreateRoomAutomatically", bool);
            return this;
        }
    }

    public AbsGetLaunchOptionsSyncApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }
}
