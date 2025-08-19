package com.ss.android.ugc.aweme.profile.panda.network.response;

import X.C10MH;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.ProfileDraftAndPrivateEntranceExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.social.experiment.SupportRecentDelete;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CombineMixListResponse extends BaseResponse {
    public static final C10MH Companion = new Object() { // from class: X.10MH
    };

    @SerializedName("private_aweme_combine_count")
    public Integer awemeCombineCount;

    @SerializedName("aweme_list")
    public List<? extends Aweme> awemeList;

    @SerializedName("business_extra")
    public String businessExtra;

    @SerializedName("cover_list")
    public List<? extends UrlModel> coverList;

    @SerializedName("entrance_style")
    public Integer entranceStyle;

    @SerializedName("entrance_text")
    public String entranceText;
    public boolean hasLocalMemory;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("private_entrance")
    public Boolean privateEntrance;
    public int totalCount;
    public List<? extends UrlModel> coverListToShow = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("recycle_entrance")
    public Boolean recycleEntrance = Boolean.FALSE;

    @SerializedName("recycle_aweme_count")
    public Integer recycleAwemeCount = 0;

    public final Integer getAwemeCombineCount() {
        return this.awemeCombineCount;
    }

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final String getBusinessExtra() {
        return this.businessExtra;
    }

    public final List<UrlModel> getCoverList() {
        return this.coverList;
    }

    public final List<UrlModel> getCoverListToShow() {
        return this.coverListToShow;
    }

    public final Integer getEntranceStyle() {
        return this.entranceStyle;
    }

    public final String getEntranceText() {
        return this.entranceText;
    }

    public final boolean getHasLocalMemory() {
        return this.hasLocalMemory;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final Boolean getPrivateEntrance() {
        return this.privateEntrance;
    }

    public final Integer getRecycleAwemeCount() {
        return this.recycleAwemeCount;
    }

    public final Boolean getRecycleEntrance() {
        return this.recycleEntrance;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public final boolean isEntranceStyleInvalid() {
        Integer num = this.entranceStyle;
        if (num != null && num.intValue() == 0) {
            return true;
        }
        return false;
    }

    public final CombineMixListResponse copy() {
        CombineMixListResponse combineMixListResponse = new CombineMixListResponse();
        combineMixListResponse.totalCount = this.totalCount;
        combineMixListResponse.hasLocalMemory = this.hasLocalMemory;
        combineMixListResponse.coverListToShow = this.coverListToShow;
        combineMixListResponse.awemeCombineCount = this.awemeCombineCount;
        combineMixListResponse.privateEntrance = this.privateEntrance;
        combineMixListResponse.coverList = this.coverList;
        combineMixListResponse.awemeList = this.awemeList;
        combineMixListResponse.entranceStyle = this.entranceStyle;
        combineMixListResponse.entranceText = this.entranceText;
        combineMixListResponse.businessExtra = this.businessExtra;
        combineMixListResponse.logPb = this.logPb;
        combineMixListResponse.recycleEntrance = this.recycleEntrance;
        combineMixListResponse.recycleAwemeCount = this.recycleAwemeCount;
        return combineMixListResponse;
    }

    public final boolean hasEntrance() {
        Lazy lazy = ProfileDraftAndPrivateEntranceExp.LIZ;
        if (ProfileDraftAndPrivateEntranceExp.LIZIZ) {
            return false;
        }
        Boolean bool = this.privateEntrance;
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool2) && this.totalCount <= 0 && !this.hasLocalMemory && (!SupportRecentDelete.LIZ() || !Intrinsics.areEqual(this.recycleEntrance, bool2))) {
            return false;
        }
        return true;
    }

    public final boolean hasEntranceInList() {
        Lazy lazy = ProfileDraftAndPrivateEntranceExp.LIZ;
        if (!ProfileDraftAndPrivateEntranceExp.LIZIZ) {
            return false;
        }
        Boolean bool = this.privateEntrance;
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool2) && this.totalCount <= 0 && !this.hasLocalMemory && (!SupportRecentDelete.LIZ() || !Intrinsics.areEqual(this.recycleEntrance, bool2))) {
            return false;
        }
        return true;
    }

    public final void setAwemeCombineCount(Integer num) {
        this.awemeCombineCount = num;
    }

    public final void setAwemeList(List<? extends Aweme> list) {
        this.awemeList = list;
    }

    public final void setBusinessExtra(String str) {
        this.businessExtra = str;
    }

    public final void setCoverList(List<? extends UrlModel> list) {
        this.coverList = list;
    }

    public final void setEntranceStyle(Integer num) {
        this.entranceStyle = num;
    }

    public final void setEntranceText(String str) {
        this.entranceText = str;
    }

    public final void setHasLocalMemory(boolean z) {
        this.hasLocalMemory = z;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public final void setPrivateEntrance(Boolean bool) {
        this.privateEntrance = bool;
    }

    public final void setRecycleAwemeCount(Integer num) {
        this.recycleAwemeCount = num;
    }

    public final void setRecycleEntrance(Boolean bool) {
        this.recycleEntrance = bool;
    }

    public final void setTotalCount(int i) {
        this.totalCount = i;
    }

    public final void setCoverListToShow(List<? extends UrlModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.coverListToShow = list;
    }

    public final boolean isEquals(CombineMixListResponse data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.totalCount == data.totalCount && Intrinsics.areEqual(this.privateEntrance, data.privateEntrance) && hasSameCovers(this.coverListToShow, data.coverListToShow) && Intrinsics.areEqual(this.entranceStyle, data.entranceStyle) && Intrinsics.areEqual(this.entranceText, data.entranceText) && Intrinsics.areEqual(this.recycleEntrance, data.recycleEntrance) && Intrinsics.areEqual(this.recycleAwemeCount, data.recycleAwemeCount)) {
            return true;
        }
        return false;
    }

    private final boolean hasSameCovers(List<? extends UrlModel> list, List<? extends UrlModel> list2) {
        if (Intrinsics.areEqual(list, list2)) {
            return true;
        }
        if (list.size() != list2.size()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (!Intrinsics.areEqual(list.get(i).getUri(), list2.get(i).getUri())) {
                return false;
            }
            i = i2;
        }
        return true;
    }
}
