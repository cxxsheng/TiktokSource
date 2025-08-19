package com.ss.android.ugc.aweme.lvideo.theater.dynamic.idl;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* loaded from: classes45.dex */
public final class CardDescription {

    @SerializedName("bottom_space")
    public Float bottomSpace;

    @SerializedName("card_types")
    public Map<Integer, Integer> cardTypes;

    @SerializedName("horizontal_space")
    public Float horizontalSpace;

    @SerializedName("is_array")
    public boolean isArray;

    @SerializedName("left_space")
    public Float leftSpace;

    @SerializedName("param_name")
    public List<? extends Map<String, String>> paramName;

    @SerializedName("right_space")
    public Float rightSpace;

    @SerializedName("schema_param_name")
    public List<? extends Map<Integer, ? extends List<? extends Map<String, String>>>> schemaParamName;

    @SerializedName("span_size")
    public Integer spanSize;

    @SerializedName("sub_param_name")
    public List<? extends Map<Integer, ? extends List<? extends Map<String, String>>>> subParamName;

    @SerializedName("top_space")
    public Float topSpace;

    @SerializedName("vertical_space")
    public Float verticalSpace;

    @SerializedName("card_type")
    public int cardType = CardType.UNKNOWN.getVALUE();

    @SerializedName("card_description_type_key_name")
    public String cardDescriptionTypeKeyName = "";

    @SerializedName("card_description_type_key_value")
    public Integer cardDescriptionTypeKeyValue = -1;

    @SerializedName("array_title")
    public String arrayTitle = "";

    public final String getArrayTitle() {
        return this.arrayTitle;
    }

    public final Float getBottomSpace() {
        return this.bottomSpace;
    }

    public final String getCardDescriptionTypeKeyName() {
        return this.cardDescriptionTypeKeyName;
    }

    public final Integer getCardDescriptionTypeKeyValue() {
        return this.cardDescriptionTypeKeyValue;
    }

    public final int getCardType() {
        return this.cardType;
    }

    public final Map<Integer, Integer> getCardTypes() {
        return this.cardTypes;
    }

    public final Float getHorizontalSpace() {
        return this.horizontalSpace;
    }

    public final Float getLeftSpace() {
        return this.leftSpace;
    }

    public final List<Map<String, String>> getParamName() {
        return this.paramName;
    }

    public final Float getRightSpace() {
        return this.rightSpace;
    }

    public final List<Map<Integer, List<Map<String, String>>>> getSchemaParamName() {
        return this.schemaParamName;
    }

    public final Integer getSpanSize() {
        return this.spanSize;
    }

    public final List<Map<Integer, List<Map<String, String>>>> getSubParamName() {
        return this.subParamName;
    }

    public final Float getTopSpace() {
        return this.topSpace;
    }

    public final Float getVerticalSpace() {
        return this.verticalSpace;
    }

    public final boolean isArray() {
        return this.isArray;
    }

    public final void setArray(boolean z) {
        this.isArray = z;
    }

    public final void setArrayTitle(String str) {
        this.arrayTitle = str;
    }

    public final void setBottomSpace(Float f) {
        this.bottomSpace = f;
    }

    public final void setCardDescriptionTypeKeyName(String str) {
        this.cardDescriptionTypeKeyName = str;
    }

    public final void setCardDescriptionTypeKeyValue(Integer num) {
        this.cardDescriptionTypeKeyValue = num;
    }

    public final void setCardType(int i) {
        this.cardType = i;
    }

    public final void setCardTypes(Map<Integer, Integer> map) {
        this.cardTypes = map;
    }

    public final void setHorizontalSpace(Float f) {
        this.horizontalSpace = f;
    }

    public final void setLeftSpace(Float f) {
        this.leftSpace = f;
    }

    public final void setParamName(List<? extends Map<String, String>> list) {
        this.paramName = list;
    }

    public final void setRightSpace(Float f) {
        this.rightSpace = f;
    }

    public final void setSchemaParamName(List<? extends Map<Integer, ? extends List<? extends Map<String, String>>>> list) {
        this.schemaParamName = list;
    }

    public final void setSpanSize(Integer num) {
        this.spanSize = num;
    }

    public final void setSubParamName(List<? extends Map<Integer, ? extends List<? extends Map<String, String>>>> list) {
        this.subParamName = list;
    }

    public final void setTopSpace(Float f) {
        this.topSpace = f;
    }

    public final void setVerticalSpace(Float f) {
        this.verticalSpace = f;
    }
}
