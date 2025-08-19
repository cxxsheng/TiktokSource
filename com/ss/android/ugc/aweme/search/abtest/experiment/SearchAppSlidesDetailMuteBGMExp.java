package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;

@ABKey("search_app_slides_detail_MuteBGM")
/* loaded from: classes48.dex */
public final class SearchAppSlidesDetailMuteBGMExp {

    @Group(isDefault = true)
    public static final SearchAppSlidesDetailMuteBGMConfig LIZ = new SearchAppSlidesDetailMuteBGMConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(220));

    public static final class EnterFromMuteBGMCInfo {

        @SerializedName("enter_from")
        public String enterFrom = "";

        @SerializedName("check_column_type")
        public final boolean isCheckColumnType;

        public final String getEnterFrom() {
            return this.enterFrom;
        }

        public final boolean isCheckColumnType() {
            return this.isCheckColumnType;
        }

        public final void setEnterFrom(String str) {
            this.enterFrom = str;
        }
    }

    public static final class SearchAppSlidesDetailMuteBGMConfig {

        @SerializedName("enable")
        public final boolean enable;

        @SerializedName("enter_from_list")
        public ArrayList<EnterFromMuteBGMCInfo> enterFromList = new ArrayList<>();

        public final boolean getEnable() {
            return this.enable;
        }

        public final ArrayList<EnterFromMuteBGMCInfo> getEnterFromList() {
            return this.enterFromList;
        }

        public final void setEnterFromList(ArrayList<EnterFromMuteBGMCInfo> arrayList) {
            this.enterFromList = arrayList;
        }
    }
}
