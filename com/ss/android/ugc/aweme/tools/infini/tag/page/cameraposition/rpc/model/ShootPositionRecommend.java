package com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model.ShootPositionCommon;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes32.dex */
public final class ShootPositionRecommend {

    public static final class ShootPositionRecommendRequest implements Serializable {
        public static final long serialVersionUID = 0;
        public int count;

        @SerializedName("defalut_check_type")
        public int defalutCheckType;

        @SerializedName("image_list")
        public List<SicilyImageStruct> imageList;
        public String text;
        public String title;
    }

    public static final class ShootPositionRecommendResponse extends BaseResponse {

        @SerializedName("position_list")
        public List<ShootPositionRecommendSample> positionList;
    }

    public static final class ShootPositionRecommendSample implements Serializable {
        public static final long serialVersionUID = 0;

        @SerializedName("default_checked")
        public boolean defaultChecked;
        public double score;

        @SerializedName("shoot_position")
        public ShootPositionCommon.ShootPosition shootPosition;
    }

    public static final class SicilyImageStruct implements Serializable {
        public static final long serialVersionUID = 0;
        public int height;
        public String latitude;
        public String longitude;
        public String uri;
        public int width;
    }
}
