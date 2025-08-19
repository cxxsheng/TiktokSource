package com.ss.android.ugc.aweme.discover.model.commodity.select;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class RenderItem implements Serializable, Parcelable {
    public static final CREATOR CREATOR = new CREATOR();
    public transient BusinessItem a;
    public transient StyleItem b;

    @SerializedName("bar_config")
    public List<FilterBarConfig> barConfigs;
    public transient RenderItem c;

    @SerializedName("children_component")
    public List<RenderItem> childrenComponent;

    @SerializedName("click_toast_info")
    public ClickToastInfo clickToastInfo;

    @SerializedName("column_count")
    public Integer columnCount;

    @SerializedName("component_id")
    public String componentId;

    @SerializedName("component_type")
    public String componentType;

    @SerializedName("counter_tab_type")
    public String countTabType;

    @SerializedName("counter_election")
    public Boolean counterElection;

    @SerializedName("custom_order")
    public Integer customOrder;
    public transient RenderLine d;

    @SerializedName("data_id")
    public String dataId;

    @SerializedName("default_show_count")
    public Integer defaultShowCount;

    @SerializedName("disable_selected")
    public Boolean disableSelected;
    public transient BaseSelectItemView e;

    @SerializedName("end_time")
    public String endTime;

    @SerializedName("english_text")
    public String englishText;
    public transient String f;

    @SerializedName("filter_board_new_style")
    public boolean filterBoardNewStyle;

    @SerializedName("filter_board_sidebar_show")
    public boolean filterBoardSidebarShow;

    @SerializedName("fixed_position")
    public int fixedPosition;
    public transient String g;

    @SerializedName("gradual_change_enabled")
    public Boolean gradualChangeEnable;

    @SerializedName("group_id")
    public String groupId;
    public transient String h;

    @SerializedName("head_text")
    public String headText;

    @SerializedName("height")
    public Float height;
    public transient boolean i;

    @SerializedName("item_inner_bottom_padding")
    public int innerBottomPadding;

    @SerializedName("item_inner_left_padding")
    public int innerLeftPadding;

    @SerializedName("item_inner_right_padding")
    public int innerRightPadding;

    @SerializedName("item_inner_top_padding")
    public int innerTopPadding;

    @SerializedName("is_default_select")
    public Boolean isDefaultSelect;
    public transient SelectItemStatus j;
    public transient Integer k;
    public transient FilterLogParams l;

    @SerializedName("left_postscript_text")
    public String leftPostscriptText;

    @SerializedName("left_text")
    public String leftText;

    @SerializedName("list_level_num")
    public Integer listLevelNum;

    /* renamed from: m, reason: collision with root package name */
    public transient boolean f9477m;
    public Boolean mHasClickChildren;
    public transient boolean n;

    @SerializedName("need_mutex")
    public String needMutex;

    @SerializedName("new_style_with_tab")
    public boolean newStyleWithTab;
    public transient boolean o;
    public transient String p;

    @SerializedName("panel_item_width_strategy")
    public int panelItemWidthStrategy;

    @SerializedName("pin_to_top")
    public Integer pinToTop;

    @SerializedName("postscript_text")
    public String postscriptText;
    public transient String q;

    @SerializedName("right_postscript_text")
    public String rightPostscriptText;

    @SerializedName("right_text")
    public String rightText;

    @SerializedName("selected_head_text")
    public String selectedHeadText;

    @SerializedName("should_show_as_manual_select")
    public Boolean shouldShowAsManualSelectWhenDefaultSelect;

    @SerializedName("style_id")
    public String styleId;

    @SerializedName("sub_board_width")
    public int subBoardWidth;

    @SerializedName("sub_text")
    public String subText;

    @SerializedName("tab_type")
    public String tabType;

    @SerializedName("tail_text")
    public String tailText;

    @SerializedName("text")
    public String text;

    @SerializedName("text_type")
    public String textType;

    @SerializedName("unique_id")
    public String uniqueId;

    @SerializedName("use_text_when_default_select")
    public Boolean useTextWhenDefaultSelect;

    @SerializedName("width")
    public Float width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static final class ClickToastInfo implements Serializable, Parcelable {
        public static final CREATOR CREATOR = new CREATOR();

        @SerializedName("select_toast_key")
        public String selectToastKey;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public ClickToastInfo() {
        }

        public final String getSelectToastKey() {
            return this.selectToastKey;
        }

        public static final class CREATOR implements Parcelable.Creator<ClickToastInfo> {
            @Override // android.os.Parcelable.Creator
            public final ClickToastInfo[] newArray(int i) {
                return new ClickToastInfo[i];
            }

            @Override // android.os.Parcelable.Creator
            public final ClickToastInfo createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ClickToastInfo(parcel);
            }
        }

        public final void setSelectToastKey(String str) {
            this.selectToastKey = str;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ClickToastInfo(Parcel parcel) {
            this();
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            this.selectToastKey = parcel.readString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.writeString(this.selectToastKey);
        }
    }

    public static final class FilterLogParams {
        public String filterOption;
        public String filterOptionId;
        public String filterOptionType;
        public String filterOptionWordId;
        public String filterOptionWordName;
        public String isHidden;
        public Long maxInterval;
        public Long minInterval;
        public String position;
        public String secFilterOption;
        public String wordPosition;

        public final String LIZ() {
            return this.filterOption;
        }

        public final String LIZIZ() {
            return this.filterOptionId;
        }

        public final String LIZJ() {
            return this.filterOptionWordId;
        }

        public final String LIZLLL() {
            return this.filterOptionWordName;
        }

        public final Long LJ() {
            return this.maxInterval;
        }

        public final Long LJFF() {
            return this.minInterval;
        }

        public final String LJI() {
            return this.position;
        }

        public final String LJII() {
            return this.secFilterOption;
        }

        public final String LJIIIIZZ() {
            return this.wordPosition;
        }

        public final String LJIIJ() {
            return this.isHidden;
        }

        public final String getFilterOptionType() {
            return this.filterOptionType;
        }

        public final void LJIILL() {
            this.isHidden = ProfileManager.VERSION;
        }

        public final void LJIIJJI(String str) {
            this.filterOption = str;
        }

        public final void LJIIL(String str) {
            this.filterOptionId = str;
        }

        public final void LJIILIIL(String str) {
            this.filterOptionWordId = str;
        }

        public final void LJIILJJIL(String str) {
            this.filterOptionWordName = str;
        }

        public final void LJIILLIIL(Long l) {
            this.maxInterval = l;
        }

        public final void LJIIZILJ(Long l) {
            this.minInterval = l;
        }

        public final void LJIJ(String str) {
            this.position = str;
        }

        public final void LJIJI(String str) {
            this.secFilterOption = str;
        }

        public final void LJIJJ(String str) {
            this.wordPosition = str;
        }

        public final void setFilterOptionType(String str) {
            this.filterOptionType = str;
        }

        public final void LJIIIZ(FilterLogParams parentFilterLogParams) {
            Intrinsics.checkNotNullParameter(parentFilterLogParams, "parentFilterLogParams");
            this.filterOption = parentFilterLogParams.filterOption;
            this.filterOptionId = parentFilterLogParams.filterOptionId;
            this.filterOptionType = parentFilterLogParams.filterOptionType;
            this.position = parentFilterLogParams.position;
            this.isHidden = parentFilterLogParams.isHidden;
            this.secFilterOption = parentFilterLogParams.secFilterOption;
        }
    }

    public final boolean getAvoidBoardBottomPadding() {
        return this.i;
    }

    public final List<FilterBarConfig> getBarConfigs() {
        return this.barConfigs;
    }

    public final BusinessItem getBusinessItem() {
        return this.a;
    }

    public final List<RenderItem> getChildrenComponent() {
        return this.childrenComponent;
    }

    public final ClickToastInfo getClickToastInfo() {
        return this.clickToastInfo;
    }

    public final Integer getColumnCount() {
        return this.columnCount;
    }

    public final String getComponentId() {
        return this.componentId;
    }

    public final String getComponentType() {
        return this.componentType;
    }

    public final String getCountTabType() {
        return this.countTabType;
    }

    public final Boolean getCounterElection() {
        return this.counterElection;
    }

    public final SelectItemStatus getCurrentStatus() {
        return this.j;
    }

    public final Integer getCustomOrder() {
        return this.customOrder;
    }

    public final String getDataId() {
        return this.dataId;
    }

    public final Integer getDefaultShowCount() {
        return this.defaultShowCount;
    }

    public final Boolean getDisableSelected() {
        return this.disableSelected;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final String getEnglishText() {
        return this.englishText;
    }

    public final boolean getFilterBoardNewStyle() {
        return this.filterBoardNewStyle;
    }

    public final boolean getFilterBoardSidebarShow() {
        return this.filterBoardSidebarShow;
    }

    public final FilterLogParams getFilterLogParams() {
        return this.l;
    }

    public final String getFilterOptionRank() {
        return this.g;
    }

    public final String getFilterOptionRow() {
        return this.f;
    }

    public final int getFixedPosition() {
        return this.fixedPosition;
    }

    public final Boolean getGradualChangeEnable() {
        return this.gradualChangeEnable;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getHeadText() {
        return this.headText;
    }

    public final Float getHeight() {
        return this.height;
    }

    public final String getImprId() {
        return this.q;
    }

    public final int getInnerBottomPadding() {
        return this.innerBottomPadding;
    }

    public final int getInnerLeftPadding() {
        return this.innerLeftPadding;
    }

    public final int getInnerRightPadding() {
        return this.innerRightPadding;
    }

    public final int getInnerTopPadding() {
        return this.innerTopPadding;
    }

    public final String getLeftPostscriptText() {
        return this.leftPostscriptText;
    }

    public final String getLeftText() {
        return this.leftText;
    }

    public final Integer getListLevelNum() {
        return this.listLevelNum;
    }

    public final Boolean getMHasClickChildren() {
        return this.mHasClickChildren;
    }

    public final String getNeedMutex() {
        return this.needMutex;
    }

    public final boolean getNewStyleWithTab() {
        return this.newStyleWithTab;
    }

    public final int getPanelItemWidthStrategy() {
        return this.panelItemWidthStrategy;
    }

    public final RenderItem getParentRenderItem() {
        return this.c;
    }

    public final Integer getPinToTop() {
        return this.pinToTop;
    }

    public final String getPostscriptText() {
        return this.postscriptText;
    }

    public final String getQueryId() {
        return this.p;
    }

    public final RenderLine getRenderLine() {
        return this.d;
    }

    public final BaseSelectItemView getRenderView() {
        return this.e;
    }

    public final String getRightPostscriptText() {
        return this.rightPostscriptText;
    }

    public final String getRightText() {
        return this.rightText;
    }

    public final String getSelectedHeadText() {
        return this.selectedHeadText;
    }

    public final Boolean getShouldShowAsManualSelectWhenDefaultSelect() {
        return this.shouldShowAsManualSelectWhenDefaultSelect;
    }

    public final String getStatusPath() {
        return this.h;
    }

    public final String getStyleId() {
        return this.styleId;
    }

    public final StyleItem getStyleItem() {
        return this.b;
    }

    public final int getSubBoardWidth() {
        return this.subBoardWidth;
    }

    public final String getSubText() {
        return this.subText;
    }

    public final String getTabType() {
        return this.tabType;
    }

    public final String getTailText() {
        return this.tailText;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextType() {
        return this.textType;
    }

    public final Integer getUiMode() {
        return this.k;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public final Boolean getUseTextWhenDefaultSelect() {
        return this.useTextWhenDefaultSelect;
    }

    public final Float getWidth() {
        return this.width;
    }

    public final boolean isCurSelected() {
        return this.f9477m;
    }

    public final Boolean isDefaultSelect() {
        return this.isDefaultSelect;
    }

    public final boolean isFromUpdateSelect() {
        return this.o;
    }

    public final boolean isManualSelected() {
        return this.n;
    }

    public RenderItem() {
        Boolean bool = Boolean.FALSE;
        this.isDefaultSelect = bool;
        this.disableSelected = bool;
        this.counterElection = bool;
        this.gradualChangeEnable = bool;
        this.shouldShowAsManualSelectWhenDefaultSelect = bool;
        this.useTextWhenDefaultSelect = bool;
        this.innerLeftPadding = -1;
        this.innerRightPadding = -1;
        this.innerTopPadding = -1;
        this.innerBottomPadding = -1;
        this.l = new FilterLogParams();
    }

    public final boolean childrenIsClick() {
        List<RenderItem> list = this.childrenComponent;
        boolean z = false;
        if (list != null) {
            Iterator<T> it = list.iterator();
            z = false;
            while (it.hasNext()) {
                Boolean bool = ((RenderItem) it.next()).mHasClickChildren;
                if (bool != null && bool.booleanValue()) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final RenderItem getSelectChildrenComponent() {
        List<RenderItem> list = this.childrenComponent;
        RenderItem renderItem = null;
        if (list != null) {
            for (RenderItem renderItem2 : list) {
                Boolean bool = renderItem2.isDefaultSelect;
                if (bool != null && bool.booleanValue()) {
                    renderItem = renderItem2;
                }
            }
        }
        return renderItem;
    }

    public final String getSelectTagText() {
        String str = this.text;
        if (str == null) {
            str = "";
        }
        List<RenderItem> list = this.childrenComponent;
        if (list != null) {
            for (RenderItem renderItem : list) {
                Boolean bool = renderItem.isDefaultSelect;
                if (bool != null && bool.booleanValue() && (str = renderItem.text) == null) {
                    str = "";
                }
            }
        }
        return str;
    }

    public final List<SelectItemStatus> getSubSelectStatus() {
        SelectListStatus selectListStatus;
        List<SelectItemStatus> subSelectItemList;
        if (this.dataId != null) {
            SelectItemStatus selectItemStatus = this.j;
            if (!(selectItemStatus instanceof SelectListStatus) || (selectListStatus = (SelectListStatus) selectItemStatus) == null || (subSelectItemList = selectListStatus.getSubSelectItemList()) == null) {
                return new ArrayList();
            }
            return subSelectItemList;
        }
        ArrayList arrayList = new ArrayList();
        List<RenderItem> list = this.childrenComponent;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                SelectItemStatus selectItemStatus2 = ((RenderItem) it.next()).j;
                if (selectItemStatus2 != null) {
                    arrayList.add(selectItemStatus2);
                }
            }
        }
        return arrayList;
    }

    public static final class CREATOR implements Parcelable.Creator<RenderItem> {
        @Override // android.os.Parcelable.Creator
        public final RenderItem[] newArray(int i) {
            return new RenderItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RenderItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RenderItem(parcel);
        }
    }

    public final void setAvoidBoardBottomPadding(boolean z) {
        this.i = z;
    }

    public final void setBarConfigs(List<FilterBarConfig> list) {
        this.barConfigs = list;
    }

    public final void setBusinessItem(BusinessItem businessItem) {
        this.a = businessItem;
    }

    public final void setChildrenComponent(List<RenderItem> list) {
        this.childrenComponent = list;
    }

    public final void setClickToastInfo(ClickToastInfo clickToastInfo) {
        this.clickToastInfo = clickToastInfo;
    }

    public final void setColumnCount(Integer num) {
        this.columnCount = num;
    }

    public final void setComponentId(String str) {
        this.componentId = str;
    }

    public final void setComponentType(String str) {
        this.componentType = str;
    }

    public final void setCountTabType(String str) {
        this.countTabType = str;
    }

    public final void setCounterElection(Boolean bool) {
        this.counterElection = bool;
    }

    public final void setCurSelected(boolean z) {
        this.f9477m = z;
    }

    public final void setCurrentStatus(SelectItemStatus selectItemStatus) {
        this.j = selectItemStatus;
    }

    public final void setCustomOrder(Integer num) {
        this.customOrder = num;
    }

    public final void setDataId(String str) {
        this.dataId = str;
    }

    public final void setDefaultSelect(Boolean bool) {
        this.isDefaultSelect = bool;
    }

    public final void setDefaultShowCount(Integer num) {
        this.defaultShowCount = num;
    }

    public final void setDisableSelected(Boolean bool) {
        this.disableSelected = bool;
    }

    public final void setEndTime(String str) {
        this.endTime = str;
    }

    public final void setEnglishText(String str) {
        this.englishText = str;
    }

    public final void setFilterBoardNewStyle(boolean z) {
        this.filterBoardNewStyle = z;
    }

    public final void setFilterBoardSidebarShow(boolean z) {
        this.filterBoardSidebarShow = z;
    }

    public final void setFilterOptionRank(String str) {
        this.g = str;
    }

    public final void setFilterOptionRow(String str) {
        this.f = str;
    }

    public final void setFixedPosition(int i) {
        this.fixedPosition = i;
    }

    public final void setFromUpdateSelect(boolean z) {
        this.o = z;
    }

    public final void setGradualChangeEnable(Boolean bool) {
        this.gradualChangeEnable = bool;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setHeadText(String str) {
        this.headText = str;
    }

    public final void setHeight(Float f) {
        this.height = f;
    }

    public final void setImprId(String str) {
        this.q = str;
    }

    public final void setInnerBottomPadding(int i) {
        this.innerBottomPadding = i;
    }

    public final void setInnerLeftPadding(int i) {
        this.innerLeftPadding = i;
    }

    public final void setInnerRightPadding(int i) {
        this.innerRightPadding = i;
    }

    public final void setInnerTopPadding(int i) {
        this.innerTopPadding = i;
    }

    public final void setLeftPostscriptText(String str) {
        this.leftPostscriptText = str;
    }

    public final void setLeftText(String str) {
        this.leftText = str;
    }

    public final void setListLevelNum(Integer num) {
        this.listLevelNum = num;
    }

    public final void setMHasClickChildren(Boolean bool) {
        this.mHasClickChildren = bool;
    }

    public final void setManualSelected(boolean z) {
        this.n = z;
    }

    public final void setNeedMutex(String str) {
        this.needMutex = str;
    }

    public final void setNewStyleWithTab(boolean z) {
        this.newStyleWithTab = z;
    }

    public final void setPanelItemWidthStrategy(int i) {
        this.panelItemWidthStrategy = i;
    }

    public final void setParentRenderItem(RenderItem renderItem) {
        this.c = renderItem;
    }

    public final void setPinToTop(Integer num) {
        this.pinToTop = num;
    }

    public final void setPostscriptText(String str) {
        this.postscriptText = str;
    }

    public final void setQueryId(String str) {
        this.p = str;
    }

    public final void setRenderLine(RenderLine renderLine) {
        this.d = renderLine;
    }

    public final void setRenderView(BaseSelectItemView baseSelectItemView) {
        this.e = baseSelectItemView;
    }

    public final void setRightPostscriptText(String str) {
        this.rightPostscriptText = str;
    }

    public final void setRightText(String str) {
        this.rightText = str;
    }

    public final void setSelectedHeadText(String str) {
        this.selectedHeadText = str;
    }

    public final void setShouldShowAsManualSelectWhenDefaultSelect(Boolean bool) {
        this.shouldShowAsManualSelectWhenDefaultSelect = bool;
    }

    public final void setStatusPath(String str) {
        this.h = str;
    }

    public final void setStyleId(String str) {
        this.styleId = str;
    }

    public final void setStyleItem(StyleItem styleItem) {
        this.b = styleItem;
    }

    public final void setSubBoardWidth(int i) {
        this.subBoardWidth = i;
    }

    public final void setSubText(String str) {
        this.subText = str;
    }

    public final void setTabType(String str) {
        this.tabType = str;
    }

    public final void setTailText(String str) {
        this.tailText = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTextType(String str) {
        this.textType = str;
    }

    public final void setUiMode(Integer num) {
        this.k = num;
    }

    public final void setUniqueId(String str) {
        this.uniqueId = str;
    }

    public final void setUseTextWhenDefaultSelect(Boolean bool) {
        this.useTextWhenDefaultSelect = bool;
    }

    public final void setWidth(Float f) {
        this.width = f;
    }

    public final void setFilterLogParams(FilterLogParams filterLogParams) {
        Intrinsics.checkNotNullParameter(filterLogParams, "<set-?>");
        this.l = filterLogParams;
    }

    public final void updateStatusOfRenderTree(SelectItemStatus selectItemStatus) {
        BaseSelectItemView baseSelectItemView;
        boolean z;
        this.j = selectItemStatus;
        BaseSelectItemView baseSelectItemView2 = this.e;
        if (baseSelectItemView2 != null) {
            if (selectItemStatus != null) {
                z = true;
            } else {
                z = false;
            }
            baseSelectItemView2.LJIILIIL(z);
        }
        BaseSelectItemView baseSelectItemView3 = this.e;
        if (baseSelectItemView3 != null) {
            baseSelectItemView3.LJIIJ(this);
        }
        RenderItem renderItem = this.c;
        if (renderItem != null && renderItem.dataId == null && renderItem != null && (baseSelectItemView = renderItem.e) != null) {
            baseSelectItemView.LJIIIZ(renderItem.getSubSelectStatus());
        }
        RenderItem renderItem2 = this.c;
        if (renderItem2 != null) {
            BaseSelectItemView baseSelectItemView4 = renderItem2.e;
            if (baseSelectItemView4 != null) {
                baseSelectItemView4.LJIIIIZZ(selectItemStatus);
                return;
            }
            return;
        }
        BaseSelectItemView baseSelectItemView5 = this.e;
        if (baseSelectItemView5 == null) {
            return;
        }
        baseSelectItemView5.LJIIIIZZ(selectItemStatus);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RenderItem(Parcel parcel) {
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        Boolean bool4;
        Boolean bool5;
        Boolean bool6;
        Float f;
        Float f2;
        Integer num;
        Integer num2;
        Integer num3;
        boolean z;
        boolean z2;
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.uniqueId = parcel.readString();
        this.componentId = parcel.readString();
        this.dataId = parcel.readString();
        this.styleId = parcel.readString();
        this.text = parcel.readString();
        this.leftText = parcel.readString();
        this.leftPostscriptText = parcel.readString();
        this.rightText = parcel.readString();
        this.rightPostscriptText = parcel.readString();
        this.selectedHeadText = parcel.readString();
        this.headText = parcel.readString();
        this.tailText = parcel.readString();
        this.postscriptText = parcel.readString();
        this.englishText = parcel.readString();
        this.childrenComponent = parcel.createTypedArrayList(CREATOR);
        this.needMutex = parcel.readString();
        Class cls = Boolean.TYPE;
        Object value = parcel.readValue(cls.getClassLoader());
        if (value instanceof Boolean) {
            bool = (Boolean) value;
        } else {
            bool = null;
        }
        this.isDefaultSelect = bool;
        Object value2 = parcel.readValue(cls.getClassLoader());
        if (value2 instanceof Boolean) {
            bool2 = (Boolean) value2;
        } else {
            bool2 = null;
        }
        this.disableSelected = bool2;
        Object value3 = parcel.readValue(cls.getClassLoader());
        if (value3 instanceof Boolean) {
            bool3 = (Boolean) value3;
        } else {
            bool3 = null;
        }
        this.counterElection = bool3;
        Object value4 = parcel.readValue(cls.getClassLoader());
        if (value4 instanceof Boolean) {
            bool4 = (Boolean) value4;
        } else {
            bool4 = null;
        }
        this.gradualChangeEnable = bool4;
        Object value5 = parcel.readValue(cls.getClassLoader());
        if (value5 instanceof Boolean) {
            bool5 = (Boolean) value5;
        } else {
            bool5 = null;
        }
        this.shouldShowAsManualSelectWhenDefaultSelect = bool5;
        Object value6 = parcel.readValue(cls.getClassLoader());
        if (value6 instanceof Boolean) {
            bool6 = (Boolean) value6;
        } else {
            bool6 = null;
        }
        this.useTextWhenDefaultSelect = bool6;
        Class cls2 = Float.TYPE;
        Object value7 = parcel.readValue(cls2.getClassLoader());
        if (value7 instanceof Float) {
            f = (Float) value7;
        } else {
            f = null;
        }
        this.width = f;
        Object value8 = parcel.readValue(cls2.getClassLoader());
        if (value8 instanceof Float) {
            f2 = (Float) value8;
        } else {
            f2 = null;
        }
        this.height = f2;
        Class cls3 = Integer.TYPE;
        Object value9 = parcel.readValue(cls3.getClassLoader());
        if (value9 instanceof Integer) {
            num = (Integer) value9;
        } else {
            num = null;
        }
        this.columnCount = num;
        Object value10 = parcel.readValue(cls3.getClassLoader());
        if (value10 instanceof Integer) {
            num2 = (Integer) value10;
        } else {
            num2 = null;
        }
        this.defaultShowCount = num2;
        this.componentType = parcel.readString();
        this.endTime = parcel.readString();
        Object value11 = parcel.readValue(cls3.getClassLoader());
        if (value11 instanceof Integer) {
            num3 = (Integer) value11;
        } else {
            num3 = null;
        }
        this.listLevelNum = num3;
        this.textType = parcel.readString();
        this.barConfigs = parcel.createTypedArrayList(FilterBarConfig.CREATOR);
        this.innerLeftPadding = parcel.readInt();
        this.innerRightPadding = parcel.readInt();
        this.innerTopPadding = parcel.readInt();
        this.innerBottomPadding = parcel.readInt();
        this.groupId = parcel.readString();
        this.subText = parcel.readString();
        this.panelItemWidthStrategy = parcel.readInt();
        this.tabType = parcel.readString();
        this.countTabType = parcel.readString();
        this.clickToastInfo = (ClickToastInfo) parcel.readParcelable(ClickToastInfo.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.filterBoardNewStyle = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.filterBoardSidebarShow = z2;
        this.fixedPosition = parcel.readInt();
        this.newStyleWithTab = parcel.readByte() != 0;
        Object value12 = parcel.readValue(cls.getClassLoader());
        this.mHasClickChildren = value12 instanceof Boolean ? (Boolean) value12 : null;
        this.subBoardWidth = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.uniqueId);
        parcel.writeString(this.componentId);
        parcel.writeString(this.dataId);
        parcel.writeString(this.styleId);
        parcel.writeString(this.text);
        parcel.writeString(this.leftText);
        parcel.writeString(this.leftPostscriptText);
        parcel.writeString(this.rightText);
        parcel.writeString(this.rightPostscriptText);
        parcel.writeString(this.selectedHeadText);
        parcel.writeString(this.headText);
        parcel.writeString(this.tailText);
        parcel.writeString(this.postscriptText);
        parcel.writeString(this.englishText);
        parcel.writeTypedList(this.childrenComponent);
        parcel.writeString(this.needMutex);
        parcel.writeValue(this.isDefaultSelect);
        parcel.writeValue(this.disableSelected);
        parcel.writeValue(this.counterElection);
        parcel.writeValue(this.gradualChangeEnable);
        parcel.writeValue(this.shouldShowAsManualSelectWhenDefaultSelect);
        parcel.writeValue(this.useTextWhenDefaultSelect);
        parcel.writeValue(this.width);
        parcel.writeValue(this.height);
        parcel.writeValue(this.columnCount);
        parcel.writeValue(this.defaultShowCount);
        parcel.writeString(this.componentType);
        parcel.writeString(this.endTime);
        parcel.writeValue(this.listLevelNum);
        parcel.writeString(this.textType);
        parcel.writeTypedList(this.barConfigs);
        parcel.writeInt(this.innerLeftPadding);
        parcel.writeInt(this.innerRightPadding);
        parcel.writeInt(this.innerTopPadding);
        parcel.writeInt(this.innerBottomPadding);
        parcel.writeString(this.groupId);
        parcel.writeString(this.subText);
        parcel.writeInt(this.panelItemWidthStrategy);
        parcel.writeString(this.tabType);
        parcel.writeString(this.countTabType);
        parcel.writeParcelable(this.clickToastInfo, i);
        parcel.writeByte(this.filterBoardNewStyle ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.filterBoardSidebarShow ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.fixedPosition);
        parcel.writeByte(this.newStyleWithTab ? (byte) 1 : (byte) 0);
        parcel.writeValue(this.mHasClickChildren);
        parcel.writeInt(this.subBoardWidth);
    }
}
