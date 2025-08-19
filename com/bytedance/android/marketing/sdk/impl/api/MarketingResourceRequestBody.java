package com.bytedance.android.marketing.sdk.impl.api;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class MarketingResourceRequestBody {

    @SerializedName("CommonCtx")
    public final CommonCtx commonCtx;

    @SerializedName("extra_info")
    public final ExtraInfo extraInfo;

    @SerializedName("is_sdk_request")
    public final int isSdkRequest;

    @SerializedName("storage")
    public final String storage;

    private Object[] getObjects() {
        return new Object[]{this.commonCtx, Integer.valueOf(this.isSdkRequest), this.extraInfo, this.storage};
    }

    public final MarketingResourceRequestBody copy(CommonCtx commonCtx, int i, ExtraInfo extraInfo, String storage) {
        Intrinsics.checkNotNullParameter(commonCtx, "commonCtx");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        Intrinsics.checkNotNullParameter(storage, "storage");
        return new MarketingResourceRequestBody(commonCtx, i, extraInfo, storage);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MarketingResourceRequestBody) {
            return CheckNpe.checkEqual(((MarketingResourceRequestBody) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MarketingResourceRequestBody:%s,%s,%s,%s", getObjects());
    }

    public static final class CommonCtx {

        @SerializedName("scene_info")
        public final SceneInfo sceneInfo;

        private Object[] getObjects() {
            return new Object[]{this.sceneInfo};
        }

        public final CommonCtx copy(SceneInfo sceneInfo) {
            Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
            return new CommonCtx(sceneInfo);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof CommonCtx) {
                return CheckNpe.checkEqual(((CommonCtx) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("MarketingResourceRequestBody$CommonCtx:%s", getObjects());
        }

        public final SceneInfo getSceneInfo() {
            return this.sceneInfo;
        }

        public CommonCtx(SceneInfo sceneInfo) {
            Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
            this.sceneInfo = sceneInfo;
        }
    }

    /* loaded from: classes20.dex */
    public static final class ExtraInfo {

        @SerializedName("ec_marketing_ohr_info")
        public final String ecMarketingOhrInfo;

        @SerializedName("pass_through_marketing_info")
        public final String passThroughMarketingInfo;

        private Object[] getObjects() {
            return new Object[]{this.ecMarketingOhrInfo, this.passThroughMarketingInfo};
        }

        public final ExtraInfo copy(String ecMarketingOhrInfo, String passThroughMarketingInfo) {
            Intrinsics.checkNotNullParameter(ecMarketingOhrInfo, "ecMarketingOhrInfo");
            Intrinsics.checkNotNullParameter(passThroughMarketingInfo, "passThroughMarketingInfo");
            return new ExtraInfo(ecMarketingOhrInfo, passThroughMarketingInfo);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ExtraInfo) {
                return CheckNpe.checkEqual(((ExtraInfo) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("MarketingResourceRequestBody$ExtraInfo:%s,%s", getObjects());
        }

        public final String getEcMarketingOhrInfo() {
            return this.ecMarketingOhrInfo;
        }

        public final String getPassThroughMarketingInfo() {
            return this.passThroughMarketingInfo;
        }

        public ExtraInfo(String ecMarketingOhrInfo, String passThroughMarketingInfo) {
            Intrinsics.checkNotNullParameter(ecMarketingOhrInfo, "ecMarketingOhrInfo");
            Intrinsics.checkNotNullParameter(passThroughMarketingInfo, "passThroughMarketingInfo");
            this.ecMarketingOhrInfo = ecMarketingOhrInfo;
            this.passThroughMarketingInfo = passThroughMarketingInfo;
        }
    }

    /* loaded from: classes52.dex */
    public static final class SceneInfo {

        @SerializedName("enter_from")
        public final String enterFrom;

        @SerializedName("resource_slots")
        public final List<String> resourceSlots;

        @SerializedName(Scene.SCENE_SERVICE)
        public final int scene;

        @SerializedName("scene_id")
        public final String sceneId;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.scene), this.sceneId, this.resourceSlots, this.enterFrom};
        }

        public final SceneInfo copy(int i, String sceneId, List<String> resourceSlots, String enterFrom) {
            Intrinsics.checkNotNullParameter(sceneId, "sceneId");
            Intrinsics.checkNotNullParameter(resourceSlots, "resourceSlots");
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            return new SceneInfo(i, sceneId, resourceSlots, enterFrom);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof SceneInfo) {
                return CheckNpe.checkEqual(((SceneInfo) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("MarketingResourceRequestBody$SceneInfo:%s,%s,%s,%s", getObjects());
        }

        public final String getEnterFrom() {
            return this.enterFrom;
        }

        public final List<String> getResourceSlots() {
            return this.resourceSlots;
        }

        public final int getScene() {
            return this.scene;
        }

        public final String getSceneId() {
            return this.sceneId;
        }

        public SceneInfo(int i, String sceneId, List<String> resourceSlots, String enterFrom) {
            Intrinsics.checkNotNullParameter(sceneId, "sceneId");
            Intrinsics.checkNotNullParameter(resourceSlots, "resourceSlots");
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            this.scene = i;
            this.sceneId = sceneId;
            this.resourceSlots = resourceSlots;
            this.enterFrom = enterFrom;
        }
    }

    public final CommonCtx getCommonCtx() {
        return this.commonCtx;
    }

    public final ExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    public final String getStorage() {
        return this.storage;
    }

    public final int isSdkRequest() {
        return this.isSdkRequest;
    }

    public MarketingResourceRequestBody(CommonCtx commonCtx, int i, ExtraInfo extraInfo, String storage) {
        Intrinsics.checkNotNullParameter(commonCtx, "commonCtx");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.commonCtx = commonCtx;
        this.isSdkRequest = i;
        this.extraInfo = extraInfo;
        this.storage = storage;
    }
}
