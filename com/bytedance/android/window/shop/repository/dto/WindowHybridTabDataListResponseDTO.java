package com.bytedance.android.window.shop.repository.dto;

import X.C606830NkM;
import X.C606900NkT;
import X.C610750Nqg;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO;
import com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class WindowHybridTabDataListResponseDTO extends WindowTabInfoProvider {

    @SerializedName("base_info")
    public final C606830NkM baseInfo;

    @SerializedName("category_data")
    public final String categoryData;
    public final Lazy categoryList$delegate;

    @SerializedName("feed")
    public final ECHybridListDTO feed;
    public final Lazy subCategoryList$delegate;

    @SerializedName("top_card_list")
    public final List<ECHybridListSectionDTO> topCards;

    public final C606830NkM getBaseInfo() {
        return this.baseInfo;
    }

    public final String getCategoryData() {
        return this.categoryData;
    }

    public final ECHybridListDTO getFeed() {
        return this.feed;
    }

    public final List<ECHybridListSectionDTO> getTopCards() {
        return this.topCards;
    }

    public WindowHybridTabDataListResponseDTO() {
        this(null);
    }

    @Override // com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider
    public int getWindowStatusCode() {
        return getStatusCode();
    }

    @Override // com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider
    public List<C610750Nqg> categories() {
        return (List) this.categoryList$delegate.getValue();
    }

    @Override // com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider
    public String getTargetSelectCategoryId() {
        C606830NkM c606830NkM = this.baseInfo;
        if (c606830NkM != null) {
            return c606830NkM.LJ();
        }
        return null;
    }

    @Override // com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider
    public String getTargetSelectSubCategoryId() {
        C606830NkM c606830NkM = this.baseInfo;
        if (c606830NkM != null) {
            return c606830NkM.LJFF();
        }
        return null;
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
        return (List) this.subCategoryList$delegate.getValue();
    }

    @Override // com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider
    public WindowLayoutType getWindowLayoutType() {
        Integer numValueOf;
        C606900NkT c606900NkT = WindowLayoutType.Companion;
        C606830NkM c606830NkM = this.baseInfo;
        if (c606830NkM != null) {
            numValueOf = Integer.valueOf(c606830NkM.LIZJ());
        } else {
            numValueOf = null;
        }
        c606900NkT.getClass();
        WindowLayoutType windowLayoutTypeLIZ = C606900NkT.LIZ(numValueOf);
        if (windowLayoutTypeLIZ == null) {
            return WindowLayoutType.SINGLECOLUMN;
        }
        return windowLayoutTypeLIZ;
    }

    @Override // com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider
    public int cardCount() {
        List<ECHybridListSectionDTO> sections;
        int size;
        ECHybridListDTO eCHybridListDTO = this.feed;
        int i = 0;
        if (eCHybridListDTO != null && (sections = eCHybridListDTO.getSections()) != null) {
            Iterator<T> it = sections.iterator();
            i = 0;
            while (it.hasNext()) {
                ArrayList<ECHybridListItemDTO> items = ((ECHybridListSectionDTO) it.next()).getItems();
                if (items != null) {
                    size = items.size();
                } else {
                    size = 0;
                }
                i += size;
            }
        }
        return i;
    }

    public final boolean hasMore() {
        C606830NkM c606830NkM;
        String strLIZLLL;
        ECHybridListDTO eCHybridListDTO = this.feed;
        if ((eCHybridListDTO == null || !eCHybridListDTO.getHasMore()) && ((c606830NkM = this.baseInfo) == null || (strLIZLLL = c606830NkM.LIZLLL()) == null || !(!StringsKt__StringsKt.isBlank(strLIZLLL)))) {
            return false;
        }
        return true;
    }

    public WindowHybridTabDataListResponseDTO(List<ECHybridListSectionDTO> list) {
        this.topCards = list;
        this.categoryList$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 821));
        this.subCategoryList$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 822));
    }
}
