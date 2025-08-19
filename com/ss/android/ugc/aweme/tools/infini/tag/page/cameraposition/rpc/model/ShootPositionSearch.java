package com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model.ShootPositionCommon;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes32.dex */
public final class ShootPositionSearch {

    public static final class ShootPositionSearchRequest implements Serializable {
        public static final long serialVersionUID = 0;
        public int count;
        public long cursor;
        public String latitude;
        public String longitude;
        public String query;
    }

    public static final class ShootPositionSearchResponse extends BaseResponse {

        @SerializedName("has_more")
        public boolean hasMore;

        @SerializedName("next_cursor")
        public long nextCursor;

        @SerializedName("position_list")
        public List<ShootPositionCommon.ShootPosition> positionList;
    }
}
