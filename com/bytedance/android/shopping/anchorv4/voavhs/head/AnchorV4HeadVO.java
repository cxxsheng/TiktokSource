package com.bytedance.android.shopping.anchorv4.voavhs.head;

import X.C320370CaO;
import X.C320510Cac;
import X.C320660Car;
import X.C320790Cb4;
import X.C321160Cbf;
import android.graphics.drawable.Drawable;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.VO;
import com.bytedance.android.shopping.anchorv4.dto.components.TagsScrollBoxComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4HeadVO extends VOIdentifier implements Serializable {
    public static final C320510Cac Companion = new C320510Cac();
    public ComponentDTO component;

    @SerializedName("head_container_size_type")
    public final Integer containerSizeType;

    @SerializedName("find_same_entry")
    public final CommonFindSameElement findSameEntryElement;

    @SerializedName("float_button_elements")
    public final TagsScrollBoxComponent floatButtonElements;
    public final Lazy headMeta$delegate;

    @SerializedName("head_tab_bg_color")
    public final String headTabBgColor;

    @SerializedName("tab_expand")
    public final boolean headTabExpand;
    public Drawable headerImagePlaceHolder;

    @SerializedName("max_tab_num")
    public final Integer maxTabNum;

    @SerializedName("scroll_more_text")
    public final ScrollMoreText scrollMoreText;

    @SerializedName("sku_tab_items")
    public final List<SlidesGroup> skuTabItems;

    @SerializedName("tab_data_list")
    public final List<SlidesGroup> tabList;

    public final AnchorV4HeadVO copy(List<SlidesGroup> list, TagsScrollBoxComponent tagsScrollBoxComponent, ScrollMoreText scrollMoreText, List<SlidesGroup> list2, CommonFindSameElement commonFindSameElement, String str, Integer num, boolean z, Integer num2, ComponentDTO componentDTO, Drawable drawable) {
        return new AnchorV4HeadVO(list, tagsScrollBoxComponent, scrollMoreText, list2, commonFindSameElement, str, num, z, num2, componentDTO, drawable);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4HeadVO)) {
            return false;
        }
        AnchorV4HeadVO anchorV4HeadVO = (AnchorV4HeadVO) obj;
        return Intrinsics.areEqual(this.tabList, anchorV4HeadVO.tabList) && Intrinsics.areEqual(this.floatButtonElements, anchorV4HeadVO.floatButtonElements) && Intrinsics.areEqual(this.scrollMoreText, anchorV4HeadVO.scrollMoreText) && Intrinsics.areEqual(this.skuTabItems, anchorV4HeadVO.skuTabItems) && Intrinsics.areEqual(this.findSameEntryElement, anchorV4HeadVO.findSameEntryElement) && Intrinsics.areEqual(this.headTabBgColor, anchorV4HeadVO.headTabBgColor) && Intrinsics.areEqual(this.containerSizeType, anchorV4HeadVO.containerSizeType) && this.headTabExpand == anchorV4HeadVO.headTabExpand && Intrinsics.areEqual(this.maxTabNum, anchorV4HeadVO.maxTabNum) && Intrinsics.areEqual(this.component, anchorV4HeadVO.component) && Intrinsics.areEqual(this.headerImagePlaceHolder, anchorV4HeadVO.headerImagePlaceHolder);
    }

    public int hashCode() {
        List<SlidesGroup> list = this.tabList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        TagsScrollBoxComponent tagsScrollBoxComponent = this.floatButtonElements;
        int iHashCode2 = (iHashCode + (tagsScrollBoxComponent == null ? 0 : tagsScrollBoxComponent.hashCode())) * 31;
        ScrollMoreText scrollMoreText = this.scrollMoreText;
        int iHashCode3 = (iHashCode2 + (scrollMoreText == null ? 0 : scrollMoreText.hashCode())) * 31;
        List<SlidesGroup> list2 = this.skuTabItems;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        CommonFindSameElement commonFindSameElement = this.findSameEntryElement;
        int iHashCode5 = (iHashCode4 + (commonFindSameElement == null ? 0 : commonFindSameElement.hashCode())) * 31;
        String str = this.headTabBgColor;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.containerSizeType;
        int iHashCode7 = (((iHashCode6 + (num == null ? 0 : num.hashCode())) * 31) + (this.headTabExpand ? 1231 : 1237)) * 31;
        Integer num2 = this.maxTabNum;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        ComponentDTO componentDTO = this.component;
        int iHashCode9 = (iHashCode8 + (componentDTO == null ? 0 : componentDTO.hashCode())) * 31;
        Drawable drawable = this.headerImagePlaceHolder;
        return iHashCode9 + (drawable != null ? drawable.hashCode() : 0);
    }

    public String toString() {
        return "AnchorV4HeadVO(tabList=" + this.tabList + ", floatButtonElements=" + this.floatButtonElements + ", scrollMoreText=" + this.scrollMoreText + ", skuTabItems=" + this.skuTabItems + ", findSameEntryElement=" + this.findSameEntryElement + ", headTabBgColor=" + this.headTabBgColor + ", containerSizeType=" + this.containerSizeType + ", headTabExpand=" + this.headTabExpand + ", maxTabNum=" + this.maxTabNum + ", component=" + this.component + ", headerImagePlaceHolder=" + this.headerImagePlaceHolder + ')';
    }

    public final ComponentDTO getComponent() {
        return this.component;
    }

    public final Integer getContainerSizeType() {
        return this.containerSizeType;
    }

    public final CommonFindSameElement getFindSameEntryElement() {
        return this.findSameEntryElement;
    }

    public final TagsScrollBoxComponent getFloatButtonElements() {
        return this.floatButtonElements;
    }

    public final String getHeadTabBgColor() {
        return this.headTabBgColor;
    }

    public final boolean getHeadTabExpand() {
        return this.headTabExpand;
    }

    public final Drawable getHeaderImagePlaceHolder() {
        return this.headerImagePlaceHolder;
    }

    public final Integer getMaxTabNum() {
        return this.maxTabNum;
    }

    public final ScrollMoreText getScrollMoreText() {
        return this.scrollMoreText;
    }

    public final List<SlidesGroup> getSkuTabItems() {
        return this.skuTabItems;
    }

    public final List<SlidesGroup> getTabList() {
        return this.tabList;
    }

    public AnchorV4HeadVO() {
        this(null, null, null, null, null, null, null, false, null, null, null);
    }

    public final AnchorV4HeadMeta getHeadMeta() {
        return (AnchorV4HeadMeta) this.headMeta$delegate.getValue();
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier
    public String identifier() {
        String componentId;
        ComponentDTO componentDTO = this.component;
        if (componentDTO == null || (componentId = componentDTO.getComponentId()) == null) {
            return "";
        }
        return componentId;
    }

    public final boolean isLengthenedPicture() {
        Integer num = this.containerSizeType;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final void setComponent(ComponentDTO componentDTO) {
        this.component = componentDTO;
    }

    public final void setHeaderImagePlaceHolder(Drawable drawable) {
        this.headerImagePlaceHolder = drawable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r14v33 */
    /* JADX WARN: Type inference failed for: r14v34 */
    /* JADX WARN: Type inference failed for: r14v35 */
    /* JADX WARN: Type inference failed for: r14v36 */
    /* JADX WARN: Type inference failed for: r14v37 */
    /* JADX WARN: Type inference failed for: r14v38 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r34v3 */
    /* JADX WARN: Type inference failed for: r34v4 */
    /* JADX WARN: Type inference failed for: r5v23, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v24, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v25, types: [java.util.ArrayList] */
    public final List<C321160Cbf> extractHeadViewNodeGroupList(String str) {
        int i;
        C321160Cbf c321160Cbf;
        int type;
        SlidesGroup slidesGroup;
        String findSameGoodsSchema;
        String text;
        TextElement title;
        ?? EmptyList;
        List<ImageModel> images;
        String strValueOf;
        String text2;
        String text3;
        String str2;
        boolean z;
        String text4;
        SlidesGroup slidesGroup2;
        ?? r34;
        List<SlidesGroup> listEmptyList = this.tabList;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(listEmptyList);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = listFilterNotNull.iterator();
        while (true) {
            i = 1;
            int iIntValue = 0;
            r34 = 0;
            if (!it.hasNext()) {
                break;
            }
            SlidesGroup slidesGroup3 = (SlidesGroup) it.next();
            Integer numValueOf = Integer.valueOf(slidesGroup3.getType());
            Integer num = (Integer) linkedHashMap.get(Integer.valueOf(slidesGroup3.getType()));
            if (num != null) {
                iIntValue = num.intValue();
            }
            linkedHashMap.put(numValueOf, Integer.valueOf(iIntValue + 1));
        }
        ArrayList arrayList = new ArrayList();
        C320790Cb4 c320790Cb4 = C320660Car.LJJIJIL;
        List<SlidesGroup> list = this.skuTabItems;
        c320790Cb4.getClass();
        String str3 = null;
        ?? r14 = 0;
        ?? r142 = 0;
        ?? r143 = 0;
        ?? r144 = 0;
        ?? r145 = 0;
        ?? r146 = 0;
        ?? r147 = 0;
        ?? r148 = 0;
        ?? r149 = 0;
        ?? r1410 = 0;
        ?? r1411 = 0;
        ?? r1412 = 0;
        ?? r1413 = 0;
        ?? r1414 = 0;
        ?? r1415 = 0;
        ?? r1416 = 0;
        ?? r1417 = 0;
        ?? r1418 = 0;
        if (list == null) {
            c321160Cbf = null;
        } else {
            String type2 = HeadViewType.SKU.getType();
            ArrayList arrayList2 = new ArrayList();
            for (SlidesGroup slidesGroup4 : list) {
                if (slidesGroup4 != null && (images = slidesGroup4.getImages()) != null) {
                    EmptyList = new ArrayList();
                    Iterator it2 = images.iterator();
                    while (it2.hasNext()) {
                        ECUrlModel remote = ((ImageModel) it2.next()).getRemote();
                        if (remote != null) {
                            EmptyList.add(remote);
                        }
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList2.addAll(EmptyList);
            }
            ArrayList arrayList3 = new ArrayList();
            for (SlidesGroup slidesGroup5 : list) {
                if (slidesGroup5 == null || (title = slidesGroup5.getTitle()) == null || (text = title.getText()) == null) {
                    text = "";
                }
                arrayList3.add(text);
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (SlidesGroup slidesGroup6 : list) {
                if (slidesGroup6 != null) {
                    findSameGoodsSchema = slidesGroup6.getFindSameGoodsSchema();
                } else {
                    findSameGoodsSchema = null;
                }
                arrayList4.add(findSameGoodsSchema);
            }
            C320660Car c320660Car = new C320660Car(type2, r1418 == true ? 1 : 0, r1417 == true ? 1 : 0, r1416 == true ? 1 : 0, r1415 == true ? 1 : 0, r1414 == true ? 1 : 0, r1413 == true ? 1 : 0, r1412 == true ? 1 : 0, r1411 == true ? 1 : 0, r1410 == true ? 1 : 0, r149 == true ? 1 : 0, r148 == true ? 1 : 0, r147 == true ? 1 : 0, r146 == true ? 1 : 0, r145 == true ? 1 : 0, arrayList2, arrayList3, arrayList4, r144 == true ? 1 : 0, r143 == true ? 1 : 0, r142 == true ? 1 : 0, r34 == true ? 1 : 0, r14 == true ? 1 : 0, -58720258, 7);
            C320370CaO c320370CaO = C320370CaO.LIZ;
            String type3 = HeadViewType.SKU.getType();
            c320370CaO.getClass();
            int iLIZ = C320370CaO.LIZ(type3, null);
            List<SlidesGroup> list2 = this.skuTabItems;
            if (list2 != null && (slidesGroup = (SlidesGroup) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                type = slidesGroup.getType();
            } else {
                type = 0;
            }
            str3 = null;
            c321160Cbf = new C321160Cbf(null, "8", null, CollectionsKt__CollectionsJVMKt.listOf(C320660Car.LIZ(c320660Car, null, String.valueOf(type), iLIZ, null, null, null, this.scrollMoreText, false, null, null, -536577, 7)), true, 17);
        }
        List<SlidesGroup> list3 = this.skuTabItems;
        if (list3 != null && (slidesGroup2 = (SlidesGroup) CollectionsKt___CollectionsKt.firstOrNull((List) list3)) != null) {
            int type4 = slidesGroup2.getType();
            C320370CaO.LIZ.getClass();
            C320370CaO.LIZJ.put(String.valueOf(type4), "");
        }
        List listListOfNotNull = CollectionsKt__CollectionsKt.listOfNotNull(c321160Cbf);
        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
        int i2 = 0;
        for (Object obj : listFilterNotNull) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            SlidesGroup slidesGroup7 = (SlidesGroup) obj;
            TextElement title2 = slidesGroup7.getTitle();
            if (title2 != null && title2.getText() != null) {
                Integer num2 = (Integer) linkedHashMap.get(Integer.valueOf(slidesGroup7.getType()));
                if (num2 != null && num2.intValue() > i) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(slidesGroup7.getType());
                    sb.append('_');
                    TextElement title3 = slidesGroup7.getTitle();
                    if (title3 != null) {
                        text4 = title3.getText();
                    } else {
                        text4 = str3;
                    }
                    sb.append(text4);
                    strValueOf = StringBuilderCache.release(sb);
                } else {
                    strValueOf = String.valueOf(slidesGroup7.getType());
                }
            } else {
                strValueOf = str3;
            }
            TextElement title4 = slidesGroup7.getTitle();
            if (title4 != null) {
                text2 = title4.getText();
            } else {
                text2 = str3;
            }
            TextElement title5 = slidesGroup7.getTitle();
            if (title5 != null) {
                text3 = title5.getText();
            } else {
                text3 = str3;
            }
            if (strValueOf == null) {
                str2 = "";
            } else {
                str2 = strValueOf;
            }
            if (listListOfNotNull.isEmpty() && this.scrollMoreText != null && i2 == listFilterNotNull.size() - i) {
                z = true;
            } else {
                z = false;
            }
            arrayList5.add(new C321160Cbf(text2, strValueOf, slidesGroup7.getTabTypeName(), LIZ(slidesGroup7, text3, str2, z, str, slidesGroup7.getTabTypeName()), false, 8));
            i2 = i3;
            i = 1;
        }
        arrayList.addAll(arrayList5);
        arrayList.addAll(listListOfNotNull);
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x01bc, code lost:
    
        if (r8 != false) goto L62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04fd A[PHI: r8
      0x04fd: PHI (r8v3 java.lang.String) = (r8v2 java.lang.String), (r8v5 java.lang.String), (r8v5 java.lang.String) binds: [B:193:0x04fa, B:186:0x04a4, B:188:0x04aa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01be A[PHI: r39
      0x01be: PHI (r39v4 com.bytedance.android.shopping.anchorv4.voavhs.head.base.GaussianBlurConfig) = 
      (r39v2 com.bytedance.android.shopping.anchorv4.voavhs.head.base.GaussianBlurConfig)
      (r39v6 com.bytedance.android.shopping.anchorv4.voavhs.head.base.GaussianBlurConfig)
     binds: [B:61:0x01bc, B:58:0x0180] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v36, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v51, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v57, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v62, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v66, types: [java.lang.Iterable, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v67, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v70, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v71, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r16v0, types: [X.0CSm, X.0CWT, X.0CaP, X.0Cc1, X.0CpK, com.bytedance.android.ec.model.ECUrlModel, com.bytedance.android.shopping.anchorv3.matchpurchase.model.CombinationVO, com.bytedance.android.shopping.anchorv4.dto.base.Link, com.bytedance.android.shopping.anchorv4.voavhs.head.CommonFindSameElement, com.bytedance.android.shopping.anchorv4.voavhs.head.base.GaussianBlurConfig, com.bytedance.android.shopping.anchorv4.voavhs.head.view.FeaturedComment, java.lang.String, java.util.List] */
    /* JADX WARN: Type inference failed for: r16v1, types: [X.0CSm, X.0CWT, X.0CaP, X.0Cc1, X.0CpK, com.bytedance.android.ec.model.ECUrlModel, com.bytedance.android.shopping.anchorv3.matchpurchase.model.CombinationVO, com.bytedance.android.shopping.anchorv4.voavhs.head.CommonFindSameElement, com.bytedance.android.shopping.anchorv4.voavhs.head.base.GaussianBlurConfig, com.bytedance.android.shopping.anchorv4.voavhs.head.view.FeaturedComment, java.lang.String, java.util.List] */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v19 */
    /* JADX WARN: Type inference failed for: r16v2, types: [X.0CSm, X.0CWT, X.0CaP, X.0Cc1, X.0CpK, com.bytedance.android.ec.model.ECUrlModel, com.bytedance.android.shopping.anchorv3.matchpurchase.model.CombinationVO, com.bytedance.android.shopping.anchorv4.voavhs.head.base.GaussianBlurConfig, com.bytedance.android.shopping.anchorv4.voavhs.head.view.FeaturedComment, java.lang.String, java.util.List] */
    /* JADX WARN: Type inference failed for: r16v20 */
    /* JADX WARN: Type inference failed for: r16v21 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4, types: [X.0CSm, X.0CaP, X.0Cc1, X.0CpK, com.bytedance.android.ec.model.ECUrlModel, com.bytedance.android.shopping.anchorv3.matchpurchase.model.CombinationVO, com.bytedance.android.shopping.anchorv4.voavhs.head.CommonFindSameElement, com.bytedance.android.shopping.anchorv4.voavhs.head.base.GaussianBlurConfig, com.bytedance.android.shopping.anchorv4.voavhs.head.view.FeaturedComment, java.lang.String, java.util.List] */
    /* JADX WARN: Type inference failed for: r16v5, types: [X.0CSm, X.0CWT, X.0CaP, X.0Cc1, X.0CpK, com.bytedance.android.ec.model.ECUrlModel, com.bytedance.android.shopping.anchorv3.matchpurchase.model.CombinationVO, com.bytedance.android.shopping.anchorv4.voavhs.head.CommonFindSameElement, com.bytedance.android.shopping.anchorv4.voavhs.head.base.GaussianBlurConfig, java.lang.String, java.util.List] */
    /* JADX WARN: Type inference failed for: r16v6, types: [X.0CWT, X.0Cc1, com.bytedance.android.shopping.anchorv3.matchpurchase.model.CombinationVO, com.bytedance.android.shopping.anchorv4.dto.base.Link, com.bytedance.android.shopping.anchorv4.voavhs.head.CommonFindSameElement, com.bytedance.android.shopping.anchorv4.voavhs.head.view.FeaturedComment, java.lang.String, java.util.List] */
    /* JADX WARN: Type inference failed for: r16v7, types: [X.0CSm, X.0CWT, X.0CaP, X.0CpK, com.bytedance.android.ec.model.ECUrlModel, com.bytedance.android.shopping.anchorv4.dto.base.Link, com.bytedance.android.shopping.anchorv4.voavhs.head.CommonFindSameElement, com.bytedance.android.shopping.anchorv4.voavhs.head.base.GaussianBlurConfig, com.bytedance.android.shopping.anchorv4.voavhs.head.view.FeaturedComment, java.lang.String, java.util.List] */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9, types: [X.0CSm, X.0CWT, X.0CaP, X.0Cc1, X.0CpK, com.bytedance.android.ec.model.ECUrlModel, com.bytedance.android.shopping.anchorv3.matchpurchase.model.CombinationVO, com.bytedance.android.shopping.anchorv4.voavhs.head.CommonFindSameElement, com.bytedance.android.shopping.anchorv4.voavhs.head.base.GaussianBlurConfig, com.bytedance.android.shopping.anchorv4.voavhs.head.view.FeaturedComment, java.lang.String, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C320660Car> LIZ(com.bytedance.android.shopping.anchorv4.voavhs.head.SlidesGroup r51, java.lang.String r52, java.lang.String r53, boolean r54, java.lang.String r55, java.lang.String r56) {
        /*
            Method dump skipped, instructions count: 1924
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadVO.LIZ(com.bytedance.android.shopping.anchorv4.voavhs.head.SlidesGroup, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String):java.util.List");
    }

    public AnchorV4HeadVO(List<SlidesGroup> list, TagsScrollBoxComponent tagsScrollBoxComponent, ScrollMoreText scrollMoreText, List<SlidesGroup> list2, CommonFindSameElement commonFindSameElement, String str, Integer num, boolean z, Integer num2, ComponentDTO componentDTO, Drawable drawable) {
        this.tabList = list;
        this.floatButtonElements = tagsScrollBoxComponent;
        this.scrollMoreText = scrollMoreText;
        this.skuTabItems = list2;
        this.findSameEntryElement = commonFindSameElement;
        this.headTabBgColor = str;
        this.containerSizeType = num;
        this.headTabExpand = z;
        this.maxTabNum = num2;
        this.component = componentDTO;
        this.headerImagePlaceHolder = drawable;
        this.headMeta$delegate = LazyKt__LazyJVMKt.lazy(new Function0<AnchorV4HeadMeta>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadVO$headMeta$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ AnchorV4HeadMeta invoke() {
                JsonObject meta;
                C320510Cac c320510Cac = AnchorV4HeadVO.Companion;
                ComponentDTO component = this.this$0.getComponent();
                c320510Cac.getClass();
                if (component != null) {
                    try {
                        VO vo = component.getVo();
                        if (vo != null) {
                            meta = vo.getMeta();
                        } else {
                            meta = null;
                        }
                        return (AnchorV4HeadMeta) GsonUtil.fromJson(meta, AnchorV4HeadMeta.class);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vo.hea5.anc42", "pamet1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                return null;
            }
        });
    }
}
