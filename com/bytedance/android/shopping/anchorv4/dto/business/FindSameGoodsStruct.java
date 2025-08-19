package com.bytedance.android.shopping.anchorv4.dto.business;

import X.C317650CQm;
import X.InterfaceC326920Ckx;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class FindSameGoodsStruct implements Serializable, InterfaceC326920Ckx {
    public static final C317650CQm Companion = new Object() { // from class: X.0CQm
    };

    @SerializedName("block_name")
    public final String blockName;

    @SerializedName("find_same_schema")
    public final String findSameSchema;

    @SerializedName("page_counter")
    public final int pageCounter;

    @SerializedName("page_cursor")
    public final int pageCursor;

    @SerializedName("recommend_product_id")
    public final String recommendProductId;

    @SerializedName("scene_id")
    public final String sceneId;

    @SerializedName("scene_product_id")
    public final String sceneProductId;

    @SerializedName("type")
    public final int type;

    @Override // X.InterfaceC326920Ckx
    public String getEnterFromStr() {
        return null;
    }

    @Override // X.InterfaceC326920Ckx
    public String getImageUriStr() {
        return null;
    }

    @Override // X.InterfaceC326920Ckx
    public String getProductIdStr() {
        return null;
    }

    @Override // X.InterfaceC326920Ckx
    public String getProductNameStr() {
        return null;
    }

    @Override // X.InterfaceC326920Ckx
    public String getSearchChannelStr() {
        return null;
    }

    @Override // X.InterfaceC326920Ckx
    public String getSearchSourceStr() {
        return null;
    }

    @Override // X.InterfaceC326920Ckx
    public Integer getShownCountInt() {
        return null;
    }

    public final String getBlockName() {
        return this.blockName;
    }

    @Override // X.InterfaceC326920Ckx
    public String getBlockNameStr() {
        return this.blockName;
    }

    public final String getFindSameSchema() {
        return this.findSameSchema;
    }

    public String getFindSameSchemaStr() {
        return this.findSameSchema;
    }

    public final int getPageCounter() {
        return this.pageCounter;
    }

    public final int getPageCursor() {
        return this.pageCursor;
    }

    public final String getRecommendProductId() {
        return this.recommendProductId;
    }

    @Override // X.InterfaceC326920Ckx
    public String getRecommendProductIdStr() {
        return this.recommendProductId;
    }

    public final String getSceneId() {
        return this.sceneId;
    }

    @Override // X.InterfaceC326920Ckx
    public String getSceneIdStr() {
        return this.sceneId;
    }

    public final String getSceneProductId() {
        return this.sceneProductId;
    }

    @Override // X.InterfaceC326920Ckx
    public String getSceneProductIdStr() {
        return this.sceneProductId;
    }

    public final int getType() {
        return this.type;
    }

    @Override // X.InterfaceC326920Ckx
    public int getTypeInt() {
        return this.type;
    }

    @Override // X.InterfaceC326920Ckx
    public Integer getPageCounterInt() {
        return Integer.valueOf(this.pageCounter);
    }

    @Override // X.InterfaceC326920Ckx
    public Integer getPageCursorInt() {
        return Integer.valueOf(this.pageCursor);
    }

    public FindSameGoodsStruct() {
        this(null, null, null, null, null, 0, 0, 0);
    }

    public FindSameGoodsStruct(String str, String str2, String str3, String str4, String str5, int i, int i2, int i3) {
        this.findSameSchema = str;
        this.blockName = str2;
        this.sceneId = str3;
        this.sceneProductId = str4;
        this.recommendProductId = str5;
        this.pageCursor = i;
        this.pageCounter = i2;
        this.type = i3;
    }
}
