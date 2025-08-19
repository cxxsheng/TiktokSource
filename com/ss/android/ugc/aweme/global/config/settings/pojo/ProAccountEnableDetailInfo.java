package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ProAccountEnableDetailInfo {

    @SerializedName("can_set_proaccount_gender")
    public Boolean canSetProaccountGender;

    @SerializedName("category_page_text")
    public CategoryPageTextStruct categoryPageText;

    @SerializedName("is_proaccount_display")
    public Integer isProaccountDisplay;

    @SerializedName("siwa_skip_bind")
    public Boolean siwaSkipBind;

    @SerializedName("welcome_page_list")
    public List<WelcomePageTextStruct> welcomePageList = new ArrayList();

    @SerializedName("category_list")
    public List<CategoryStruct> categoryList = new ArrayList();

    public List<CategoryStruct> getCategoryList() {
        return this.categoryList;
    }

    public List<WelcomePageTextStruct> getWelcomePageList() {
        return this.welcomePageList;
    }

    public Boolean getCanSetProaccountGender() throws NullValueException {
        Boolean bool = this.canSetProaccountGender;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public CategoryPageTextStruct getCategoryPageText() throws NullValueException {
        CategoryPageTextStruct categoryPageTextStruct = this.categoryPageText;
        if (categoryPageTextStruct != null) {
            return categoryPageTextStruct;
        }
        throw new NullValueException();
    }

    public Integer getIsProaccountDisplay() throws NullValueException {
        Integer num = this.isProaccountDisplay;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public Boolean getSiwaSkipBind() throws NullValueException {
        Boolean bool = this.siwaSkipBind;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }
}
