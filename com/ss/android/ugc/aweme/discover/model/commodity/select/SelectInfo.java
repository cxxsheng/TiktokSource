package com.ss.android.ugc.aweme.discover.model.commodity.select;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SelectInfo implements Serializable {
    public static final Companion Companion = new Companion();
    public transient CardTitle a;
    public transient boolean b;

    @SerializedName("business_info")
    public Map<String, BusinessItem> businessInfo;
    public transient boolean c;

    @SerializedName("data_type")
    public String dataType = "all";

    @SerializedName("pass_through")
    public String passThrough;

    @SerializedName("render_info")
    public List<RenderLine> renderInfo;

    @SerializedName("style_info")
    public Map<String, StyleItem> styleInfo;

    @SerializedName("recommended_words_info")
    public WordInfo wordInfo;

    public static final class Companion {
    }

    public final Map<String, BusinessItem> getBusinessInfo() {
        return this.businessInfo;
    }

    public final CardTitle getCardTitle() {
        return this.a;
    }

    public final String getDataType() {
        return this.dataType;
    }

    public final String getPassThrough() {
        return this.passThrough;
    }

    public final List<RenderLine> getRenderInfo() {
        return this.renderInfo;
    }

    public final boolean getShowSmallHBar() {
        return this.b;
    }

    public final Map<String, StyleItem> getStyleInfo() {
        return this.styleInfo;
    }

    public final WordInfo getWordInfo() {
        return this.wordInfo;
    }

    public final boolean isPreChunkData() {
        return this.c;
    }

    public final void setBusinessInfo(Map<String, BusinessItem> map) {
        this.businessInfo = map;
    }

    public final void setCardTitle(CardTitle cardTitle) {
        this.a = cardTitle;
    }

    public final void setPassThrough(String str) {
        this.passThrough = str;
    }

    public final void setPreChunkData(boolean z) {
        this.c = z;
    }

    public final void setRenderInfo(List<RenderLine> list) {
        this.renderInfo = list;
    }

    public final void setShowSmallHBar(boolean z) {
        this.b = z;
    }

    public final void setStyleInfo(Map<String, StyleItem> map) {
        this.styleInfo = map;
    }

    public final void setWordInfo(WordInfo wordInfo) {
        this.wordInfo = wordInfo;
    }

    public final void setDataType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dataType = str;
    }

    public final boolean hasComponentData(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        List<RenderLine> list = this.renderInfo;
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                List<RenderItem> renderItemList = ((RenderLine) obj).getRenderItemList();
                if (renderItemList != null) {
                    Iterator<T> it = renderItemList.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((RenderItem) it.next()).getComponentId(), componentId)) {
                            return true;
                        }
                    }
                }
                i = i2;
            }
        }
        return false;
    }

    public final void injectData(SelectStatusHelper selectStatusHelper) {
        String queryId;
        String imprId;
        Intrinsics.checkNotNullParameter(selectStatusHelper, "selectStatusHelper");
        List<RenderLine> list = this.renderInfo;
        if (list == null) {
            return;
        }
        Intrinsics.checkNotNull(list);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            List<RenderLine> list2 = this.renderInfo;
            Intrinsics.checkNotNull(list2);
            RenderLine renderLine = list2.get(i);
            WordInfo wordInfo = this.wordInfo;
            if (wordInfo != null) {
                queryId = wordInfo.getQueryId();
            } else {
                queryId = null;
            }
            renderLine.setQueryId(queryId);
            WordInfo wordInfo2 = this.wordInfo;
            if (wordInfo2 != null) {
                imprId = wordInfo2.getImprId();
            } else {
                imprId = null;
            }
            renderLine.setImprId(imprId);
            if (renderLine.getRenderItemList() != null) {
                List<RenderItem> renderItemList = renderLine.getRenderItemList();
                Intrinsics.checkNotNull(renderItemList);
                int size2 = renderItemList.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    List<RenderItem> renderItemList2 = renderLine.getRenderItemList();
                    Intrinsics.checkNotNull(renderItemList2);
                    RenderItem renderItem = renderItemList2.get(i2);
                    renderItem.setFilterOptionRow(String.valueOf(i));
                    renderItem.setFilterOptionRank(String.valueOf(i2));
                    recursiveInject(renderItem, null, selectStatusHelper);
                }
            }
        }
    }

    public final void replaceFilterComponent(RenderItem renderItem, SelectStatusHelper selectStatusHelper) {
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        Intrinsics.checkNotNullParameter(selectStatusHelper, "selectStatusHelper");
        recursiveInject(renderItem, null, selectStatusHelper);
    }

    public final void updateChangedRenderLines(Set<RenderLine> set, SelectStatusHelper selectStatusHelper) {
        Intrinsics.checkNotNullParameter(selectStatusHelper, "selectStatusHelper");
        if (set != null) {
            Iterator<RenderLine> it = set.iterator();
            while (it.hasNext()) {
                List<RenderItem> renderItemList = it.next().getRenderItemList();
                if (renderItemList != null) {
                    Iterator<RenderItem> it2 = renderItemList.iterator();
                    while (it2.hasNext()) {
                        recursiveInject(it2.next(), null, selectStatusHelper);
                    }
                }
            }
        }
    }

    public final void recursiveInject(RenderItem renderItem, String str, SelectStatusHelper selectStatusHelper) {
        String imprId;
        String queryId;
        String filterOptionRank;
        String statusPath;
        String componentId;
        String dataId;
        BusinessItem businessItem;
        BusinessItem businessItem2;
        Set<RenderItem> renderItemList;
        Object next;
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        Intrinsics.checkNotNullParameter(selectStatusHelper, "selectStatusHelper");
        WordInfo wordInfo = this.wordInfo;
        StyleItem styleItem = null;
        if (wordInfo != null) {
            imprId = wordInfo.getImprId();
        } else {
            imprId = null;
        }
        renderItem.setImprId(imprId);
        WordInfo wordInfo2 = this.wordInfo;
        if (wordInfo2 != null) {
            queryId = wordInfo2.getQueryId();
        } else {
            queryId = null;
        }
        renderItem.setQueryId(queryId);
        if (renderItem.getDataId() != null) {
            if (StringUtilsKt.isNonNullOrEmpty(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('#');
                sb.append(renderItem.getDataId());
                dataId = StringBuilderCache.release(sb);
            } else {
                dataId = renderItem.getDataId();
            }
            renderItem.setStatusPath(dataId);
            Map<String, BusinessItem> map = this.businessInfo;
            if (map != null && (businessItem2 = map.get(renderItem.getDataId())) != null && (renderItemList = businessItem2.getRenderItemList()) != null) {
                Iterator<T> it = renderItemList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        RenderItem renderItem2 = (RenderItem) next;
                        if (Intrinsics.areEqual(renderItem2.getDataId(), renderItem.getDataId())) {
                            String textType = renderItem2.getTextType();
                            if (textType == null) {
                                textType = "";
                            }
                            if (!Intrinsics.areEqual(textType, "VAL")) {
                                break;
                            }
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                RenderItem renderItem3 = (RenderItem) next;
                if (renderItem3 != null) {
                    renderItem.setStatusPath(renderItem3.getStatusPath());
                }
            }
            Map<String, BusinessItem> map2 = this.businessInfo;
            if (map2 != null && (businessItem = map2.get(renderItem.getDataId())) != null) {
                businessItem.getRenderItemList().add(renderItem);
                businessItem.setNeedMutex(renderItem.getNeedMutex());
                businessItem.setText(renderItem.getText());
                businessItem.setStatusPath(renderItem.getStatusPath());
                businessItem.setTextType(renderItem.getTextType());
                businessItem.setComponentId(renderItem.getComponentId());
            } else {
                businessItem = null;
            }
            renderItem.setBusinessItem(businessItem);
            if (Intrinsics.areEqual(renderItem.isDefaultSelect(), Boolean.TRUE)) {
                renderItem.setCurrentStatus(selectStatusHelper.LIZ(renderItem));
                selectStatusHelper.LJIL(renderItem.getStatusPath(), renderItem.getCurrentStatus(), false);
            } else {
                renderItem.setCurrentStatus(selectStatusHelper.LJIIIIZZ(renderItem.getStatusPath()));
            }
        }
        if (renderItem.getStyleId() != null) {
            Map<String, StyleItem> map3 = this.styleInfo;
            if (map3 != null) {
                styleItem = map3.get(renderItem.getStyleId());
            }
            renderItem.setStyleItem(styleItem);
        }
        if (renderItem.getChildrenComponent() != null) {
            List<RenderItem> childrenComponent = renderItem.getChildrenComponent();
            Intrinsics.checkNotNull(childrenComponent);
            int size = childrenComponent.size();
            for (int i = 0; i < size; i++) {
                List<RenderItem> childrenComponent2 = renderItem.getChildrenComponent();
                Intrinsics.checkNotNull(childrenComponent2);
                RenderItem renderItem4 = childrenComponent2.get(i);
                renderItem4.setParentRenderItem(renderItem);
                renderItem4.setFilterOptionRow(renderItem.getFilterOptionRow());
                if (renderItem.getDataId() == null && (componentId = renderItem.getComponentId()) != null && componentId.equals("c_select_board")) {
                    filterOptionRank = String.valueOf(i);
                } else {
                    filterOptionRank = renderItem.getFilterOptionRank();
                }
                renderItem4.setFilterOptionRank(filterOptionRank);
                if (renderItem.getStatusPath() != null) {
                    statusPath = renderItem.getStatusPath();
                } else {
                    statusPath = str;
                }
                recursiveInject(renderItem4, statusPath, selectStatusHelper);
            }
        }
    }
}
