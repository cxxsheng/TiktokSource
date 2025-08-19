package com.ss.android.ecom.pigeon.conv.dto;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class GetIconsResponse {

    @SerializedName("icon_list")
    public List<Icon> LIZ = CollectionsKt__CollectionsKt.emptyList();

    public static final class Icon {

        @SerializedName("type")
        public String LIZ = "";

        @SerializedName("sub_type")
        public String LIZIZ = "";

        @SerializedName("schema")
        public String LIZJ = "";

        @SerializedName(MiPushMessage.KEY_CONTENT)
        public String LIZLLL = "";

        @SerializedName("display_type")
        public String LJ = "";

        @SerializedName("icon_url")
        public String LJFF = "";

        @SerializedName("icon_name")
        public String LJI = "";

        @SerializedName("tips")
        public String LJII = "";

        @SerializedName("icon_code")
        public String LJIIIIZZ = "";

        @SerializedName("btm_cdid")
        public String LJIIIZ = "";

        public final String getContent() {
            return this.LIZLLL;
        }

        public final String getDisplayType() {
            return this.LJ;
        }

        public final String getIconCode() {
            return this.LJIIIIZZ;
        }

        public final String getIconName() {
            return this.LJI;
        }

        public final String getIconUrl() {
            return this.LJFF;
        }

        public final String getSchema() {
            return this.LIZJ;
        }

        public final String getSubType() {
            return this.LIZIZ;
        }

        public final String getType() {
            return this.LIZ;
        }
    }

    public final List<Icon> getIconList() {
        return this.LIZ;
    }

    public final void LIZ(List<Icon> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LIZ = list;
    }
}
