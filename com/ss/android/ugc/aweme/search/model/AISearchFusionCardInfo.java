package com.ss.android.ugc.aweme.search.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class AISearchFusionCardInfo implements Serializable {

    @SerializedName("business_data_id")
    public String businessDataId;

    @SerializedName("display")
    public Display display;

    public static final class Display implements Serializable {

        @SerializedName("data")
        public Data data;

        public static final class Data implements Serializable {

            @SerializedName("is_douyin_search_video_jump")
            public Boolean isDouyinSearchVideoJump;

            public final Boolean isDouyinSearchVideoJump() {
                return this.isDouyinSearchVideoJump;
            }

            public Data() {
                this(null);
            }

            public final void setDouyinSearchVideoJump(Boolean bool) {
                this.isDouyinSearchVideoJump = bool;
            }

            public Data(Boolean bool) {
                this.isDouyinSearchVideoJump = bool;
            }
        }

        public final Data getData() {
            return this.data;
        }

        public Display() {
            this(null);
        }

        public final void setData(Data data) {
            this.data = data;
        }

        public Display(Data data) {
            this.data = data;
        }
    }

    public final String getBusinessDataId() {
        return this.businessDataId;
    }

    public final Display getDisplay() {
        return this.display;
    }

    public final void setBusinessDataId(String str) {
        this.businessDataId = str;
    }

    public final void setDisplay(Display display) {
        this.display = display;
    }
}
