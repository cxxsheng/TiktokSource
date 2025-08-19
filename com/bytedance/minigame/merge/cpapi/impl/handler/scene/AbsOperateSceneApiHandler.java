package com.bytedance.minigame.merge.cpapi.impl.handler.scene;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.scene.Scene;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class AbsOperateSceneApiHandler extends AbsAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class ParamParser {
        public final ApiInvokeInfo apiInvokeInfo;
        public final String scene;

        public final ApiInvokeInfo getApiInvokeInfo() {
            return this.apiInvokeInfo;
        }

        public final String getScene() {
            return this.scene;
        }

        public final JSONObject getParams() {
            return this.apiInvokeInfo.getJsonParams().toJson();
        }

        public final boolean isCheckScene() {
            return Intrinsics.areEqual(this.apiInvokeInfo.getApiName(), "checkScene");
        }

        public final boolean isNavigationToScene() {
            return Intrinsics.areEqual(this.apiInvokeInfo.getApiName(), "navigateToScene");
        }

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
            this.apiInvokeInfo = apiInvokeInfo;
            String str = (String) apiInvokeInfo.getParam(Scene.SCENE_SERVICE, String.class);
            this.scene = str == null ? "sidebar" : str;
        }
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        handleApi(new ParamParser(apiInvokeInfo), apiInvokeInfo);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsOperateSceneApiHandler(IApiRuntime currentApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(currentApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(currentApiRuntime, "currentApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
