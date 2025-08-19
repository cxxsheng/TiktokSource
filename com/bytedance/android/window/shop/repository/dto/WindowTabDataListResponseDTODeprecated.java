package com.bytedance.android.window.shop.repository.dto;

import X.C0NRB;
import X.C0O0T;
import X.C606860NkP;
import X.C606900NkT;
import X.C606960NkZ;
import X.C607080Nkl;
import X.C610750Nqg;
import com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes7.dex */
public final class WindowTabDataListResponseDTODeprecated extends WindowTabInfoProvider {

    @SerializedName("category_list")
    public final List<C610750Nqg> category;

    @SerializedName("category_data")
    public final String categoryData;

    @SerializedName("common_pass_through")
    public final String commonPassThrough;

    @SerializedName("cursor")
    public final int cursor;

    @SerializedName("dynamic_views")
    public final List<C0O0T> dynamicViews;

    @SerializedName("extension_card_control")
    public final C607080Nkl extensionCardControl;

    @SerializedName("filter_type")
    public final List<C606860NkP> filterType;

    @SerializedName("global_mix_full_cards")
    public final List<C606960NkZ> globalMixFullCards;

    @SerializedName("has_more")
    public final boolean hasMore;

    @SerializedName("hide_empty_status")
    public final boolean hideEmptyStatus;

    @SerializedName("layout")
    public final int layout;

    @SerializedName("mix_full_cards")
    public final List<C606960NkZ> mixFullCards;

    @SerializedName("search_hint")
    public final String searchHint;

    @SerializedName("select_category")
    public final String selectCategoryId;

    @SerializedName("select_sub_category")
    public final String selectSubCategory;

    @SerializedName("sort_types")
    public final List<C0NRB> sortType;

    @SerializedName("ecom_window_goods_sticky_area")
    public final int stickyArea;

    @SerializedName("sub_category_list")
    public final List<C610750Nqg> subCategorys;

    @SerializedName("select_tab_type")
    public final Integer tabType;

    @SerializedName("tabs")
    public final List<Object> tabs;

    @SerializedName("top_cards")
    public final C606960NkZ topCards;

    public final List<C610750Nqg> getCategory() {
        return this.category;
    }

    public final String getCategoryData() {
        return this.categoryData;
    }

    public final String getCommonPassThrough() {
        return this.commonPassThrough;
    }

    public final int getCursor() {
        return this.cursor;
    }

    public final List<C0O0T> getDynamicViews() {
        return this.dynamicViews;
    }

    public final C607080Nkl getExtensionCardControl() {
        return this.extensionCardControl;
    }

    public final List<C606860NkP> getFilterType() {
        return this.filterType;
    }

    public final List<C606960NkZ> getGlobalMixFullCards() {
        return this.globalMixFullCards;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final boolean getHideEmptyStatus() {
        return this.hideEmptyStatus;
    }

    public final int getLayout() {
        return this.layout;
    }

    public final List<C606960NkZ> getMixFullCards() {
        return this.mixFullCards;
    }

    public final String getSearchHint() {
        return this.searchHint;
    }

    public final String getSelectCategoryId() {
        return this.selectCategoryId;
    }

    public final String getSelectSubCategory() {
        return this.selectSubCategory;
    }

    public final List<C0NRB> getSortType() {
        return this.sortType;
    }

    public final int getStickyArea() {
        return this.stickyArea;
    }

    public final List<C610750Nqg> getSubCategorys() {
        return this.subCategorys;
    }

    public final Integer getTabType() {
        return this.tabType;
    }

    public final List<Object> getTabs() {
        return this.tabs;
    }

    @Override // com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider
    public String getTargetSelectCategoryId() {
        return this.selectCategoryId;
    }

    @Override // com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider
    public String getTargetSelectSubCategoryId() {
        return this.selectSubCategory;
    }

    public final C606960NkZ getTopCards() {
        return this.topCards;
    }

    @Override // com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider
    public int getWindowStatusCode() {
        return getStatusCode();
    }

    @Override // com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider
    public int cardCount() {
        List<C606960NkZ> list = this.mixFullCards;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider
    public List<C610750Nqg> categories() {
        List<C610750Nqg> list = this.category;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider
    public String msg() {
        String message = getMessage();
        if (message == null) {
            return "";
        }
        return message;
    }

    @Override // com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider
    public List<C610750Nqg> subCategories() {
        List<C610750Nqg> list = this.subCategorys;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider
    public WindowLayoutType getWindowLayoutType() {
        C606900NkT c606900NkT = WindowLayoutType.Companion;
        Integer numValueOf = Integer.valueOf(this.layout);
        c606900NkT.getClass();
        WindowLayoutType windowLayoutTypeLIZ = C606900NkT.LIZ(numValueOf);
        if (windowLayoutTypeLIZ == null) {
            return WindowLayoutType.SINGLECOLUMN;
        }
        return windowLayoutTypeLIZ;
    }

    public WindowTabDataListResponseDTODeprecated() {
        this(null, null, null, null, null, null, false, 0, null, null, null, null, null, -1, null, null, false, 0, null, null, null);
    }

    public WindowTabDataListResponseDTODeprecated(Integer num, String str, List<C606860NkP> list, List<C606960NkZ> list2, String str2, List<C606960NkZ> list3, boolean z, int i, List<C0NRB> list4, List<Object> list5, String str3, String str4, C607080Nkl c607080Nkl, int i2, C606960NkZ c606960NkZ, List<C610750Nqg> list6, boolean z2, int i3, List<C610750Nqg> list7, List<C0O0T> list8, String str5) {
        this.tabType = num;
        this.selectCategoryId = str;
        this.filterType = list;
        this.mixFullCards = list2;
        this.categoryData = str2;
        this.globalMixFullCards = list3;
        this.hasMore = z;
        this.cursor = i;
        this.sortType = list4;
        this.tabs = list5;
        this.searchHint = str3;
        this.commonPassThrough = str4;
        this.extensionCardControl = c607080Nkl;
        this.layout = i2;
        this.topCards = c606960NkZ;
        this.category = list6;
        this.hideEmptyStatus = z2;
        this.stickyArea = i3;
        this.subCategorys = list7;
        this.dynamicViews = list8;
        this.selectSubCategory = str5;
    }
}
